package com.umeng.commonsdk.internal.utils;

import android.app.ActivityManager;
import android.app.ActivityManager.MemoryInfo;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageManager.NameNotFoundException;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.os.Build;
import android.os.Environment;
import android.os.SystemClock;
import android.util.DisplayMetrics;
import android.view.inputmethod.InputMethodInfo;
import android.view.inputmethod.InputMethodManager;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.statistics.common.ULog;
import java.io.File;
import java.lang.reflect.Method;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

public class a {
   public static float a(Context var0) {
      float var1 = 0.0F;
      if (var0 == null) {
         return 0.0F;
      } else {
         Configuration var3 = new Configuration();

         float var2;
         try {
            var3.updateFrom(var0.getResources().getConfiguration());
            var2 = var3.fontScale;
         } catch (Exception var4) {
            StringBuilder var5 = new StringBuilder();
            var5.append("getFontSize:");
            var5.append(var4.getMessage());
            ULog.e(var5.toString());
            return var1;
         }

         return var2;
      }
   }

   public static long a(Context var0, String var1) {
      long var2 = 0L;
      if (var0 == null) {
         return 0L;
      } else {
         long var4;
         try {
            var4 = var0.getPackageManager().getPackageInfo(var1, 0).firstInstallTime;
         } catch (NameNotFoundException var6) {
            UMCrashManager.reportCrash(var0, var6);
            StringBuilder var7 = new StringBuilder();
            var7.append("getAppFirstInstallTime");
            var7.append(var6.getMessage());
            ULog.e(var7.toString());
            return var2;
         }

         return var4;
      }
   }

   public static boolean a() {
      return g.a();
   }

   public static long b(Context var0, String var1) {
      long var4 = 0L;
      if (var0 == null) {
         return 0L;
      } else {
         long var2;
         try {
            var2 = var0.getPackageManager().getPackageInfo(var1, 0).lastUpdateTime;
         } catch (NameNotFoundException var6) {
            UMCrashManager.reportCrash(var0, var6);
            StringBuilder var7 = new StringBuilder();
            var7.append("getAppLastUpdateTime:");
            var7.append(var6.getMessage());
            ULog.e(var7.toString());
            var2 = var4;
         }

         return var2;
      }
   }

   public static String b() {
      return new SimpleDateFormat().format(new Date());
   }

   public static void b(Context var0) {
   }

   public static int c(Context var0) {
      if (var0 == null) {
         return 0;
      } else {
         Resources var1 = var0.getResources();
         return var1.getDimensionPixelSize(var1.getIdentifier("status_bar_height", "dimen", "android"));
      }
   }

   public static String c() {
      return f.a("df");
   }

   public static String c(Context var0, String var1) {
      try {
         var1 = var0.getPackageManager().getInstallerPackageName(var1);
      } catch (Exception var2) {
         UMCrashManager.reportCrash(var0, var2);
         StringBuilder var3 = new StringBuilder();
         var3.append("getAppInstaller:");
         var3.append(var2.getMessage());
         ULog.e(var3.toString());
         return null;
      }

      return var1;
   }

   public static int d(Context var0) {
      if (var0 == null) {
         return 0;
      } else {
         Resources var1 = var0.getResources();
         return var1.getDimensionPixelSize(var1.getIdentifier("navigation_bar_height", "dimen", "android"));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static int d(Context var0, String var1) {
      int var2 = 0;
      if (var0 == null) {
         return 0;
      } else {
         NameNotFoundException var10000;
         label29: {
            try {
               var6 = var0.getPackageManager().getPackageInfo(var1, 0).applicationInfo;
            } catch (NameNotFoundException var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label29;
            }

            if (var6 == null) {
               return var2;
            }

            try {
               var2 = var6.uid;
               return var2;
            } catch (NameNotFoundException var3) {
               var10000 = var3;
               boolean var8 = false;
            }
         }

         NameNotFoundException var7 = var10000;
         UMCrashManager.reportCrash(var0, var7);
         StringBuilder var5 = new StringBuilder();
         var5.append("getAppUid:");
         var5.append(var7.getMessage());
         ULog.e(var5.toString());
         return 0;
      }
   }

   public static long d() {
      return System.currentTimeMillis() - SystemClock.elapsedRealtime();
   }

   public static DisplayMetrics e(Context var0) {
      return var0 == null ? null : var0.getResources().getDisplayMetrics();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String e() {
      String var1 = null;
      String var0 = var1;

      Exception var10000;
      label55: {
         Method var2;
         try {
            var2 = Build.class.getDeclaredMethod("getString", String.class);
         } catch (Exception var7) {
            var10000 = var7;
            boolean var10001 = false;
            break label55;
         }

         var0 = var1;

         try {
            var2.setAccessible(true);
         } catch (Exception var6) {
            var10000 = var6;
            boolean var12 = false;
            break label55;
         }

         var0 = var1;

         try {
            var10 = var2.invoke(null, "net.hostname").toString();
         } catch (Exception var5) {
            var10000 = var5;
            boolean var13 = false;
            break label55;
         }

         if (var10 == null) {
            return var10;
         }

         var0 = var10;
         var1 = var10;

         try {
            if (var10.equalsIgnoreCase("")) {
               return var1;
            }
         } catch (Exception var4) {
            var10000 = var4;
            boolean var14 = false;
            break label55;
         }

         var0 = var10;

         try {
            var1 = HelperUtils.getUmengMD5(var10);
            return var1;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var15 = false;
         }
      }

      Exception var9 = var10000;
      StringBuilder var11 = new StringBuilder();
      var11.append("getHostName:");
      var11.append(var9.getMessage());
      ULog.e(var11.toString());
      return var0;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static String e(Context var0, String var1) {
      Object var2 = null;
      if (var0 == null) {
         return null;
      } else {
         Exception var10000;
         label30: {
            ApplicationInfo var3;
            try {
               var3 = var0.getPackageManager().getApplicationInfo(var1, 128);
            } catch (Exception var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label30;
            }

            if (var3 == null) {
               return (String)var2;
            }

            try {
               return (String)var3.loadLabel(var0.getPackageManager());
            } catch (Exception var4) {
               var10000 = var4;
               boolean var9 = false;
            }
         }

         Exception var8 = var10000;
         StringBuilder var6 = new StringBuilder();
         var6.append("getLabel:");
         var6.append(var8.getMessage());
         ULog.e(var6.toString());
         return (String)var2;
      }
   }

   public static List<InputMethodInfo> f(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         InputMethodManager var1 = (InputMethodManager)var0.getSystemService("input_method");
         return var1 == null ? null : var1.getInputMethodList();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static List<com.umeng.commonsdk.internal.utils.a.a> g(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         ArrayList var3 = new ArrayList();

         Exception var10000;
         label55: {
            String[] var13;
            try {
               StringBuilder var4 = new StringBuilder();
               var4.append(Environment.getExternalStorageDirectory());
               var4.append("/Android/data/");
               File var5 = new File(var4.toString());
               if (!var5.isDirectory()) {
                  return var3;
               }

               var13 = var5.list();
            } catch (Exception var9) {
               var10000 = var9;
               boolean var10001 = false;
               break label55;
            }

            if (var13 == null) {
               return var3;
            }

            int var2;
            try {
               if (var13.length <= 0) {
                  return var3;
               }

               var2 = var13.length;
            } catch (Exception var8) {
               var10000 = var8;
               boolean var14 = false;
               break label55;
            }

            int var1 = 0;

            while (true) {
               if (var1 >= var2) {
                  return var3;
               }

               String var6 = var13[var1];
               if (var6 != null) {
                  try {
                     if (!var6.startsWith(".")) {
                        com.umeng.commonsdk.internal.utils.a.a var12 = new com.umeng.commonsdk.internal.utils.a.a();
                        var12.a = var6;
                        var12.b = e(var0, var6);
                        var3.add(var12);
                     }
                  } catch (Exception var7) {
                     var10000 = var7;
                     boolean var15 = false;
                     break;
                  }
               }

               var1++;
            }
         }

         Exception var11 = var10000;
         StringBuilder var10 = new StringBuilder();
         var10.append("getAppList:");
         var10.append(var11.getMessage());
         ULog.e(var10.toString());
         return var3;
      }
   }

   public static MemoryInfo h(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         ActivityManager var1 = (ActivityManager)var0.getSystemService("activity");
         if (var1 == null) {
            return null;
         } else {
            MemoryInfo var2 = new MemoryInfo();
            var1.getMemoryInfo(var2);
            return var2;
         }
      }
   }

   public static String i(Context var0) {
      return null;
   }

   public static String j(Context var0) {
      return null;
   }

   public static class a {
      public String a;
      public String b;
   }
}
