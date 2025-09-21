package com.bumptech.glide.load.engine.prefill;

import android.graphics.Bitmap.Config;
import com.bumptech.glide.load.DecodeFormat;
import com.bumptech.glide.load.engine.bitmap_recycle.BitmapPool;
import com.bumptech.glide.load.engine.cache.MemoryCache;
import com.bumptech.glide.util.Util;
import java.util.HashMap;

public final class BitmapPreFiller {
   private final BitmapPool bitmapPool;
   private BitmapPreFillRunner current;
   private final DecodeFormat defaultFormat;
   private final MemoryCache memoryCache;

   public BitmapPreFiller(MemoryCache var1, BitmapPool var2, DecodeFormat var3) {
      this.memoryCache = var1;
      this.bitmapPool = var2;
      this.defaultFormat = var3;
   }

   private static int getSizeInBytes(PreFillType var0) {
      return Util.getBitmapByteSize(var0.getWidth(), var0.getHeight(), var0.getConfig());
   }

   PreFillQueue generateAllocationOrder(PreFillType... var1) {
      long var7 = this.memoryCache.getMaxSize();
      long var11 = this.memoryCache.getCurrentSize();
      long var9 = this.bitmapPool.getMaxSize();
      int var6 = var1.length;
      byte var5 = 0;
      int var4 = 0;

      int var3;
      for (var3 = 0; var4 < var6; var4++) {
         var3 += var1[var4].getWeight();
      }

      float var2 = (float)(var7 - var11 + var9) / (float)var3;
      HashMap var14 = new HashMap();
      var4 = var1.length;

      for (int var15 = var5; var15 < var4; var15++) {
         PreFillType var13 = var1[var15];
         var14.put(var13, Math.round((float)var13.getWeight() * var2) / getSizeInBytes(var13));
      }

      return new PreFillQueue(var14);
   }

   public void preFill(PreFillType.Builder... var1) {
      BitmapPreFillRunner var3 = this.current;
      if (var3 != null) {
         var3.cancel();
      }

      PreFillType[] var5 = new PreFillType[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         PreFillType.Builder var4 = var1[var2];
         if (var4.getConfig() == null) {
            Config var8;
            if (this.defaultFormat == DecodeFormat.PREFER_ARGB_8888) {
               var8 = Config.ARGB_8888;
            } else {
               var8 = Config.RGB_565;
            }

            var4.setConfig(var8);
         }

         var5[var2] = var4.build();
      }

      PreFillQueue var6 = this.generateAllocationOrder(var5);
      BitmapPreFillRunner var7 = new BitmapPreFillRunner(this.bitmapPool, this.memoryCache, var6);
      this.current = var7;
      Util.postOnUiThread(var7);
   }
}
