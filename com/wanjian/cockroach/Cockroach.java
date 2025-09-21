package com.wanjian.cockroach;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.os.Build.VERSION;
import android.os.Handler.Callback;
import com.wanjian.cockroach.compat.ActivityKillerV15_V20;
import com.wanjian.cockroach.compat.ActivityKillerV21_V23;
import com.wanjian.cockroach.compat.ActivityKillerV24_V25;
import com.wanjian.cockroach.compat.ActivityKillerV26;
import com.wanjian.cockroach.compat.ActivityKillerV28;
import com.wanjian.cockroach.compat.IActivityKiller;
import java.lang.Thread.UncaughtExceptionHandler;
import java.lang.reflect.Field;
import me.weishu.reflection.Reflection;

public final class Cockroach {
   private static IActivityKiller sActivityKiller;
   private static ExceptionHandler sExceptionHandler;
   private static boolean sInstalled;
   private static boolean sIsSafeMode;

   private Cockroach() {
   }

   private static void hookmH() throws Exception {
      Class var1 = Class.forName("android.app.ActivityThread");
      Object var0 = var1.getDeclaredMethod("currentActivityThread").invoke(null);
      Field var3 = var1.getDeclaredField("mH");
      var3.setAccessible(true);
      var0 = (Handler)var3.get(var0);
      Field var4 = Handler.class.getDeclaredField("mCallback");
      var4.setAccessible(true);
      var4.set(
         var0,
         new Callback((Handler)var0) {
            final Handler val$mhHandler;

            {
               this.val$mhHandler = var1;
            }

            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            public boolean handleMessage(Message var1) {
               if (VERSION.SDK_INT >= 28) {
                  if (var1.what == 159) {
                     try {
                        this.val$mhHandler.handleMessage(var1);
                     } catch (Throwable var53) {
                        Cockroach.sActivityKiller.finishLaunchActivity(var1);
                        Cockroach.notifyException(var53);
                        return true;
                     }

                     return true;
                  } else {
                     return false;
                  }
               } else {
                  int var2 = var1.what;
                  if (var2 != 104) {
                     if (var2 != 107) {
                        if (var2 != 109) {
                           switch (var2) {
                              case 100:
                                 try {
                                    this.val$mhHandler.handleMessage(var1);
                                 } catch (Throwable var56) {
                                    Cockroach.sActivityKiller.finishLaunchActivity(var1);
                                    Cockroach.notifyException(var56);
                                    return true;
                                 }

                                 return true;
                              case 101:
                                 try {
                                    this.val$mhHandler.handleMessage(var1);
                                 } catch (Throwable var55) {
                                    Cockroach.sActivityKiller.finishPauseActivity(var1);
                                    Cockroach.notifyException(var55);
                                    return true;
                                 }

                                 return true;
                              case 102:
                                 try {
                                    this.val$mhHandler.handleMessage(var1);
                                 } catch (Throwable var54) {
                                    Cockroach.sActivityKiller.finishPauseActivity(var1);
                                    Cockroach.notifyException(var54);
                                    return true;
                                 }

                                 return true;
                              default:
                                 return false;
                           }
                        } else {
                           try {
                              this.val$mhHandler.handleMessage(var1);
                           } catch (Throwable var57) {
                              Cockroach.notifyException(var57);
                              return true;
                           }

                           return true;
                        }
                     } else {
                        try {
                           this.val$mhHandler.handleMessage(var1);
                        } catch (Throwable var58) {
                           Cockroach.sActivityKiller.finishResumeActivity(var1);
                           Cockroach.notifyException(var58);
                           return true;
                        }

                        return true;
                     }
                  } else {
                     try {
                        this.val$mhHandler.handleMessage(var1);
                     } catch (Throwable var59) {
                        Cockroach.sActivityKiller.finishStopActivity(var1);
                        Cockroach.notifyException(var59);
                        return true;
                     }

                     return true;
                  }
               }
            }
         }
      );
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void initActivityKiller() {
      if (VERSION.SDK_INT >= 28) {
         sActivityKiller = new ActivityKillerV28();
      } else if (VERSION.SDK_INT >= 26) {
         sActivityKiller = new ActivityKillerV26();
      } else if (VERSION.SDK_INT == 25 || VERSION.SDK_INT == 24) {
         sActivityKiller = new ActivityKillerV24_V25();
      } else if (VERSION.SDK_INT >= 21 && VERSION.SDK_INT <= 23) {
         sActivityKiller = new ActivityKillerV21_V23();
      } else if (VERSION.SDK_INT >= 15 && VERSION.SDK_INT <= 20) {
         sActivityKiller = new ActivityKillerV15_V20();
      } else if (VERSION.SDK_INT < 15) {
         sActivityKiller = new ActivityKillerV15_V20();
      }

      try {
         hookmH();
      } catch (Throwable var2) {
         var2.printStackTrace();
         return;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void install(Context var0, ExceptionHandler var1) {
      if (!sInstalled) {
         label22:
         try {
            Reflection.unseal(var0);
         } catch (Throwable var3) {
            var3.printStackTrace();
            break label22;
         }

         sInstalled = true;
         sExceptionHandler = var1;
         initActivityKiller();
         Thread.setDefaultUncaughtExceptionHandler(new UncaughtExceptionHandler() {
            @Override
            public void uncaughtException(Thread var1, Throwable var2) {
               if (Cockroach.sExceptionHandler != null) {
                  Cockroach.sExceptionHandler.uncaughtExceptionHappened(var1, var2);
               }

               if (var1 == Looper.getMainLooper().getThread()) {
                  Cockroach.isChoreographerException(var2);
                  Cockroach.safeMode();
               }
            }
         });
      }
   }

   private static void isChoreographerException(Throwable var0) {
      if (var0 != null && sExceptionHandler != null) {
         StackTraceElement[] var2 = var0.getStackTrace();
         if (var2 == null) {
            return;
         }

         for (int var1 = var2.length - 1; var1 > -1; var1--) {
            if (var2.length - var1 > 20) {
               return;
            }

            StackTraceElement var3 = var2[var1];
            if ("android.view.Choreographer".equals(var3.getClassName())
               && "Choreographer.java".equals(var3.getFileName())
               && "doFrame".equals(var3.getMethodName())) {
               sExceptionHandler.mayBeBlackScreen(var0);
               return;
            }
         }
      }
   }

   public static boolean isSafeMode() {
      return sIsSafeMode;
   }

   private static void notifyException(Throwable var0) {
      if (sExceptionHandler != null) {
         if (isSafeMode()) {
            sExceptionHandler.bandageExceptionHappened(var0);
         } else {
            sExceptionHandler.uncaughtExceptionHappened(Looper.getMainLooper().getThread(), var0);
            safeMode();
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void safeMode() {
      sIsSafeMode = true;
      ExceptionHandler var0 = sExceptionHandler;
      if (var0 != null) {
         var0.enterSafeMode();
      }

      while (true) {
         try {
            Looper.loop();
         } catch (Throwable var2) {
            isChoreographerException(var2);
            if (sExceptionHandler != null) {
               sExceptionHandler.bandageExceptionHappened(var2);
            }
            continue;
         }
      }
   }
}
