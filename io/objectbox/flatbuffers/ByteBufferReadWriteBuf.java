package io.objectbox.flatbuffers;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;

public class ByteBufferReadWriteBuf implements ReadWriteBuf {
   private final ByteBuffer buffer;

   public ByteBufferReadWriteBuf(ByteBuffer var1) {
      this.buffer = var1;
      var1.order(ByteOrder.LITTLE_ENDIAN);
   }

   @Override
   public void clear() {
      ((Buffer)this.buffer).clear();
   }

   @Override
   public byte[] data() {
      return this.buffer.array();
   }

   @Override
   public byte get(int var1) {
      return this.buffer.get(var1);
   }

   @Override
   public boolean getBoolean(int var1) {
      boolean var2;
      if (this.get(var1) != 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public double getDouble(int var1) {
      return this.buffer.getDouble(var1);
   }

   @Override
   public float getFloat(int var1) {
      return this.buffer.getFloat(var1);
   }

   @Override
   public int getInt(int var1) {
      return this.buffer.getInt(var1);
   }

   @Override
   public long getLong(int var1) {
      return this.buffer.getLong(var1);
   }

   @Override
   public short getShort(int var1) {
      return this.buffer.getShort(var1);
   }

   @Override
   public String getString(int var1, int var2) {
      return Utf8Safe.decodeUtf8Buffer(this.buffer, var1, var2);
   }

   @Override
   public int limit() {
      return this.buffer.limit();
   }

   @Override
   public void put(byte var1) {
      this.buffer.put(var1);
   }

   @Override
   public void put(byte[] var1, int var2, int var3) {
      this.buffer.put(var1, var2, var3);
   }

   @Override
   public void putBoolean(boolean var1) {
      this.buffer.put(var1);
   }

   @Override
   public void putDouble(double var1) {
      this.buffer.putDouble(var1);
   }

   @Override
   public void putFloat(float var1) {
      this.buffer.putFloat(var1);
   }

   @Override
   public void putInt(int var1) {
      this.buffer.putInt(var1);
   }

   @Override
   public void putLong(long var1) {
      this.buffer.putLong(var1);
   }

   @Override
   public void putShort(short var1) {
      this.buffer.putShort(var1);
   }

   @Override
   public boolean requestCapacity(int var1) {
      boolean var2;
      if (var1 <= this.buffer.limit()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @Override
   public void set(int var1, byte var2) {
      this.requestCapacity(var1 + 1);
      this.buffer.put(var1, var2);
   }

   @Override
   public void set(int var1, byte[] var2, int var3, int var4) {
      this.requestCapacity(var4 - var3 + var1);
      int var5 = this.buffer.position();
      ((Buffer)this.buffer).position(var1);
      this.buffer.put(var2, var3, var4);
      ((Buffer)this.buffer).position(var5);
   }

   @Override
   public void setBoolean(int var1, boolean var2) {
      this.set(var1, var2);
   }

   @Override
   public void setDouble(int var1, double var2) {
      this.requestCapacity(var1 + 8);
      this.buffer.putDouble(var1, var2);
   }

   @Override
   public void setFloat(int var1, float var2) {
      this.requestCapacity(var1 + 4);
      this.buffer.putFloat(var1, var2);
   }

   @Override
   public void setInt(int var1, int var2) {
      this.requestCapacity(var1 + 4);
      this.buffer.putInt(var1, var2);
   }

   @Override
   public void setLong(int var1, long var2) {
      this.requestCapacity(var1 + 8);
      this.buffer.putLong(var1, var2);
   }

   @Override
   public void setShort(int var1, short var2) {
      this.requestCapacity(var1 + 2);
      this.buffer.putShort(var1, var2);
   }

   @Override
   public int writePosition() {
      return this.buffer.position();
   }
}
