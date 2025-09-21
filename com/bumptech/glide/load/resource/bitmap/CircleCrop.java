package com.bumptech.glide.load.resource.bitmap;

import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import java.security.MessageDigest;

public class CircleCrop extends BitmapTransformation {
   private static final String ID = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1";
   private static final byte[] ID_BYTES = "com.bumptech.glide.load.resource.bitmap.CircleCrop.1".getBytes(CHARSET);
   private static final int VERSION = 1;

   @Override
   public boolean equals(Object var1) {
      return var1 instanceof CircleCrop;
   }

   @Override
   public int hashCode() {
      return 1101716364;
   }

   @Override
   protected Bitmap transform(BitmapPool var1, Bitmap var2, int var3, int var4) {
      return TransformationUtils.circleCrop(var1, var2, var3, var4);
   }

   @Override
   public void updateDiskCacheKey(MessageDigest var1) {
      var1.update(ID_BYTES);
   }
}
