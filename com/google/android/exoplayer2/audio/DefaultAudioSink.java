package com.google.android.exoplayer2.audio;

import android.media.AudioFormat;
import android.media.AudioManager;
import android.media.AudioTrack;
import android.media.PlaybackParams;
import android.media.AudioTrack.StreamEventCallback;
import android.media.metrics.LogSessionId;
import android.os.ConditionVariable;
import android.os.Handler;
import android.os.SystemClock;
import android.util.Pair;
import androidx.emoji2.text.ConcurrencyHelpers$$ExternalSyntheticLambda0;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.MoreObjects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Objects;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class DefaultAudioSink implements AudioSink {
   private static final int AUDIO_TRACK_RETRY_DURATION_MS = 100;
   private static final int AUDIO_TRACK_SMALLER_BUFFER_RETRY_SIZE = 1000000;
   public static final float DEFAULT_PLAYBACK_SPEED = 1.0F;
   private static final boolean DEFAULT_SKIP_SILENCE = false;
   private static final int ERROR_NATIVE_DEAD_OBJECT = -32;
   public static final float MAX_PITCH = 8.0F;
   public static final float MAX_PLAYBACK_SPEED = 8.0F;
   public static final float MIN_PITCH = 0.1F;
   public static final float MIN_PLAYBACK_SPEED = 0.1F;
   public static final int OFFLOAD_MODE_DISABLED = 0;
   public static final int OFFLOAD_MODE_ENABLED_GAPLESS_DISABLED = 3;
   public static final int OFFLOAD_MODE_ENABLED_GAPLESS_NOT_REQUIRED = 2;
   public static final int OFFLOAD_MODE_ENABLED_GAPLESS_REQUIRED = 1;
   public static final int OUTPUT_MODE_OFFLOAD = 1;
   public static final int OUTPUT_MODE_PASSTHROUGH = 2;
   public static final int OUTPUT_MODE_PCM = 0;
   private static final String TAG = "DefaultAudioSink";
   public static boolean failOnSpuriousAudioTimestamp;
   private AudioProcessor[] activeAudioProcessors;
   private DefaultAudioSink.MediaPositionParameters afterDrainParameters;
   private AudioAttributes audioAttributes;
   private final AudioCapabilities audioCapabilities;
   private final DefaultAudioSink.AudioProcessorChain audioProcessorChain;
   private int audioSessionId;
   private AudioTrack audioTrack;
   private final DefaultAudioSink.AudioTrackBufferSizeProvider audioTrackBufferSizeProvider;
   private PlaybackParameters audioTrackPlaybackParameters;
   private final AudioTrackPositionTracker audioTrackPositionTracker;
   private AuxEffectInfo auxEffectInfo;
   private ByteBuffer avSyncHeader;
   private int bytesUntilNextAvSync;
   private final ChannelMappingAudioProcessor channelMappingAudioProcessor;
   private DefaultAudioSink.Configuration configuration;
   private int drainingAudioProcessorIndex;
   private final boolean enableAudioTrackPlaybackParams;
   private final boolean enableFloatOutput;
   private boolean externalAudioSessionIdProvided;
   private int framesPerEncodedSample;
   private boolean handledEndOfStream;
   private final DefaultAudioSink.PendingExceptionHolder<AudioSink.InitializationException> initializationExceptionPendingExceptionHolder;
   private ByteBuffer inputBuffer;
   private int inputBufferAccessUnitCount;
   private boolean isWaitingForOffloadEndOfStreamHandled;
   private long lastFeedElapsedRealtimeMs;
   private AudioSink.Listener listener;
   private DefaultAudioSink.MediaPositionParameters mediaPositionParameters;
   private final ArrayDeque<DefaultAudioSink.MediaPositionParameters> mediaPositionParametersCheckpoints;
   private boolean offloadDisabledUntilNextConfiguration;
   private final int offloadMode;
   private DefaultAudioSink.StreamEventCallbackV29 offloadStreamEventCallbackV29;
   private ByteBuffer outputBuffer;
   private ByteBuffer[] outputBuffers;
   private DefaultAudioSink.Configuration pendingConfiguration;
   private PlayerId playerId;
   private boolean playing;
   private byte[] preV21OutputBuffer;
   private int preV21OutputBufferOffset;
   private final ConditionVariable releasingConditionVariable;
   private long startMediaTimeUs;
   private boolean startMediaTimeUsNeedsInit;
   private boolean startMediaTimeUsNeedsSync;
   private boolean stoppedAudioTrack;
   private long submittedEncodedFrames;
   private long submittedPcmBytes;
   private final AudioProcessor[] toFloatPcmAvailableAudioProcessors;
   private final AudioProcessor[] toIntPcmAvailableAudioProcessors;
   private final TrimmingAudioProcessor trimmingAudioProcessor;
   private boolean tunneling;
   private float volume;
   private final DefaultAudioSink.PendingExceptionHolder<AudioSink.WriteException> writeExceptionPendingExceptionHolder;
   private long writtenEncodedFrames;
   private long writtenPcmBytes;

   @Deprecated
   public DefaultAudioSink(AudioCapabilities var1, DefaultAudioSink.AudioProcessorChain var2, boolean var3, boolean var4, int var5) {
      this(
         new DefaultAudioSink.Builder()
            .setAudioCapabilities((AudioCapabilities)MoreObjects.firstNonNull(var1, AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES))
            .setAudioProcessorChain(var2)
            .setEnableFloatOutput(var3)
            .setEnableAudioTrackPlaybackParams(var4)
            .setOffloadMode(var5)
      );
   }

   @Deprecated
   public DefaultAudioSink(AudioCapabilities var1, AudioProcessor[] var2) {
      this(
         new DefaultAudioSink.Builder()
            .setAudioCapabilities((AudioCapabilities)MoreObjects.firstNonNull(var1, AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES))
            .setAudioProcessors(var2)
      );
   }

   @Deprecated
   public DefaultAudioSink(AudioCapabilities var1, AudioProcessor[] var2, boolean var3) {
      this(
         new DefaultAudioSink.Builder()
            .setAudioCapabilities((AudioCapabilities)MoreObjects.firstNonNull(var1, AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES))
            .setAudioProcessors(var2)
            .setEnableFloatOutput(var3)
      );
   }

   @RequiresNonNull({"#1.audioProcessorChain"})
   private DefaultAudioSink(DefaultAudioSink.Builder var1) {
      this.audioCapabilities = var1.audioCapabilities;
      DefaultAudioSink.AudioProcessorChain var4 = var1.audioProcessorChain;
      this.audioProcessorChain = var4;
      boolean var3;
      if (Util.SDK_INT >= 21 && var1.enableFloatOutput) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.enableFloatOutput = var3;
      if (Util.SDK_INT >= 23 && var1.enableAudioTrackPlaybackParams) {
         var3 = true;
      } else {
         var3 = false;
      }

      this.enableAudioTrackPlaybackParams = var3;
      int var2;
      if (Util.SDK_INT >= 29) {
         var2 = var1.offloadMode;
      } else {
         var2 = 0;
      }

      this.offloadMode = var2;
      this.audioTrackBufferSizeProvider = var1.audioTrackBufferSizeProvider;
      this.releasingConditionVariable = new ConditionVariable(true);
      this.audioTrackPositionTracker = new AudioTrackPositionTracker(new DefaultAudioSink.PositionTrackerListener(this));
      ChannelMappingAudioProcessor var5 = new ChannelMappingAudioProcessor();
      this.channelMappingAudioProcessor = var5;
      TrimmingAudioProcessor var6 = new TrimmingAudioProcessor();
      this.trimmingAudioProcessor = var6;
      ArrayList var7 = new ArrayList();
      Collections.addAll(var7, new ResamplingAudioProcessor(), var5, var6);
      Collections.addAll(var7, var4.getAudioProcessors());
      this.toIntPcmAvailableAudioProcessors = var7.toArray(new AudioProcessor[0]);
      this.toFloatPcmAvailableAudioProcessors = new AudioProcessor[]{new FloatResamplingAudioProcessor()};
      this.volume = 1.0F;
      this.audioAttributes = AudioAttributes.DEFAULT;
      this.audioSessionId = 0;
      this.auxEffectInfo = new AuxEffectInfo(0, 0.0F);
      this.mediaPositionParameters = new DefaultAudioSink.MediaPositionParameters(PlaybackParameters.DEFAULT, false, 0L, 0L);
      this.audioTrackPlaybackParameters = PlaybackParameters.DEFAULT;
      this.drainingAudioProcessorIndex = -1;
      this.activeAudioProcessors = new AudioProcessor[0];
      this.outputBuffers = new ByteBuffer[0];
      this.mediaPositionParametersCheckpoints = new ArrayDeque<>();
      this.initializationExceptionPendingExceptionHolder = new DefaultAudioSink.PendingExceptionHolder<>(100L);
      this.writeExceptionPendingExceptionHolder = new DefaultAudioSink.PendingExceptionHolder<>(100L);
   }

   private void applyAudioProcessorPlaybackParametersAndSkipSilence(long var1) {
      PlaybackParameters var4;
      if (this.shouldApplyAudioProcessorPlaybackParameters()) {
         var4 = this.audioProcessorChain.applyPlaybackParameters(this.getAudioProcessorPlaybackParameters());
      } else {
         var4 = PlaybackParameters.DEFAULT;
      }

      boolean var3;
      if (this.shouldApplyAudioProcessorPlaybackParameters()) {
         var3 = this.audioProcessorChain.applySkipSilenceEnabled(this.getSkipSilenceEnabled());
      } else {
         var3 = false;
      }

      this.mediaPositionParametersCheckpoints
         .add(new DefaultAudioSink.MediaPositionParameters(var4, var3, Math.max(0L, var1), this.configuration.framesToDurationUs(this.getWrittenFrames())));
      this.setupAudioProcessors();
      AudioSink.Listener var5 = this.listener;
      if (var5 != null) {
         var5.onSkipSilenceEnabledChanged(var3);
      }
   }

   private long applyMediaPositionParameters(long var1) {
      while (!this.mediaPositionParametersCheckpoints.isEmpty() && var1 >= this.mediaPositionParametersCheckpoints.getFirst().audioTrackPositionUs) {
         this.mediaPositionParameters = this.mediaPositionParametersCheckpoints.remove();
      }

      long var3 = var1 - this.mediaPositionParameters.audioTrackPositionUs;
      if (this.mediaPositionParameters.playbackParameters.equals(PlaybackParameters.DEFAULT)) {
         return this.mediaPositionParameters.mediaTimeUs + var3;
      } else if (this.mediaPositionParametersCheckpoints.isEmpty()) {
         var1 = this.audioProcessorChain.getMediaDuration(var3);
         return this.mediaPositionParameters.mediaTimeUs + var1;
      } else {
         DefaultAudioSink.MediaPositionParameters var5 = this.mediaPositionParametersCheckpoints.getFirst();
         var1 = Util.getMediaDurationForPlayoutDuration(var5.audioTrackPositionUs - var1, this.mediaPositionParameters.playbackParameters.speed);
         return var5.mediaTimeUs - var1;
      }
   }

   private long applySkipping(long var1) {
      return var1 + this.configuration.framesToDurationUs(this.audioProcessorChain.getSkippedOutputFrameCount());
   }

   private AudioTrack buildAudioTrack(DefaultAudioSink.Configuration var1) throws AudioSink.InitializationException {
      try {
         return var1.buildAudioTrack(this.tunneling, this.audioAttributes, this.audioSessionId);
      } catch (AudioSink.InitializationException var3) {
         AudioSink.Listener var4 = this.listener;
         if (var4 != null) {
            var4.onAudioSinkError(var3);
         }

         throw var3;
      }
   }

   private AudioTrack buildAudioTrackWithRetry() throws AudioSink.InitializationException {
      try {
         return this.buildAudioTrack((DefaultAudioSink.Configuration)Assertions.checkNotNull(this.configuration));
      } catch (AudioSink.InitializationException var5) {
         if (this.configuration.bufferSize > 1000000) {
            DefaultAudioSink.Configuration var2 = this.configuration.copyWithBufferSize(1000000);

            try {
               AudioTrack var3 = this.buildAudioTrack(var2);
               this.configuration = var2;
               return var3;
            } catch (AudioSink.InitializationException var4) {
               var5.addSuppressed(var4);
            }
         }

         this.maybeDisableOffload();
         throw var5;
      }
   }

   // $VF: Irreducible bytecode was duplicated to produce valid code
   private boolean drainToEndOfStream() throws AudioSink.WriteException {
      boolean var1;
      if (this.drainingAudioProcessorIndex == -1) {
         this.drainingAudioProcessorIndex = 0;
         var1 = true;
      } else {
         var1 = false;
      }

      while (true) {
         int var2 = this.drainingAudioProcessorIndex;
         AudioProcessor[] var3 = this.activeAudioProcessors;
         if (var2 >= var3.length) {
            ByteBuffer var5 = this.outputBuffer;
            if (var5 != null) {
               this.writeBuffer(var5, -9223372036854775807L);
               if (this.outputBuffer != null) {
                  return false;
               }
            }

            this.drainingAudioProcessorIndex = -1;
            return true;
         }

         AudioProcessor var4 = var3[var2];
         if (var1) {
            var4.queueEndOfStream();
         }

         this.processBuffers(-9223372036854775807L);
         if (!var4.isEnded()) {
            return false;
         }

         this.drainingAudioProcessorIndex++;
         var1 = true;
      }
   }

   private void flushAudioProcessors() {
      int var1 = 0;

      while (true) {
         AudioProcessor[] var2 = this.activeAudioProcessors;
         if (var1 >= var2.length) {
            return;
         }

         AudioProcessor var3 = var2[var1];
         var3.flush();
         this.outputBuffers[var1] = var3.getOutput();
         var1++;
      }
   }

   private static AudioFormat getAudioFormat(int var0, int var1, int var2) {
      return new android.media.AudioFormat.Builder().setSampleRate(var0).setChannelMask(var1).setEncoding(var2).build();
   }

   private PlaybackParameters getAudioProcessorPlaybackParameters() {
      return this.getMediaPositionParameters().playbackParameters;
   }

   private static int getAudioTrackMinBufferSize(int var0, int var1, int var2) {
      var0 = AudioTrack.getMinBufferSize(var0, var1, var2);
      boolean var3;
      if (var0 != -2) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkState(var3);
      return var0;
   }

   private static int getChannelConfigForPassthrough(int var0) {
      int var1 = var0;
      if (Util.SDK_INT <= 28) {
         if (var0 == 7) {
            var1 = 8;
         } else {
            label24: {
               if (var0 != 3 && var0 != 4) {
                  var1 = var0;
                  if (var0 != 5) {
                     break label24;
                  }
               }

               var1 = 6;
            }
         }
      }

      var0 = var1;
      if (Util.SDK_INT <= 26) {
         var0 = var1;
         if ("fugu".equals(Util.DEVICE)) {
            var0 = var1;
            if (var1 == 1) {
               var0 = 2;
            }
         }
      }

      return Util.getAudioTrackChannelConfig(var0);
   }

   private static Pair<Integer, Integer> getEncodingAndChannelConfigForPassthrough(Format var0, AudioCapabilities var1) {
      int var4 = MimeTypes.getEncoding((String)Assertions.checkNotNull(var0.sampleMimeType), var0.codecs);
      int var3 = 6;
      boolean var2;
      if (var4 != 5 && var4 != 6 && var4 != 18 && var4 != 17 && var4 != 7 && var4 != 8 && var4 != 14) {
         var2 = 0;
      } else {
         var2 = 1;
      }

      if (!var2) {
         return null;
      } else {
         if (var4 == 18 && !var1.supportsEncoding(18)) {
            var2 = 6;
         } else {
            var2 = var4;
            if (var4 == 8) {
               var2 = var4;
               if (!var1.supportsEncoding(8)) {
                  var2 = 7;
               }
            }
         }

         if (!var1.supportsEncoding(var2)) {
            return null;
         } else {
            if (var2 == 18) {
               if (Util.SDK_INT >= 29) {
                  if (var0.sampleRate != -1) {
                     var3 = var0.sampleRate;
                  } else {
                     var3 = 48000;
                  }

                  var4 = getMaxSupportedChannelCountForPassthroughV29(18, var3);
                  var3 = var4;
                  if (var4 == 0) {
                     Log.w("DefaultAudioSink", "E-AC3 JOC encoding supported but no channel count supported");
                     return null;
                  }
               }
            } else {
               var4 = var0.channelCount;
               var3 = var4;
               if (var4 > var1.getMaxChannelCount()) {
                  return null;
               }
            }

            var3 = getChannelConfigForPassthrough(var3);
            return var3 == 0 ? null : Pair.create(var2, var3);
         }
      }
   }

   private static int getFramesPerEncodedSample(int var0, ByteBuffer var1) {
      switch (var0) {
         case 5:
         case 6:
         case 18:
            return Ac3Util.parseAc3SyncframeAudioSampleCount(var1);
         case 7:
         case 8:
            return DtsUtil.parseDtsAudioSampleCount(var1);
         case 9:
            var0 = MpegAudioUtil.parseMpegAudioFrameSampleCount(Util.getBigEndianInt(var1, var1.position()));
            if (var0 != -1) {
               return var0;
            }

            throw new IllegalArgumentException();
         case 10:
            return 1024;
         case 11:
         case 12:
            return 2048;
         case 13:
         default:
            StringBuilder var5 = new StringBuilder(38);
            var5.append("Unexpected audio encoding: ");
            var5.append(var0);
            throw new IllegalStateException(var5.toString());
         case 14:
            var0 = Ac3Util.findTrueHdSyncframeOffset(var1);
            if (var0 == -1) {
               var0 = 0;
            } else {
               var0 = Ac3Util.parseTrueHdSyncframeAudioSampleCount(var1, var0) * 16;
            }

            return var0;
         case 15:
            return 512;
         case 16:
            return 1024;
         case 17:
            return Ac4Util.parseAc4SyncframeAudioSampleCount(var1);
      }
   }

   private static int getMaxSupportedChannelCountForPassthroughV29(int var0, int var1) {
      android.media.AudioAttributes var3 = new android.media.AudioAttributes.Builder().setUsage(1).setContentType(3).build();

      for (int var2 = 8; var2 > 0; var2--) {
         if (AudioTrack.isDirectPlaybackSupported(
            new android.media.AudioFormat.Builder().setEncoding(var0).setSampleRate(var1).setChannelMask(Util.getAudioTrackChannelConfig(var2)).build(), var3
         )) {
            return var2;
         }
      }

      return 0;
   }

   private DefaultAudioSink.MediaPositionParameters getMediaPositionParameters() {
      DefaultAudioSink.MediaPositionParameters var1 = this.afterDrainParameters;
      if (var1 == null) {
         if (!this.mediaPositionParametersCheckpoints.isEmpty()) {
            var1 = this.mediaPositionParametersCheckpoints.getLast();
         } else {
            var1 = this.mediaPositionParameters;
         }
      }

      return var1;
   }

   private int getOffloadedPlaybackSupport(AudioFormat var1, android.media.AudioAttributes var2) {
      if (Util.SDK_INT >= 31) {
         return AudioManager.getPlaybackOffloadSupport(var1, var2);
      } else if (!AudioManager.isOffloadedPlaybackSupported(var1, var2)) {
         return 0;
      } else {
         return Util.SDK_INT == 30 && Util.MODEL.startsWith("Pixel") ? 2 : 1;
      }
   }

   private long getSubmittedFrames() {
      long var1;
      if (this.configuration.outputMode == 0) {
         var1 = this.submittedPcmBytes / (long)this.configuration.inputPcmFrameSize;
      } else {
         var1 = this.submittedEncodedFrames;
      }

      return var1;
   }

   private long getWrittenFrames() {
      long var1;
      if (this.configuration.outputMode == 0) {
         var1 = this.writtenPcmBytes / (long)this.configuration.outputPcmFrameSize;
      } else {
         var1 = this.writtenEncodedFrames;
      }

      return var1;
   }

   private void initializeAudioTrack() throws AudioSink.InitializationException {
      this.releasingConditionVariable.block();
      AudioTrack var2 = this.buildAudioTrackWithRetry();
      this.audioTrack = var2;
      if (isOffloadedPlayback(var2)) {
         this.registerStreamEventCallbackV29(this.audioTrack);
         if (this.offloadMode != 3) {
            this.audioTrack.setOffloadDelayPadding(this.configuration.inputFormat.encoderDelay, this.configuration.inputFormat.encoderPadding);
         }
      }

      if (Util.SDK_INT >= 31) {
         PlayerId var4 = this.playerId;
         if (var4 != null) {
            DefaultAudioSink.Api31.setLogSessionIdOnAudioTrack(this.audioTrack, var4);
         }
      }

      this.audioSessionId = this.audioTrack.getAudioSessionId();
      AudioTrackPositionTracker var3 = this.audioTrackPositionTracker;
      var2 = this.audioTrack;
      boolean var1;
      if (this.configuration.outputMode == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      var3.setAudioTrack(var2, var1, this.configuration.outputEncoding, this.configuration.outputPcmFrameSize, this.configuration.bufferSize);
      this.setVolumeInternal();
      if (this.auxEffectInfo.effectId != 0) {
         this.audioTrack.attachAuxEffect(this.auxEffectInfo.effectId);
         this.audioTrack.setAuxEffectSendLevel(this.auxEffectInfo.sendLevel);
      }

      this.startMediaTimeUsNeedsInit = true;
   }

   private static boolean isAudioTrackDeadObject(int var0) {
      boolean var1;
      if ((Util.SDK_INT < 24 || var0 != -6) && var0 != -32) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private boolean isAudioTrackInitialized() {
      boolean var1;
      if (this.audioTrack != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isOffloadedPlayback(AudioTrack var0) {
      boolean var1;
      if (Util.SDK_INT >= 29 && var0.isOffloadedPlayback()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isPassthroughPlaybackSupported(Format var0, AudioCapabilities var1) {
      boolean var2;
      if (getEncodingAndChannelConfigForPassthrough(var0, var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private void maybeDisableOffload() {
      if (this.configuration.outputModeIsOffload()) {
         this.offloadDisabledUntilNextConfiguration = true;
      }
   }

   private void playPendingData() {
      if (!this.stoppedAudioTrack) {
         this.stoppedAudioTrack = true;
         this.audioTrackPositionTracker.handleEndOfStream(this.getWrittenFrames());
         this.audioTrack.stop();
         this.bytesUntilNextAvSync = 0;
      }
   }

   private void processBuffers(long var1) throws AudioSink.WriteException {
      int var4 = this.activeAudioProcessors.length;
      int var3 = var4;

      while (var3 >= 0) {
         ByteBuffer var5;
         if (var3 > 0) {
            var5 = this.outputBuffers[var3 - 1];
         } else {
            var5 = this.inputBuffer;
            if (var5 == null) {
               var5 = AudioProcessor.EMPTY_BUFFER;
            }
         }

         if (var3 == var4) {
            this.writeBuffer(var5, var1);
         } else {
            AudioProcessor var6 = this.activeAudioProcessors[var3];
            if (var3 > this.drainingAudioProcessorIndex) {
               var6.queueInput(var5);
            }

            ByteBuffer var7 = var6.getOutput();
            this.outputBuffers[var3] = var7;
            if (var7.hasRemaining()) {
               var3++;
               continue;
            }
         }

         if (var5.hasRemaining()) {
            return;
         }

         var3--;
      }
   }

   private void registerStreamEventCallbackV29(AudioTrack var1) {
      if (this.offloadStreamEventCallbackV29 == null) {
         this.offloadStreamEventCallbackV29 = new DefaultAudioSink.StreamEventCallbackV29(this);
      }

      this.offloadStreamEventCallbackV29.register(var1);
   }

   private void resetSinkStateForFlush() {
      this.submittedPcmBytes = 0L;
      this.submittedEncodedFrames = 0L;
      this.writtenPcmBytes = 0L;
      this.writtenEncodedFrames = 0L;
      this.isWaitingForOffloadEndOfStreamHandled = false;
      this.framesPerEncodedSample = 0;
      this.mediaPositionParameters = new DefaultAudioSink.MediaPositionParameters(
         this.getAudioProcessorPlaybackParameters(), this.getSkipSilenceEnabled(), 0L, 0L
      );
      this.startMediaTimeUs = 0L;
      this.afterDrainParameters = null;
      this.mediaPositionParametersCheckpoints.clear();
      this.inputBuffer = null;
      this.inputBufferAccessUnitCount = 0;
      this.outputBuffer = null;
      this.stoppedAudioTrack = false;
      this.handledEndOfStream = false;
      this.drainingAudioProcessorIndex = -1;
      this.avSyncHeader = null;
      this.bytesUntilNextAvSync = 0;
      this.trimmingAudioProcessor.resetTrimmedFrameCount();
      this.flushAudioProcessors();
   }

   private void setAudioProcessorPlaybackParametersAndSkipSilence(PlaybackParameters var1, boolean var2) {
      DefaultAudioSink.MediaPositionParameters var3 = this.getMediaPositionParameters();
      if (!var1.equals(var3.playbackParameters) || var2 != var3.skipSilence) {
         DefaultAudioSink.MediaPositionParameters var4 = new DefaultAudioSink.MediaPositionParameters(var1, var2, -9223372036854775807L, -9223372036854775807L);
         if (this.isAudioTrackInitialized()) {
            this.afterDrainParameters = var4;
         } else {
            this.mediaPositionParameters = var4;
         }
      }
   }

   private void setAudioTrackPlaybackParametersV23(PlaybackParameters var1) {
      PlaybackParameters var2 = var1;
      if (this.isAudioTrackInitialized()) {
         PlaybackParams var4 = new PlaybackParams().allowDefaults().setSpeed(var1.speed).setPitch(var1.pitch).setAudioFallbackMode(2);

         try {
            this.audioTrack.setPlaybackParams(var4);
         } catch (IllegalArgumentException var3) {
            Log.w("DefaultAudioSink", "Failed to set playback params", var3);
         }

         var2 = new PlaybackParameters(this.audioTrack.getPlaybackParams().getSpeed(), this.audioTrack.getPlaybackParams().getPitch());
         this.audioTrackPositionTracker.setAudioTrackPlaybackSpeed(var2.speed);
      }

      this.audioTrackPlaybackParameters = var2;
   }

   private void setVolumeInternal() {
      if (this.isAudioTrackInitialized()) {
         if (Util.SDK_INT >= 21) {
            setVolumeInternalV21(this.audioTrack, this.volume);
         } else {
            setVolumeInternalV3(this.audioTrack, this.volume);
         }
      }
   }

   private static void setVolumeInternalV21(AudioTrack var0, float var1) {
      var0.setVolume(var1);
   }

   private static void setVolumeInternalV3(AudioTrack var0, float var1) {
      var0.setStereoVolume(var1, var1);
   }

   private void setupAudioProcessors() {
      AudioProcessor[] var4 = this.configuration.availableAudioProcessors;
      ArrayList var5 = new ArrayList();

      for (AudioProcessor var3 : var4) {
         if (var3.isActive()) {
            var5.add(var3);
         } else {
            var3.flush();
         }
      }

      int var6 = var5.size();
      this.activeAudioProcessors = var5.toArray(new AudioProcessor[var6]);
      this.outputBuffers = new ByteBuffer[var6];
      this.flushAudioProcessors();
   }

   private boolean shouldApplyAudioProcessorPlaybackParameters() {
      boolean var1;
      if (!this.tunneling
         && "audio/raw".equals(this.configuration.inputFormat.sampleMimeType)
         && !this.shouldUseFloatOutput(this.configuration.inputFormat.pcmEncoding)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private boolean shouldUseFloatOutput(int var1) {
      boolean var2;
      if (this.enableFloatOutput && Util.isEncodingHighResolutionPcm(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean useOffloadedPlayback(Format var1, AudioAttributes var2) {
      int var3 = Util.SDK_INT;
      boolean var6 = false;
      boolean var5 = var6;
      if (var3 >= 29) {
         if (this.offloadMode == 0) {
            var5 = var6;
         } else {
            int var4 = MimeTypes.getEncoding((String)Assertions.checkNotNull(var1.sampleMimeType), var1.codecs);
            if (var4 == 0) {
               return false;
            }

            var3 = Util.getAudioTrackChannelConfig(var1.channelCount);
            if (var3 == 0) {
               return false;
            }

            var3 = this.getOffloadedPlaybackSupport(getAudioFormat(var1.sampleRate, var3, var4), var2.getAudioAttributesV21());
            var5 = var6;
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 == 2) {
                     return true;
                  }

                  throw new IllegalStateException();
               }

               boolean var9;
               if (var1.encoderDelay == 0 && var1.encoderPadding == 0) {
                  var9 = false;
               } else {
                  var9 = true;
               }

               boolean var10;
               if (this.offloadMode == 1) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               if (var9 && var10) {
                  return var6;
               }

               var5 = true;
            }
         }
      }

      return var5;
   }

   private void writeBuffer(ByteBuffer var1, long var2) throws AudioSink.WriteException {
      if (var1.hasRemaining()) {
         ByteBuffer var9 = this.outputBuffer;
         boolean var8 = true;
         if (var9 != null) {
            boolean var7;
            if (var9 == var1) {
               var7 = true;
            } else {
               var7 = false;
            }

            Assertions.checkArgument(var7);
         } else {
            this.outputBuffer = var1;
            if (Util.SDK_INT < 21) {
               int var5 = var1.remaining();
               byte[] var20 = this.preV21OutputBuffer;
               if (var20 == null || var20.length < var5) {
                  this.preV21OutputBuffer = new byte[var5];
               }

               int var4 = var1.position();
               var1.get(this.preV21OutputBuffer, 0, var5);
               ((Buffer)var1).position(var4);
               this.preV21OutputBufferOffset = 0;
            }
         }

         int var6 = var1.remaining();
         int var15;
         if (Util.SDK_INT < 21) {
            var15 = this.audioTrackPositionTracker.getAvailableBufferSize(this.writtenPcmBytes);
            if (var15 > 0) {
               var15 = Math.min(var6, var15);
               int var16 = this.audioTrack.write(this.preV21OutputBuffer, this.preV21OutputBufferOffset, var15);
               var15 = var16;
               if (var16 > 0) {
                  this.preV21OutputBufferOffset += var16;
                  ((Buffer)var1).position(var1.position() + var16);
                  var15 = var16;
               }
            } else {
               var15 = 0;
            }
         } else if (this.tunneling) {
            boolean var17;
            if (var2 != -9223372036854775807L) {
               var17 = true;
            } else {
               var17 = false;
            }

            Assertions.checkState(var17);
            var15 = this.writeNonBlockingWithAvSyncV21(this.audioTrack, var1, var6, var2);
         } else {
            var15 = writeNonBlockingV21(this.audioTrack, var1, var6);
         }

         this.lastFeedElapsedRealtimeMs = SystemClock.elapsedRealtime();
         if (var15 < 0) {
            boolean var19 = isAudioTrackDeadObject(var15);
            if (var19) {
               this.maybeDisableOffload();
            }

            AudioSink.WriteException var21 = new AudioSink.WriteException(var15, this.configuration.inputFormat, var19);
            AudioSink.Listener var10 = this.listener;
            if (var10 != null) {
               var10.onAudioSinkError(var21);
            }

            if (!var21.isRecoverable) {
               this.writeExceptionPendingExceptionHolder.throwExceptionIfDeadlineIsReached(var21);
            } else {
               throw var21;
            }
         } else {
            this.writeExceptionPendingExceptionHolder.clear();
            if (isOffloadedPlayback(this.audioTrack)) {
               var2 = this.writtenEncodedFrames;
               if (var2 > 0L) {
                  this.isWaitingForOffloadEndOfStreamHandled = false;
               }

               if (this.playing && this.listener != null && var15 < var6 && !this.isWaitingForOffloadEndOfStreamHandled) {
                  var2 = this.audioTrackPositionTracker.getPendingBufferDurationMs(var2);
                  this.listener.onOffloadBufferFull(var2);
               }
            }

            if (this.configuration.outputMode == 0) {
               this.writtenPcmBytes += (long)var15;
            }

            if (var15 == var6) {
               if (this.configuration.outputMode != 0) {
                  boolean var18;
                  if (var1 == this.inputBuffer) {
                     var18 = var8;
                  } else {
                     var18 = false;
                  }

                  Assertions.checkState(var18);
                  this.writtenEncodedFrames = this.writtenEncodedFrames + (long)(this.framesPerEncodedSample * this.inputBufferAccessUnitCount);
               }

               this.outputBuffer = null;
            }
         }
      }
   }

   private static int writeNonBlockingV21(AudioTrack var0, ByteBuffer var1, int var2) {
      return var0.write(var1, var2, 1);
   }

   private int writeNonBlockingWithAvSyncV21(AudioTrack var1, ByteBuffer var2, int var3, long var4) {
      if (Util.SDK_INT >= 26) {
         return var1.write(var2, var3, 1, var4 * 1000L);
      } else {
         if (this.avSyncHeader == null) {
            ByteBuffer var8 = ByteBuffer.allocate(16);
            this.avSyncHeader = var8;
            var8.order(ByteOrder.BIG_ENDIAN);
            this.avSyncHeader.putInt(1431633921);
         }

         if (this.bytesUntilNextAvSync == 0) {
            this.avSyncHeader.putInt(4, var3);
            this.avSyncHeader.putLong(8, var4 * 1000L);
            ((Buffer)this.avSyncHeader).position(0);
            this.bytesUntilNextAvSync = var3;
         }

         int var6 = this.avSyncHeader.remaining();
         if (var6 > 0) {
            int var7 = var1.write(this.avSyncHeader, var6, 1);
            if (var7 < 0) {
               this.bytesUntilNextAvSync = 0;
               return var7;
            }

            if (var7 < var6) {
               return 0;
            }
         }

         var3 = writeNonBlockingV21(var1, var2, var3);
         if (var3 < 0) {
            this.bytesUntilNextAvSync = 0;
            return var3;
         } else {
            this.bytesUntilNextAvSync -= var3;
            return var3;
         }
      }
   }

   @Override
   public void configure(Format var1, int var2, int[] var3) throws AudioSink.ConfigurationException {
      int var8;
      int var9;
      int var10;
      int var11;
      AudioProcessor[] var20;
      byte var25;
      int var26;
      if ("audio/raw".equals(var1.sampleMimeType)) {
         Assertions.checkArgument(Util.isEncodingLinearPcm(var1.pcmEncoding));
         var9 = Util.getPcmFrameSize(var1.pcmEncoding, var1.channelCount);
         AudioProcessor[] var13;
         if (this.shouldUseFloatOutput(var1.pcmEncoding)) {
            var13 = this.toFloatPcmAvailableAudioProcessors;
         } else {
            var13 = this.toIntPcmAvailableAudioProcessors;
         }

         this.trimmingAudioProcessor.setTrimFrameCount(var1.encoderDelay, var1.encoderPadding);
         if (Util.SDK_INT < 21 && var1.channelCount == 8 && var3 == null) {
            int[] var14 = new int[6];
            var25 = 0;

            while (true) {
               var3 = var14;
               if (var25 >= 6) {
                  break;
               }

               var14[var25] = var25++;
            }
         }

         this.channelMappingAudioProcessor.setChannelMap(var3);
         AudioProcessor.AudioFormat var19 = new AudioProcessor.AudioFormat(var1.sampleRate, var1.channelCount, var1.pcmEncoding);

         for (AudioProcessor var15 : var13) {
            boolean var12;
            AudioProcessor.AudioFormat var32;
            try {
               var32 = var15.configure(var19);
               var12 = var15.isActive();
            } catch (AudioProcessor.UnhandledAudioFormatException var16) {
               throw new AudioSink.ConfigurationException(var16, var1);
            }

            if (var12) {
               var19 = var32;
            }
         }

         var26 = var19.encoding;
         var11 = var19.sampleRate;
         var8 = Util.getAudioTrackChannelConfig(var19.channelCount);
         var10 = Util.getPcmFrameSize(var26, var19.channelCount);
         var20 = var13;
         var25 = 0;
      } else {
         var20 = new AudioProcessor[0];
         var11 = var1.sampleRate;
         if (this.useOffloadedPlayback(var1, this.audioAttributes)) {
            var26 = MimeTypes.getEncoding((String)Assertions.checkNotNull(var1.sampleMimeType), var1.codecs);
            var8 = Util.getAudioTrackChannelConfig(var1.channelCount);
            var25 = 1;
         } else {
            Pair var27 = getEncodingAndChannelConfigForPassthrough(var1, this.audioCapabilities);
            if (var27 == null) {
               String var31 = String.valueOf(var1);
               StringBuilder var23 = new StringBuilder(String.valueOf(var31).length() + 37);
               var23.append("Unable to configure passthrough for: ");
               var23.append(var31);
               throw new AudioSink.ConfigurationException(var23.toString(), var1);
            }

            var26 = (Integer)var27.first;
            var8 = (Integer)var27.second;
            var25 = 2;
         }

         var9 = -1;
         var10 = -1;
      }

      if (var2 == 0) {
         DefaultAudioSink.AudioTrackBufferSizeProvider var28 = this.audioTrackBufferSizeProvider;
         var2 = getAudioTrackMinBufferSize(var11, var8, var26);
         double var4;
         if (this.enableAudioTrackPlaybackParams) {
            var4 = 8.0;
         } else {
            var4 = 1.0;
         }

         var2 = var28.getBufferSizeInBytes(var2, var26, var25, var10, var11, var4);
      }

      if (var26 != 0) {
         if (var8 != 0) {
            this.offloadDisabledUntilNextConfiguration = false;
            DefaultAudioSink.Configuration var17 = new DefaultAudioSink.Configuration(var1, var9, var25, var10, var11, var8, var26, var2, var20);
            if (this.isAudioTrackInitialized()) {
               this.pendingConfiguration = var17;
            } else {
               this.configuration = var17;
            }
         } else {
            String var30 = String.valueOf(var1);
            StringBuilder var22 = new StringBuilder(String.valueOf(var30).length() + 54);
            var22.append("Invalid output channel config (mode=");
            var22.append(var25);
            var22.append(") for: ");
            var22.append(var30);
            throw new AudioSink.ConfigurationException(var22.toString(), var1);
         }
      } else {
         String var21 = String.valueOf(var1);
         StringBuilder var29 = new StringBuilder(String.valueOf(var21).length() + 48);
         var29.append("Invalid output encoding (mode=");
         var29.append(var25);
         var29.append(") for: ");
         var29.append(var21);
         throw new AudioSink.ConfigurationException(var29.toString(), var1);
      }
   }

   @Override
   public void disableTunneling() {
      if (this.tunneling) {
         this.tunneling = false;
         this.flush();
      }
   }

   @Override
   public void enableTunnelingV21() {
      boolean var1;
      if (Util.SDK_INT >= 21) {
         var1 = true;
      } else {
         var1 = false;
      }

      Assertions.checkState(var1);
      Assertions.checkState(this.externalAudioSessionIdProvided);
      if (!this.tunneling) {
         this.tunneling = true;
         this.flush();
      }
   }

   @Override
   public void experimentalFlushWithoutAudioTrackRelease() {
      if (Util.SDK_INT < 25) {
         this.flush();
      } else {
         this.writeExceptionPendingExceptionHolder.clear();
         this.initializationExceptionPendingExceptionHolder.clear();
         if (this.isAudioTrackInitialized()) {
            this.resetSinkStateForFlush();
            if (this.audioTrackPositionTracker.isPlaying()) {
               this.audioTrack.pause();
            }

            this.audioTrack.flush();
            this.audioTrackPositionTracker.reset();
            AudioTrackPositionTracker var2 = this.audioTrackPositionTracker;
            AudioTrack var3 = this.audioTrack;
            boolean var1;
            if (this.configuration.outputMode == 2) {
               var1 = true;
            } else {
               var1 = false;
            }

            var2.setAudioTrack(var3, var1, this.configuration.outputEncoding, this.configuration.outputPcmFrameSize, this.configuration.bufferSize);
            this.startMediaTimeUsNeedsInit = true;
         }
      }
   }

   @Override
   public void flush() {
      if (this.isAudioTrackInitialized()) {
         this.resetSinkStateForFlush();
         if (this.audioTrackPositionTracker.isPlaying()) {
            this.audioTrack.pause();
         }

         if (isOffloadedPlayback(this.audioTrack)) {
            ((DefaultAudioSink.StreamEventCallbackV29)Assertions.checkNotNull(this.offloadStreamEventCallbackV29)).unregister(this.audioTrack);
         }

         AudioTrack var2 = this.audioTrack;
         this.audioTrack = null;
         if (Util.SDK_INT < 21 && !this.externalAudioSessionIdProvided) {
            this.audioSessionId = 0;
         }

         DefaultAudioSink.Configuration var1 = this.pendingConfiguration;
         if (var1 != null) {
            this.configuration = var1;
            this.pendingConfiguration = null;
         }

         this.audioTrackPositionTracker.reset();
         this.releasingConditionVariable.close();
         (new Thread(this, "ExoPlayer:AudioTrackReleaseThread", var2) {
            final DefaultAudioSink this$0;
            final AudioTrack val$toRelease;

            {
               this.this$0 = var1;
               this.val$toRelease = var3;
            }

            @Override
            public void run() {
               try {
                  this.val$toRelease.flush();
                  this.val$toRelease.release();
               } finally {
                  this.this$0.releasingConditionVariable.open();
               }
            }
         }).start();
      }

      this.writeExceptionPendingExceptionHolder.clear();
      this.initializationExceptionPendingExceptionHolder.clear();
   }

   @Override
   public AudioAttributes getAudioAttributes() {
      return this.audioAttributes;
   }

   @Override
   public long getCurrentPositionUs(boolean var1) {
      return this.isAudioTrackInitialized() && !this.startMediaTimeUsNeedsInit
         ? this.applySkipping(
            this.applyMediaPositionParameters(
               Math.min(this.audioTrackPositionTracker.getCurrentPositionUs(var1), this.configuration.framesToDurationUs(this.getWrittenFrames()))
            )
         )
         : Long.MIN_VALUE;
   }

   @Override
   public int getFormatSupport(Format var1) {
      if ("audio/raw".equals(var1.sampleMimeType)) {
         if (!Util.isEncodingLinearPcm(var1.pcmEncoding)) {
            int var2 = var1.pcmEncoding;
            StringBuilder var3 = new StringBuilder(33);
            var3.append("Invalid PCM encoding: ");
            var3.append(var2);
            Log.w("DefaultAudioSink", var3.toString());
            return 0;
         } else {
            return var1.pcmEncoding == 2 || this.enableFloatOutput && var1.pcmEncoding == 4 ? 2 : 1;
         }
      } else if (!this.offloadDisabledUntilNextConfiguration && this.useOffloadedPlayback(var1, this.audioAttributes)) {
         return 2;
      } else {
         return isPassthroughPlaybackSupported(var1, this.audioCapabilities) ? 2 : 0;
      }
   }

   @Override
   public PlaybackParameters getPlaybackParameters() {
      PlaybackParameters var1;
      if (this.enableAudioTrackPlaybackParams) {
         var1 = this.audioTrackPlaybackParameters;
      } else {
         var1 = this.getAudioProcessorPlaybackParameters();
      }

      return var1;
   }

   @Override
   public boolean getSkipSilenceEnabled() {
      return this.getMediaPositionParameters().skipSilence;
   }

   @Override
   public boolean handleBuffer(ByteBuffer var1, long var2, int var4) throws AudioSink.InitializationException, AudioSink.WriteException {
      ByteBuffer var9 = this.inputBuffer;
      boolean var8;
      if (var9 != null && var1 != var9) {
         var8 = false;
      } else {
         var8 = true;
      }

      Assertions.checkArgument(var8);
      if (this.pendingConfiguration != null) {
         if (!this.drainToEndOfStream()) {
            return false;
         }

         if (!this.pendingConfiguration.canReuseAudioTrack(this.configuration)) {
            this.playPendingData();
            if (this.hasPendingData()) {
               return false;
            }

            this.flush();
         } else {
            this.configuration = this.pendingConfiguration;
            this.pendingConfiguration = null;
            if (isOffloadedPlayback(this.audioTrack) && this.offloadMode != 3) {
               this.audioTrack.setOffloadEndOfStream();
               this.audioTrack.setOffloadDelayPadding(this.configuration.inputFormat.encoderDelay, this.configuration.inputFormat.encoderPadding);
               this.isWaitingForOffloadEndOfStreamHandled = true;
            }
         }

         this.applyAudioProcessorPlaybackParametersAndSkipSilence(var2);
      }

      if (!this.isAudioTrackInitialized()) {
         try {
            this.initializeAudioTrack();
         } catch (AudioSink.InitializationException var10) {
            if (!var10.isRecoverable) {
               this.initializationExceptionPendingExceptionHolder.throwExceptionIfDeadlineIsReached(var10);
               return false;
            }

            throw var10;
         }
      }

      this.initializationExceptionPendingExceptionHolder.clear();
      if (this.startMediaTimeUsNeedsInit) {
         this.startMediaTimeUs = Math.max(0L, var2);
         this.startMediaTimeUsNeedsSync = false;
         this.startMediaTimeUsNeedsInit = false;
         if (this.enableAudioTrackPlaybackParams && Util.SDK_INT >= 23) {
            this.setAudioTrackPlaybackParametersV23(this.audioTrackPlaybackParameters);
         }

         this.applyAudioProcessorPlaybackParametersAndSkipSilence(var2);
         if (this.playing) {
            this.play();
         }
      }

      if (!this.audioTrackPositionTracker.mayHandleBuffer(this.getWrittenFrames())) {
         return false;
      } else {
         if (this.inputBuffer == null) {
            if (var1.order() == ByteOrder.LITTLE_ENDIAN) {
               var8 = true;
            } else {
               var8 = false;
            }

            Assertions.checkArgument(var8);
            if (!var1.hasRemaining()) {
               return true;
            }

            if (this.configuration.outputMode != 0 && this.framesPerEncodedSample == 0) {
               int var5 = getFramesPerEncodedSample(this.configuration.outputEncoding, var1);
               this.framesPerEncodedSample = var5;
               if (var5 == 0) {
                  return true;
               }
            }

            if (this.afterDrainParameters != null) {
               if (!this.drainToEndOfStream()) {
                  return false;
               }

               this.applyAudioProcessorPlaybackParametersAndSkipSilence(var2);
               this.afterDrainParameters = null;
            }

            long var6 = this.startMediaTimeUs
               + this.configuration.inputFramesToDurationUs(this.getSubmittedFrames() - this.trimmingAudioProcessor.getTrimmedFrameCount());
            if (!this.startMediaTimeUsNeedsSync && Math.abs(var6 - var2) > 200000L) {
               this.listener.onAudioSinkError(new AudioSink.UnexpectedDiscontinuityException(var2, var6));
               this.startMediaTimeUsNeedsSync = true;
            }

            if (this.startMediaTimeUsNeedsSync) {
               if (!this.drainToEndOfStream()) {
                  return false;
               }

               var6 = var2 - var6;
               this.startMediaTimeUs += var6;
               this.startMediaTimeUsNeedsSync = false;
               this.applyAudioProcessorPlaybackParametersAndSkipSilence(var2);
               AudioSink.Listener var13 = this.listener;
               if (var13 != null && var6 != 0L) {
                  var13.onPositionDiscontinuity();
               }
            }

            if (this.configuration.outputMode == 0) {
               this.submittedPcmBytes = this.submittedPcmBytes + (long)var1.remaining();
            } else {
               this.submittedEncodedFrames = this.submittedEncodedFrames + (long)(this.framesPerEncodedSample * var4);
            }

            this.inputBuffer = var1;
            this.inputBufferAccessUnitCount = var4;
         }

         this.processBuffers(var2);
         if (!this.inputBuffer.hasRemaining()) {
            this.inputBuffer = null;
            this.inputBufferAccessUnitCount = 0;
            return true;
         } else if (this.audioTrackPositionTracker.isStalled(this.getWrittenFrames())) {
            Log.w("DefaultAudioSink", "Resetting stalled audio track");
            this.flush();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public void handleDiscontinuity() {
      this.startMediaTimeUsNeedsSync = true;
   }

   @Override
   public boolean hasPendingData() {
      boolean var1;
      if (this.isAudioTrackInitialized() && this.audioTrackPositionTracker.hasPendingData(this.getWrittenFrames())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isEnded() {
      boolean var1;
      if (!this.isAudioTrackInitialized() || this.handledEndOfStream && !this.hasPendingData()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public void pause() {
      this.playing = false;
      if (this.isAudioTrackInitialized() && this.audioTrackPositionTracker.pause()) {
         this.audioTrack.pause();
      }
   }

   @Override
   public void play() {
      this.playing = true;
      if (this.isAudioTrackInitialized()) {
         this.audioTrackPositionTracker.start();
         this.audioTrack.play();
      }
   }

   @Override
   public void playToEndOfStream() throws AudioSink.WriteException {
      if (!this.handledEndOfStream && this.isAudioTrackInitialized() && this.drainToEndOfStream()) {
         this.playPendingData();
         this.handledEndOfStream = true;
      }
   }

   @Override
   public void reset() {
      this.flush();
      AudioProcessor[] var3 = this.toIntPcmAvailableAudioProcessors;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].reset();
      }

      var3 = this.toFloatPcmAvailableAudioProcessors;
      var2 = var3.length;

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4].reset();
      }

      this.playing = false;
      this.offloadDisabledUntilNextConfiguration = false;
   }

   @Override
   public void setAudioAttributes(AudioAttributes var1) {
      if (!this.audioAttributes.equals(var1)) {
         this.audioAttributes = var1;
         if (!this.tunneling) {
            this.flush();
         }
      }
   }

   @Override
   public void setAudioSessionId(int var1) {
      if (this.audioSessionId != var1) {
         this.audioSessionId = var1;
         boolean var2;
         if (var1 != 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.externalAudioSessionIdProvided = var2;
         this.flush();
      }
   }

   @Override
   public void setAuxEffectInfo(AuxEffectInfo var1) {
      if (!this.auxEffectInfo.equals(var1)) {
         int var3 = var1.effectId;
         float var2 = var1.sendLevel;
         if (this.audioTrack != null) {
            if (this.auxEffectInfo.effectId != var3) {
               this.audioTrack.attachAuxEffect(var3);
            }

            if (var3 != 0) {
               this.audioTrack.setAuxEffectSendLevel(var2);
            }
         }

         this.auxEffectInfo = var1;
      }
   }

   @Override
   public void setListener(AudioSink.Listener var1) {
      this.listener = var1;
   }

   @Override
   public void setPlaybackParameters(PlaybackParameters var1) {
      var1 = new PlaybackParameters(Util.constrainValue(var1.speed, 0.1F, 8.0F), Util.constrainValue(var1.pitch, 0.1F, 8.0F));
      if (this.enableAudioTrackPlaybackParams && Util.SDK_INT >= 23) {
         this.setAudioTrackPlaybackParametersV23(var1);
      } else {
         this.setAudioProcessorPlaybackParametersAndSkipSilence(var1, this.getSkipSilenceEnabled());
      }
   }

   @Override
   public void setPlayerId(PlayerId var1) {
      this.playerId = var1;
   }

   @Override
   public void setSkipSilenceEnabled(boolean var1) {
      this.setAudioProcessorPlaybackParametersAndSkipSilence(this.getAudioProcessorPlaybackParameters(), var1);
   }

   @Override
   public void setVolume(float var1) {
      if (this.volume != var1) {
         this.volume = var1;
         this.setVolumeInternal();
      }
   }

   @Override
   public boolean supportsFormat(Format var1) {
      boolean var2;
      if (this.getFormatSupport(var1) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static final class Api31 {
      public static void setLogSessionIdOnAudioTrack(AudioTrack var0, PlayerId var1) {
         LogSessionId var2 = var1.getLogSessionId();
         if (!var2.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            var0.setLogSessionId(var2);
         }
      }
   }

   public interface AudioProcessorChain {
      PlaybackParameters applyPlaybackParameters(PlaybackParameters var1);

      boolean applySkipSilenceEnabled(boolean var1);

      AudioProcessor[] getAudioProcessors();

      long getMediaDuration(long var1);

      long getSkippedOutputFrameCount();
   }

   interface AudioTrackBufferSizeProvider {
      DefaultAudioSink.AudioTrackBufferSizeProvider DEFAULT = new DefaultAudioTrackBufferSizeProvider.Builder().build();

      int getBufferSizeInBytes(int var1, int var2, int var3, int var4, int var5, double var6);
   }

   public static final class Builder {
      private AudioCapabilities audioCapabilities = AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES;
      private DefaultAudioSink.AudioProcessorChain audioProcessorChain;
      DefaultAudioSink.AudioTrackBufferSizeProvider audioTrackBufferSizeProvider;
      private boolean enableAudioTrackPlaybackParams;
      private boolean enableFloatOutput;
      private int offloadMode = 0;

      public Builder() {
         this.audioTrackBufferSizeProvider = DefaultAudioSink.AudioTrackBufferSizeProvider.DEFAULT;
      }

      public DefaultAudioSink build() {
         if (this.audioProcessorChain == null) {
            this.audioProcessorChain = new DefaultAudioSink.DefaultAudioProcessorChain();
         }

         return new DefaultAudioSink(this);
      }

      public DefaultAudioSink.Builder setAudioCapabilities(AudioCapabilities var1) {
         Assertions.checkNotNull(var1);
         this.audioCapabilities = var1;
         return this;
      }

      public DefaultAudioSink.Builder setAudioProcessorChain(DefaultAudioSink.AudioProcessorChain var1) {
         Assertions.checkNotNull(var1);
         this.audioProcessorChain = var1;
         return this;
      }

      public DefaultAudioSink.Builder setAudioProcessors(AudioProcessor[] var1) {
         Assertions.checkNotNull(var1);
         return this.setAudioProcessorChain(new DefaultAudioSink.DefaultAudioProcessorChain(var1));
      }

      public DefaultAudioSink.Builder setAudioTrackBufferSizeProvider(DefaultAudioSink.AudioTrackBufferSizeProvider var1) {
         this.audioTrackBufferSizeProvider = var1;
         return this;
      }

      public DefaultAudioSink.Builder setEnableAudioTrackPlaybackParams(boolean var1) {
         this.enableAudioTrackPlaybackParams = var1;
         return this;
      }

      public DefaultAudioSink.Builder setEnableFloatOutput(boolean var1) {
         this.enableFloatOutput = var1;
         return this;
      }

      public DefaultAudioSink.Builder setOffloadMode(int var1) {
         this.offloadMode = var1;
         return this;
      }
   }

   private static final class Configuration {
      public final AudioProcessor[] availableAudioProcessors;
      public final int bufferSize;
      public final Format inputFormat;
      public final int inputPcmFrameSize;
      public final int outputChannelConfig;
      public final int outputEncoding;
      public final int outputMode;
      public final int outputPcmFrameSize;
      public final int outputSampleRate;

      public Configuration(Format var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, AudioProcessor[] var9) {
         this.inputFormat = var1;
         this.inputPcmFrameSize = var2;
         this.outputMode = var3;
         this.outputPcmFrameSize = var4;
         this.outputSampleRate = var5;
         this.outputChannelConfig = var6;
         this.outputEncoding = var7;
         this.bufferSize = var8;
         this.availableAudioProcessors = var9;
      }

      private AudioTrack createAudioTrack(boolean var1, AudioAttributes var2, int var3) {
         if (Util.SDK_INT >= 29) {
            return this.createAudioTrackV29(var1, var2, var3);
         } else {
            return Util.SDK_INT >= 21 ? this.createAudioTrackV21(var1, var2, var3) : this.createAudioTrackV9(var2, var3);
         }
      }

      private AudioTrack createAudioTrackV21(boolean var1, AudioAttributes var2, int var3) {
         return new AudioTrack(
            getAudioTrackAttributesV21(var2, var1),
            DefaultAudioSink.getAudioFormat(this.outputSampleRate, this.outputChannelConfig, this.outputEncoding),
            this.bufferSize,
            1,
            var3
         );
      }

      private AudioTrack createAudioTrackV29(boolean var1, AudioAttributes var2, int var3) {
         AudioFormat var4 = DefaultAudioSink.getAudioFormat(this.outputSampleRate, this.outputChannelConfig, this.outputEncoding);
         android.media.AudioAttributes var6 = getAudioTrackAttributesV21(var2, var1);
         android.media.AudioTrack.Builder var7 = new android.media.AudioTrack.Builder().setAudioAttributes(var6).setAudioFormat(var4);
         var1 = true;
         android.media.AudioTrack.Builder var8 = var7.setTransferMode(1).setBufferSizeInBytes(this.bufferSize).setSessionId(var3);
         if (this.outputMode != 1) {
            var1 = false;
         }

         return var8.setOffloadedPlayback(var1).build();
      }

      private AudioTrack createAudioTrackV9(AudioAttributes var1, int var2) {
         int var3 = Util.getStreamTypeForAudioUsage(var1.usage);
         return var2 == 0
            ? new AudioTrack(var3, this.outputSampleRate, this.outputChannelConfig, this.outputEncoding, this.bufferSize, 1)
            : new AudioTrack(var3, this.outputSampleRate, this.outputChannelConfig, this.outputEncoding, this.bufferSize, 1, var2);
      }

      private static android.media.AudioAttributes getAudioTrackAttributesV21(AudioAttributes var0, boolean var1) {
         return var1 ? getAudioTrackTunnelingAttributesV21() : var0.getAudioAttributesV21();
      }

      private static android.media.AudioAttributes getAudioTrackTunnelingAttributesV21() {
         return new android.media.AudioAttributes.Builder().setContentType(3).setFlags(16).setUsage(1).build();
      }

      public AudioTrack buildAudioTrack(boolean var1, AudioAttributes var2, int var3) throws AudioSink.InitializationException {
         label23: {
            try {
               var8 = this.createAudioTrack(var1, var2, var3);
               break label23;
            } catch (UnsupportedOperationException var5) {
               var7 = var5;
            } catch (IllegalArgumentException var6) {
               var7 = var6;
            }

            throw new AudioSink.InitializationException(
               0, this.outputSampleRate, this.outputChannelConfig, this.bufferSize, this.inputFormat, this.outputModeIsOffload(), (Exception)var7
            );
         }

         var3 = var8.getState();
         if (var3 == 1) {
            return var8;
         } else {
            try {
               var8.release();
            } catch (Exception var4) {
            }

            throw new AudioSink.InitializationException(
               var3, this.outputSampleRate, this.outputChannelConfig, this.bufferSize, this.inputFormat, this.outputModeIsOffload(), null
            );
         }
      }

      public boolean canReuseAudioTrack(DefaultAudioSink.Configuration var1) {
         boolean var2;
         if (var1.outputMode == this.outputMode
            && var1.outputEncoding == this.outputEncoding
            && var1.outputSampleRate == this.outputSampleRate
            && var1.outputChannelConfig == this.outputChannelConfig
            && var1.outputPcmFrameSize == this.outputPcmFrameSize) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public DefaultAudioSink.Configuration copyWithBufferSize(int var1) {
         return new DefaultAudioSink.Configuration(
            this.inputFormat,
            this.inputPcmFrameSize,
            this.outputMode,
            this.outputPcmFrameSize,
            this.outputSampleRate,
            this.outputChannelConfig,
            this.outputEncoding,
            var1,
            this.availableAudioProcessors
         );
      }

      public long framesToDurationUs(long var1) {
         return var1 * 1000000L / (long)this.outputSampleRate;
      }

      public long inputFramesToDurationUs(long var1) {
         return var1 * 1000000L / (long)this.inputFormat.sampleRate;
      }

      public boolean outputModeIsOffload() {
         int var1 = this.outputMode;
         boolean var2 = true;
         if (var1 != 1) {
            var2 = false;
         }

         return var2;
      }
   }

   public static class DefaultAudioProcessorChain implements DefaultAudioSink.AudioProcessorChain {
      private final AudioProcessor[] audioProcessors;
      private final SilenceSkippingAudioProcessor silenceSkippingAudioProcessor;
      private final SonicAudioProcessor sonicAudioProcessor;

      public DefaultAudioProcessorChain(AudioProcessor... var1) {
         this(var1, new SilenceSkippingAudioProcessor(), new SonicAudioProcessor());
      }

      public DefaultAudioProcessorChain(AudioProcessor[] var1, SilenceSkippingAudioProcessor var2, SonicAudioProcessor var3) {
         AudioProcessor[] var4 = new AudioProcessor[var1.length + 2];
         this.audioProcessors = var4;
         System.arraycopy(var1, 0, var4, 0, var1.length);
         this.silenceSkippingAudioProcessor = var2;
         this.sonicAudioProcessor = var3;
         var4[var1.length] = var2;
         var4[var1.length + 1] = var3;
      }

      @Override
      public PlaybackParameters applyPlaybackParameters(PlaybackParameters var1) {
         this.sonicAudioProcessor.setSpeed(var1.speed);
         this.sonicAudioProcessor.setPitch(var1.pitch);
         return var1;
      }

      @Override
      public boolean applySkipSilenceEnabled(boolean var1) {
         this.silenceSkippingAudioProcessor.setEnabled(var1);
         return var1;
      }

      @Override
      public AudioProcessor[] getAudioProcessors() {
         return this.audioProcessors;
      }

      @Override
      public long getMediaDuration(long var1) {
         return this.sonicAudioProcessor.getMediaDuration(var1);
      }

      @Override
      public long getSkippedOutputFrameCount() {
         return this.silenceSkippingAudioProcessor.getSkippedFrames();
      }
   }

   public static final class InvalidAudioTrackTimestampException extends RuntimeException {
      private InvalidAudioTrackTimestampException(String var1) {
         super(var1);
      }
   }

   private static final class MediaPositionParameters {
      public final long audioTrackPositionUs;
      public final long mediaTimeUs;
      public final PlaybackParameters playbackParameters;
      public final boolean skipSilence;

      private MediaPositionParameters(PlaybackParameters var1, boolean var2, long var3, long var5) {
         this.playbackParameters = var1;
         this.skipSilence = var2;
         this.mediaTimeUs = var3;
         this.audioTrackPositionUs = var5;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface OffloadMode {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface OutputMode {
   }

   private static final class PendingExceptionHolder<T extends Exception> {
      private T pendingException;
      private long throwDeadlineMs;
      private final long throwDelayMs;

      public PendingExceptionHolder(long var1) {
         this.throwDelayMs = var1;
      }

      public void clear() {
         this.pendingException = null;
      }

      public void throwExceptionIfDeadlineIsReached(T var1) throws T {
         long var2 = SystemClock.elapsedRealtime();
         if (this.pendingException == null) {
            this.pendingException = (T)var1;
            this.throwDeadlineMs = this.throwDelayMs + var2;
         }

         if (var2 >= this.throwDeadlineMs) {
            Exception var4 = this.pendingException;
            if (var4 != var1) {
               var4.addSuppressed(var1);
            }

            var1 = this.pendingException;
            this.clear();
            throw var1;
         }
      }
   }

   private final class PositionTrackerListener implements AudioTrackPositionTracker.Listener {
      final DefaultAudioSink this$0;

      private PositionTrackerListener(DefaultAudioSink var1) {
         this.this$0 = var1;
      }

      @Override
      public void onInvalidLatency(long var1) {
         StringBuilder var3 = new StringBuilder(61);
         var3.append("Ignoring impossibly large audio latency: ");
         var3.append(var1);
         Log.w("DefaultAudioSink", var3.toString());
      }

      @Override
      public void onPositionAdvancing(long var1) {
         if (this.this$0.listener != null) {
            this.this$0.listener.onPositionAdvancing(var1);
         }
      }

      @Override
      public void onPositionFramesMismatch(long var1, long var3, long var5, long var7) {
         long var9 = this.this$0.getSubmittedFrames();
         long var11 = this.this$0.getWrittenFrames();
         StringBuilder var13 = new StringBuilder(182);
         var13.append("Spurious audio timestamp (frame position mismatch): ");
         var13.append(var1);
         var13.append(", ");
         var13.append(var3);
         var13.append(", ");
         var13.append(var5);
         var13.append(", ");
         var13.append(var7);
         var13.append(", ");
         var13.append(var9);
         var13.append(", ");
         var13.append(var11);
         String var14 = var13.toString();
         if (!DefaultAudioSink.failOnSpuriousAudioTimestamp) {
            Log.w("DefaultAudioSink", var14);
         } else {
            throw new DefaultAudioSink.InvalidAudioTrackTimestampException(var14);
         }
      }

      @Override
      public void onSystemTimeUsMismatch(long var1, long var3, long var5, long var7) {
         long var11 = this.this$0.getSubmittedFrames();
         long var9 = this.this$0.getWrittenFrames();
         StringBuilder var13 = new StringBuilder(180);
         var13.append("Spurious audio timestamp (system clock mismatch): ");
         var13.append(var1);
         var13.append(", ");
         var13.append(var3);
         var13.append(", ");
         var13.append(var5);
         var13.append(", ");
         var13.append(var7);
         var13.append(", ");
         var13.append(var11);
         var13.append(", ");
         var13.append(var9);
         String var14 = var13.toString();
         if (!DefaultAudioSink.failOnSpuriousAudioTimestamp) {
            Log.w("DefaultAudioSink", var14);
         } else {
            throw new DefaultAudioSink.InvalidAudioTrackTimestampException(var14);
         }
      }

      @Override
      public void onUnderrun(int var1, long var2) {
         if (this.this$0.listener != null) {
            long var6 = SystemClock.elapsedRealtime();
            long var4 = this.this$0.lastFeedElapsedRealtimeMs;
            this.this$0.listener.onUnderrun(var1, var2, var6 - var4);
         }
      }
   }

   private final class StreamEventCallbackV29 {
      private final StreamEventCallback callback;
      private final Handler handler;
      final DefaultAudioSink this$0;

      public StreamEventCallbackV29(DefaultAudioSink var1) {
         this.this$0 = var1;
         this.handler = new Handler();
         this.callback = new StreamEventCallback(this, var1) {
            final DefaultAudioSink.StreamEventCallbackV29 this$1;
            final DefaultAudioSink val$this$0;

            {
               this.this$1 = var1;
               this.val$this$0 = var2;
            }

            public void onDataRequest(AudioTrack var1, int var2) {
               boolean var3;
               if (var1 == this.this$1.this$0.audioTrack) {
                  var3 = true;
               } else {
                  var3 = false;
               }

               Assertions.checkState(var3);
               if (this.this$1.this$0.listener != null && this.this$1.this$0.playing) {
                  this.this$1.this$0.listener.onOffloadBufferEmptying();
               }
            }

            public void onTearDown(AudioTrack var1) {
               boolean var2;
               if (var1 == this.this$1.this$0.audioTrack) {
                  var2 = true;
               } else {
                  var2 = false;
               }

               Assertions.checkState(var2);
               if (this.this$1.this$0.listener != null && this.this$1.this$0.playing) {
                  this.this$1.this$0.listener.onOffloadBufferEmptying();
               }
            }
         };
      }

      public void register(AudioTrack var1) {
         Handler var2 = this.handler;
         Objects.requireNonNull(var2);
         var1.registerStreamEventCallback(new ConcurrencyHelpers$$ExternalSyntheticLambda0(var2), this.callback);
      }

      public void unregister(AudioTrack var1) {
         var1.unregisterStreamEventCallback(this.callback);
         this.handler.removeCallbacksAndMessages(null);
      }
   }
}
