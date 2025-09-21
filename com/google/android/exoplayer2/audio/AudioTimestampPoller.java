package com.google.android.exoplayer2.audio;

import android.media.AudioTimestamp;
import android.media.AudioTrack;
import com.google.android.exoplayer2.util.Util;

final class AudioTimestampPoller {
   private static final int ERROR_POLL_INTERVAL_US = 500000;
   private static final int FAST_POLL_INTERVAL_US = 10000;
   private static final int INITIALIZING_DURATION_US = 500000;
   private static final int SLOW_POLL_INTERVAL_US = 10000000;
   private static final int STATE_ERROR = 4;
   private static final int STATE_INITIALIZING = 0;
   private static final int STATE_NO_TIMESTAMP = 3;
   private static final int STATE_TIMESTAMP = 1;
   private static final int STATE_TIMESTAMP_ADVANCING = 2;
   private final AudioTimestampPoller.AudioTimestampV19 audioTimestamp;
   private long initialTimestampPositionFrames;
   private long initializeSystemTimeUs;
   private long lastTimestampSampleTimeUs;
   private long sampleIntervalUs;
   private int state;

   public AudioTimestampPoller(AudioTrack var1) {
      if (Util.SDK_INT >= 19) {
         this.audioTimestamp = new AudioTimestampPoller.AudioTimestampV19(var1);
         this.reset();
      } else {
         this.audioTimestamp = null;
         this.updateState(3);
      }
   }

   private void updateState(int var1) {
      this.state = var1;
      if (var1 != 0) {
         if (var1 != 1) {
            if (var1 != 2 && var1 != 3) {
               if (var1 != 4) {
                  throw new IllegalStateException();
               }

               this.sampleIntervalUs = 500000L;
            } else {
               this.sampleIntervalUs = 10000000L;
            }
         } else {
            this.sampleIntervalUs = 10000L;
         }
      } else {
         this.lastTimestampSampleTimeUs = 0L;
         this.initialTimestampPositionFrames = -1L;
         this.initializeSystemTimeUs = System.nanoTime() / 1000L;
         this.sampleIntervalUs = 10000L;
      }
   }

   public void acceptTimestamp() {
      if (this.state == 4) {
         this.reset();
      }
   }

   public long getTimestampPositionFrames() {
      AudioTimestampPoller.AudioTimestampV19 var3 = this.audioTimestamp;
      long var1;
      if (var3 != null) {
         var1 = var3.getTimestampPositionFrames();
      } else {
         var1 = -1L;
      }

      return var1;
   }

   public long getTimestampSystemTimeUs() {
      AudioTimestampPoller.AudioTimestampV19 var3 = this.audioTimestamp;
      long var1;
      if (var3 != null) {
         var1 = var3.getTimestampSystemTimeUs();
      } else {
         var1 = -9223372036854775807L;
      }

      return var1;
   }

   public boolean hasAdvancingTimestamp() {
      boolean var1;
      if (this.state == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean hasTimestamp() {
      int var1 = this.state;
      boolean var3 = true;
      boolean var2 = var3;
      if (var1 != 1) {
         if (var1 == 2) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      return var2;
   }

   public boolean maybePollTimestamp(long var1) {
      AudioTimestampPoller.AudioTimestampV19 var7 = this.audioTimestamp;
      boolean var5 = false;
      boolean var4 = var5;
      if (var7 != null) {
         if (var1 - this.lastTimestampSampleTimeUs < this.sampleIntervalUs) {
            var4 = var5;
         } else {
            this.lastTimestampSampleTimeUs = var1;
            boolean var6 = var7.maybeUpdateTimestamp();
            int var3 = this.state;
            if (var3 != 0) {
               if (var3 != 1) {
                  if (var3 != 2) {
                     if (var3 != 3) {
                        if (var3 != 4) {
                           throw new IllegalStateException();
                        }
                     } else if (var6) {
                        this.reset();
                     }
                  } else if (!var6) {
                     this.reset();
                  }
               } else if (var6) {
                  if (this.audioTimestamp.getTimestampPositionFrames() > this.initialTimestampPositionFrames) {
                     this.updateState(2);
                  }
               } else {
                  this.reset();
               }
            } else if (var6) {
               if (this.audioTimestamp.getTimestampSystemTimeUs() < this.initializeSystemTimeUs) {
                  return var5;
               }

               this.initialTimestampPositionFrames = this.audioTimestamp.getTimestampPositionFrames();
               this.updateState(1);
            } else if (var1 - this.initializeSystemTimeUs > 500000L) {
               this.updateState(3);
            }

            var4 = var6;
         }
      }

      return var4;
   }

   public void rejectTimestamp() {
      this.updateState(4);
   }

   public void reset() {
      if (this.audioTimestamp != null) {
         this.updateState(0);
      }
   }

   private static final class AudioTimestampV19 {
      private final AudioTimestamp audioTimestamp;
      private final AudioTrack audioTrack;
      private long lastTimestampPositionFrames;
      private long lastTimestampRawPositionFrames;
      private long rawTimestampFramePositionWrapCount;

      public AudioTimestampV19(AudioTrack var1) {
         this.audioTrack = var1;
         this.audioTimestamp = new AudioTimestamp();
      }

      public long getTimestampPositionFrames() {
         return this.lastTimestampPositionFrames;
      }

      public long getTimestampSystemTimeUs() {
         return this.audioTimestamp.nanoTime / 1000L;
      }

      public boolean maybeUpdateTimestamp() {
         boolean var1 = this.audioTrack.getTimestamp(this.audioTimestamp);
         if (var1) {
            long var2 = this.audioTimestamp.framePosition;
            if (this.lastTimestampRawPositionFrames > var2) {
               this.rawTimestampFramePositionWrapCount++;
            }

            this.lastTimestampRawPositionFrames = var2;
            this.lastTimestampPositionFrames = var2 + (this.rawTimestampFramePositionWrapCount << 32);
         }

         return var1;
      }
   }
}
