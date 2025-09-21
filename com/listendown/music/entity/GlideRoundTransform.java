package com.listendown.music.entity;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.resource.bitmap.BitmapTransformation;
import com.nmmedit.protect.NativeUtil;
import java.security.MessageDigest;

public class GlideRoundTransform extends BitmapTransformation {
   private float radius = 0.0F;

   static {
      NativeUtil.classes2Init0(631);
   }

   public GlideRoundTransform(Context var1) {
      this(var1, 4);
   }

   public GlideRoundTransform(Context var1, int var2) {
      this.radius = Resources.getSystem().getDisplayMetrics().density * (float)var2;
   }

   private native Bitmap roundCrop(BitmapPool var1, Bitmap var2);

   public native String getId();

   protected native Bitmap transform(BitmapPool var1, Bitmap var2, int var3, int var4);

   public native void updateDiskCacheKey(MessageDigest var1);
}
