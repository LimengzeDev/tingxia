package com.umeng.analytics.pro;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import java.util.concurrent.atomic.AtomicInteger;

class g {
   private static SQLiteOpenHelper b;
   private static Context d;
   private AtomicInteger a = new AtomicInteger();
   private SQLiteDatabase c;

   private g() {
   }

   public static g a(Context var0) {
      if (d == null && var0 != null) {
         var0 = var0.getApplicationContext();
         d = var0;
         b = f.a(var0);
      }

      return g.a.a;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public SQLiteDatabase a() {
      synchronized (this){} // $VF: monitorenter 

      SQLiteDatabase var1;
      try {
         if (this.a.incrementAndGet() == 1) {
            this.c = b.getWritableDatabase();
         }

         var1 = this.c;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void b() {
      synchronized (this){} // $VF: monitorenter 

      label22:
      try {
         if (this.a.decrementAndGet() == 0) {
            this.c.close();
         }
      } finally {
         break label22;
      }

      // $VF: monitorexit
   }

   private static class a {
      private static final g a = new g();
   }
}
