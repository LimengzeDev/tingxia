package com.google.android.gms.common.internal;

import android.content.ComponentName;
import android.content.Context;
import android.content.ServiceConnection;
import android.os.HandlerThread;
import java.util.concurrent.Executor;

public abstract class GmsClientSupervisor {
   static HandlerThread zza;
   private static int zzb;
   private static final Object zzc = new Object();
   private static zzr zzd;
   private static boolean zze;

   public static int getDefaultBindFlags() {
      return zzb;
   }

   public static GmsClientSupervisor getInstance(Context param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.util.collections.fixed.FastFixedSet.contains(Object)" because "predset" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.lambda$removeErroneousNodes$1(FastExtendedPostdominanceHelper.java:231)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.iterateReachability(FastExtendedPostdominanceHelper.java:373)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.removeErroneousNodes(FastExtendedPostdominanceHelper.java:207)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.FastExtendedPostdominanceHelper.getExtendedPostdominators(FastExtendedPostdominanceHelper.java:63)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.findGeneralStatement(DomHelper.java:516)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:451)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.processStatement(DomHelper.java:358)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:208)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: getstatic com/google/android/gms/common/internal/GmsClientSupervisor.zzc Ljava/lang/Object;
      // 03: astore 1
      // 04: aload 1
      // 05: monitorenter
      // 06: getstatic com/google/android/gms/common/internal/GmsClientSupervisor.zzd Lcom/google/android/gms/common/internal/zzr;
      // 09: ifnonnull 34
      // 0c: new com/google/android/gms/common/internal/zzr
      // 0f: astore 3
      // 10: aload 0
      // 11: invokevirtual android/content/Context.getApplicationContext ()Landroid/content/Context;
      // 14: astore 2
      // 15: getstatic com/google/android/gms/common/internal/GmsClientSupervisor.zze Z
      // 18: ifeq 25
      // 1b: invokestatic com/google/android/gms/common/internal/GmsClientSupervisor.getOrStartHandlerThread ()Landroid/os/HandlerThread;
      // 1e: invokevirtual android/os/HandlerThread.getLooper ()Landroid/os/Looper;
      // 21: astore 0
      // 22: goto 2a
      // 25: aload 0
      // 26: invokevirtual android/content/Context.getMainLooper ()Landroid/os/Looper;
      // 29: astore 0
      // 2a: aload 3
      // 2b: aload 2
      // 2c: aload 0
      // 2d: invokespecial com/google/android/gms/common/internal/zzr.<init> (Landroid/content/Context;Landroid/os/Looper;)V
      // 30: aload 3
      // 31: putstatic com/google/android/gms/common/internal/GmsClientSupervisor.zzd Lcom/google/android/gms/common/internal/zzr;
      // 34: aload 1
      // 35: monitorexit
      // 36: getstatic com/google/android/gms/common/internal/GmsClientSupervisor.zzd Lcom/google/android/gms/common/internal/zzr;
      // 39: areturn
      // 3a: astore 0
      // 3b: aload 1
      // 3c: monitorexit
      // 3d: aload 0
      // 3e: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static HandlerThread getOrStartHandlerThread() {
      Object var0 = zzc;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label116: {
         HandlerThread var1;
         try {
            var1 = zza;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label116;
         }

         if (var1 != null) {
            label110:
            try {
               // $VF: monitorexit
               return var1;
            } catch (Throwable var19) {
               var10000 = var19;
               boolean var25 = false;
               break label110;
            }
         } else {
            label112:
            try {
               var1 = new HandlerThread("GoogleApiHandler", 9);
               zza = var1;
               var1.start();
               var1 = zza;
               // $VF: monitorexit
               return var1;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var26 = false;
               break label112;
            }
         }
      }

      while (true) {
         Throwable var22 = var10000;

         try {
            // $VF: monitorexit
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var27 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void setUseHandlerThreadForCallbacks() {
      Object var0 = zzc;
      synchronized (var0){} // $VF: monitorenter 

      Throwable var10000;
      label134: {
         zzr var1;
         try {
            var1 = zzd;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label134;
         }

         if (var1 != null) {
            try {
               if (!zze) {
                  var1.zzi(getOrStartHandlerThread().getLooper());
               }
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var23 = false;
               break label134;
            }
         }

         label123:
         try {
            zze = true;
            // $VF: monitorexit
            return;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var24 = false;
            break label123;
         }
      }

      while (true) {
         Throwable var22 = var10000;

         try {
            // $VF: monitorexit
            throw var22;
         } catch (Throwable var18) {
            var10000 = var18;
            boolean var25 = false;
            continue;
         }
      }
   }

   public boolean bindService(ComponentName var1, ServiceConnection var2, String var3) {
      return this.zzc(new zzn(var1, getDefaultBindFlags()), var2, var3, null);
   }

   public boolean bindService(String var1, ServiceConnection var2, String var3) {
      return this.zzc(new zzn(var1, getDefaultBindFlags(), false), var2, var3, null);
   }

   public void unbindService(ComponentName var1, ServiceConnection var2, String var3) {
      this.zza(new zzn(var1, getDefaultBindFlags()), var2, var3);
   }

   public void unbindService(String var1, ServiceConnection var2, String var3) {
      this.zza(new zzn(var1, getDefaultBindFlags(), false), var2, var3);
   }

   protected abstract void zza(zzn var1, ServiceConnection var2, String var3);

   public final void zzb(String var1, String var2, int var3, ServiceConnection var4, String var5, boolean var6) {
      this.zza(new zzn(var1, var2, var3, var6), var4, var5);
   }

   protected abstract boolean zzc(zzn var1, ServiceConnection var2, String var3, Executor var4);
}
