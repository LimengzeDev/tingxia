package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

public class DrawableTransformation implements Transformation<Drawable> {
   private final boolean isRequired;
   private final Transformation<Bitmap> wrapped;

   public DrawableTransformation(Transformation<Bitmap> var1, boolean var2) {
      this.wrapped = var1;
      this.isRequired = var2;
   }

   private Resource<Drawable> newDrawableResource(Context var1, Resource<Bitmap> var2) {
      return LazyBitmapDrawableResource.obtain(var1.getResources(), var2);
   }

   public Transformation<BitmapDrawable> asBitmapDrawable() {
      return this;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof DrawableTransformation) {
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
   public Resource<Drawable> transform(Context var1, Resource<Drawable> var2, int var3, int var4) {
      BitmapPool var6 = Glide.get(var1).getBitmapPool();
      Drawable var5 = (Drawable)var2.get();
      Resource var9 = DrawableToBitmapConverter.convert(var6, var5, var3, var4);
      if (var9 == null) {
         if (!this.isRequired) {
            return var2;
         } else {
            StringBuilder var7 = new StringBuilder();
            var7.append("Unable to convert ");
            var7.append(var5);
            var7.append(" to a Bitmap");
            throw new IllegalArgumentException(var7.toString());
         }
      } else {
         Resource var8 = this.wrapped.transform(var1, var9, var3, var4);
         if (var8.equals(var9)) {
            var8.recycle();
            return var2;
         } else {
            return this.newDrawableResource(var1, var8);
         }
      }
   }

   @Override
   public void updateDiskCacheKey(MessageDigest var1) {
      this.wrapped.updateDiskCacheKey(var1);
   }
}
