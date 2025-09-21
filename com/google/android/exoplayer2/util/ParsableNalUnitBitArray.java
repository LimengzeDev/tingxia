package com.google.android.exoplayer2.util;

public final class ParsableNalUnitBitArray {
   private int bitOffset;
   private int byteLimit;
   private int byteOffset;
   private byte[] data;

   public ParsableNalUnitBitArray(byte[] var1, int var2, int var3) {
      this.reset(var1, var2, var3);
   }

   private void assertValidOffset() {
      boolean var3;
      label18: {
         int var1 = this.byteOffset;
         if (var1 >= 0) {
            int var2 = this.byteLimit;
            if (var1 < var2 || var1 == var2 && this.bitOffset == 0) {
               var3 = true;
               break label18;
            }
         }

         var3 = false;
      }

      Assertions.checkState(var3);
   }

   private int readExpGolombCodeNum() {
      int var2 = 0;
      int var1 = 0;

      while (!this.readBit()) {
         var1++;
      }

      if (var1 > 0) {
         var2 = this.readBits(var1);
      }

      return (1 << var1) - 1 + var2;
   }

   private boolean shouldSkipByte(int var1) {
      boolean var2 = true;
      if (2 <= var1 && var1 < this.byteLimit) {
         byte[] var3 = this.data;
         if (var3[var1] == 3 && var3[var1 - 2] == 0 && var3[var1 - 1] == 0) {
            return var2;
         }
      }

      return false;
   }

   public boolean canReadBits(int var1) {
      int var4 = this.byteOffset;
      int var2 = var1 / 8;
      int var3 = var4 + var2;
      int var5 = this.bitOffset + var1 - var2 * 8;
      var1 = var3;
      var2 = var5;
      if (var5 > 7) {
         var1 = var3 + 1;
         var2 = var5 - 8;
      }

      boolean var7 = true;
      var3 = var1;
      var1 = var4;

      while (true) {
         var4 = var1 + 1;
         if (var4 > var3 || var3 >= this.byteLimit) {
            var1 = this.byteLimit;
            boolean var6 = var7;
            if (var3 >= var1) {
               if (var3 == var1 && var2 == 0) {
                  var6 = var7;
               } else {
                  var6 = false;
               }
            }

            return var6;
         }

         var1 = var4;
         if (this.shouldSkipByte(var4)) {
            var3++;
            var1 = var4 + 2;
         }
      }
   }

   public boolean canReadExpGolombCodedNum() {
      int var3 = this.byteOffset;
      int var4 = this.bitOffset;
      boolean var6 = false;
      int var1 = 0;

      while (this.byteOffset < this.byteLimit && !this.readBit()) {
         var1++;
      }

      boolean var2;
      if (this.byteOffset == this.byteLimit) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.byteOffset = var3;
      this.bitOffset = var4;
      boolean var5 = var6;
      if (!var2) {
         var5 = var6;
         if (this.canReadBits(var1 * 2 + 1)) {
            var5 = true;
         }
      }

      return var5;
   }

   public boolean readBit() {
      boolean var1;
      if ((this.data[this.byteOffset] & 128 >> this.bitOffset) != 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.skipBit();
      return var1;
   }

   public int readBits(int var1) {
      this.bitOffset += var1;
      int var2 = 0;

      while (true) {
         int var6 = this.bitOffset;
         byte var3 = 2;
         if (var6 <= 8) {
            byte[] var10 = this.data;
            int var8 = this.byteOffset;
            byte var9 = var10[var8];
            if (var6 == 8) {
               this.bitOffset = 0;
               if (!this.shouldSkipByte(var8 + 1)) {
                  var3 = 1;
               }

               this.byteOffset = var8 + var3;
            }

            this.assertValidOffset();
            return -1 >>> 32 - var1 & (var2 | (var9 & 0xFF) >> 8 - var6);
         }

         int var5 = var6 - 8;
         this.bitOffset = var5;
         byte[] var7 = this.data;
         int var4 = this.byteOffset;
         var2 |= (var7[var4] & 255) << var5;
         if (!this.shouldSkipByte(var4 + 1)) {
            var3 = 1;
         }

         this.byteOffset = var4 + var3;
      }
   }

   public int readSignedExpGolombCodedInt() {
      int var2 = this.readExpGolombCodeNum();
      byte var1;
      if (var2 % 2 == 0) {
         var1 = -1;
      } else {
         var1 = 1;
      }

      return var1 * ((var2 + 1) / 2);
   }

   public int readUnsignedExpGolombCodedInt() {
      return this.readExpGolombCodeNum();
   }

   public void reset(byte[] var1, int var2, int var3) {
      this.data = var1;
      this.byteOffset = var2;
      this.byteLimit = var3;
      this.bitOffset = 0;
      this.assertValidOffset();
   }

   public void skipBit() {
      int var2 = this.bitOffset;
      byte var1 = 1;
      this.bitOffset = ++var2;
      if (var2 == 8) {
         this.bitOffset = 0;
         var2 = this.byteOffset;
         if (this.shouldSkipByte(var2 + 1)) {
            var1 = 2;
         }

         this.byteOffset = var2 + var1;
      }

      this.assertValidOffset();
   }

   public void skipBits(int var1) {
      int var2 = this.byteOffset;
      int var4 = var1 / 8;
      int var3 = var2 + var4;
      this.byteOffset = var3;
      var4 = this.bitOffset + (var1 - var4 * 8);
      this.bitOffset = var4;
      var1 = var2;
      if (var4 > 7) {
         this.byteOffset = var3 + 1;
         this.bitOffset = var4 - 8;
         var1 = var2;
      }

      while (true) {
         var2 = var1 + 1;
         if (var2 > this.byteOffset) {
            this.assertValidOffset();
            return;
         }

         var1 = var2;
         if (this.shouldSkipByte(var2)) {
            this.byteOffset++;
            var1 = var2 + 2;
         }
      }
   }
}
