package com.tencent.bugly.proguard;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

public final class bv extends m implements Cloneable {
   static ArrayList<bu> f;
   static Map<String, String> g;
   public byte a = 0;
   public String b = "";
   public String c = "";
   public ArrayList<bu> d = null;
   public Map<String, String> e = null;

   @Override
   public final void a(k var1) {
      this.a = var1.a(this.a, 0, true);
      this.b = var1.b(1, false);
      this.c = var1.b(2, false);
      if (f == null) {
         f = new ArrayList<>();
         bu var2 = new bu();
         f.add(var2);
      }

      this.d = (ArrayList<bu>)var1.a(f, 3, false);
      if (g == null) {
         HashMap var3 = new HashMap();
         g = var3;
         var3.put("", "");
      }

      this.e = (Map<String, String>)var1.a(g, 4, false);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 0);
      String var2 = this.b;
      if (var2 != null) {
         var1.a(var2, 1);
      }

      var2 = this.c;
      if (var2 != null) {
         var1.a(var2, 2);
      }

      ArrayList var4 = this.d;
      if (var4 != null) {
         var1.a(var4, 3);
      }

      Map var5 = this.e;
      if (var5 != null) {
         var1.a(var5, 4);
      }
   }

   @Override
   public final void a(StringBuilder var1, int var2) {
   }
}
