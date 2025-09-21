package com.just.agentweb;

import android.app.ActivityManager;
import android.app.Application;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.lang.reflect.Field;
import java.util.List;

class ProcessUtils {
   static String getCurrentProcessName(Context var0) {
      String var1 = getCurrentProcessNameByFile();
      if (!TextUtils.isEmpty(var1)) {
         return var1;
      } else {
         var1 = getCurrentProcessNameByAms(var0);
         return !TextUtils.isEmpty(var1) ? var1 : getCurrentProcessNameByReflect(var0);
      }
   }

   private static String getCurrentProcessNameByAms(Context var0) {
      ActivityManager var3 = (ActivityManager)var0.getSystemService("activity");
      if (var3 == null) {
         return "";
      } else {
         List var4 = var3.getRunningAppProcesses();
         if (var4 != null && var4.size() != 0) {
            int var1 = Process.myPid();

            for (RunningAppProcessInfo var2 : var4) {
               if (var2.pid == var1) {
                  String var6 = var2.processName;
                  if (var6 != null) {
                     return var6;
                  }
               }
            }
         }

         return "";
      }
   }

   private static String getCurrentProcessNameByFile() {
      try {
         StringBuilder var0 = new StringBuilder();
         var0.append("/proc/");
         var0.append(Process.myPid());
         var0.append("/cmdline");
         File var1 = new File(var0.toString());
         FileReader var2 = new FileReader(var1);
         BufferedReader var4 = new BufferedReader(var2);
         String var5 = var4.readLine().trim();
         var4.close();
         return var5;
      } catch (Exception var3) {
         var3.printStackTrace();
         return "";
      }
   }

   private static String getCurrentProcessNameByReflect(Context var0) {
      try {
         Application var1 = (Application)var0.getApplicationContext();
         Field var4 = var1.getClass().getField("mLoadedApk");
         var4.setAccessible(true);
         var1 = (Application)var4.get(var1);
         Field var5 = var1.getClass().getDeclaredField("mActivityThread");
         var5.setAccessible(true);
         Object var6 = var5.get(var1);
         var3 = (String)var6.getClass().getDeclaredMethod("getProcessName").invoke(var6);
      } catch (Exception var2) {
         var2.printStackTrace();
         var3 = "";
      }

      return var3;
   }
}
