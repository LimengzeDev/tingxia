package org.repackage.com.heytap.openid.sdk;

import android.content.Context;
import org.repackage.a.a.a.a.a;
import org.repackage.a.a.a.a.c;

public class OpenIDSDK {
   public static void a(Context var0) {
      a.b = c.a.a.a(var0.getApplicationContext());
      a.a = true;
   }

   public static boolean a() {
      if (a.a) {
         return a.b;
      } else {
         throw new RuntimeException("SDK Need Init First!");
      }
   }

   public static String b(Context var0) {
      if (a.a) {
         return c.a.a.a(var0.getApplicationContext(), "GUID");
      } else {
         throw new RuntimeException("SDK Need Init First!");
      }
   }

   public static String c(Context var0) {
      if (a.a) {
         return c.a.a.a(var0.getApplicationContext(), "OUID");
      } else {
         throw new RuntimeException("SDK Need Init First!");
      }
   }

   public static String d(Context var0) {
      if (a.a) {
         return c.a.a.a(var0.getApplicationContext(), "DUID");
      } else {
         throw new RuntimeException("SDK Need Init First!");
      }
   }

   public static String e(Context var0) {
      if (a.a) {
         return c.a.a.a(var0.getApplicationContext(), "AUID");
      } else {
         throw new RuntimeException("SDK Need Init First!");
      }
   }
}
