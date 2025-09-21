package org.greenrobot.essentials;

import java.util.Calendar;

public class DateUtils {
   private static ThreadLocal<Calendar> calendarThreadLocal = new DateUtils.DefaultCalendarThreadLocal();

   public static long addDays(long var0, int var2) {
      Calendar var3 = calendarThreadLocal.get();
      var3.setTimeInMillis(var0);
      var3.add(6, var2);
      return var3.getTimeInMillis();
   }

   public static void addDays(Calendar var0, int var1) {
      var0.add(6, var1);
   }

   public static int getDayAsReadableInt(long var0) {
      Calendar var2 = calendarThreadLocal.get();
      var2.setTimeInMillis(var0);
      return getDayAsReadableInt(var2);
   }

   public static int getDayAsReadableInt(Calendar var0) {
      int var1 = var0.get(5);
      int var2 = var0.get(2);
      return var0.get(1) * 10000 + (var2 + 1) * 100 + var1;
   }

   public static int getDayDifference(long var0, long var2) {
      return (int)((var2 - var0) / 1000L / 60L / 60L / 24L);
   }

   public static int getDayDifferenceOfReadableInts(int var0, int var1) {
      long var2 = getTimeFromDayReadableInt(var0);
      return Math.round((float)((getTimeFromDayReadableInt(var1) - var2) / 1000L / 60L / 60L) / 24.0F);
   }

   public static long getTimeForDay(int var0, int var1, int var2) {
      return getTimeForDay(calendarThreadLocal.get(), var0, var1, var2);
   }

   public static long getTimeForDay(Calendar var0, int var1, int var2, int var3) {
      var0.clear();
      var0.set(var1, var2 - 1, var3);
      return var0.getTimeInMillis();
   }

   public static long getTimeFromDayReadableInt(int var0) {
      return getTimeFromDayReadableInt(calendarThreadLocal.get(), var0, 0);
   }

   public static long getTimeFromDayReadableInt(Calendar var0, int var1, int var2) {
      int var3 = var1 / 100;
      int var4 = var1 / 10000;
      var0.clear();
      var0.set(11, var2);
      var0.set(5, var1 % 100);
      var0.set(2, var3 % 100 - 1);
      var0.set(1, var4);
      return var0.getTimeInMillis();
   }

   public static void setTime(Calendar var0, int var1, int var2, int var3, int var4) {
      var0.set(11, var1);
      var0.set(12, var2);
      var0.set(13, var3);
      var0.set(14, var4);
   }

   public static final class DefaultCalendarThreadLocal extends ThreadLocal<Calendar> {
      protected Calendar initialValue() {
         return Calendar.getInstance();
      }
   }
}
