package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.ServiceConnection;
import android.os.IBinder;

public final class zze implements ServiceConnection {
   final BaseGmsClient zza;
   private final int zzb;

   public zze(BaseGmsClient var1, int var2) {
      this.zza = var1;
      this.zzb = var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void onServiceConnected(ComponentName var1, IBinder var2) {
      BaseGmsClient var35 = this.zza;
      if (var2 == null) {
         BaseGmsClient.zzk(var35, 16);
      } else {
         Object var3 = BaseGmsClient.zzd(var35);
         synchronized (var3){} // $VF: monitorenter 

         label216: {
            Throwable var10000;
            label218: {
               BaseGmsClient var4;
               try {
                  var4 = this.zza;
                  var36 = var2.queryLocalInterface("com.google.android.gms.common.internal.IGmsServiceBroker");
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break label218;
               }

               label204: {
                  if (var36 != null) {
                     try {
                        if (var36 instanceof IGmsServiceBroker) {
                           var37 = (IGmsServiceBroker)var36;
                           break label204;
                        }
                     } catch (Throwable var33) {
                        var10000 = var33;
                        boolean var39 = false;
                        break label218;
                     }
                  }

                  try {
                     var37 = new zzac(var2);
                  } catch (Throwable var32) {
                     var10000 = var32;
                     boolean var40 = false;
                     break label218;
                  }
               }

               label196:
               try {
                  BaseGmsClient.zzh(var4, (IGmsServiceBroker)var37);
                  // $VF: monitorexit
                  break label216;
               } catch (Throwable var31) {
                  var10000 = var31;
                  boolean var41 = false;
                  break label196;
               }
            }

            while (true) {
               Throwable var38 = var10000;

               try {
                  // $VF: monitorexit
                  throw var38;
               } catch (Throwable var30) {
                  var10000 = var30;
                  boolean var42 = false;
                  continue;
               }
            }
         }

         this.zza.zzl(0, null, this.zzb);
      }
   }

   public final void onServiceDisconnected(ComponentName param1) {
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
      // 01: getfield com/google/android/gms/common/internal/zze.zza Lcom/google/android/gms/common/internal/BaseGmsClient;
      // 04: invokestatic com/google/android/gms/common/internal/BaseGmsClient.zzd (Lcom/google/android/gms/common/internal/BaseGmsClient;)Ljava/lang/Object;
      // 07: astore 2
      // 08: aload 2
      // 09: monitorenter
      // 0a: aload 0
      // 0b: getfield com/google/android/gms/common/internal/zze.zza Lcom/google/android/gms/common/internal/BaseGmsClient;
      // 0e: aconst_null
      // 0f: invokestatic com/google/android/gms/common/internal/BaseGmsClient.zzh (Lcom/google/android/gms/common/internal/BaseGmsClient;Lcom/google/android/gms/common/internal/IGmsServiceBroker;)V
      // 12: aload 2
      // 13: monitorexit
      // 14: aload 0
      // 15: getfield com/google/android/gms/common/internal/zze.zza Lcom/google/android/gms/common/internal/BaseGmsClient;
      // 18: getfield com/google/android/gms/common/internal/BaseGmsClient.zzb Landroid/os/Handler;
      // 1b: astore 1
      // 1c: aload 1
      // 1d: aload 1
      // 1e: bipush 6
      // 20: aload 0
      // 21: getfield com/google/android/gms/common/internal/zze.zzb I
      // 24: bipush 1
      // 25: invokevirtual android/os/Handler.obtainMessage (III)Landroid/os/Message;
      // 28: invokevirtual android/os/Handler.sendMessage (Landroid/os/Message;)Z
      // 2b: pop
      // 2c: return
      // 2d: astore 1
      // 2e: aload 2
      // 2f: monitorexit
      // 30: aload 1
      // 31: athrow
   }
}
