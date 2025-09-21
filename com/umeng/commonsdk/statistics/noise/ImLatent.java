package com.umeng.commonsdk.statistics.noise;

import android.content.Context;
import com.umeng.commonsdk.statistics.a;
import com.umeng.commonsdk.statistics.idtracking.ImprintHandler;
import com.umeng.commonsdk.statistics.internal.StatTracer;
import com.umeng.commonsdk.statistics.internal.d;

public class ImLatent implements d {
   private static ImLatent instanse;
   private final int LATENT_MAX;
   private final int LATENT_WINDOW;
   private final long _360HOURS_IN_MS;
   private final long _36HOURS_IN_MS;
   private final int _DEFAULT_HOURS = 360;
   private final int _DEFAULT_MAX_LATENT;
   private final int _DEFAULT_MIN_HOURS = 36;
   private final int _DEFAULT_MIN_LATENT = 1;
   private final long _ONE_HOURS_IN_MS;
   private Context context;
   private long latentHour;
   private int latentWindow;
   private long mDelay;
   private long mElapsed;
   private boolean mLatentActivite;
   private Object mLatentLock;
   private StatTracer statTracer;
   private com.umeng.commonsdk.statistics.common.d storeHelper;

   private ImLatent(Context var1, StatTracer var2) {
      this._DEFAULT_MAX_LATENT = 1800;
      this._ONE_HOURS_IN_MS = 3600000L;
      this._360HOURS_IN_MS = 1296000000L;
      this._36HOURS_IN_MS = 129600000L;
      this.LATENT_MAX = 1800000;
      this.LATENT_WINDOW = 10;
      this.latentHour = 1296000000L;
      this.latentWindow = 10;
      this.mDelay = 0L;
      this.mElapsed = 0L;
      this.mLatentActivite = false;
      this.mLatentLock = new Object();
      this.context = var1;
      this.storeHelper = com.umeng.commonsdk.statistics.common.d.a(var1);
      this.statTracer = var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static ImLatent getService(Context var0, StatTracer var1) {
      Class<ImLatent> var2 = ImLatent.class;
      synchronized (var2){} // $VF: monitorenter 

      try {
         if (instanse == null) {
            ImLatent var3 = new ImLatent(var0, var1);
            instanse = var3;
            var3.onImprintChanged(ImprintHandler.getImprintService(var0).c());
         }

         var6 = instanse;
      } finally {
         // $VF: monitorexit
      }

      return var6;
   }

   public long getDelayTime() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentLock Ljava/lang/Object;
      // 04: astore 4
      // 06: aload 4
      // 08: monitorenter
      // 09: aload 0
      // 0a: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mDelay J
      // 0d: lstore 1
      // 0e: aload 4
      // 10: monitorexit
      // 11: lload 1
      // 12: lreturn
      // 13: astore 3
      // 14: aload 4
      // 16: monitorexit
      // 17: aload 3
      // 18: athrow
   }

   public long getElapsedTime() {
      return this.mElapsed;
   }

   public boolean isLatentActivite() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentLock Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentActivite Z
      // 0b: istore 1
      // 0c: aload 2
      // 0d: monitorexit
      // 0e: iload 1
      // 0f: ireturn
      // 10: astore 3
      // 11: aload 2
      // 12: monitorexit
      // 13: aload 3
      // 14: athrow
   }

   public void latentDeactivite() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentLock Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: bipush 0
      // 09: putfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentActivite Z
      // 0c: aload 1
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 2
      // 10: aload 1
      // 11: monitorexit
      // 12: aload 2
      // 13: athrow
   }

   @Override
   public void onImprintChanged(ImprintHandler.a var1) {
      int var3 = 360;
      int var2 = Integer.valueOf(var1.a("latent_hours", String.valueOf(360)));
      if (var2 <= 36) {
         var2 = var3;
      }

      label27: {
         this.latentHour = (long)var2 * 3600000L;
         var3 = Integer.valueOf(var1.a("latent", "0"));
         if (var3 >= 1) {
            var2 = var3;
            if (var3 <= 1800) {
               break label27;
            }
         }

         var2 = 0;
      }

      if (var2 == 0) {
         if (a.c > 0 && a.c <= 1800000) {
            this.latentWindow = a.c;
         } else {
            this.latentWindow = 10;
         }
      } else {
         this.latentWindow = var2;
      }
   }

   public boolean shouldStartLatency() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/umeng/commonsdk/statistics/noise/ImLatent.storeHelper Lcom/umeng/commonsdk/statistics/common/d;
      // 04: invokevirtual com/umeng/commonsdk/statistics/common/d.c ()Z
      // 07: ifeq 0c
      // 0a: bipush 0
      // 0b: ireturn
      // 0c: aload 0
      // 0d: getfield com/umeng/commonsdk/statistics/noise/ImLatent.statTracer Lcom/umeng/commonsdk/statistics/internal/StatTracer;
      // 10: invokevirtual com/umeng/commonsdk/statistics/internal/StatTracer.isFirstRequest ()Z
      // 13: ifeq 18
      // 16: bipush 0
      // 17: ireturn
      // 18: aload 0
      // 19: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentLock Ljava/lang/Object;
      // 1c: astore 4
      // 1e: aload 4
      // 20: monitorenter
      // 21: aload 0
      // 22: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentActivite Z
      // 25: ifeq 2d
      // 28: aload 4
      // 2a: monitorexit
      // 2b: bipush 0
      // 2c: ireturn
      // 2d: aload 4
      // 2f: monitorexit
      // 30: aload 0
      // 31: getfield com/umeng/commonsdk/statistics/noise/ImLatent.statTracer Lcom/umeng/commonsdk/statistics/internal/StatTracer;
      // 34: invokevirtual com/umeng/commonsdk/statistics/internal/StatTracer.getLastReqTime ()J
      // 37: lstore 1
      // 38: invokestatic java/lang/System.currentTimeMillis ()J
      // 3b: lload 1
      // 3c: lsub
      // 3d: lstore 1
      // 3e: lload 1
      // 3f: aload 0
      // 40: getfield com/umeng/commonsdk/statistics/noise/ImLatent.latentHour J
      // 43: lcmp
      // 44: ifle 7a
      // 47: aload 0
      // 48: getfield com/umeng/commonsdk/statistics/noise/ImLatent.context Landroid/content/Context;
      // 4b: invokestatic com/umeng/commonsdk/statistics/idtracking/Envelope.getSignature (Landroid/content/Context;)Ljava/lang/String;
      // 4e: astore 4
      // 50: aload 0
      // 51: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentLock Ljava/lang/Object;
      // 54: astore 3
      // 55: aload 3
      // 56: monitorenter
      // 57: aload 0
      // 58: aload 0
      // 59: getfield com/umeng/commonsdk/statistics/noise/ImLatent.latentWindow I
      // 5c: aload 4
      // 5e: invokestatic com/umeng/commonsdk/statistics/common/DataHelper.random (ILjava/lang/String;)I
      // 61: i2l
      // 62: putfield com/umeng/commonsdk/statistics/noise/ImLatent.mDelay J
      // 65: aload 0
      // 66: lload 1
      // 67: putfield com/umeng/commonsdk/statistics/noise/ImLatent.mElapsed J
      // 6a: aload 0
      // 6b: bipush 1
      // 6c: putfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentActivite Z
      // 6f: aload 3
      // 70: monitorexit
      // 71: bipush 1
      // 72: ireturn
      // 73: astore 4
      // 75: aload 3
      // 76: monitorexit
      // 77: aload 4
      // 79: athrow
      // 7a: lload 1
      // 7b: ldc2_w 129600000
      // 7e: lcmp
      // 7f: ifle a3
      // 82: aload 0
      // 83: getfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentLock Ljava/lang/Object;
      // 86: astore 3
      // 87: aload 3
      // 88: monitorenter
      // 89: aload 0
      // 8a: lconst_0
      // 8b: putfield com/umeng/commonsdk/statistics/noise/ImLatent.mDelay J
      // 8e: aload 0
      // 8f: lload 1
      // 90: putfield com/umeng/commonsdk/statistics/noise/ImLatent.mElapsed J
      // 93: aload 0
      // 94: bipush 1
      // 95: putfield com/umeng/commonsdk/statistics/noise/ImLatent.mLatentActivite Z
      // 98: aload 3
      // 99: monitorexit
      // 9a: bipush 1
      // 9b: ireturn
      // 9c: astore 4
      // 9e: aload 3
      // 9f: monitorexit
      // a0: aload 4
      // a2: athrow
      // a3: bipush 0
      // a4: ireturn
      // a5: astore 3
      // a6: aload 4
      // a8: monitorexit
      // a9: aload 3
      // aa: athrow
   }
}
