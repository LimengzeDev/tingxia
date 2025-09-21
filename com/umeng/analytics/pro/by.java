package com.umeng.analytics.pro;

import java.util.BitSet;

public final class by extends bm {
   public by(cg var1) {
      super(var1);
   }

   public static BitSet a(byte[] var0) {
      BitSet var2 = new BitSet();

      for (int var1 = 0; var1 < var0.length * 8; var1++) {
         if ((var0[var0.length - var1 / 8 - 1] & 1 << var1 % 8) > 0) {
            var2.set(var1);
         }
      }

      return var2;
   }

   public static byte[] b(BitSet var0, int var1) {
      int var2 = (int)Math.ceil((double)var1 / 8.0);
      byte[] var4 = new byte[var2];

      for (int var5 = 0; var5 < var0.length(); var5++) {
         if (var0.get(var5)) {
            int var3 = var2 - var5 / 8 - 1;
            var4[var3] = (byte)(1 << var5 % 8 | var4[var3]);
         }
      }

      return var4;
   }

   @Override
   public Class<? extends ca> D() {
      return cd.class;
   }

   public void a(BitSet var1, int var2) throws az {
      byte[] var4 = b(var1, var2);
      int var3 = var4.length;

      for (int var5 = 0; var5 < var3; var5++) {
         this.a(var4[var5]);
      }
   }

   public BitSet b(int var1) throws az {
      int var2 = (int)Math.ceil((double)var1 / 8.0);
      byte[] var3 = new byte[var2];

      for (int var4 = 0; var4 < var2; var4++) {
         var3[var4] = this.u();
      }

      return a(var3);
   }

   public static class a implements bu {
      @Override
      public bs a(cg var1) {
         return new by(var1);
      }
   }
}
