package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.Transformation;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.util.Preconditions;
import java.security.MessageDigest;

@Deprecated
public class BitmapDrawableTransformation implements Transformation<BitmapDrawable> {
   private final Transformation<Drawable> wrapped;

   public BitmapDrawableTransformation(Transformation<Bitmap> var1) {
      this.wrapped = Preconditions.checkNotNull(new DrawableTransformation(var1, false));
   }

   private static Resource<BitmapDrawable> convertToBitmapDrawableResource(Resource<Drawable> var0) {
      if (var0.get() instanceof BitmapDrawable) {
         return var0;
      } else {
         StringBuilder var1 = new StringBuilder();
         var1.append("Wrapped transformation unexpectedly returned a non BitmapDrawable resource: ");
         var1.append(var0.get());
         throw new IllegalArgumentException(var1.toString());
      }
   }

   private static Resource<Drawable> convertToDrawableResource(Resource<BitmapDrawable> var0) {
      return var0;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 instanceof BitmapDrawableTransformation) {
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
   public Resource<BitmapDrawable> transform(Context var1, Resource<BitmapDrawable> var2, int var3, int var4) {
      var2 = convertToDrawableResource(var2);
      return convertToBitmapDrawableResource(this.wrapped.transform(var1, var2, var3, var4));
   }

   @Override
   public void updateDiskCacheKey(MessageDigest var1) {
      this.wrapped.updateDiskCacheKey(var1);
   }
}
