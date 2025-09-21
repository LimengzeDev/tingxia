package com.umeng.commonsdk.config;

import android.content.Context;
import android.util.Pair;
import com.umeng.commonsdk.framework.UMEnvelopeBuild;
import java.util.ArrayList;

public class FieldManager {
   private static final String a = "cfgfd";
   private static b b = com.umeng.commonsdk.config.b.b();
   private static boolean c = false;
   private static Object d = new Object();

   private FieldManager() {
   }

   private static Pair<Long, String> a(String var0) {
      Pair var1 = new Pair(-1L, null);
      if (var0 != null && var0.length() >= 2) {
         String[] var4 = var0.split("@");
         if (var4.length < 2) {
            return var1;
         } else {
            try {
               return new Pair(Long.parseLong(var4[0]), var4[1]);
            } finally {
               return var1;
            }
         }
      } else {
         return var1;
      }
   }

   public static FieldManager a() {
      return FieldManager.a.a;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean allow(String var0) {
      Object var2 = d;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label97: {
         try {
            if (!c) {
               // $VF: monitorexit
               return false;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label97;
         }

         label91:
         try {
            boolean var1 = com.umeng.commonsdk.config.b.a(var0);
            // $VF: monitorexit
            return var1;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label91;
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

   public static boolean b() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/umeng/commonsdk/config/FieldManager.d Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/umeng/commonsdk/config/FieldManager.c Z
      // 09: istore 0
      // 0a: aload 1
      // 0b: monitorexit
      // 0c: iload 0
      // 0d: ireturn
      // 0e: astore 2
      // 0f: aload 1
      // 10: monitorexit
      // 11: aload 2
      // 12: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Context var1) {
      String var4 = "1001@3758096383,2147483647,262143,2047";
      String var9 = d.a.class.getName();
      int var2 = 0;
      String var10 = d.b.class.getName();
      String var6 = d.c.class.getName();
      String var8 = d.d.class.getName();
      String var83 = UMEnvelopeBuild.imprintProperty(var1, "cfgfd", "1001@3758096383,2147483647,262143,2047");
      Object var7 = d;
      synchronized (var7){} // $VF: monitorenter 

      Throwable var10000;
      label467: {
         Pair var5;
         try {
            var5 = a(var83);
         } catch (Throwable var82) {
            var10000 = var82;
            boolean var10001 = false;
            break label467;
         }

         String var84 = var4;

         label458: {
            try {
               if ((Long)var5.first <= 1000L) {
                  break label458;
               }

               var88 = (String)var5.second;
            } catch (Throwable var81) {
               var10000 = var81;
               boolean var90 = false;
               break label467;
            }

            var84 = var4;
            label453:
            if (var88 != null) {
               var84 = var4;

               try {
                  if (var88.length() <= 0) {
                     break label453;
                  }
               } catch (Throwable var80) {
                  var10000 = var80;
                  boolean var91 = false;
                  break label467;
               }

               var84 = var88;
            }
         }

         int var3;
         try {
            var85 = var84.split(",");
            var3 = var85.length;
         } catch (Throwable var79) {
            var10000 = var79;
            boolean var92 = false;
            break label467;
         }

         if (var3 > 0) {
            try {
               var89 = new ArrayList();
               var87 = new g();
            } catch (Throwable var78) {
               var10000 = var78;
               boolean var93 = false;
               break label467;
            }

            for (; var2 < var3; var2++) {
               try {
                  var89.add(var87);
                  ((e)var89.get(var2)).a(var85[var2], b, com.umeng.commonsdk.config.d.b(new String[]{var9, var10, var6, var8}[var2]));
               } catch (Throwable var77) {
                  var10000 = var77;
                  boolean var94 = false;
                  break label467;
               }
            }
         }

         label432:
         try {
            c = true;
            // $VF: monitorexit
            return;
         } catch (Throwable var76) {
            var10000 = var76;
            boolean var95 = false;
            break label432;
         }
      }

      while (true) {
         Throwable var86 = var10000;

         try {
            // $VF: monitorexit
            throw var86;
         } catch (Throwable var75) {
            var10000 = var75;
            boolean var96 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void a(Context var1, String var2) {
      String var5 = "1001@3758096383,2147483647,262143,2047";
      String var7 = d.a.class.getName();
      int var3 = 0;
      String var9 = d.b.class.getName();
      String var10 = d.c.class.getName();
      String var8 = d.d.class.getName();
      Object var6 = d;
      synchronized (var6){} // $VF: monitorenter 

      Throwable var10000;
      label558: {
         try {
            b.a();
         } catch (Throwable var100) {
            var10000 = var100;
            boolean var10001 = false;
            break label558;
         }

         var101 = var5;
         label550:
         if (var2 != null) {
            try {
               var104 = a(var2);
            } catch (Throwable var97) {
               var10000 = var97;
               boolean var108 = false;
               break label558;
            }

            var101 = var5;

            try {
               if ((Long)var104.first <= 1000L) {
                  break label550;
               }

               var2 = (String)var104.second;
            } catch (Throwable var99) {
               var10000 = var99;
               boolean var109 = false;
               break label558;
            }

            var101 = var5;
            label543:
            if (var2 != null) {
               var101 = var5;

               try {
                  if (var2.length() <= 0) {
                     break label543;
                  }
               } catch (Throwable var98) {
                  var10000 = var98;
                  boolean var110 = false;
                  break label558;
               }

               var101 = var2;
            }
         }

         int var4;
         try {
            var2 = var101.split(",");
            var4 = var2.length;
         } catch (Throwable var96) {
            var10000 = var96;
            boolean var111 = false;
            break label558;
         }

         if (var4 > 0) {
            try {
               var102 = new ArrayList();
               var107 = new g();
            } catch (Throwable var95) {
               var10000 = var95;
               boolean var112 = false;
               break label558;
            }

            for (; var3 < var4; var3++) {
               try {
                  var102.add(var107);
                  ((e)var102.get(var3)).a(var2[var3], b, com.umeng.commonsdk.config.d.b(new String[]{var7, var9, var10, var8}[var3]));
               } catch (Throwable var94) {
                  var10000 = var94;
                  boolean var113 = false;
                  break label558;
               }
            }
         }

         label520:
         try {
            c = true;
            // $VF: monitorexit
            return;
         } catch (Throwable var93) {
            var10000 = var93;
            boolean var114 = false;
            break label520;
         }
      }

      while (true) {
         Throwable var103 = var10000;

         try {
            // $VF: monitorexit
            throw var103;
         } catch (Throwable var92) {
            var10000 = var92;
            boolean var115 = false;
            continue;
         }
      }
   }

   private static class a {
      private static final FieldManager a = new FieldManager();
   }
}
