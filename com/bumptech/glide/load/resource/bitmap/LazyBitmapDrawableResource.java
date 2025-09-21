package com.bumptech.glide.load.resource.bitmap;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.Glide;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.Resource;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.util.Preconditions;

public final class LazyBitmapDrawableResource implements Resource<BitmapDrawable>, Initializable {
   private final Resource<Bitmap> bitmapResource;
   private final Resources resources;

   private LazyBitmapDrawableResource(Resources var1, Resource<Bitmap> var2) {
      this.resources = Preconditions.checkNotNull(var1);
      this.bitmapResource = Preconditions.checkNotNull(var2);
   }

   public static Resource<BitmapDrawable> obtain(Resources var0, Resource<Bitmap> var1) {
      return var1 == null ? null : new LazyBitmapDrawableResource(var0, var1);
   }

   @Deprecated
   public static LazyBitmapDrawableResource obtain(Context var0, Bitmap var1) {
      return (LazyBitmapDrawableResource)obtain(var0.getResources(), BitmapResource.obtain(var1, Glide.get(var0).getBitmapPool()));
   }

   @Deprecated
   public static LazyBitmapDrawableResource obtain(Resources var0, BitmapPool var1, Bitmap var2) {
      return (LazyBitmapDrawableResource)obtain(var0, BitmapResource.obtain(var2, var1));
   }

   public BitmapDrawable get() {
      return new BitmapDrawable(this.resources, this.bitmapResource.get());
   }

   @Override
   public Class<BitmapDrawable> getResourceClass() {
      return BitmapDrawable.class;
   }

   @Override
   public int getSize() {
      return this.bitmapResource.getSize();
   }

   @Override
   public void initialize() {
      Resource var1 = this.bitmapResource;
      if (var1 instanceof Initializable) {
         ((Initializable)var1).initialize();
      }
   }

   @Override
   public void recycle() {
      this.bitmapResource.recycle();
   }
}
