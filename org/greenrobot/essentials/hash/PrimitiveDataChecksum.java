package org.greenrobot.essentials.hash;

import java.io.UnsupportedEncodingException;
import java.util.zip.Checksum;

public class PrimitiveDataChecksum implements Checksum {
   private final Checksum checksum;

   public PrimitiveDataChecksum(Checksum var1) {
      this.checksum = var1;
   }

   @Override
   public long getValue() {
      return this.checksum.getValue();
   }

   @Override
   public void reset() {
      this.checksum.reset();
   }

   @Override
   public void update(int var1) {
      this.checksum.update(var1);
   }

   @Override
   public void update(byte[] var1) {
      if (var1 != null) {
         this.update(var1, 0, var1.length);
      }
   }

   @Override
   public void update(byte[] var1, int var2, int var3) {
      this.checksum.update(var1, var2, var3);
   }

   public void update(double[] var1) {
      if (var1 != null) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.updateDouble(var1[var2]);
         }
      }
   }

   public void update(float[] var1) {
      if (var1 != null) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.updateFloat(var1[var2]);
         }
      }
   }

   public void update(int[] var1) {
      if (var1 != null) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.updateInt(var1[var2]);
         }
      }
   }

   public void update(long[] var1) {
      if (var1 != null) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.updateLong(var1[var2]);
         }
      }
   }

   public void update(short[] var1) {
      if (var1 != null) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.updateShort(var1[var2]);
         }
      }
   }

   public void updateBoolean(boolean var1) {
      this.update(var1);
   }

   public void updateDouble(double var1) {
      this.updateLong(Double.doubleToLongBits(var1));
   }

   public void updateFloat(float var1) {
      this.updateInt(Float.floatToIntBits(var1));
   }

   public void updateInt(int var1) {
      this.update(var1 >>> 24 & 0xFF);
      this.update(var1 >>> 16 & 0xFF);
      this.update(var1 >>> 8 & 0xFF);
      this.update(var1 & 0xFF);
   }

   public void updateLong(long var1) {
      this.update((int)(var1 >>> 56) & 0xFF);
      this.update((int)(var1 >>> 48) & 0xFF);
      this.update((int)(var1 >>> 40) & 0xFF);
      this.update((int)(var1 >>> 32) & 0xFF);
      this.update((int)(var1 >>> 24) & 0xFF);
      this.update((int)(var1 >>> 16) & 0xFF);
      this.update((int)(var1 >>> 8) & 0xFF);
      this.update((int)(var1 & 255L));
   }

   public void updateShort(short var1) {
      this.update(var1 >>> 8 & 0xFF);
      this.update(var1 & 255);
   }

   public void updateUtf8(String var1) {
      if (var1 != null) {
         try {
            var3 = var1.getBytes("UTF-8");
         } catch (UnsupportedEncodingException var2) {
            throw new RuntimeException(var2);
         }

         this.update(var3, 0, var3.length);
      }
   }

   public void updateUtf8(String[] var1) {
      if (var1 != null) {
         int var3 = var1.length;

         for (int var2 = 0; var2 < var3; var2++) {
            this.updateUtf8(var1[var2]);
         }
      }
   }
}
