package com.google.android.exoplayer2;

import android.os.SystemClock;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Longs;

public final class DefaultLivePlaybackSpeedControl implements LivePlaybackSpeedControl {
   public static final float DEFAULT_FALLBACK_MAX_PLAYBACK_SPEED = 1.03F;
   public static final float DEFAULT_FALLBACK_MIN_PLAYBACK_SPEED = 0.97F;
   public static final long DEFAULT_MAX_LIVE_OFFSET_ERROR_MS_FOR_UNIT_SPEED = 20L;
   public static final float DEFAULT_MIN_POSSIBLE_LIVE_OFFSET_SMOOTHING_FACTOR = 0.999F;
   public static final long DEFAULT_MIN_UPDATE_INTERVAL_MS = 1000L;
   public static final float DEFAULT_PROPORTIONAL_CONTROL_FACTOR = 0.1F;
   public static final long DEFAULT_TARGET_LIVE_OFFSET_INCREMENT_ON_REBUFFER_MS = 500L;
   private float adjustedPlaybackSpeed;
   private long currentTargetLiveOffsetUs;
   private final float fallbackMaxPlaybackSpeed;
   private final float fallbackMinPlaybackSpeed;
   private long idealTargetLiveOffsetUs;
   private long lastPlaybackSpeedUpdateMs;
   private final long maxLiveOffsetErrorUsForUnitSpeed;
   private float maxPlaybackSpeed;
   private long maxTargetLiveOffsetUs;
   private long mediaConfigurationTargetLiveOffsetUs;
   private float minPlaybackSpeed;
   private final float minPossibleLiveOffsetSmoothingFactor;
   private long minTargetLiveOffsetUs;
   private final long minUpdateIntervalMs;
   private final float proportionalControlFactor;
   private long smoothedMinPossibleLiveOffsetDeviationUs;
   private long smoothedMinPossibleLiveOffsetUs;
   private long targetLiveOffsetOverrideUs;
   private final long targetLiveOffsetRebufferDeltaUs;

   private DefaultLivePlaybackSpeedControl(float var1, float var2, long var3, float var5, long var6, long var8, float var10) {
      this.fallbackMinPlaybackSpeed = var1;
      this.fallbackMaxPlaybackSpeed = var2;
      this.minUpdateIntervalMs = var3;
      this.proportionalControlFactor = var5;
      this.maxLiveOffsetErrorUsForUnitSpeed = var6;
      this.targetLiveOffsetRebufferDeltaUs = var8;
      this.minPossibleLiveOffsetSmoothingFactor = var10;
      this.mediaConfigurationTargetLiveOffsetUs = -9223372036854775807L;
      this.targetLiveOffsetOverrideUs = -9223372036854775807L;
      this.minTargetLiveOffsetUs = -9223372036854775807L;
      this.maxTargetLiveOffsetUs = -9223372036854775807L;
      this.minPlaybackSpeed = var1;
      this.maxPlaybackSpeed = var2;
      this.adjustedPlaybackSpeed = 1.0F;
      this.lastPlaybackSpeedUpdateMs = -9223372036854775807L;
      this.idealTargetLiveOffsetUs = -9223372036854775807L;
      this.currentTargetLiveOffsetUs = -9223372036854775807L;
      this.smoothedMinPossibleLiveOffsetUs = -9223372036854775807L;
      this.smoothedMinPossibleLiveOffsetDeviationUs = -9223372036854775807L;
   }

   private void adjustTargetLiveOffsetUs(long var1) {
      long var5 = this.smoothedMinPossibleLiveOffsetUs + this.smoothedMinPossibleLiveOffsetDeviationUs * 3L;
      if (this.currentTargetLiveOffsetUs > var5) {
         var1 = Util.msToUs(this.minUpdateIntervalMs);
         float var4 = this.adjustedPlaybackSpeed;
         float var3 = (float)var1;
         long var7 = (long)((var4 - 1.0F) * var3);
         var1 = (long)((this.maxPlaybackSpeed - 1.0F) * var3);
         this.currentTargetLiveOffsetUs = Longs.max(new long[]{var5, this.idealTargetLiveOffsetUs, this.currentTargetLiveOffsetUs - (var7 + var1)});
      } else {
         var1 = Util.constrainValue(
            var1 - (long)(Math.max(0.0F, this.adjustedPlaybackSpeed - 1.0F) / this.proportionalControlFactor), this.currentTargetLiveOffsetUs, var5
         );
         this.currentTargetLiveOffsetUs = var1;
         var5 = this.maxTargetLiveOffsetUs;
         if (var5 != -9223372036854775807L && var1 > var5) {
            this.currentTargetLiveOffsetUs = var5;
         }
      }
   }

   private void maybeResetTargetLiveOffsetUs() {
      long var3 = this.mediaConfigurationTargetLiveOffsetUs;
      if (var3 != -9223372036854775807L) {
         long var1 = this.targetLiveOffsetOverrideUs;
         if (var1 != -9223372036854775807L) {
            var3 = var1;
         }

         long var5 = this.minTargetLiveOffsetUs;
         var1 = var3;
         if (var5 != -9223372036854775807L) {
            var1 = var3;
            if (var3 < var5) {
               var1 = var5;
            }
         }

         var5 = this.maxTargetLiveOffsetUs;
         var3 = var1;
         if (var5 != -9223372036854775807L) {
            var3 = var1;
            if (var1 > var5) {
               var3 = var5;
            }
         }
      } else {
         var3 = -9223372036854775807L;
      }

      if (this.idealTargetLiveOffsetUs != var3) {
         this.idealTargetLiveOffsetUs = var3;
         this.currentTargetLiveOffsetUs = var3;
         this.smoothedMinPossibleLiveOffsetUs = -9223372036854775807L;
         this.smoothedMinPossibleLiveOffsetDeviationUs = -9223372036854775807L;
         this.lastPlaybackSpeedUpdateMs = -9223372036854775807L;
      }
   }

   private static long smooth(long var0, long var2, float var4) {
      return (long)((float)var0 * var4 + (1.0F - var4) * (float)var2);
   }

   private void updateSmoothedMinPossibleLiveOffsetUs(long var1, long var3) {
      var1 -= var3;
      var3 = this.smoothedMinPossibleLiveOffsetUs;
      if (var3 == -9223372036854775807L) {
         this.smoothedMinPossibleLiveOffsetUs = var1;
         this.smoothedMinPossibleLiveOffsetDeviationUs = 0L;
      } else {
         var3 = Math.max(var1, smooth(var3, var1, this.minPossibleLiveOffsetSmoothingFactor));
         this.smoothedMinPossibleLiveOffsetUs = var3;
         var1 = Math.abs(var1 - var3);
         this.smoothedMinPossibleLiveOffsetDeviationUs = smooth(this.smoothedMinPossibleLiveOffsetDeviationUs, var1, this.minPossibleLiveOffsetSmoothingFactor);
      }
   }

   @Override
   public float getAdjustedPlaybackSpeed(long var1, long var3) {
      if (this.mediaConfigurationTargetLiveOffsetUs == -9223372036854775807L) {
         return 1.0F;
      } else {
         this.updateSmoothedMinPossibleLiveOffsetUs(var1, var3);
         if (this.lastPlaybackSpeedUpdateMs != -9223372036854775807L
            && SystemClock.elapsedRealtime() - this.lastPlaybackSpeedUpdateMs < this.minUpdateIntervalMs) {
            return this.adjustedPlaybackSpeed;
         } else {
            this.lastPlaybackSpeedUpdateMs = SystemClock.elapsedRealtime();
            this.adjustTargetLiveOffsetUs(var1);
            var1 -= this.currentTargetLiveOffsetUs;
            if (Math.abs(var1) < this.maxLiveOffsetErrorUsForUnitSpeed) {
               this.adjustedPlaybackSpeed = 1.0F;
            } else {
               this.adjustedPlaybackSpeed = Util.constrainValue(
                  this.proportionalControlFactor * (float)var1 + 1.0F, this.minPlaybackSpeed, this.maxPlaybackSpeed
               );
            }

            return this.adjustedPlaybackSpeed;
         }
      }
   }

   @Override
   public long getTargetLiveOffsetUs() {
      return this.currentTargetLiveOffsetUs;
   }

   @Override
   public void notifyRebuffer() {
      long var1 = this.currentTargetLiveOffsetUs;
      if (var1 != -9223372036854775807L) {
         var1 += this.targetLiveOffsetRebufferDeltaUs;
         this.currentTargetLiveOffsetUs = var1;
         long var3 = this.maxTargetLiveOffsetUs;
         if (var3 != -9223372036854775807L && var1 > var3) {
            this.currentTargetLiveOffsetUs = var3;
         }

         this.lastPlaybackSpeedUpdateMs = -9223372036854775807L;
      }
   }

   @Override
   public void setLiveConfiguration(MediaItem.LiveConfiguration var1) {
      this.mediaConfigurationTargetLiveOffsetUs = Util.msToUs(var1.targetOffsetMs);
      this.minTargetLiveOffsetUs = Util.msToUs(var1.minOffsetMs);
      this.maxTargetLiveOffsetUs = Util.msToUs(var1.maxOffsetMs);
      float var2;
      if (var1.minPlaybackSpeed != -Float.MAX_VALUE) {
         var2 = var1.minPlaybackSpeed;
      } else {
         var2 = this.fallbackMinPlaybackSpeed;
      }

      this.minPlaybackSpeed = var2;
      if (var1.maxPlaybackSpeed != -Float.MAX_VALUE) {
         var2 = var1.maxPlaybackSpeed;
      } else {
         var2 = this.fallbackMaxPlaybackSpeed;
      }

      this.maxPlaybackSpeed = var2;
      if (this.minPlaybackSpeed == 1.0F && var2 == 1.0F) {
         this.mediaConfigurationTargetLiveOffsetUs = -9223372036854775807L;
      }

      this.maybeResetTargetLiveOffsetUs();
   }

   @Override
   public void setTargetLiveOffsetOverrideUs(long var1) {
      this.targetLiveOffsetOverrideUs = var1;
      this.maybeResetTargetLiveOffsetUs();
   }

   public static final class Builder {
      private float fallbackMaxPlaybackSpeed;
      private float fallbackMinPlaybackSpeed = 0.97F;
      private long maxLiveOffsetErrorUsForUnitSpeed;
      private float minPossibleLiveOffsetSmoothingFactor;
      private long minUpdateIntervalMs;
      private float proportionalControlFactorUs;
      private long targetLiveOffsetIncrementOnRebufferUs;

      public Builder() {
         this.fallbackMaxPlaybackSpeed = 1.03F;
         this.minUpdateIntervalMs = 1000L;
         this.proportionalControlFactorUs = 1.0E-7F;
         this.maxLiveOffsetErrorUsForUnitSpeed = Util.msToUs(20L);
         this.targetLiveOffsetIncrementOnRebufferUs = Util.msToUs(500L);
         this.minPossibleLiveOffsetSmoothingFactor = 0.999F;
      }

      public DefaultLivePlaybackSpeedControl build() {
         return new DefaultLivePlaybackSpeedControl(
            this.fallbackMinPlaybackSpeed,
            this.fallbackMaxPlaybackSpeed,
            this.minUpdateIntervalMs,
            this.proportionalControlFactorUs,
            this.maxLiveOffsetErrorUsForUnitSpeed,
            this.targetLiveOffsetIncrementOnRebufferUs,
            this.minPossibleLiveOffsetSmoothingFactor
         );
      }

      public DefaultLivePlaybackSpeedControl.Builder setFallbackMaxPlaybackSpeed(float var1) {
         boolean var2;
         if (var1 >= 1.0F) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkArgument(var2);
         this.fallbackMaxPlaybackSpeed = var1;
         return this;
      }

      public DefaultLivePlaybackSpeedControl.Builder setFallbackMinPlaybackSpeed(float var1) {
         boolean var2;
         if (0.0F < var1 && var1 <= 1.0F) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkArgument(var2);
         this.fallbackMinPlaybackSpeed = var1;
         return this;
      }

      public DefaultLivePlaybackSpeedControl.Builder setMaxLiveOffsetErrorMsForUnitSpeed(long var1) {
         boolean var3;
         if (var1 > 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkArgument(var3);
         this.maxLiveOffsetErrorUsForUnitSpeed = Util.msToUs(var1);
         return this;
      }

      public DefaultLivePlaybackSpeedControl.Builder setMinPossibleLiveOffsetSmoothingFactor(float var1) {
         boolean var2;
         if (var1 >= 0.0F && var1 < 1.0F) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkArgument(var2);
         this.minPossibleLiveOffsetSmoothingFactor = var1;
         return this;
      }

      public DefaultLivePlaybackSpeedControl.Builder setMinUpdateIntervalMs(long var1) {
         boolean var3;
         if (var1 > 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkArgument(var3);
         this.minUpdateIntervalMs = var1;
         return this;
      }

      public DefaultLivePlaybackSpeedControl.Builder setProportionalControlFactor(float var1) {
         boolean var2;
         if (var1 > 0.0F) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkArgument(var2);
         this.proportionalControlFactorUs = var1 / 1000000.0F;
         return this;
      }

      public DefaultLivePlaybackSpeedControl.Builder setTargetLiveOffsetIncrementOnRebufferMs(long var1) {
         boolean var3;
         if (var1 >= 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkArgument(var3);
         this.targetLiveOffsetIncrementOnRebufferUs = Util.msToUs(var1);
         return this;
      }
   }
}
