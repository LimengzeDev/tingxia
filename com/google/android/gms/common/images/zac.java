package com.google.android.gms.common.images;

import android.graphics.Bitmap;
import android.net.Uri;
import java.util.concurrent.CountDownLatch;

final class zac implements Runnable {
   final ImageManager zaa;
   private final Uri zab;
   private final Bitmap zac;
   private final CountDownLatch zad;

   public zac(ImageManager var1, Uri var2, Bitmap var3, boolean var4, CountDownLatch var5) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
      this.zad = var5;
   }

   @Override
   public final void run() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot read field "id" because the return value of "org.jetbrains.java.decompiler.modules.decompiler.flow.FlattenStatementsHelper.getDirectNode(org.jetbrains.java.decompiler.modules.decompiler.stats.Statement)" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:179)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: ldc "OnBitmapLoadedRunnable must be executed in the main thread"
      // 02: invokestatic com/google/android/gms/common/internal/Asserts.checkMainThread (Ljava/lang/String;)V
      // 05: aload 0
      // 06: getfield com/google/android/gms/common/images/zac.zac Landroid/graphics/Bitmap;
      // 09: astore 3
      // 0a: aload 0
      // 0b: getfield com/google/android/gms/common/images/zac.zaa Lcom/google/android/gms/common/images/ImageManager;
      // 0e: invokestatic com/google/android/gms/common/images/ImageManager.zah (Lcom/google/android/gms/common/images/ImageManager;)Ljava/util/Map;
      // 11: aload 0
      // 12: getfield com/google/android/gms/common/images/zac.zab Landroid/net/Uri;
      // 15: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // 1a: checkcast com/google/android/gms/common/images/ImageManager$ImageReceiver
      // 1d: astore 4
      // 1f: aload 4
      // 21: ifnull ae
      // 24: aload 4
      // 26: invokestatic com/google/android/gms/common/images/ImageManager$ImageReceiver.zaa (Lcom/google/android/gms/common/images/ImageManager$ImageReceiver;)Ljava/util/ArrayList;
      // 29: astore 5
      // 2b: aload 5
      // 2d: invokevirtual java/util/ArrayList.size ()I
      // 30: istore 2
      // 31: bipush 0
      // 32: istore 1
      // 33: iload 1
      // 34: iload 2
      // 35: if_icmpge ae
      // 38: aload 5
      // 3a: iload 1
      // 3b: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 3e: checkcast com/google/android/gms/common/images/zag
      // 41: astore 4
      // 43: aload 0
      // 44: getfield com/google/android/gms/common/images/zac.zac Landroid/graphics/Bitmap;
      // 47: astore 6
      // 49: aload 6
      // 4b: ifnull 64
      // 4e: aload 3
      // 4f: ifnull 64
      // 52: aload 4
      // 54: aload 0
      // 55: getfield com/google/android/gms/common/images/zac.zaa Lcom/google/android/gms/common/images/ImageManager;
      // 58: invokestatic com/google/android/gms/common/images/ImageManager.zaa (Lcom/google/android/gms/common/images/ImageManager;)Landroid/content/Context;
      // 5b: aload 6
      // 5d: bipush 0
      // 5e: invokevirtual com/google/android/gms/common/images/zag.zac (Landroid/content/Context;Landroid/graphics/Bitmap;Z)V
      // 61: goto 91
      // 64: aload 0
      // 65: getfield com/google/android/gms/common/images/zac.zaa Lcom/google/android/gms/common/images/ImageManager;
      // 68: invokestatic com/google/android/gms/common/images/ImageManager.zaf (Lcom/google/android/gms/common/images/ImageManager;)Ljava/util/Map;
      // 6b: aload 0
      // 6c: getfield com/google/android/gms/common/images/zac.zab Landroid/net/Uri;
      // 6f: invokestatic android/os/SystemClock.elapsedRealtime ()J
      // 72: invokestatic java/lang/Long.valueOf (J)Ljava/lang/Long;
      // 75: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 7a: pop
      // 7b: aload 0
      // 7c: getfield com/google/android/gms/common/images/zac.zaa Lcom/google/android/gms/common/images/ImageManager;
      // 7f: astore 6
      // 81: aload 4
      // 83: aload 6
      // 85: invokestatic com/google/android/gms/common/images/ImageManager.zaa (Lcom/google/android/gms/common/images/ImageManager;)Landroid/content/Context;
      // 88: aload 6
      // 8a: invokestatic com/google/android/gms/common/images/ImageManager.zac (Lcom/google/android/gms/common/images/ImageManager;)Lcom/google/android/gms/internal/base/zak;
      // 8d: bipush 0
      // 8e: invokevirtual com/google/android/gms/common/images/zag.zab (Landroid/content/Context;Lcom/google/android/gms/internal/base/zak;Z)V
      // 91: aload 4
      // 93: instanceof com/google/android/gms/common/images/zaf
      // 96: ifne a8
      // 99: aload 0
      // 9a: getfield com/google/android/gms/common/images/zac.zaa Lcom/google/android/gms/common/images/ImageManager;
      // 9d: invokestatic com/google/android/gms/common/images/ImageManager.zag (Lcom/google/android/gms/common/images/ImageManager;)Ljava/util/Map;
      // a0: aload 4
      // a2: invokeinterface java/util/Map.remove (Ljava/lang/Object;)Ljava/lang/Object; 2
      // a7: pop
      // a8: iinc 1 1
      // ab: goto 33
      // ae: aload 0
      // af: getfield com/google/android/gms/common/images/zac.zad Ljava/util/concurrent/CountDownLatch;
      // b2: invokevirtual java/util/concurrent/CountDownLatch.countDown ()V
      // b5: invokestatic com/google/android/gms/common/images/ImageManager.zad ()Ljava/lang/Object;
      // b8: astore 3
      // b9: aload 3
      // ba: monitorenter
      // bb: invokestatic com/google/android/gms/common/images/ImageManager.zae ()Ljava/util/HashSet;
      // be: aload 0
      // bf: getfield com/google/android/gms/common/images/zac.zab Landroid/net/Uri;
      // c2: invokevirtual java/util/HashSet.remove (Ljava/lang/Object;)Z
      // c5: pop
      // c6: aload 3
      // c7: monitorexit
      // c8: return
      // c9: astore 4
      // cb: aload 3
      // cc: monitorexit
      // cd: aload 4
      // cf: athrow
   }
}
