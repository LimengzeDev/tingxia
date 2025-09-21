package com.umeng.commonsdk.config;

import java.util.HashMap;
import java.util.Map;

public class b implements f {
   private static Map<String, Boolean> a = new HashMap<>();
   private static Object b = new Object();

   private b() {
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean a(String var0) {
      if (!d.a(var0)) {
         return false;
      } else {
         Object var2 = b;
         synchronized (var2){} // $VF: monitorenter 

         Throwable var10000;
         label105: {
            try {
               if (a.containsKey(var0)) {
                  boolean var1 = a.get(var0);
                  // $VF: monitorexit
                  return var1;
               }
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var10001 = false;
               break label105;
            }

            label99:
            try {
               // $VF: monitorexit
               return true;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var16 = false;
               break label99;
            }
         }

         while (true) {
            Throwable var15 = var10000;

            try {
               // $VF: monitorexit
               throw var15;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var17 = false;
               continue;
            }
         }
      }
   }

   public static b b() {
      return b.a.a;
   }

   public void a() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/config/b.b Ljava/lang/Object;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: getstatic com/umeng/commonsdk/config/b.a Ljava/util/Map;
      // 09: invokeinterface java/util/Map.clear ()V 1
      // 0e: aload 2
      // 0f: monitorexit
      // 10: return
      // 11: astore 1
      // 12: aload 2
      // 13: monitorexit
      // 14: aload 1
      // 15: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void a(String var1, Boolean var2) {
      if (d.a(var1)) {
         Object var3 = b;
         synchronized (var3){} // $VF: monitorenter 

         Throwable var10000;
         label140: {
            Map var4;
            try {
               var4 = a;
            } catch (Throwable var24) {
               var10000 = var24;
               boolean var10001 = false;
               break label140;
            }

            if (var4 != null) {
               try {
                  var4.put(var1, var2);
               } catch (Throwable var23) {
                  var10000 = var23;
                  boolean var26 = false;
                  break label140;
               }
            }

            label127:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var27 = false;
               break label127;
            }
         }

         while (true) {
            Throwable var25 = var10000;

            try {
               // $VF: monitorexit
               throw var25;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var28 = false;
               continue;
            }
         }
      }
   }

   private static class a {
      private static final b a = new b();
   }
}
