package com.google.android.exoplayer2.drm;

import android.util.Pair;
import java.util.Map;

public final class WidevineUtil {
   public static final String PROPERTY_LICENSE_DURATION_REMAINING = "LicenseDurationRemaining";
   public static final String PROPERTY_PLAYBACK_DURATION_REMAINING = "PlaybackDurationRemaining";

   private WidevineUtil() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static long getDurationRemainingSec(Map<String, String> var0, String var1) {
      if (var0 != null) {
         try {
            var6 = (String)var0.get(var1);
         } catch (NumberFormatException var5) {
            boolean var10001 = false;
            return -9223372036854775807L;
         }

         if (var6 != null) {
            try {
               return Long.parseLong(var6);
            } catch (NumberFormatException var4) {
               boolean var7 = false;
            }
         }
      }

      return -9223372036854775807L;
   }

   public static Pair<Long, Long> getLicenseDurationRemainingSec(DrmSession var0) {
      Map var1 = var0.queryKeyStatus();
      return var1 == null
         ? null
         : new Pair(getDurationRemainingSec(var1, "LicenseDurationRemaining"), getDurationRemainingSec(var1, "PlaybackDurationRemaining"));
   }
}
