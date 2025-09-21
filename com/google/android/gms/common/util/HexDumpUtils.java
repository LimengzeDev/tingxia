package com.google.android.gms.common.util;

public final class HexDumpUtils {
   public static String dump(byte[] var0, int var1, int var2, boolean var3) {
      if (var0 != null) {
         int var6 = var0.length;
         if (var6 != 0 && var1 >= 0 && var2 > 0 && var1 + var2 <= var6) {
            byte var12;
            if (var3) {
               var12 = 75;
            } else {
               var12 = 57;
            }

            StringBuilder var11 = new StringBuilder(var12 * ((var2 + 15) / 16));
            int var8 = var2;
            var12 = 0;
            int var9 = 0;

            while (var8 > 0) {
               int var7;
               if (var12 == 0) {
                  if (var2 < 65536) {
                     var11.append(String.format("%04X:", var1));
                  } else {
                     var11.append(String.format("%08X:", var1));
                  }

                  var7 = var1;
               } else {
                  var7 = var9;
                  if (var12 == 8) {
                     var11.append(" -");
                     var7 = var9;
                  }
               }

               var11.append(String.format(" %02X", var0[var1] & 255));
               var8--;
               var9 = var12 + 1;
               if (var3 && (var9 == 16 || var8 == 0)) {
                  int var10 = 16 - var9;
                  if (var10 > 0) {
                     for (int var14 = 0; var14 < var10; var14++) {
                        var11.append("   ");
                     }
                  }

                  if (var10 >= 8) {
                     var11.append("  ");
                  }

                  var11.append("  ");

                  for (int var15 = 0; var15 < var9; var15++) {
                     char var4;
                     label64: {
                        char var5 = (char)var0[var7 + var15];
                        if (var5 >= ' ') {
                           var4 = var5;
                           if (var5 <= '~') {
                              break label64;
                           }
                        }

                        var4 = '.';
                     }

                     var11.append(var4);
                  }
               }

               label81: {
                  if (var9 != 16) {
                     var12 = var9;
                     if (var8 != 0) {
                        break label81;
                     }
                  }

                  var11.append('\n');
                  var12 = 0;
               }

               var1++;
               var9 = var7;
            }

            return var11.toString();
         }
      }

      return null;
   }
}
