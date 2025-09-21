package com.tencent.bugly.proguard;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.content.pm.ApplicationInfo;
import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.os.Process;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

public final class z {
   public static final String[] a = "@buglyAllChannel@".split(",");
   public static final String[] b = "@buglyAllChannelPriority@".split(",");

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(int var0) {
      FileReader var2;
      try {
         StringBuilder var3 = new StringBuilder("/proc/");
         var3.append(var0);
         var3.append("/cmdline");
         var2 = new FileReader(var3.toString());
      } finally {
         ;
      }

      String var59;
      label372: {
         Throwable var10000;
         label373: {
            char[] var4;
            try {
               var4 = new char[512];
               var2.read(var4);
            } catch (Throwable var56) {
               var10000 = var56;
               boolean var10001 = false;
               break label373;
            }

            int var1 = 0;

            while (var1 < 512 && var4[var1] != 0) {
               var1++;
            }

            label363:
            try {
               var59 = new String(var4);
               var59 = var59.substring(0, var1);
               break label372;
            } catch (Throwable var55) {
               var10000 = var55;
               boolean var60 = false;
               break label363;
            }
         }

         Throwable var57 = var10000;

         try {
            if (!al.a(var57)) {
               var57.printStackTrace();
            }
         } finally {
            if (var2 != null) {
               label340:
               try {
                  var2.close();
               } finally {
                  break label340;
               }
            }
         }

         return String.valueOf(var0);
      }

      try {
         var2.close();
      } finally {
         return var59;
      }

      return var59;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         try {
            return var0.getPackageName();
         } catch (Throwable var2) {
            if (!al.a(var2)) {
               var2.printStackTrace();
            }

            return "fail";
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static List<String> a(Map<String, String> var0) {
      if (var0 == null) {
         return null;
      } else {
         Throwable var10000;
         label250: {
            try {
               var32 = (String)var0.get("BUGLY_DISABLE");
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var10001 = false;
               break label250;
            }

            if (var32 == null) {
               return null;
            }

            try {
               if (var32.length() == 0) {
                  return null;
               }
            } catch (Throwable var30) {
               var10000 = var30;
               boolean var35 = false;
               break label250;
            }

            try {
               var33 = var32.split(",");
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var36 = false;
               break label250;
            }

            int var1 = 0;

            while (true) {
               try {
                  if (var1 >= var33.length) {
                     break;
                  }

                  var33[var1] = var33[var1].trim();
               } catch (Throwable var28) {
                  var10000 = var28;
                  boolean var37 = false;
                  break label250;
               }

               var1++;
            }

            label221:
            try {
               return Arrays.asList(var33);
            } catch (Throwable var27) {
               var10000 = var27;
               boolean var38 = false;
               break label221;
            }
         }

         Throwable var34 = var10000;
         if (!al.a(var34)) {
            var34.printStackTrace();
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a() {
      Throwable var10000;
      label59: {
         Iterator var11;
         try {
            Class var1 = Class.forName("android.app.ActivityThread");
            Field var2 = var1.getDeclaredField("sCurrentActivityThread");
            var2.setAccessible(true);
            Object var13 = var2.get(var1);
            Field var10 = var1.getDeclaredField("mActivities");
            var10.setAccessible(true);
            var11 = ((Map)var10.get(var13)).entrySet().iterator();
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label59;
         }

         while (true) {
            boolean var0;
            try {
               if (!var11.hasNext()) {
                  return false;
               }

               Entry var14 = (Entry)var11.next();
               Field var3 = Class.forName("android.app.ActivityThread$ActivityClientRecord").getDeclaredField("activity");
               var3.setAccessible(true);
               Activity var15 = (Activity)var3.get(var14.getValue());
               var3 = Activity.class.getDeclaredField("mResumed");
               var3.setAccessible(true);
               var0 = (Boolean)var3.get(var15);
            } catch (Throwable var8) {
               var10000 = var8;
               boolean var17 = false;
               break;
            }

            if (var0) {
               return true;
            }
         }
      }

      Throwable var12 = var10000;
      al.b(var12);
      return true;
   }

   public static boolean a(ActivityManager var0) {
      if (var0 == null) {
         al.c("is proc running, ActivityManager is null");
         return true;
      } else {
         List var2 = var0.getRunningAppProcesses();
         if (var2 == null) {
            al.c("running proc info list is empty, my proc not running.");
            return false;
         } else {
            int var1 = Process.myPid();
            Iterator var3 = var2.iterator();

            while (var3.hasNext()) {
               if (((RunningAppProcessInfo)var3.next()).pid == var1) {
                  al.c("my proc is running.");
                  return true;
               }
            }

            al.c("proc not in running proc info list, my proc not running.");
            return false;
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static PackageInfo b(Context var0) {
      try {
         String var1 = a(var0);
         return var0.getPackageManager().getPackageInfo(var1, 0);
      } catch (Throwable var3) {
         if (!al.a(var3)) {
            var3.printStackTrace();
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String c(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         Throwable var10000;
         label123: {
            PackageManager var1;
            try {
               var1 = var0.getPackageManager();
               var14 = var0.getApplicationInfo();
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label123;
            }

            if (var1 == null || var14 == null) {
               return null;
            }

            try {
               var15 = var1.getApplicationLabel(var14);
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               break label123;
            }

            if (var15 == null) {
               return null;
            }

            label104:
            try {
               return var15.toString();
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var18 = false;
               break label104;
            }
         }

         Throwable var16 = var10000;
         if (!al.a(var16)) {
            var16.printStackTrace();
         }

         return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static Map<String, String> d(Context var0) {
      Object var1 = null;
      if (var0 == null) {
         return null;
      } else {
         Throwable var10000;
         label1418: {
            ApplicationInfo var2;
            try {
               var2 = var0.getPackageManager().getApplicationInfo(var0.getPackageName(), 128);
            } catch (Throwable var308) {
               var10000 = var308;
               boolean var10001 = false;
               break label1418;
            }

            HashMap var309 = (HashMap)var1;

            try {
               if (var2.metaData == null) {
                  return var309;
               }

               var309 = new HashMap();
               var1 = var2.metaData.get("BUGLY_DISABLE");
            } catch (Throwable var307) {
               var10000 = var307;
               boolean var319 = false;
               break label1418;
            }

            if (var1 != null) {
               try {
                  var309.put("BUGLY_DISABLE", var1.toString());
               } catch (Throwable var306) {
                  var10000 = var306;
                  boolean var320 = false;
                  break label1418;
               }
            }

            try {
               var1 = var2.metaData.get("BUGLY_APPID");
            } catch (Throwable var305) {
               var10000 = var305;
               boolean var321 = false;
               break label1418;
            }

            if (var1 != null) {
               try {
                  var309.put("BUGLY_APPID", var1.toString());
               } catch (Throwable var304) {
                  var10000 = var304;
                  boolean var322 = false;
                  break label1418;
               }
            }

            try {
               var1 = var2.metaData.get("BUGLY_APP_CHANNEL");
            } catch (Throwable var303) {
               var10000 = var303;
               boolean var323 = false;
               break label1418;
            }

            if (var1 != null) {
               try {
                  var309.put("BUGLY_APP_CHANNEL", var1.toString());
               } catch (Throwable var302) {
                  var10000 = var302;
                  boolean var324 = false;
                  break label1418;
               }
            }

            try {
               var1 = var2.metaData.get("BUGLY_APP_VERSION");
            } catch (Throwable var301) {
               var10000 = var301;
               boolean var325 = false;
               break label1418;
            }

            if (var1 != null) {
               try {
                  var309.put("BUGLY_APP_VERSION", var1.toString());
               } catch (Throwable var300) {
                  var10000 = var300;
                  boolean var326 = false;
                  break label1418;
               }
            }

            try {
               var1 = var2.metaData.get("BUGLY_ENABLE_DEBUG");
            } catch (Throwable var299) {
               var10000 = var299;
               boolean var327 = false;
               break label1418;
            }

            if (var1 != null) {
               try {
                  var309.put("BUGLY_ENABLE_DEBUG", var1.toString());
               } catch (Throwable var298) {
                  var10000 = var298;
                  boolean var328 = false;
                  break label1418;
               }
            }

            try {
               var1 = var2.metaData.get("com.tencent.rdm.uuid");
            } catch (Throwable var297) {
               var10000 = var297;
               boolean var329 = false;
               break label1418;
            }

            if (var1 != null) {
               try {
                  var309.put("com.tencent.rdm.uuid", var1.toString());
               } catch (Throwable var296) {
                  var10000 = var296;
                  boolean var330 = false;
                  break label1418;
               }
            }

            try {
               var1 = var2.metaData.get("BUGLY_APP_BUILD_NO");
            } catch (Throwable var295) {
               var10000 = var295;
               boolean var331 = false;
               break label1418;
            }

            if (var1 != null) {
               try {
                  var309.put("BUGLY_APP_BUILD_NO", var1.toString());
               } catch (Throwable var294) {
                  var10000 = var294;
                  boolean var332 = false;
                  break label1418;
               }
            }

            try {
               var1 = var2.metaData.get("BUGLY_AREA");
            } catch (Throwable var293) {
               var10000 = var293;
               boolean var333 = false;
               break label1418;
            }

            if (var1 == null) {
               return var309;
            }

            label1354:
            try {
               var309.put("BUGLY_AREA", var1.toString());
               return var309;
            } catch (Throwable var292) {
               var10000 = var292;
               boolean var334 = false;
               break label1354;
            }
         }

         Throwable var310 = var10000;
         if (!al.a(var310)) {
            var310.printStackTrace();
         }

         return null;
      }
   }
}
