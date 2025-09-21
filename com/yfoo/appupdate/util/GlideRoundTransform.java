package com.yfoo.appupdate.util;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Shader.TileMode;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.bumptech.glide.load.resource.bitmap.TransformationUtils;
import java.security.MessageDigest;

public class GlideRoundTransform extends BitmapTransformation {
   private float radius = 0.0F;

   public GlideRoundTransform(Context var1) {
      this(var1, 4);
   }

   public GlideRoundTransform(Context var1, int var2) {
      this.radius = Resources.getSystem().getDisplayMetrics().density * (float)var2;
   }

   private Bitmap roundCrop(BitmapPool var1, Bitmap var2) {
      if (var2 == null) {
         return null;
      } else {
         Bitmap var4 = var1.get(var2.getWidth(), var2.getHeight(), Config.ARGB_8888);
         Bitmap var6 = var4;
         if (var4 == null) {
            var6 = Bitmap.createBitmap(var2.getWidth(), var2.getHeight(), Config.ARGB_8888);
         }

         Canvas var8 = new Canvas(var6);
         Paint var5 = new Paint();
         var5.setShader(new BitmapShader(var2, TileMode.CLAMP, TileMode.CLAMP));
         var5.setAntiAlias(true);
         RectF var7 = new RectF(0.0F, 0.0F, (float)var2.getWidth(), (float)var2.getHeight());
         float var3 = this.radius;
         var8.drawRoundRect(var7, var3, var3, var5);
         return var6;
      }
   }

   public String getId() {
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getClass().getName());
      var1.append(Math.round(this.radius));
      return var1.toString();
   }

   protected Bitmap transform(BitmapPool var1, Bitmap var2, int var3, int var4) {
      return this.roundCrop(var1, TransformationUtils.centerCrop(var1, var2, var3, var4));
   }

   public void updateDiskCacheKey(MessageDigest var1) {
   }
}
