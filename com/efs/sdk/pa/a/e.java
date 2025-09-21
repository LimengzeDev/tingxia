package com.efs.sdk.pa.a;

import android.os.SystemClock;
import android.util.Printer;
import java.util.Iterator;
import java.util.Vector;

final class e implements Printer {
   Vector<d> a;
   private boolean b = false;
   private String c = null;
   private long d = -1L;
   private long e = -1L;
   private long f;

   e() {
      this.a = new Vector<>();
   }

   public final void println(String var1) {
      if (var1.startsWith(">")) {
         this.d = SystemClock.elapsedRealtime();
         this.e = SystemClock.currentThreadTimeMillis();
         this.c = var1;
         this.b = true;
         Iterator var9 = this.a.iterator();

         while (var9.hasNext()) {
            var9.next();
         }
      } else {
         if (this.b && var1.startsWith("<")) {
            this.b = false;
            long var4 = SystemClock.elapsedRealtime() - this.d;
            if (var4 > this.f) {
               long var2 = SystemClock.currentThreadTimeMillis();
               long var6 = this.e;
               Iterator var8 = this.a.iterator();

               while (var8.hasNext()) {
                  ((d)var8.next()).a(this.c, var4, var2 - var6);
               }
            }
         }
      }
   }
}
