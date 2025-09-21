package org.greenrobot.essentials.hash;

import java.math.BigInteger;
import org.greenrobot.essentials.PrimitiveArrayUtils;

public class Murmur3F implements Checksum128 {
   private static final long C1 = -8663945395140668459L;
   private static final long C2 = 5545529020109919103L;
   private static PrimitiveArrayUtils primitiveArrayUtils = PrimitiveArrayUtils.getInstance();
   private boolean finished;
   private long finishedH1;
   private long finishedH2;
   private long h1;
   private long h2;
   private int length;
   private long partialK1;
   private long partialK2;
   private int partialPos;
   private final long seed;

   public Murmur3F() {
      this.seed = 0L;
   }

   public Murmur3F(int var1) {
      long var2 = (long)var1 & 4294967295L;
      this.seed = var2;
      this.h2 = var2;
      this.h1 = var2;
   }

   private void applyKs(long var1, long var3) {
      var1 = Long.rotateLeft(var1 * -8663945395140668459L, 31) * 5545529020109919103L ^ this.h1;
      this.h1 = var1;
      var1 = Long.rotateLeft(var1, 27);
      this.h1 = var1;
      var1 += this.h2;
      this.h1 = var1;
      this.h1 = var1 * 5L + 1390208809L;
      var1 = Long.rotateLeft(var3 * 5545529020109919103L, 33) * -8663945395140668459L ^ this.h2;
      this.h2 = var1;
      var1 = Long.rotateLeft(var1, 31);
      this.h2 = var1;
      var1 += this.h1;
      this.h2 = var1;
      this.h2 = var1 * 5L + 944331445L;
   }

   private void checkFinished() {
      if (!this.finished) {
         this.finished = true;
         this.finishedH1 = this.h1;
         this.finishedH2 = this.h2;
         int var1 = this.partialPos;
         if (var1 > 0) {
            if (var1 > 8) {
               this.finishedH2 = Long.rotateLeft(this.partialK2 * 5545529020109919103L, 33) * -8663945395140668459L ^ this.finishedH2;
            }

            this.finishedH1 = Long.rotateLeft(this.partialK1 * -8663945395140668459L, 31) * 5545529020109919103L ^ this.finishedH1;
         }

         long var2 = this.finishedH1;
         var1 = this.length;
         long var4 = var2 ^ (long)var1;
         this.finishedH1 = var4;
         var2 = this.finishedH2 ^ (long)var1;
         this.finishedH2 = var2;
         var4 += var2;
         this.finishedH1 = var4;
         this.finishedH2 = var2 + var4;
         this.finishedH1 = this.fmix64(var4);
         var4 = this.fmix64(this.finishedH2);
         this.finishedH2 = var4;
         var2 = this.finishedH1 + var4;
         this.finishedH1 = var2;
         this.finishedH2 = var4 + var2;
      }
   }

   private long fmix64(long var1) {
      var1 = (var1 ^ var1 >>> 33) * -49064778989728563L;
      var1 = (var1 ^ var1 >>> 33) * -4265267296055464877L;
      return var1 ^ var1 >>> 33;
   }

   private String getPaddedHexString(long var1) {
      String var3 = Long.toHexString(var1);

      while (var3.length() < 16) {
         StringBuilder var4 = new StringBuilder();
         var4.append('0');
         var4.append(var3);
         var3 = var4.toString();
      }

      return var3;
   }

   @Override
   public long getValue() {
      this.checkFinished();
      return this.finishedH1;
   }

   @Override
   public BigInteger getValueBigInteger() {
      return new BigInteger(1, this.getValueBytesBigEndian());
   }

   @Override
   public byte[] getValueBytesBigEndian() {
      this.checkFinished();
      byte[] var4 = new byte[16];
      byte var3 = 0;
      int var1 = 0;

      while (true) {
         int var2 = var3;
         if (var1 >= 8) {
            while (var2 < 8) {
               var4[var2 + 8] = (byte)((int)(this.finishedH1 >>> 56 - var2 * 8 & 255L));
               var2++;
            }

            return var4;
         }

         var4[var1] = (byte)((int)(255L & this.finishedH2 >>> 56 - var1 * 8));
         var1++;
      }
   }

   @Override
   public byte[] getValueBytesLittleEndian() {
      this.checkFinished();
      byte[] var4 = new byte[16];
      byte var3 = 0;
      int var1 = 0;

      while (true) {
         int var2 = var3;
         if (var1 >= 8) {
            while (var2 < 8) {
               var4[var2 + 8] = (byte)((int)(this.finishedH2 >>> var2 * 8 & 255L));
               var2++;
            }

            return var4;
         }

         var4[var1] = (byte)((int)(255L & this.finishedH1 >>> var1 * 8));
         var1++;
      }
   }

   @Override
   public String getValueHexString() {
      this.checkFinished();
      StringBuilder var1 = new StringBuilder();
      var1.append(this.getPaddedHexString(this.finishedH2));
      var1.append(this.getPaddedHexString(this.finishedH1));
      return var1.toString();
   }

   @Override
   public long getValueHigh() {
      this.checkFinished();
      return this.finishedH2;
   }

   @Override
   public void reset() {
      long var1 = this.seed;
      this.h2 = var1;
      this.h1 = var1;
      this.length = 0;
      this.partialPos = 0;
      this.finished = false;
      this.partialK2 = 0L;
      this.partialK1 = 0L;
      this.finishedH2 = 0L;
      this.finishedH1 = 0L;
   }

   @Override
   public void update(int var1) {
      this.finished = false;
      int var2 = this.partialPos;
      switch (var2) {
         case 0:
            this.partialK1 = (long)(var1 & 0xFF);
            break;
         case 1:
            this.partialK1 |= (long)((var1 & 0xFF) << 8);
            break;
         case 2:
            this.partialK1 |= (long)((var1 & 0xFF) << 16);
            break;
         case 3:
            this.partialK1 |= ((long)var1 & 255L) << 24;
            break;
         case 4:
            this.partialK1 |= (255L & (long)var1) << 32;
            break;
         case 5:
            this.partialK1 |= ((long)var1 & 255L) << 40;
            break;
         case 6:
            long var6 = this.partialK1;
            this.partialK1 = (255L & (long)var1) << 48 | var6;
            break;
         case 7:
            this.partialK1 |= ((long)var1 & 255L) << 56;
            break;
         case 8:
            this.partialK2 = (long)(var1 & 0xFF);
            break;
         case 9:
            this.partialK2 |= (long)((var1 & 0xFF) << 8);
            break;
         case 10:
            this.partialK2 |= (long)((var1 & 0xFF) << 16);
            break;
         case 11:
            this.partialK2 |= ((long)var1 & 255L) << 24;
            break;
         case 12:
            this.partialK2 |= (255L & (long)var1) << 32;
            break;
         case 13:
            this.partialK2 |= ((long)var1 & 255L) << 40;
            break;
         case 14:
            long var3 = this.partialK2;
            this.partialK2 = (255L & (long)var1) << 48 | var3;
            break;
         case 15:
            this.partialK2 |= ((long)var1 & 255L) << 56;
      }

      var1 = var2 + 1;
      this.partialPos = var1;
      if (var1 == 16) {
         this.applyKs(this.partialK1, this.partialK2);
         this.partialPos = 0;
      }

      this.length++;
   }

   @Override
   public void update(byte[] var1) {
      this.update(var1, 0, var1.length);
   }

   @Override
   public void update(byte[] var1, int var2, int var3) {
      byte var4 = 0;
      this.finished = false;

      while (this.partialPos != 0 && var3 > 0) {
         this.update(var1[var2]);
         var2++;
         var3--;
      }

      int var5 = var3 & 15;
      int var6 = var3 + var2 - var5;

      for (int var8 = var2; var8 < var6; var8 += 16) {
         this.applyKs(primitiveArrayUtils.getLongLE(var1, var8), primitiveArrayUtils.getLongLE(var1, var8 + 8));
      }

      this.length += var6 - var2;

      for (int var7 = var4; var7 < var5; var7++) {
         this.update(var1[var6 + var7]);
      }
   }

   public void updateLongBE(long var1) {
      this.updateLongLE(Long.reverseBytes(var1));
   }

   public void updateLongLE(long var1) {
      this.finished = false;
      int var3 = this.partialPos;
      if (var3 != 0) {
         if (var3 != 8) {
            StringBuilder var4 = new StringBuilder();
            var4.append("Cannot mix long with other alignments than 8: ");
            var4.append(this.partialPos);
            throw new IllegalStateException(var4.toString());
         }

         this.partialK2 = var1;
      } else {
         this.partialK1 = var1;
      }

      var3 += 8;
      this.partialPos = var3;
      if (var3 == 16) {
         this.applyKs(this.partialK1, this.partialK2);
         this.partialPos = 0;
      }

      this.length += 8;
   }
}
