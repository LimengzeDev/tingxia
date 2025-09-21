package com.efs.sdk.base.core.e;

public abstract class a {
   private com.efs.sdk.base.core.e.a.a a;

   public abstract com.efs.sdk.base.core.e.a.a a();

   public final void a(com.efs.sdk.base.core.d.b param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/efs/sdk/base/core/e/a.a Lcom/efs/sdk/base/core/e/a/a;
      // 04: ifnonnull 2b
      // 07: aload 0
      // 08: monitorenter
      // 09: aload 0
      // 0a: getfield com/efs/sdk/base/core/e/a.a Lcom/efs/sdk/base/core/e/a/a;
      // 0d: ifnonnull 21
      // 10: aload 0
      // 11: invokevirtual com/efs/sdk/base/core/e/a.a ()Lcom/efs/sdk/base/core/e/a/a;
      // 14: astore 2
      // 15: aload 0
      // 16: aload 2
      // 17: putfield com/efs/sdk/base/core/e/a.a Lcom/efs/sdk/base/core/e/a/a;
      // 1a: aload 2
      // 1b: ifnonnull 21
      // 1e: aload 0
      // 1f: monitorexit
      // 20: return
      // 21: aload 0
      // 22: monitorexit
      // 23: goto 2b
      // 26: astore 1
      // 27: aload 0
      // 28: monitorexit
      // 29: aload 1
      // 2a: athrow
      // 2b: aload 0
      // 2c: getfield com/efs/sdk/base/core/e/a.a Lcom/efs/sdk/base/core/e/a/a;
      // 2f: aload 1
      // 30: invokevirtual com/efs/sdk/base/core/e/a/a.a (Lcom/efs/sdk/base/core/d/b;)V
      // 33: return
      // 34: astore 1
      // 35: ldc "efs.processor"
      // 37: ldc "log handle error"
      // 39: aload 1
      // 3a: invokestatic com/efs/sdk/base/core/util/Log.e (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 3d: return
   }
}
