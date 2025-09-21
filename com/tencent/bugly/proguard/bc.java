package com.tencent.bugly.proguard;

import android.util.Base64;

public final class bc {
   private static String a;
   private static String b;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String a() {
      try {
         return new String(Base64.decode(b, 0));
      } catch (Throwable var2) {
         if (!al.a(var2)) {
            var2.printStackTrace();
         }

         return null;
      }
   }

   public static String b() {
      return a;
   }
}
