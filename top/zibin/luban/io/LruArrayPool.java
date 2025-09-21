package top.zibin.luban.io;

import android.util.Log;
import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

public final class LruArrayPool implements ArrayPool {
   public static final int DEFAULT_SIZE = 4194304;
   static final int MAX_OVER_SIZE_MULTIPLE = 8;
   private static final int SINGLE_ARRAY_MAX_SIZE_DIVISOR = 2;
   private final Map<Class<?>, ArrayAdapterInterface<?>> adapters;
   private int currentSize;
   private final GroupedLinkedMap<LruArrayPool.Key, Object> groupedMap = new GroupedLinkedMap<>();
   private final LruArrayPool.KeyPool keyPool = new LruArrayPool.KeyPool();
   private final int maxSize;
   private final Map<Class<?>, NavigableMap<Integer, Integer>> sortedSizes = new HashMap<>();

   public LruArrayPool() {
      this.adapters = new HashMap<>();
      this.maxSize = 4194304;
   }

   public LruArrayPool(int var1) {
      this.adapters = new HashMap<>();
      this.maxSize = var1;
   }

   private void decrementArrayOfSize(int var1, Class<?> var2) {
      NavigableMap var4 = this.getSizesForAdapter(var2);
      Integer var3 = (Integer)var4.get(Integer.valueOf(var1));
      if (var3 != null) {
         if (var3 == 1) {
            var4.remove(Integer.valueOf(var1));
         } else {
            var4.put(Integer.valueOf(var1), Integer.valueOf(var3 - 1));
         }
      } else {
         StringBuilder var5 = new StringBuilder();
         var5.append("Tried to decrement empty size, size: ");
         var5.append(var1);
         var5.append(", this: ");
         var5.append(this);
         throw new NullPointerException(var5.toString());
      }
   }

   private void evict() {
      this.evictToSize(this.maxSize);
   }

   private void evictToSize(int var1) {
      while (this.currentSize > var1) {
         Object var3 = this.groupedMap.removeLast();
         ArrayAdapterInterface var4 = this.getAdapterFromObject(var3);
         this.currentSize = this.currentSize - var4.getArrayLength(var3) * var4.getElementSizeInBytes();
         this.decrementArrayOfSize(var4.getArrayLength(var3), var3.getClass());
         if (Log.isLoggable(var4.getTag(), 2)) {
            String var2 = var4.getTag();
            StringBuilder var5 = new StringBuilder();
            var5.append("evicted: ");
            var5.append(var4.getArrayLength(var3));
            Log.v(var2, var5.toString());
         }
      }
   }

   private <T> ArrayAdapterInterface<T> getAdapterFromObject(T var1) {
      return this.getAdapterFromType((Class<T>)var1.getClass());
   }

   private <T> ArrayAdapterInterface<T> getAdapterFromType(Class<T> var1) {
      ArrayAdapterInterface var3 = this.adapters.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         if (var1.equals(int[].class)) {
            var2 = new IntegerArrayAdapter();
         } else {
            if (!var1.equals(byte[].class)) {
               StringBuilder var4 = new StringBuilder();
               var4.append("No array pool found for: ");
               var4.append(var1.getSimpleName());
               throw new IllegalArgumentException(var4.toString());
            }

            var2 = new ByteArrayAdapter();
         }

         this.adapters.put(var1, (ArrayAdapterInterface<?>)var2);
      }

      return (ArrayAdapterInterface<T>)var2;
   }

   private <T> T getArrayForKey(LruArrayPool.Key var1) {
      return (T)this.groupedMap.get(var1);
   }

   private <T> T getForKey(LruArrayPool.Key var1, Class<T> var2) {
      ArrayAdapterInterface var4 = this.getAdapterFromType(var2);
      Object var3 = this.getArrayForKey(var1);
      if (var3 != null) {
         this.currentSize = this.currentSize - var4.getArrayLength(var3) * var4.getElementSizeInBytes();
         this.decrementArrayOfSize(var4.getArrayLength(var3), var2);
      }

      StringBuilder var5 = (StringBuilder)var3;
      if (var3 == null) {
         if (Log.isLoggable(var4.getTag(), 2)) {
            var3 = var4.getTag();
            var5 = new StringBuilder();
            var5.append("Allocated ");
            var5.append(var1.size);
            var5.append(" bytes");
            Log.v((String)var3, var5.toString());
         }

         var5 = (StringBuilder)var4.newArray(var1.size);
      }

      return (T)var5;
   }

   private NavigableMap<Integer, Integer> getSizesForAdapter(Class<?> var1) {
      NavigableMap var3 = this.sortedSizes.get(var1);
      Object var2 = var3;
      if (var3 == null) {
         var2 = new TreeMap();
         this.sortedSizes.put(var1, (NavigableMap<Integer, Integer>)var2);
      }

      return (NavigableMap<Integer, Integer>)var2;
   }

   private boolean isNoMoreThanHalfFull() {
      int var1 = this.currentSize;
      boolean var2;
      if (var1 != 0 && this.maxSize / var1 < 2) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private boolean isSmallEnoughForReuse(int var1) {
      boolean var2;
      if (var1 <= this.maxSize / 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean mayFillRequest(int var1, Integer var2) {
      boolean var3;
      if (var2 == null || !this.isNoMoreThanHalfFull() && var2 > var1 * 8) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void clearMemory() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.evictToSize(0);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> T get(int var1, Class<T> var2) {
      synchronized (this){} // $VF: monitorenter 

      label96: {
         Throwable var10000;
         label100: {
            LruArrayPool.Key var18;
            label93: {
               try {
                  Integer var3 = this.getSizesForAdapter(var2).ceilingKey(var1);
                  if (this.mayFillRequest(var1, var3)) {
                     var18 = this.keyPool.get(var3, var2);
                     break label93;
                  }
               } catch (Throwable var15) {
                  var10000 = var15;
                  boolean var10001 = false;
                  break label100;
               }

               try {
                  var18 = this.keyPool.get(var1, var2);
               } catch (Throwable var14) {
                  var10000 = var14;
                  boolean var19 = false;
                  break label100;
               }
            }

            label84:
            try {
               var17 = this.getForKey(var18, var2);
               break label96;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var20 = false;
               break label84;
            }
         }

         Throwable var16 = var10000;
         // $VF: monitorexit
         throw var16;
      }

      // $VF: monitorexit
      return (T)var17;
   }

   int getCurrentSize() {
      Iterator var3 = this.sortedSizes.keySet().iterator();
      int var1 = 0;

      while (var3.hasNext()) {
         Class var6 = (Class)var3.next();
         Iterator var4 = this.sortedSizes.get(var6).keySet().iterator();
         int var2 = var1;

         while (true) {
            var1 = var2;
            if (!var4.hasNext()) {
               break;
            }

            Integer var5 = (Integer)var4.next();
            ArrayAdapterInterface var7 = this.getAdapterFromType(var6);
            var2 += var5 * this.sortedSizes.get(var6).get(var5) * var7.getElementSizeInBytes();
         }
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public <T> void put(T var1) {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label135: {
         int var2;
         int var3;
         boolean var5;
         Class var7;
         try {
            var7 = var1.getClass();
            ArrayAdapterInterface var6 = this.getAdapterFromType(var7);
            var2 = var6.getArrayLength(var1);
            var3 = var6.getElementSizeInBytes() * var2;
            var5 = this.isSmallEnoughForReuse(var3);
         } catch (Throwable var27) {
            var10000 = var27;
            boolean var10001 = false;
            break label135;
         }

         if (!var5) {
            // $VF: monitorexit
            return;
         }

         int var4;
         try {
            LruArrayPool.Key var31 = this.keyPool.get(var2, var7);
            this.groupedMap.put(var31, var1);
            var1 = this.getSizesForAdapter(var7);
            var32 = (Integer)var1.get(Integer.valueOf(var31.size));
            var4 = var31.size;
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var33 = false;
            break label135;
         }

         var2 = 1;
         if (var32 != null) {
            try {
               var2 = 1 + var32;
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var34 = false;
               break label135;
            }
         }

         try {
            var1.put(Integer.valueOf(var4), Integer.valueOf(var2));
            this.currentSize += var3;
            this.evict();
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var35 = false;
            break label135;
         }

         // $VF: monitorexit
         return;
      }

      Throwable var29 = var10000;
      // $VF: monitorexit
      throw var29;
   }

   @Deprecated
   @Override
   public <T> void put(T var1, Class<T> var2) {
      this.put(var1);
   }

   private static final class Key implements PoolAble {
      private Class<?> arrayClass;
      private final LruArrayPool.KeyPool pool;
      int size;

      Key(LruArrayPool.KeyPool var1) {
         this.pool = var1;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var4 = var1 instanceof LruArrayPool.Key;
         boolean var3 = false;
         boolean var2 = var3;
         if (var4) {
            var1 = var1;
            var2 = var3;
            if (this.size == var1.size) {
               var2 = var3;
               if (this.arrayClass == var1.arrayClass) {
                  var2 = true;
               }
            }
         }

         return var2;
      }

      @Override
      public int hashCode() {
         int var2 = this.size;
         Class var3 = this.arrayClass;
         int var1;
         if (var3 != null) {
            var1 = var3.hashCode();
         } else {
            var1 = 0;
         }

         return var2 * 31 + var1;
      }

      void init(int var1, Class<?> var2) {
         this.size = var1;
         this.arrayClass = var2;
      }

      @Override
      public void offer() {
         this.pool.offer(this);
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("Key{size=");
         var1.append(this.size);
         var1.append("array=");
         var1.append(this.arrayClass);
         var1.append('}');
         return var1.toString();
      }
   }

   private static final class KeyPool extends BaseKeyPool<LruArrayPool.Key> {
      KeyPool() {
      }

      protected LruArrayPool.Key create() {
         return new LruArrayPool.Key(this);
      }

      LruArrayPool.Key get(int var1, Class<?> var2) {
         LruArrayPool.Key var3 = this.get();
         var3.init(var1, var2);
         return var3;
      }
   }
}
