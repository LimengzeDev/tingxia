package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public final class bo extends m {
   static ArrayList<bn> A = new ArrayList<>();
   static Map<String, String> B;
   static Map<String, String> C;
   static Map<String, String> v;
   static bm w = new bm();
   static bl x = new bl();
   static ArrayList<bl> y = new ArrayList<>();
   static ArrayList<bl> z = new ArrayList<>();
   public String a = "";
   public long b = 0L;
   public String c = "";
   public String d = "";
   public String e = "";
   public String f = "";
   public String g = "";
   public Map<String, String> h = null;
   public String i = "";
   public bm j = null;
   public int k = 0;
   public String l = "";
   public String m = "";
   public bl n = null;
   public ArrayList<bl> o = null;
   public ArrayList<bl> p = null;
   public ArrayList<bn> q = null;
   public Map<String, String> r = null;
   public Map<String, String> s = null;
   public String t = "";
   public boolean u = true;

   static {
      HashMap var0 = new HashMap();
      v = var0;
      var0.put("", "");
      bl var1 = new bl();
      y.add(var1);
      bl var2 = new bl();
      z.add(var2);
      bn var3 = new bn();
      A.add(var3);
      var0 = new HashMap();
      B = var0;
      var0.put("", "");
      var0 = new HashMap();
      C = var0;
      var0.put("", "");
   }

   @Override
   public final void a(k var1) {
      this.a = var1.b(0, true);
      this.b = var1.a(this.b, 1, true);
      this.c = var1.b(2, true);
      this.d = var1.b(3, false);
      this.e = var1.b(4, false);
      this.f = var1.b(5, false);
      this.g = var1.b(6, false);
      this.h = (Map<String, String>)var1.a(v, 7, false);
      this.i = var1.b(8, false);
      this.j = (bm)var1.a(w, 9, false);
      this.k = var1.a(this.k, 10, false);
      this.l = var1.b(11, false);
      this.m = var1.b(12, false);
      this.n = (bl)var1.a(x, 13, false);
      this.o = (ArrayList<bl>)var1.a(y, 14, false);
      this.p = (ArrayList<bl>)var1.a(z, 15, false);
      this.q = (ArrayList<bn>)var1.a(A, 16, false);
      this.r = (Map<String, String>)var1.a(B, 17, false);
      this.s = (Map<String, String>)var1.a(C, 18, false);
      this.t = var1.b(19, false);
      this.u = var1.a(20, false);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 0);
      var1.a(this.b, 1);
      var1.a(this.c, 2);
      String var2 = this.d;
      if (var2 != null) {
         var1.a(var2, 3);
      }

      var2 = this.e;
      if (var2 != null) {
         var1.a(var2, 4);
      }

      var2 = this.f;
      if (var2 != null) {
         var1.a(var2, 5);
      }

      var2 = this.g;
      if (var2 != null) {
         var1.a(var2, 6);
      }

      Map var6 = this.h;
      if (var6 != null) {
         var1.a(var6, 7);
      }

      var2 = this.i;
      if (var2 != null) {
         var1.a(var2, 8);
      }

      bm var8 = this.j;
      if (var8 != null) {
         var1.a(var8, 9);
      }

      var1.a(this.k, 10);
      var2 = this.l;
      if (var2 != null) {
         var1.a(var2, 11);
      }

      var2 = this.m;
      if (var2 != null) {
         var1.a(var2, 12);
      }

      bl var11 = this.n;
      if (var11 != null) {
         var1.a(var11, 13);
      }

      ArrayList var12 = this.o;
      if (var12 != null) {
         var1.a(var12, 14);
      }

      ArrayList var13 = this.p;
      if (var13 != null) {
         var1.a(var13, 15);
      }

      ArrayList var14 = this.q;
      if (var14 != null) {
         var1.a(var14, 16);
      }

      Map var15 = this.r;
      if (var15 != null) {
         var1.a(var15, 17);
      }

      Map var16 = this.s;
      if (var16 != null) {
         var1.a(var16, 18);
      }

      var2 = this.t;
      if (var2 != null) {
         var1.a(var2, 19);
      }

      var1.a(this.u, 20);
   }
}
