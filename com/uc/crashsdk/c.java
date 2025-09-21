package com.uc.crashsdk;

import android.app.Activity;
import android.app.Application.ActivityLifecycleCallbacks;
import android.os.Bundle;
import java.util.Iterator;
import java.util.Map.Entry;

final class c implements ActivityLifecycleCallbacks {
   private boolean a = false;
   private boolean b = false;

   private void a(int var1) {
      if (e.u()) {
         com.uc.crashsdk.a.a.a("crashsdk", "[LifeCycle] ignore state change while crashing");
      } else {
         boolean var3 = true;
         boolean var2;
         if (1 == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (!var2) {
            Iterator var4 = com.uc.crashsdk.b.P().entrySet().iterator();

            while (var4.hasNext()) {
               Object var5 = ((Entry)var4.next()).getValue();
               if (var5 != null && (Integer)var5 == 1) {
                  var2 = var3;
                  break;
               }
            }
         }

         if (this.a != var2) {
            com.uc.crashsdk.b.b(var2);
            this.a = var2;
         }

         var2 = com.uc.crashsdk.b.P().isEmpty();
         if (this.b != var2) {
            if (var2) {
               com.uc.crashsdk.b.w();
            }

            this.b = var2;
         }
      }
   }

   private void a(Activity param1, int param2) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: bipush 1
      // 01: iload 2
      // 02: if_icmpne 13
      // 05: aload 1
      // 06: invokevirtual android/app/Activity.getComponentName ()Landroid/content/ComponentName;
      // 09: invokevirtual android/content/ComponentName.flattenToShortString ()Ljava/lang/String;
      // 0c: invokestatic com/uc/crashsdk/b.c (Ljava/lang/String;)Ljava/lang/String;
      // 0f: pop
      // 10: goto 19
      // 13: ldc ""
      // 15: invokestatic com/uc/crashsdk/b.c (Ljava/lang/String;)Ljava/lang/String;
      // 18: pop
      // 19: invokestatic com/uc/crashsdk/b.D ()V
      // 1c: invokestatic com/uc/crashsdk/g.J ()Z
      // 1f: ifeq 45
      // 22: invokestatic com/uc/crashsdk/b.O ()Z
      // 25: pop
      // 26: invokestatic com/uc/crashsdk/b.P ()Ljava/util/WeakHashMap;
      // 29: astore 3
      // 2a: aload 3
      // 2b: monitorenter
      // 2c: invokestatic com/uc/crashsdk/b.P ()Ljava/util/WeakHashMap;
      // 2f: aload 1
      // 30: iload 2
      // 31: invokestatic java/lang/Integer.valueOf (I)Ljava/lang/Integer;
      // 34: invokevirtual java/util/WeakHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 37: pop
      // 38: aload 0
      // 39: iload 2
      // 3a: invokespecial com/uc/crashsdk/c.a (I)V
      // 3d: aload 3
      // 3e: monitorexit
      // 3f: return
      // 40: astore 1
      // 41: aload 3
      // 42: monitorexit
      // 43: aload 1
      // 44: athrow
      // 45: return
   }

   public final void onActivityCreated(Activity var1, Bundle var2) {
      this.a(var1, 2);
   }

   public final void onActivityDestroyed(Activity param1) {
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
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.collectCatchVars(ExprProcessor.java:184)
      //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.processStatement(ExprProcessor.java:112)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.getFinallyInformation(FinallyProcessor.java:136)
      //   at org.jetbrains.java.decompiler.modules.decompiler.FinallyProcessor.iterateGraph(FinallyProcessor.java:85)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:178)
      //
      // Bytecode:
      // 00: invokestatic com/uc/crashsdk/g.J ()Z
      // 03: ifeq 25
      // 06: invokestatic com/uc/crashsdk/b.O ()Z
      // 09: pop
      // 0a: invokestatic com/uc/crashsdk/b.P ()Ljava/util/WeakHashMap;
      // 0d: astore 2
      // 0e: aload 2
      // 0f: monitorenter
      // 10: invokestatic com/uc/crashsdk/b.P ()Ljava/util/WeakHashMap;
      // 13: aload 1
      // 14: invokevirtual java/util/WeakHashMap.remove (Ljava/lang/Object;)Ljava/lang/Object;
      // 17: pop
      // 18: aload 0
      // 19: bipush 2
      // 1a: invokespecial com/uc/crashsdk/c.a (I)V
      // 1d: aload 2
      // 1e: monitorexit
      // 1f: return
      // 20: astore 1
      // 21: aload 2
      // 22: monitorexit
      // 23: aload 1
      // 24: athrow
      // 25: return
   }

   public final void onActivityPaused(Activity var1) {
      this.a(var1, 2);
   }

   public final void onActivityResumed(Activity var1) {
      this.a(var1, 1);
   }

   public final void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public final void onActivityStarted(Activity var1) {
      this.a(var1, 1);
   }

   public final void onActivityStopped(Activity var1) {
      this.a(var1, 2);
   }
}
