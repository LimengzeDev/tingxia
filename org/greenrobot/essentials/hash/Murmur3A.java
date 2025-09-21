package org.greenrobot.essentials.hash;

import java.util.zip.Checksum;
import org.greenrobot.essentials.PrimitiveArrayUtils;

public class Murmur3A implements Checksum {
   private static final int C1 = -862048943;
   private static final int C2 = 461845907;
   private static PrimitiveArrayUtils primitiveArrayUtils = PrimitiveArrayUtils.getInstance();
   private int h1;
   private int length;
   private int partialK1;
   private int partialK1Pos;
   private final int seed;

   public Murmur3A() {
      this.seed = 0;
   }

   public Murmur3A(int var1) {
      this.seed = var1;
      this.h1 = var1;
   }

   private void applyK1(int var1) {
      var1 *= -862048943;
      var1 = (var1 >>> 17 | var1 << 15) * 461845907 ^ this.h1;
      this.h1 = var1;
      var1 = var1 >>> 19 | var1 << 13;
      this.h1 = var1;
      this.h1 = var1 * 5 - 430675100;
   }

   @Override
   public long getValue() {
      int var2 = this.h1;
      int var1 = var2;
      if (this.partialK1Pos > 0) {
         var1 = this.partialK1 * -862048943;
         var1 = var2 ^ (var1 >>> 17 | var1 << 15) * 461845907;
      }

      var1 ^= this.length;
      var1 = (var1 ^ var1 >>> 16) * -2048144789;
      var1 = (var1 ^ var1 >>> 13) * -1028477387;
      return (long)(var1 ^ var1 >>> 16) & 4294967295L;
   }

   @Override
   public void reset() {
      this.h1 = this.seed;
      this.length = 0;
      this.partialK1Pos = 0;
   }

   @Override
   public void update(int var1) {
      int var2 = this.partialK1Pos;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 == 3) {
                  var1 = (var1 & 0xFF) << 24 | this.partialK1;
                  this.partialK1 = var1;
                  this.applyK1(var1);
                  this.partialK1Pos = 0;
               }
            } else {
               this.partialK1 |= (var1 & 0xFF) << 16;
               this.partialK1Pos = 3;
            }
         } else {
            this.partialK1 |= (var1 & 0xFF) << 8;
            this.partialK1Pos = 2;
         }
      } else {
         this.partialK1 = var1 & 0xFF;
         this.partialK1Pos = 1;
      }

      this.length++;
   }

   @Override
   public void update(byte[] var1) {
      this.update(var1, 0, var1.length);
   }

   @Override
   public void update(byte[] var1, int var2, int var3) {
      while (this.partialK1Pos != 0 && var3 > 0) {
         this.update(var1[var2]);
         var2++;
         var3--;
      }

      int var4 = var3 & 3;
      int var5 = var3 + var2 - var4;

      for (int var7 = var2; var7 < var5; var7 += 4) {
         this.applyK1(primitiveArrayUtils.getIntLE(var1, var7));
      }

      this.length += var5 - var2;

      for (int var6 = 0; var6 < var4; var6++) {
         this.update(var1[var5 + var6]);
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
      int var2 = this.partialK1Pos;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 == 3) {
                  var2 = this.partialK1 | (var1 & 0xFF) << 24;
                  this.partialK1 = var2;
                  this.applyK1(var2);
                  this.partialK1 = var1 >>> 8;
               }
            } else {
               var2 = this.partialK1 | (65535 & var1) << 16;
               this.partialK1 = var2;
               this.applyK1(var2);
               this.partialK1 = var1 >>> 16;
            }
         } else {
            var2 = this.partialK1 | (16777215 & var1) << 8;
            this.partialK1 = var2;
            this.applyK1(var2);
            this.partialK1 = var1 >>> 24;
         }
      } else {
         this.applyK1(var1);
      }

      this.length += 4;
   }

   public void updateInt(int... var1) {
      int var4 = this.partialK1Pos;
      byte var3 = 0;
      int var2 = 0;
      if (var4 == 0) {
         for (int var6 = var1.length; var2 < var6; var2++) {
            this.applyK1(var1[var2]);
         }

         this.length += var1.length * 4;
      } else {
         var4 = var1.length;

         for (int var5 = var3; var5 < var4; var5++) {
            this.updateInt(var1[var5]);
         }
      }
   }

   public void updateLong(long var1) {
      int var3 = this.partialK1Pos;
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 != 2) {
               if (var3 == 3) {
                  var3 = (int)((255L & var1) << 24 | (long)this.partialK1);
                  this.partialK1 = var3;
                  this.applyK1(var3);
                  this.applyK1((int)(-1L & var1 >>> 8));
                  this.partialK1 = (int)(var1 >>> 40);
               }
            } else {
               var3 = (int)((long)this.partialK1 | (65535L & var1) << 16);
               this.partialK1 = var3;
               this.applyK1(var3);
               this.applyK1((int)(-1L & var1 >>> 16));
               this.partialK1 = (int)(var1 >>> 48);
            }
         } else {
            var3 = (int)((long)this.partialK1 | (16777215L & var1) << 8);
            this.partialK1 = var3;
            this.applyK1(var3);
            this.applyK1((int)(-1L & var1 >>> 24));
            this.partialK1 = (int)(var1 >>> 56);
         }
      } else {
         this.applyK1((int)(-1L & var1));
         this.applyK1((int)(var1 >>> 32));
      }

      this.length += 8;
   }

   public void updateLong(long... var1) {
      int var4 = this.partialK1Pos;
      int var2 = 0;
      byte var3 = 0;
      if (var4 == 0) {
         var4 = var1.length;

         for (int var7 = var3; var7 < var4; var7++) {
            long var5 = var1[var7];
            this.applyK1((int)(-1L & var5));
            this.applyK1((int)(var5 >>> 32));
         }

         this.length += var1.length * 8;
      } else {
         for (int var8 = var1.length; var2 < var8; var2++) {
            this.updateLong(var1[var2]);
         }
      }
   }

   public void updateShort(short var1) {
      int var2 = this.partialK1Pos;
      if (var2 != 0) {
         if (var2 != 1) {
            if (var2 != 2) {
               if (var2 == 3) {
                  var2 = this.partialK1 | (var1 & 0xFF) << 24;
                  this.partialK1 = var2;
                  this.applyK1(var2);
                  this.partialK1 = var1 >> 8 & 0xFF;
                  this.partialK1Pos = 1;
               }
            } else {
               var1 = (var1 & 65535) << 16 | this.partialK1;
               this.partialK1 = var1;
               this.applyK1(var1);
               this.partialK1Pos = 0;
            }
         } else {
            this.partialK1 |= (var1 & 65535) << 8;
            this.partialK1Pos = 3;
         }
      } else {
         this.partialK1 = var1 & 65535;
         this.partialK1Pos = 2;
      }

      this.length += 2;
   }

   public void updateShort(short... var1) {
      int var4 = var1.length;
      int var3 = 0;
      int var2 = 0;
      if (var4 > 0) {
         int var5 = this.partialK1Pos;
         if (var5 == 0 || var5 == 2) {
            var3 = var4;
            if (var5 == 2) {
               var2 = this.partialK1 | (var1[0] & '\uffff') << 16;
               this.partialK1 = var2;
               this.applyK1(var2);
               this.partialK1Pos = 0;
               var3 = var4 - 1;
               var2 = 1;
            }

            for (var3 = (var3 & -2) + var2; var2 < var3; var2 += 2) {
               this.applyK1(var1[var2] & '\uffff' | (var1[var2 + 1] & '\uffff') << 16);
            }

            if (var3 < var1.length) {
               this.partialK1 = var1[var3] & '\uffff';
               this.partialK1Pos = 2;
            }

            this.length += var1.length * 2;
            return;
         }
      }

      var4 = var1.length;

      for (int var6 = var3; var6 < var4; var6++) {
         this.updateShort(var1[var6]);
      }
   }
}
