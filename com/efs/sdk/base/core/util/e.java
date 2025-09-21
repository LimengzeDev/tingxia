package com.efs.sdk.base.core.util;

import android.content.Context;
import android.os.Process;
import android.text.TextUtils;
import java.io.File;
import java.util.UUID;

public class e {
   private static volatile String a;

   public static String a(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: getstatic com/efs/sdk/base/core/util/e.a Ljava/lang/String;
      // 03: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 06: ifeq 38
      // 09: ldc com/efs/sdk/base/core/util/e
      // 0b: astore 1
      // 0c: aload 1
      // 0d: monitorenter
      // 0e: getstatic com/efs/sdk/base/core/util/e.a Ljava/lang/String;
      // 11: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 14: ifeq 2e
      // 17: aload 0
      // 18: invokestatic com/efs/sdk/base/core/util/e.b (Landroid/content/Context;)Ljava/lang/String;
      // 1b: astore 2
      // 1c: aload 2
      // 1d: putstatic com/efs/sdk/base/core/util/e.a Ljava/lang/String;
      // 20: aload 2
      // 21: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 24: ifeq 2e
      // 27: aload 0
      // 28: invokestatic com/efs/sdk/base/core/util/e.c (Landroid/content/Context;)Ljava/lang/String;
      // 2b: putstatic com/efs/sdk/base/core/util/e.a Ljava/lang/String;
      // 2e: aload 1
      // 2f: monitorexit
      // 30: goto 38
      // 33: astore 0
      // 34: aload 1
      // 35: monitorexit
      // 36: aload 0
      // 37: athrow
      // 38: getstatic com/efs/sdk/base/core/util/e.a Ljava/lang/String;
      // 3b: areturn
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static String b(Context var0) {
      Object var1 = null;

      Exception var10000;
      label29: {
         File var2;
         try {
            File var5 = com.efs.sdk.base.core.util.a.a(var0);
            var2 = new File(var5, "efsid");
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label29;
         }

         String var6 = (String)var1;

         try {
            if (var2.exists()) {
               var6 = b.a(var2);
            }

            return var6;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var8 = false;
         }
      }

      Exception var7 = var10000;
      Log.e("efs.base", "get uuid error", var7);
      return (String)var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String c(Context var0) {
      String var3 = "";
      int var1 = 0;

      String var4;
      while (true) {
         var4 = var3;
         if (var1 >= 3) {
            break;
         }

         label135: {
            try {
               var4 = UUID.randomUUID().toString();
            } catch (Throwable var17) {
               boolean var10001 = false;
               break label135;
            }

            var3 = var4;

            boolean var2;
            try {
               var2 = TextUtils.isEmpty(var4);
            } catch (Throwable var16) {
               boolean var23 = false;
               break label135;
            }

            var3 = var4;
            if (!var2) {
               break;
            }
         }

         var1++;
      }

      Exception var10000;
      label110: {
         try {
            var20 = com.efs.sdk.base.core.util.a.a(var0);
            StringBuilder var5 = new StringBuilder("efsid");
            var5.append(Process.myPid());
            var18 = new File(var20, var5.toString());
            if (var18.exists()) {
               var18.delete();
            }
         } catch (Exception var15) {
            var10000 = var15;
            boolean var24 = false;
            break label110;
         }

         try {
            var18.createNewFile();
            b.a(var18, var4);
            File var22 = new File(var20, "efsid");
            if (var18.renameTo(var22)) {
               var18.delete();
            }

            return var4;
         } catch (Exception var14) {
            var10000 = var14;
            boolean var25 = false;
         }
      }

      Exception var21 = var10000;
      StringBuilder var19 = new StringBuilder("save uuid '");
      var19.append(var4);
      var19.append("' error");
      Log.e("efs.base", var19.toString(), var21);
      return var4;
   }
}
