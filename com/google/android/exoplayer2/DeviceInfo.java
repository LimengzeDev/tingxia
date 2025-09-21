package com.google.android.exoplayer2;

import android.os.Bundle;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class DeviceInfo implements Bundleable {
   public static final Bundleable.Creator<DeviceInfo> CREATOR = DeviceInfo$$ExternalSyntheticLambda0.INSTANCE;
   private static final int FIELD_MAX_VOLUME = 2;
   private static final int FIELD_MIN_VOLUME = 1;
   private static final int FIELD_PLAYBACK_TYPE = 0;
   public static final int PLAYBACK_TYPE_LOCAL = 0;
   public static final int PLAYBACK_TYPE_REMOTE = 1;
   public static final DeviceInfo UNKNOWN = new DeviceInfo(0, 0, 0);
   public final int maxVolume;
   public final int minVolume;
   public final int playbackType;

   public DeviceInfo(int var1, int var2, int var3) {
      this.playbackType = var1;
      this.minVolume = var2;
      this.maxVolume = var3;
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof DeviceInfo)) {
         return false;
      } else {
         var1 = var1;
         if (this.playbackType != var1.playbackType || this.minVolume != var1.minVolume || this.maxVolume != var1.maxVolume) {
            var2 = false;
         }

         return var2;
      }
   }

   @Override
   public int hashCode() {
      return ((527 + this.playbackType) * 31 + this.minVolume) * 31 + this.maxVolume;
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), this.playbackType);
      var1.putInt(keyForField(1), this.minVolume);
      var1.putInt(keyForField(2), this.maxVolume);
      return var1;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface PlaybackType {
   }
}
