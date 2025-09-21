package io.objectbox.flatbuffers;

import java.util.Arrays;

public class ArrayReadWriteBuf implements ReadWriteBuf {
   private byte[] buffer;
   private int writePos;

   public ArrayReadWriteBuf() {
      this(10);
   }

   public ArrayReadWriteBuf(int var1) {
      this(new byte[var1]);
   }

   public ArrayReadWriteBuf(byte[] var1) {
      this.buffer = var1;
      this.writePos = 0;
   }

   public ArrayReadWriteBuf(byte[] var1, int var2) {
      this.buffer = var1;
      this.writePos = var2;
   }

   @Override
   public void clear() {
      this.writePos = 0;
   }

   @Override
   public byte[] data() {
      return this.buffer;
   }

   @Override
   public byte get(int var1) {
      return this.buffer[var1];
   }

   @Override
   public boolean getBoolean(int var1) {
      boolean var2;
      if (this.buffer[var1] != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public double getDouble(int var1) {
      return Double.longBitsToDouble(this.getLong(var1));
   }

   @Override
   public float getFloat(int var1) {
      return Float.intBitsToFloat(this.getInt(var1));
   }

   @Override
   public int getInt(int var1) {
      byte[] var5 = this.buffer;
      byte var3 = var5[var1 + 3];
      byte var2 = var5[var1 + 2];
      byte var4 = var5[var1 + 1];
      return var5[var1] & 0xFF | var3 << 24 | (var2 & 0xFF) << 16 | (var4 & 0xFF) << 8;
   }

   @Override
   public long getLong(int var1) {
      byte[] var13 = this.buffer;
      int var2 = var1 + 1;
      long var7 = (long)var13[var1];
      var1 = var2 + 1;
      long var3 = (long)var13[var2];
      var2 = var1 + 1;
      long var9 = (long)var13[var1];
      var1 = var2 + 1;
      long var5 = (long)var13[var2];
      var2 = var1 + 1;
      long var11 = (long)var13[var1];
      var1 = var2 + 1;
      return var7 & 255L
         | (var3 & 255L) << 8
         | (var9 & 255L) << 16
         | (var5 & 255L) << 24
         | (var11 & 255L) << 32
         | ((long)var13[var2] & 255L) << 40
         | (255L & (long)var13[var1]) << 48
         | (long)var13[var1 + 1] << 56;
   }

   @Override
   public short getShort(int var1) {
      byte[] var3 = this.buffer;
      byte var2 = var3[var1 + 1];
      return (short)(var3[var1] & 255 | var2 << 8);
   }

   @Override
   public String getString(int var1, int var2) {
      return Utf8Safe.decodeUtf8Array(this.buffer, var1, var2);
   }

   @Override
   public int limit() {
      return this.writePos;
   }

   @Override
   public void put(byte var1) {
      this.set(this.writePos, var1);
      this.writePos++;
   }

   @Override
   public void put(byte[] var1, int var2, int var3) {
      this.set(this.writePos, var1, var2, var3);
      this.writePos += var3;
   }

   @Override
   public void putBoolean(boolean var1) {
      this.setBoolean(this.writePos, var1);
      this.writePos++;
   }

   @Override
   public void putDouble(double var1) {
      this.setDouble(this.writePos, var1);
      this.writePos += 8;
   }

   @Override
   public void putFloat(float var1) {
      this.setFloat(this.writePos, var1);
      this.writePos += 4;
   }

   @Override
   public void putInt(int var1) {
      this.setInt(this.writePos, var1);
      this.writePos += 4;
   }

   @Override
   public void putLong(long var1) {
      this.setLong(this.writePos, var1);
      this.writePos += 8;
   }

   @Override
   public void putShort(short var1) {
      this.setShort(this.writePos, var1);
      this.writePos += 2;
   }

   @Override
   public boolean requestCapacity(int var1) {
      if (var1 >= 0) {
         byte[] var3 = this.buffer;
         if (var3.length >= var1) {
            return true;
         } else {
            int var2 = var3.length;
            var2 += var2 >> 1;
            if (var2 >= var1) {
               var1 = var2;
            }

            this.buffer = Arrays.copyOf(var3, var1);
            return true;
         }
      } else {
         throw new IllegalArgumentException("Capacity may not be negative (likely a previous int overflow)");
      }
   }

   @Override
   public void set(int var1, byte var2) {
      this.requestCapacity(var1 + 1);
      this.buffer[var1] = var2;
   }

   @Override
   public void set(int var1, byte[] var2, int var3, int var4) {
      this.requestCapacity(var4 - var3 + var1);
      System.arraycopy(var2, var3, this.buffer, var1, var4);
   }

   @Override
   public void setBoolean(int var1, boolean var2) {
      this.set(var1, var2);
   }

   @Override
   public void setDouble(int var1, double var2) {
      this.requestCapacity(var1 + 8);
      long var6 = Double.doubleToRawLongBits(var2);
      int var4 = (int)var6;
      byte[] var8 = this.buffer;
      int var5 = var1 + 1;
      var8[var1] = (byte)(var4 & 0xFF);
      var1 = var5 + 1;
      var8[var5] = (byte)(var4 >> 8 & 0xFF);
      var5 = var1 + 1;
      var8[var1] = (byte)(var4 >> 16 & 0xFF);
      var1 = var5 + 1;
      var8[var5] = (byte)(var4 >> 24 & 0xFF);
      var4 = (int)(var6 >> 32);
      var5 = var1 + 1;
      var8[var1] = (byte)(var4 & 0xFF);
      var1 = var5 + 1;
      var8[var5] = (byte)(var4 >> 8 & 0xFF);
      var8[var1] = (byte)(var4 >> 16 & 0xFF);
      var8[var1 + 1] = (byte)(var4 >> 24 & 0xFF);
   }

   @Override
   public void setFloat(int var1, float var2) {
      this.requestCapacity(var1 + 4);
      int var3 = Float.floatToRawIntBits(var2);
      byte[] var5 = this.buffer;
      int var4 = var1 + 1;
      var5[var1] = (byte)(var3 & 0xFF);
      var1 = var4 + 1;
      var5[var4] = (byte)(var3 >> 8 & 0xFF);
      var5[var1] = (byte)(var3 >> 16 & 0xFF);
      var5[var1 + 1] = (byte)(var3 >> 24 & 0xFF);
   }

   @Override
   public void setInt(int var1, int var2) {
      this.requestCapacity(var1 + 4);
      byte[] var4 = this.buffer;
      int var3 = var1 + 1;
      var4[var1] = (byte)(var2 & 0xFF);
      var1 = var3 + 1;
      var4[var3] = (byte)(var2 >> 8 & 0xFF);
      var4[var1] = (byte)(var2 >> 16 & 0xFF);
      var4[var1 + 1] = (byte)(var2 >> 24 & 0xFF);
   }

   @Override
   public void setLong(int var1, long var2) {
      this.requestCapacity(var1 + 8);
      int var4 = (int)var2;
      byte[] var6 = this.buffer;
      int var5 = var1 + 1;
      var6[var1] = (byte)(var4 & 0xFF);
      var1 = var5 + 1;
      var6[var5] = (byte)(var4 >> 8 & 0xFF);
      var5 = var1 + 1;
      var6[var1] = (byte)(var4 >> 16 & 0xFF);
      var1 = var5 + 1;
      var6[var5] = (byte)(var4 >> 24 & 0xFF);
      var5 = (int)(var2 >> 32);
      var4 = var1 + 1;
      var6[var1] = (byte)(var5 & 0xFF);
      var1 = var4 + 1;
      var6[var4] = (byte)(var5 >> 8 & 0xFF);
      var6[var1] = (byte)(var5 >> 16 & 0xFF);
      var6[var1 + 1] = (byte)(var5 >> 24 & 0xFF);
   }

   @Override
   public void setShort(int var1, short var2) {
      this.requestCapacity(var1 + 2);
      byte[] var3 = this.buffer;
      var3[var1] = (byte)(var2 & 255);
      var3[var1 + 1] = (byte)(var2 >> 8 & 0xFF);
   }

   @Override
   public int writePosition() {
      return this.writePos;
   }
}
