package com.bumptech.glide.load.resource.drawable;

import android.graphics.drawable.Drawable;
import com.bumptech.glide.load.engine.Resource;

final class NonOwnedDrawableResource extends DrawableResource<Drawable> {
   private NonOwnedDrawableResource(Drawable var1) {
      super(var1);
   }

   static Resource<Drawable> newInstance(Drawable var0) {
      NonOwnedDrawableResource var1;
      if (var0 != null) {
         var1 = new NonOwnedDrawableResource(var0);
      } else {
         var1 = null;
      }

      return var1;
   }

   @Override
   public Class<Drawable> getResourceClass() {
      return (Class<Drawable>)this.drawable.getClass();
   }

   @Override
   public int getSize() {
      return Math.max(1, this.drawable.getIntrinsicWidth() * this.drawable.getIntrinsicHeight() * 4);
   }

   @Override
   public void recycle() {
   }
}
