package com.google.android.exoplayer2.util;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.util.Arrays;

public final class NalUnitUtil {
   public static final float[] ASPECT_RATIO_IDC_VALUES = new float[]{
      1.0F,
      1.0F,
      1.0909091F,
      0.90909094F,
      1.4545455F,
      1.2121212F,
      2.1818182F,
      1.8181819F,
      2.909091F,
      2.4242425F,
      1.6363636F,
      1.3636364F,
      1.939394F,
      1.6161616F,
      1.3333334F,
      1.5F,
      2.0F
   };
   public static final int EXTENDED_SAR = 255;
   private static final int H264_NAL_UNIT_TYPE_SEI = 6;
   private static final int H264_NAL_UNIT_TYPE_SPS = 7;
   private static final int H265_NAL_UNIT_TYPE_PREFIX_SEI = 39;
   public static final byte[] NAL_START_CODE = new byte[]{0, 0, 0, 1};
   private static final String TAG = "NalUnitUtil";
   private static int[] scratchEscapePositions = new int[10];
   private static final Object scratchEscapePositionsLock = new Object();

   private NalUnitUtil() {
   }

   public static void clearPrefixFlags(boolean[] var0) {
      var0[0] = false;
      var0[1] = false;
      var0[2] = false;
   }

   public static void discardToSps(ByteBuffer var0) {
      int var5 = var0.position();
      int var3 = 0;
      int var1 = 0;

      while (true) {
         int var4 = var3 + 1;
         if (var4 >= var5) {
            ((Buffer)var0).clear();
            return;
         }

         int var6 = var0.get(var3) & 255;
         int var2;
         if (var1 == 3) {
            var2 = var1;
            if (var6 == 1) {
               var2 = var1;
               if ((var0.get(var4) & 31) == 7) {
                  ByteBuffer var7 = var0.duplicate();
                  ((Buffer)var7).position(var3 - 3);
                  ((Buffer)var7).limit(var5);
                  ((Buffer)var0).position(0);
                  var0.put(var7);
                  return;
               }
            }
         } else {
            var2 = var1;
            if (var6 == 0) {
               var2 = var1 + 1;
            }
         }

         var1 = var2;
         if (var6 != 0) {
            var1 = 0;
         }

         var3 = var4;
      }
   }

   public static int findNalUnit(byte[] var0, int var1, int var2, boolean[] var3) {
      int var4 = var2 - var1;
      boolean var8 = false;
      boolean var7;
      if (var4 >= 0) {
         var7 = true;
      } else {
         var7 = false;
      }

      Assertions.checkState(var7);
      if (var4 == 0) {
         return var2;
      } else if (var3[0]) {
         clearPrefixFlags(var3);
         return var1 - 3;
      } else if (var4 > 1 && var3[1] && var0[var1] == 1) {
         clearPrefixFlags(var3);
         return var1 - 2;
      } else if (var4 > 2 && var3[2] && var0[var1] == 0 && var0[var1 + 1] == 1) {
         clearPrefixFlags(var3);
         return var1 - 1;
      } else {
         int var5 = var2 - 1;

         for (int var9 = var1 + 2; var9 < var5; var9 += 3) {
            if ((var0[var9] & 254) == 0) {
               int var6 = var9 - 2;
               if (var0[var6] == 0 && var0[var9 - 1] == 0 && var0[var9] == 1) {
                  clearPrefixFlags(var3);
                  return var6;
               }

               var9 -= 2;
            }
         }

         if (var4 > 2
            ? var0[var2 - 3] == 0 && var0[var2 - 2] == 0 && var0[var5] == 1
            : (var4 == 2 ? var3[2] && var0[var2 - 2] == 0 && var0[var5] == 1 : var3[1] && var0[var5] == 1)) {
            var7 = true;
         } else {
            var7 = false;
         }

         var3[0] = var7;
         if (var4 > 1 ? var0[var2 - 2] != 0 || var0[var5] != 0 : !var3[2] || var0[var5] != 0) {
            var7 = false;
         } else {
            var7 = true;
         }

         var3[1] = var7;
         var7 = var8;
         if (var0[var5] == 0) {
            var7 = true;
         }

         var3[2] = var7;
         return var2;
      }
   }

   private static int findNextUnescapeIndex(byte[] var0, int var1, int var2) {
      while (var1 < var2 - 2) {
         if (var0[var1] == 0 && var0[var1 + 1] == 0 && var0[var1 + 2] == 3) {
            return var1;
         }

         var1++;
      }

      return var2;
   }

   public static int getH265NalUnitType(byte[] var0, int var1) {
      return (var0[var1 + 3] & 126) >> 1;
   }

   public static int getNalUnitType(byte[] var0, int var1) {
      return var0[var1 + 3] & 31;
   }

   public static boolean isNalUnitSei(String var0, byte var1) {
      boolean var2 = "video/avc".equals(var0);
      boolean var3 = true;
      if (var2 && (var1 & 31) == 6) {
         return var3;
      } else {
         if ("video/hevc".equals(var0) && (var1 & 126) >> 1 == 39) {
            var2 = var3;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public static NalUnitUtil.H265SpsData parseH265SpsNalUnit(byte[] var0, int var1, int var2) {
      return parseH265SpsNalUnitPayload(var0, var1 + 2, var2);
   }

   public static NalUnitUtil.H265SpsData parseH265SpsNalUnitPayload(byte[] var0, int var1, int var2) {
      ParsableNalUnitBitArray var19 = new ParsableNalUnitBitArray(var0, var1, var2);
      var19.skipBits(4);
      int var8 = var19.readBits(3);
      var19.skipBit();
      int var11 = var19.readBits(2);
      boolean var18 = var19.readBit();
      int var12 = var19.readBits(5);
      int var6 = 0;
      var1 = 0;

      while (var1 < 32) {
         var2 = var6;
         if (var19.readBit()) {
            var2 = var6 | 1 << var1;
         }

         var1++;
         var6 = var2;
      }

      int[] var21 = new int[6];

      for (int var23 = 0; var23 < 6; var23++) {
         var21[var23] = var19.readBits(8);
      }

      int var13 = var19.readBits(8);
      int var7 = 0;

      for (var1 = 0; var7 < var8; var7++) {
         var2 = var1;
         if (var19.readBit()) {
            var2 = var1 + 89;
         }

         var1 = var2;
         if (var19.readBit()) {
            var1 = var2 + 8;
         }
      }

      var19.skipBits(var1);
      if (var8 > 0) {
         var19.skipBits((8 - var8) * 2);
      }

      int var14 = var19.readUnsignedExpGolombCodedInt();
      var2 = var19.readUnsignedExpGolombCodedInt();
      if (var2 == 3) {
         var19.skipBit();
      }

      int var10 = var19.readUnsignedExpGolombCodedInt();
      int var9 = var19.readUnsignedExpGolombCodedInt();
      var7 = var10;
      var1 = var9;
      if (var19.readBit()) {
         int var17 = var19.readUnsignedExpGolombCodedInt();
         var7 = var19.readUnsignedExpGolombCodedInt();
         int var16 = var19.readUnsignedExpGolombCodedInt();
         int var15 = var19.readUnsignedExpGolombCodedInt();
         byte var26;
         if (var2 != 1 && var2 != 2) {
            var26 = 1;
         } else {
            var26 = 2;
         }

         byte var30;
         if (var2 == 1) {
            var30 = 2;
         } else {
            var30 = 1;
         }

         var7 = var10 - var26 * (var17 + var7);
         var1 = var9 - var30 * (var16 + var15);
      }

      var19.readUnsignedExpGolombCodedInt();
      var19.readUnsignedExpGolombCodedInt();
      var9 = var19.readUnsignedExpGolombCodedInt();
      if (var19.readBit()) {
         var2 = 0;
      } else {
         var2 = var8;
      }

      while (var2 <= var8) {
         var19.readUnsignedExpGolombCodedInt();
         var19.readUnsignedExpGolombCodedInt();
         var19.readUnsignedExpGolombCodedInt();
         var2++;
      }

      var19.readUnsignedExpGolombCodedInt();
      var19.readUnsignedExpGolombCodedInt();
      var19.readUnsignedExpGolombCodedInt();
      var19.readUnsignedExpGolombCodedInt();
      var19.readUnsignedExpGolombCodedInt();
      var19.readUnsignedExpGolombCodedInt();
      if (var19.readBit() && var19.readBit()) {
         skipH265ScalingList(var19);
      }

      var19.skipBits(2);
      if (var19.readBit()) {
         var19.skipBits(8);
         var19.readUnsignedExpGolombCodedInt();
         var19.readUnsignedExpGolombCodedInt();
         var19.skipBit();
      }

      skipShortTermReferencePictureSets(var19);
      if (var19.readBit()) {
         for (int var32 = 0; var32 < var19.readUnsignedExpGolombCodedInt(); var32++) {
            var19.skipBits(var9 + 4 + 1);
         }
      }

      var19.skipBits(2);
      float var4 = 1.0F;
      float var5 = var4;
      var2 = var1;
      if (var19.readBit()) {
         float var3 = var4;
         if (var19.readBit()) {
            var2 = var19.readBits(8);
            if (var2 == 255) {
               var8 = var19.readBits(16);
               var2 = var19.readBits(16);
               var3 = var4;
               if (var8 != 0) {
                  var3 = var4;
                  if (var2 != 0) {
                     var3 = (float)var8 / (float)var2;
                  }
               }
            } else {
               float[] var20 = ASPECT_RATIO_IDC_VALUES;
               if (var2 < var20.length) {
                  var3 = var20[var2];
               } else {
                  StringBuilder var40 = new StringBuilder(46);
                  var40.append("Unexpected aspect_ratio_idc value: ");
                  var40.append(var2);
                  Log.w("NalUnitUtil", var40.toString());
                  var3 = var4;
               }
            }
         }

         if (var19.readBit()) {
            var19.skipBit();
         }

         if (var19.readBit()) {
            var19.skipBits(4);
            if (var19.readBit()) {
               var19.skipBits(24);
            }
         }

         if (var19.readBit()) {
            var19.readUnsignedExpGolombCodedInt();
            var19.readUnsignedExpGolombCodedInt();
         }

         var19.skipBit();
         var5 = var3;
         var2 = var1;
         if (var19.readBit()) {
            var2 = var1 * 2;
            var5 = var3;
         }
      }

      return new NalUnitUtil.H265SpsData(var11, var18, var12, var6, var21, var13, var14, var7, var2, var5);
   }

   public static NalUnitUtil.PpsData parsePpsNalUnit(byte[] var0, int var1, int var2) {
      return parsePpsNalUnitPayload(var0, var1 + 1, var2);
   }

   public static NalUnitUtil.PpsData parsePpsNalUnitPayload(byte[] var0, int var1, int var2) {
      ParsableNalUnitBitArray var3 = new ParsableNalUnitBitArray(var0, var1, var2);
      var1 = var3.readUnsignedExpGolombCodedInt();
      var2 = var3.readUnsignedExpGolombCodedInt();
      var3.skipBit();
      return new NalUnitUtil.PpsData(var1, var2, var3.readBit());
   }

   public static NalUnitUtil.SpsData parseSpsNalUnit(byte[] var0, int var1, int var2) {
      return parseSpsNalUnitPayload(var0, var1 + 1, var2);
   }

   public static NalUnitUtil.SpsData parseSpsNalUnitPayload(byte[] var0, int var1, int var2) {
      ParsableNalUnitBitArray var25 = new ParsableNalUnitBitArray(var0, var1, var2);
      int var12 = var25.readBits(8);
      int var11 = var25.readBits(8);
      int var13 = var25.readBits(8);
      int var10 = var25.readUnsignedExpGolombCodedInt();
      int var7 = 1;
      int var5;
      boolean var22;
      if (var12 != 100
         && var12 != 110
         && var12 != 122
         && var12 != 244
         && var12 != 44
         && var12 != 83
         && var12 != 86
         && var12 != 118
         && var12 != 128
         && var12 != 138) {
         var5 = 1;
         var22 = false;
      } else {
         int var6 = var25.readUnsignedExpGolombCodedInt();
         boolean var21;
         if (var6 == 3) {
            var21 = var25.readBit();
         } else {
            var21 = false;
         }

         var25.readUnsignedExpGolombCodedInt();
         var25.readUnsignedExpGolombCodedInt();
         var25.skipBit();
         var5 = var6;
         var22 = var21;
         if (var25.readBit()) {
            byte var28;
            if (var6 != 3) {
               var28 = 8;
            } else {
               var28 = 12;
            }

            var2 = 0;

            while (true) {
               var5 = var6;
               var22 = var21;
               if (var2 >= var28) {
                  break;
               }

               if (var25.readBit()) {
                  byte var37;
                  if (var2 < 6) {
                     var37 = 16;
                  } else {
                     var37 = 64;
                  }

                  skipScalingList(var25, var37);
               }

               var2++;
            }
         }
      }

      int var14;
      int var15;
      boolean var46;
      label102: {
         var14 = var25.readUnsignedExpGolombCodedInt();
         var15 = var25.readUnsignedExpGolombCodedInt();
         if (var15 == 0) {
            var1 = var25.readUnsignedExpGolombCodedInt() + 4;
         } else {
            if (var15 == 1) {
               var46 = var25.readBit();
               var25.readSignedExpGolombCodedInt();
               var25.readSignedExpGolombCodedInt();
               long var23 = (long)var25.readUnsignedExpGolombCodedInt();

               for (int var30 = 0; (long)var30 < var23; var30++) {
                  var25.readUnsignedExpGolombCodedInt();
               }

               var2 = 0;
               break label102;
            }

            var1 = 0;
         }

         var46 = false;
         var2 = var1;
      }

      var25.readUnsignedExpGolombCodedInt();
      var25.skipBit();
      int var41 = var25.readUnsignedExpGolombCodedInt();
      var1 = var25.readUnsignedExpGolombCodedInt();
      byte var16 = var25.readBit();
      if (var16 == 0) {
         var25.skipBit();
      }

      var25.skipBit();
      int var8 = (var41 + 1) * 16;
      int var9 = (2 - var16) * (var1 + 1) * 16;
      var41 = var8;
      var1 = var9;
      if (var25.readBit()) {
         int var20 = var25.readUnsignedExpGolombCodedInt();
         int var19 = var25.readUnsignedExpGolombCodedInt();
         int var17 = var25.readUnsignedExpGolombCodedInt();
         int var18 = var25.readUnsignedExpGolombCodedInt();
         byte var38;
         if (var5 == 0) {
            var1 = 2 - var16;
            var38 = (byte)var7;
         } else {
            byte var34;
            if (var5 == 3) {
               var34 = 1;
            } else {
               var34 = 2;
            }

            int var43 = 1;
            if (var5 == 1) {
               var43 = 2;
            }

            var43 = (2 - var16) * var43;
            var38 = var34;
            var1 = var43;
         }

         var41 = var8 - (var20 + var19) * var38;
         var1 = var9 - (var17 + var18) * var1;
      }

      float var4 = 1.0F;
      if (var25.readBit() && var25.readBit()) {
         var5 = var25.readBits(8);
         if (var5 == 255) {
            var5 = var25.readBits(16);
            var7 = var25.readBits(16);
            float var48 = var4;
            if (var5 != 0) {
               var48 = var4;
               if (var7 != 0) {
                  var48 = (float)var5 / (float)var7;
                  return new NalUnitUtil.SpsData(var12, var11, var13, var10, var41, var1, var48, var22, (boolean)var16, var14 + 4, var15, var2, var46);
               }
            }

            return new NalUnitUtil.SpsData(var12, var11, var13, var10, var41, var1, var48, var22, (boolean)var16, var14 + 4, var15, var2, var46);
         }

         float[] var26 = ASPECT_RATIO_IDC_VALUES;
         if (var5 < var26.length) {
            float var47 = var26[var5];
            return new NalUnitUtil.SpsData(var12, var11, var13, var10, var41, var1, var47, var22, (boolean)var16, var14 + 4, var15, var2, var46);
         }

         StringBuilder var27 = new StringBuilder(46);
         var27.append("Unexpected aspect_ratio_idc value: ");
         var27.append(var5);
         Log.w("NalUnitUtil", var27.toString());
      }

      float var3 = 1.0F;
      return new NalUnitUtil.SpsData(var12, var11, var13, var10, var41, var1, var3, var22, (boolean)var16, var14 + 4, var15, var2, var46);
   }

   private static void skipH265ScalingList(ParsableNalUnitBitArray var0) {
      for (int var1 = 0; var1 < 4; var1++) {
         byte var2 = 0;

         while (var2 < 6) {
            boolean var6 = var0.readBit();
            byte var4 = 1;
            if (!var6) {
               var0.readUnsignedExpGolombCodedInt();
            } else {
               int var5 = Math.min(64, 1 << (var1 << 1) + 4);
               if (var1 > 1) {
                  var0.readSignedExpGolombCodedInt();
               }

               for (int var3 = 0; var3 < var5; var3++) {
                  var0.readSignedExpGolombCodedInt();
               }
            }

            byte var7 = var4;
            if (var1 == 3) {
               var7 = 3;
            }

            var2 += var7;
         }
      }
   }

   private static void skipScalingList(ParsableNalUnitBitArray var0, int var1) {
      int var5 = 8;
      int var4 = 8;
      int var3 = 0;

      while (var3 < var1) {
         int var2 = var5;
         if (var5 != 0) {
            var2 = (var0.readSignedExpGolombCodedInt() + var4 + 256) % 256;
         }

         if (var2 != 0) {
            var4 = var2;
         }

         var3++;
         var5 = var2;
      }
   }

   private static void skipShortTermReferencePictureSets(ParsableNalUnitBitArray var0) {
      int var5 = var0.readUnsignedExpGolombCodedInt();
      int var1 = 0;
      boolean var6 = false;
      int var2 = 0;

      while (var1 < var5) {
         if (var1 != 0) {
            var6 = var0.readBit();
         }

         int var9;
         if (var6) {
            var0.skipBit();
            var0.readUnsignedExpGolombCodedInt();
            int var10 = 0;

            while (true) {
               var9 = var2;
               if (var10 > var2) {
                  break;
               }

               if (!var0.readBit()) {
                  var0.skipBit();
               }

               var10++;
            }
         } else {
            int var4 = var0.readUnsignedExpGolombCodedInt();
            var9 = var0.readUnsignedExpGolombCodedInt();

            for (int var7 = 0; var7 < var4; var7++) {
               var0.readUnsignedExpGolombCodedInt();
               var0.skipBit();
            }

            for (int var8 = 0; var8 < var9; var8++) {
               var0.readUnsignedExpGolombCodedInt();
               var0.skipBit();
            }

            var9 = var4 + var9;
         }

         var1++;
         var2 = var9;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int unescapeStream(byte[] var0, int var1) {
      Object var8 = scratchEscapePositionsLock;
      synchronized (var8){} // $VF: monitorenter 
      int var2 = 0;
      int var3 = 0;

      while (true) {
         Throwable var10000;
         label317:
         if (var2 < var1) {
            int var4;
            try {
               var4 = findNextUnescapeIndex(var0, var2, var1);
            } catch (Throwable var49) {
               var10000 = var49;
               boolean var10001 = false;
               break label317;
            }

            var2 = var4;
            if (var4 >= var1) {
               continue;
            }

            try {
               int[] var9 = scratchEscapePositions;
               if (var9.length <= var3) {
                  scratchEscapePositions = Arrays.copyOf(var9, var9.length * 2);
               }
            } catch (Throwable var48) {
               var10000 = var48;
               boolean var57 = false;
               break label317;
            }

            try {
               scratchEscapePositions[var3] = var4;
            } catch (Throwable var47) {
               var10000 = var47;
               boolean var58 = false;
               break label317;
            }

            var2 = var4 + 3;
            var3++;
            continue;
         } else {
            label323: {
               int var5 = var1 - var3;
               var2 = 0;
               int var55 = 0;

               for (var1 = 0; var2 < var3; var2++) {
                  int var6;
                  try {
                     var6 = scratchEscapePositions[var2] - var1;
                     System.arraycopy(var0, var1, var0, var55, var6);
                  } catch (Throwable var51) {
                     var10000 = var51;
                     boolean var59 = false;
                     break label323;
                  }

                  var55 += var6;
                  int var7 = var55 + 1;
                  var0[var55] = 0;
                  var55 = var7 + 1;
                  var0[var7] = 0;
                  var1 += var6 + 3;
               }

               label307:
               try {
                  System.arraycopy(var0, var1, var0, var55, var5 - var55);
                  // $VF: monitorexit
                  return var5;
               } catch (Throwable var50) {
                  var10000 = var50;
                  boolean var60 = false;
                  break label307;
               }
            }
         }

         while (true) {
            Throwable var52 = var10000;

            try {
               // $VF: monitorexit
               throw var52;
            } catch (Throwable var46) {
               var10000 = var46;
               boolean var61 = false;
               continue;
            }
         }
      }
   }

   public static final class H265SpsData {
      public final int[] constraintBytes;
      public final int generalLevelIdc;
      public final int generalProfileCompatibilityFlags;
      public final int generalProfileIdc;
      public final int generalProfileSpace;
      public final boolean generalTierFlag;
      public final int height;
      public final float pixelWidthHeightRatio;
      public final int seqParameterSetId;
      public final int width;

      public H265SpsData(int var1, boolean var2, int var3, int var4, int[] var5, int var6, int var7, int var8, int var9, float var10) {
         this.generalProfileSpace = var1;
         this.generalTierFlag = var2;
         this.generalProfileIdc = var3;
         this.generalProfileCompatibilityFlags = var4;
         this.constraintBytes = var5;
         this.generalLevelIdc = var6;
         this.seqParameterSetId = var7;
         this.width = var8;
         this.height = var9;
         this.pixelWidthHeightRatio = var10;
      }
   }

   public static final class PpsData {
      public final boolean bottomFieldPicOrderInFramePresentFlag;
      public final int picParameterSetId;
      public final int seqParameterSetId;

      public PpsData(int var1, int var2, boolean var3) {
         this.picParameterSetId = var1;
         this.seqParameterSetId = var2;
         this.bottomFieldPicOrderInFramePresentFlag = var3;
      }
   }

   public static final class SpsData {
      public final int constraintsFlagsAndReservedZero2Bits;
      public final boolean deltaPicOrderAlwaysZeroFlag;
      public final boolean frameMbsOnlyFlag;
      public final int frameNumLength;
      public final int height;
      public final int levelIdc;
      public final int picOrderCntLsbLength;
      public final int picOrderCountType;
      public final float pixelWidthHeightRatio;
      public final int profileIdc;
      public final boolean separateColorPlaneFlag;
      public final int seqParameterSetId;
      public final int width;

      public SpsData(
         int var1, int var2, int var3, int var4, int var5, int var6, float var7, boolean var8, boolean var9, int var10, int var11, int var12, boolean var13
      ) {
         this.profileIdc = var1;
         this.constraintsFlagsAndReservedZero2Bits = var2;
         this.levelIdc = var3;
         this.seqParameterSetId = var4;
         this.width = var5;
         this.height = var6;
         this.pixelWidthHeightRatio = var7;
         this.separateColorPlaneFlag = var8;
         this.frameMbsOnlyFlag = var9;
         this.frameNumLength = var10;
         this.picOrderCountType = var11;
         this.picOrderCntLsbLength = var12;
         this.deltaPicOrderAlwaysZeroFlag = var13;
      }
   }
}
