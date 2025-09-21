package com.bumptech.glide.load.engine.bitmap_recycle;

import android.graphics.Bitmap;
import android.graphics.Bitmap.Config;
import android.os.Build.VERSION;
import android.util.Log;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Set;

public class LruBitmapPool implements BitmapPool {
   private static final Config DEFAULT_CONFIG = Config.ARGB_8888;
   private static final String TAG = "LruBitmapPool";
   private final Set<Config> allowedConfigs;
   private long currentSize;
   private int evictions;
   private int hits;
   private final long initialMaxSize;
   private long maxSize;
   private int misses;
   private int puts;
   private final LruPoolStrategy strategy;
   private final LruBitmapPool.BitmapTracker tracker;

   public LruBitmapPool(long var1) {
      this(var1, getDefaultStrategy(), getDefaultAllowedConfigs());
   }

   LruBitmapPool(long var1, LruPoolStrategy var3, Set<Config> var4) {
      this.initialMaxSize = var1;
      this.maxSize = var1;
      this.strategy = var3;
      this.allowedConfigs = var4;
      this.tracker = new LruBitmapPool.NullBitmapTracker();
   }

   public LruBitmapPool(long var1, Set<Config> var3) {
      this(var1, getDefaultStrategy(), var3);
   }

   private static void assertNotHardwareConfig(Config var0) {
      if (VERSION.SDK_INT >= 26) {
         if (var0 == Config.HARDWARE) {
            StringBuilder var1 = new StringBuilder();
            var1.append("Cannot create a mutable Bitmap with config: ");
            var1.append(var0);
            var1.append(". Consider setting Downsampler#ALLOW_HARDWARE_CONFIG to false in your RequestOptions and/or in GlideBuilder.setDefaultRequestOptions");
            throw new IllegalArgumentException(var1.toString());
         }
      }
   }

   private static Bitmap createBitmap(int var0, int var1, Config var2) {
      if (var2 == null) {
         var2 = DEFAULT_CONFIG;
      }

      return Bitmap.createBitmap(var0, var1, var2);
   }

   private void dump() {
      if (Log.isLoggable("LruBitmapPool", 2)) {
         this.dumpUnchecked();
      }
   }

   private void dumpUnchecked() {
      StringBuilder var1 = new StringBuilder();
      var1.append("Hits=");
      var1.append(this.hits);
      var1.append(", misses=");
      var1.append(this.misses);
      var1.append(", puts=");
      var1.append(this.puts);
      var1.append(", evictions=");
      var1.append(this.evictions);
      var1.append(", currentSize=");
      var1.append(this.currentSize);
      var1.append(", maxSize=");
      var1.append(this.maxSize);
      var1.append("\nStrategy=");
      var1.append(this.strategy);
      Log.v("LruBitmapPool", var1.toString());
   }

   private void evict() {
      this.trimToSize(this.maxSize);
   }

   private static Set<Config> getDefaultAllowedConfigs() {
      HashSet var0 = new HashSet<>(Arrays.asList(Config.values()));
      if (VERSION.SDK_INT >= 19) {
         var0.add(null);
      }

      if (VERSION.SDK_INT >= 26) {
         var0.remove(Config.HARDWARE);
      }

      return Collections.unmodifiableSet(var0);
   }

   private static LruPoolStrategy getDefaultStrategy() {
      Object var0;
      if (VERSION.SDK_INT >= 19) {
         var0 = new SizeConfigStrategy();
      } else {
         var0 = new AttributeStrategy();
      }

      return (LruPoolStrategy)var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private Bitmap getDirtyOrNull(int var1, int var2, Config var3) {
      synchronized (this){} // $VF: monitorenter 

      Bitmap var79;
      label380: {
         Throwable var10000;
         label384: {
            LruPoolStrategy var5;
            try {
               assertNotHardwareConfig(var3);
               var5 = this.strategy;
            } catch (Throwable var77) {
               var10000 = var77;
               boolean var10001 = false;
               break label384;
            }

            Config var4;
            if (var3 != null) {
               var4 = var3;
            } else {
               try {
                  var4 = DEFAULT_CONFIG;
               } catch (Throwable var76) {
                  var10000 = var76;
                  boolean var82 = false;
                  break label384;
               }
            }

            try {
               var79 = var5.get(var1, var2, var4);
            } catch (Throwable var75) {
               var10000 = var75;
               boolean var83 = false;
               break label384;
            }

            if (var79 == null) {
               try {
                  if (Log.isLoggable("LruBitmapPool", 3)) {
                     StringBuilder var80 = new StringBuilder();
                     var80.append("Missing bitmap=");
                     var80.append(this.strategy.logBitmap(var1, var2, var3));
                     Log.d("LruBitmapPool", var80.toString());
                  }
               } catch (Throwable var74) {
                  var10000 = var74;
                  boolean var84 = false;
                  break label384;
               }

               try {
                  this.misses++;
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var85 = false;
                  break label384;
               }
            } else {
               try {
                  this.hits++;
                  this.currentSize = this.currentSize - (long)this.strategy.getSize(var79);
                  this.tracker.remove(var79);
                  normalize(var79);
               } catch (Throwable var72) {
                  var10000 = var72;
                  boolean var86 = false;
                  break label384;
               }
            }

            try {
               if (Log.isLoggable("LruBitmapPool", 2)) {
                  StringBuilder var81 = new StringBuilder();
                  var81.append("Get bitmap=");
                  var81.append(this.strategy.logBitmap(var1, var2, var3));
                  Log.v("LruBitmapPool", var81.toString());
               }
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var87 = false;
               break label384;
            }

            label355:
            try {
               this.dump();
               break label380;
            } catch (Throwable var70) {
               var10000 = var70;
               boolean var88 = false;
               break label355;
            }
         }

         Throwable var78 = var10000;
         // $VF: monitorexit
         throw var78;
      }

      // $VF: monitorexit
      return var79;
   }

   private static void maybeSetPreMultiplied(Bitmap var0) {
      if (VERSION.SDK_INT >= 19) {
         var0.setPremultiplied(true);
      }
   }

   private static void normalize(Bitmap var0) {
      var0.setHasAlpha(true);
      maybeSetPreMultiplied(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void trimToSize(long var1) {
      synchronized (this){} // $VF: monitorenter 

      label236: {
         Throwable var10000;
         while (true) {
            Bitmap var3;
            try {
               if (this.currentSize <= var1) {
                  break label236;
               }

               var3 = this.strategy.removeLast();
            } catch (Throwable var34) {
               var10000 = var34;
               boolean var10001 = false;
               break;
            }

            if (var3 == null) {
               try {
                  if (Log.isLoggable("LruBitmapPool", 5)) {
                     Log.w("LruBitmapPool", "Size mismatch, resetting");
                     this.dumpUnchecked();
                  }
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var36 = false;
                  break;
               }

               try {
                  this.currentSize = 0L;
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var37 = false;
                  break;
               }

               // $VF: monitorexit
               return;
            } else {
               try {
                  this.tracker.remove(var3);
                  this.currentSize = this.currentSize - (long)this.strategy.getSize(var3);
                  this.evictions++;
                  if (Log.isLoggable("LruBitmapPool", 3)) {
                     StringBuilder var4 = new StringBuilder();
                     var4.append("Evicting bitmap=");
                     var4.append(this.strategy.logBitmap(var3));
                     Log.d("LruBitmapPool", var4.toString());
                  }
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var38 = false;
                  break;
               }

               try {
                  this.dump();
                  var3.recycle();
               } catch (Throwable var32) {
                  var10000 = var32;
                  boolean var39 = false;
                  break;
               }
            }
         }

         Throwable var35 = var10000;
         // $VF: monitorexit
         throw var35;
      }

      // $VF: monitorexit
   }

   @Override
   public void clearMemory() {
      if (Log.isLoggable("LruBitmapPool", 3)) {
         Log.d("LruBitmapPool", "clearMemory");
      }

      this.trimToSize(0L);
   }

   public long evictionCount() {
      return (long)this.evictions;
   }

   @Override
   public Bitmap get(int var1, int var2, Config var3) {
      Bitmap var4 = this.getDirtyOrNull(var1, var2, var3);
      Bitmap var5;
      if (var4 != null) {
         var4.eraseColor(0);
         var5 = var4;
      } else {
         var5 = createBitmap(var1, var2, var3);
      }

      return var5;
   }

   public long getCurrentSize() {
      return this.currentSize;
   }

   @Override
   public Bitmap getDirty(int var1, int var2, Config var3) {
      Bitmap var5 = this.getDirtyOrNull(var1, var2, var3);
      Bitmap var4 = var5;
      if (var5 == null) {
         var4 = createBitmap(var1, var2, var3);
      }

      return var4;
   }

   @Override
   public long getMaxSize() {
      return this.maxSize;
   }

   public long hitCount() {
      return (long)this.hits;
   }

   public long missCount() {
      return (long)this.misses;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void put(Bitmap var1) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label397:
      if (var1 != null) {
         label400: {
            label403: {
               try {
                  if (!var1.isRecycled()) {
                     if (var1.isMutable() && (long)this.strategy.getSize(var1) <= this.maxSize && this.allowedConfigs.contains(var1.getConfig())) {
                        break label400;
                     }
                     break label403;
                  }
               } catch (Throwable var58) {
                  var10000 = var58;
                  boolean var10001 = false;
                  break label397;
               }

               try {
                  IllegalStateException var60 = new IllegalStateException("Cannot pool recycled bitmap");
                  throw var60;
               } catch (Throwable var57) {
                  var10000 = var57;
                  boolean var68 = false;
                  break label397;
               }
            }

            try {
               if (Log.isLoggable("LruBitmapPool", 2)) {
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Reject bitmap from pool, bitmap: ");
                  var3.append(this.strategy.logBitmap(var1));
                  var3.append(", is mutable: ");
                  var3.append(var1.isMutable());
                  var3.append(", is allowed config: ");
                  var3.append(this.allowedConfigs.contains(var1.getConfig()));
                  Log.v("LruBitmapPool", var3.toString());
               }
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var64 = false;
               break label397;
            }

            try {
               var1.recycle();
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var65 = false;
               break label397;
            }

            // $VF: monitorexit
            return;
         }

         try {
            int var2 = this.strategy.getSize(var1);
            this.strategy.put(var1);
            this.tracker.add(var1);
            this.puts++;
            this.currentSize += (long)var2;
            if (Log.isLoggable("LruBitmapPool", 2)) {
               StringBuilder var63 = new StringBuilder();
               var63.append("Put bitmap in pool=");
               var63.append(this.strategy.logBitmap(var1));
               Log.v("LruBitmapPool", var63.toString());
            }
         } catch (Throwable var54) {
            var10000 = var54;
            boolean var66 = false;
            break label397;
         }

         try {
            this.dump();
            this.evict();
         } catch (Throwable var53) {
            var10000 = var53;
            boolean var67 = false;
            break label397;
         }

         // $VF: monitorexit
         return;
      } else {
         label396:
         try {
            NullPointerException var62 = new NullPointerException("Bitmap must not be null");
            throw var62;
         } catch (Throwable var59) {
            var10000 = var59;
            boolean var69 = false;
            break label396;
         }
      }

      Throwable var61 = var10000;
      // $VF: monitorexit
      throw var61;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void setSizeMultiplier(float var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.maxSize = (long)Math.round((float)this.initialMaxSize * var1);
         this.evict();
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public void trimMemory(int var1) {
      if (Log.isLoggable("LruBitmapPool", 3)) {
         StringBuilder var2 = new StringBuilder();
         var2.append("trimMemory, level=");
         var2.append(var1);
         Log.d("LruBitmapPool", var2.toString());
      }

      if (var1 < 40 && (VERSION.SDK_INT < 23 || var1 < 20)) {
         if (var1 >= 20 || var1 == 15) {
            this.trimToSize(this.getMaxSize() / 2L);
         }
      } else {
         this.clearMemory();
      }
   }

   private interface BitmapTracker {
      void add(Bitmap var1);

      void remove(Bitmap var1);
   }

   private static final class NullBitmapTracker implements LruBitmapPool.BitmapTracker {
      NullBitmapTracker() {
      }

      @Override
      public void add(Bitmap var1) {
      }

      @Override
      public void remove(Bitmap var1) {
      }
   }

   private static class ThrowingBitmapTracker implements LruBitmapPool.BitmapTracker {
      private final Set<Bitmap> bitmaps = Collections.synchronizedSet(new HashSet<>());

      @Override
      public void add(Bitmap var1) {
         if (!this.bitmaps.contains(var1)) {
            this.bitmaps.add(var1);
         } else {
            StringBuilder var2 = new StringBuilder();
            var2.append("Can't add already added bitmap: ");
            var2.append(var1);
            var2.append(" [");
            var2.append(var1.getWidth());
            var2.append("x");
            var2.append(var1.getHeight());
            var2.append("]");
            throw new IllegalStateException(var2.toString());
         }
      }

      @Override
      public void remove(Bitmap var1) {
         if (this.bitmaps.contains(var1)) {
            this.bitmaps.remove(var1);
         } else {
            throw new IllegalStateException("Cannot remove bitmap not in tracker");
         }
      }
   }
}
