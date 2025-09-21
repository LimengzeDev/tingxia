package com.efs.sdk.memoryinfo;

import android.content.Context;
import android.text.TextUtils;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.protocol.record.EfsJSONLog;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.UMImprintChangeCallback;
import com.umeng.commonsdk.utils.UMUtils;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

class e {
   final List<EfsJSONLog> B = new ArrayList<>();
   volatile boolean C;
   private final EfsReporter a;

   e(Context var1, EfsReporter var2) {
      this.a = var2;
      String var3 = UMUtils.getUMId(var1);
      this.C = TextUtils.isEmpty(var3) ^ true;
      if (!this.C) {
         ImprintHandler.getImprintService(var1)
            .registImprintCallback(
               "umid",
               new UMImprintChangeCallback(this, var1) {
                  final Context D;
                  final e E;

                  {
                     this.E = var1;
                     this.D = var2;
                  }

                  public final void onImprintValueChanged(String param1, String param2) {
                     // $VF: Couldn't be decompiled
                     // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
                     // java.lang.RuntimeException: parsing failure!
                     //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
                     //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
                     //
                     // Bytecode:
                     // 00: ldc "umid"
                     // 02: aload 1
                     // 03: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
                     // 06: ifeq ad
                     // 09: new java/util/HashMap
                     // 0c: astore 1
                     // 0d: aload 1
                     // 0e: bipush 1
                     // 0f: invokespecial java/util/HashMap.<init> (I)V
                     // 12: aload 1
                     // 13: ldc "um_umid_header"
                     // 15: aload 2
                     // 16: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
                     // 19: pop
                     // 1a: aload 0
                     // 1b: getfield com/efs/sdk/memoryinfo/e$1.E Lcom/efs/sdk/memoryinfo/e;
                     // 1e: invokestatic com/efs/sdk/memoryinfo/e.a (Lcom/efs/sdk/memoryinfo/e;)Lcom/efs/sdk/base/EfsReporter;
                     // 21: aload 1
                     // 22: invokevirtual com/efs/sdk/base/EfsReporter.addPublicParams (Ljava/util/Map;)V
                     // 25: ldc com/efs/sdk/memoryinfo/e
                     // 27: astore 1
                     // 28: aload 1
                     // 29: monitorenter
                     // 2a: aload 0
                     // 2b: getfield com/efs/sdk/memoryinfo/e$1.E Lcom/efs/sdk/memoryinfo/e;
                     // 2e: invokestatic com/efs/sdk/memoryinfo/e.b (Lcom/efs/sdk/memoryinfo/e;)Z
                     // 31: pop
                     // 32: aload 1
                     // 33: monitorexit
                     // 34: aload 0
                     // 35: getfield com/efs/sdk/memoryinfo/e$1.E Lcom/efs/sdk/memoryinfo/e;
                     // 38: invokestatic com/efs/sdk/memoryinfo/e.c (Lcom/efs/sdk/memoryinfo/e;)Ljava/util/List;
                     // 3b: invokeinterface java/util/List.iterator ()Ljava/util/Iterator; 1
                     // 40: astore 2
                     // 41: aload 2
                     // 42: invokeinterface java/util/Iterator.hasNext ()Z 1
                     // 47: ifeq 5f
                     // 4a: aload 2
                     // 4b: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
                     // 50: checkcast com/efs/sdk/base/protocol/record/EfsJSONLog
                     // 53: astore 1
                     // 54: aload 0
                     // 55: getfield com/efs/sdk/memoryinfo/e$1.E Lcom/efs/sdk/memoryinfo/e;
                     // 58: aload 1
                     // 59: invokestatic com/efs/sdk/memoryinfo/e.a (Lcom/efs/sdk/memoryinfo/e;Lcom/efs/sdk/base/protocol/record/EfsJSONLog;)V
                     // 5c: goto 41
                     // 5f: new java/lang/StringBuilder
                     // 62: astore 1
                     // 63: aload 1
                     // 64: ldc "send cache:"
                     // 66: invokespecial java/lang/StringBuilder.<init> (Ljava/lang/String;)V
                     // 69: aload 1
                     // 6a: aload 0
                     // 6b: getfield com/efs/sdk/memoryinfo/e$1.E Lcom/efs/sdk/memoryinfo/e;
                     // 6e: invokestatic com/efs/sdk/memoryinfo/e.c (Lcom/efs/sdk/memoryinfo/e;)Ljava/util/List;
                     // 71: invokeinterface java/util/List.size ()I 1
                     // 76: invokevirtual java/lang/StringBuilder.append (I)Ljava/lang/StringBuilder;
                     // 79: pop
                     // 7a: aload 1
                     // 7b: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
                     // 7e: astore 1
                     // 7f: getstatic com/efs/sdk/memoryinfo/a.DEBUG Z
                     // 82: ifeq 8c
                     // 85: ldc "MemoryCollect"
                     // 87: aload 1
                     // 88: invokestatic android/util/Log.d (Ljava/lang/String;Ljava/lang/String;)I
                     // 8b: pop
                     // 8c: aload 0
                     // 8d: getfield com/efs/sdk/memoryinfo/e$1.E Lcom/efs/sdk/memoryinfo/e;
                     // 90: invokestatic com/efs/sdk/memoryinfo/e.c (Lcom/efs/sdk/memoryinfo/e;)Ljava/util/List;
                     // 93: invokeinterface java/util/List.clear ()V 1
                     // 98: aload 0
                     // 99: getfield com/efs/sdk/memoryinfo/e$1.D Landroid/content/Context;
                     // 9c: invokestatic com/umeng/commonsdk/statistics/idtracking/ImprintHandler.getImprintService (Landroid/content/Context;)Lcom/umeng/commonsdk/statistics/idtracking/ImprintHandler;
                     // 9f: ldc "umid"
                     // a1: aload 0
                     // a2: invokevirtual com/umeng/commonsdk/statistics/idtracking/ImprintHandler.unregistImprintCallback (Ljava/lang/String;Lcom/umeng/commonsdk/statistics/internal/UMImprintChangeCallback;)V
                     // a5: goto ad
                     // a8: astore 2
                     // a9: aload 1
                     // aa: monitorexit
                     // ab: aload 2
                     // ac: athrow
                     // ad: return
                     // ae: astore 1
                     // af: ldc "umid "
                     // b1: aload 1
                     // b2: invokestatic com/efs/sdk/memoryinfo/f.a (Ljava/lang/String;Ljava/lang/Throwable;)V
                     // b5: return
                  }
               }
            );
      } else {
         HashMap var4 = new HashMap(1);
         var4.put("um_umid_header", var3);
         var2.addPublicParams(var4);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void a(EfsJSONLog var1) {
      try {
         this.a.send(var1);
      } catch (Throwable var3) {
         f.a("send", var3);
         return;
      }
   }
}
