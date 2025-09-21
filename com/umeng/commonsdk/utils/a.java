package com.umeng.commonsdk.utils;

import android.os.Handler;
import android.os.HandlerThread;
import android.os.Looper;
import android.os.Message;
import android.os.SystemClock;
import android.os.Handler.Callback;

public abstract class a {
   private static final int e = 1;
   private final long a;
   private final long b;
   private long c;
   private boolean d = false;
   private HandlerThread f;
   private Handler g;
   private Callback h = new Callback(this) {
      final a a;

      {
         this.a = var1;
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public boolean handleMessage(Message var1) {
         a var97 = this.a;
         synchronized (var97){} // $VF: monitorenter 

         Throwable var10000;
         label540: {
            try {
               if (this.a.d) {
                  // $VF: monitorexit
                  return true;
               }
            } catch (Throwable var96) {
               var10000 = var96;
               boolean var10001 = false;
               break label540;
            }

            long var2;
            try {
               var2 = this.a.c - SystemClock.elapsedRealtime();
            } catch (Throwable var95) {
               var10000 = var95;
               boolean var99 = false;
               break label540;
            }

            if (var2 <= 0L) {
               try {
                  this.a.c();
                  if (this.a.f != null) {
                     this.a.f.quit();
                  }
               } catch (Throwable var94) {
                  var10000 = var94;
                  boolean var100 = false;
                  break label540;
               }
            } else {
               label541: {
                  try {
                     if (var2 < this.a.b) {
                        this.a.g.sendMessageDelayed(this.a.g.obtainMessage(1), var2);
                        break label541;
                     }
                  } catch (Throwable var93) {
                     var10000 = var93;
                     boolean var101 = false;
                     break label540;
                  }

                  try {
                     long var4 = SystemClock.elapsedRealtime();
                     this.a.a(var2);
                     var2 = var4 + this.a.b - SystemClock.elapsedRealtime();
                  } catch (Throwable var92) {
                     var10000 = var92;
                     boolean var102 = false;
                     break label540;
                  }

                  while (var2 < 0L) {
                     try {
                        var2 += this.a.b;
                     } catch (Throwable var91) {
                        var10000 = var91;
                        boolean var103 = false;
                        break label540;
                     }
                  }

                  try {
                     this.a.g.sendMessageDelayed(this.a.g.obtainMessage(1), var2);
                  } catch (Throwable var90) {
                     var10000 = var90;
                     boolean var104 = false;
                     break label540;
                  }
               }
            }

            label502:
            try {
               // $VF: monitorexit
               return false;
            } catch (Throwable var89) {
               var10000 = var89;
               boolean var105 = false;
               break label502;
            }
         }

         while (true) {
            Throwable var6 = var10000;

            try {
               // $VF: monitorexit
               throw var6;
            } catch (Throwable var88) {
               var10000 = var88;
               boolean var106 = false;
               continue;
            }
         }
      }
   };

   public a(long var1, long var3) {
      this.a = var1;
      this.b = var3;
      if (!this.d()) {
         HandlerThread var5 = new HandlerThread("CountDownTimerThread");
         this.f = var5;
         var5.start();
         this.g = new Handler(this.f.getLooper(), this.h);
      } else {
         this.g = new Handler(this.h);
      }
   }

   private boolean d() {
      return Looper.getMainLooper().getThread().equals(Thread.currentThread());
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void a() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.d = true;
         this.g.removeMessages(1);
      } finally {
         // $VF: monitorexit
      }
   }

   public abstract void a(long var1);

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final a b() {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.d = false;
         if (this.a > 0L) {
            this.c = SystemClock.elapsedRealtime() + this.a;
            Handler var1 = this.g;
            var1.sendMessage(var1.obtainMessage(1));
            return this;
         }

         this.c();
      } finally {
         // $VF: monitorexit
      }

      return this;
   }

   public abstract void c();
}
