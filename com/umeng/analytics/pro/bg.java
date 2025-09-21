package com.umeng.analytics.pro;

import java.io.Serializable;

public class bg implements Serializable {
   private final boolean a;
   public final byte b;
   private final String c;
   private final boolean d;

   public bg(byte var1) {
      this(var1, false);
   }

   public bg(byte var1, String var2) {
      this.b = var1;
      this.a = true;
      this.c = var2;
      this.d = false;
   }

   public bg(byte var1, boolean var2) {
      this.b = var1;
      this.a = false;
      this.c = null;
      this.d = var2;
   }

   public boolean a() {
      return this.a;
   }

   public String b() {
      return this.c;
   }

   public boolean c() {
      boolean var1;
      if (this.b == 12) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean d() {
      byte var1 = this.b;
      boolean var2;
      if (var1 != 15 && var1 != 13 && var1 != 14) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   public boolean e() {
      return this.d;
   }
}
