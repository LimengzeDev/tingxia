package com.google.android.exoplayer2.extractor.mp4;

import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.io.IOException;

final class Sniffer {
   public static final int BRAND_HEIC = 1751476579;
   public static final int BRAND_QUICKTIME = 1903435808;
   private static final int[] COMPATIBLE_BRANDS = new int[]{
      1769172845,
      1769172786,
      1769172787,
      1769172788,
      1769172789,
      1769172790,
      1769172793,
      1635148593,
      1752589105,
      1751479857,
      1635135537,
      1836069937,
      1836069938,
      862401121,
      862401122,
      862417462,
      862417718,
      862414134,
      862414646,
      1295275552,
      1295270176,
      1714714144,
      1801741417,
      1295275600,
      1903435808,
      1297305174,
      1684175153,
      1769172332,
      1885955686
   };
   private static final int SEARCH_LENGTH = 4096;

   private Sniffer() {
   }

   private static boolean isCompatibleBrand(int var0, boolean var1) {
      if (var0 >>> 8 == 3368816) {
         return true;
      } else if (var0 == 1751476579 && var1) {
         return true;
      } else {
         int[] var4 = COMPATIBLE_BRANDS;
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (var4[var2] == var0) {
               return true;
            }
         }

         return false;
      }
   }

   public static boolean sniffFragmented(ExtractorInput var0) throws IOException {
      return sniffInternal(var0, true, false);
   }

   private static boolean sniffInternal(ExtractorInput var0, boolean var1, boolean var2) throws IOException {
      long var12 = var0.getLength();
      long var14 = 4096L;
      long var31;
      int var8 = (var31 = var12 - -1L) == 0L ? 0 : (var31 < 0L ? -1 : 1);
      long var10 = var14;
      if (var8) {
         if (var12 > 4096L) {
            var10 = var14;
         } else {
            var10 = var12;
         }
      }

      int var5 = (int)var10;
      ParsableByteArray var18 = new ParsableByteArray(64);
      int var4 = 0;
      boolean var3 = false;

      while (true) {
         if (var4 < var5) {
            var18.reset(8);
            if (var0.peekFully(var18.getData(), 0, 8, true)) {
               var14 = var18.readUnsignedInt();
               int var9 = var18.readInt();
               int var6 = 16;
               if (var14 == 1L) {
                  var0.peekFully(var18.getData(), 8, 8);
                  var18.setLimit(16);
                  var10 = var18.readLong();
               } else {
                  var10 = var14;
                  if (var14 == 0L) {
                     long var16 = var0.getLength();
                     var10 = var14;
                     if (var16 != -1L) {
                        var10 = var16 - var0.getPeekPosition() + (long)8;
                     }
                  }

                  var6 = 8;
               }

               var14 = (long)var6;
               if (var10 < var14) {
                  return false;
               }

               var6 = var4 + var6;
               if (var9 == 1836019574) {
                  var5 += (int)var10;
                  var4 = var5;
                  if (var8) {
                     var4 = var5;
                     if ((long)var5 > var12) {
                        var4 = (int)var12;
                     }
                  }

                  var5 = var4;
                  var4 = var6;
                  continue;
               }

               if (var9 == 1836019558 || var9 == 1836475768) {
                  var2 = true;
                  break;
               }

               if ((long)var6 + var10 - var14 < (long)var5) {
                  var4 = (int)(var10 - var14);
                  int var7 = var6 + var4;
                  boolean var27;
                  if (var9 == 1718909296) {
                     if (var4 < 8) {
                        return false;
                     }

                     var18.reset(var4);
                     var0.peekFully(var18.getData(), 0, var4);
                     var27 = var4 / 4;

                     for (int var22 = 0; var22 < var27; var22++) {
                        if (var22 == 1) {
                           var18.skipBytes(4);
                        } else if (isCompatibleBrand(var18.readInt(), var2)) {
                           var3 = true;
                           break;
                        }
                     }

                     if (!var3) {
                        return false;
                     }

                     var27 = var3;
                  } else {
                     var27 = var3;
                     if (var4 != 0) {
                        var0.advancePeekPosition(var4);
                        var27 = var3;
                     }
                  }

                  var4 = var7;
                  var3 = (boolean)var27;
                  continue;
               }
            }
         }

         var2 = false;
         break;
      }

      if (var3 && var1 == var2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean sniffUnfragmented(ExtractorInput var0) throws IOException {
      return sniffInternal(var0, false, false);
   }

   public static boolean sniffUnfragmented(ExtractorInput var0, boolean var1) throws IOException {
      return sniffInternal(var0, false, var1);
   }
}
