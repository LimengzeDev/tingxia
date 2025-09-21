package com.google.android.exoplayer2.audio;

import android.content.Context;
import android.media.MediaCrypto;
import android.media.MediaFormat;
import android.os.Handler;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RendererCapabilities$-CC;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.mediacodec.MediaCodecAdapter;
import com.google.android.exoplayer2.mediacodec.MediaCodecInfo;
import com.google.android.exoplayer2.mediacodec.MediaCodecRenderer;
import com.google.android.exoplayer2.mediacodec.MediaCodecSelector;
import com.google.android.exoplayer2.mediacodec.MediaCodecUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MediaFormatUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;
import java.nio.ByteBuffer;
import java.util.List;

public class MediaCodecAudioRenderer extends MediaCodecRenderer implements MediaClock {
   private static final String TAG = "MediaCodecAudioRenderer";
   private static final String VIVO_BITS_PER_SAMPLE_KEY = "v-bits-per-sample";
   private boolean allowFirstBufferPositionDiscontinuity;
   private boolean allowPositionDiscontinuity;
   private final AudioSink audioSink;
   private boolean audioSinkNeedsReset;
   private int codecMaxInputSize;
   private boolean codecNeedsDiscardChannelsWorkaround;
   private final Context context;
   private long currentPositionUs;
   private Format decryptOnlyCodecFormat;
   private final AudioRendererEventListener.EventDispatcher eventDispatcher;
   private boolean experimentalKeepAudioTrackOnSeek;
   private Renderer.WakeupListener wakeupListener;

   public MediaCodecAudioRenderer(
      Context var1, MediaCodecAdapter.Factory var2, MediaCodecSelector var3, boolean var4, Handler var5, AudioRendererEventListener var6, AudioSink var7
   ) {
      super(1, var2, var3, var4, 44100.0F);
      this.context = var1.getApplicationContext();
      this.audioSink = var7;
      this.eventDispatcher = new AudioRendererEventListener.EventDispatcher(var5, var6);
      var7.setListener(new MediaCodecAudioRenderer.AudioSinkListener(this));
   }

   public MediaCodecAudioRenderer(Context var1, MediaCodecSelector var2) {
      this(var1, var2, null, null);
   }

   public MediaCodecAudioRenderer(Context var1, MediaCodecSelector var2, Handler var3, AudioRendererEventListener var4) {
      this(var1, var2, var3, var4, AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES);
   }

   public MediaCodecAudioRenderer(
      Context var1, MediaCodecSelector var2, Handler var3, AudioRendererEventListener var4, AudioCapabilities var5, AudioProcessor... var6
   ) {
      this(
         var1,
         var2,
         var3,
         var4,
         new DefaultAudioSink.Builder()
            .setAudioCapabilities((AudioCapabilities)MoreObjects.firstNonNull(var5, AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES))
            .setAudioProcessors(var6)
            .build()
      );
   }

   public MediaCodecAudioRenderer(Context var1, MediaCodecSelector var2, Handler var3, AudioRendererEventListener var4, AudioSink var5) {
      this(var1, MediaCodecAdapter.Factory.DEFAULT, var2, false, var3, var4, var5);
   }

   public MediaCodecAudioRenderer(Context var1, MediaCodecSelector var2, boolean var3, Handler var4, AudioRendererEventListener var5, AudioSink var6) {
      this(var1, MediaCodecAdapter.Factory.DEFAULT, var2, var3, var4, var5, var6);
   }

   private static boolean codecNeedsDiscardChannelsWorkaround(String var0) {
      boolean var1;
      if (Util.SDK_INT >= 24
         || !"OMX.SEC.aac.dec".equals(var0)
         || !"samsung".equals(Util.MANUFACTURER)
         || !Util.DEVICE.startsWith("zeroflte") && !Util.DEVICE.startsWith("herolte") && !Util.DEVICE.startsWith("heroqlte")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static boolean deviceDoesntSupportOperatingRate() {
      boolean var0;
      if (Util.SDK_INT != 23 || !"ZTE B2017G".equals(Util.MODEL) && !"AXON 7 mini".equals(Util.MODEL)) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   private int getCodecMaxInputSize(MediaCodecInfo var1, Format var2) {
      return !"OMX.google.raw.decoder".equals(var1.name) || Util.SDK_INT >= 24 || Util.SDK_INT == 23 && Util.isTv(this.context) ? var2.maxInputSize : -1;
   }

   private static List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector var0, Format var1, boolean var2, AudioSink var3) throws MediaCodecUtil.DecoderQueryException {
      String var4 = var1.sampleMimeType;
      if (var4 == null) {
         return ImmutableList.of();
      } else {
         if (var3.supportsFormat(var1)) {
            MediaCodecInfo var7 = MediaCodecUtil.getDecryptOnlyDecoderInfo();
            if (var7 != null) {
               return ImmutableList.of(var7);
            }
         }

         List var8 = var0.getDecoderInfos(var4, var2, false);
         String var6 = MediaCodecUtil.getAlternativeCodecMimeType(var1);
         if (var6 == null) {
            return ImmutableList.copyOf(var8);
         } else {
            List var5 = var0.getDecoderInfos(var6, var2, false);
            return ImmutableList.builder().addAll(var8).addAll(var5).build();
         }
      }
   }

   private void updateCurrentPosition() {
      long var1 = this.audioSink.getCurrentPositionUs(this.isEnded());
      if (var1 != Long.MIN_VALUE) {
         if (!this.allowPositionDiscontinuity) {
            var1 = Math.max(this.currentPositionUs, var1);
         }

         this.currentPositionUs = var1;
         this.allowPositionDiscontinuity = false;
      }
   }

   @Override
   protected DecoderReuseEvaluation canReuseCodec(MediaCodecInfo var1, Format var2, Format var3) {
      DecoderReuseEvaluation var6 = var1.canReuseCodec(var2, var3);
      int var5 = var6.discardReasons;
      int var4 = var5;
      if (this.getCodecMaxInputSize(var1, var3) > this.codecMaxInputSize) {
         var4 = var5 | 64;
      }

      String var7 = var1.name;
      if (var4 != 0) {
         var5 = 0;
      } else {
         var5 = var6.result;
      }

      return new DecoderReuseEvaluation(var7, var2, var3, var5, var4);
   }

   public void experimentalSetEnableKeepAudioTrackOnSeek(boolean var1) {
      this.experimentalKeepAudioTrackOnSeek = var1;
   }

   protected int getCodecMaxInputSize(MediaCodecInfo var1, Format var2, Format[] var3) {
      int var6 = this.getCodecMaxInputSize(var1, var2);
      if (var3.length == 1) {
         return var6;
      } else {
         int var7 = var3.length;
         int var4 = 0;

         while (var4 < var7) {
            Format var8 = var3[var4];
            int var5 = var6;
            if (var1.canReuseCodec(var2, var8).result != 0) {
               var5 = Math.max(var6, this.getCodecMaxInputSize(var1, var8));
            }

            var4++;
            var6 = var5;
         }

         return var6;
      }
   }

   @Override
   protected float getCodecOperatingRateV23(float var1, Format var2, Format[] var3) {
      int var7 = var3.length;
      int var6 = 0;
      int var5 = -1;

      while (var6 < var7) {
         int var8 = var3[var6].sampleRate;
         int var4 = var5;
         if (var8 != -1) {
            var4 = Math.max(var5, var8);
         }

         var6++;
         var5 = var4;
      }

      if (var5 == -1) {
         var1 = -1.0F;
      } else {
         var1 *= (float)var5;
      }

      return var1;
   }

   @Override
   protected List<MediaCodecInfo> getDecoderInfos(MediaCodecSelector var1, Format var2, boolean var3) throws MediaCodecUtil.DecoderQueryException {
      return MediaCodecUtil.getDecoderInfosSortedByFormatSupport(getDecoderInfos(var1, var2, var3, this.audioSink), var2);
   }

   @Override
   public MediaClock getMediaClock() {
      return this;
   }

   @Override
   protected MediaCodecAdapter.Configuration getMediaCodecConfiguration(MediaCodecInfo var1, Format var2, MediaCrypto var3, float var4) {
      this.codecMaxInputSize = this.getCodecMaxInputSize(var1, var2, this.getStreamFormats());
      this.codecNeedsDiscardChannelsWorkaround = codecNeedsDiscardChannelsWorkaround(var1.name);
      MediaFormat var7 = this.getMediaFormat(var2, var1.codecMimeType, this.codecMaxInputSize, var4);
      boolean var5;
      if ("audio/raw".equals(var1.mimeType) && !"audio/raw".equals(var2.sampleMimeType)) {
         var5 = true;
      } else {
         var5 = false;
      }

      Format var6;
      if (var5) {
         var6 = var2;
      } else {
         var6 = null;
      }

      this.decryptOnlyCodecFormat = var6;
      return MediaCodecAdapter.Configuration.createForAudioDecoding(var1, var7, var2, var3);
   }

   protected MediaFormat getMediaFormat(Format var1, String var2, int var3, float var4) {
      MediaFormat var5 = new MediaFormat();
      var5.setString("mime", var2);
      var5.setInteger("channel-count", var1.channelCount);
      var5.setInteger("sample-rate", var1.sampleRate);
      MediaFormatUtil.setCsdBuffers(var5, var1.initializationData);
      MediaFormatUtil.maybeSetInteger(var5, "max-input-size", var3);
      if (Util.SDK_INT >= 23) {
         var5.setInteger("priority", 0);
         if (var4 != -1.0F && !deviceDoesntSupportOperatingRate()) {
            var5.setFloat("operating-rate", var4);
         }
      }

      if (Util.SDK_INT <= 28 && "audio/ac4".equals(var1.sampleMimeType)) {
         var5.setInteger("ac4-is-sync", 1);
      }

      if (Util.SDK_INT >= 24 && this.audioSink.getFormatSupport(Util.getPcmFormat(4, var1.channelCount, var1.sampleRate)) == 2) {
         var5.setInteger("pcm-encoding", 4);
      }

      if (Util.SDK_INT >= 32) {
         var5.setInteger("max-output-channel-count", 99);
      }

      return var5;
   }

   @Override
   public String getName() {
      return "MediaCodecAudioRenderer";
   }

   @Override
   public PlaybackParameters getPlaybackParameters() {
      return this.audioSink.getPlaybackParameters();
   }

   @Override
   public long getPositionUs() {
      if (this.getState() == 2) {
         this.updateCurrentPosition();
      }

      return this.currentPositionUs;
   }

   @Override
   public void handleMessage(int var1, Object var2) throws ExoPlaybackException {
      if (var1 != 2) {
         if (var1 != 3) {
            if (var1 != 6) {
               switch (var1) {
                  case 9:
                     this.audioSink.setSkipSilenceEnabled((Boolean)var2);
                     break;
                  case 10:
                     this.audioSink.setAudioSessionId((Integer)var2);
                     break;
                  case 11:
                     this.wakeupListener = (Renderer.WakeupListener)var2;
                     break;
                  default:
                     super.handleMessage(var1, var2);
               }
            } else {
               var2 = var2;
               this.audioSink.setAuxEffectInfo(var2);
            }
         } else {
            AudioAttributes var4 = (AudioAttributes)var2;
            this.audioSink.setAudioAttributes(var4);
         }
      } else {
         this.audioSink.setVolume((Float)var2);
      }
   }

   @Override
   public boolean isEnded() {
      boolean var1;
      if (super.isEnded() && this.audioSink.isEnded()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isReady() {
      boolean var1;
      if (!this.audioSink.hasPendingData() && !super.isReady()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   protected void onCodecError(Exception var1) {
      Log.e("MediaCodecAudioRenderer", "Audio codec error", var1);
      this.eventDispatcher.audioCodecError(var1);
   }

   @Override
   protected void onCodecInitialized(String var1, MediaCodecAdapter.Configuration var2, long var3, long var5) {
      this.eventDispatcher.decoderInitialized(var1, var3, var5);
   }

   @Override
   protected void onCodecReleased(String var1) {
      this.eventDispatcher.decoderReleased(var1);
   }

   @Override
   protected void onDisabled() {
      this.audioSinkNeedsReset = true;

      try {
         this.audioSink.flush();
      } finally {
         try {
            super.onDisabled();
         } finally {
            this.eventDispatcher.disabled(this.decoderCounters);
         }
      }
   }

   @Override
   protected void onEnabled(boolean var1, boolean var2) throws ExoPlaybackException {
      super.onEnabled(var1, var2);
      this.eventDispatcher.enabled(this.decoderCounters);
      if (this.getConfiguration().tunneling) {
         this.audioSink.enableTunnelingV21();
      } else {
         this.audioSink.disableTunneling();
      }

      this.audioSink.setPlayerId(this.getPlayerId());
   }

   @Override
   protected DecoderReuseEvaluation onInputFormatChanged(FormatHolder var1) throws ExoPlaybackException {
      DecoderReuseEvaluation var2 = super.onInputFormatChanged(var1);
      this.eventDispatcher.inputFormatChanged(var1.format, var2);
      return var2;
   }

   @Override
   protected void onOutputFormatChanged(Format var1, MediaFormat var2) throws ExoPlaybackException {
      Format var6 = this.decryptOnlyCodecFormat;
      Object var5 = null;
      Object var4 = null;
      int[] var8;
      if (var6 != null) {
         var1 = var6;
         var8 = (int[])var5;
      } else if (this.getCodec() == null) {
         var8 = (int[])var5;
      } else {
         int var3;
         if ("audio/raw".equals(var1.sampleMimeType)) {
            var3 = var1.pcmEncoding;
         } else if (Util.SDK_INT >= 24 && var2.containsKey("pcm-encoding")) {
            var3 = var2.getInteger("pcm-encoding");
         } else if (var2.containsKey("v-bits-per-sample")) {
            var3 = Util.getPcmEncoding(var2.getInteger("v-bits-per-sample"));
         } else {
            var3 = 2;
         }

         var5 = new Format.Builder()
            .setSampleMimeType("audio/raw")
            .setPcmEncoding(var3)
            .setEncoderDelay(var1.encoderDelay)
            .setEncoderPadding(var1.encoderPadding)
            .setChannelCount(var2.getInteger("channel-count"))
            .setSampleRate(var2.getInteger("sample-rate"))
            .build();
         var8 = (int[])var4;
         if (this.codecNeedsDiscardChannelsWorkaround) {
            var8 = (int[])var4;
            if (((Format)var5).channelCount == 6) {
               var8 = (int[])var4;
               if (var1.channelCount < 6) {
                  var4 = new int[var1.channelCount];
                  var3 = 0;

                  while (true) {
                     var8 = (int[])var4;
                     if (var3 >= var1.channelCount) {
                        break;
                     }

                     ((Object[])var4)[var3] = var3++;
                  }
               }
            }
         }

         var1 = (Format)var5;
      }

      try {
         this.audioSink.configure(var1, 0, var8);
      } catch (AudioSink.ConfigurationException var7) {
         throw this.createRendererException(var7, var7.format, 5001);
      }
   }

   protected void onPositionDiscontinuity() {
      this.allowPositionDiscontinuity = true;
   }

   @Override
   protected void onPositionReset(long var1, boolean var3) throws ExoPlaybackException {
      super.onPositionReset(var1, var3);
      if (this.experimentalKeepAudioTrackOnSeek) {
         this.audioSink.experimentalFlushWithoutAudioTrackRelease();
      } else {
         this.audioSink.flush();
      }

      this.currentPositionUs = var1;
      this.allowFirstBufferPositionDiscontinuity = true;
      this.allowPositionDiscontinuity = true;
   }

   @Override
   protected void onProcessedStreamChange() {
      super.onProcessedStreamChange();
      this.audioSink.handleDiscontinuity();
   }

   @Override
   protected void onQueueInputBuffer(DecoderInputBuffer var1) {
      if (this.allowFirstBufferPositionDiscontinuity && !var1.isDecodeOnly()) {
         if (Math.abs(var1.timeUs - this.currentPositionUs) > 500000L) {
            this.currentPositionUs = var1.timeUs;
         }

         this.allowFirstBufferPositionDiscontinuity = false;
      }
   }

   @Override
   protected void onReset() {
      try {
         super.onReset();
      } finally {
         if (this.audioSinkNeedsReset) {
            this.audioSinkNeedsReset = false;
            this.audioSink.reset();
         }
      }
   }

   @Override
   protected void onStarted() {
      super.onStarted();
      this.audioSink.play();
   }

   @Override
   protected void onStopped() {
      this.updateCurrentPosition();
      this.audioSink.pause();
      super.onStopped();
   }

   @Override
   protected boolean processOutputBuffer(
      long var1, long var3, MediaCodecAdapter var5, ByteBuffer var6, int var7, int var8, int var9, long var10, boolean var12, boolean var13, Format var14
   ) throws ExoPlaybackException {
      Assertions.checkNotNull(var6);
      if (this.decryptOnlyCodecFormat != null && (var8 & 2) != 0) {
         ((MediaCodecAdapter)Assertions.checkNotNull(var5)).releaseOutputBuffer(var7, false);
         return true;
      } else if (var12) {
         if (var5 != null) {
            var5.releaseOutputBuffer(var7, false);
         }

         DecoderCounters var18 = this.decoderCounters;
         var18.skippedOutputBufferCount += var9;
         this.audioSink.handleDiscontinuity();
         return true;
      } else {
         try {
            var12 = this.audioSink.handleBuffer(var6, var10, var9);
         } catch (AudioSink.InitializationException var15) {
            throw this.createRendererException(var15, var15.format, var15.isRecoverable, 5001);
         } catch (AudioSink.WriteException var16) {
            throw this.createRendererException(var16, var14, var16.isRecoverable, 5002);
         }

         if (var12) {
            if (var5 != null) {
               var5.releaseOutputBuffer(var7, false);
            }

            DecoderCounters var17 = this.decoderCounters;
            var17.renderedOutputBufferCount += var9;
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   protected void renderToEndOfStream() throws ExoPlaybackException {
      try {
         this.audioSink.playToEndOfStream();
      } catch (AudioSink.WriteException var2) {
         throw this.createRendererException(var2, var2.format, var2.isRecoverable, 5002);
      }
   }

   @Override
   public void setPlaybackParameters(PlaybackParameters var1) {
      this.audioSink.setPlaybackParameters(var1);
   }

   @Override
   protected boolean shouldUseBypass(Format var1) {
      return this.audioSink.supportsFormat(var1);
   }

   @Override
   protected int supportsFormat(MediaCodecSelector var1, Format var2) throws MediaCodecUtil.DecoderQueryException {
      boolean var9 = MimeTypes.isAudio(var2.sampleMimeType);
      short var8 = 0;
      if (!var9) {
         return RendererCapabilities$-CC.create(0);
      } else {
         byte var3;
         if (Util.SDK_INT >= 21) {
            var3 = 32;
         } else {
            var3 = 0;
         }

         int var4 = var2.cryptoType;
         var9 = true;
         boolean var14;
         if (var4 != 0) {
            var14 = true;
         } else {
            var14 = false;
         }

         boolean var10 = supportsFormatDrm(var2);
         byte var7 = 8;
         byte var5 = 4;
         if (!var10 || !this.audioSink.supportsFormat(var2) || var14 && MediaCodecUtil.getDecryptOnlyDecoderInfo() == null) {
            if ("audio/raw".equals(var2.sampleMimeType) && !this.audioSink.supportsFormat(var2)) {
               return RendererCapabilities$-CC.create(1);
            } else if (!this.audioSink.supportsFormat(Util.getPcmFormat(2, var2.channelCount, var2.sampleRate))) {
               return RendererCapabilities$-CC.create(1);
            } else {
               List var12 = getDecoderInfos(var1, var2, false, this.audioSink);
               if (var12.isEmpty()) {
                  return RendererCapabilities$-CC.create(1);
               } else if (!var10) {
                  return RendererCapabilities$-CC.create(2);
               } else {
                  label69: {
                     MediaCodecInfo var11 = (MediaCodecInfo)var12.get(0);
                     var10 = var11.isFormatSupported(var2);
                     if (!var10) {
                        for (int var15 = 1; var15 < var12.size(); var15++) {
                           var13 = (MediaCodecInfo)var12.get(var15);
                           if (var13.isFormatSupported(var2)) {
                              var14 = false;
                              break label69;
                           }
                        }
                     }

                     var9 = var10;
                     var14 = true;
                     var13 = var11;
                  }

                  if (!var9) {
                     var5 = 3;
                  }

                  byte var6 = var7;
                  if (var9) {
                     var6 = var7;
                     if (var13.isSeamlessAdaptationSupported(var2)) {
                        var6 = 16;
                     }
                  }

                  if (var13.hardwareAccelerated) {
                     var7 = 64;
                  } else {
                     var7 = 0;
                  }

                  if (var14) {
                     var8 = 128;
                  }

                  return RendererCapabilities$-CC.create(var5, var6, var3, var7, var8);
               }
            }
         } else {
            return RendererCapabilities$-CC.create(4, 8, var3);
         }
      }
   }

   private final class AudioSinkListener implements AudioSink.Listener {
      final MediaCodecAudioRenderer this$0;

      private AudioSinkListener(MediaCodecAudioRenderer var1) {
         this.this$0 = var1;
      }

      @Override
      public void onAudioSinkError(Exception var1) {
         Log.e("MediaCodecAudioRenderer", "Audio sink error", var1);
         this.this$0.eventDispatcher.audioSinkError(var1);
      }

      @Override
      public void onOffloadBufferEmptying() {
         if (this.this$0.wakeupListener != null) {
            this.this$0.wakeupListener.onWakeup();
         }
      }

      @Override
      public void onOffloadBufferFull(long var1) {
         if (this.this$0.wakeupListener != null) {
            this.this$0.wakeupListener.onSleep(var1);
         }
      }

      @Override
      public void onPositionAdvancing(long var1) {
         this.this$0.eventDispatcher.positionAdvancing(var1);
      }

      @Override
      public void onPositionDiscontinuity() {
         this.this$0.onPositionDiscontinuity();
      }

      @Override
      public void onSkipSilenceEnabledChanged(boolean var1) {
         this.this$0.eventDispatcher.skipSilenceEnabledChanged(var1);
      }

      @Override
      public void onUnderrun(int var1, long var2, long var4) {
         this.this$0.eventDispatcher.underrun(var1, var2, var4);
      }
   }
}
