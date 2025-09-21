package com.google.android.gms.common.internal;

import android.content.Context;
import android.content.ServiceConnection;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.google.android.gms.common.stats.ConnectionTracker;
import java.util.HashMap;
import java.util.concurrent.Executor;

final class zzr extends GmsClientSupervisor {
   private final HashMap<zzn, zzo> zzb = new HashMap<>();
   private final Context zzc;
   private volatile Handler zzd;
   private final zzq zze;
   private final ConnectionTracker zzf;
   private final long zzg;
   private final long zzh;

   zzr(Context var1, Looper var2) {
      zzq var3 = new zzq(this, null);
      this.zze = var3;
      this.zzc = var1.getApplicationContext();
      this.zzd = new com.google.android.gms.internal.common.zzi(var2, var3);
      this.zzf = ConnectionTracker.getInstance();
      this.zzg = 5000L;
      this.zzh = 300000L;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected final void zza(zzn var1, ServiceConnection var2, String var3) {
      Preconditions.checkNotNull(var2, "ServiceConnection must not be null");
      HashMap var5 = this.zzb;
      synchronized (var5){} // $VF: monitorenter 

      Throwable var10000;
      label260: {
         zzo var6;
         try {
            var6 = this.zzb.get(var1);
         } catch (Throwable var48) {
            var10000 = var48;
            boolean var10001 = false;
            break label260;
         }

         label257:
         if (var6 != null) {
            label253: {
               try {
                  if (var6.zzh(var2)) {
                     var6.zzf(var2, var3);
                     if (var6.zzi()) {
                        Message var50 = this.zzd.obtainMessage(0, var1);
                        this.zzd.sendMessageDelayed(var50, this.zzg);
                     }
                     break label253;
                  }
               } catch (Throwable var46) {
                  var10000 = var46;
                  boolean var58 = false;
                  break label257;
               }

               try {
                  var3 = var1.toString();
                  int var4 = var3.length();
                  StringBuilder var49 = new StringBuilder(var4 + 76);
                  var49.append("Trying to unbind a GmsServiceConnection  that was not bound before.  config=");
                  var49.append(var3);
                  IllegalStateException var53 = new IllegalStateException(var49.toString());
                  throw var53;
               } catch (Throwable var45) {
                  var10000 = var45;
                  boolean var59 = false;
                  break label257;
               }
            }

            label244:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var44) {
               var10000 = var44;
               boolean var60 = false;
               break label244;
            }
         } else {
            label256:
            try {
               var3 = var1.toString();
               int var57 = var3.length();
               StringBuilder var52 = new StringBuilder(var57 + 50);
               var52.append("Nonexistent connection status for service config: ");
               var52.append(var3);
               IllegalStateException var54 = new IllegalStateException(var52.toString());
               throw var54;
            } catch (Throwable var47) {
               var10000 = var47;
               boolean var61 = false;
               break label256;
            }
         }
      }

      while (true) {
         Throwable var51 = var10000;

         try {
            // $VF: monitorexit
            throw var51;
         } catch (Throwable var43) {
            var10000 = var43;
            boolean var62 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   protected final boolean zzc(zzn var1, ServiceConnection var2, String var3, Executor var4) {
      Preconditions.checkNotNull(var2, "ServiceConnection must not be null");
      HashMap var8 = this.zzb;
      synchronized (var8){} // $VF: monitorenter 

      Throwable var10000;
      label408: {
         zzo var7;
         try {
            var7 = this.zzb.get(var1);
         } catch (Throwable var80) {
            var10000 = var80;
            boolean var10001 = false;
            break label408;
         }

         zzo var81;
         if (var7 == null) {
            try {
               var7 = new zzo(this, var1);
               var7.zzd(var2, var2, var3);
               var7.zze(var3, var4);
               this.zzb.put(var1, var7);
            } catch (Throwable var78) {
               var10000 = var78;
               boolean var92 = false;
               break label408;
            }

            var81 = var7;
         } else {
            label407: {
               label395: {
                  int var5;
                  try {
                     this.zzd.removeMessages(0, var1);
                     if (var7.zzh(var2)) {
                        break label395;
                     }

                     var7.zzd(var2, var2, var3);
                     var5 = var7.zza();
                  } catch (Throwable var79) {
                     var10000 = var79;
                     boolean var88 = false;
                     break label408;
                  }

                  if (var5 != 1) {
                     if (var5 != 2) {
                        var81 = var7;
                     } else {
                        try {
                           var7.zze(var3, var4);
                        } catch (Throwable var77) {
                           var10000 = var77;
                           boolean var89 = false;
                           break label408;
                        }

                        var81 = var7;
                     }
                  } else {
                     try {
                        var2.onServiceConnected(var7.zzb(), var7.zzc());
                     } catch (Throwable var76) {
                        var10000 = var76;
                        boolean var90 = false;
                        break label408;
                     }

                     var81 = var7;
                  }
                  break label407;
               }

               try {
                  String var82 = var1.toString();
                  int var86 = var82.length();
                  StringBuilder var85 = new StringBuilder(var86 + 81);
                  var85.append("Trying to bind a GmsServiceConnection that was already connected before.  config=");
                  var85.append(var82);
                  IllegalStateException var84 = new IllegalStateException(var85.toString());
                  throw var84;
               } catch (Throwable var75) {
                  var10000 = var75;
                  boolean var91 = false;
                  break label408;
               }
            }
         }

         label376:
         try {
            boolean var6 = var81.zzj();
            // $VF: monitorexit
            return var6;
         } catch (Throwable var74) {
            var10000 = var74;
            boolean var93 = false;
            break label376;
         }
      }

      while (true) {
         Throwable var83 = var10000;

         try {
            // $VF: monitorexit
            throw var83;
         } catch (Throwable var73) {
            var10000 = var73;
            boolean var94 = false;
            continue;
         }
      }
   }

   final void zzi(Looper param1) {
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
      // 01: getfield com/google/android/gms/common/internal/zzr.zzb Ljava/util/HashMap;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: new com/google/android/gms/internal/common/zzi
      // 0a: astore 3
      // 0b: aload 3
      // 0c: aload 1
      // 0d: aload 0
      // 0e: getfield com/google/android/gms/common/internal/zzr.zze Lcom/google/android/gms/common/internal/zzq;
      // 11: invokespecial com/google/android/gms/internal/common/zzi.<init> (Landroid/os/Looper;Landroid/os/Handler$Callback;)V
      // 14: aload 0
      // 15: aload 3
      // 16: putfield com/google/android/gms/common/internal/zzr.zzd Landroid/os/Handler;
      // 19: aload 2
      // 1a: monitorexit
      // 1b: return
      // 1c: astore 1
      // 1d: aload 2
      // 1e: monitorexit
      // 1f: aload 1
      // 20: athrow
   }
}
