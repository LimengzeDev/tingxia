package com.google.android.exoplayer2.extractor.ts;

import com.google.android.exoplayer2.util.Assertions;
import java.util.Arrays;

final class NalUnitTargetBuffer {
   private boolean isCompleted;
   private boolean isFilling;
   public byte[] nalData;
   public int nalLength;
   private final int targetType;

   public NalUnitTargetBuffer(int var1, int var2) {
      this.targetType = var1;
      byte[] var3 = new byte[var2 + 3];
      this.nalData = var3;
      var3[2] = 1;
   }

   public void appendToNalUnit(byte[] var1, int var2, int var3) {
      if (this.isFilling) {
         int var4 = var3 - var2;
         byte[] var6 = this.nalData;
         int var5 = var6.length;
         var3 = this.nalLength;
         if (var5 < var3 + var4) {
            this.nalData = Arrays.copyOf(var6, (var3 + var4) * 2);
         }

         System.arraycopy(var1, var2, this.nalData, this.nalLength, var4);
         this.nalLength += var4;
      }
   }

   public boolean endNalUnit(int var1) {
      if (!this.isFilling) {
         return false;
      } else {
         this.nalLength -= var1;
         this.isFilling = false;
         this.isCompleted = true;
         return true;
      }
   }

   public boolean isCompleted() {
      return this.isCompleted;
   }

   public void reset() {
      this.isFilling = false;
      this.isCompleted = false;
   }

   public void startNalUnit(int var1) {
      boolean var3 = this.isFilling;
      boolean var2 = true;
      Assertions.checkState(var3 ^ true);
      if (var1 != this.targetType) {
         var2 = false;
      }

      this.isFilling = var2;
      if (var2) {
         this.nalLength = 3;
         this.isCompleted = false;
      }
   }
}
