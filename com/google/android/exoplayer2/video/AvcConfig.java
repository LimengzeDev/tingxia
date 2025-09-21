package com.google.android.exoplayer2.video;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.List;

public final class AvcConfig {
   public final String codecs;
   public final int height;
   public final List<byte[]> initializationData;
   public final int nalUnitLengthFieldLength;
   public final float pixelWidthHeightRatio;
   public final int width;

   private AvcConfig(List<byte[]> var1, int var2, int var3, int var4, float var5, String var6) {
      this.initializationData = var1;
      this.nalUnitLengthFieldLength = var2;
      this.width = var3;
      this.height = var4;
      this.pixelWidthHeightRatio = var5;
      this.codecs = var6;
   }

   private static byte[] buildNalUnitForChild(ParsableByteArray var0) {
      int var1 = var0.readUnsignedShort();
      int var2 = var0.getPosition();
      var0.skipBytes(var1);
      return CodecSpecificDataUtil.buildNalUnit(var0.getData(), var2, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static AvcConfig parse(ParsableByteArray var0) throws ParserException {
      ArrayIndexOutOfBoundsException var10000;
      label76: {
         int var4;
         try {
            var0.skipBytes(4);
            var4 = (var0.readUnsignedByte() & 3) + 1;
         } catch (ArrayIndexOutOfBoundsException var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label76;
         }

         label73:
         if (var4 != 3) {
            int var5;
            ArrayList var6;
            try {
               var6 = new ArrayList();
               var5 = var0.readUnsignedByte() & 31;
            } catch (ArrayIndexOutOfBoundsException var12) {
               var10000 = var12;
               boolean var23 = false;
               break label73;
            }

            for (int var2 = 0; var2 < var5; var2++) {
               try {
                  var6.add(buildNalUnitForChild(var0));
               } catch (ArrayIndexOutOfBoundsException var11) {
                  var10000 = var11;
                  boolean var24 = false;
                  break label73;
               }
            }

            int var3;
            try {
               var3 = var0.readUnsignedByte();
            } catch (ArrayIndexOutOfBoundsException var10) {
               var10000 = var10;
               boolean var25 = false;
               break label73;
            }

            for (int var20 = 0; var20 < var3; var20++) {
               try {
                  var6.add(buildNalUnitForChild(var0));
               } catch (ArrayIndexOutOfBoundsException var9) {
                  var10000 = var9;
                  boolean var26 = false;
                  break label73;
               }
            }

            var3 = -1;
            float var1;
            String var17;
            int var21;
            if (var5 > 0) {
               try {
                  byte[] var15 = (byte[])var6.get(0);
                  NalUnitUtil.SpsData var16 = NalUnitUtil.parseSpsNalUnit((byte[])var6.get(0), var4, var15.length);
                  var3 = var16.width;
                  var21 = var16.height;
                  var1 = var16.pixelWidthHeightRatio;
                  var17 = CodecSpecificDataUtil.buildAvcCodecString(var16.profileIdc, var16.constraintsFlagsAndReservedZero2Bits, var16.levelIdc);
               } catch (ArrayIndexOutOfBoundsException var8) {
                  var10000 = var8;
                  boolean var27 = false;
                  break label73;
               }
            } else {
               var17 = null;
               var21 = -1;
               var1 = 1.0F;
            }

            try {
               return new AvcConfig(var6, var4, var3, var21, var1, var17);
            } catch (ArrayIndexOutOfBoundsException var7) {
               var10000 = var7;
               boolean var28 = false;
            }
         } else {
            try {
               IllegalStateException var19 = new IllegalStateException();
               throw var19;
            } catch (ArrayIndexOutOfBoundsException var13) {
               var10000 = var13;
               boolean var29 = false;
            }
         }
      }

      ArrayIndexOutOfBoundsException var18 = var10000;
      throw ParserException.createForMalformedContainer("Error parsing AVC config", var18);
   }
}
