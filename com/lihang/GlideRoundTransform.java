package com.lihang;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Path.Direction;
import android.graphics.Shader.TileMode;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import java.security.MessageDigest;

class GlideRoundTransform implements Transformation<Bitmap> {
   private boolean isLeftBottom;
   private boolean isLeftTop;
   private boolean isRightBottom;
   private boolean isRightTop;
   private float leftBottom_radius;
   private float leftTop_radius;
   private BitmapPool mBitmapPool;
   private float rightBottom_radius;
   private float rightTop_radius;

   public GlideRoundTransform(Context var1, float var2, float var3, float var4, float var5) {
      this.mBitmapPool = Glide.get(var1).getBitmapPool();
      this.leftTop_radius = var2;
      if (var2 != 0.0F) {
         this.isLeftTop = true;
      }

      this.leftBottom_radius = var3;
      if (var3 != 0.0F) {
         this.isLeftBottom = true;
      }

      this.rightTop_radius = var4;
      if (var4 != 0.0F) {
         this.isRightTop = true;
      }

      this.rightBottom_radius = var5;
      if (var5 != 0.0F) {
         this.isRightBottom = true;
      }
   }

   public Resource<Bitmap> transform(Context var1, Resource<Bitmap> var2, int var3, int var4) {
      Bitmap var12 = (Bitmap)var2.get();
      int var9;
      if (var3 > var4) {
         float var5 = (float)var4;
         float var7 = (float)var3;
         float var6 = var5 / var7;
         var9 = var12.getWidth();
         int var10 = (int)((float)var12.getWidth() * var6);
         var3 = var10;
         if (var10 > var12.getHeight()) {
            var5 = var7 / var5;
            var3 = var12.getHeight();
            var9 = (int)((float)var12.getHeight() * var5);
         }
      } else if (var3 < var4) {
         float var26 = (float)var3;
         float var29 = (float)var4;
         float var22 = var26 / var29;
         var3 = var12.getHeight();
         var9 = (int)((float)var12.getHeight() * var22);
         if (var9 > var12.getWidth()) {
            var22 = var29 / var26;
            var9 = var12.getWidth();
            var3 = (int)((float)var12.getWidth() * var22);
         }
      } else {
         var9 = var12.getHeight();
         var3 = var9;
      }

      float var27 = this.leftTop_radius;
      float var24 = (float)var3 / (float)var4;
      this.leftTop_radius = var27 * var24;
      this.leftBottom_radius *= var24;
      this.rightTop_radius *= var24;
      this.rightBottom_radius *= var24;
      Bitmap var16 = this.mBitmapPool.get(var9, var3, Config.ARGB_8888);
      Bitmap var15 = var16;
      if (var16 == null) {
         var15 = Bitmap.createBitmap(var9, var3, Config.ARGB_8888);
      }

      Canvas var11 = new Canvas(var15);
      Paint var17 = new Paint();
      BitmapShader var13 = new BitmapShader(var12, TileMode.CLAMP, TileMode.CLAMP);
      var4 = (var12.getWidth() - var9) / 2;
      var3 = (var12.getHeight() - var3) / 2;
      if (var4 != 0 || var3 != 0) {
         Matrix var31 = new Matrix();
         var31.setTranslate((float)(-var4), (float)(-var3));
         var13.setLocalMatrix(var31);
      }

      var17.setShader(var13);
      var17.setAntiAlias(true);
      RectF var33 = new RectF(0.0F, 0.0F, (float)var11.getWidth(), (float)var11.getHeight());
      var27 = this.leftTop_radius;
      float var8 = this.rightTop_radius;
      var24 = this.rightBottom_radius;
      float var30 = this.leftBottom_radius;
      Path var32 = new Path();
      Direction var14 = Direction.CW;
      var32.addRoundRect(var33, new float[]{var27, var27, var8, var8, var24, var24, var30, var30}, var14);
      var11.drawPath(var32, var17);
      return BitmapResource.obtain(var15, this.mBitmapPool);
   }

   public void updateDiskCacheKey(MessageDigest var1) {
   }
}
