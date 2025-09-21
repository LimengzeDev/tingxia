package com.google.android.exoplayer2.audio;

import android.os.Handler;
import android.os.SystemClock;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.PlaybackParameters;
import com.google.android.exoplayer2.RendererCapabilities$-CC;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.decoder.Decoder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.decoder.SimpleDecoderOutputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSession$-CC;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.MoreObjects;

public abstract class DecoderAudioRenderer<T extends Decoder<DecoderInputBuffer, ? extends SimpleDecoderOutputBuffer, ? extends DecoderException>>
   extends BaseRenderer
   implements MediaClock {
   private static final int REINITIALIZATION_STATE_NONE = 0;
   private static final int REINITIALIZATION_STATE_SIGNAL_END_OF_STREAM = 1;
   private static final int REINITIALIZATION_STATE_WAIT_END_OF_STREAM = 2;
   private static final String TAG = "DecoderAudioRenderer";
   private boolean allowFirstBufferPositionDiscontinuity;
   private boolean allowPositionDiscontinuity;
   private final AudioSink audioSink;
   private boolean audioTrackNeedsConfigure;
   private long currentPositionUs;
   private T decoder;
   private DecoderCounters decoderCounters;
   private DrmSession decoderDrmSession;
   private boolean decoderReceivedBuffers;
   private int decoderReinitializationState;
   private int encoderDelay;
   private int encoderPadding;
   private final AudioRendererEventListener.EventDispatcher eventDispatcher;
   private boolean experimentalKeepAudioTrackOnSeek;
   private final DecoderInputBuffer flagsOnlyBuffer;
   private DecoderInputBuffer inputBuffer;
   private Format inputFormat;
   private boolean inputStreamEnded;
   private SimpleDecoderOutputBuffer outputBuffer;
   private boolean outputStreamEnded;
   private DrmSession sourceDrmSession;

   public DecoderAudioRenderer() {
      this(null, null);
   }

   public DecoderAudioRenderer(Handler var1, AudioRendererEventListener var2, AudioCapabilities var3, AudioProcessor... var4) {
      this(
         var1,
         var2,
         new DefaultAudioSink.Builder()
            .setAudioCapabilities((AudioCapabilities)MoreObjects.firstNonNull(var3, AudioCapabilities.DEFAULT_AUDIO_CAPABILITIES))
            .setAudioProcessors(var4)
            .build()
      );
   }

   public DecoderAudioRenderer(Handler var1, AudioRendererEventListener var2, AudioSink var3) {
      super(1);
      this.eventDispatcher = new AudioRendererEventListener.EventDispatcher(var1, var2);
      this.audioSink = var3;
      var3.setListener(new DecoderAudioRenderer.AudioSinkListener(this));
      this.flagsOnlyBuffer = DecoderInputBuffer.newNoDataInstance();
      this.decoderReinitializationState = 0;
      this.audioTrackNeedsConfigure = true;
   }

   public DecoderAudioRenderer(Handler var1, AudioRendererEventListener var2, AudioProcessor... var3) {
      this(var1, var2, null, var3);
   }

   private boolean drainOutputBuffer() throws ExoPlaybackException, DecoderException, AudioSink.ConfigurationException, AudioSink.InitializationException, AudioSink.WriteException {
      if (this.outputBuffer == null) {
         SimpleDecoderOutputBuffer var1 = this.decoder.dequeueOutputBuffer();
         this.outputBuffer = var1;
         if (var1 == null) {
            return false;
         }

         if (var1.skippedOutputBufferCount > 0) {
            DecoderCounters var3 = this.decoderCounters;
            var3.skippedOutputBufferCount = var3.skippedOutputBufferCount + this.outputBuffer.skippedOutputBufferCount;
            this.audioSink.handleDiscontinuity();
         }
      }

      if (this.outputBuffer.isEndOfStream()) {
         if (this.decoderReinitializationState == 2) {
            this.releaseDecoder();
            this.maybeInitDecoder();
            this.audioTrackNeedsConfigure = true;
         } else {
            this.outputBuffer.release();
            this.outputBuffer = null;

            try {
               this.processEndOfStream();
            } catch (AudioSink.WriteException var2) {
               throw this.createRendererException(var2, var2.format, var2.isRecoverable, 5002);
            }
         }

         return false;
      } else {
         if (this.audioTrackNeedsConfigure) {
            Format var4 = this.getOutputFormat(this.decoder).buildUpon().setEncoderDelay(this.encoderDelay).setEncoderPadding(this.encoderPadding).build();
            this.audioSink.configure(var4, 0, null);
            this.audioTrackNeedsConfigure = false;
         }

         if (this.audioSink.handleBuffer(this.outputBuffer.data, this.outputBuffer.timeUs, 1)) {
            DecoderCounters var5 = this.decoderCounters;
            var5.renderedOutputBufferCount++;
            this.outputBuffer.release();
            this.outputBuffer = null;
            return true;
         } else {
            return false;
         }
      }
   }

   private boolean feedInputBuffer() throws DecoderException, ExoPlaybackException {
      Decoder var2 = this.decoder;
      if (var2 != null && this.decoderReinitializationState != 2 && !this.inputStreamEnded) {
         if (this.inputBuffer == null) {
            DecoderInputBuffer var3 = (DecoderInputBuffer)var2.dequeueInputBuffer();
            this.inputBuffer = var3;
            if (var3 == null) {
               return false;
            }
         }

         if (this.decoderReinitializationState == 1) {
            this.inputBuffer.setFlags(4);
            this.decoder.queueInputBuffer(this.inputBuffer);
            this.inputBuffer = null;
            this.decoderReinitializationState = 2;
            return false;
         } else {
            FormatHolder var4 = this.getFormatHolder();
            int var1 = this.readSource(var4, this.inputBuffer, 0);
            if (var1 == -5) {
               this.onInputFormatChanged(var4);
               return true;
            } else if (var1 != -4) {
               if (var1 == -3) {
                  return false;
               } else {
                  throw new IllegalStateException();
               }
            } else if (this.inputBuffer.isEndOfStream()) {
               this.inputStreamEnded = true;
               this.decoder.queueInputBuffer(this.inputBuffer);
               this.inputBuffer = null;
               return false;
            } else {
               this.inputBuffer.flip();
               this.inputBuffer.format = this.inputFormat;
               this.onQueueInputBuffer(this.inputBuffer);
               this.decoder.queueInputBuffer(this.inputBuffer);
               this.decoderReceivedBuffers = true;
               DecoderCounters var5 = this.decoderCounters;
               var5.queuedInputBufferCount++;
               this.inputBuffer = null;
               return true;
            }
         }
      } else {
         return false;
      }
   }

   private void flushDecoder() throws ExoPlaybackException {
      if (this.decoderReinitializationState != 0) {
         this.releaseDecoder();
         this.maybeInitDecoder();
      } else {
         this.inputBuffer = null;
         SimpleDecoderOutputBuffer var1 = this.outputBuffer;
         if (var1 != null) {
            var1.release();
            this.outputBuffer = null;
         }

         this.decoder.flush();
         this.decoderReceivedBuffers = false;
      }
   }

   private void maybeInitDecoder() throws ExoPlaybackException {
      if (this.decoder == null) {
         this.setDecoderDrmSession(this.sourceDrmSession);
         CryptoConfig var5 = null;
         DrmSession var6 = this.decoderDrmSession;
         if (var6 != null) {
            CryptoConfig var10 = var6.getCryptoConfig();
            var5 = var10;
            if (var10 == null) {
               if (this.decoderDrmSession.getError() == null) {
                  return;
               }

               var5 = var10;
            }
         }

         try {
            long var3 = SystemClock.elapsedRealtime();
            TraceUtil.beginSection("createAudioDecoder");
            this.decoder = this.createDecoder(this.inputFormat, var5);
            TraceUtil.endSection();
            long var1 = SystemClock.elapsedRealtime();
            this.eventDispatcher.decoderInitialized(this.decoder.getName(), var1, var1 - var3);
            DecoderCounters var9 = this.decoderCounters;
            var9.decoderInitCount++;
         } catch (DecoderException var7) {
            Log.e("DecoderAudioRenderer", "Audio codec error", var7);
            this.eventDispatcher.audioCodecError(var7);
            throw this.createRendererException(var7, this.inputFormat, 4001);
         } catch (OutOfMemoryError var8) {
            throw this.createRendererException(var8, this.inputFormat, 4001);
         }
      }
   }

   private void onInputFormatChanged(FormatHolder var1) throws ExoPlaybackException {
      Format var2 = (Format)Assertions.checkNotNull(var1.format);
      this.setSourceDrmSession(var1.drmSession);
      Format var3 = this.inputFormat;
      this.inputFormat = var2;
      this.encoderDelay = var2.encoderDelay;
      this.encoderPadding = var2.encoderPadding;
      Decoder var4 = this.decoder;
      if (var4 == null) {
         this.maybeInitDecoder();
         this.eventDispatcher.inputFormatChanged(this.inputFormat, null);
      } else {
         DecoderReuseEvaluation var5;
         if (this.sourceDrmSession != this.decoderDrmSession) {
            var5 = new DecoderReuseEvaluation(var4.getName(), var3, var2, 0, 128);
         } else {
            var5 = this.canReuseDecoder(var4.getName(), var3, var2);
         }

         if (var5.result == 0) {
            if (this.decoderReceivedBuffers) {
               this.decoderReinitializationState = 1;
            } else {
               this.releaseDecoder();
               this.maybeInitDecoder();
               this.audioTrackNeedsConfigure = true;
            }
         }

         this.eventDispatcher.inputFormatChanged(this.inputFormat, var5);
      }
   }

   private void processEndOfStream() throws AudioSink.WriteException {
      this.outputStreamEnded = true;
      this.audioSink.playToEndOfStream();
   }

   private void releaseDecoder() {
      this.inputBuffer = null;
      this.outputBuffer = null;
      this.decoderReinitializationState = 0;
      this.decoderReceivedBuffers = false;
      if (this.decoder != null) {
         DecoderCounters var1 = this.decoderCounters;
         var1.decoderReleaseCount++;
         this.decoder.release();
         this.eventDispatcher.decoderReleased(this.decoder.getName());
         this.decoder = null;
      }

      this.setDecoderDrmSession(null);
   }

   private void setDecoderDrmSession(DrmSession var1) {
      DrmSession$-CC.replaceSession(this.decoderDrmSession, var1);
      this.decoderDrmSession = var1;
   }

   private void setSourceDrmSession(DrmSession var1) {
      DrmSession$-CC.replaceSession(this.sourceDrmSession, var1);
      this.sourceDrmSession = var1;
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

   protected DecoderReuseEvaluation canReuseDecoder(String var1, Format var2, Format var3) {
      return new DecoderReuseEvaluation(var1, var2, var3, 0, 1);
   }

   protected abstract T createDecoder(Format var1, CryptoConfig var2) throws DecoderException;

   public void experimentalSetEnableKeepAudioTrackOnSeek(boolean var1) {
      this.experimentalKeepAudioTrackOnSeek = var1;
   }

   @Override
   public MediaClock getMediaClock() {
      return this;
   }

   protected abstract Format getOutputFormat(T var1);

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

   protected final int getSinkFormatSupport(Format var1) {
      return this.audioSink.getFormatSupport(var1);
   }

   @Override
   public void handleMessage(int var1, Object var2) throws ExoPlaybackException {
      if (var1 != 2) {
         if (var1 != 3) {
            if (var1 != 6) {
               if (var1 != 9) {
                  if (var1 != 10) {
                     super.handleMessage(var1, var2);
                  } else {
                     this.audioSink.setAudioSessionId((Integer)var2);
                  }
               } else {
                  this.audioSink.setSkipSilenceEnabled((Boolean)var2);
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
      if (this.outputStreamEnded && this.audioSink.isEnded()) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   public boolean isReady() {
      boolean var1;
      if (this.audioSink.hasPendingData() || this.inputFormat != null && (this.isSourceReady() || this.outputBuffer != null)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   protected void onDisabled() {
      this.inputFormat = null;
      this.audioTrackNeedsConfigure = true;

      try {
         this.setSourceDrmSession(null);
         this.releaseDecoder();
         this.audioSink.reset();
      } finally {
         this.eventDispatcher.disabled(this.decoderCounters);
      }
   }

   @Override
   protected void onEnabled(boolean var1, boolean var2) throws ExoPlaybackException {
      DecoderCounters var3 = new DecoderCounters();
      this.decoderCounters = var3;
      this.eventDispatcher.enabled(var3);
      if (this.getConfiguration().tunneling) {
         this.audioSink.enableTunnelingV21();
      } else {
         this.audioSink.disableTunneling();
      }

      this.audioSink.setPlayerId(this.getPlayerId());
   }

   protected void onPositionDiscontinuity() {
      this.allowPositionDiscontinuity = true;
   }

   @Override
   protected void onPositionReset(long var1, boolean var3) throws ExoPlaybackException {
      if (this.experimentalKeepAudioTrackOnSeek) {
         this.audioSink.experimentalFlushWithoutAudioTrackRelease();
      } else {
         this.audioSink.flush();
      }

      this.currentPositionUs = var1;
      this.allowFirstBufferPositionDiscontinuity = true;
      this.allowPositionDiscontinuity = true;
      this.inputStreamEnded = false;
      this.outputStreamEnded = false;
      if (this.decoder != null) {
         this.flushDecoder();
      }
   }

   protected void onQueueInputBuffer(DecoderInputBuffer var1) {
      if (this.allowFirstBufferPositionDiscontinuity && !var1.isDecodeOnly()) {
         if (Math.abs(var1.timeUs - this.currentPositionUs) > 500000L) {
            this.currentPositionUs = var1.timeUs;
         }

         this.allowFirstBufferPositionDiscontinuity = false;
      }
   }

   @Override
   protected void onStarted() {
      this.audioSink.play();
   }

   @Override
   protected void onStopped() {
      this.updateCurrentPosition();
      this.audioSink.pause();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void render(long var1, long var3) throws ExoPlaybackException {
      if (this.outputStreamEnded) {
         try {
            this.audioSink.playToEndOfStream();
         } catch (AudioSink.WriteException var7) {
            throw this.createRendererException(var7, var7.format, var7.isRecoverable, 5002);
         }
      } else {
         if (this.inputFormat == null) {
            FormatHolder var6 = this.getFormatHolder();
            this.flagsOnlyBuffer.clear();
            int var5 = this.readSource(var6, this.flagsOnlyBuffer, 2);
            if (var5 != -5) {
               if (var5 == -4) {
                  Assertions.checkState(this.flagsOnlyBuffer.isEndOfStream());
                  this.inputStreamEnded = true;

                  try {
                     this.processEndOfStream();
                     return;
                  } catch (AudioSink.WriteException var8) {
                     throw this.createRendererException(var8, null, 5002);
                  }
               }

               return;
            }

            this.onInputFormatChanged(var6);
         }

         this.maybeInitDecoder();
         if (this.decoder != null) {
            label100: {
               DecoderException var31;
               label99: {
                  label98: {
                     label97: {
                        label109: {
                           try {
                              TraceUtil.beginSection("drainAndFeed");
                           } catch (DecoderException var13) {
                              var31 = var13;
                              boolean var34 = false;
                              break label99;
                           } catch (AudioSink.ConfigurationException var14) {
                              var30 = var14;
                              boolean var33 = false;
                              break label98;
                           } catch (AudioSink.InitializationException var15) {
                              var29 = var15;
                              boolean var32 = false;
                              break label97;
                           } catch (AudioSink.WriteException var16) {
                              var10000 = var16;
                              boolean var10001 = false;
                              break label109;
                           }

                           while (true) {
                              try {
                                 if (!this.drainOutputBuffer()) {
                                    break;
                                 }
                              } catch (DecoderException var21) {
                                 var31 = var21;
                                 boolean var38 = false;
                                 break label99;
                              } catch (AudioSink.ConfigurationException var22) {
                                 var30 = var22;
                                 boolean var37 = false;
                                 break label98;
                              } catch (AudioSink.InitializationException var23) {
                                 var29 = var23;
                                 boolean var36 = false;
                                 break label97;
                              } catch (AudioSink.WriteException var24) {
                                 var10000 = var24;
                                 boolean var35 = false;
                                 break label109;
                              }
                           }

                           while (true) {
                              try {
                                 if (this.feedInputBuffer()) {
                                    continue;
                                 }
                              } catch (DecoderException var17) {
                                 var31 = var17;
                                 boolean var42 = false;
                                 break label99;
                              } catch (AudioSink.ConfigurationException var18) {
                                 var30 = var18;
                                 boolean var41 = false;
                                 break label98;
                              } catch (AudioSink.InitializationException var19) {
                                 var29 = var19;
                                 boolean var40 = false;
                                 break label97;
                              } catch (AudioSink.WriteException var20) {
                                 var10000 = var20;
                                 boolean var39 = false;
                                 break;
                              }

                              try {
                                 TraceUtil.endSection();
                                 break label100;
                              } catch (DecoderException var9) {
                                 var31 = var9;
                                 boolean var46 = false;
                                 break label99;
                              } catch (AudioSink.ConfigurationException var10) {
                                 var30 = var10;
                                 boolean var45 = false;
                                 break label98;
                              } catch (AudioSink.InitializationException var11) {
                                 var29 = var11;
                                 boolean var44 = false;
                                 break label97;
                              } catch (AudioSink.WriteException var12) {
                                 var10000 = var12;
                                 boolean var43 = false;
                                 break;
                              }
                           }
                        }

                        AudioSink.WriteException var25 = var10000;
                        throw this.createRendererException(var25, var25.format, var25.isRecoverable, 5002);
                     }

                     AudioSink.InitializationException var26 = var29;
                     throw this.createRendererException(var26, var26.format, var26.isRecoverable, 5001);
                  }

                  AudioSink.ConfigurationException var27 = var30;
                  throw this.createRendererException(var27, var27.format, 5001);
               }

               DecoderException var28 = var31;
               Log.e("DecoderAudioRenderer", "Audio codec error", var28);
               this.eventDispatcher.audioCodecError(var28);
               throw this.createRendererException(var28, this.inputFormat, 4003);
            }

            this.decoderCounters.ensureUpdated();
         }
      }
   }

   @Override
   public void setPlaybackParameters(PlaybackParameters var1) {
      this.audioSink.setPlaybackParameters(var1);
   }

   protected final boolean sinkSupportsFormat(Format var1) {
      return this.audioSink.supportsFormat(var1);
   }

   @Override
   public final int supportsFormat(Format var1) {
      boolean var4 = MimeTypes.isAudio(var1.sampleMimeType);
      byte var2 = 0;
      if (!var4) {
         return RendererCapabilities$-CC.create(0);
      } else {
         int var3 = this.supportsFormatInternal(var1);
         if (var3 <= 2) {
            return RendererCapabilities$-CC.create(var3);
         } else {
            if (Util.SDK_INT >= 21) {
               var2 = 32;
            }

            return RendererCapabilities$-CC.create(var3, 8, var2);
         }
      }
   }

   protected abstract int supportsFormatInternal(Format var1);

   private final class AudioSinkListener implements AudioSink.Listener {
      final DecoderAudioRenderer this$0;

      private AudioSinkListener(DecoderAudioRenderer var1) {
         this.this$0 = var1;
      }

      @Override
      public void onAudioSinkError(Exception var1) {
         Log.e("DecoderAudioRenderer", "Audio sink error", var1);
         this.this$0.eventDispatcher.audioSinkError(var1);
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
