package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Collections;
import java.util.Map;
import java.util.WeakHashMap;

public final class zaad {
   private final Map<BasePendingResult<?>, Boolean> zaa = Collections.synchronizedMap(new WeakHashMap<>());
   private final Map<TaskCompletionSource<?>, Boolean> zab = Collections.synchronizedMap(new WeakHashMap<>());

   private final void zah(boolean param1, Status param2) {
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
      // 01: getfield com/google/android/gms/common/api/internal/zaad.zaa Ljava/util/Map;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: new java/util/HashMap
      // 0a: astore 5
      // 0c: aload 5
      // 0e: aload 0
      // 0f: getfield com/google/android/gms/common/api/internal/zaad.zaa Ljava/util/Map;
      // 12: invokespecial java/util/HashMap.<init> (Ljava/util/Map;)V
      // 15: aload 3
      // 16: monitorexit
      // 17: aload 0
      // 18: getfield com/google/android/gms/common/api/internal/zaad.zab Ljava/util/Map;
      // 1b: astore 4
      // 1d: aload 4
      // 1f: monitorenter
      // 20: new java/util/HashMap
      // 23: astore 3
      // 24: aload 3
      // 25: aload 0
      // 26: getfield com/google/android/gms/common/api/internal/zaad.zab Ljava/util/Map;
      // 29: invokespecial java/util/HashMap.<init> (Ljava/util/Map;)V
      // 2c: aload 4
      // 2e: monitorexit
      // 2f: aload 5
      // 31: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 36: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 3b: astore 4
      // 3d: aload 4
      // 3f: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 44: ifeq 78
      // 47: aload 4
      // 49: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 4e: checkcast java/util/Map$Entry
      // 51: astore 5
      // 53: iload 1
      // 54: ifne 67
      // 57: aload 5
      // 59: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // 5e: checkcast java/lang/Boolean
      // 61: invokevirtual java/lang/Boolean.booleanValue ()Z
      // 64: ifeq 3d
      // 67: aload 5
      // 69: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // 6e: checkcast com/google/android/gms/common/api/internal/BasePendingResult
      // 71: aload 2
      // 72: invokevirtual com/google/android/gms/common/api/internal/BasePendingResult.forceFailureUnlessReady (Lcom/google/android/gms/common/api/Status;)V
      // 75: goto 3d
      // 78: aload 3
      // 79: invokeinterface java/util/Map.entrySet ()Ljava/util/Set; 1
      // 7e: invokeinterface java/util/Set.iterator ()Ljava/util/Iterator; 1
      // 83: astore 4
      // 85: aload 4
      // 87: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 8c: ifeq c5
      // 8f: aload 4
      // 91: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 96: checkcast java/util/Map$Entry
      // 99: astore 3
      // 9a: iload 1
      // 9b: ifne ad
      // 9e: aload 3
      // 9f: invokeinterface java/util/Map$Entry.getValue ()Ljava/lang/Object; 1
      // a4: checkcast java/lang/Boolean
      // a7: invokevirtual java/lang/Boolean.booleanValue ()Z
      // aa: ifeq 85
      // ad: aload 3
      // ae: invokeinterface java/util/Map$Entry.getKey ()Ljava/lang/Object; 1
      // b3: checkcast com/google/android/gms/tasks/TaskCompletionSource
      // b6: new com/google/android/gms/common/api/ApiException
      // b9: dup
      // ba: aload 2
      // bb: invokespecial com/google/android/gms/common/api/ApiException.<init> (Lcom/google/android/gms/common/api/Status;)V
      // be: invokevirtual com/google/android/gms/tasks/TaskCompletionSource.trySetException (Ljava/lang/Exception;)Z
      // c1: pop
      // c2: goto 85
      // c5: return
      // c6: astore 2
      // c7: aload 4
      // c9: monitorexit
      // ca: aload 2
      // cb: athrow
      // cc: astore 2
      // cd: aload 3
      // ce: monitorexit
      // cf: aload 2
      // d0: athrow
   }

   final void zac(BasePendingResult<? extends Result> var1, boolean var2) {
      this.zaa.put(var1, var2);
      var1.addStatusListener(new zaab(this, var1));
   }

   final <TResult> void zad(TaskCompletionSource<TResult> var1, boolean var2) {
      this.zab.put(var1, var2);
      var1.getTask().addOnCompleteListener(new zaac(this, var1));
   }

   final void zae(int var1, String var2) {
      StringBuilder var3 = new StringBuilder("The connection to Google Play services was lost");
      if (var1 == 1) {
         var3.append(" due to service disconnection.");
      } else if (var1 == 3) {
         var3.append(" due to dead object exception.");
      }

      if (var2 != null) {
         var3.append(" Last reason for disconnect: ");
         var3.append(var2);
      }

      this.zah(true, new Status(20, var3.toString()));
   }

   public final void zaf() {
      this.zah(false, GoogleApiManager.zaa);
   }

   final boolean zag() {
      return !this.zaa.isEmpty() || !this.zab.isEmpty();
   }
}
