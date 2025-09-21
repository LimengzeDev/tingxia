package com.alibaba.fastjson.asm;

public class Label {
   static final int FORWARD_REFERENCE_HANDLE_MASK = 268435455;
   static final int FORWARD_REFERENCE_TYPE_MASK = -268435456;
   static final int FORWARD_REFERENCE_TYPE_SHORT = 268435456;
   static final int FORWARD_REFERENCE_TYPE_WIDE = 536870912;
   int inputStackTop;
   Label next;
   int outputStackMax;
   int position;
   private int referenceCount;
   private int[] srcAndRefPositions;
   int status;
   Label successor;

   private void addReference(int var1, int var2, int var3) {
      if (this.srcAndRefPositions == null) {
         this.srcAndRefPositions = new int[6];
      }

      int var4 = this.referenceCount;
      int[] var6 = this.srcAndRefPositions;
      if (var4 >= var6.length) {
         int[] var7 = new int[var6.length + 6];
         System.arraycopy(var6, 0, var7, 0, var6.length);
         this.srcAndRefPositions = var7;
      }

      var6 = this.srcAndRefPositions;
      var4 = this.referenceCount;
      int var5 = var4 + 1;
      this.referenceCount = var5;
      var6[var4] = var1;
      this.referenceCount = var5 + 1;
      var6[var5] = var2 | var3;
   }

   void put(MethodWriter var1, ByteVector var2, int var3, boolean var4) {
      if ((this.status & 2) == 0) {
         if (var4) {
            this.addReference(var3, var2.length, 536870912);
            var2.putInt(-1);
         } else {
            this.addReference(var3, var2.length, 268435456);
            var2.putShort(-1);
         }
      } else if (var4) {
         var2.putInt(this.position - var3);
      } else {
         var2.putShort(this.position - var3);
      }
   }

   void resolve(MethodWriter var1, int var2, byte[] var3) {
      this.status |= 2;
      this.position = var2;
      int var4 = 0;

      while (var4 < this.referenceCount) {
         int[] var8 = this.srcAndRefPositions;
         int var5 = var4 + 1;
         var4 = var8[var4];
         int var7 = var8[var5];
         int var6 = 268435455 & var7;
         var4 = var2 - var4;
         if ((var7 & -268435456) == 268435456) {
            var3[var6] = (byte)(var4 >>> 8);
            var3[var6 + 1] = (byte)var4;
         } else {
            var7 = var6 + 1;
            var3[var6] = (byte)(var4 >>> 24);
            var6 = var7 + 1;
            var3[var7] = (byte)(var4 >>> 16);
            var3[var6] = (byte)(var4 >>> 8);
            var3[var6 + 1] = (byte)var4;
         }

         var4 = var5 + 1;
      }
   }
}
