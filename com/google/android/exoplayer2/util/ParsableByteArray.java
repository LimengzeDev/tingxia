package com.google.android.exoplayer2.util;

import com.google.common.base.Charsets;
import java.nio.ByteBuffer;
import java.nio.charset.Charset;
import java.util.Arrays;

public final class ParsableByteArray {
   private byte[] data;
   private int limit;
   private int position;

   public ParsableByteArray() {
      this.data = Util.EMPTY_BYTE_ARRAY;
   }

   public ParsableByteArray(int var1) {
      this.data = new byte[var1];
      this.limit = var1;
   }

   public ParsableByteArray(byte[] var1) {
      this.data = var1;
      this.limit = var1.length;
   }

   public ParsableByteArray(byte[] var1, int var2) {
      this.data = var1;
      this.limit = var2;
   }

   public int bytesLeft() {
      return this.limit - this.position;
   }

   public int capacity() {
      return this.data.length;
   }

   public void ensureCapacity(int var1) {
      if (var1 > this.capacity()) {
         this.data = Arrays.copyOf(this.data, var1);
      }
   }

   public byte[] getData() {
      return this.data;
   }

   public int getPosition() {
      return this.position;
   }

   public int limit() {
      return this.limit;
   }

   public char peekChar() {
      byte[] var3 = this.data;
      int var2 = this.position;
      byte var1 = var3[var2];
      return (char)(var3[var2 + 1] & 255 | (var1 & 255) << 8);
   }

   public int peekUnsignedByte() {
      return this.data[this.position] & 0xFF;
   }

   public void readBytes(ParsableBitArray var1, int var2) {
      this.readBytes(var1.data, 0, var2);
      var1.setPosition(0);
   }

   public void readBytes(ByteBuffer var1, int var2) {
      var1.put(this.data, this.position, var2);
      this.position += var2;
   }

   public void readBytes(byte[] var1, int var2, int var3) {
      System.arraycopy(this.data, this.position, var1, var2, var3);
      this.position += var3;
   }

   public String readDelimiterTerminatedString(char var1) {
      if (this.bytesLeft() == 0) {
         return null;
      } else {
         int var2 = this.position;

         while (var2 < this.limit && this.data[var2] != var1) {
            var2++;
         }

         byte[] var3 = this.data;
         var1 = this.position;
         String var5 = Util.fromUtf8Bytes(var3, var1, var2 - var1);
         this.position = var2;
         if (var2 < this.limit) {
            this.position = var2 + 1;
         }

         return var5;
      }
   }

   public double readDouble() {
      return Double.longBitsToDouble(this.readLong());
   }

   public float readFloat() {
      return Float.intBitsToFloat(this.readInt());
   }

   public int readInt() {
      byte[] var5 = this.data;
      int var1 = this.position;
      int var3 = var1 + 1;
      this.position = var3;
      byte var6 = var5[var1];
      int var2 = var3 + 1;
      this.position = var2;
      byte var4 = var5[var3];
      var3 = var2 + 1;
      this.position = var3;
      byte var7 = var5[var2];
      this.position = var3 + 1;
      return var5[var3] & 0xFF | (var6 & 0xFF) << 24 | (var4 & 0xFF) << 16 | (var7 & 0xFF) << 8;
   }

   public int readInt24() {
      byte[] var4 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      byte var3 = var4[var2];
      var2 = var1 + 1;
      this.position = var2;
      byte var5 = var4[var1];
      this.position = var2 + 1;
      return var4[var2] & 0xFF | (var3 & 0xFF) << 24 >> 8 | (var5 & 0xFF) << 8;
   }

   public String readLine() {
      if (this.bytesLeft() == 0) {
         return null;
      } else {
         int var1 = this.position;

         while (var1 < this.limit && !Util.isLinebreak(this.data[var1])) {
            var1++;
         }

         int var2 = this.position;
         if (var1 - var2 >= 3) {
            byte[] var3 = this.data;
            if (var3[var2] == -17 && var3[var2 + 1] == -69 && var3[var2 + 2] == -65) {
               this.position = var2 + 3;
            }
         }

         byte[] var9 = this.data;
         var2 = this.position;
         String var4 = Util.fromUtf8Bytes(var9, var2, var1 - var2);
         this.position = var1;
         var2 = this.limit;
         if (var1 == var2) {
            return var4;
         } else {
            var9 = this.data;
            if (var9[var1] == 13) {
               this.position = ++var1;
               if (var1 == var2) {
                  return var4;
               }
            }

            var1 = this.position;
            if (var9[var1] == 10) {
               this.position = var1 + 1;
            }

            return var4;
         }
      }
   }

   public int readLittleEndianInt() {
      byte[] var5 = this.data;
      int var1 = this.position;
      int var2 = var1 + 1;
      this.position = var2;
      byte var6 = var5[var1];
      int var4 = var2 + 1;
      this.position = var4;
      byte var3 = var5[var2];
      var2 = var4 + 1;
      this.position = var2;
      byte var8 = var5[var4];
      this.position = var2 + 1;
      return (var5[var2] & 0xFF) << 24 | var6 & 0xFF | (var3 & 0xFF) << 8 | (var8 & 0xFF) << 16;
   }

   public int readLittleEndianInt24() {
      byte[] var4 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      byte var3 = var4[var2];
      var2 = var1 + 1;
      this.position = var2;
      byte var5 = var4[var1];
      this.position = var2 + 1;
      return (var4[var2] & 0xFF) << 16 | var3 & 0xFF | (var5 & 0xFF) << 8;
   }

   public long readLittleEndianLong() {
      byte[] var18 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      long var16 = (long)var18[var2];
      var2 = var1 + 1;
      this.position = var2;
      long var14 = (long)var18[var1];
      var1 = var2 + 1;
      this.position = var1;
      long var10 = (long)var18[var2];
      var2 = var1 + 1;
      this.position = var2;
      long var4 = (long)var18[var1];
      int var3 = var2 + 1;
      this.position = var3;
      long var8 = (long)var18[var2];
      var1 = var3 + 1;
      this.position = var1;
      long var6 = (long)var18[var3];
      var2 = var1 + 1;
      this.position = var2;
      long var12 = (long)var18[var1];
      this.position = var2 + 1;
      return var16 & 255L
         | (var14 & 255L) << 8
         | (var10 & 255L) << 16
         | (var4 & 255L) << 24
         | (var8 & 255L) << 32
         | (var6 & 255L) << 40
         | (var12 & 255L) << 48
         | ((long)var18[var2] & 255L) << 56;
   }

   public short readLittleEndianShort() {
      byte[] var3 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      byte var4 = var3[var2];
      this.position = var1 + 1;
      return (short)((var3[var1] & 255) << 8 | var4 & 255);
   }

   public long readLittleEndianUnsignedInt() {
      byte[] var9 = this.data;
      int var1 = this.position;
      int var2 = var1 + 1;
      this.position = var2;
      long var3 = (long)var9[var1];
      var1 = var2 + 1;
      this.position = var1;
      long var7 = (long)var9[var2];
      var2 = var1 + 1;
      this.position = var2;
      long var5 = (long)var9[var1];
      this.position = var2 + 1;
      return var3 & 255L | (var7 & 255L) << 8 | (var5 & 255L) << 16 | ((long)var9[var2] & 255L) << 24;
   }

   public int readLittleEndianUnsignedInt24() {
      byte[] var4 = this.data;
      int var1 = this.position;
      int var3 = var1 + 1;
      this.position = var3;
      byte var2 = var4[var1];
      var1 = var3 + 1;
      this.position = var1;
      byte var6 = var4[var3];
      this.position = var1 + 1;
      return (var4[var1] & 0xFF) << 16 | var2 & 0xFF | (var6 & 0xFF) << 8;
   }

   public int readLittleEndianUnsignedIntToInt() {
      int var1 = this.readLittleEndianInt();
      if (var1 >= 0) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder(29);
         var2.append("Top bit not zero: ");
         var2.append(var1);
         throw new IllegalStateException(var2.toString());
      }
   }

   public int readLittleEndianUnsignedShort() {
      byte[] var3 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      byte var4 = var3[var2];
      this.position = var1 + 1;
      return (var3[var1] & 0xFF) << 8 | var4 & 0xFF;
   }

   public long readLong() {
      byte[] var18 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      long var6 = (long)var18[var2];
      var2 = var1 + 1;
      this.position = var2;
      long var12 = (long)var18[var1];
      var1 = var2 + 1;
      this.position = var1;
      long var10 = (long)var18[var2];
      var2 = var1 + 1;
      this.position = var2;
      long var16 = (long)var18[var1];
      int var3 = var2 + 1;
      this.position = var3;
      long var4 = (long)var18[var2];
      var1 = var3 + 1;
      this.position = var1;
      long var14 = (long)var18[var3];
      var2 = var1 + 1;
      this.position = var2;
      long var8 = (long)var18[var1];
      this.position = var2 + 1;
      return (var6 & 255L) << 56
         | (var12 & 255L) << 48
         | (var10 & 255L) << 40
         | (var16 & 255L) << 32
         | (var4 & 255L) << 24
         | (var14 & 255L) << 16
         | (var8 & 255L) << 8
         | (long)var18[var2] & 255L;
   }

   public String readNullTerminatedString() {
      return this.readDelimiterTerminatedString('\u0000');
   }

   public String readNullTerminatedString(int var1) {
      if (var1 == 0) {
         return "";
      } else {
         int var3 = this.position;
         int var2 = var3 + var1 - 1;
         if (var2 < this.limit && this.data[var2] == 0) {
            var2 = var1 - 1;
         } else {
            var2 = var1;
         }

         String var4 = Util.fromUtf8Bytes(this.data, var3, var2);
         this.position += var1;
         return var4;
      }
   }

   public short readShort() {
      byte[] var3 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      byte var4 = var3[var2];
      this.position = var1 + 1;
      return (short)(var3[var1] & 255 | (var4 & 255) << 8);
   }

   public String readString(int var1) {
      return this.readString(var1, Charsets.UTF_8);
   }

   public String readString(int var1, Charset var2) {
      String var3 = new String(this.data, this.position, var1, var2);
      this.position += var1;
      return var3;
   }

   public int readSynchSafeInt() {
      return this.readUnsignedByte() << 21 | this.readUnsignedByte() << 14 | this.readUnsignedByte() << 7 | this.readUnsignedByte();
   }

   public int readUnsignedByte() {
      byte[] var2 = this.data;
      int var1 = this.position++;
      return var2[var1] & 0xFF;
   }

   public int readUnsignedFixedPoint1616() {
      byte[] var4 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      byte var6 = var4[var2];
      int var3 = var1 + 1;
      this.position = var3;
      byte var5 = var4[var1];
      this.position = var3 + 2;
      return var5 & 0xFF | (var6 & 0xFF) << 8;
   }

   public long readUnsignedInt() {
      byte[] var9 = this.data;
      int var1 = this.position;
      int var2 = var1 + 1;
      this.position = var2;
      long var3 = (long)var9[var1];
      var1 = var2 + 1;
      this.position = var1;
      long var7 = (long)var9[var2];
      var2 = var1 + 1;
      this.position = var2;
      long var5 = (long)var9[var1];
      this.position = var2 + 1;
      return (var3 & 255L) << 24 | (var7 & 255L) << 16 | (var5 & 255L) << 8 | (long)var9[var2] & 255L;
   }

   public int readUnsignedInt24() {
      byte[] var4 = this.data;
      int var1 = this.position;
      int var3 = var1 + 1;
      this.position = var3;
      byte var5 = var4[var1];
      int var2 = var3 + 1;
      this.position = var2;
      byte var6 = var4[var3];
      this.position = var2 + 1;
      return var4[var2] & 0xFF | (var5 & 0xFF) << 16 | (var6 & 0xFF) << 8;
   }

   public int readUnsignedIntToInt() {
      int var1 = this.readInt();
      if (var1 >= 0) {
         return var1;
      } else {
         StringBuilder var2 = new StringBuilder(29);
         var2.append("Top bit not zero: ");
         var2.append(var1);
         throw new IllegalStateException(var2.toString());
      }
   }

   public long readUnsignedLongToLong() {
      long var1 = this.readLong();
      if (var1 >= 0L) {
         return var1;
      } else {
         StringBuilder var3 = new StringBuilder(38);
         var3.append("Top bit not zero: ");
         var3.append(var1);
         throw new IllegalStateException(var3.toString());
      }
   }

   public int readUnsignedShort() {
      byte[] var3 = this.data;
      int var2 = this.position;
      int var1 = var2 + 1;
      this.position = var1;
      byte var4 = var3[var2];
      this.position = var1 + 1;
      return var3[var1] & 0xFF | (var4 & 0xFF) << 8;
   }

   public long readUtf8EncodedLong() {
      long var4 = (long)this.data[this.position];
      int var1 = 7;

      int var2;
      while (true) {
         var2 = 1;
         if (var1 >= 0) {
            int var3 = 1 << var1;
            if (((long)var3 & var4) != 0L) {
               var1--;
               continue;
            }

            if (var1 < 6) {
               var4 &= (long)(var3 - 1);
               var1 = 7 - var1;
               break;
            }

            if (var1 == 7) {
               var1 = 1;
               break;
            }
         }

         var1 = 0;
         break;
      }

      if (var1 != 0) {
         while (var2 < var1) {
            byte var8 = this.data[this.position + var2];
            if ((var8 & 192) != 128) {
               StringBuilder var9 = new StringBuilder(62);
               var9.append("Invalid UTF-8 sequence continuation byte: ");
               var9.append(var4);
               throw new NumberFormatException(var9.toString());
            }

            var4 = var4 << 6 | (long)(var8 & 63);
            var2++;
         }

         this.position += var1;
         return var4;
      } else {
         StringBuilder var6 = new StringBuilder(55);
         var6.append("Invalid UTF-8 sequence first byte: ");
         var6.append(var4);
         throw new NumberFormatException(var6.toString());
      }
   }

   public void reset(int var1) {
      byte[] var2;
      if (this.capacity() < var1) {
         var2 = new byte[var1];
      } else {
         var2 = this.data;
      }

      this.reset(var2, var1);
   }

   public void reset(byte[] var1) {
      this.reset(var1, var1.length);
   }

   public void reset(byte[] var1, int var2) {
      this.data = var1;
      this.limit = var2;
      this.position = 0;
   }

   public void setLimit(int var1) {
      boolean var2;
      if (var1 >= 0 && var1 <= this.data.length) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      this.limit = var1;
   }

   public void setPosition(int var1) {
      boolean var2;
      if (var1 >= 0 && var1 <= this.limit) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      this.position = var1;
   }

   public void skipBytes(int var1) {
      this.setPosition(this.position + var1);
   }
}
