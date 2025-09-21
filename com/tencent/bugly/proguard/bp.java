package com.tencent.bugly.proguard;

import java.util.ArrayList;

public final class bp extends m implements Cloneable {
   static ArrayList<bo> b;
   public ArrayList<bo> a = null;

   @Override
   public final void a(k var1) {
      if (b == null) {
         b = new ArrayList<>();
         bo var2 = new bo();
         b.add(var2);
      }

      this.a = (ArrayList<bo>)var1.a(b, 0, true);
   }

   @Override
   public final void a(l var1) {
      var1.a(this.a, 0);
   }

   @Override
   public final void a(StringBuilder var1, int var2) {
   }
}
