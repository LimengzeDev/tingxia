package com.efs.sdk.launch;

import android.app.ActivityManager;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.os.Process;
import android.text.TextUtils;
import java.lang.reflect.InvocationTargetException;
import java.util.Iterator;

public final class c {
   private static String a;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String a(Context var0) {
      Object var3 = null;
      if (var0 == null) {
         return null;
      } else {
         Class var2;
         try {
            var2 = Class.forName("com.umeng.commonsdk.UMConfigure");
         } catch (ClassNotFoundException var5) {
            var2 = null;
         }

         String var1 = (String)var3;
         if (var2 != null) {
            try {
               var9 = var2.getMethod("getUMIDString", Context.class);
            } catch (NoSuchMethodException var4) {
               var9 = null;
            }

            var1 = (String)var3;
            if (var9 != null) {
               label45: {
                  try {
                     var8 = var9.invoke(null, var0);
                  } catch (InvocationTargetException | IllegalAccessException var7) {
                     boolean var10001 = false;
                     break label45;
                  }

                  if (var8 == null) {
                     return (String)var3;
                  }

                  try {
                     var1 = var8.toString();
                     return var1;
                  } catch (InvocationTargetException | IllegalAccessException var6) {
                     boolean var10 = false;
                  }
               }

               var1 = (String)var3;
            }
         }

         return var1;
      }
   }

   public static void a(Context var0, String var1) {
      if (var0 != null && var1 != null && !TextUtils.isEmpty(var1)) {
         SharedPreferences var2 = var0.getApplicationContext().getSharedPreferences("efs_launch", 0);
         if (var2 != null) {
            Editor var3 = var2.edit();
            if (var3 != null) {
               var3.putString("first_launch_cache", var1);
               var3.commit();
            }
         }
      }
   }

   public static String b(Context var0) {
      if (var0 == null) {
         return null;
      } else {
         SharedPreferences var1 = var0.getApplicationContext().getSharedPreferences("efs_launch", 0);
         return var1 != null ? var1.getString("first_launch_cache", null) : null;
      }
   }

   public static void c(Context var0) {
      if (var0 != null) {
         SharedPreferences var1 = var0.getApplicationContext().getSharedPreferences("efs_launch", 0);
         if (var1 != null) {
            Editor var2 = var1.edit();
            if (var2 != null) {
               var2.putString("first_launch_cache", null);
               var2.commit();
            }
         }
      }
   }

   public static boolean d(Context var0) {
      boolean var1;
      label24: {
         if (var0 != null) {
            SharedPreferences var2 = var0.getApplicationContext().getSharedPreferences("efs_launch", 0);
            if (var2 != null) {
               var1 = var2.getBoolean("is_install", false);
               break label24;
            }
         }

         var1 = false;
      }

      if (var1) {
         return false;
      } else {
         if (var0 != null) {
            SharedPreferences var3 = var0.getApplicationContext().getSharedPreferences("efs_launch", 0);
            if (var3 != null) {
               Editor var4 = var3.edit();
               if (var4 != null) {
                  var4.putBoolean("is_install", true);
                  var4.commit();
               }
            }
         }

         return true;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static boolean e(Context var0) {
      boolean var2 = false;

      boolean var3;
      label49: {
         Exception var10000;
         label43: {
            String var4;
            try {
               var4 = f(var0);
               var8 = var0.getApplicationContext().getPackageName();
            } catch (Exception var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label43;
            }

            boolean var1 = var2;

            try {
               if (TextUtils.isEmpty(var4)) {
                  return var1;
               }
            } catch (Exception var6) {
               var10000 = var6;
               boolean var10 = false;
               break label43;
            }

            var1 = var2;

            try {
               if (TextUtils.isEmpty(var8)) {
                  return var1;
               }

               var3 = var4.equals(var8);
               break label49;
            } catch (Exception var5) {
               var10000 = var5;
               boolean var11 = false;
            }
         }

         Exception var9 = var10000;
         var9.printStackTrace();
         return var2;
      }

      boolean var13 = var2;
      if (var3) {
         var13 = true;
      }

      return var13;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String f(Context var0) {
      if (TextUtils.isEmpty(a)) {
         int var1;
         try {
            var1 = Process.myPid();
            var23 = (ActivityManager)var0.getSystemService("activity");
         } catch (Throwable var22) {
            boolean var10001 = false;
            return a;
         }

         if (var23 != null) {
            try {
               var24 = var23.getRunningAppProcesses();
            } catch (Throwable var21) {
               boolean var26 = false;
               return a;
            }

            if (var24 != null) {
               Iterator var2;
               try {
                  if (var24.size() <= 0) {
                     return a;
                  }

                  var2 = var24.iterator();
               } catch (Throwable var20) {
                  boolean var27 = false;
                  return a;
               }

               try {
                  while (var2.hasNext()) {
                     RunningAppProcessInfo var25 = (RunningAppProcessInfo)var2.next();
                     if (var25.pid == var1) {
                        a = var25.processName;
                        break;
                     }
                  }
               } catch (Throwable var19) {
                  boolean var28 = false;
                  return a;
               }
            }
         }
      }

      return a;
   }
}
