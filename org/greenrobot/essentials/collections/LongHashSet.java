package org.greenrobot.essentials.collections;

import java.util.Arrays;

public class LongHashSet {
   protected static final int DEFAULT_CAPACITY = 16;
   private int capacity;
   private volatile float loadFactor = 1.3F;
   private volatile int size;
   private LongHashSet.Entry[] table;
   private int threshold;

   public LongHashSet() {
      this(16);
   }

   public LongHashSet(int var1) {
      this.capacity = var1;
      this.threshold = (int)((float)var1 * this.loadFactor + 0.5F);
      this.table = new LongHashSet.Entry[var1];
   }

   public static LongHashSet createSynchronized() {
      return new LongHashSet.Synchronized(16);
   }

   public static LongHashSet createSynchronized(int var0) {
      return new LongHashSet.Synchronized(var0);
   }

   public boolean add(long var1) {
      int var3 = (int)(var1 >>> 32);
      var3 = (((int)var1 ^ var3) & 2147483647) % this.capacity;
      LongHashSet.Entry var5 = this.table[var3];

      for (LongHashSet.Entry var4 = var5; var4 != null; var4 = var4.next) {
         if (var4.key == var1) {
            return false;
         }
      }

      this.table[var3] = new LongHashSet.Entry(var1, var5);
      this.size++;
      if (this.size > this.threshold) {
         this.setCapacity(this.capacity * 2);
      }

      return true;
   }

   public void clear() {
      this.size = 0;
      Arrays.fill(this.table, null);
   }

   public boolean contains(long var1) {
      int var4 = (int)(var1 >>> 32);
      int var5 = (int)var1;
      int var3 = this.capacity;

      for (LongHashSet.Entry var6 = this.table[((var5 ^ var4) & 2147483647) % var3]; var6 != null; var6 = var6.next) {
         if (var6.key == var1) {
            return true;
         }
      }

      return false;
   }

   public long[] keys() {
      long[] var5 = new long[this.size];
      LongHashSet.Entry[] var6 = this.table;
      int var3 = var6.length;
      int var1 = 0;

      for (int var2 = 0; var1 < var3; var1++) {
         for (LongHashSet.Entry var4 = var6[var1]; var4 != null; var2++) {
            var5[var2] = var4.key;
            var4 = var4.next;
         }
      }

      return var5;
   }

   public boolean remove(long var1) {
      int var3 = (int)(var1 >>> 32);
      var3 = (((int)var1 ^ var3) & 2147483647) % this.capacity;
      LongHashSet.Entry var4 = this.table[var3];
      LongHashSet.Entry var5 = null;

      while (var4 != null) {
         LongHashSet.Entry var6 = var4.next;
         if (var4.key == var1) {
            if (var5 == null) {
               this.table[var3] = var6;
            } else {
               var5.next = var6;
            }

            this.size--;
            return true;
         }

         var5 = var4;
         var4 = var6;
      }

      return false;
   }

   public void reserveRoom(int var1) {
      this.setCapacity((int)((float)var1 * this.loadFactor * 1.3F + 0.5F));
   }

   public void setCapacity(int var1) {
      LongHashSet.Entry[] var10 = new LongHashSet.Entry[var1];

      for (LongHashSet.Entry var7 : this.table) {
         while (var7 != null) {
            long var5 = var7.key;
            int var4 = (((int)(var5 >>> 32) ^ (int)var5) & 2147483647) % var1;
            LongHashSet.Entry var8 = var7.next;
            var7.next = var10[var4];
            var10[var4] = var7;
            var7 = var8;
         }
      }

      this.table = var10;
      this.capacity = var1;
      this.threshold = (int)((float)var1 * this.loadFactor + 0.5F);
   }

   public void setLoadFactor(float var1) {
      this.loadFactor = var1;
   }

   public int size() {
      return this.size;
   }

   static final class Entry {
      final long key;
      LongHashSet.Entry next;

      Entry(long var1, LongHashSet.Entry var3) {
         this.key = var1;
         this.next = var3;
      }
   }

   protected static class Synchronized extends LongHashSet {
      public Synchronized(int var1) {
         super(var1);
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      @Override
      public boolean add(long var1) {
         synchronized (this){} // $VF: monitorenter 

         boolean var3;
         try {
            var3 = super.add(var1);
         } finally {
            // $VF: monitorexit
         }

         return var3;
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
      public boolean contains(long var1) {
         synchronized (this){} // $VF: monitorenter 

         boolean var3;
         try {
            var3 = super.contains(var1);
         } finally {
            // $VF: monitorexit
         }

         return var3;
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
      public boolean remove(long var1) {
         synchronized (this){} // $VF: monitorenter 

         boolean var3;
         try {
            var3 = super.remove(var1);
         } finally {
            // $VF: monitorexit
         }

         return var3;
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
