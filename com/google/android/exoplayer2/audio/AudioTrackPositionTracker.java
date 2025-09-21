package com.google.android.exoplayer2.audio;

import android.media.AudioTrack;
import android.os.SystemClock;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.lang.reflect.Method;

final class AudioTrackPositionTracker {
   private static final long FORCE_RESET_WORKAROUND_TIMEOUT_MS = 200L;
   private static final long MAX_AUDIO_TIMESTAMP_OFFSET_US = 5000000L;
   private static final long MAX_LATENCY_US = 5000000L;
   private static final int MAX_PLAYHEAD_OFFSET_COUNT = 10;
   private static final int MIN_LATENCY_SAMPLE_INTERVAL_US = 500000;
   private static final int MIN_PLAYHEAD_OFFSET_SAMPLE_INTERVAL_US = 30000;
   private static final long MODE_SWITCH_SMOOTHING_DURATION_US = 1000000L;
   private static final int PLAYSTATE_PAUSED = 2;
   private static final int PLAYSTATE_PLAYING = 3;
   private static final int PLAYSTATE_STOPPED = 1;
   private AudioTimestampPoller audioTimestampPoller;
   private AudioTrack audioTrack;
   private float audioTrackPlaybackSpeed;
   private int bufferSize;
   private long bufferSizeUs;
   private long endPlaybackHeadPosition;
   private long forceResetWorkaroundTimeMs;
   private Method getLatencyMethod;
   private boolean hasData;
   private boolean isOutputPcm;
   private long lastLatencySampleTimeUs;
   private long lastPlayheadSampleTimeUs;
   private long lastPositionUs;
   private long lastRawPlaybackHeadPosition;
   private boolean lastSampleUsedGetTimestampMode;
   private long lastSystemTimeUs;
   private long latencyUs;
   private final AudioTrackPositionTracker.Listener listener;
   private boolean needsPassthroughWorkarounds;
   private int nextPlayheadOffsetIndex;
   private boolean notifiedPositionIncreasing;
   private int outputPcmFrameSize;
   private int outputSampleRate;
   private long passthroughWorkaroundPauseOffset;
   private int playheadOffsetCount;
   private final long[] playheadOffsets;
   private long previousModePositionUs;
   private long previousModeSystemTimeUs;
   private long rawPlaybackHeadWrapCount;
   private long smoothedPlayheadOffsetUs;
   private long stopPlaybackHeadPosition;
   private long stopTimestampUs;

   public AudioTrackPositionTracker(AudioTrackPositionTracker.Listener var1) {
      this.listener = (AudioTrackPositionTracker.Listener)Assertions.checkNotNull(var1);
      if (Util.SDK_INT >= 18) {
         try {
            this.getLatencyMethod = AudioTrack.class.getMethod("getLatency", (Class<?>[])null);
         } catch (NoSuchMethodException var2) {
         }
      }

      this.playheadOffsets = new long[10];
   }

   private boolean forceHasPendingData() {
      boolean var1;
      if (this.needsPassthroughWorkarounds
         && ((AudioTrack)Assertions.checkNotNull(this.audioTrack)).getPlayState() == 2
         && this.getPlaybackHeadPosition() == 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private long framesToDurationUs(long var1) {
      return var1 * 1000000L / (long)this.outputSampleRate;
   }

   private long getPlaybackHeadPosition() {
      AudioTrack var6 = (AudioTrack)Assertions.checkNotNull(this.audioTrack);
      if (this.stopTimestampUs != -9223372036854775807L) {
         long var7 = (SystemClock.elapsedRealtime() * 1000L - this.stopTimestampUs) * (long)this.outputSampleRate / 1000000L;
         return Math.min(this.endPlaybackHeadPosition, this.stopPlaybackHeadPosition + var7);
      } else {
         int var1 = var6.getPlayState();
         if (var1 == 1) {
            return 0L;
         } else {
            long var4 = 4294967295L & (long)var6.getPlaybackHeadPosition();
            long var2 = var4;
            if (this.needsPassthroughWorkarounds) {
               if (var1 == 2 && var4 == 0L) {
                  this.passthroughWorkaroundPauseOffset = this.lastRawPlaybackHeadPosition;
               }

               var2 = var4 + this.passthroughWorkaroundPauseOffset;
            }

            if (Util.SDK_INT <= 29) {
               if (var2 == 0L && this.lastRawPlaybackHeadPosition > 0L && var1 == 3) {
                  if (this.forceResetWorkaroundTimeMs == -9223372036854775807L) {
                     this.forceResetWorkaroundTimeMs = SystemClock.elapsedRealtime();
                  }

                  return this.lastRawPlaybackHeadPosition;
               }

               this.forceResetWorkaroundTimeMs = -9223372036854775807L;
            }

            if (this.lastRawPlaybackHeadPosition > var2) {
               this.rawPlaybackHeadWrapCount++;
            }

            this.lastRawPlaybackHeadPosition = var2;
            return var2 + (this.rawPlaybackHeadWrapCount << 32);
         }
      }
   }

   private long getPlaybackHeadPositionUs() {
      return this.framesToDurationUs(this.getPlaybackHeadPosition());
   }

   private void maybePollAndCheckTimestamp(long var1, long var3) {
      AudioTimestampPoller var9 = (AudioTimestampPoller)Assertions.checkNotNull(this.audioTimestampPoller);
      if (var9.maybePollTimestamp(var1)) {
         long var7 = var9.getTimestampSystemTimeUs();
         long var5 = var9.getTimestampPositionFrames();
         if (Math.abs(var7 - var1) > 5000000L) {
            this.listener.onSystemTimeUsMismatch(var5, var7, var1, var3);
            var9.rejectTimestamp();
         } else if (Math.abs(this.framesToDurationUs(var5) - var3) > 5000000L) {
            this.listener.onPositionFramesMismatch(var5, var7, var1, var3);
            var9.rejectTimestamp();
         } else {
            var9.acceptTimestamp();
         }
      }
   }

   private void maybeSampleSyncParams() {
      long var3 = this.getPlaybackHeadPositionUs();
      if (var3 != 0L) {
         long var5 = System.nanoTime() / 1000L;
         if (var5 - this.lastPlayheadSampleTimeUs >= 30000L) {
            long[] var7 = this.playheadOffsets;
            int var1 = this.nextPlayheadOffsetIndex;
            var7[var1] = var3 - var5;
            this.nextPlayheadOffsetIndex = (var1 + 1) % 10;
            var1 = this.playheadOffsetCount;
            if (var1 < 10) {
               this.playheadOffsetCount = var1 + 1;
            }

            this.lastPlayheadSampleTimeUs = var5;
            this.smoothedPlayheadOffsetUs = 0L;
            var1 = 0;

            while (true) {
               int var2 = this.playheadOffsetCount;
               if (var1 >= var2) {
                  break;
               }

               this.smoothedPlayheadOffsetUs = this.smoothedPlayheadOffsetUs + this.playheadOffsets[var1] / (long)var2;
               var1++;
            }
         }

         if (!this.needsPassthroughWorkarounds) {
            this.maybePollAndCheckTimestamp(var5, var3);
            this.maybeUpdateLatency(var5);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void maybeUpdateLatency(long var1) {
      if (this.isOutputPcm) {
         Method var5 = this.getLatencyMethod;
         if (var5 != null && var1 - this.lastLatencySampleTimeUs >= 500000L) {
            label27: {
               label33: {
                  long var8;
                  try {
                     long var3 = (long)((Integer)Util.castNonNull((Integer)var5.invoke(Assertions.checkNotNull(this.audioTrack)))).intValue() * 1000L
                        - this.bufferSizeUs;
                     this.latencyUs = var3;
                     var8 = Math.max(var3, 0L);
                     this.latencyUs = var8;
                  } catch (Exception var7) {
                     boolean var10001 = false;
                     break label33;
                  }

                  if (var8 <= 5000000L) {
                     break label27;
                  }

                  try {
                     this.listener.onInvalidLatency(var8);
                     this.latencyUs = 0L;
                     break label27;
                  } catch (Exception var6) {
                     boolean var9 = false;
                  }
               }

               this.getLatencyMethod = null;
            }

            this.lastLatencySampleTimeUs = var1;
         }
      }
   }

   private static boolean needsPassthroughWorkarounds(int var0) {
      boolean var1;
      if (Util.SDK_INT >= 23 || var0 != 5 && var0 != 6) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private void resetSyncParams() {
      this.smoothedPlayheadOffsetUs = 0L;
      this.playheadOffsetCount = 0;
      this.nextPlayheadOffsetIndex = 0;
      this.lastPlayheadSampleTimeUs = 0L;
      this.lastSystemTimeUs = 0L;
      this.previousModeSystemTimeUs = 0L;
      this.notifiedPositionIncreasing = false;
   }

   public int getAvailableBufferSize(long var1) {
      int var3 = (int)(var1 - this.getPlaybackHeadPosition() * (long)this.outputPcmFrameSize);
      return this.bufferSize - var3;
   }

   public long getCurrentPositionUs(boolean var1) {
      if (((AudioTrack)Assertions.checkNotNull(this.audioTrack)).getPlayState() == 3) {
         this.maybeSampleSyncParams();
      }

      long var6 = System.nanoTime() / 1000L;
      AudioTimestampPoller var13 = (AudioTimestampPoller)Assertions.checkNotNull(this.audioTimestampPoller);
      boolean var12 = var13.hasAdvancingTimestamp();
      long var2;
      if (var12) {
         var2 = this.framesToDurationUs(var13.getTimestampPositionFrames())
            + Util.getMediaDurationForPlayoutDuration(var6 - var13.getTimestampSystemTimeUs(), this.audioTrackPlaybackSpeed);
      } else {
         long var4;
         if (this.playheadOffsetCount == 0) {
            var4 = this.getPlaybackHeadPositionUs();
         } else {
            var4 = this.smoothedPlayheadOffsetUs + var6;
         }

         var2 = var4;
         if (!var1) {
            var2 = Math.max(0L, var4 - this.latencyUs);
         }
      }

      if (this.lastSampleUsedGetTimestampMode != var12) {
         this.previousModeSystemTimeUs = this.lastSystemTimeUs;
         this.previousModePositionUs = this.lastPositionUs;
      }

      long var10 = var6 - this.previousModeSystemTimeUs;
      long var16 = var2;
      if (var10 < 1000000L) {
         long var8 = this.previousModePositionUs;
         var16 = Util.getMediaDurationForPlayoutDuration(var10, this.audioTrackPlaybackSpeed);
         var10 = var10 * 1000L / 1000000L;
         var16 = (var2 * var10 + (1000L - var10) * (var8 + var16)) / 1000L;
      }

      if (!this.notifiedPositionIncreasing) {
         var2 = this.lastPositionUs;
         if (var16 > var2) {
            this.notifiedPositionIncreasing = true;
            long var18 = Util.getPlayoutDurationForMediaDuration(Util.usToMs(var16 - var2), this.audioTrackPlaybackSpeed);
            var2 = System.currentTimeMillis();
            var18 = Util.usToMs(var18);
            this.listener.onPositionAdvancing(var2 - var18);
         }
      }

      this.lastSystemTimeUs = var6;
      this.lastPositionUs = var16;
      this.lastSampleUsedGetTimestampMode = var12;
      return var16;
   }

   public long getPendingBufferDurationMs(long var1) {
      return Util.usToMs(this.framesToDurationUs(var1 - this.getPlaybackHeadPosition()));
   }

   public void handleEndOfStream(long var1) {
      this.stopPlaybackHeadPosition = this.getPlaybackHeadPosition();
      this.stopTimestampUs = SystemClock.elapsedRealtime() * 1000L;
      this.endPlaybackHeadPosition = var1;
   }

   public boolean hasPendingData(long var1) {
      boolean var3;
      if (var1 <= this.getPlaybackHeadPosition() && !this.forceHasPendingData()) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public boolean isPlaying() {
      boolean var1;
      if (((AudioTrack)Assertions.checkNotNull(this.audioTrack)).getPlayState() == 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isStalled(long var1) {
      boolean var3;
      if (this.forceResetWorkaroundTimeMs != -9223372036854775807L && var1 > 0L && SystemClock.elapsedRealtime() - this.forceResetWorkaroundTimeMs >= 200L) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public boolean mayHandleBuffer(long var1) {
      int var3 = ((AudioTrack)Assertions.checkNotNull(this.audioTrack)).getPlayState();
      if (this.needsPassthroughWorkarounds) {
         if (var3 == 2) {
            this.hasData = false;
            return false;
         }

         if (var3 == 1 && this.getPlaybackHeadPosition() == 0L) {
            return false;
         }
      }

      boolean var5 = this.hasData;
      boolean var4 = this.hasPendingData(var1);
      this.hasData = var4;
      if (var5 && !var4 && var3 != 1) {
         this.listener.onUnderrun(this.bufferSize, Util.usToMs(this.bufferSizeUs));
      }

      return true;
   }

   public boolean pause() {
      this.resetSyncParams();
      if (this.stopTimestampUs == -9223372036854775807L) {
         ((AudioTimestampPoller)Assertions.checkNotNull(this.audioTimestampPoller)).reset();
         return true;
      } else {
         return false;
      }
   }

   public void reset() {
      this.resetSyncParams();
      this.audioTrack = null;
      this.audioTimestampPoller = null;
   }

   public void setAudioTrack(AudioTrack var1, boolean var2, int var3, int var4, int var5) {
      this.audioTrack = var1;
      this.outputPcmFrameSize = var4;
      this.bufferSize = var5;
      this.audioTimestampPoller = new AudioTimestampPoller(var1);
      this.outputSampleRate = var1.getSampleRate();
      if (var2 && needsPassthroughWorkarounds(var3)) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.needsPassthroughWorkarounds = var2;
      var2 = Util.isEncodingLinearPcm(var3);
      this.isOutputPcm = var2;
      long var6;
      if (var2) {
         var6 = this.framesToDurationUs((long)(var5 / var4));
      } else {
         var6 = -9223372036854775807L;
      }

      this.bufferSizeUs = var6;
      this.lastRawPlaybackHeadPosition = 0L;
      this.rawPlaybackHeadWrapCount = 0L;
      this.passthroughWorkaroundPauseOffset = 0L;
      this.hasData = false;
      this.stopTimestampUs = -9223372036854775807L;
      this.forceResetWorkaroundTimeMs = -9223372036854775807L;
      this.lastLatencySampleTimeUs = 0L;
      this.latencyUs = 0L;
      this.audioTrackPlaybackSpeed = 1.0F;
   }

   public void setAudioTrackPlaybackSpeed(float var1) {
      this.audioTrackPlaybackSpeed = var1;
      AudioTimestampPoller var2 = this.audioTimestampPoller;
      if (var2 != null) {
         var2.reset();
      }
   }

   public void start() {
      ((AudioTimestampPoller)Assertions.checkNotNull(this.audioTimestampPoller)).reset();
   }

   public interface Listener {
      void onInvalidLatency(long var1);

      void onPositionAdvancing(long var1);

      void onPositionFramesMismatch(long var1, long var3, long var5, long var7);

      void onSystemTimeUsMismatch(long var1, long var3, long var5, long var7);

      void onUnderrun(int var1, long var2);
   }
}
