package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayList;
import java.util.zip.Inflater;

final class ProjectionDecoder {
   private static final int MAX_COORDINATE_COUNT = 10000;
   private static final int MAX_TRIANGLE_INDICES = 128000;
   private static final int MAX_VERTEX_COUNT = 32000;
   private static final int TYPE_DFL8 = 1684433976;
   private static final int TYPE_MESH = 1835365224;
   private static final int TYPE_MSHP = 1836279920;
   private static final int TYPE_PROJ = 1886547818;
   private static final int TYPE_RAW = 1918990112;
   private static final int TYPE_YTMP = 2037673328;

   private ProjectionDecoder() {
   }

   public static Projection decode(byte[] var0, int var1) {
      ParsableByteArray var4 = new ParsableByteArray(var0);

      try {
         if (isProj(var4)) {
            var5 = parseProj(var4);
         } else {
            var5 = parseMshp(var4);
         }
      } catch (ArrayIndexOutOfBoundsException var3) {
         var5 = null;
      }

      if (var5 == null) {
         return null;
      } else {
         int var2 = var5.size();
         if (var2 != 1) {
            return var2 != 2 ? null : new Projection((Projection.Mesh)var5.get(0), (Projection.Mesh)var5.get(1), var1);
         } else {
            return new Projection((Projection.Mesh)var5.get(0), var1);
         }
      }
   }

   private static int decodeZigZag(int var0) {
      return -(var0 & 1) ^ var0 >> 1;
   }

   private static boolean isProj(ParsableByteArray var0) {
      var0.skipBytes(4);
      int var1 = var0.readInt();
      boolean var2 = false;
      var0.setPosition(0);
      if (var1 == 1886547818) {
         var2 = true;
      }

      return var2;
   }

   private static Projection.Mesh parseMesh(ParsableByteArray var0) {
      int var7 = var0.readInt();
      if (var7 > 10000) {
         return null;
      } else {
         float[] var15 = new float[var7];

         for (int var3 = 0; var3 < var7; var3++) {
            var15[var3] = var0.readFloat();
         }

         int var6 = var0.readInt();
         if (var6 > 32000) {
            return null;
         } else {
            double var1 = Math.log(2.0);
            int var8 = (int)Math.ceil(Math.log((double)var7 * 2.0) / var1);
            ParsableBitArray var14 = new ParsableBitArray(var0.getData());
            var14.setPosition(var0.getPosition() * 8);
            float[] var18 = new float[var6 * 5];
            int[] var16 = new int[5];
            int var19 = 0;

            for (int var4 = 0; var19 < var6; var19++) {
               for (int var5 = 0; var5 < 5; var4++) {
                  int var9 = var16[var5] + decodeZigZag(var14.readBits(var8));
                  if (var9 >= var7 || var9 < 0) {
                     return null;
                  }

                  var18[var4] = var15[var9];
                  var16[var5] = var9;
                  var5++;
               }
            }

            var14.setPosition(var14.getPosition() + 7 & -8);
            var7 = var14.readBits(32);
            Projection.SubMesh[] var27 = new Projection.SubMesh[var7];

            for (int var20 = 0; var20 < var7; var20++) {
               int var10 = var14.readBits(8);
               int var11 = var14.readBits(8);
               int var25 = var14.readBits(32);
               if (var25 > 128000) {
                  return null;
               }

               var8 = (int)Math.ceil(Math.log((double)var6 * 2.0) / var1);
               float[] var28 = new float[var25 * 3];
               float[] var17 = new float[var25 * 2];
               int var21 = 0;

               for (int var22 = 0; var21 < var25; var21++) {
                  var22 += decodeZigZag(var14.readBits(var8));
                  if (var22 < 0 || var22 >= var6) {
                     return null;
                  }

                  int var13 = var21 * 3;
                  int var12 = var22 * 5;
                  var28[var13] = var18[var12];
                  var28[var13 + 1] = var18[var12 + 1];
                  var28[var13 + 2] = var18[var12 + 2];
                  var13 = var21 * 2;
                  var17[var13] = var18[var12 + 3];
                  var17[var13 + 1] = var18[var12 + 4];
               }

               var27[var20] = new Projection.SubMesh(var10, var28, var17, var11);
            }

            return new Projection.Mesh(var27);
         }
      }
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static ArrayList<Projection.Mesh> parseMshp(ParsableByteArray var0) {
      if (var0.readUnsignedByte() != 0) {
         return null;
      } else {
         var0.skipBytes(7);
         int var1 = var0.readInt();
         if (var1 == 1684433976) {
            ParsableByteArray var3 = new ParsableByteArray();
            Inflater var4 = new Inflater(true);
            boolean var6 = false /* VF: Semaphore variable */;

            boolean var2;
            try {
               var6 = true;
               var2 = Util.inflate(var0, var3, var4);
               var6 = false;
            } finally {
               if (var6) {
                  var4.end();
               }
            }

            if (!var2) {
               var4.end();
               return null;
            }

            var4.end();
            var0 = var3;
         } else if (var1 != 1918990112) {
            return null;
         }

         return parseRawMshpData(var0);
      }
   }

   private static ArrayList<Projection.Mesh> parseProj(ParsableByteArray var0) {
      var0.skipBytes(8);
      int var1 = var0.getPosition();
      int var3 = var0.limit();

      while (var1 < var3) {
         int var2 = var0.readInt() + var1;
         if (var2 > var1 && var2 <= var3) {
            var1 = var0.readInt();
            if (var1 != 2037673328 && var1 != 1836279920) {
               var0.setPosition(var2);
               var1 = var2;
               continue;
            }

            var0.setLimit(var2);
            return parseMshp(var0);
         }
         break;
      }

      return null;
   }

   private static ArrayList<Projection.Mesh> parseRawMshpData(ParsableByteArray var0) {
      ArrayList var5 = new ArrayList();
      int var1 = var0.getPosition();
      int var3 = var0.limit();

      while (var1 < var3) {
         int var2 = var0.readInt() + var1;
         if (var2 <= var1 || var2 > var3) {
            return null;
         }

         if (var0.readInt() == 1835365224) {
            Projection.Mesh var4 = parseMesh(var0);
            if (var4 == null) {
               return null;
            }

            var5.add(var4);
         }

         var0.setPosition(var2);
         var1 = var2;
      }

      return var5;
   }
}
