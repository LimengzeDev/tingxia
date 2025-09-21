package org.repackage.com.miui.deviceid;

import android.content.Context;
import android.util.Log;
import java.lang.reflect.Method;

public class IdentifierManager {
   private static final String a = "IdentifierManager";
   private static Object b;
   private static Class<?> c;
   private static Method d;
   private static Method e;
   private static Method f;
   private static Method g;

   static {
      try {
         Class var0 = Class.forName("com.android.id.impl.IdProviderImpl");
         c = var0;
         b = var0.newInstance();
         d = c.getMethod("getUDID", Context.class);
         e = c.getMethod("getOAID", Context.class);
         f = c.getMethod("getVAID", Context.class);
         g = c.getMethod("getAAID", Context.class);
      } catch (Exception var1) {
         Log.e("IdentifierManager", "reflect exception!", var1);
      }
   }

   public static String a(Context var0) {
      return a(var0, d);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static String a(Context var0, Method var1) {
      Object var2 = b;
      if (var2 != null && var1 != null) {
         Exception var10000;
         label29: {
            try {
               var5 = var1.invoke(var2, var0);
            } catch (Exception var4) {
               var10000 = var4;
               boolean var10001 = false;
               break label29;
            }

            if (var5 == null) {
               return null;
            }

            try {
               return (String)var5;
            } catch (Exception var3) {
               var10000 = var3;
               boolean var7 = false;
            }
         }

         Exception var6 = var10000;
         Log.e("IdentifierManager", "invoke exception!", var6);
      }

      return null;
   }

   public static boolean a() {
      boolean var0;
      if (c != null && b != null) {
         var0 = true;
      } else {
         var0 = false;
      }

      return var0;
   }

   public static String b(Context var0) {
      return a(var0, e);
   }

   public static String c(Context var0) {
      return a(var0, f);
   }

   public static String d(Context var0) {
      return a(var0, g);
   }
}
