package com.efs.sdk.pa.a;

import android.app.Application;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.SystemClock;
import android.util.Log;
import com.efs.sdk.pa.PAANRListener;
import java.util.Iterator;
import java.util.Set;
import java.util.Map.Entry;

public final class a {
   volatile boolean a = true;
   final Handler b;
   final Thread c;
   long d;
   long e = 4L;
   boolean f = true;
   Handler g;
   PAANRListener h;
   long i = 0L;
   long j;
   final long k;
   boolean l;
   final Runnable m = new Runnable(this) {
      final a a;

      {
         this.a = var1;
      }

      @Override
      public final void run() {
         if (!this.a.f) {
            long var1 = SystemClock.uptimeMillis() - this.a.j;
            if (var1 > this.a.k && this.a.h != null) {
               this.a.h.unexcept(var1);
            }

            if (this.a.a) {
               this.a.i = 0L;
               this.a.a = false;
               this.a.b.postAtFrontOfQueue(this.a.n);
            } else {
               a var3 = this.a;
               var3.i++;
               label31:
               if (!this.a.a && this.a.i >= this.a.e && this.a.i == this.a.e) {
                  var3 = this.a;
                  StringBuilder var4 = new StringBuilder();
                  if (var3.l) {
                     var4.append(com.efs.sdk.pa.a.a.a(var3.c));
                  } else if (!com.efs.sdk.pa.a.a.a(var4)) {
                     break label31;
                  }

                  if (var3.h != null && var4.length() > 0) {
                     var3.h.anrStack(var4.toString());
                  }
               }
            }

            this.a.j = SystemClock.uptimeMillis();
            this.a.g.postDelayed(this.a.m, this.a.d);
         }
      }
   };
   final Runnable n = new Runnable(this) {
      final a a;

      {
         this.a = var1;
      }

      @Override
      public final void run() {
         this.a.a = true;
      }
   };
   private HandlerThread o;
   private Application p;

   public a(Application var1, long var2) {
      this(var1, var2, true);
   }

   public a(Application var1, long var2, boolean var4) {
      this.k = var2;
      this.p = var1;
      this.l = var4;
      long var5 = (long)((float)var2 * 0.8F) / this.e;
      this.d = var5;
      if (var5 < 100L) {
         this.d = 100L;
         this.e = var2 / 100L;
      }

      StringBuilder var7 = new StringBuilder("anrTrace, final mAnrBeatTime:");
      var7.append(this.d);
      var7.append(", mAnrBeatRate:");
      var7.append(this.d);
      Log.i("Matrix.AnrTracer", var7.toString());
      this.c = Looper.getMainLooper().getThread();
      this.b = new Handler(Looper.getMainLooper());
      HandlerThread var8 = new HandlerThread("ANR HANDLER THREAD");
      this.o = var8;
      var8.start();
      this.g = new Handler(this.o.getLooper());
   }

   static String a(Thread var0) {
      StringBuilder var4 = new StringBuilder();
      StackTraceElement[] var3 = var0.getStackTrace();
      var4.append(var0.getName());
      var4.append(" ");
      var4.append(var0.getPriority());
      var4.append(" ");
      var4.append(var0.getState());
      var4.append("\n");
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         String var5 = var3[var1].toString();
         var4.append("  at  ");
         var4.append(var5);
         var4.append('\n');
      }

      var4.append("\n");
      return var4.toString();
   }

   static boolean a(StringBuilder var0) {
      Set var4 = Thread.getAllStackTraces().entrySet();
      if (var4.size() == 0) {
         return false;
      } else {
         Iterator var10 = var4.iterator();
         boolean var1 = false;

         while (var10.hasNext()) {
            Entry var5 = (Entry)var10.next();
            Thread var7 = (Thread)var5.getKey();
            StackTraceElement[] var11 = (StackTraceElement[])var5.getValue();
            if (var7.getId() == Looper.getMainLooper().getThread().getId()) {
               StringBuilder var12 = new StringBuilder();
               var12.append(var7.getName());
               var12.append(" ");
               var12.append(var7.getPriority());
               var12.append(" ");
               var12.append(var7.getState());
               var12.append("\n");
               int var9 = var11.length;

               for (int var8 = 0; var8 < var9; var8++) {
                  String var13 = var11[var8].toString();
                  var12.append("  at  ");
                  var12.append(var13);
                  var12.append('\n');
               }

               var12.append("\n");
               var0.insert(0, var12);
               var1 = true;
            } else {
               var0.append(var7.getName());
               var0.append(" ");
               var0.append(var7.getPriority());
               var0.append(" ");
               var0.append(var7.getState());
               var0.append("\n");
               int var3 = var11.length;

               for (int var2 = 0; var2 < var3; var2++) {
                  String var6 = var11[var2].toString();
                  var0.append("  at  ");
                  var0.append(var6);
                  var0.append('\n');
               }

               var0.append("\n");
            }
         }

         if (!var1) {
            var0.insert(0, a(Looper.getMainLooper().getThread()));
         }

         return true;
      }
   }
}
