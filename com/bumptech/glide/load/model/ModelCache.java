package com.bumptech.glide.load.model;

import com.bumptech.glide.util.LruCache;
import com.bumptech.glide.util.Util;
import java.util.Queue;

public class ModelCache<A, B> {
   private static final int DEFAULT_SIZE = 250;
   private final LruCache<ModelCache.ModelKey<A>, B> cache;

   public ModelCache() {
      this(250L);
   }

   public ModelCache(long var1) {
      this.cache = new LruCache<ModelCache.ModelKey<A>, B>(this, var1) {
         final ModelCache this$0;

         {
            this.this$0 = var1;
         }

         protected void onItemEvicted(ModelCache.ModelKey<A> var1, B var2) {
            var1.release();
         }
      };
   }

   public void clear() {
      this.cache.clearMemory();
   }

   public B get(A var1, int var2, int var3) {
      ModelCache.ModelKey var4 = ModelCache.ModelKey.get(var1, var2, var3);
      var1 = this.cache.get(var4);
      var4.release();
      return (B)var1;
   }

   public void put(A var1, int var2, int var3, B var4) {
      var1 = ModelCache.ModelKey.get(var1, var2, var3);
      this.cache.put(var1, (B)var4);
   }

   static final class ModelKey<A> {
      private static final Queue<ModelCache.ModelKey<?>> KEY_QUEUE = Util.createQueue(0);
      private int height;
      private A model;
      private int width;

      private ModelKey() {
      }

      static <A> ModelCache.ModelKey<A> get(A param0, int param1, int param2) {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: getstatic com/bumptech/glide/load/model/ModelCache$ModelKey.KEY_QUEUE Ljava/util/Queue;
         // 03: astore 3
         // 04: aload 3
         // 05: monitorenter
         // 06: aload 3
         // 07: invokeinterface java/util/Queue.poll ()Ljava/lang/Object; 1
         // 0c: checkcast com/bumptech/glide/load/model/ModelCache$ModelKey
         // 0f: astore 4
         // 11: aload 3
         // 12: monitorexit
         // 13: aload 4
         // 15: astore 3
         // 16: aload 4
         // 18: ifnonnull 23
         // 1b: new com/bumptech/glide/load/model/ModelCache$ModelKey
         // 1e: dup
         // 1f: invokespecial com/bumptech/glide/load/model/ModelCache$ModelKey.<init> ()V
         // 22: astore 3
         // 23: aload 3
         // 24: aload 0
         // 25: iload 1
         // 26: iload 2
         // 27: invokespecial com/bumptech/glide/load/model/ModelCache$ModelKey.init (Ljava/lang/Object;II)V
         // 2a: aload 3
         // 2b: areturn
         // 2c: astore 0
         // 2d: aload 3
         // 2e: monitorexit
         // 2f: aload 0
         // 30: athrow
      }

      private void init(A var1, int var2, int var3) {
         this.model = (A)var1;
         this.width = var2;
         this.height = var3;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof ModelCache.ModelKey;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.width == var1.width) {
               var2 = var3;
               if (this.height == var1.height) {
                  var2 = var3;
                  if (this.model.equals(var1.model)) {
                     var2 = true;
                  }
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         return (this.height * 31 + this.width) * 31 + this.model.hashCode();
      }

      public void release() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         //
         // Bytecode:
         // 00: getstatic com/bumptech/glide/load/model/ModelCache$ModelKey.KEY_QUEUE Ljava/util/Queue;
         // 03: astore 2
         // 04: aload 2
         // 05: monitorenter
         // 06: aload 2
         // 07: aload 0
         // 08: invokeinterface java/util/Queue.offer (Ljava/lang/Object;)Z 2
         // 0d: pop
         // 0e: aload 2
         // 0f: monitorexit
         // 10: return
         // 11: astore 1
         // 12: aload 2
         // 13: monitorexit
         // 14: aload 1
         // 15: athrow
      }
   }
}
