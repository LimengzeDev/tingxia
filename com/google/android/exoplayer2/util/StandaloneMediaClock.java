package com.google.android.exoplayer2.util;

import com.google.android.exoplayer2.PlaybackParameters;

public final class StandaloneMediaClock implements MediaClock {
   private long baseElapsedMs;
   private long baseUs;
   private final Clock clock;
   private PlaybackParameters playbackParameters;
   private boolean started;

   public StandaloneMediaClock(Clock var1) {
      this.clock = var1;
      this.playbackParameters = PlaybackParameters.DEFAULT;
   }

   public PlaybackParameters getPlaybackParameters() {
      return this.playbackParameters;
   }

   public long getPositionUs() {
      long var3 = this.baseUs;
      long var1 = var3;
      if (this.started) {
         var1 = this.clock.elapsedRealtime() - this.baseElapsedMs;
         if (this.playbackParameters.speed == 1.0F) {
            var1 = Util.msToUs(var1);
         } else {
            var1 = this.playbackParameters.getMediaTimeUsForPlayoutTimeMs(var1);
         }

         var1 = var3 + var1;
      }

      return var1;
   }

   public void resetPosition(long var1) {
      this.baseUs = var1;
      if (this.started) {
         this.baseElapsedMs = this.clock.elapsedRealtime();
      }
   }

   public void setPlaybackParameters(PlaybackParameters var1) {
      if (this.started) {
         this.resetPosition(this.getPositionUs());
      }

      this.playbackParameters = var1;
   }

   public void start() {
      if (!this.started) {
         this.baseElapsedMs = this.clock.elapsedRealtime();
         this.started = true;
      }
   }

   public void stop() {
      if (this.started) {
         this.resetPosition(this.getPositionUs());
         this.started = false;
      }
   }
}
