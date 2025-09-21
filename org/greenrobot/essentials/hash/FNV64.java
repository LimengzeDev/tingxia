package org.greenrobot.essentials.hash;

import java.util.zip.Checksum;

public class FNV64 implements Checksum {
   private static final long INITIAL_VALUE = -3750763034362895579L;
   private static final long MULTIPLIER = 1099511628211L;
   private long hash = -3750763034362895579L;

   @Override
   public long getValue() {
      return this.hash;
   }

   @Override
   public void reset() {
      this.hash = -3750763034362895579L;
   }

   @Override
   public void update(int var1) {
      long var2 = this.hash ^ (long)var1 & 255L;
      this.hash = var2;
      this.hash = var2 * 1099511628211L;
   }

   @Override
   public void update(byte[] var1, int var2, int var3) {
      for (int var4 = var2; var4 < var3 + var2; var4++) {
         long var5 = this.hash ^ 255L & (long)var1[var4];
         this.hash = var5;
         this.hash = var5 * 1099511628211L;
      }
   }
}
