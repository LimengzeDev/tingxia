package com.google.android.exoplayer2.source.dash.manifest;

import java.util.Locale;

public final class UrlTemplate {
   private static final String BANDWIDTH = "Bandwidth";
   private static final int BANDWIDTH_ID = 3;
   private static final String DEFAULT_FORMAT_TAG = "%01d";
   private static final String ESCAPED_DOLLAR = "$$";
   private static final String NUMBER = "Number";
   private static final int NUMBER_ID = 2;
   private static final String REPRESENTATION = "RepresentationID";
   private static final int REPRESENTATION_ID = 1;
   private static final String TIME = "Time";
   private static final int TIME_ID = 4;
   private final int identifierCount;
   private final String[] identifierFormatTags;
   private final int[] identifiers;
   private final String[] urlPieces;

   private UrlTemplate(String[] var1, int[] var2, String[] var3, int var4) {
      this.urlPieces = var1;
      this.identifiers = var2;
      this.identifierFormatTags = var3;
      this.identifierCount = var4;
   }

   public static UrlTemplate compile(String var0) {
      String[] var2 = new String[5];
      int[] var1 = new int[4];
      String[] var3 = new String[4];
      return new UrlTemplate(var2, var1, var3, parseTemplate(var0, var2, var1, var3));
   }

   private static int parseTemplate(String var0, String[] var1, int[] var2, String[] var3) {
      var1[0] = "";
      int var4 = 0;
      int var5 = 0;

      while (var4 < var0.length()) {
         int var7 = var0.indexOf("$", var4);
         byte var6 = -1;
         if (var7 == -1) {
            String var9 = String.valueOf(var1[var5]);
            String var8 = String.valueOf(var0.substring(var4));
            if (var8.length() != 0) {
               var8 = var9.concat(var8);
            } else {
               var8 = new String(var9);
            }

            var1[var5] = var8;
            var4 = var0.length();
         } else if (var7 != var4) {
            String var21 = String.valueOf(var1[var5]);
            String var18 = String.valueOf(var0.substring(var4, var7));
            if (var18.length() != 0) {
               var18 = var21.concat(var18);
            } else {
               var18 = new String(var21);
            }

            var1[var5] = var18;
            var4 = var7;
         } else if (var0.startsWith("$$", var4)) {
            var1[var5] = String.valueOf(var1[var5]).concat("$");
            var4 += 2;
         } else {
            var7 = var0.indexOf("$", ++var4);
            String var22 = var0.substring(var4, var7);
            if (var22.equals("RepresentationID")) {
               var2[var5] = 1;
            } else {
               var4 = var22.indexOf("%0");
               String var20;
               if (var4 != -1) {
                  String var10 = var22.substring(var4);
                  var20 = var10;
                  if (!var10.endsWith("d")) {
                     var20 = var10;
                     if (!var10.endsWith("x")) {
                        var20 = var10;
                        if (!var10.endsWith("X")) {
                           var20 = String.valueOf(var10).concat("d");
                        }
                     }
                  }

                  var22 = var22.substring(0, var4);
               } else {
                  var20 = "%01d";
               }

               var22.hashCode();
               byte var15;
               switch (var22.hashCode()) {
                  case -1950496919:
                     if (!var22.equals("Number")) {
                        var15 = var6;
                     } else {
                        var15 = 0;
                     }
                     break;
                  case 2606829:
                     if (!var22.equals("Time")) {
                        var15 = var6;
                     } else {
                        var15 = 1;
                     }
                     break;
                  case 38199441:
                     if (!var22.equals("Bandwidth")) {
                        var15 = var6;
                     } else {
                        var15 = 2;
                     }
                     break;
                  default:
                     var15 = var6;
               }

               switch (var15) {
                  case 0:
                     var2[var5] = 2;
                     break;
                  case 1:
                     var2[var5] = 4;
                     break;
                  case 2:
                     var2[var5] = 3;
                     break;
                  default:
                     var0 = String.valueOf(var0);
                     if (var0.length() != 0) {
                        var0 = "Invalid template: ".concat(var0);
                     } else {
                        var0 = new String("Invalid template: ");
                     }

                     throw new IllegalArgumentException(var0);
               }

               var3[var5] = var20;
            }

            var5++;
            var1[var5] = "";
            var4 = var7 + 1;
         }
      }

      return var5;
   }

   public String buildUri(String var1, long var2, int var4, long var5) {
      StringBuilder var10 = new StringBuilder();
      int var7 = 0;

      while (true) {
         int var8 = this.identifierCount;
         if (var7 >= var8) {
            var10.append(this.urlPieces[var8]);
            return var10.toString();
         }

         var10.append(this.urlPieces[var7]);
         int[] var9 = this.identifiers;
         if (var9[var7] == 1) {
            var10.append(var1);
         } else if (var9[var7] == 2) {
            var10.append(String.format(Locale.US, this.identifierFormatTags[var7], var2));
         } else if (var9[var7] == 3) {
            var10.append(String.format(Locale.US, this.identifierFormatTags[var7], var4));
         } else if (var9[var7] == 4) {
            var10.append(String.format(Locale.US, this.identifierFormatTags[var7], var5));
         }

         var7++;
      }
   }
}
