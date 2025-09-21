package com.efs.sdk.launch;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.os.Looper;
import android.text.TextUtils;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;

public class LaunchManager {
   public static final String APP_ATTACH_BASE_CONTEXT = "app_attachBaseContext";
   public static final String APP_CONSTRUCT = "app_<init>";
   public static final String APP_ON_CREATE = "app_onCreate";
   public static final String PAGE_ON_CREATE = "page_onCreate";
   public static final String PAGE_ON_RESUME = "page_onResume";
   public static final String PAGE_ON_RE_START = "page_onReStart";
   public static final String PAGE_ON_START = "page_onStart";
   public static final String PAGE_ON_STOP = "page_onStop";
   public static final String PAGE_ON_WINDOW = "page_on_window";
   private static LaunchConfigManager a;
   private static Context b;
   private static EfsReporter c;
   private static boolean d;
   public static boolean isDebug;

   public static LaunchConfigManager getLaunchConfigManager() {
      return a;
   }

   public static EfsReporter getReporter() {
      return c;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void init(Context var0, EfsReporter var1) {
      Throwable var10000;
      label172: {
         if (var0 == null || var1 == null) {
            try {
               if (isDebug) {
                  Log.e("LaunchManager", "init launch manager error! parameter is null!");
                  return;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label172;
            }
         }

         Context var2;
         try {
            var2 = var0.getApplicationContext();
            if (!com.efs.sdk.launch.c.e(var2)) {
               if (isDebug) {
                  Log.e("LaunchManager", "Non main process !");
               }

               return;
            }
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label172;
         }

         try {
            if (isInit()) {
               if (isDebug) {
                  Log.e("LaunchManager", "invalid init ！");
               }

               return;
            }
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var27 = false;
            break label172;
         }

         label152:
         try {
            b = var0.getApplicationContext();
            c = var1;
            LaunchConfigManager var3 = new LaunchConfigManager(var0, var1);
            a = var3;
            d = true;
            Runnable var25 = new Runnable(var2) {
               final Context a;

               {
                  this.a = var1;
               }

               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               @Override
               public final void run() {
                  try {
                     com.efs.sdk.launch.b.a(this.a, null);
                  } catch (Throwable var3) {
                     var3.printStackTrace();
                     return;
                  }
               }
            };
            com.efs.sdk.launch.a.a(var25);
            return;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var28 = false;
            break label152;
         }
      }

      Throwable var24 = var10000;
      var24.printStackTrace();
   }

   public static boolean isInit() {
      return d;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void onTraceApp(Application var0, String var1, boolean var2) {
      Throwable var10000;
      label163: {
         label160: {
            if (var0 != null) {
               try {
                  if (!TextUtils.isEmpty(var1)) {
                     break label160;
                  }
               } catch (Throwable var22) {
                  var10000 = var22;
                  boolean var10001 = false;
                  break label163;
               }
            }

            try {
               if (isDebug) {
                  Log.e("LaunchManager", "--->>> onTrace parameter is Illegal !");
               }

               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var24 = false;
               break label163;
            }
         }

         try {
            if (!var1.equals("app_attachBaseContext") && Looper.getMainLooper() != Looper.myLooper()) {
               if (isDebug) {
                  Log.e("LaunchManager", "Non main thread ！");
               }

               return;
            }
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var25 = false;
            break label163;
         }

         label148:
         try {
            com.efs.sdk.launch.b.a(var1, var2);
            return;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var26 = false;
            break label148;
         }
      }

      Throwable var23 = var10000;
      var23.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void onTraceBegin(Context var0, String var1, long var2) {
      Throwable var10000;
      label254: {
         label238:
         if (var0 != null) {
            try {
               if (TextUtils.isEmpty(var1)) {
                  break label238;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label254;
            }

            try {
               var0.getApplicationContext();
               if (Looper.getMainLooper() != Looper.myLooper()) {
                  if (isDebug) {
                     Log.e("LaunchManager", "Non main thread ！");
                  }

                  return;
               }
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var35 = false;
               break label254;
            }

            try {
               if (var1.length() > 10) {
                  if (isDebug) {
                     Log.e("LaunchManager", "--->>> method name over length !");
                  }

                  return;
               }
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var36 = false;
               break label254;
            }

            try {
               com.efs.sdk.launch.b.a(var1, var2);
               return;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var37 = false;
               break label254;
            }
         }

         label227:
         try {
            if (isDebug) {
               Log.e("LaunchManager", "--->>> onTraceBegin parameter is Illegal !");
            }

            return;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var38 = false;
            break label227;
         }
      }

      Throwable var34 = var10000;
      var34.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void onTraceEnd(Context var0, String var1, long var2) {
      Throwable var10000;
      label254: {
         label238:
         if (var0 != null) {
            try {
               if (TextUtils.isEmpty(var1)) {
                  break label238;
               }
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var10001 = false;
               break label254;
            }

            try {
               var0.getApplicationContext();
               if (Looper.getMainLooper() != Looper.myLooper()) {
                  if (isDebug) {
                     Log.e("LaunchManager", "Non main thread ！");
                  }

                  return;
               }
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var35 = false;
               break label254;
            }

            try {
               if (var1.length() > 10) {
                  if (isDebug) {
                     Log.e("LaunchManager", "--->>> method name over length !");
                  }

                  return;
               }
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var36 = false;
               break label254;
            }

            try {
               com.efs.sdk.launch.b.b(var1, var2);
               return;
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var37 = false;
               break label254;
            }
         }

         label227:
         try {
            if (isDebug) {
               Log.e("LaunchManager", "--->>> onTraceBegin parameter is Illegal !");
            }

            return;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var38 = false;
            break label227;
         }
      }

      Throwable var34 = var10000;
      var34.printStackTrace();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void onTracePage(Activity var0, String var1, boolean var2) {
      Throwable var10000;
      label186: {
         label170:
         if (var0 != null) {
            try {
               if (TextUtils.isEmpty(var1)) {
                  break label170;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var10001 = false;
               break label186;
            }

            try {
               var0.getApplicationContext();
               if (Looper.getMainLooper() != Looper.myLooper()) {
                  if (isDebug) {
                     Log.e("LaunchManager", "Non main thread ！");
                  }

                  return;
               }
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var24 = false;
               break label186;
            }

            try {
               com.efs.sdk.launch.b.a(var0, var1, var2);
               return;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var25 = false;
               break label186;
            }
         }

         label161:
         try {
            if (isDebug) {
               Log.e("LaunchManager", "--->>> onTrace parameter is Illegal !");
            }

            return;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var26 = false;
            break label161;
         }
      }

      Throwable var23 = var10000;
      var23.printStackTrace();
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void sendLaunchCache(Context var0, String var1) {
      if (var0 != null && var1 != null) {
         try {
            if (!TextUtils.isEmpty(var1)) {
               com.efs.sdk.launch.b.a(var0, var1);
               return;
            }
         } catch (Throwable var3) {
            var3.printStackTrace();
            return;
         }
      }
   }
}
