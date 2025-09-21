package com.google.android.gms.common.api.internal;

import android.app.Activity;
import android.app.ActivityManager;
import android.app.Application;
import android.app.ActivityManager.RunningAppProcessInfo;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.ComponentCallbacks2;
import android.content.res.Configuration;
import android.os.Bundle;
import com.google.android.gms.common.util.PlatformVersion;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.concurrent.atomic.AtomicBoolean;

public final class BackgroundDetector implements ActivityLifecycleCallbacks, ComponentCallbacks2 {
   private static final BackgroundDetector zza = new BackgroundDetector();
   private final AtomicBoolean zzb = new AtomicBoolean();
   private final AtomicBoolean zzc = new AtomicBoolean();
   private final ArrayList<BackgroundDetector.BackgroundStateChangeListener> zzd = new ArrayList<>();
   private boolean zze = false;

   private BackgroundDetector() {
   }

   public static BackgroundDetector getInstance() {
      return zza;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void initialize(Application var0) {
      BackgroundDetector var1 = zza;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (!var1.zze) {
               var0.registerActivityLifecycleCallbacks(var1);
               var0.registerComponentCallbacks(var1);
               var1.zze = true;
            }

            // $VF: monitorexit
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            return;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var15 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var14 = var10000;

         try {
            // $VF: monitorexit
            throw var14;
         } catch (Throwable var11) {
            var10000 = var11;
            boolean var16 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void zza(boolean var1) {
      BackgroundDetector var2 = zza;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         Iterator var3;
         try {
            var3 = this.zzd.iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var3.hasNext()) {
                  ((BackgroundDetector.BackgroundStateChangeListener)var3.next()).onBackgroundStateChanged(var1);
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var25 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   public void addListener(BackgroundDetector.BackgroundStateChangeListener param1) {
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
      // 00: getstatic com/google/android/gms/common/api/internal/BackgroundDetector.zza Lcom/google/android/gms/common/api/internal/BackgroundDetector;
      // 03: astore 2
      // 04: aload 2
      // 05: monitorenter
      // 06: aload 0
      // 07: getfield com/google/android/gms/common/api/internal/BackgroundDetector.zzd Ljava/util/ArrayList;
      // 0a: aload 1
      // 0b: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 0e: pop
      // 0f: aload 2
      // 10: monitorexit
      // 11: return
      // 12: astore 1
      // 13: aload 2
      // 14: monitorexit
      // 15: aload 1
      // 16: athrow
   }

   public boolean isInBackground() {
      return this.zzb.get();
   }

   public final void onActivityCreated(Activity var1, Bundle var2) {
      boolean var3 = this.zzb.compareAndSet(true, false);
      this.zzc.set(true);
      if (var3) {
         this.zza(false);
      }
   }

   public final void onActivityDestroyed(Activity var1) {
   }

   public final void onActivityPaused(Activity var1) {
   }

   public final void onActivityResumed(Activity var1) {
      boolean var2 = this.zzb.compareAndSet(true, false);
      this.zzc.set(true);
      if (var2) {
         this.zza(false);
      }
   }

   public final void onActivitySaveInstanceState(Activity var1, Bundle var2) {
   }

   public final void onActivityStarted(Activity var1) {
   }

   public final void onActivityStopped(Activity var1) {
   }

   public final void onConfigurationChanged(Configuration var1) {
   }

   public final void onLowMemory() {
   }

   public final void onTrimMemory(int var1) {
      if (var1 == 20 && this.zzb.compareAndSet(false, true)) {
         this.zzc.set(true);
         this.zza(true);
      }
   }

   public boolean readCurrentStateIfPossible(boolean var1) {
      if (!this.zzc.get()) {
         if (!PlatformVersion.isAtLeastJellyBean()) {
            return var1;
         }

         RunningAppProcessInfo var2 = new RunningAppProcessInfo();
         ActivityManager.getMyMemoryState(var2);
         if (!this.zzc.getAndSet(true) && var2.importance > 100) {
            this.zzb.set(true);
         }
      }

      return this.isInBackground();
   }

   public interface BackgroundStateChangeListener {
      void onBackgroundStateChanged(boolean var1);
   }
}
