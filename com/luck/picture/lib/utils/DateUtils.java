package com.luck.picture.lib.utils;

import android.content.Context;
import com.luck.picture.lib.R;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Date;
import java.util.Locale;

public class DateUtils {
   private static final SimpleDateFormat SDF = new SimpleDateFormat("yyyy-MM");
   private static final SimpleDateFormat SDF_YEAR = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss");
   private static final SimpleDateFormat SF = new SimpleDateFormat("yyyyMMddHHmmssSSS");

   public static String cdTime(long var0, long var2) {
      var0 = var2 - var0;
      String var6;
      if (var0 > 1000L) {
         StringBuilder var4 = new StringBuilder();
         var4.append(var0 / 1000L);
         var4.append("秒");
         var6 = var4.toString();
      } else {
         StringBuilder var7 = new StringBuilder();
         var7.append(var0);
         var7.append("毫秒");
         var6 = var7.toString();
      }

      return var6;
   }

   public static int dateDiffer(long var0) {
      try {
         var0 = Math.abs(getCurrentTimeMillis() - var0);
      } catch (Exception var3) {
         var3.printStackTrace();
         return -1;
      }

      return (int)var0;
   }

   public static String formatDurationTime(long var0) {
      long var2 = var0;
      if (var0 == -9223372036854775807L) {
         var2 = 0L;
      }

      String var6;
      if (var2 < 0L) {
         var6 = "-";
      } else {
         var6 = "";
      }

      long var4 = (Math.abs(var2) + 500L) / 1000L;
      var0 = var4 % 60L;
      var2 = var4 / 60L % 60L;
      var4 /= 3600L;
      if (var4 > 0L) {
         var6 = String.format(Locale.getDefault(), "%s%d:%02d:%02d", var6, var4, var2, var0);
      } else {
         var6 = String.format(Locale.getDefault(), "%s%02d:%02d", var6, var2, var0);
      }

      return var6;
   }

   public static String getCreateFileName() {
      long var0 = System.currentTimeMillis();
      return SF.format(Long.valueOf(var0));
   }

   public static String getCreateFileName(String var0) {
      long var1 = System.currentTimeMillis();
      StringBuilder var3 = new StringBuilder();
      var3.append(var0);
      var3.append(SF.format(Long.valueOf(var1)));
      return var3.toString();
   }

   public static long getCurrentTimeMillis() {
      String var1 = ValueOf.toString(System.currentTimeMillis());
      String var0 = var1;
      if (var1.length() > 10) {
         var0 = var1.substring(0, 10);
      }

      return ValueOf.toLong(var0);
   }

   public static String getDataFormat(Context var0, long var1) {
      if (String.valueOf(var1).length() <= 10) {
         var1 *= 1000L;
      }

      if (isThisWeek(var1)) {
         return var0.getString(R.string.ps_current_week);
      } else {
         return isThisMonth(var1) ? var0.getString(R.string.ps_current_month) : SDF.format(Long.valueOf(var1));
      }
   }

   public static String getYearDataFormat(long var0) {
      if (String.valueOf(var0).length() <= 10) {
         var0 *= 1000L;
      }

      return SDF_YEAR.format(Long.valueOf(var0));
   }

   public static boolean isThisMonth(long var0) {
      Date var2 = new Date(var0);
      SimpleDateFormat var3 = SDF;
      return var3.format(var2).equals(var3.format(new Date()));
   }

   private static boolean isThisWeek(long var0) {
      Calendar var4 = Calendar.getInstance();
      int var2 = var4.get(3);
      var4.setTime(new Date(var0));
      boolean var3;
      if (var4.get(3) == var2) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   public static long millisecondToSecond(long var0) {
      return (Math.abs(var0) + 500L) / 1000L * 1000L;
   }
}
