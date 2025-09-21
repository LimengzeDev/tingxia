package com.google.firebase.database.core.utilities;

import java.util.Random;

public class PushIdGenerator {
   private static final int MAX_KEY_LEN = 786;
   private static final char MAX_PUSH_CHAR = 'z';
   private static final char MIN_PUSH_CHAR = '-';
   private static final String PUSH_CHARS = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz";
   private static long lastPushTime = 0L;
   private static final int[] lastRandChars = new int[12];
   private static final Random randGen = new Random();

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String generatePushChildName(long var0) {
      Class<PushIdGenerator> var8 = PushIdGenerator.class;
      synchronized (var8){} // $VF: monitorenter 

      String var105;
      label682: {
         Throwable var10000;
         label686: {
            long var6;
            try {
               var6 = lastPushTime;
            } catch (Throwable var100) {
               var10000 = var100;
               boolean var10001 = false;
               break label686;
            }

            boolean var5 = true;
            boolean var2;
            if (var0 == var6) {
               var2 = true;
            } else {
               var2 = false;
            }

            char[] var10;
            try {
               lastPushTime = var0;
               var10 = new char[8];
               var9 = new StringBuilder(20);
            } catch (Throwable var99) {
               var10000 = var99;
               boolean var106 = false;
               break label686;
            }

            for (int var3 = 7; var3 >= 0; var3--) {
               try {
                  var10[var3] = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".charAt((int)(var0 % 64L));
                  var0 /= 64L;
               } catch (Throwable var98) {
                  var10000 = var98;
                  boolean var107 = false;
                  break label686;
               }
            }

            boolean var4;
            if (var0 == 0L) {
               var4 = true;
            } else {
               var4 = false;
            }

            try {
               Utilities.hardAssert(var4);
               var9.append(var10);
            } catch (Throwable var97) {
               var10000 = var97;
               boolean var108 = false;
               break label686;
            }

            if (!var2) {
               for (int var101 = 0; var101 < 12; var101++) {
                  try {
                     lastRandChars[var101] = randGen.nextInt(64);
                  } catch (Throwable var96) {
                     var10000 = var96;
                     boolean var109 = false;
                     break label686;
                  }
               }
            } else {
               try {
                  incrementArray();
               } catch (Throwable var95) {
                  var10000 = var95;
                  boolean var110 = false;
                  break label686;
               }
            }

            for (int var102 = 0; var102 < 12; var102++) {
               try {
                  var9.append("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".charAt(lastRandChars[var102]));
               } catch (Throwable var94) {
                  var10000 = var94;
                  boolean var111 = false;
                  break label686;
               }
            }

            label640: {
               label639: {
                  try {
                     if (var9.length() == 20) {
                        break label639;
                     }
                  } catch (Throwable var93) {
                     var10000 = var93;
                     boolean var112 = false;
                     break label686;
                  }

                  var4 = false;
                  break label640;
               }

               var4 = var5;
            }

            label633:
            try {
               Utilities.hardAssert(var4);
               var105 = var9.toString();
               break label682;
            } catch (Throwable var92) {
               var10000 = var92;
               boolean var113 = false;
               break label633;
            }
         }

         Throwable var104 = var10000;
         // $VF: monitorexit
         throw var104;
      }

      // $VF: monitorexit
      return var105;
   }

   private static void incrementArray() {
      for (int var0 = 11; var0 >= 0; var0--) {
         int[] var1 = lastRandChars;
         if (var1[var0] != 63) {
            var1[var0]++;
            return;
         }

         var1[var0] = 0;
      }
   }

   public static final String predecessor(String var0) {
      Validation.validateNullableKey(var0);
      Integer var1 = Utilities.tryParseInt(var0);
      if (var1 != null) {
         return var1 == Integer.MIN_VALUE ? "[MIN_NAME]" : String.valueOf(var1 - 1);
      } else {
         StringBuilder var2 = new StringBuilder(var0);
         if (var2.charAt(var2.length() - 1) == '-') {
            return var2.length() == 1 ? String.valueOf(Integer.MAX_VALUE) : var2.substring(0, var2.length() - 1);
         } else {
            var2.setCharAt(
               var2.length() - 1,
               "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz"
                  .charAt("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".indexOf(var2.charAt(var2.length() - 1)) - 1)
            );
            var2.append(new String(new char[786 - var2.length()]).replace("\u0000", "z"));
            return var2.toString();
         }
      }
   }

   public static final String successor(String var0) {
      Validation.validateNullableKey(var0);
      Integer var4 = Utilities.tryParseInt(var0);
      if (var4 != null) {
         return var4 == Integer.MAX_VALUE ? String.valueOf('-') : String.valueOf(var4 + 1);
      } else {
         StringBuilder var5 = new StringBuilder(var0);
         if (var5.length() < 786) {
            var5.append('-');
            return var5.toString();
         } else {
            int var2 = var5.length() - 1;

            while (var2 >= 0 && var5.charAt(var2) == 'z') {
               var2--;
            }

            if (var2 == -1) {
               return "[MAX_KEY]";
            } else {
               char var1 = "-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz"
                  .charAt("-0123456789ABCDEFGHIJKLMNOPQRSTUVWXYZ_abcdefghijklmnopqrstuvwxyz".indexOf(var5.charAt(var2)) + 1);
               int var3 = var2 + 1;
               var5.replace(var2, var3, String.valueOf(var1));
               return var5.substring(0, var3);
            }
         }
      }
   }
}
