package com.google.android.exoplayer2.util;

import java.util.Arrays;

public final class TimedValueQueue<V> {
   private static final int INITIAL_BUFFER_SIZE = 10;
   private int first;
   private int size;
   private long[] timestamps;
   private V[] values;

   public TimedValueQueue() {
      this(10);
   }

   public TimedValueQueue(int var1) {
      this.timestamps = new long[var1];
      this.values = (V[])newArray(var1);
   }

   private void addUnchecked(long var1, V var3) {
      int var5 = this.first;
      int var4 = this.size;
      Object[] var6 = this.values;
      var5 = (var5 + var4) % var6.length;
      this.timestamps[var5] = var1;
      var6[var5] = var3;
      this.size = var4 + 1;
   }

   private void clearBufferOnTimeDiscontinuity(long var1) {
      int var4 = this.size;
      if (var4 > 0) {
         int var5 = this.first;
         int var3 = this.values.length;
         if (var1 <= this.timestamps[(var5 + var4 - 1) % var3]) {
            this.clear();
         }
      }
   }

   private void doubleCapacityIfFull() {
      int var1 = this.values.length;
      if (this.size >= var1) {
         int var2 = var1 * 2;
         long[] var3 = new long[var2];
         Object[] var4 = newArray(var2);
         var2 = this.first;
         var1 -= var2;
         System.arraycopy(this.timestamps, var2, var3, 0, var1);
         System.arraycopy(this.values, this.first, var4, 0, var1);
         var2 = this.first;
         if (var2 > 0) {
            System.arraycopy(this.timestamps, 0, var3, var1, var2);
            System.arraycopy(this.values, 0, var4, var1, this.first);
         }

         this.timestamps = var3;
         this.values = (V[])var4;
         this.first = 0;
      }
   }

   private static <V> V[] newArray(int var0) {
      return (V[])(new Object[var0]);
   }

   private V poll(long var1, boolean var3) {
      Object var8 = null;
      long var4 = Long.MAX_VALUE;

      while (this.size > 0) {
         long var6 = var1 - this.timestamps[this.first];
         if (var6 < 0L && (var3 || -var6 >= var4)) {
            break;
         }

         var8 = this.popFirst();
         var4 = var6;
      }

      return (V)var8;
   }

   private V popFirst() {
      boolean var2;
      if (this.size > 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      Object[] var3 = this.values;
      int var1 = this.first;
      Object var4 = var3[var1];
      var3[var1] = null;
      this.first = (var1 + 1) % var3.length;
      this.size--;
      return (V)var4;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void add(long var1, V var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.clearBufferOnTimeDiscontinuity(var1);
         this.doubleCapacityIfFull();
         this.addUnchecked(var1, (V)var3);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void clear() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.first = 0;
         this.size = 0;
         Arrays.fill(this.values, null);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public V poll(long var1) {
      synchronized (this){} // $VF: monitorenter 

      Object var3;
      try {
         var3 = this.poll(var1, false);
      } finally {
         // $VF: monitorexit
      }

      return (V)var3;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public V pollFirst() {
      synchronized (this){} // $VF: monitorenter 
      boolean var3 = false /* VF: Semaphore variable */;

      Object var1;
      label30: {
         try {
            var3 = true;
            if (this.size != 0) {
               var1 = this.popFirst();
               var3 = false;
               break label30;
            }

            var3 = false;
         } finally {
            if (var3) {
               // $VF: monitorexit
            }
         }

         var1 = null;
      }

      // $VF: monitorexit
      return (V)var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public V pollFloor(long var1) {
      synchronized (this){} // $VF: monitorenter 

      Object var3;
      try {
         var3 = this.poll(var1, true);
      } finally {
         // $VF: monitorexit
      }

      return (V)var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public int size() {
      synchronized (this){} // $VF: monitorenter 

      int var1;
      try {
         var1 = this.size;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }
}
