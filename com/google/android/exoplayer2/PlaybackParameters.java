package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;

public final class PlaybackParameters implements Bundleable {
   public static final Bundleable.Creator<PlaybackParameters> CREATOR = PlaybackParameters$$ExternalSyntheticLambda0.INSTANCE;
   public static final PlaybackParameters DEFAULT = new PlaybackParameters(1.0F);
   private static final int FIELD_PITCH = 1;
   private static final int FIELD_SPEED = 0;
   public final float pitch;
   private final int scaledUsPerMs;
   public final float speed;

   public PlaybackParameters(float var1) {
      this(var1, 1.0F);
   }

   public PlaybackParameters(float var1, float var2) {
      boolean var4 = true;
      boolean var3;
      if (var1 > 0.0F) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      if (var2 > 0.0F) {
         var3 = var4;
      } else {
         var3 = false;
      }

      Assertions.checkArgument(var3);
      this.speed = var1;
      this.pitch = var2;
      this.scaledUsPerMs = Math.round(var1 * 1000.0F);
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (this.speed != var1.speed || this.pitch != var1.pitch) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public long getMediaTimeUsForPlayoutTimeMs(long var1) {
      return var1 * (long)this.scaledUsPerMs;
   }

   @Override
   public int hashCode() {
      return (527 + Float.floatToRawIntBits(this.speed)) * 31 + Float.floatToRawIntBits(this.pitch);
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putFloat(keyForField(0), this.speed);
      var1.putFloat(keyForField(1), this.pitch);
      return var1;
   }

   @Override
   public String toString() {
      return Util.formatInvariant("PlaybackParameters(speed=%.2f, pitch=%.2f)", new Object[]{this.speed, this.pitch});
   }

   public PlaybackParameters withSpeed(float var1) {
      return new PlaybackParameters(var1, this.pitch);
   }
}
