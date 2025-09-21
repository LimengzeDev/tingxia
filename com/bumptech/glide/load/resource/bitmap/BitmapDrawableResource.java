package com.bumptech.glide.load.resource.bitmap;

import android.graphics.drawable.BitmapDrawable;
import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.drawable.DrawableResource;
import com.bumptech.glide.util.Util;

public class BitmapDrawableResource extends DrawableResource<BitmapDrawable> implements Initializable {
   private final BitmapPool bitmapPool;

   public BitmapDrawableResource(BitmapDrawable var1, BitmapPool var2) {
      super(var1);
      this.bitmapPool = var2;
   }

   @Override
   public Class<BitmapDrawable> getResourceClass() {
      return BitmapDrawable.class;
   }

   @Override
   public int getSize() {
      return Util.getBitmapByteSize(this.drawable.getBitmap());
   }

   @Override
   public void initialize() {
      this.drawable.getBitmap().prepareToDraw();
   }

   @Override
   public void recycle() {
      this.bitmapPool.put(this.drawable.getBitmap());
   }
}
