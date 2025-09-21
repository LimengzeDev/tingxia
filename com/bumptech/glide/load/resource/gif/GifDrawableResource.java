package com.bumptech.glide.load.resource.gif;

import com.bumptech.glide.load.engine.Initializable;
import com.bumptech.glide.load.resource.drawable.DrawableResource;

public class GifDrawableResource extends DrawableResource<GifDrawable> implements Initializable {
   public GifDrawableResource(GifDrawable var1) {
      super(var1);
   }

   @Override
   public Class<GifDrawable> getResourceClass() {
      return GifDrawable.class;
   }

   @Override
   public int getSize() {
      return this.drawable.getSize();
   }

   @Override
   public void initialize() {
      this.drawable.getFirstFrame().prepareToDraw();
   }

   @Override
   public void recycle() {
      this.drawable.stop();
      this.drawable.recycle();
   }
}
