package com.google.android.exoplayer2.offline;

// $VF: synthetic class
public final class DownloadCursor$-CC {
   public static boolean $default$isAfterLast(DownloadCursor var0) {
      int var1 = var0.getCount();
      boolean var2 = true;
      if (var1 == 0) {
         return true;
      } else {
         if (var0.getPosition() != var0.getCount()) {
            var2 = false;
         }

         return var2;
      }
   }

   public static boolean $default$isBeforeFirst(DownloadCursor var0) {
      int var1 = var0.getCount();
      boolean var2 = true;
      if (var1 == 0) {
         return true;
      } else {
         if (var0.getPosition() != -1) {
            var2 = false;
         }

         return var2;
      }
   }

   public static boolean $default$isFirst(DownloadCursor var0) {
      boolean var1;
      if (var0.getPosition() == 0 && var0.getCount() != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean $default$isLast(DownloadCursor var0) {
      int var1 = var0.getCount();
      boolean var2;
      if (var0.getPosition() == var1 - 1 && var1 != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static boolean $default$moveToFirst(DownloadCursor var0) {
      return var0.moveToPosition(0);
   }

   public static boolean $default$moveToLast(DownloadCursor var0) {
      return var0.moveToPosition(var0.getCount() - 1);
   }

   public static boolean $default$moveToNext(DownloadCursor var0) {
      return var0.moveToPosition(var0.getPosition() + 1);
   }

   public static boolean $default$moveToPrevious(DownloadCursor var0) {
      return var0.moveToPosition(var0.getPosition() - 1);
   }
}
