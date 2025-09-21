package androidx.core.app;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Looper;
import android.os.Build.VERSION;
import android.util.Log;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.List;

final class ActivityRecreator {
   private static final String LOG_TAG = "ActivityRecreator";
   protected static final Class<?> activityThreadClass;
   private static final Handler mainHandler = new Handler(Looper.getMainLooper());
   protected static final Field mainThreadField = getMainThreadField();
   protected static final Method performStopActivity2ParamsMethod;
   protected static final Method performStopActivity3ParamsMethod;
   protected static final Method requestRelaunchActivityMethod;
   protected static final Field tokenField = getTokenField();

   static {
      Class var0 = getActivityThreadClass();
      activityThreadClass = var0;
      performStopActivity3ParamsMethod = getPerformStopActivity3Params(var0);
      performStopActivity2ParamsMethod = getPerformStopActivity2Params(var0);
      requestRelaunchActivityMethod = getRequestRelaunchActivityMethod(var0);
   }

   private ActivityRecreator() {
   }

   private static Class<?> getActivityThreadClass() {
      try {
         return Class.forName("android.app.ActivityThread");
      } finally {
         ;
      }
   }

   private static Field getMainThreadField() {
      try {
         Field var0 = Activity.class.getDeclaredField("mMainThread");
         var0.setAccessible(true);
         return var0;
      } finally {
         ;
      }
   }

   private static Method getPerformStopActivity2Params(Class<?> var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            Method var3 = var0.getDeclaredMethod("performStopActivity", IBinder.class, boolean.class);
            var3.setAccessible(true);
            return var3;
         } finally {
            ;
         }
      }
   }

   private static Method getPerformStopActivity3Params(Class<?> var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            Method var3 = var0.getDeclaredMethod("performStopActivity", IBinder.class, boolean.class, String.class);
            var3.setAccessible(true);
            return var3;
         } finally {
            ;
         }
      }
   }

   private static Method getRequestRelaunchActivityMethod(Class<?> var0) {
      if (needsRelaunchCall() && var0 != null) {
         try {
            Method var3 = var0.getDeclaredMethod(
               "requestRelaunchActivity",
               IBinder.class,
               List.class,
               List.class,
               int.class,
               boolean.class,
               Configuration.class,
               Configuration.class,
               boolean.class,
               boolean.class
            );
            var3.setAccessible(true);
            return var3;
         } finally {
            return null;
         }
      } else {
         return null;
      }
   }

   private static Field getTokenField() {
      try {
         Field var0 = Activity.class.getDeclaredField("mToken");
         var0.setAccessible(true);
         return var0;
      } finally {
         ;
      }
   }

   private static boolean needsRelaunchCall() {
      boolean var0;
      if (VERSION.SDK_INT != 26 && VERSION.SDK_INT != 27) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected static boolean queueOnStopIfNecessary(Object var0, int var1, Activity var2) {
      Throwable var10000;
      label87: {
         Object var3;
         try {
            var3 = tokenField.get(var2);
         } catch (Throwable var16) {
            var10000 = var16;
            boolean var10001 = false;
            break label87;
         }

         if (var3 != var0) {
            return false;
         }

         try {
            if (var2.hashCode() != var1) {
               return false;
            }
         } catch (Throwable var15) {
            var10000 = var15;
            boolean var20 = false;
            break label87;
         }

         label74:
         try {
            var0 = mainThreadField.get(var2);
            Handler var4 = mainHandler;
            Runnable var19 = new Runnable(var0, var3) {
               final Object val$activityThread;
               final Object val$token;

               {
                  this.val$activityThread = var1;
                  this.val$token = var2;
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public void run() {
                  RuntimeException var1;
                  try {
                     try {
                        if (ActivityRecreator.performStopActivity3ParamsMethod != null) {
                           ActivityRecreator.performStopActivity3ParamsMethod.invoke(this.val$activityThread, this.val$token, false, "AppCompat recreation");
                        } else {
                           ActivityRecreator.performStopActivity2ParamsMethod.invoke(this.val$activityThread, this.val$token, false);
                        }

                        return;
                     } catch (RuntimeException var4) {
                        var1 = var4;
                     }
                  } catch (Throwable var5) {
                     Log.e("ActivityRecreator", "Exception while invoking performStopActivity", var5);
                     return;
                  }

                  if (var1.getClass() == RuntimeException.class && var1.getMessage() != null && var1.getMessage().startsWith("Unable to stop")) {
                     throw var1;
                  }
               }
            };
            var4.postAtFrontOfQueue(var19);
            return true;
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var21 = false;
            break label74;
         }
      }

      var0 = var10000;
      Log.e("ActivityRecreator", "Exception while fetching field values", var0);
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static boolean recreate(Activity var0) {
      if (VERSION.SDK_INT >= 28) {
         var0.recreate();
         return true;
      } else if (needsRelaunchCall() && requestRelaunchActivityMethod == null) {
         return false;
      } else if (performStopActivity2ParamsMethod == null && performStopActivity3ParamsMethod == null) {
         return false;
      } else {
         Object var5;
         try {
            var5 = tokenField.get(var0);
         } catch (Throwable var62) {
            boolean var10001 = false;
            return false;
         }

         if (var5 == null) {
            return false;
         } else {
            Object var4;
            try {
               var4 = mainThreadField.get(var0);
            } catch (Throwable var61) {
               boolean var67 = false;
               return false;
            }

            if (var4 == null) {
               return false;
            } else {
               Application var1;
               ActivityRecreator.LifecycleCheckCallbacks var2;
               Handler var3;
               try {
                  var1 = var0.getApplication();
                  var2 = new ActivityRecreator.LifecycleCheckCallbacks(var0);
                  var1.registerActivityLifecycleCallbacks(var2);
                  var3 = mainHandler;
                  Runnable var6 = new Runnable(var2, var5) {
                     final ActivityRecreator.LifecycleCheckCallbacks val$callbacks;
                     final Object val$token;

                     {
                        this.val$callbacks = var1;
                        this.val$token = var2;
                     }

                     @Override
                     public void run() {
                        this.val$callbacks.currentlyRecreatingToken = this.val$token;
                     }
                  };
                  var3.post(var6);
               } catch (Throwable var60) {
                  boolean var68 = false;
                  return false;
               }

               label407: {
                  Throwable var10000;
                  label383: {
                     try {
                        if (needsRelaunchCall()) {
                           requestRelaunchActivityMethod.invoke(var4, var5, null, null, 0, false, null, null, false, false);
                           break label407;
                        }
                     } catch (Throwable var59) {
                        var10000 = var59;
                        boolean var69 = false;
                        break label383;
                     }

                     label377:
                     try {
                        var0.recreate();
                        break label407;
                     } catch (Throwable var58) {
                        var10000 = var58;
                        boolean var70 = false;
                        break label377;
                     }
                  }

                  Throwable var63 = var10000;

                  try {
                     var3 = mainHandler;
                     var4 = new Runnable(var1, var2) {
                        final Application val$application;
                        final ActivityRecreator.LifecycleCheckCallbacks val$callbacks;

                        {
                           this.val$application = var1;
                           this.val$callbacks = var2;
                        }

                        @Override
                        public void run() {
                           this.val$application.unregisterActivityLifecycleCallbacks(this.val$callbacks);
                        }
                     };
                     var3.post((Runnable)var4);
                     throw var63;
                  } catch (Throwable var56) {
                     boolean var71 = false;
                     return false;
                  }
               }

               try {
                  Runnable var64 = new Runnable(var1, var2) {
                     final Application val$application;
                     final ActivityRecreator.LifecycleCheckCallbacks val$callbacks;

                     {
                        this.val$application = var1;
                        this.val$callbacks = var2;
                     }

                     @Override
                     public void run() {
                        this.val$application.unregisterActivityLifecycleCallbacks(this.val$callbacks);
                     }
                  };
                  var3.post(var64);
                  return true;
               } catch (Throwable var57) {
                  boolean var72 = false;
                  return false;
               }
            }
         }
      }
   }

   private static final class LifecycleCheckCallbacks implements ActivityLifecycleCallbacks {
      Object currentlyRecreatingToken;
      private Activity mActivity;
      private boolean mDestroyed;
      private final int mRecreatingHashCode;
      private boolean mStarted = false;
      private boolean mStopQueued;

      LifecycleCheckCallbacks(Activity var1) {
         this.mDestroyed = false;
         this.mStopQueued = false;
         this.mActivity = var1;
         this.mRecreatingHashCode = var1.hashCode();
      }

      public void onActivityCreated(Activity var1, Bundle var2) {
      }

      public void onActivityDestroyed(Activity var1) {
         if (this.mActivity == var1) {
            this.mActivity = null;
            this.mDestroyed = true;
         }
      }

      public void onActivityPaused(Activity var1) {
         if (this.mDestroyed
            && !this.mStopQueued
            && !this.mStarted
            && ActivityRecreator.queueOnStopIfNecessary(this.currentlyRecreatingToken, this.mRecreatingHashCode, var1)) {
            this.mStopQueued = true;
            this.currentlyRecreatingToken = null;
         }
      }

      public void onActivityResumed(Activity var1) {
      }

      public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
      }

      public void onActivityStarted(Activity var1) {
         if (this.mActivity == var1) {
            this.mStarted = true;
         }
      }

      public void onActivityStopped(Activity var1) {
      }
   }
}
