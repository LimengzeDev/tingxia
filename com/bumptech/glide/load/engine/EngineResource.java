package com.bumptech.glide.load.engine;

import com.bumptech.glide.load.Key;
import com.bumptech.glide.util.Preconditions;

class EngineResource<Z> implements Resource<Z> {
   private int acquired;
   private final boolean isMemoryCacheable;
   private final boolean isRecyclable;
   private boolean isRecycled;
   private final Key key;
   private final EngineResource.ResourceListener listener;
   private final Resource<Z> resource;

   EngineResource(Resource<Z> var1, boolean var2, boolean var3, Key var4, EngineResource.ResourceListener var5) {
      this.resource = Preconditions.checkNotNull(var1);
      this.isMemoryCacheable = var2;
      this.isRecyclable = var3;
      this.key = var4;
      this.listener = Preconditions.checkNotNull(var5);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void acquire() {
      synchronized (this) {
         if (this.isRecycled) {
            IllegalStateException var1 = new IllegalStateException("Cannot acquire a recycled resource");
            throw var1;
         }

         this.acquired++;
      }

      // $VF: monitorexit
   }

   @Override
   public Z get() {
      return this.resource.get();
   }

   Resource<Z> getResource() {
      return this.resource;
   }

   @Override
   public Class<Z> getResourceClass() {
      return this.resource.getResourceClass();
   }

   @Override
   public int getSize() {
      return this.resource.getSize();
   }

   boolean isMemoryCacheable() {
      return this.isMemoryCacheable;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void recycle() {
      synchronized (this) {
         if (this.acquired > 0) {
            IllegalStateException var3 = new IllegalStateException("Cannot recycle a resource while it is still acquired");
            throw var3;
         }

         if (this.isRecycled) {
            IllegalStateException var1 = new IllegalStateException("Cannot recycle a resource that has already been recycled");
            throw var1;
         }

         this.isRecycled = true;
         if (this.isRecyclable) {
            this.resource.recycle();
         }
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void release() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label215: {
         int var2;
         try {
            var2 = this.acquired;
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label215;
         }

         label212:
         if (var2 > 0) {
            boolean var1 = true;
            var2--;

            try {
               this.acquired = var2;
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var36 = false;
               break label212;
            }

            if (var2 != 0) {
               var1 = false;
            }

            try {
               // $VF: monitorexit
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var37 = false;
               break label212;
            }

            if (var1) {
               this.listener.onResourceReleased(this.key, this);
            }

            return;
         } else {
            label211:
            try {
               IllegalStateException var35 = new IllegalStateException("Cannot release a recycled or not yet acquired resource");
               throw var35;
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var38 = false;
               break label211;
            }
         }
      }

      while (true) {
         Throwable var3 = var10000;

         try {
            // $VF: monitorexit
            throw var3;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var39 = false;
            continue;
         }
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public String toString() {
      synchronized (this){} // $VF: monitorenter 

      String var4;
      try {
         StringBuilder var1 = new StringBuilder();
         var1.append("EngineResource{isMemoryCacheable=");
         var1.append(this.isMemoryCacheable);
         var1.append(", listener=");
         var1.append(this.listener);
         var1.append(", key=");
         var1.append(this.key);
         var1.append(", acquired=");
         var1.append(this.acquired);
         var1.append(", isRecycled=");
         var1.append(this.isRecycled);
         var1.append(", resource=");
         var1.append(this.resource);
         var1.append('}');
         var4 = var1.toString();
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   interface ResourceListener {
      void onResourceReleased(Key var1, EngineResource<?> var2);
   }
}
