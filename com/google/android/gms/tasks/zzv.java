package com.google.android.gms.tasks;

import android.app.Activity;
import com.google.android.gms.common.api.internal.LifecycleCallback;
import com.google.android.gms.common.api.internal.LifecycleFragment;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

final class zzv extends LifecycleCallback {
   private final List<WeakReference<zzq<?>>> zza = new ArrayList<>();

   private zzv(LifecycleFragment var1) {
      super(var1);
      this.mLifecycleFragment.addCallback("TaskOnStopCallback", this);
   }

   public static zzv zza(Activity var0) {
      LifecycleFragment var2 = getFragment(var0);
      zzv var1 = var2.getCallbackOrNull("TaskOnStopCallback", zzv.class);
      zzv var3 = var1;
      if (var1 == null) {
         var3 = new zzv(var2);
      }

      return var3;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void onStop() {
      List var1 = this.zza;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label197: {
         Iterator var2;
         try {
            var2 = this.zza.iterator();
         } catch (Throwable var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label197;
         }

         while (true) {
            zzq var3;
            try {
               if (!var2.hasNext()) {
                  break;
               }

               var3 = (zzq)((WeakReference)var2.next()).get();
            } catch (Throwable var33) {
               var10000 = var33;
               boolean var35 = false;
               break label197;
            }

            if (var3 != null) {
               try {
                  var3.zzc();
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var36 = false;
                  break label197;
               }
            }
         }

         label179:
         try {
            this.zza.clear();
            // $VF: monitorexit
            return;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var37 = false;
            break label179;
         }
      }

      while (true) {
         Throwable var34 = var10000;

         try {
            // $VF: monitorexit
            throw var34;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var38 = false;
            continue;
         }
      }
   }

   public final <T> void zzb(zzq<T> param1) {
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
      // 01: getfield com/google/android/gms/tasks/zzv.zza Ljava/util/List;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/tasks/zzv.zza Ljava/util/List;
      // 0b: astore 3
      // 0c: new java/lang/ref/WeakReference
      // 0f: astore 4
      // 11: aload 4
      // 13: aload 1
      // 14: invokespecial java/lang/ref/WeakReference.<init> (Ljava/lang/Object;)V
      // 17: aload 3
      // 18: aload 4
      // 1a: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 1f: pop
      // 20: aload 2
      // 21: monitorexit
      // 22: return
      // 23: astore 1
      // 24: aload 2
      // 25: monitorexit
      // 26: aload 1
      // 27: athrow
   }
}
