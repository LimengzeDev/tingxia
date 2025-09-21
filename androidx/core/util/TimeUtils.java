package androidx.core.util;

import java.io.PrintWriter;

public final class TimeUtils {
   public static final int HUNDRED_DAY_FIELD_LEN = 19;
   private static final int SECONDS_PER_DAY = 86400;
   private static final int SECONDS_PER_HOUR = 3600;
   private static final int SECONDS_PER_MINUTE = 60;
   private static char[] sFormatStr = new char[24];
   private static final Object sFormatSync = new Object();

   private TimeUtils() {
   }

   private static int accumField(int var0, int var1, boolean var2, int var3) {
      if (var0 <= 99 && (!var2 || var3 < 3)) {
         if (var0 <= 9 && (!var2 || var3 < 2)) {
            return !var2 && var0 <= 0 ? 0 : var1 + 1;
         } else {
            return var1 + 2;
         }
      } else {
         return var1 + 3;
      }
   }

   public static void formatDuration(long var0, long var2, PrintWriter var4) {
      if (var0 == 0L) {
         var4.print("--");
      } else {
         formatDuration(var0 - var2, var4, 0);
      }
   }

   public static void formatDuration(long var0, PrintWriter var2) {
      formatDuration(var0, var2, 0);
   }

   public static void formatDuration(long param0, PrintWriter param2, int param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic androidx/core/util/TimeUtils.sFormatSync Ljava/lang/Object;
      // 03: astore 4
      // 05: aload 4
      // 07: monitorenter
      // 08: lload 0
      // 09: iload 3
      // 0a: invokestatic androidx/core/util/TimeUtils.formatDurationLocked (JI)I
      // 0d: istore 3
      // 0e: new java/lang/String
      // 11: astore 5
      // 13: aload 5
      // 15: getstatic androidx/core/util/TimeUtils.sFormatStr [C
      // 18: bipush 0
      // 19: iload 3
      // 1a: invokespecial java/lang/String.<init> ([CII)V
      // 1d: aload 2
      // 1e: aload 5
      // 20: invokevirtual java/io/PrintWriter.print (Ljava/lang/String;)V
      // 23: aload 4
      // 25: monitorexit
      // 26: return
      // 27: astore 2
      // 28: aload 4
      // 2a: monitorexit
      // 2b: aload 2
      // 2c: athrow
   }

   public static void formatDuration(long param0, StringBuilder param2) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic androidx/core/util/TimeUtils.sFormatSync Ljava/lang/Object;
      // 03: astore 4
      // 05: aload 4
      // 07: monitorenter
      // 08: lload 0
      // 09: bipush 0
      // 0a: invokestatic androidx/core/util/TimeUtils.formatDurationLocked (JI)I
      // 0d: istore 3
      // 0e: aload 2
      // 0f: getstatic androidx/core/util/TimeUtils.sFormatStr [C
      // 12: bipush 0
      // 13: iload 3
      // 14: invokevirtual java/lang/StringBuilder.append ([CII)Ljava/lang/StringBuilder;
      // 17: pop
      // 18: aload 4
      // 1a: monitorexit
      // 1b: return
      // 1c: astore 2
      // 1d: aload 4
      // 1f: monitorexit
      // 20: aload 2
      // 21: athrow
   }

   private static int formatDurationLocked(long var0, int var2) {
      if (sFormatStr.length < var2) {
         sFormatStr = new char[var2];
      }

      char[] var13 = sFormatStr;
      long var37;
      int var4 = (var37 = var0 - 0L) == 0L ? 0 : (var37 < 0L ? -1 : 1);
      if (var4 == 0) {
         while (var2 - 1 > 0) {
            var13[0] = ' ';
         }

         var13[0] = '0';
         return 1;
      } else {
         byte var3;
         if (var4 > 0) {
            var3 = 43;
         } else {
            var3 = 45;
            var0 = -var0;
         }

         int var11 = (int)(var0 % 1000L);
         var4 = (int)Math.floor((double)(var0 / 1000L));
         int var6;
         if (var4 > 86400) {
            var6 = var4 / 86400;
            var4 -= 86400 * var6;
         } else {
            var6 = 0;
         }

         int var7;
         if (var4 > 3600) {
            var7 = var4 / 3600;
            var4 -= var7 * 3600;
         } else {
            var7 = 0;
         }

         int var5;
         int var8;
         if (var4 > 60) {
            var8 = var4 / 60;
            var5 = var4 - var8 * 60;
         } else {
            var8 = 0;
            var5 = var4;
         }

         int var10;
         if (var2 != 0) {
            var4 = accumField(var6, 1, false, 0);
            boolean var12;
            if (var4 > 0) {
               var12 = true;
            } else {
               var12 = false;
            }

            var4 += accumField(var7, 1, var12, 2);
            if (var4 > 0) {
               var12 = true;
            } else {
               var12 = false;
            }

            var4 += accumField(var8, 1, var12, 2);
            if (var4 > 0) {
               var12 = true;
            } else {
               var12 = false;
            }

            int var9 = var4 + accumField(var5, 1, var12, 2);
            byte var21;
            if (var9 > 0) {
               var21 = 3;
            } else {
               var21 = 0;
            }

            var9 += accumField(var11, 2, true, var21) + 1;
            var21 = 0;

            while (true) {
               var10 = var21;
               if (var9 >= var2) {
                  break;
               }

               var13[var21] = ' ';
               var21++;
               var9++;
            }
         } else {
            var10 = 0;
         }

         var13[var10] = (char)var3;
         int var31 = var10 + 1;
         boolean var14;
         if (var2 != 0) {
            var14 = 1;
         } else {
            var14 = 0;
         }

         var6 = printField(var13, var6, 'd', var31, false, 0);
         boolean var34;
         if (var6 != var31) {
            var34 = true;
         } else {
            var34 = false;
         }

         byte var23;
         if (var14) {
            var23 = 2;
         } else {
            var23 = 0;
         }

         var6 = printField(var13, var7, 'h', var6, var34, var23);
         if (var6 != var31) {
            var34 = true;
         } else {
            var34 = false;
         }

         if (var14) {
            var23 = (byte)2;
         } else {
            var23 = (byte)0;
         }

         var6 = printField(var13, var8, 'm', var6, var34, var23);
         if (var6 != var31) {
            var34 = true;
         } else {
            var34 = false;
         }

         if (var14) {
            var23 = (byte)2;
         } else {
            var23 = (byte)0;
         }

         var23 = printField(var13, var5, 's', var6, var34, var23);
         if (var14 && var23 != var31) {
            var14 = (byte)3;
         } else {
            var14 = (byte)0;
         }

         var14 = printField(var13, var11, 'm', var23, true, var14);
         var13[var14] = 's';
         return var14 + 1;
      }
   }

   private static int printField(char[] var0, int var1, char var2, int var3, boolean var4, int var5) {
      if (!var4 && var1 <= 0) {
         return var3;
      } else {
         int var11;
         if ((!var4 || var5 < 3) && var1 <= 99) {
            var11 = var3;
         } else {
            int var7 = var1 / 100;
            var0[var3] = (char)(var7 + 48);
            var11 = var3 + 1;
            var1 -= var7 * 100;
         }

         int var12;
         label42: {
            if ((!var4 || var5 < 2) && var1 <= 9) {
               var12 = var11;
               var5 = var1;
               if (var3 == var11) {
                  break label42;
               }
            }

            var3 = var1 / 10;
            var0[var11] = (char)(var3 + 48);
            var12 = var11 + 1;
            var5 = var1 - var3 * 10;
         }

         var0[var12] = (char)(var5 + 48);
         var1 = var12 + 1;
         var0[var1] = var2;
         return var1 + 1;
      }
   }
}
