package com.bumptech.glide.load.engine.executor;

import android.os.StrictMode;
import android.os.Build.VERSION;
import android.os.StrictMode.ThreadPolicy;
import android.util.Log;
import java.io.File;
import java.io.FilenameFilter;
import java.util.regex.Pattern;

final class RuntimeCompat {
   private static final String CPU_LOCATION = "/sys/devices/system/cpu/";
   private static final String CPU_NAME_REGEX = "cpu[0-9]+";
   private static final String TAG = "GlideRuntimeCompat";

   private RuntimeCompat() {
   }

   static int availableProcessors() {
      int var1 = Runtime.getRuntime().availableProcessors();
      int var0 = var1;
      if (VERSION.SDK_INT < 17) {
         var0 = Math.max(getCoreCountPre17(), var1);
      }

      return var0;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static int getCoreCountPre17() {
      ThreadPolicy var2 = StrictMode.allowThreadDiskReads();

      File[] var11;
      label65: {
         try {
            File var4 = new File("/sys/devices/system/cpu/");
            Pattern var3 = Pattern.compile("cpu[0-9]+");
            FilenameFilter var12 = new FilenameFilter(var3) {
               final Pattern val$cpuNamePattern;

               {
                  this.val$cpuNamePattern = var1;
               }

               @Override
               public boolean accept(File var1, String var2) {
                  return this.val$cpuNamePattern.matcher(var2).matches();
               }
            };
            var11 = var4.listFiles(var12);
         } catch (Throwable var10) {
            Throwable var1 = var10;

            try {
               if (Log.isLoggable("GlideRuntimeCompat", 6)) {
                  Log.e("GlideRuntimeCompat", "Failed to calculate accurate cpu count", var1);
               }
            } finally {
               StrictMode.setThreadPolicy(var2);
            }

            var11 = null;
            break label65;
         }

         StrictMode.setThreadPolicy(var2);
      }

      int var0;
      if (var11 != null) {
         var0 = var11.length;
      } else {
         var0 = 0;
      }

      return Math.max(1, var0);
   }
}
