package com.tencent.bugly.proguard;

import android.content.Context;
import java.util.Map;

public final class au {
   private static au a;
   private ac b;
   private aa c;
   private as d;
   private Context e;

   private au(Context var1) {
      at var2 = at.a();
      if (var2 != null) {
         this.b = ac.a();
         this.c = aa.a(var1);
         this.d = var2.s;
         this.e = var1;
         ak.a().a(new Runnable(this) {
            final au a;

            {
               this.a = var1;
            }

            @Override
            public final void run() {
               au.a(this.a);
            }
         });
      }
   }

   public static au a(Context var0) {
      if (a == null) {
         a = new au(var0);
      }

      return a;
   }

   public static void a(Thread var0, int var1, String var2, String var3, String var4, Map<String, String> var5) {
      ak.a()
         .a(
            new Runnable(var0, var1, var2, var3, var4, var5) {
               final Thread a;
               final int b;
               final String c;
               final String d;
               final String e;
               final Map f;

               {
                  this.a = var1;
                  this.b = var2;
                  this.c = var3;
                  this.d = var4;
                  this.e = var5;
                  this.f = var6;
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public final void run() {
                  try {
                     if (au.a == null) {
                        al.e("[ExtraCrashManager] Extra crash manager has not been initialized.");
                     } else {
                        au.a(au.a, this.a, this.b, this.c, this.d, this.e, this.f);
                     }
                  } catch (Throwable var3) {
                     if (!al.b(var3)) {
                        var3.printStackTrace();
                     }

                     al.e("[ExtraCrashManager] Crash error %s %s %s", this.c, this.d, this.e);
                     return;
                  }
               }
            }
         );
   }
}
