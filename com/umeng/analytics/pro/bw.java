package com.umeng.analytics.pro;

public final class bw {
   public final byte a;
   public final int b;

   public bw() {
      this((byte)0, 0);
   }

   public bw(byte var1, int var2) {
      this.a = var1;
      this.b = var2;
   }

   public bw(bo var1) {
      this(var1.a, var1.b);
   }
}
