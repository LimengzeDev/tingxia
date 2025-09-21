package com.efs.sdk.base.core.b;

import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import java.io.File;
import java.util.Comparator;
import java.util.List;

public final class a {
   public boolean a = false;
   public boolean b = true;
   public com.efs.sdk.base.core.b.b c = new com.efs.sdk.base.core.b.b();
   public com.efs.sdk.base.core.b.a.a d = new com.efs.sdk.base.core.b.a.a();

   private a() {
   }

   static boolean a(String var0) {
      long var1;
      try {
         var1 = Long.parseLong(var0.substring(var0.lastIndexOf("_") + 1));
      } finally {
         ;
      }

      com.efs.sdk.base.core.a.a.a();
      return Math.abs(com.efs.sdk.base.core.a.a.b() - var1) >= 604800000L;
   }

   static void b(File var0) {
      if (!var0.getName().startsWith("wa_")) {
         com.efs.sdk.base.core.f.f.a.a().c.e();
      }

      com.efs.sdk.base.core.util.b.b(var0);
   }

   static void c(File var0) {
      StringBuilder var1 = new StringBuilder("file is expire: ");
      var1.append(var0.getName());
      var1.append(", now is ");
      com.efs.sdk.base.core.a.a.a();
      var1.append(com.efs.sdk.base.core.a.a.b());
      Log.i("efs.cache", var1.toString());
      if (!var0.getName().startsWith("wa_")) {
         com.efs.sdk.base.core.f.f.a.a().c.d();
      }

      com.efs.sdk.base.core.util.b.b(var0);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final com.efs.sdk.base.core.d.b a(File var1) {
      Throwable var10000;
      label281: {
         try {
            if (!var1.exists()) {
               return null;
            }
         } catch (Throwable var58) {
            var10000 = var58;
            boolean var10001 = false;
            break label281;
         }

         try {
            if (a(var1.getName())) {
               c(var1);
               return null;
            }
         } catch (Throwable var59) {
            var10000 = var59;
            boolean var61 = false;
            break label281;
         }

         com.efs.sdk.base.core.d.b var3;
         try {
            var3 = com.efs.sdk.base.core.util.b.b(var1.getName());
         } catch (Throwable var57) {
            var10000 = var57;
            boolean var62 = false;
            break label281;
         }

         if (var3 == null) {
            label258:
            try {
               b(var1);
               return null;
            } catch (Throwable var53) {
               var10000 = var53;
               boolean var63 = false;
               break label258;
            }
         } else {
            label266: {
               e var2;
               try {
                  var2 = this.c.a(var3.a.b);
               } catch (Throwable var56) {
                  var10000 = var56;
                  boolean var64 = false;
                  break label266;
               }

               if (var2 == null) {
                  label260:
                  try {
                     b(var1);
                     return null;
                  } catch (Throwable var54) {
                     var10000 = var54;
                     boolean var65 = false;
                     break label260;
                  }
               } else {
                  label262:
                  try {
                     if (!var2.a(var1, var3)) {
                        b(var1);
                        return null;
                     }

                     return var3;
                  } catch (Throwable var55) {
                     var10000 = var55;
                     boolean var66 = false;
                     break label262;
                  }
               }
            }
         }
      }

      Throwable var60 = var10000;
      Log.w("efs.cache", var60);
      b(var1);
      return null;
   }

   public final void a() {
      File var4 = com.efs.sdk.base.core.util.a.d(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
      if (var4.exists() && var4.isDirectory()) {
         String[] var3 = var4.list();
         if (var3 != null && var3.length > 0) {
            for (String var5 : var3) {
               ControllerCenter.getGlobalEnvStruct();
               if (!com.efs.sdk.base.core.util.d.a(var5)) {
                  File var9 = new File(var4, var5);
                  List var6 = com.efs.sdk.base.core.util.b.d(var9);
                  if (!var6.isEmpty()) {
                     for (File var10 : var6) {
                        if (a(var10.getName())) {
                           c(var10);
                        } else {
                           com.efs.sdk.base.core.d.b var8 = com.efs.sdk.base.core.util.b.b(var10.getName());
                           if (var8 == null) {
                              b(var10);
                           } else {
                              e var11 = this.c.a(var8.a.b);
                              if (var11 == null) {
                                 b(var10);
                              } else {
                                 var11.a(var10);
                              }
                           }
                        }
                     }
                  }

                  com.efs.sdk.base.core.util.b.b(var9);
               }
            }
         }
      }
   }

   public static final class a implements Comparator<File> {
   }

   public static final class b {
      private static final com.efs.sdk.base.core.b.a a = new com.efs.sdk.base.core.b.a((byte)0);
   }
}
