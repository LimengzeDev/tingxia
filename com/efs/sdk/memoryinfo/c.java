package com.efs.sdk.memoryinfo;

import android.app.ActivityManager;
import android.content.Context;
import android.os.Debug;
import android.os.Process;
import android.os.Debug.MemoryInfo;

final class c {
   final String activity;
   final String bg;
   final long n;
   final long o;
   final long p;
   final long q;
   final float r;
   final long s;
   final long t;

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   c(Context var1) {
      MemoryInfo var6 = null;

      label145: {
         MemoryInfo[] var23;
         label144: {
            label149: {
               try {
                  var7 = (ActivityManager)var1.getSystemService("activity");
               } catch (Throwable var19) {
                  boolean var10001 = false;
                  break label149;
               }

               var20 = var6;
               if (var7 == null) {
                  break label145;
               }

               try {
                  var23 = var7.getProcessMemoryInfo(new int[]{Process.myPid()});
               } catch (Throwable var18) {
                  boolean var24 = false;
                  break label149;
               }

               var20 = var6;
               if (var23 == null) {
                  break label145;
               }

               var20 = var6;

               label135:
               try {
                  if (var23.length <= 0) {
                     break label145;
                  }
                  break label144;
               } catch (Throwable var17) {
                  boolean var25 = false;
                  break label135;
               }
            }

            var20 = var6;
            break label145;
         }

         var20 = var23[0];
      }

      var6 = var20;
      if (var20 == null) {
         var6 = new MemoryInfo();
         Debug.getMemoryInfo(var6);
      }

      String var21;
      if (UMMemoryMonitor.get().isForeground()) {
         var21 = "fg";
      } else {
         var21 = "bg";
      }

      this.bg = var21;
      this.n = (long)var6.getTotalPss() * 1024L;
      this.o = (long)var6.dalvikPss * 1024L;
      this.p = (long)var6.nativePss * 1024L;
      this.s = f.a(var6) * 1024L;
      long var2 = Runtime.getRuntime().totalMemory() - Runtime.getRuntime().freeMemory();
      this.q = var2;
      long var4 = Runtime.getRuntime().maxMemory();
      if (var4 != 0L) {
         this.r = (float)var2 * 1.0F / (float)var4;
      } else {
         this.r = 1.0F;
      }

      this.t = f.a() * 1024L;
      this.activity = UMMemoryMonitor.get().getCurrentActivity();
   }
}
