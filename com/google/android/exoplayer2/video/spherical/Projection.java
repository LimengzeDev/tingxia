package com.google.android.exoplayer2.video.spherical;

import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

final class Projection {
   public static final int DRAW_MODE_TRIANGLES = 0;
   public static final int DRAW_MODE_TRIANGLES_FAN = 2;
   public static final int DRAW_MODE_TRIANGLES_STRIP = 1;
   public static final int POSITION_COORDS_PER_VERTEX = 3;
   public static final int TEXTURE_COORDS_PER_VERTEX = 2;
   public final Projection.Mesh leftMesh;
   public final Projection.Mesh rightMesh;
   public final boolean singleMesh;
   public final int stereoMode;

   public Projection(Projection.Mesh var1, int var2) {
      this(var1, var1, var2);
   }

   public Projection(Projection.Mesh var1, Projection.Mesh var2, int var3) {
      this.leftMesh = var1;
      this.rightMesh = var2;
      this.stereoMode = var3;
      boolean var4;
      if (var1 == var2) {
         var4 = true;
      } else {
         var4 = false;
      }

      this.singleMesh = var4;
   }

   public static Projection createEquirectangular(float var0, int var1, int var2, float var3, float var4, int var5) {
      boolean var30;
      if (var0 > 0.0F) {
         var30 = true;
      } else {
         var30 = false;
      }

      Assertions.checkArgument(var30);
      if (var1 >= 1) {
         var30 = true;
      } else {
         var30 = false;
      }

      Assertions.checkArgument(var30);
      if (var2 >= 1) {
         var30 = true;
      } else {
         var30 = false;
      }

      Assertions.checkArgument(var30);
      if (var3 > 0.0F && var3 <= 180.0F) {
         var30 = true;
      } else {
         var30 = false;
      }

      Assertions.checkArgument(var30);
      if (var4 > 0.0F && var4 <= 360.0F) {
         var30 = true;
      } else {
         var30 = false;
      }

      Assertions.checkArgument(var30);
      float var17 = (float)Math.toRadians((double)var3);
      float var18 = (float)Math.toRadians((double)var4);
      float var14 = var17 / (float)var1;
      float var15 = var18 / (float)var2;
      int var22 = var2 + 1;
      int var21 = (var22 * 2 + 2) * var1;
      float[] var32 = new float[var21 * 3];
      float[] var31 = new float[var21 * 2];
      var21 = 0;
      int var29 = 0;
      int var28 = 0;

      while (var21 < var1) {
         var4 = (float)var21;
         var3 = var17 / 2.0F;
         var4 = var4 * var14 - var3;
         int var26 = var21 + 1;
         var3 = (float)var26 * var14 - var3;
         int var23 = 0;
         int var25 = var21;
         var21 = var26;

         while (var23 < var22) {
            int var27 = 0;
            var26 = var23;

            while (var27 < 2) {
               float var16;
               if (var27 == 0) {
                  var16 = var4;
               } else {
                  var16 = var3;
               }

               float var19 = (float)var26 * var15;
               float var20 = var18 / 2.0F;
               var23 = var29 + 1;
               double var6 = (double)var0;
               double var10 = (double)(var19 + (float) Math.PI - var20);
               double var12 = Math.sin(var10);
               double var8 = (double)var16;
               var32[var29] = -((float)(var12 * var6 * Math.cos(var8)));
               int var24 = var23 + 1;
               var32[var23] = (float)(var6 * Math.sin(var8));
               var23 = var24 + 1;
               var32[var24] = (float)(var6 * Math.cos(var10) * Math.cos(var8));
               var29 = var28 + 1;
               var31[var28] = var19 / var18;
               var24 = var29 + 1;
               var31[var29] = (float)(var25 + var27) * var14 / var17;
               if (var26 == 0 && var27 == 0 || var26 == var2 && var27 == 1) {
                  System.arraycopy(var32, var23 - 3, var32, var23, 3);
                  var23 += 3;
                  System.arraycopy(var31, var24 - 2, var31, var24, 2);
                  var24 += 2;
               }

               var28 = var24;
               var27++;
               var29 = var23;
            }

            var23 = var26 + 1;
         }
      }

      return new Projection(new Projection.Mesh(new Projection.SubMesh(0, var32, var31, 1)), var5);
   }

   public static Projection createEquirectangular(int var0) {
      return createEquirectangular(50.0F, 36, 72, 180.0F, 360.0F, var0);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface DrawMode {
   }

   public static final class Mesh {
      private final Projection.SubMesh[] subMeshes;

      public Mesh(Projection.SubMesh... var1) {
         this.subMeshes = var1;
      }

      public Projection.SubMesh getSubMesh(int var1) {
         return this.subMeshes[var1];
      }

      public int getSubMeshCount() {
         return this.subMeshes.length;
      }
   }

   public static final class SubMesh {
      public static final int VIDEO_TEXTURE_ID = 0;
      public final int mode;
      public final float[] textureCoords;
      public final int textureId;
      public final float[] vertices;

      public SubMesh(int var1, float[] var2, float[] var3, int var4) {
         this.textureId = var1;
         boolean var5;
         if ((long)var2.length * 2L == (long)var3.length * 3L) {
            var5 = true;
         } else {
            var5 = false;
         }

         Assertions.checkArgument(var5);
         this.vertices = var2;
         this.textureCoords = var3;
         this.mode = var4;
      }

      public int getVertexCount() {
         return this.vertices.length / 3;
      }
   }
}
