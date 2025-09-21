package com.tencent.bugly.proguard;

public final class bs extends m implements Cloneable {
   public String a = "";
   public String b = "";

   @Override
   public final void a(k var1) {
      this.a = var1.b(0, true);
      this.b = var1.b(1, true);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 0);
      var1.a(this.b, 1);
   }

   @Override
   public final void a(StringBuilder var1, int var2) {
   }
}
