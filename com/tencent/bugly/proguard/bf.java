package com.tencent.bugly.proguard;

import android.os.Handler;
import android.os.SystemClock;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public final class bf implements Runnable {
   final Handler a;
   long b;
   boolean c;
   long d;
   private final String e;
   private final List<ba> f = new LinkedList<>();
   private final long g;

   bf(Handler var1, String var2) {
      this.a = var1;
      this.e = var2;
      this.b = 5000L;
      this.g = 5000L;
      this.c = true;
   }

   private Thread e() {
      return this.a.getLooper().getThread();
   }

   public final boolean a() {
      return !this.c && SystemClock.uptimeMillis() >= this.d + this.b;
   }

   public final long b() {
      return SystemClock.uptimeMillis() - this.d;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final List<ba> c() {
      long var2 = System.currentTimeMillis();
      List var4 = this.f;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label181: {
         ArrayList var5;
         try {
            var5 = new ArrayList(this.f.size());
         } catch (Throwable var26) {
            var10000 = var26;
            boolean var10001 = false;
            break label181;
         }

         int var1 = 0;

         while (true) {
            try {
               if (var1 >= this.f.size()) {
                  break;
               }

               ba var6 = this.f.get(var1);
               if (!var6.e && var2 - var6.b < 200000L) {
                  var5.add(var6);
                  var6.e = true;
               }
            } catch (Throwable var25) {
               var10000 = var25;
               boolean var28 = false;
               break label181;
            }

            var1++;
         }

         label162:
         try {
            // $VF: monitorexit
            return var5;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var29 = false;
            break label162;
         }
      }

      while (true) {
         Throwable var27 = var10000;

         try {
            // $VF: monitorexit
            throw var27;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var30 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void d() {
      StringBuilder var7 = new StringBuilder(1024);
      long var5 = System.nanoTime();

      label221: {
         SecurityException var10000;
         label225: {
            StackTraceElement[] var8;
            try {
               var8 = this.e().getStackTrace();
               if (var8.length == 0) {
                  var7.append("Thread does not have stack trace.\n");
                  break label221;
               }
            } catch (SecurityException var32) {
               var10000 = var32;
               boolean var10001 = false;
               break label225;
            }

            int var2;
            try {
               var2 = var8.length;
            } catch (SecurityException var31) {
               var10000 = var31;
               boolean var39 = false;
               break label225;
            }

            int var1 = 0;

            while (true) {
               if (var1 >= var2) {
                  break label221;
               }

               try {
                  var7.append(var8[var1]);
                  var7.append("\n");
               } catch (SecurityException var30) {
                  var10000 = var30;
                  boolean var40 = false;
                  break;
               }

               var1++;
            }
         }

         SecurityException var35 = var10000;
         var7.append("getStackTrace() encountered:\n");
         var7.append(var35.getMessage());
         var7.append("\n");
         al.a(var35);
      }

      long var3 = System.nanoTime();
      ba var36 = new ba(var7.toString(), System.currentTimeMillis());
      var36.d = var3 - var5;
      String var33 = this.e().getName();
      if (var33 == null) {
         var33 = "";
      }

      var36.a = var33;
      List var34 = this.f;
      synchronized (var34){} // $VF: monitorenter 

      while (true) {
         Throwable var38;
         label197: {
            try {
               if (this.f.size() >= 32) {
                  this.f.remove(0);
                  continue;
               }
            } catch (Throwable var29) {
               var38 = var29;
               boolean var41 = false;
               break label197;
            }

            label190:
            try {
               this.f.add(var36);
               // $VF: monitorexit
               return;
            } catch (Throwable var28) {
               var38 = var28;
               boolean var42 = false;
               break label190;
            }
         }

         while (true) {
            Throwable var37 = var38;

            try {
               // $VF: monitorexit
               throw var37;
            } catch (Throwable var27) {
               var38 = var27;
               boolean var43 = false;
               continue;
            }
         }
      }
   }

   @Override
   public final void run() {
      this.c = true;
      this.b = this.g;
   }
}
