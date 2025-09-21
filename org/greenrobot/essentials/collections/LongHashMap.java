package org.greenrobot.essentials.collections;

import java.util.Arrays;

public class LongHashMap<T> {
   protected static final int DEFAULT_CAPACITY = 16;
   private int capacity;
   private volatile int size;
   private LongHashMap.Entry<T>[] table;
   private int threshold;

   public LongHashMap() {
      this(16);
   }

   public LongHashMap(int var1) {
      this.capacity = var1;
      this.threshold = var1 * 4 / 3;
      this.table = new LongHashMap.Entry[var1];
   }

   public static <T> LongHashMap<T> createSynchronized() {
      return new LongHashMap.Synchronized<>(16);
   }

   public static <T> LongHashMap<T> createSynchronized(int var0) {
      return new LongHashMap.Synchronized<>(var0);
   }

   public void clear() {
      this.size = 0;
      Arrays.fill(this.table, null);
   }

   public boolean containsKey(long var1) {
      int var5 = (int)(var1 >>> 32);
      int var3 = (int)var1;
      int var4 = this.capacity;

      for (LongHashMap.Entry var6 = this.table[((var3 ^ var5) & 2147483647) % var4]; var6 != null; var6 = var6.next) {
         if (var6.key == var1) {
            return true;
         }
      }

      return false;
   }

   public LongHashMap.Entry<T>[] entries() {
      LongHashMap.Entry[] var5 = new LongHashMap.Entry[this.size];
      LongHashMap.Entry[] var6 = this.table;
      int var3 = var6.length;
      int var1 = 0;

      for (int var2 = 0; var1 < var3; var1++) {
         for (LongHashMap.Entry var4 = var6[var1]; var4 != null; var2++) {
            var5[var2] = var4;
            var4 = var4.next;
         }
      }

      return var5;
   }

   public T get(long var1) {
      int var3 = (int)(var1 >>> 32);
      int var4 = (int)var1;
      int var5 = this.capacity;

      for (LongHashMap.Entry var6 = this.table[((var4 ^ var3) & 2147483647) % var5]; var6 != null; var6 = var6.next) {
         if (var6.key == var1) {
            return var6.value;
         }
      }

      return null;
   }

   public long[] keys() {
      long[] var6 = new long[this.size];
      LongHashMap.Entry[] var5 = this.table;
      int var3 = var5.length;
      int var1 = 0;

      for (int var2 = 0; var1 < var3; var1++) {
         for (LongHashMap.Entry var4 = var5[var1]; var4 != null; var2++) {
            var6[var2] = var4.key;
            var4 = var4.next;
         }
      }

      return var6;
   }

   public T put(long var1, T var3) {
      int var4 = (int)(var1 >>> 32);
      var4 = (((int)var1 ^ var4) & 2147483647) % this.capacity;
      LongHashMap.Entry var6 = this.table[var4];

      for (LongHashMap.Entry var5 = var6; var5 != null; var5 = var5.next) {
         if (var5.key == var1) {
            var6 = var5.value;
            var5.value = (T)var3;
            return (T)var6;
         }
      }

      this.table[var4] = new LongHashMap.Entry<>(var1, (T)var3, var6);
      this.size++;
      if (this.size > this.threshold) {
         this.setCapacity(this.capacity * 2);
      }

      return null;
   }

   public T remove(long var1) {
      int var3 = (int)(var1 >>> 32);
      var3 = (((int)var1 ^ var3) & 2147483647) % this.capacity;
      LongHashMap.Entry var4 = this.table[var3];
      LongHashMap.Entry var5 = null;

      while (var4 != null) {
         LongHashMap.Entry var6 = var4.next;
         if (var4.key == var1) {
            if (var5 == null) {
               this.table[var3] = var6;
            } else {
               var5.next = var6;
            }

            this.size--;
            return var4.value;
         }

         var5 = var4;
         var4 = var6;
      }

      return null;
   }

   public void reserveRoom(int var1) {
      this.setCapacity(var1 * 5 / 3);
   }

   public void setCapacity(int var1) {
      LongHashMap.Entry[] var10 = new LongHashMap.Entry[var1];

      for (LongHashMap.Entry var7 : this.table) {
         while (var7 != null) {
            long var5 = var7.key;
            int var4 = (((int)(var5 >>> 32) ^ (int)var5) & 2147483647) % var1;
            LongHashMap.Entry var8 = var7.next;
            var7.next = var10[var4];
            var10[var4] = var7;
            var7 = var8;
         }
      }

      this.table = var10;
      this.capacity = var1;
      this.threshold = var1 * 4 / 3;
   }

   public int size() {
      return this.size;
   }

   public static final class Entry<T> {
      public final long key;
      LongHashMap.Entry<T> next;
      public T value;

      Entry(long var1, T var3, LongHashMap.Entry<T> var4) {
         this.key = var1;
         this.value = (T)var3;
         this.next = var4;
      }
   }

   protected static class Synchronized<T> extends LongHashMap<T> {
      public Synchronized(int var1) {
         super(var1);
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void clear() {
         synchronized (this){} // $VF: monitorenter 

         try {
            super.clear();
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public boolean containsKey(long var1) {
         synchronized (this){} // $VF: monitorenter 

         boolean var3;
         try {
            var3 = super.containsKey(var1);
         } finally {
            // $VF: monitorexit
         }

         return var3;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public LongHashMap.Entry<T>[] entries() {
         synchronized (this){} // $VF: monitorenter 

         LongHashMap.Entry[] var1;
         try {
            var1 = super.entries();
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public T get(long var1) {
         synchronized (this){} // $VF: monitorenter 

         Object var3;
         try {
            var3 = super.get(var1);
         } finally {
            // $VF: monitorexit
         }

         return (T)var3;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public long[] keys() {
         synchronized (this){} // $VF: monitorenter 

         long[] var1;
         try {
            var1 = super.keys();
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public T put(long var1, T var3) {
         synchronized (this){} // $VF: monitorenter 

         try {
            var3 = super.put(var1, (T)var3);
         } finally {
            // $VF: monitorexit
         }

         return (T)var3;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public T remove(long var1) {
         synchronized (this){} // $VF: monitorenter 

         Object var3;
         try {
            var3 = super.remove(var1);
         } finally {
            // $VF: monitorexit
         }

         return (T)var3;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void reserveRoom(int var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            super.reserveRoom(var1);
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public void setCapacity(int var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            super.setCapacity(var1);
         } finally {
            // $VF: monitorexit
         }
      }
   }
}
