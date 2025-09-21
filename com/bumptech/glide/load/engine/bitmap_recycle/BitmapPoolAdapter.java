package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;

public class BitmapPoolAdapter implements BitmapPool {
   @Override
   public void clearMemory() {
   }

   @Override
   public Bitmap get(int var1, int var2, Config var3) {
      return Bitmap.createBitmap(var1, var2, var3);
   }

   @Override
   public Bitmap getDirty(int var1, int var2, Config var3) {
      return this.get(var1, var2, var3);
   }

   @Override
   public long getMaxSize() {
      return 0L;
   }

   @Override
   public void put(Bitmap var1) {
      var1.recycle();
   }

   @Override
   public void setSizeMultiplier(float var1) {
   }

   @Override
   public void trimMemory(int var1) {
   }
}
