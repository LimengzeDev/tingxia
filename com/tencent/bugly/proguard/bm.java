package com.tencent.bugly.proguard;

import java.util.ArrayList;

public final class bm extends m implements Cloneable {
   static ArrayList<String> c;
   public String a = "";
   public ArrayList<String> b = null;

   @Override
   public final void a(k var1) {
      this.a = var1.b(0, true);
      if (c == null) {
         ArrayList var2 = new ArrayList();
         c = var2;
         var2.add("");
      }

      this.b = (ArrayList<String>)var1.a(c, 1, false);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 0);
      ArrayList var2 = this.b;
      if (var2 != null) {
         var1.a(var2, 1);
      }
   }

   @Override
   public final void a(StringBuilder var1, int var2) {
   }
}
