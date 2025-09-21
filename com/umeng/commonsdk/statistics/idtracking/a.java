package com.umeng.commonsdk.statistics.idtracking;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public abstract class a {
   private final int a = 10;
   private final int b = 100;
   private final String c;
   private List<com.umeng.commonsdk.statistics.proto.a> d;
   private com.umeng.commonsdk.statistics.proto.b e;

   public a(String var1) {
      this.c = var1;
   }

   private boolean g() {
      com.umeng.commonsdk.statistics.proto.b var4 = this.e;
      String var2;
      if (var4 == null) {
         var2 = null;
      } else {
         var2 = var4.b();
      }

      int var1;
      if (var4 == null) {
         var1 = 0;
      } else {
         var1 = var4.h();
      }

      String var5 = this.a(this.f());
      if (var5 != null && !var5.equals(var2)) {
         com.umeng.commonsdk.statistics.proto.b var3 = var4;
         if (var4 == null) {
            var3 = new com.umeng.commonsdk.statistics.proto.b();
         }

         var3.a(var5);
         var3.a(System.currentTimeMillis());
         var3.a(var1 + 1);
         com.umeng.commonsdk.statistics.proto.a var6 = new com.umeng.commonsdk.statistics.proto.a();
         var6.a(this.c);
         var6.c(var5);
         var6.b(var2);
         var6.a(var3.e());
         if (this.d == null) {
            this.d = new ArrayList<>(2);
         }

         this.d.add(var6);
         if (this.d.size() > 10) {
            this.d.remove(0);
         }

         this.e = var3;
         return true;
      } else {
         return false;
      }
   }

   public String a(String var1) {
      if (var1 == null) {
         return null;
      } else {
         var1 = var1.trim();
         if (var1.length() == 0) {
            return null;
         } else if ("0".equals(var1)) {
            return null;
         } else {
            return "unknown".equals(var1.toLowerCase(Locale.US)) ? null : var1;
         }
      }
   }

   public void a(com.umeng.commonsdk.statistics.proto.b var1) {
      this.e = var1;
   }

   public void a(com.umeng.commonsdk.statistics.proto.c var1) {
      this.e = var1.c().get(this.c);
      List var3 = var1.h();
      if (var3 != null && var3.size() > 0) {
         if (this.d == null) {
            this.d = new ArrayList<>();
         }

         for (com.umeng.commonsdk.statistics.proto.a var4 : var3) {
            if (this.c.equals(var4.a)) {
               this.d.add(var4);
            }
         }
      }
   }

   public void a(List<com.umeng.commonsdk.statistics.proto.a> var1) {
      this.d = var1;
   }

   public boolean a() {
      return this.g();
   }

   public String b() {
      return this.c;
   }

   public boolean c() {
      com.umeng.commonsdk.statistics.proto.b var1 = this.e;
      return var1 == null || var1.h() <= 100;
   }

   public com.umeng.commonsdk.statistics.proto.b d() {
      return this.e;
   }

   public List<com.umeng.commonsdk.statistics.proto.a> e() {
      return this.d;
   }

   public abstract String f();
}
