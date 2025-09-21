package com.umeng.commonsdk.internal;

import android.content.Context;

public class b {
   private static b b;
   private Context a;
   private c c;

   private b(Context var1) {
      this.a = var1;
      this.c = new c(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static b a(Context var0) {
      Class<b> var1 = b.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         if (b == null) {
            b var2 = new b(var0.getApplicationContext());
            b = var2;
         }

         var5 = b;
      } finally {
         // $VF: monitorexit
      }

      return var5;
   }

   public c a() {
      return this.c;
   }
}
