package com.google.android.exoplayer2.util;

import android.net.Uri;
import android.net.Uri.Builder;
import android.text.TextUtils;
import java.util.Iterator;

public final class UriUtil {
   private static final int FRAGMENT = 3;
   private static final int INDEX_COUNT = 4;
   private static final int PATH = 1;
   private static final int QUERY = 2;
   private static final int SCHEME_COLON = 0;

   private UriUtil() {
   }

   private static int[] getUriIndices(String var0) {
      int[] var6 = new int[4];
      if (TextUtils.isEmpty(var0)) {
         var6[0] = -1;
         return var6;
      } else {
         int var2 = var0.length();
         int var1 = var0.indexOf(35);
         if (var1 != -1) {
            var2 = var1;
         }

         label51: {
            int var3 = var0.indexOf(63);
            if (var3 != -1) {
               var1 = var3;
               if (var3 <= var2) {
                  break label51;
               }
            }

            var1 = var2;
         }

         int var8;
         label46: {
            int var4 = var0.indexOf(47);
            if (var4 != -1) {
               var8 = var4;
               if (var4 <= var1) {
                  break label46;
               }
            }

            var8 = var1;
         }

         int var5 = var0.indexOf(58);
         int var12 = var5;
         if (var5 > var8) {
            var12 = -1;
         }

         var8 = var12 + 2;
         boolean var10;
         if (var8 < var1 && var0.charAt(var12 + 1) == '/' && var0.charAt(var8) == '/') {
            var10 = 1;
         } else {
            var10 = 0;
         }

         label34:
         if (var10) {
            var5 = var0.indexOf(47, var12 + 3);
            if (var5 != -1) {
               var10 = var5;
               if (var5 <= var1) {
                  break label34;
               }
            }

            var10 = var1;
         } else {
            var10 = var12 + 1;
         }

         var6[0] = var12;
         var6[1] = var10;
         var6[2] = var1;
         var6[3] = var2;
         return var6;
      }
   }

   public static boolean isAbsolute(String var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 != null) {
         var1 = var2;
         if (getUriIndices(var0)[0] != -1) {
            var1 = true;
         }
      }

      return var1;
   }

   private static String removeDotSegments(StringBuilder var0, int var1, int var2) {
      if (var1 >= var2) {
         return var0.toString();
      } else {
         int var3 = var1;
         if (var0.charAt(var1) == '/') {
            var3 = var1 + 1;
         }

         var1 = var3;
         int var4 = var3;

         while (var1 <= var2) {
            int var5;
            if (var1 == var2) {
               var5 = var1;
            } else {
               if (var0.charAt(var1) != '/') {
                  var1++;
                  continue;
               }

               var5 = var1 + 1;
            }

            int var6 = var4 + 1;
            if (var1 == var6 && var0.charAt(var4) == '.') {
               var0.delete(var4, var5);
               var2 -= var5 - var4;
            } else {
               if (var1 == var4 + 2 && var0.charAt(var4) == '.' && var0.charAt(var6) == '.') {
                  var1 = var0.lastIndexOf("/", var4 - 2) + 1;
                  if (var1 > var3) {
                     var4 = var1;
                  } else {
                     var4 = var3;
                  }

                  var0.delete(var4, var5);
                  var2 -= var5 - var4;
               } else {
                  var1++;
               }

               var4 = var1;
            }

            var1 = var4;
         }

         return var0.toString();
      }
   }

   public static Uri removeQueryParameter(Uri var0, String var1) {
      Builder var5 = var0.buildUpon();
      var5.clearQuery();

      for (String var4 : var0.getQueryParameterNames()) {
         if (!var4.equals(var1)) {
            Iterator var2 = var0.getQueryParameters(var4).iterator();

            while (var2.hasNext()) {
               var5.appendQueryParameter(var4, (String)var2.next());
            }
         }
      }

      return var5.build();
   }

   public static String resolve(String var0, String var1) {
      StringBuilder var4 = new StringBuilder();
      String var3 = var0;
      if (var0 == null) {
         var3 = "";
      }

      var0 = var1;
      if (var1 == null) {
         var0 = "";
      }

      int[] var5 = getUriIndices(var0);
      if (var5[0] != -1) {
         var4.append(var0);
         removeDotSegments(var4, var5[1], var5[2]);
         return var4.toString();
      } else {
         int[] var7 = getUriIndices(var3);
         if (var5[3] == 0) {
            var4.append(var3, 0, var7[3]);
            var4.append(var0);
            return var4.toString();
         } else if (var5[2] == 0) {
            var4.append(var3, 0, var7[2]);
            var4.append(var0);
            return var4.toString();
         } else if (var5[1] != 0) {
            int var9 = var7[0] + 1;
            var4.append(var3, 0, var9);
            var4.append(var0);
            return removeDotSegments(var4, var5[1] + var9, var9 + var5[2]);
         } else if (var0.charAt(var5[1]) == '/') {
            var4.append(var3, 0, var7[1]);
            var4.append(var0);
            return removeDotSegments(var4, var7[1], var7[1] + var5[2]);
         } else if (var7[0] + 2 < var7[1] && var7[1] == var7[2]) {
            var4.append(var3, 0, var7[1]);
            var4.append('/');
            var4.append(var0);
            return removeDotSegments(var4, var7[1], var7[1] + var5[2] + 1);
         } else {
            int var2 = var3.lastIndexOf(47, var7[2] - 1);
            if (var2 == -1) {
               var2 = var7[1];
            } else {
               var2++;
            }

            var4.append(var3, 0, var2);
            var4.append(var0);
            return removeDotSegments(var4, var7[1], var2 + var5[2]);
         }
      }
   }

   public static Uri resolveToUri(String var0, String var1) {
      return Uri.parse(resolve(var0, var1));
   }
}
