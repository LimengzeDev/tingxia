package com.tencent.bugly.proguard;

public final class bn extends m implements Cloneable {
   static byte[] d;
   public byte a = 0;
   public String b = "";
   public byte[] c = null;

   public bn() {
   }

   public bn(byte var1, String var2, byte[] var3) {
      this.a = var1;
      this.b = var2;
      this.c = var3;
   }

   @Override
   public final void a(k var1) {
      this.a = var1.a(this.a, 0, true);
      this.b = var1.b(1, true);
      if (d == null) {
         byte[] var2 = new byte[1];
         d = var2;
         var2[0] = 0;
      }

      this.c = var1.c(2, false);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 0);
      var1.a(this.b, 1);
      byte[] var2 = this.c;
      if (var2 != null) {
         var1.a(var2, 2);
      }
   }

   @Override
   public final void a(StringBuilder var1, int var2) {
   }
}
