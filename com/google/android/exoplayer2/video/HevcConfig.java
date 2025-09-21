package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.Collections;
import java.util.List;

public final class HevcConfig {
   private static final int SPS_NAL_UNIT_TYPE = 33;
   public final String codecs;
   public final int height;
   public final List<byte[]> initializationData;
   public final int nalUnitLengthFieldLength;
   public final float pixelWidthHeightRatio;
   public final int width;

   private HevcConfig(List<byte[]> var1, int var2, int var3, int var4, float var5, String var6) {
      this.initializationData = var1;
      this.nalUnitLengthFieldLength = var2;
      this.width = var3;
      this.height = var4;
      this.pixelWidthHeightRatio = var5;
      this.codecs = var6;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static HevcConfig parse(ParsableByteArray var0) throws ParserException {
      ArrayIndexOutOfBoundsException var10000;
      label117: {
         int var5;
         int var7;
         int var11;
         try {
            var0.skipBytes(21);
            var11 = var0.readUnsignedByte();
            var7 = var0.readUnsignedByte();
            var5 = var0.getPosition();
         } catch (ArrayIndexOutOfBoundsException var26) {
            var10000 = var26;
            boolean var10001 = false;
            break label117;
         }

         int var3 = 0;
         int var2 = 0;

         label111:
         while (true) {
            if (var3 >= var7) {
               byte[] var14;
               try {
                  var0.setPosition(var5);
                  var14 = new byte[var2];
               } catch (ArrayIndexOutOfBoundsException var22) {
                  var10000 = var22;
                  boolean var39 = false;
                  break;
               }

               String var13 = null;
               var3 = 0;
               int var10 = 0;
               int var33 = -1;
               int var9 = -1;

               float var1;
               for (var1 = 1.0F; var3 < var7; var3++) {
                  int var30;
                  try {
                     var5 = var0.readUnsignedByte() & 127;
                     var30 = var0.readUnsignedShort();
                  } catch (ArrayIndexOutOfBoundsException var21) {
                     var10000 = var21;
                     boolean var40 = false;
                     break label111;
                  }

                  for (int var32 = 0; var32 < var30; var32++) {
                     int var12;
                     try {
                        var12 = var0.readUnsignedShort();
                        System.arraycopy(NalUnitUtil.NAL_START_CODE, 0, var14, var10, NalUnitUtil.NAL_START_CODE.length);
                        var10 += NalUnitUtil.NAL_START_CODE.length;
                        System.arraycopy(var0.getData(), var0.getPosition(), var14, var10, var12);
                     } catch (ArrayIndexOutOfBoundsException var20) {
                        var10000 = var20;
                        boolean var41 = false;
                        break label111;
                     }

                     if (var5 == 33 && var32 == 0) {
                        try {
                           NalUnitUtil.H265SpsData var35 = NalUnitUtil.parseH265SpsNalUnit(var14, var10, var10 + var12);
                           var33 = var35.width;
                           var9 = var35.height;
                           var1 = var35.pixelWidthHeightRatio;
                           var13 = CodecSpecificDataUtil.buildHevcCodecString(
                              var35.generalProfileSpace,
                              var35.generalTierFlag,
                              var35.generalProfileIdc,
                              var35.generalProfileCompatibilityFlags,
                              var35.constraintBytes,
                              var35.generalLevelIdc
                           );
                        } catch (ArrayIndexOutOfBoundsException var19) {
                           var10000 = var19;
                           boolean var42 = false;
                           break label111;
                        }
                     }

                     var10 += var12;

                     try {
                        var0.skipBytes(var12);
                     } catch (ArrayIndexOutOfBoundsException var18) {
                        var10000 = var18;
                        boolean var43 = false;
                        break label111;
                     }
                  }
               }

               List var27;
               if (var2 == 0) {
                  try {
                     var27 = Collections.emptyList();
                  } catch (ArrayIndexOutOfBoundsException var17) {
                     var10000 = var17;
                     boolean var44 = false;
                     break;
                  }
               } else {
                  try {
                     var27 = Collections.singletonList(var14);
                  } catch (ArrayIndexOutOfBoundsException var16) {
                     var10000 = var16;
                     boolean var45 = false;
                     break;
                  }
               }

               try {
                  return new HevcConfig(var27, (var11 & 3) + 1, var33, var9, var1, var13);
               } catch (ArrayIndexOutOfBoundsException var15) {
                  var10000 = var15;
                  boolean var46 = false;
                  break;
               }
            }

            int var6;
            try {
               var0.skipBytes(1);
               var6 = var0.readUnsignedShort();
            } catch (ArrayIndexOutOfBoundsException var25) {
               var10000 = var25;
               boolean var36 = false;
               break;
            }

            for (int var4 = 0; var4 < var6; var4++) {
               int var8;
               try {
                  var8 = var0.readUnsignedShort();
               } catch (ArrayIndexOutOfBoundsException var24) {
                  var10000 = var24;
                  boolean var37 = false;
                  break label111;
               }

               var2 += var8 + 4;

               try {
                  var0.skipBytes(var8);
               } catch (ArrayIndexOutOfBoundsException var23) {
                  var10000 = var23;
                  boolean var38 = false;
                  break label111;
               }
            }

            var3++;
         }
      }

      ArrayIndexOutOfBoundsException var28 = var10000;
      throw ParserException.createForMalformedContainer("Error parsing HEVC config", var28);
   }
}
