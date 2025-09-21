package com.google.android.gms.common.api.internal;

import java.util.ArrayList;
import java.util.List;

final class zaa extends LifecycleCallback {
   private List<Runnable> zaa = new ArrayList<>();

   private zaa(LifecycleFragment var1) {
      super(var1);
      this.mLifecycleFragment.addCallback("LifecycleObserverOnStop", this);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void zac(Runnable var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.zaa.add(var1);
      } finally {
         // $VF: monitorexit
      }
   }

   @Override
   public final void onStop() {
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
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/google/android/gms/common/api/internal/zaa.zaa Ljava/util/List;
      // 06: astore 2
      // 07: new java/util/ArrayList
      // 0a: astore 1
      // 0b: aload 1
      // 0c: invokespecial java/util/ArrayList.<init> ()V
      // 0f: aload 0
      // 10: aload 1
      // 11: putfield com/google/android/gms/common/api/internal/zaa.zaa Ljava/util/List;
      // 14: aload 0
      // 15: monitorexit
      // 16: aload 2
      // 17: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
      // 1c: astore 1
      // 1d: aload 1
      // 1e: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 23: ifeq 37
      // 26: aload 1
      // 27: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 2c: checkcast java/lang/Runnable
      // 2f: invokeinterface java/lang/Runnable.run ()V 1
      // 34: goto 1d
      // 37: return
      // 38: astore 1
      // 39: aload 0
      // 3a: monitorexit
      // 3b: aload 1
      // 3c: athrow
   }
}
