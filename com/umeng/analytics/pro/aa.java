package com.umeng.analytics.pro;

import android.content.Context;

public class aa {
   private static z a;
   private static boolean b;

   public static String a(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: ldc com/umeng/analytics/pro/aa
      // 02: astore 1
      // 03: aload 1
      // 04: monitorenter
      // 05: aload 0
      // 06: ifnull 3e
      // 09: invokestatic android/os/Looper.myLooper ()Landroid/os/Looper;
      // 0c: invokestatic android/os/Looper.getMainLooper ()Landroid/os/Looper;
      // 0f: if_acmpeq 2e
      // 12: aload 0
      // 13: invokestatic com/umeng/analytics/pro/aa.b (Landroid/content/Context;)V
      // 16: getstatic com/umeng/analytics/pro/aa.a Lcom/umeng/analytics/pro/z;
      // 19: astore 2
      // 1a: aload 2
      // 1b: ifnull 2a
      // 1e: aload 2
      // 1f: aload 0
      // 20: invokeinterface com/umeng/analytics/pro/z.a (Landroid/content/Context;)Ljava/lang/String; 2
      // 25: astore 0
      // 26: aload 1
      // 27: monitorexit
      // 28: aload 0
      // 29: areturn
      // 2a: aload 1
      // 2b: monitorexit
      // 2c: aconst_null
      // 2d: areturn
      // 2e: new java/lang/IllegalStateException
      // 31: astore 0
      // 32: aload 0
      // 33: ldc "Cannot be called from the main thread"
      // 35: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 38: aload 0
      // 39: athrow
      // 3a: astore 0
      // 3b: goto 4a
      // 3e: new java/lang/RuntimeException
      // 41: astore 0
      // 42: aload 0
      // 43: ldc "Context is null"
      // 45: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/String;)V
      // 48: aload 0
      // 49: athrow
      // 4a: aload 1
      // 4b: monitorexit
      // 4c: aload 0
      // 4d: athrow
      // 4e: astore 0
      // 4f: goto 2a
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static void b(Context var0) {
      if (a == null && !b) {
         Class<aa> var1 = aa.class;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label122: {
            try {
               if (a == null && !b) {
                  a = ac.a(var0);
                  b = true;
               }
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var10001 = false;
               break label122;
            }

            label119:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var12) {
               var10000 = var12;
               boolean var15 = false;
               break label119;
            }
         }

         while (true) {
            Throwable var14 = var10000;

            try {
               // $VF: monitorexit
               throw var14;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               continue;
            }
         }
      }
   }
}
