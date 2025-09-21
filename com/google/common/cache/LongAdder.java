package com.google.common.cache;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.io.Serializable;

@ElementTypesAreNonnullByDefault
final class LongAdder extends Striped64 implements Serializable, LongAddable {
   private static final long serialVersionUID = 7249069246863182397L;

   public LongAdder() {
   }

   private void readObject(ObjectInputStream var1) throws IOException, ClassNotFoundException {
      var1.defaultReadObject();
      this.busy = 0;
      this.cells = null;
      this.base = var1.readLong();
   }

   private void writeObject(ObjectOutputStream var1) throws IOException {
      var1.defaultWriteObject();
      var1.writeLong(this.sum());
   }

   @Override
   public void add(long var1) {
      Striped64.Cell[] var9 = this.cells;
      if (var9 == null) {
         long var6 = this.base;
         if (this.casBase(var6, var6 + var1)) {
            return;
         }
      }

      int[] var8 = threadHashCode.get();
      boolean var5 = true;
      boolean var4 = var5;
      if (var8 != null) {
         var4 = var5;
         if (var9 != null) {
            int var3 = var9.length;
            var4 = var5;
            if (var3 >= 1) {
               Striped64.Cell var11 = var9[var3 - 1 & var8[0]];
               var4 = var5;
               if (var11 != null) {
                  long var10 = var11.value;
                  var4 = var11.cas(var10, var10 + var1);
                  if (var4) {
                     return;
                  }
               }
            }
         }
      }

      this.retryUpdate(var1, var8, var4);
   }

   public void decrement() {
      this.add(-1L);
   }

   @Override
   public double doubleValue() {
      return (double)this.sum();
   }

   @Override
   public float floatValue() {
      return (float)this.sum();
   }

   @Override
   final long fn(long var1, long var3) {
      return var1 + var3;
   }

   @Override
   public void increment() {
      this.add(1L);
   }

   @Override
   public int intValue() {
      return (int)this.sum();
   }

   @Override
   public long longValue() {
      return this.sum();
   }

   public void reset() {
      this.internalReset(0L);
   }

   @Override
   public long sum() {
      long var3 = this.base;
      Striped64.Cell[] var8 = this.cells;
      long var5 = var3;
      if (var8 != null) {
         int var2 = var8.length;
         int var1 = 0;

         while (true) {
            var5 = var3;
            if (var1 >= var2) {
               break;
            }

            Striped64.Cell var7 = var8[var1];
            var5 = var3;
            if (var7 != null) {
               var5 = var3 + var7.value;
            }

            var1++;
            var3 = var5;
         }
      }

      return var5;
   }

   public long sumThenReset() {
      long var3 = this.base;
      Striped64.Cell[] var8 = this.cells;
      this.base = 0L;
      long var5 = var3;
      if (var8 != null) {
         int var2 = var8.length;
         int var1 = 0;

         while (true) {
            var5 = var3;
            if (var1 >= var2) {
               break;
            }

            Striped64.Cell var7 = var8[var1];
            var5 = var3;
            if (var7 != null) {
               var5 = var3 + var7.value;
               var7.value = 0L;
            }

            var1++;
            var3 = var5;
         }
      }

      return var5;
   }

   @Override
   public String toString() {
      return Long.toString(this.sum());
   }
}
