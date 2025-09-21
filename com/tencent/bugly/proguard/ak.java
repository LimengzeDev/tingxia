package com.tencent.bugly.proguard;

import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;

public final class ak {
   private static final AtomicInteger a = new AtomicInteger(1);
   private static ak b;
   private ScheduledExecutorService c = null;

   protected ak() {
      ScheduledExecutorService var1 = Executors.newScheduledThreadPool(3, new ThreadFactory(this) {
         final ak a;

         {
            this.a = var1;
         }

         @Override
         public final Thread newThread(Runnable var1) {
            Thread var3 = new Thread(var1);
            StringBuilder var2 = new StringBuilder("BuglyThread-");
            var2.append(ak.a.getAndIncrement());
            var3.setName(var2.toString());
            return var3;
         }
      });
      this.c = var1;
      if (var1 == null || var1.isShutdown()) {
         al.d("[AsyncTaskHandler] ScheduledExecutorService is not valiable!");
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ak a() {
      Class<ak> var0 = ak.class;
      synchronized (var0){} // $VF: monitorenter 

      ak var4;
      try {
         if (b == null) {
            var4 = new ak();
            b = var4;
         }

         var4 = b;
      } finally {
         // $VF: monitorexit
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean a(Runnable var1) {
      synchronized (this){} // $VF: monitorenter 

      label224: {
         Throwable var10000;
         label223: {
            try {
               if (!this.c()) {
                  al.d("[AsyncTaskHandler] Async handler was closed, should not post task.");
                  break label224;
               }
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var10001 = false;
               break label223;
            }

            label216:
            if (var1 == null) {
               try {
                  al.d("[AsyncTaskHandler] Task input is null.");
               } catch (Throwable var28) {
                  var10000 = var28;
                  boolean var34 = false;
                  break label216;
               }

               // $VF: monitorexit
               return false;
            } else {
               label228: {
                  try {
                     al.c("[AsyncTaskHandler] Post a normal task: %s", var1.getClass().getName());
                  } catch (Throwable var30) {
                     var10000 = var30;
                     boolean var35 = false;
                     break label228;
                  }

                  try {
                     this.c.execute(var1);
                  } catch (Throwable var29) {
                     Throwable var32 = var29;

                     try {
                        if (p.c) {
                           var32.printStackTrace();
                        }
                     } catch (Throwable var27) {
                        var10000 = var27;
                        boolean var36 = false;
                        break label228;
                     }

                     // $VF: monitorexit
                     return false;
                  }

                  // $VF: monitorexit
                  return true;
               }
            }
         }

         Throwable var33 = var10000;
         // $VF: monitorexit
         throw var33;
      }

      // $VF: monitorexit
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean a(Runnable var1, long var2) {
      synchronized (this){} // $VF: monitorenter 

      label188: {
         Throwable var10000;
         label194: {
            try {
               if (!this.c()) {
                  al.d("[AsyncTaskHandler] Async handler was closed, should not post task.");
                  break label188;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label194;
            }

            if (var2 <= 0L) {
               var2 = 0L;
            }

            try {
               al.c("[AsyncTaskHandler] Post a delay(time: %dms) task: %s", var2, var1.getClass().getName());
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var26 = false;
               break label194;
            }

            try {
               this.c.schedule(var1, var2, TimeUnit.MILLISECONDS);
            } catch (Throwable var21) {
               Throwable var24 = var21;

               try {
                  if (p.c) {
                     var24.printStackTrace();
                  }
               } catch (Throwable var20) {
                  var10000 = var20;
                  boolean var27 = false;
                  break label194;
               }

               // $VF: monitorexit
               return false;
            }

            // $VF: monitorexit
            return true;
         }

         Throwable var25 = var10000;
         // $VF: monitorexit
         throw var25;
      }

      // $VF: monitorexit
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void b() {
      synchronized (this){} // $VF: monitorenter 

      label59: {
         Throwable var10000;
         label63: {
            ScheduledExecutorService var1;
            try {
               var1 = this.c;
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label63;
            }

            if (var1 == null) {
               break label59;
            }

            label54:
            try {
               if (!var1.isShutdown()) {
                  al.c("[AsyncTaskHandler] Close async handler.");
                  this.c.shutdownNow();
               }
               break label59;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var9 = false;
               break label54;
            }
         }

         Throwable var8 = var10000;
         // $VF: monitorexit
         throw var8;
      }

      // $VF: monitorexit
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final boolean c() {
      synchronized (this){} // $VF: monitorenter 

      boolean var9;
      label70: {
         label69: {
            Throwable var10000;
            label74: {
               ScheduledExecutorService var2;
               try {
                  var2 = this.c;
               } catch (Throwable var8) {
                  var10000 = var8;
                  boolean var10001 = false;
                  break label74;
               }

               if (var2 == null) {
                  break label69;
               }

               try {
                  var9 = var2.isShutdown();
               } catch (Throwable var7) {
                  var10000 = var7;
                  boolean var11 = false;
                  break label74;
               }

               if (!var9) {
                  var9 = true;
                  break label70;
               }
               break label69;
            }

            Throwable var10 = var10000;
            // $VF: monitorexit
            throw var10;
         }

         var9 = false;
      }

      // $VF: monitorexit
      return var9;
   }
}
