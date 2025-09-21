package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.os.Build;
import android.os.Build.VERSION;
import android.text.TextUtils;
import com.umeng.commonsdk.internal.crash.UMCrashManager;
import com.umeng.commonsdk.statistics.common.HelperUtils;
import com.umeng.commonsdk.utils.UMUtils;

public class a {
   private static Context a;
   private String b = null;
   private String c = null;

   private a() {
   }

   public static com.umeng.commonsdk.statistics.internal.a a(Context var0) {
      if (a == null && var0 != null) {
         a = var0.getApplicationContext();
      }

      return com.umeng.commonsdk.statistics.internal.a.a.a;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void e(String var1) {
      try {
         String var2 = var1.replaceAll("&=", " ").replaceAll("&&", " ").replaceAll("==", "/");
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append("/");
         var5.append("Android");
         var5.append("/");
         var5.append(Build.DISPLAY);
         var5.append("/");
         var5.append(Build.MODEL);
         var5.append("/");
         var5.append(VERSION.RELEASE);
         var5.append(" ");
         var5.append(HelperUtils.getUmengMD5(UMUtils.getAppkey(a)));
         this.b = var5.toString();
      } catch (Throwable var4) {
         UMCrashManager.reportCrash(a, var4);
         return;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void f(String var1) {
      Throwable var10000;
      label293: {
         StringBuilder var4;
         String[] var5;
         try {
            var1 = var1.split("&&")[0];
            if (TextUtils.isEmpty(var1)) {
               return;
            }

            var5 = var1.split("&=");
            var4 = new StringBuilder();
            var4.append("ut/");
         } catch (Throwable var47) {
            var10000 = var47;
            boolean var10001 = false;
            break label293;
         }

         int var2 = 0;

         while (true) {
            try {
               if (var2 >= var5.length) {
                  break;
               }
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var52 = false;
               break label293;
            }

            var1 = var5[var2];

            label295: {
               String var3;
               try {
                  if (TextUtils.isEmpty(var1)) {
                     break label295;
                  }

                  var3 = var1.substring(0, 2);
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var53 = false;
                  break label293;
               }

               var1 = var3;

               try {
                  if (var3.endsWith("=")) {
                     var1 = var3.replace("=", "");
                  }
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var54 = false;
                  break label293;
               }

               try {
                  var4.append(var1);
               } catch (Throwable var43) {
                  var10000 = var43;
                  boolean var55 = false;
                  break label293;
               }
            }

            var2++;
         }

         label265:
         try {
            this.c = var4.toString();
            return;
         } catch (Throwable var42) {
            var10000 = var42;
            boolean var56 = false;
            break label265;
         }
      }

      Throwable var51 = var10000;
      UMCrashManager.reportCrash(a, var51);
   }

   public String a() {
      return this.c;
   }

   public boolean a(String var1) {
      return !TextUtils.isEmpty(var1) ? var1.startsWith("a") : false;
   }

   public String b() {
      return this.b;
   }

   public boolean b(String var1) {
      return !TextUtils.isEmpty(var1) ? var1.startsWith("t") : false;
   }

   public boolean c(String var1) {
      return !TextUtils.isEmpty(var1) ? var1.startsWith("z") : false;
   }

   public void d(String var1) {
      var1 = var1.substring(0, var1.indexOf(95));
      this.f(var1);
      this.e(var1);
   }

   private static class a {
      private static final com.umeng.commonsdk.statistics.internal.a a = new com.umeng.commonsdk.statistics.internal.a();
   }
}
