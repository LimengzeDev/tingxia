package com.efs.sdk.base.core.util;

import android.content.Context;
import java.io.File;

public class a {
   private static String a;
   private static File b;

   public static File a(Context var0) {
      File var1 = var0.getDir(a, 0);
      if (!var1.exists()) {
         var1.mkdirs();
      }

      return var1;
   }

   public static File a(Context var0, String var1) {
      return new File(g(var0, var1), "efs_cst");
   }

   public static void a(String var0) {
      a = var0;
   }

   public static File b(Context var0, String var1) {
      return new File(g(var0, var1), "efs_config");
   }

   public static File c(Context var0, String var1) {
      return new File(g(var0, var1), "efs_flow");
   }

   public static File d(Context var0, String var1) {
      File var2 = new File(g(var0, var1), "ready");
      if (!var2.exists()) {
         var2.mkdirs();
      }

      return var2;
   }

   public static File e(Context var0, String var1) {
      File var2 = new File(d(var0, var1), String.valueOf(d.a()));
      if (!var2.exists()) {
         var2.mkdirs();
      }

      return var2;
   }

   public static File f(Context var0, String var1) {
      File var2 = new File(g(var0, var1), "upload");
      if (!var2.exists()) {
         var2.mkdirs();
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static File g(Context var0, String var1) {
      label112:
      if (b == null) {
         Class<a> var2 = a.class;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label121: {
            try {
               if (b == null) {
                  b = a(var0);
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label121;
            }

            label118:
            try {
               // $VF: monitorexit
               break label112;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var17 = false;
               break label118;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var18 = false;
               continue;
            }
         }
      }

      File var16 = new File(b, var1);
      if (!var16.exists()) {
         var16.mkdirs();
      }

      return var16;
   }
}
