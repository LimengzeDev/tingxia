package com.google.android.exoplayer2.mediacodec;

import java.util.NoSuchElementException;

final class IntArrayQueue {
   private static final int DEFAULT_INITIAL_CAPACITY = 16;
   private int[] data;
   private int headIndex = 0;
   private int size;
   private int tailIndex = -1;
   private int wrapAroundMask;

   public IntArrayQueue() {
      this.size = 0;
      int[] var1 = new int[16];
      this.data = var1;
      this.wrapAroundMask = var1.length - 1;
   }

   private void doubleArraySize() {
      int[] var3 = this.data;
      int var1 = var3.length << 1;
      if (var1 >= 0) {
         int[] var4 = new int[var1];
         int var2 = var3.length;
         var1 = this.headIndex;
         var2 -= var1;
         System.arraycopy(var3, var1, var4, 0, var2);
         System.arraycopy(this.data, 0, var4, var2, var1);
         this.headIndex = 0;
         this.tailIndex = this.size - 1;
         this.data = var4;
         this.wrapAroundMask = var4.length - 1;
      } else {
         throw new IllegalStateException();
      }
   }

   public void add(int var1) {
      if (this.size == this.data.length) {
         this.doubleArraySize();
      }

      int var2 = this.tailIndex + 1 & this.wrapAroundMask;
      this.tailIndex = var2;
      this.data[var2] = var1;
      this.size++;
   }

   public int capacity() {
      return this.data.length;
   }

   public void clear() {
      this.headIndex = 0;
      this.tailIndex = -1;
      this.size = 0;
   }

   public boolean isEmpty() {
      boolean var1;
      if (this.size == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public int remove() {
      int var3 = this.size;
      if (var3 != 0) {
         int[] var4 = this.data;
         int var1 = this.headIndex;
         int var2 = var4[var1];
         this.headIndex = var1 + 1 & this.wrapAroundMask;
         this.size = var3 - 1;
         return var2;
      } else {
         throw new NoSuchElementException();
      }
   }

   public int size() {
      return this.size;
   }
}
