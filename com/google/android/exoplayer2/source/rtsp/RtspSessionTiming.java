package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class RtspSessionTiming {
   public static final RtspSessionTiming DEFAULT = new RtspSessionTiming(0L, -9223372036854775807L);
   private static final long LIVE_START_TIME = 0L;
   private static final Pattern NPT_RANGE_PATTERN = Pattern.compile("npt=([.\\d]+|now)\\s?-\\s?([.\\d]+)?");
   private static final String START_TIMING_NTP_FORMAT = "npt=%.3f-";
   public final long startTimeMs;
   public final long stopTimeMs;

   private RtspSessionTiming(long var1, long var3) {
      this.startTimeMs = var1;
      this.stopTimeMs = var3;
   }

   public static String getOffsetStartTimeTiming(long var0) {
      return Util.formatInvariant("npt=%.3f-", new Object[]{(double)var0 / 1000.0});
   }

   public static RtspSessionTiming parseTiming(String var0) throws ParserException {
      Matcher var9 = NPT_RANGE_PATTERN.matcher(var0);
      Assertions.checkArgument(var9.matches());
      boolean var6 = true;
      String var7 = (String)Assertions.checkNotNull(var9.group(1));
      long var2;
      if (var7.equals("now")) {
         var2 = 0L;
      } else {
         var2 = (long)(Float.parseFloat(var7) * 1000.0F);
      }

      var7 = var9.group(2);
      long var4;
      if (var7 != null) {
         float var1;
         try {
            var1 = Float.parseFloat(var7);
         } catch (NumberFormatException var8) {
            throw ParserException.createForMalformedManifest(var7, var8);
         }

         var4 = (long)(var1 * 1000.0F);
         if (var4 <= var2) {
            var6 = false;
         }

         Assertions.checkArgument(var6);
      } else {
         var4 = -9223372036854775807L;
      }

      return new RtspSessionTiming(var2, var4);
   }

   public long getDurationMs() {
      return this.stopTimeMs - this.startTimeMs;
   }

   public boolean isLive() {
      boolean var1;
      if (this.stopTimeMs == -9223372036854775807L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }
}
