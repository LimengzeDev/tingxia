package com.bumptech.glide.util;

import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;

public class LruCache<T, Y> {
   private final Map<T, LruCache.Entry<Y>> cache = new LinkedHashMap<>(100, 0.75F, true);
   private long currentSize;
   private final long initialMaxSize;
   private long maxSize;

   public LruCache(long var1) {
      this.initialMaxSize = var1;
      this.maxSize = var1;
   }

   private void evict() {
      this.trimToSize(this.maxSize);
   }

   public void clearMemory() {
      this.trimToSize(0L);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean contains(T var1) {
      synchronized (this){} // $VF: monitorenter 

      boolean var2;
      try {
         var2 = this.cache.containsKey(var1);
      } finally {
         // $VF: monitorexit
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Y get(T var1) {
      synchronized (this){} // $VF: monitorenter 

      label57: {
         Throwable var10000;
         label61: {
            try {
               var1 = this.cache.get(var1);
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label61;
            }

            if (var1 == null) {
               var1 = null;
               break label57;
            }

            label51:
            try {
               var1 = var1.value;
               break label57;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var11 = false;
               break label51;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
      return (Y)var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected int getCount() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.cache.size();
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getCurrentSize() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.currentSize;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public long getMaxSize() {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         var1 = this.maxSize;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   protected int getSize(Y var1) {
      return 1;
   }

   protected void onItemEvicted(T var1, Y var2) {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Y put(T var1, Y var2) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label548: {
         int var3;
         try {
            var3 = this.getSize((Y)var2);
         } catch (Throwable var120) {
            var10000 = var120;
            boolean var10001 = false;
            break label548;
         }

         long var4 = (long)var3;

         long var6;
         try {
            var6 = this.maxSize;
         } catch (Throwable var119) {
            var10000 = var119;
            boolean var124 = false;
            break label548;
         }

         Object var9 = null;
         label537:
         if (var4 >= var6) {
            try {
               this.onItemEvicted((T)var1, (Y)var2);
            } catch (Throwable var111) {
               var10000 = var111;
               boolean var125 = false;
               break label537;
            }

            // $VF: monitorexit
            return null;
         } else {
            label549: {
               if (var2 != null) {
                  try {
                     this.currentSize += var4;
                  } catch (Throwable var118) {
                     var10000 = var118;
                     boolean var126 = false;
                     break label549;
                  }
               }

               Map var10;
               try {
                  var10 = this.cache;
               } catch (Throwable var117) {
                  var10000 = var117;
                  boolean var127 = false;
                  break label549;
               }

               LruCache.Entry var8;
               if (var2 == null) {
                  var8 = null;
               } else {
                  try {
                     var8 = new LruCache.Entry<>(var2, var3);
                  } catch (Throwable var116) {
                     var10000 = var116;
                     boolean var128 = false;
                     break label549;
                  }
               }

               try {
                  var8 = var10.put(var1, var8);
               } catch (Throwable var115) {
                  var10000 = var115;
                  boolean var129 = false;
                  break label549;
               }

               if (var8 != null) {
                  try {
                     this.currentSize = this.currentSize - (long)var8.size;
                     if (!var8.value.equals(var2)) {
                        this.onItemEvicted((T)var1, var8.value);
                     }
                  } catch (Throwable var114) {
                     var10000 = var114;
                     boolean var130 = false;
                     break label549;
                  }
               }

               try {
                  this.evict();
               } catch (Throwable var113) {
                  var10000 = var113;
                  boolean var131 = false;
                  break label549;
               }

               var1 = var9;
               if (var8 != null) {
                  try {
                     var1 = var8.value;
                  } catch (Throwable var112) {
                     var10000 = var112;
                     boolean var132 = false;
                     break label549;
                  }
               }

               // $VF: monitorexit
               return (Y)var1;
            }
         }
      }

      var1 = var10000;
      // $VF: monitorexit
      throw var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public Y remove(T var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label60: {
         try {
            var1 = this.cache.remove(var1);
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label60;
         }

         if (var1 == null) {
            // $VF: monitorexit
            return null;
         }

         try {
            this.currentSize = this.currentSize - (long)var1.size;
            var1 = var1.value;
         } catch (Throwable var6) {
            var10000 = var6;
            boolean var11 = false;
            break label60;
         }

         // $VF: monitorexit
         return (Y)var1;
      }

      var1 = var10000;
      // $VF: monitorexit
      throw var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setSizeMultiplier(float var1) {
      Throwable var10000;
      synchronized (this){} // $VF: monitorenter 
      label40:
      if (!(var1 < 0.0F)) {
         try {
            this.maxSize = (long)Math.round((float)this.initialMaxSize * var1);
            this.evict();
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label40;
         }

         // $VF: monitorexit
         return;
      } else {
         label39:
         try {
            IllegalArgumentException var9 = new IllegalArgumentException("Multiplier must be >= 0");
            throw var9;
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10 = false;
            break label39;
         }
      }

      Throwable var2 = var10000;
      // $VF: monitorexit
      throw var2;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void trimToSize(long var1) {
      synchronized (this){} // $VF: monitorenter 

      while (true) {
         boolean var7 = false /* VF: Semaphore variable */;

         try {
            var7 = true;
            if (this.currentSize <= var1) {
               var7 = false;
               break;
            }

            Iterator var4 = this.cache.entrySet().iterator();
            Map.Entry var5 = (Map.Entry)var4.next();
            LruCache.Entry var3 = (LruCache.Entry)var5.getValue();
            this.currentSize = this.currentSize - (long)var3.size;
            Object var9 = var5.getKey();
            var4.remove();
            this.onItemEvicted((T)var9, var3.value);
            var7 = false;
         } finally {
            if (var7) {
               // $VF: monitorexit
            }
         }
      }

      // $VF: monitorexit
   }

   static final class Entry<Y> {
      final int size;
      final Y value;

      Entry(Y var1, int var2) {
         this.value = (Y)var1;
         this.size = var2;
      }
   }
}
