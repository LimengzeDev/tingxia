package com.umeng.commonsdk.internal.utils;

import android.os.Build;
import java.io.File;

public class g {
   public static boolean a() {
      if (b()) {
         return true;
      } else if (c()) {
         return true;
      } else {
         return d() ? true : e();
      }
   }

   private static boolean b() {
      String var0 = Build.TAGS;
      return var0 != null && var0.contains("test-keys");
   }

   private static boolean c() {
      label24: {
         boolean var0;
         try {
            File var1 = new File("/system/app/Superuser.apk");
            var0 = var1.exists();
         } catch (Exception var3) {
            break label24;
         }

         if (var0) {
            return true;
         }
      }

      boolean var4;
      try {
         File var5 = new File("/system/app/Kinguser.apk");
         var4 = var5.exists();
      } catch (Exception var2) {
         return false;
      }

      return var4;
   }

   private static boolean d() {
      return new d().a(d.a.a) != null;
   }

   private static boolean e() {
      for (int var0 = 0; var0 < 12; var0++) {
         String var1 = new String[]{
            "/bin",
            "/system/bin/",
            "/system/xbin/",
            "/system/sbin/",
            "/sbin/",
            "/vendor/bin/",
            "/su/bin/",
            "/data/local/xbin/",
            "/data/local/bin/",
            "/system/sd/xbin/",
            "/system/bin/failsafe/",
            "/data/local/"
         }[var0];
         StringBuilder var2 = new StringBuilder();
         var2.append(var1);
         var2.append("su");
         if (new File(var2.toString()).exists()) {
            return true;
         }
      }

      return false;
   }
}
