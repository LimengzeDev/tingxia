package org.greenrobot.essentials.hash;

import java.util.zip.Checksum;

public class FNV32 implements Checksum {
   private static final int INITIAL_VALUE = -2128831035;
   private static final int MULTIPLIER = 16777619;
   private int hash = -2128831035;

   @Override
   public long getValue() {
      return (long)this.hash & 4294967295L;
   }

   @Override
   public void reset() {
      this.hash = -2128831035;
   }

   @Override
   public void update(int var1) {
      var1 = var1 & 0xFF ^ this.hash;
      this.hash = var1;
      this.hash = var1 * 16777619;
   }

   @Override
   public void update(byte[] var1, int var2, int var3) {
      for (int var4 = var2; var4 < var3 + var2; var4++) {
         int var5 = this.hash ^ var1[var4] & 255;
         this.hash = var5;
         this.hash = var5 * 16777619;
      }
   }
}
