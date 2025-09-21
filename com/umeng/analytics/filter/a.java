package com.umeng.analytics.filter;

import android.text.TextUtils;
import com.umeng.analytics.AnalyticsConfig;

public class a extends EventList {
   private d a;
   private Object b = new Object();

   public a(String var1, String var2) {
      super(var1, var2);
   }

   @Override
   protected void eventListChange() {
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
      // 00: aload 0
      // 01: getfield com/umeng/analytics/filter/a.mEventList Ljava/lang/String;
      // 04: invokestatic android/text/TextUtils.isEmpty (Ljava/lang/CharSequence;)Z
      // 07: ifne 32
      // 0a: aload 0
      // 0b: getfield com/umeng/analytics/filter/a.b Ljava/lang/Object;
      // 0e: astore 1
      // 0f: aload 1
      // 10: monitorenter
      // 11: aload 0
      // 12: aconst_null
      // 13: putfield com/umeng/analytics/filter/a.a Lcom/umeng/analytics/filter/d;
      // 16: new com/umeng/analytics/filter/d
      // 19: astore 2
      // 1a: aload 2
      // 1b: bipush 0
      // 1c: aload 0
      // 1d: getfield com/umeng/analytics/filter/a.mEventList Ljava/lang/String;
      // 20: invokespecial com/umeng/analytics/filter/d.<init> (ZLjava/lang/String;)V
      // 23: aload 0
      // 24: aload 2
      // 25: putfield com/umeng/analytics/filter/a.a Lcom/umeng/analytics/filter/d;
      // 28: aload 1
      // 29: monitorexit
      // 2a: goto 32
      // 2d: astore 2
      // 2e: aload 1
      // 2f: monitorexit
      // 30: aload 2
      // 31: athrow
      // 32: return
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public boolean matchHit(String var1) {
      if (!TextUtils.isEmpty(this.mEventList)) {
         Object var3 = this.b;
         synchronized (var3){} // $VF: monitorenter 

         Throwable var10000;
         label104: {
            boolean var2;
            try {
               if (this.a == null) {
                  d var4 = new d(false, this.mEventList);
                  this.a = var4;
               }

               var2 = this.a.a(var1);
               // $VF: monitorexit
            } catch (Throwable var16) {
               var10000 = var16;
               boolean var10001 = false;
               break label104;
            }

            label101:
            try {
               return var2;
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var18 = false;
               break label101;
            }
         }

         while (true) {
            Throwable var17 = var10000;

            try {
               // $VF: monitorexit
               throw var17;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var19 = false;
               continue;
            }
         }
      } else {
         return false;
      }
   }

   @Override
   public void setMD5ClearFlag(boolean var1) {
      AnalyticsConfig.CLEAR_EKV_BL = var1;
   }
}
