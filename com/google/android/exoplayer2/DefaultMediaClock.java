package com.google.android.exoplayer2;

import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.MediaClock;
import com.google.android.exoplayer2.util.StandaloneMediaClock;

final class DefaultMediaClock implements MediaClock {
   private boolean isUsingStandaloneClock;
   private final DefaultMediaClock.PlaybackParametersListener listener;
   private MediaClock rendererClock;
   private Renderer rendererClockSource;
   private final StandaloneMediaClock standaloneClock;
   private boolean standaloneClockIsStarted;

   public DefaultMediaClock(DefaultMediaClock.PlaybackParametersListener var1, Clock var2) {
      this.listener = var1;
      this.standaloneClock = new StandaloneMediaClock(var2);
      this.isUsingStandaloneClock = true;
   }

   private boolean shouldUseStandaloneClock(boolean var1) {
      Renderer var2 = this.rendererClockSource;
      if (var2 == null || var2.isEnded() || !this.rendererClockSource.isReady() && (var1 || this.rendererClockSource.hasReadStreamToEnd())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void syncClocks(boolean var1) {
      if (this.shouldUseStandaloneClock(var1)) {
         this.isUsingStandaloneClock = true;
         if (this.standaloneClockIsStarted) {
            this.standaloneClock.start();
         }
      } else {
         MediaClock var4 = (MediaClock)Assertions.checkNotNull(this.rendererClock);
         long var2 = var4.getPositionUs();
         if (this.isUsingStandaloneClock) {
            if (var2 < this.standaloneClock.getPositionUs()) {
               this.standaloneClock.stop();
               return;
            }

            this.isUsingStandaloneClock = false;
            if (this.standaloneClockIsStarted) {
               this.standaloneClock.start();
            }
         }

         this.standaloneClock.resetPosition(var2);
         PlaybackParameters var5 = var4.getPlaybackParameters();
         if (!var5.equals(this.standaloneClock.getPlaybackParameters())) {
            this.standaloneClock.setPlaybackParameters(var5);
            this.listener.onPlaybackParametersChanged(var5);
         }
      }
   }

   @Override
   public PlaybackParameters getPlaybackParameters() {
      MediaClock var1 = this.rendererClock;
      PlaybackParameters var2;
      if (var1 != null) {
         var2 = var1.getPlaybackParameters();
      } else {
         var2 = this.standaloneClock.getPlaybackParameters();
      }

      return var2;
   }

   @Override
   public long getPositionUs() {
      long var1;
      if (this.isUsingStandaloneClock) {
         var1 = this.standaloneClock.getPositionUs();
      } else {
         var1 = ((MediaClock)Assertions.checkNotNull(this.rendererClock)).getPositionUs();
      }

      return var1;
   }

   public void onRendererDisabled(Renderer var1) {
      if (var1 == this.rendererClockSource) {
         this.rendererClock = null;
         this.rendererClockSource = null;
         this.isUsingStandaloneClock = true;
      }
   }

   public void onRendererEnabled(Renderer var1) throws ExoPlaybackException {
      MediaClock var2 = var1.getMediaClock();
      if (var2 != null) {
         MediaClock var3 = this.rendererClock;
         if (var2 != var3) {
            if (var3 != null) {
               throw ExoPlaybackException.createForUnexpected(new IllegalStateException("Multiple renderer media clocks enabled."));
            }

            this.rendererClock = var2;
            this.rendererClockSource = var1;
            var2.setPlaybackParameters(this.standaloneClock.getPlaybackParameters());
         }
      }
   }

   public void resetPosition(long var1) {
      this.standaloneClock.resetPosition(var1);
   }

   @Override
   public void setPlaybackParameters(PlaybackParameters var1) {
      MediaClock var3 = this.rendererClock;
      PlaybackParameters var2 = var1;
      if (var3 != null) {
         var3.setPlaybackParameters(var1);
         var2 = this.rendererClock.getPlaybackParameters();
      }

      this.standaloneClock.setPlaybackParameters(var2);
   }

   public void start() {
      this.standaloneClockIsStarted = true;
      this.standaloneClock.start();
   }

   public void stop() {
      this.standaloneClockIsStarted = false;
      this.standaloneClock.stop();
   }

   public long syncAndGetPositionUs(boolean var1) {
      this.syncClocks(var1);
      return this.getPositionUs();
   }

   public interface PlaybackParametersListener {
      void onPlaybackParametersChanged(PlaybackParameters var1);
   }
}
