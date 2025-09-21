package com.alibaba.fastjson.asm;

public class ByteVector {
   public byte[] data;
   public int length;

   public ByteVector() {
      this.data = new byte[64];
   }

   public ByteVector(int var1) {
      this.data = new byte[var1];
   }

   private void enlarge(int var1) {
      byte[] var5 = this.data;
      int var2 = var5.length * 2;
      int var3 = this.length;
      var1 += var3;
      if (var2 > var1) {
         var1 = var2;
      }

      byte[] var4 = new byte[var1];
      System.arraycopy(var5, 0, var4, 0, var3);
      this.data = var4;
   }

   ByteVector put11(int var1, int var2) {
      int var3 = this.length;
      if (var3 + 2 > this.data.length) {
         this.enlarge(2);
      }

      byte[] var5 = this.data;
      int var4 = var3 + 1;
      var5[var3] = (byte)var1;
      var5[var4] = (byte)var2;
      this.length = var4 + 1;
      return this;
   }

   public ByteVector put12(int var1, int var2) {
      int var4 = this.length;
      if (var4 + 3 > this.data.length) {
         this.enlarge(3);
      }

      byte[] var5 = this.data;
      int var3 = var4 + 1;
      var5[var4] = (byte)var1;
      var1 = var3 + 1;
      var5[var3] = (byte)(var2 >>> 8);
      var5[var1] = (byte)var2;
      this.length = var1 + 1;
      return this;
   }

   public ByteVector putByte(int var1) {
      int var2 = this.length;
      int var3 = var2 + 1;
      if (var3 > this.data.length) {
         this.enlarge(1);
      }

      this.data[var2] = (byte)var1;
      this.length = var3;
      return this;
   }

   public ByteVector putByteArray(byte[] var1, int var2, int var3) {
      if (this.length + var3 > this.data.length) {
         this.enlarge(var3);
      }

      if (var1 != null) {
         System.arraycopy(var1, var2, this.data, this.length, var3);
      }

      this.length += var3;
      return this;
   }

   public ByteVector putInt(int var1) {
      int var3 = this.length;
      if (var3 + 4 > this.data.length) {
         this.enlarge(4);
      }

      byte[] var4 = this.data;
      int var2 = var3 + 1;
      var4[var3] = (byte)(var1 >>> 24);
      var3 = var2 + 1;
      var4[var2] = (byte)(var1 >>> 16);
      var2 = var3 + 1;
      var4[var3] = (byte)(var1 >>> 8);
      var4[var2] = (byte)var1;
      this.length = var2 + 1;
      return this;
   }

   public ByteVector putShort(int var1) {
      int var2 = this.length;
      if (var2 + 2 > this.data.length) {
         this.enlarge(2);
      }

      byte[] var4 = this.data;
      int var3 = var2 + 1;
      var4[var2] = (byte)(var1 >>> 8);
      var4[var3] = (byte)var1;
      this.length = var3 + 1;
      return this;
   }

   public ByteVector putUTF8(String var1) {
      int var4 = var1.length();
      int var3 = this.length;
      if (var3 + 2 + var4 > this.data.length) {
         this.enlarge(var4 + 2);
      }

      byte[] var6 = this.data;
      int var2 = var3 + 1;
      var6[var3] = (byte)(var4 >>> 8);
      var3 = var2 + 1;
      var6[var2] = (byte)var4;

      for (int var7 = 0; var7 < var4; var3++) {
         char var5 = var1.charAt(var7);
         if ((var5 < 1 || var5 > 127) && (var5 < 19968 || var5 > '\u9fff')) {
            throw new UnsupportedOperationException();
         }

         var6[var3] = (byte)var5;
         var7++;
      }

      this.length = var3;
      return this;
   }
}
