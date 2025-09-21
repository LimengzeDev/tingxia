package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import com.bumptech.glide.util.Util;

class AttributeStrategy implements LruPoolStrategy {
   private final GroupedLinkedMap<AttributeStrategy.Key, Bitmap> groupedMap;
   private final AttributeStrategy.KeyPool keyPool = new AttributeStrategy.KeyPool();

   AttributeStrategy() {
      this.groupedMap = new GroupedLinkedMap<>();
   }

   static String getBitmapString(int var0, int var1, Config var2) {
      StringBuilder var3 = new StringBuilder();
      var3.append("[");
      var3.append(var0);
      var3.append("x");
      var3.append(var1);
      var3.append("], ");
      var3.append(var2);
      return var3.toString();
   }

   private static String getBitmapString(Bitmap var0) {
      return getBitmapString(var0.getWidth(), var0.getHeight(), var0.getConfig());
   }

   @Override
   public Bitmap get(int var1, int var2, Config var3) {
      AttributeStrategy.Key var4 = this.keyPool.get(var1, var2, var3);
      return this.groupedMap.get(var4);
   }

   @Override
   public int getSize(Bitmap var1) {
      return Util.getBitmapByteSize(var1);
   }

   @Override
   public String logBitmap(int var1, int var2, Config var3) {
      return getBitmapString(var1, var2, var3);
   }

   @Override
   public String logBitmap(Bitmap var1) {
      return getBitmapString(var1);
   }

   @Override
   public void put(Bitmap var1) {
      AttributeStrategy.Key var2 = this.keyPool.get(var1.getWidth(), var1.getHeight(), var1.getConfig());
      this.groupedMap.put(var2, var1);
   }

   @Override
   public Bitmap removeLast() {
      return this.groupedMap.removeLast();
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("AttributeStrategy:\n  ");
      var1.append(this.groupedMap);
      return var1.toString();
   }

   static class Key implements Poolable {
      private Config config;
      private int height;
      private final AttributeStrategy.KeyPool pool;
      private int width;

      public Key(AttributeStrategy.KeyPool var1) {
         this.pool = var1;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof AttributeStrategy.Key;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.width == var1.width) {
               var2 = var3;
               if (this.height == var1.height) {
                  var2 = var3;
                  if (this.config == var1.config) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         int var2 = this.width;
         int var3 = this.height;
         Config var4 = this.config;
         int var1;
         if (var4 != null) {
            var1 = var4.hashCode();
         } else {
            var1 = 0;
         }

         return (var2 * 31 + var3) * 31 + var1;
      }

      public void init(int var1, int var2, Config var3) {
         this.width = var1;
         this.height = var2;
         this.config = var3;
      }

      @Override
      public void offer() {
         this.pool.offer(this);
      }

      @Override
      public String toString() {
         return AttributeStrategy.getBitmapString(this.width, this.height, this.config);
      }
   }

   static class KeyPool extends BaseKeyPool<AttributeStrategy.Key> {
      protected AttributeStrategy.Key create() {
         return new AttributeStrategy.Key(this);
      }

      AttributeStrategy.Key get(int var1, int var2, Config var3) {
         AttributeStrategy.Key var4 = this.get();
         var4.init(var1, var2, var3);
         return var4;
      }
   }
}
