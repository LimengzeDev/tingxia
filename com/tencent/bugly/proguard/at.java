package com.tencent.bugly.proguard;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import com.tencent.bugly.BuglyStrategy;
import com.tencent.bugly.crashreport.crash.CrashDetailBean;
import com.tencent.bugly.crashreport.crash.jni.NativeCrashHandler;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;

public final class at {
   private static at D;
   public static int a;
   public static boolean b;
   public static int d;
   public static boolean e;
   public static int f;
   public static int g;
   public static int h;
   public static long i;
   public static long j;
   public static String k;
   public static boolean l;
   public static String m;
   public static int n;
   public static boolean o;
   public static boolean p;
   public static String q;
   public static String r;
   public Boolean A;
   public int B = 31;
   public boolean C = false;
   public final Context c;
   public final as s;
   public final av t;
   public final NativeCrashHandler u;
   public final ac v;
   public final ak w;
   public final ay x;
   public BuglyStrategy.a y;
   public aw z;

   private at(Context var1, ak var2, boolean var3, BuglyStrategy.a var4) {
      a = 1004;
      Context var5 = ap.a(var1);
      this.c = var5;
      ac var8 = ac.a();
      this.v = var8;
      this.w = var2;
      this.y = var4;
      this.z = null;
      as var6 = new as(var5, ai.a(), com.tencent.bugly.proguard.w.a(), var8, var4);
      this.s = var6;
      aa var9 = aa.a(var5);
      this.t = new av(var5, var6, var8, var9);
      NativeCrashHandler var7 = NativeCrashHandler.getInstance(var5, var9, var6, var8, var2, var3, null);
      this.u = var7;
      var9.N = var7;
      if (ay.f == null) {
         ay.f = new ay(var5, var8, var9, var2, var6);
      }

      this.x = ay.f;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static at a() {
      Class<at> var0 = at.class;
      synchronized (var0){} // $VF: monitorenter 

      at var1;
      try {
         var1 = D;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static at a(Context var0, boolean var1, BuglyStrategy.a var2) {
      Class<at> var3 = at.class;
      synchronized (var3){} // $VF: monitorenter 

      try {
         if (D == null) {
            at var4 = new at(var0, ak.a(), var1, var2);
            D = var4;
         }

         var7 = D;
      } finally {
         // $VF: monitorexit
      }

      return var7;
   }

   public final void a(long var1) {
      ak.a().a(new Thread(this) {
         final at a;

         {
            this.a = var1;
         }

         @Override
         public final void run() {
            boolean var4 = ap.a(this.a.c, "local_crash_lock");
            byte var2 = 0;
            if (!var4) {
               al.c("Failed to lock file for uploading local crash.");
            } else {
               ag var5 = ag.a.a();
               List var7 = ag.a();
               if (var7 != null && !var7.isEmpty()) {
                  al.c("sla load local data list size:%s", var7.size());
                  Iterator var9 = var7.iterator();
                  ArrayList var8 = new ArrayList();

                  while (var9.hasNext()) {
                     ag.b var6 = (ag.b)var9.next();
                     boolean var1;
                     if (var6.b < ap.b() - 604800000L) {
                        var1 = true;
                     } else {
                        var1 = false;
                     }

                     if (var1) {
                        al.c("sla local data is expired:%s", var6.c);
                        var8.add(var6);
                        var9.remove();
                     }
                  }

                  ag.d(var8);
                  var5.b(var7);
               } else {
                  al.c("sla local data is null");
               }

               Object var11 = as.a();
               if (var11 != null && var11.size() > 0) {
                  al.c("Size of crash list: %s", var11.size());
                  int var3 = var11.size();
                  if ((long)var3 > 20L) {
                     ArrayList var12 = new ArrayList();
                     Collections.sort((List)var11);

                     for (int var10 = var2; (long)var10 < 20L; var10++) {
                        var12.add(var11.get(var3 - 1 - var10));
                     }

                     var11 = var12;
                  }

                  this.a.s.a((List<CrashDetailBean>)var11, 0L, false, false, false);
               } else {
                  al.c("no crash need to be uploaded at this start");
               }

               ap.b(this.a.c, "local_crash_lock");
            }
         }
      }, var1);
   }

   public final void a(CrashDetailBean var1) {
      this.s.b(var1);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a(boolean var1, boolean var2, boolean var3) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.u.testNativeCrash(var1, var2, var3);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void b() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.t.a();
         this.e();
         this.f();
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void c() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.t.b();
         this.d();
         this.g();
      } finally {
         // $VF: monitorexit
      }
   }

   public final void d() {
      this.u.setUserOpened(false);
   }

   public final void e() {
      this.u.setUserOpened(true);
   }

   public final void f() {
      new Handler(Looper.getMainLooper()).post(new Runnable(this) {
         final at a;

         {
            this.a = var1;
         }

         @Override
         public final void run() {
            NativeCrashHandler.getInstance().unBlockSigquit(true);
         }
      });
      this.x.b(true);
   }

   public final void g() {
      new Handler(Looper.getMainLooper()).post(new Runnable(this) {
         final at a;

         {
            this.a = var1;
         }

         @Override
         public final void run() {
            NativeCrashHandler.getInstance().unBlockSigquit(false);
         }
      });
      this.x.b(false);
   }

   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void h() {
      synchronized (this){} // $VF: monitorenter 
      int var1 = 0;

      while (true) {
         int var2 = var1 + 1;
         if (var1 >= 30) {
            // $VF: monitorexit
            return;
         }

         try {
            al.a("try main sleep for make a test anr! try:%d/30 , kill it if you don't want to wait!", var2);
            ap.b(5000L);
         } catch (Throwable var9) {
            Throwable var3 = var9;

            try {
               if (!al.a(var3)) {
                  var3.printStackTrace();
               }
            } finally {
               // $VF: monitorexit
            }

            return;
         }

         var1 = var2;
      }
   }

   public final boolean i() {
      return this.x.a.get();
   }

   public final boolean j() {
      return (this.B & 16) > 0;
   }

   public final boolean k() {
      return (this.B & 8) > 0;
   }
}
