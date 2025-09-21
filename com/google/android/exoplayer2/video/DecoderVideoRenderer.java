package com.google.android.exoplayer2.video;

import android.os.Handler;
import android.os.SystemClock;
import android.view.Surface;
import com.google.android.exoplayer2.BaseRenderer;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.decoder.Decoder;
import com.google.android.exoplayer2.decoder.DecoderCounters;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.decoder.VideoDecoderOutputBuffer;
import com.google.android.exoplayer2.drm.DrmSession;
import com.google.android.exoplayer2.drm.DrmSession.-CC;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.TimedValueQueue;
import com.google.android.exoplayer2.util.TraceUtil;
import com.google.android.exoplayer2.util.Util;

public abstract class DecoderVideoRenderer extends BaseRenderer {
   private static final int REINITIALIZATION_STATE_NONE = 0;
   private static final int REINITIALIZATION_STATE_SIGNAL_END_OF_STREAM = 1;
   private static final int REINITIALIZATION_STATE_WAIT_END_OF_STREAM = 2;
   private static final String TAG = "DecoderVideoRenderer";
   private final long allowedJoiningTimeMs;
   private int buffersInCodecCount;
   private int consecutiveDroppedFrameCount;
   private Decoder<DecoderInputBuffer, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> decoder;
   protected DecoderCounters decoderCounters;
   private DrmSession decoderDrmSession;
   private boolean decoderReceivedBuffers;
   private int decoderReinitializationState;
   private long droppedFrameAccumulationStartTimeMs;
   private int droppedFrames;
   private final VideoRendererEventListener$EventDispatcher eventDispatcher;
   private final DecoderInputBuffer flagsOnlyBuffer;
   private final TimedValueQueue<Format> formatQueue;
   private VideoFrameMetadataListener frameMetadataListener;
   private long initialPositionUs;
   private DecoderInputBuffer inputBuffer;
   private Format inputFormat;
   private boolean inputStreamEnded;
   private long joiningDeadlineMs;
   private long lastRenderTimeUs;
   private final int maxDroppedFramesToNotify;
   private boolean mayRenderFirstFrameAfterEnableIfNotStarted;
   private Object output;
   private VideoDecoderOutputBuffer outputBuffer;
   private VideoDecoderOutputBufferRenderer outputBufferRenderer;
   private Format outputFormat;
   private int outputMode;
   private boolean outputStreamEnded;
   private long outputStreamOffsetUs;
   private Surface outputSurface;
   private boolean renderedFirstFrameAfterEnable;
   private boolean renderedFirstFrameAfterReset;
   private VideoSize reportedVideoSize;
   private DrmSession sourceDrmSession;
   private boolean waitingForFirstSampleInFormat;

   protected DecoderVideoRenderer(long var1, Handler var3, VideoRendererEventListener var4, int var5) {
      super(2);
      this.allowedJoiningTimeMs = var1;
      this.maxDroppedFramesToNotify = var5;
      this.joiningDeadlineMs = -9223372036854775807L;
      this.clearReportedVideoSize();
      this.formatQueue = new TimedValueQueue<>();
      this.flagsOnlyBuffer = DecoderInputBuffer.newNoDataInstance();
      this.eventDispatcher = new VideoRendererEventListener$EventDispatcher(var3, var4);
      this.decoderReinitializationState = 0;
      this.outputMode = -1;
   }

   private void clearRenderedFirstFrame() {
      this.renderedFirstFrameAfterReset = false;
   }

   private void clearReportedVideoSize() {
      this.reportedVideoSize = null;
   }

   private boolean drainOutputBuffer(long var1, long var3) throws ExoPlaybackException, DecoderException {
      if (this.outputBuffer == null) {
         VideoDecoderOutputBuffer var6 = (VideoDecoderOutputBuffer)this.decoder.dequeueOutputBuffer();
         this.outputBuffer = var6;
         if (var6 == null) {
            return false;
         }

         DecoderCounters var7 = this.decoderCounters;
         var7.skippedOutputBufferCount = var7.skippedOutputBufferCount + this.outputBuffer.skippedOutputBufferCount;
         this.buffersInCodecCount = this.buffersInCodecCount - this.outputBuffer.skippedOutputBufferCount;
      }

      if (this.outputBuffer.isEndOfStream()) {
         if (this.decoderReinitializationState == 2) {
            this.releaseDecoder();
            this.maybeInitDecoder();
         } else {
            this.outputBuffer.release();
            this.outputBuffer = null;
            this.outputStreamEnded = true;
         }

         return false;
      } else {
         boolean var5 = this.processOutputBuffer(var1, var3);
         if (var5) {
            this.onProcessedOutputBuffer(this.outputBuffer.timeUs);
            this.outputBuffer = null;
         }

         return var5;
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
               if (this.waitingForFirstSampleInFormat) {
                  this.formatQueue.add(this.inputBuffer.timeUs, this.inputFormat);
                  this.waitingForFirstSampleInFormat = false;
               }

               this.inputBuffer.flip();
               this.inputBuffer.format = this.inputFormat;
               this.onQueueInputBuffer(this.inputBuffer);
               this.decoder.queueInputBuffer(this.inputBuffer);
               this.buffersInCodecCount++;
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

   private boolean hasOutput() {
      boolean var1;
      if (this.outputMode != -1) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isBufferLate(long var0) {
      boolean var2;
      if (var0 < -30000L) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private static boolean isBufferVeryLate(long var0) {
      boolean var2;
      if (var0 < -500000L) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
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
            this.decoder = this.createDecoder(this.inputFormat, var5);
            this.setDecoderOutputMode(this.outputMode);
            long var1 = SystemClock.elapsedRealtime();
            this.eventDispatcher.decoderInitialized(this.decoder.getName(), var1, var1 - var3);
            DecoderCounters var9 = this.decoderCounters;
            var9.decoderInitCount++;
         } catch (DecoderException var7) {
            Log.e("DecoderVideoRenderer", "Video codec error", var7);
            this.eventDispatcher.videoCodecError(var7);
            throw this.createRendererException(var7, this.inputFormat, 4001);
         } catch (OutOfMemoryError var8) {
            throw this.createRendererException(var8, this.inputFormat, 4001);
         }
      }
   }

   private void maybeNotifyDroppedFrames() {
      if (this.droppedFrames > 0) {
         long var3 = SystemClock.elapsedRealtime();
         long var1 = this.droppedFrameAccumulationStartTimeMs;
         this.eventDispatcher.droppedFrames(this.droppedFrames, var3 - var1);
         this.droppedFrames = 0;
         this.droppedFrameAccumulationStartTimeMs = var3;
      }
   }

   private void maybeNotifyRenderedFirstFrame() {
      this.renderedFirstFrameAfterEnable = true;
      if (!this.renderedFirstFrameAfterReset) {
         this.renderedFirstFrameAfterReset = true;
         this.eventDispatcher.renderedFirstFrame(this.output);
      }
   }

   private void maybeNotifyVideoSizeChanged(int var1, int var2) {
      VideoSize var3 = this.reportedVideoSize;
      if (var3 == null || var3.width != var1 || this.reportedVideoSize.height != var2) {
         var3 = new VideoSize(var1, var2);
         this.reportedVideoSize = var3;
         this.eventDispatcher.videoSizeChanged(var3);
      }
   }

   private void maybeRenotifyRenderedFirstFrame() {
      if (this.renderedFirstFrameAfterReset) {
         this.eventDispatcher.renderedFirstFrame(this.output);
      }
   }

   private void maybeRenotifyVideoSizeChanged() {
      VideoSize var1 = this.reportedVideoSize;
      if (var1 != null) {
         this.eventDispatcher.videoSizeChanged(var1);
      }
   }

   private void onOutputChanged() {
      this.maybeRenotifyVideoSizeChanged();
      this.clearRenderedFirstFrame();
      if (this.getState() == 2) {
         this.setJoiningDeadlineMs();
      }
   }

   private void onOutputRemoved() {
      this.clearReportedVideoSize();
      this.clearRenderedFirstFrame();
   }

   private void onOutputReset() {
      this.maybeRenotifyVideoSizeChanged();
      this.maybeRenotifyRenderedFirstFrame();
   }

   private boolean processOutputBuffer(long var1, long var3) throws ExoPlaybackException, DecoderException {
      if (this.initialPositionUs == -9223372036854775807L) {
         this.initialPositionUs = var1;
      }

      long var9 = this.outputBuffer.timeUs - var1;
      if (!this.hasOutput()) {
         if (isBufferLate(var9)) {
            this.skipOutputBuffer(this.outputBuffer);
            return true;
         } else {
            return false;
         }
      } else {
         long var13 = this.outputBuffer.timeUs - this.outputStreamOffsetUs;
         Format var15 = this.formatQueue.pollFloor(var13);
         if (var15 != null) {
            this.outputFormat = var15;
         }

         long var11 = SystemClock.elapsedRealtime();
         long var7 = this.lastRenderTimeUs;
         boolean var5;
         if (this.getState() == 2) {
            var5 = true;
         } else {
            var5 = false;
         }

         boolean var6;
         if (!this.renderedFirstFrameAfterEnable ? !var5 && !this.mayRenderFirstFrameAfterEnableIfNotStarted : this.renderedFirstFrameAfterReset) {
            var6 = false;
         } else {
            var6 = true;
         }

         if (!var6 && (!var5 || !this.shouldForceRenderOutputBuffer(var9, var11 * 1000L - var7))) {
            if (var5 && var1 != this.initialPositionUs) {
               if (this.shouldDropBuffersToKeyframe(var9, var3) && this.maybeDropBuffersToKeyframe(var1)) {
                  return false;
               }

               if (this.shouldDropOutputBuffer(var9, var3)) {
                  this.dropOutputBuffer(this.outputBuffer);
                  return true;
               }

               if (var9 < 30000L) {
                  this.renderOutputBuffer(this.outputBuffer, var13, this.outputFormat);
                  return true;
               }
            }

            return false;
         } else {
            this.renderOutputBuffer(this.outputBuffer, var13, this.outputFormat);
            return true;
         }
      }
   }

   private void setDecoderDrmSession(DrmSession var1) {
      -CC.replaceSession(this.decoderDrmSession, var1);
      this.decoderDrmSession = var1;
   }

   private void setJoiningDeadlineMs() {
      long var1;
      if (this.allowedJoiningTimeMs > 0L) {
         var1 = SystemClock.elapsedRealtime() + this.allowedJoiningTimeMs;
      } else {
         var1 = -9223372036854775807L;
      }

      this.joiningDeadlineMs = var1;
   }

   private void setSourceDrmSession(DrmSession var1) {
      -CC.replaceSession(this.sourceDrmSession, var1);
      this.sourceDrmSession = var1;
   }

   protected DecoderReuseEvaluation canReuseDecoder(String var1, Format var2, Format var3) {
      return new DecoderReuseEvaluation(var1, var2, var3, 0, 1);
   }

   protected abstract Decoder<DecoderInputBuffer, ? extends VideoDecoderOutputBuffer, ? extends DecoderException> createDecoder(Format var1, CryptoConfig var2) throws DecoderException;

   protected void dropOutputBuffer(VideoDecoderOutputBuffer var1) {
      this.updateDroppedBufferCounters(0, 1);
      var1.release();
   }

   protected void flushDecoder() throws ExoPlaybackException {
      this.buffersInCodecCount = 0;
      if (this.decoderReinitializationState != 0) {
         this.releaseDecoder();
         this.maybeInitDecoder();
      } else {
         this.inputBuffer = null;
         VideoDecoderOutputBuffer var1 = this.outputBuffer;
         if (var1 != null) {
            var1.release();
            this.outputBuffer = null;
         }

         this.decoder.flush();
         this.decoderReceivedBuffers = false;
      }
   }

   public void handleMessage(int var1, Object var2) throws ExoPlaybackException {
      if (var1 == 1) {
         this.setOutput(var2);
      } else if (var1 == 7) {
         this.frameMetadataListener = (VideoFrameMetadataListener)var2;
      } else {
         super.handleMessage(var1, var2);
      }
   }

   public boolean isEnded() {
      return this.outputStreamEnded;
   }

   public boolean isReady() {
      if (this.inputFormat == null || !this.isSourceReady() && this.outputBuffer == null || !this.renderedFirstFrameAfterReset && this.hasOutput()) {
         if (this.joiningDeadlineMs == -9223372036854775807L) {
            return false;
         } else if (SystemClock.elapsedRealtime() < this.joiningDeadlineMs) {
            return true;
         } else {
            this.joiningDeadlineMs = -9223372036854775807L;
            return false;
         }
      } else {
         this.joiningDeadlineMs = -9223372036854775807L;
         return true;
      }
   }

   protected boolean maybeDropBuffersToKeyframe(long var1) throws ExoPlaybackException {
      int var3 = this.skipSource(var1);
      if (var3 == 0) {
         return false;
      } else {
         DecoderCounters var4 = this.decoderCounters;
         var4.droppedToKeyframeCount++;
         this.updateDroppedBufferCounters(var3, this.buffersInCodecCount);
         this.flushDecoder();
         return true;
      }
   }

   protected void onDisabled() {
      this.inputFormat = null;
      this.clearReportedVideoSize();
      this.clearRenderedFirstFrame();

      try {
         this.setSourceDrmSession(null);
         this.releaseDecoder();
      } finally {
         this.eventDispatcher.disabled(this.decoderCounters);
      }
   }

   protected void onEnabled(boolean var1, boolean var2) throws ExoPlaybackException {
      DecoderCounters var3 = new DecoderCounters();
      this.decoderCounters = var3;
      this.eventDispatcher.enabled(var3);
      this.mayRenderFirstFrameAfterEnableIfNotStarted = var2;
      this.renderedFirstFrameAfterEnable = false;
   }

   protected void onInputFormatChanged(FormatHolder var1) throws ExoPlaybackException {
      this.waitingForFirstSampleInFormat = true;
      Format var2 = Assertions.checkNotNull(var1.format);
      this.setSourceDrmSession(var1.drmSession);
      Format var3 = this.inputFormat;
      this.inputFormat = var2;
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
            }
         }

         this.eventDispatcher.inputFormatChanged(this.inputFormat, var5);
      }
   }

   protected void onPositionReset(long var1, boolean var3) throws ExoPlaybackException {
      this.inputStreamEnded = false;
      this.outputStreamEnded = false;
      this.clearRenderedFirstFrame();
      this.initialPositionUs = -9223372036854775807L;
      this.consecutiveDroppedFrameCount = 0;
      if (this.decoder != null) {
         this.flushDecoder();
      }

      if (var3) {
         this.setJoiningDeadlineMs();
      } else {
         this.joiningDeadlineMs = -9223372036854775807L;
      }

      this.formatQueue.clear();
   }

   protected void onProcessedOutputBuffer(long var1) {
      this.buffersInCodecCount--;
   }

   protected void onQueueInputBuffer(DecoderInputBuffer var1) {
   }

   protected void onStarted() {
      this.droppedFrames = 0;
      this.droppedFrameAccumulationStartTimeMs = SystemClock.elapsedRealtime();
      this.lastRenderTimeUs = SystemClock.elapsedRealtime() * 1000L;
   }

   protected void onStopped() {
      this.joiningDeadlineMs = -9223372036854775807L;
      this.maybeNotifyDroppedFrames();
   }

   protected void onStreamChanged(Format[] var1, long var2, long var4) throws ExoPlaybackException {
      this.outputStreamOffsetUs = var4;
      super.onStreamChanged(var1, var2, var4);
   }

   protected void releaseDecoder() {
      this.inputBuffer = null;
      this.outputBuffer = null;
      this.decoderReinitializationState = 0;
      this.decoderReceivedBuffers = false;
      this.buffersInCodecCount = 0;
      if (this.decoder != null) {
         DecoderCounters var1 = this.decoderCounters;
         var1.decoderReleaseCount++;
         this.decoder.release();
         this.eventDispatcher.decoderReleased(this.decoder.getName());
         this.decoder = null;
      }

      this.setDecoderDrmSession(null);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public void render(long var1, long var3) throws ExoPlaybackException {
      if (!this.outputStreamEnded) {
         if (this.inputFormat == null) {
            FormatHolder var6 = this.getFormatHolder();
            this.flagsOnlyBuffer.clear();
            int var5 = this.readSource(var6, this.flagsOnlyBuffer, 2);
            if (var5 != -5) {
               if (var5 == -4) {
                  Assertions.checkState(this.flagsOnlyBuffer.isEndOfStream());
                  this.inputStreamEnded = true;
                  this.outputStreamEnded = true;
               }

               return;
            }

            this.onInputFormatChanged(var6);
         }

         this.maybeInitDecoder();
         if (this.decoder != null) {
            label57: {
               DecoderException var10000;
               label66: {
                  try {
                     TraceUtil.beginSection("drainAndFeed");
                  } catch (DecoderException var8) {
                     var10000 = var8;
                     boolean var10001 = false;
                     break label66;
                  }

                  while (true) {
                     try {
                        if (!this.drainOutputBuffer(var1, var3)) {
                           break;
                        }
                     } catch (DecoderException var10) {
                        var10000 = var10;
                        boolean var12 = false;
                        break label66;
                     }
                  }

                  while (true) {
                     try {
                        if (this.feedInputBuffer()) {
                           continue;
                        }
                     } catch (DecoderException var9) {
                        var10000 = var9;
                        boolean var13 = false;
                        break;
                     }

                     try {
                        TraceUtil.endSection();
                        break label57;
                     } catch (DecoderException var7) {
                        var10000 = var7;
                        boolean var14 = false;
                        break;
                     }
                  }
               }

               DecoderException var11 = var10000;
               Log.e("DecoderVideoRenderer", "Video codec error", var11);
               this.eventDispatcher.videoCodecError(var11);
               throw this.createRendererException(var11, this.inputFormat, 4003);
            }

            this.decoderCounters.ensureUpdated();
         }
      }
   }

   protected void renderOutputBuffer(VideoDecoderOutputBuffer var1, long var2, Format var4) throws DecoderException {
      VideoFrameMetadataListener var7 = this.frameMetadataListener;
      if (var7 != null) {
         var7.onVideoFrameAboutToBeRendered(var2, System.nanoTime(), var4, null);
      }

      this.lastRenderTimeUs = Util.msToUs(SystemClock.elapsedRealtime() * 1000L);
      int var6 = var1.mode;
      boolean var5;
      if (var6 == 1 && this.outputSurface != null) {
         var5 = true;
      } else {
         var5 = false;
      }

      boolean var9;
      if (var6 == 0 && this.outputBufferRenderer != null) {
         var9 = true;
      } else {
         var9 = false;
      }

      if (!var9 && !var5) {
         this.dropOutputBuffer(var1);
      } else {
         this.maybeNotifyVideoSizeChanged(var1.width, var1.height);
         if (var9) {
            this.outputBufferRenderer.setOutputBuffer(var1);
         } else {
            this.renderOutputBufferToSurface(var1, this.outputSurface);
         }

         this.consecutiveDroppedFrameCount = 0;
         DecoderCounters var8 = this.decoderCounters;
         var8.renderedOutputBufferCount++;
         this.maybeNotifyRenderedFirstFrame();
      }
   }

   protected abstract void renderOutputBufferToSurface(VideoDecoderOutputBuffer var1, Surface var2) throws DecoderException;

   protected abstract void setDecoderOutputMode(int var1);

   protected final void setOutput(Object var1) {
      if (var1 instanceof Surface) {
         this.outputSurface = (Surface)var1;
         this.outputBufferRenderer = null;
         this.outputMode = 1;
      } else if (var1 instanceof VideoDecoderOutputBufferRenderer) {
         this.outputSurface = null;
         this.outputBufferRenderer = (VideoDecoderOutputBufferRenderer)var1;
         this.outputMode = 0;
      } else {
         this.outputSurface = null;
         this.outputBufferRenderer = null;
         this.outputMode = -1;
         var1 = null;
      }

      if (this.output != var1) {
         this.output = var1;
         if (var1 != null) {
            if (this.decoder != null) {
               this.setDecoderOutputMode(this.outputMode);
            }

            this.onOutputChanged();
         } else {
            this.onOutputRemoved();
         }
      } else if (var1 != null) {
         this.onOutputReset();
      }
   }

   protected boolean shouldDropBuffersToKeyframe(long var1, long var3) {
      return isBufferVeryLate(var1);
   }

   protected boolean shouldDropOutputBuffer(long var1, long var3) {
      return isBufferLate(var1);
   }

   protected boolean shouldForceRenderOutputBuffer(long var1, long var3) {
      boolean var5;
      if (isBufferLate(var1) && var3 > 100000L) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   protected void skipOutputBuffer(VideoDecoderOutputBuffer var1) {
      DecoderCounters var2 = this.decoderCounters;
      var2.skippedOutputBufferCount++;
      var1.release();
   }

   protected void updateDroppedBufferCounters(int var1, int var2) {
      DecoderCounters var3 = this.decoderCounters;
      var3.droppedInputBufferCount += var1;
      var1 += var2;
      var3 = this.decoderCounters;
      var3.droppedBufferCount += var1;
      this.droppedFrames += var1;
      var1 = this.consecutiveDroppedFrameCount + var1;
      this.consecutiveDroppedFrameCount = var1;
      var3 = this.decoderCounters;
      var3.maxConsecutiveDroppedBufferCount = Math.max(var1, var3.maxConsecutiveDroppedBufferCount);
      var1 = this.maxDroppedFramesToNotify;
      if (var1 > 0 && this.droppedFrames >= var1) {
         this.maybeNotifyDroppedFrames();
      }
   }
}
