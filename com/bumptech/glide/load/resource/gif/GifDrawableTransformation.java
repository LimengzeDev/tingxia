package com.bumptech.glide.load.resource.gif;

import android.content.Context;
import android.graphics.Bitmap;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapResource;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

public class GifDrawableTransformation implements Transformation<GifDrawable> {
   private final Transformation<Bitmap> wrapped;

   public GifDrawableTransformation(Transformation<Bitmap> var1) {
      this.wrapped = Preconditions.checkNotNull(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof GifDrawableTransformation) {
         var1 = var1;
         return this.wrapped.equals(var1.wrapped);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return this.wrapped.hashCode();
   }

   @Override
   public Resource<GifDrawable> transform(Context var1, Resource<GifDrawable> var2, int var3, int var4) {
      GifDrawable var5 = (GifDrawable)var2.get();
      BitmapPool var6 = Glide.get(var1).getBitmapPool();
      BitmapResource var9 = new BitmapResource(var5.getFirstFrame(), var6);
      Resource var7 = this.wrapped.transform(var1, var9, var3, var4);
      if (!var9.equals(var7)) {
         var9.recycle();
      }

      Bitmap var8 = (Bitmap)var7.get();
      var5.setFrameTransformation(this.wrapped, var8);
      return var2;
   }

   @Override
   public void updateDiskCacheKey(MessageDigest var1) {
      this.wrapped.updateDiskCacheKey(var1);
   }
}
