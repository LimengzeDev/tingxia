package com.google.android.gms.internal.common;

import java.util.logging.Level;
import java.util.logging.Logger;
import javax.annotation.CheckForNull;

public final class zzy {
   public static String zza(@CheckForNull String var0, @CheckForNull Object... var1) {
      int var4 = 0;
      int var2 = 0;

      while (true) {
         int var3 = var1.length;
         if (var2 >= var3) {
            StringBuilder var21 = new StringBuilder(var0.length() + var3 * 16);
            var3 = 0;
            var2 = var4;

            int var5;
            while (true) {
               var5 = var1.length;
               if (var2 >= var5) {
                  break;
               }

               var4 = var0.indexOf("%s", var3);
               if (var4 == -1) {
                  break;
               }

               var21.append(var0, var3, var4);
               var21.append(var1[var2]);
               var3 = var4 + 2;
               var2++;
            }

            var21.append(var0, var3, var0.length());
            if (var2 < var5) {
               var21.append(" [");
               var3 = var2 + 1;
               var21.append(var1[var2]);

               for (int var13 = var3; var13 < var1.length; var13++) {
                  var21.append(", ");
                  var21.append(var1[var13]);
               }

               var21.append(']');
            }

            return var21.toString();
         }

         StringBuilder var8 = (StringBuilder)var1[var2];
         String var20;
         if (var8 == null) {
            var20 = "null";
         } else {
            try {
               var20 = var8.toString();
            } catch (Exception var11) {
               var20 = var8.getClass().getName();
               String var9 = Integer.toHexString(System.identityHashCode(var8));
               var8 = new StringBuilder(String.valueOf(var20).length() + 1 + String.valueOf(var9).length());
               var8.append(var20);
               var8.append('@');
               var8.append(var9);
               String var23 = var8.toString();
               Logger var24 = Logger.getLogger("com.google.common.base.Strings");
               Level var10 = Level.WARNING;
               if (var23.length() != 0) {
                  var20 = "Exception during lenientFormat for ".concat(var23);
               } else {
                  var20 = new String("Exception during lenientFormat for ");
               }

               var24.logp(var10, "com.google.common.base.Strings", "lenientToString", var20, (Throwable)var11);
               var20 = var11.getClass().getName();
               var3 = String.valueOf(var20).length();
               StringBuilder var7 = new StringBuilder(var23.length() + 9 + var3);
               var7.append("<");
               var7.append(var23);
               var7.append(" threw ");
               var7.append(var20);
               var7.append(">");
               var20 = var7.toString();
            }
         }

         var1[var2] = var20;
         var2++;
      }
   }
}
