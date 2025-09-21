package com.umeng.analytics.process;

import android.content.Context;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.umeng.commonsdk.service.UMGlobalContext;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicInteger;

class c {
   private static c a;
   private ConcurrentHashMap<String, c.a> b = new ConcurrentHashMap<>();
   private Context c;

   private c() {
   }

   static c a(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/analytics/process/c.a Lcom/umeng/analytics/process/c;
      // 03: ifnonnull 27
      // 06: ldc com/umeng/analytics/process/c
      // 08: astore 1
      // 09: aload 1
      // 0a: monitorenter
      // 0b: getstatic com/umeng/analytics/process/c.a Lcom/umeng/analytics/process/c;
      // 0e: ifnonnull 1d
      // 11: new com/umeng/analytics/process/c
      // 14: astore 2
      // 15: aload 2
      // 16: invokespecial com/umeng/analytics/process/c.<init> ()V
      // 19: aload 2
      // 1a: putstatic com/umeng/analytics/process/c.a Lcom/umeng/analytics/process/c;
      // 1d: aload 1
      // 1e: monitorexit
      // 1f: goto 27
      // 22: astore 0
      // 23: aload 1
      // 24: monitorexit
      // 25: aload 0
      // 26: athrow
      // 27: getstatic com/umeng/analytics/process/c.a Lcom/umeng/analytics/process/c;
      // 2a: astore 1
      // 2b: aload 1
      // 2c: aload 0
      // 2d: putfield com/umeng/analytics/process/c.c Landroid/content/Context;
      // 30: aload 1
      // 31: areturn
   }

   private c.a c(String var1) {
      c.a var3;
      if (this.b.get(var1) == null) {
         c.a var2 = c.a.a(this.c, var1);
         this.b.put(var1, var2);
         var3 = var2;
      } else {
         var3 = this.b.get(var1);
      }

      return var3;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   SQLiteDatabase a(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         var4 = this.c(var1).a();
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void b(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.c(var1).b();
      } finally {
         // $VF: monitorexit
      }
   }

   static class a {
      private AtomicInteger a = new AtomicInteger();
      private SQLiteOpenHelper b;
      private SQLiteDatabase c;

      private a() {
      }

      static c.a a(Context var0, String var1) {
         var0 = UMGlobalContext.getAppContext(var0);
         c.a var2 = new c.a();
         var2.b = com.umeng.analytics.process.b.a(var0, var1);
         return var2;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      SQLiteDatabase a() {
         synchronized (this){} // $VF: monitorenter 

         SQLiteDatabase var1;
         try {
            if (this.a.incrementAndGet() == 1) {
               this.c = this.b.getWritableDatabase();
            }

            var1 = this.c;
         } finally {
            // $VF: monitorexit
         }

         return var1;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      void b() {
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
   }
}
