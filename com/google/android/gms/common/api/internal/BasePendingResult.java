package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.os.Message;
import android.util.Log;
import android.util.Pair;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.ICancelToken;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

public abstract class BasePendingResult<R extends Result> extends PendingResult<R> {
   static final ThreadLocal<Boolean> zaa = new zaq();
   public static final int zad = 0;
   private zas mResultGuardian;
   protected final BasePendingResult.CallbackHandler<R> zab;
   protected final WeakReference<GoogleApiClient> zac;
   private final Object zae = new Object();
   private final CountDownLatch zaf = new CountDownLatch(1);
   private final ArrayList<PendingResult.StatusListener> zag = new ArrayList<>();
   private ResultCallback<? super R> zah;
   private final AtomicReference<zadb> zai = new AtomicReference<>();
   private R zaj;
   private Status zak;
   private volatile boolean zal;
   private boolean zam;
   private boolean zan;
   private ICancelToken zao;
   private volatile zada<R> zap;
   private boolean zaq = false;

   @Deprecated
   BasePendingResult() {
      this.zab = new BasePendingResult.CallbackHandler<>(Looper.getMainLooper());
      this.zac = new WeakReference<>(null);
   }

   @Deprecated
   protected BasePendingResult(Looper var1) {
      this.zab = new BasePendingResult.CallbackHandler<>(var1);
      this.zac = new WeakReference<>(null);
   }

   protected BasePendingResult(GoogleApiClient var1) {
      Looper var2;
      if (var1 != null) {
         var2 = var1.getLooper();
      } else {
         var2 = Looper.getMainLooper();
      }

      this.zab = new BasePendingResult.CallbackHandler<>(var2);
      this.zac = new WeakReference<>(var1);
   }

   protected BasePendingResult(BasePendingResult.CallbackHandler<R> var1) {
      this.zab = Preconditions.checkNotNull(var1, "CallbackHandler must not be null");
      this.zac = new WeakReference<>(null);
   }

   private final R zaa() {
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
      // 01: getfield com/google/android/gms/common/api/internal/BasePendingResult.zae Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/common/api/internal/BasePendingResult.zal Z
      // 0b: bipush 1
      // 0c: ixor
      // 0d: ldc "Result has already been consumed."
      // 0f: invokestatic com/google/android/gms/common/internal/Preconditions.checkState (ZLjava/lang/Object;)V
      // 12: aload 0
      // 13: invokevirtual com/google/android/gms/common/api/internal/BasePendingResult.isReady ()Z
      // 16: ldc "Result is not ready."
      // 18: invokestatic com/google/android/gms/common/internal/Preconditions.checkState (ZLjava/lang/Object;)V
      // 1b: aload 0
      // 1c: getfield com/google/android/gms/common/api/internal/BasePendingResult.zaj Lcom/google/android/gms/common/api/Result;
      // 1f: astore 1
      // 20: aload 0
      // 21: aconst_null
      // 22: putfield com/google/android/gms/common/api/internal/BasePendingResult.zaj Lcom/google/android/gms/common/api/Result;
      // 25: aload 0
      // 26: aconst_null
      // 27: putfield com/google/android/gms/common/api/internal/BasePendingResult.zah Lcom/google/android/gms/common/api/ResultCallback;
      // 2a: aload 0
      // 2b: bipush 1
      // 2c: putfield com/google/android/gms/common/api/internal/BasePendingResult.zal Z
      // 2f: aload 2
      // 30: monitorexit
      // 31: aload 0
      // 32: getfield com/google/android/gms/common/api/internal/BasePendingResult.zai Ljava/util/concurrent/atomic/AtomicReference;
      // 35: aconst_null
      // 36: invokevirtual java/util/concurrent/atomic/AtomicReference.getAndSet (Ljava/lang/Object;)Ljava/lang/Object;
      // 39: checkcast com/google/android/gms/common/api/internal/zadb
      // 3c: astore 2
      // 3d: aload 2
      // 3e: ifnull 4f
      // 41: aload 2
      // 42: getfield com/google/android/gms/common/api/internal/zadb.zaa Lcom/google/android/gms/common/api/internal/zadc;
      // 45: getfield com/google/android/gms/common/api/internal/zadc.zab Ljava/util/Set;
      // 48: aload 0
      // 49: invokeinterface java/util/Set.remove (Ljava/lang/Object;)Z 2
      // 4e: pop
      // 4f: aload 1
      // 50: invokestatic com/google/android/gms/common/internal/Preconditions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 53: checkcast com/google/android/gms/common/api/Result
      // 56: areturn
      // 57: astore 1
      // 58: aload 2
      // 59: monitorexit
      // 5a: aload 1
      // 5b: athrow
   }

   private final void zab(R var1) {
      this.zaj = (R)var1;
      this.zak = var1.getStatus();
      this.zao = null;
      this.zaf.countDown();
      if (this.zam) {
         this.zah = null;
      } else {
         ResultCallback var4 = this.zah;
         if (var4 == null) {
            if (this.zaj instanceof Releasable) {
               this.mResultGuardian = new zas(this, null);
            }
         } else {
            this.zab.removeMessages(2);
            this.zab.zaa(var4, this.zaa());
         }
      }

      ArrayList var5 = this.zag;
      int var3 = var5.size();

      for (int var2 = 0; var2 < var3; var2++) {
         ((PendingResult.StatusListener)var5.get(var2)).onComplete(this.zak);
      }

      this.zag.clear();
   }

   public static void zal(Result var0) {
      if (var0 instanceof Releasable) {
         try {
            ((Releasable)var0).release();
            return;
         } catch (RuntimeException var2) {
            String var3 = String.valueOf(var0);
            String.valueOf(var3).length();
            Log.w("BasePendingResult", "Unable to release ".concat(String.valueOf(var3)), var2);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void addStatusListener(PendingResult.StatusListener var1) {
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "Callback cannot be null.");
      Object var3 = this.zae;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label158: {
         label151: {
            try {
               if (this.isReady()) {
                  var1.onComplete(this.zak);
                  break label151;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var10001 = false;
               break label158;
            }

            try {
               this.zag.add(var1);
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var25 = false;
               break label158;
            }
         }

         label142:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var26 = false;
            break label142;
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

   @Override
   public final R await() {
      Preconditions.checkNotMainThread("await must not be called on the UI thread");
      boolean var2 = this.zal;
      boolean var1 = true;
      Preconditions.checkState(var2 ^ true, "Result has already been consumed");
      if (this.zap != null) {
         var1 = false;
      }

      Preconditions.checkState(var1, "Cannot await if then() has been called.");

      try {
         this.zaf.await();
      } catch (InterruptedException var4) {
         this.forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
      }

      Preconditions.checkState(this.isReady(), "Result is not ready.");
      return this.zaa();
   }

   @Override
   public final R await(long var1, TimeUnit var3) {
      if (var1 > 0L) {
         Preconditions.checkNotMainThread("await must not be called on the UI thread when time is greater than zero.");
      }

      boolean var5 = this.zal;
      boolean var4 = true;
      Preconditions.checkState(var5 ^ true, "Result has already been consumed.");
      if (this.zap != null) {
         var4 = false;
      }

      Preconditions.checkState(var4, "Cannot await if then() has been called.");

      try {
         if (!this.zaf.await(var1, var3)) {
            this.forceFailureUnlessReady(Status.RESULT_TIMEOUT);
         }
      } catch (InterruptedException var6) {
         this.forceFailureUnlessReady(Status.RESULT_INTERRUPTED);
      }

      Preconditions.checkState(this.isReady(), "Result is not ready.");
      return this.zaa();
   }

   @Override
   public void cancel() {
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
      // 00: aload 0
      // 01: getfield com/google/android/gms/common/api/internal/BasePendingResult.zae Ljava/lang/Object;
      // 04: astore 1
      // 05: aload 1
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/common/api/internal/BasePendingResult.zam Z
      // 0b: ifne 41
      // 0e: aload 0
      // 0f: getfield com/google/android/gms/common/api/internal/BasePendingResult.zal Z
      // 12: ifeq 18
      // 15: goto 41
      // 18: aload 0
      // 19: getfield com/google/android/gms/common/api/internal/BasePendingResult.zao Lcom/google/android/gms/common/internal/ICancelToken;
      // 1c: astore 2
      // 1d: aload 2
      // 1e: ifnull 27
      // 21: aload 2
      // 22: invokeinterface com/google/android/gms/common/internal/ICancelToken.cancel ()V 1
      // 27: aload 0
      // 28: getfield com/google/android/gms/common/api/internal/BasePendingResult.zaj Lcom/google/android/gms/common/api/Result;
      // 2b: invokestatic com/google/android/gms/common/api/internal/BasePendingResult.zal (Lcom/google/android/gms/common/api/Result;)V
      // 2e: aload 0
      // 2f: bipush 1
      // 30: putfield com/google/android/gms/common/api/internal/BasePendingResult.zam Z
      // 33: aload 0
      // 34: aload 0
      // 35: getstatic com/google/android/gms/common/api/Status.RESULT_CANCELED Lcom/google/android/gms/common/api/Status;
      // 38: invokevirtual com/google/android/gms/common/api/internal/BasePendingResult.createFailedResult (Lcom/google/android/gms/common/api/Status;)Lcom/google/android/gms/common/api/Result;
      // 3b: invokespecial com/google/android/gms/common/api/internal/BasePendingResult.zab (Lcom/google/android/gms/common/api/Result;)V
      // 3e: aload 1
      // 3f: monitorexit
      // 40: return
      // 41: aload 1
      // 42: monitorexit
      // 43: return
      // 44: astore 2
      // 45: aload 1
      // 46: monitorexit
      // 47: aload 2
      // 48: athrow
      // 49: astore 2
      // 4a: goto 27
   }

   protected abstract R createFailedResult(Status var1);

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Deprecated
   public final void forceFailureUnlessReady(Status var1) {
      Object var2 = this.zae;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label96: {
         try {
            if (!this.isReady()) {
               this.setResult(this.createFailedResult(var1));
               this.zan = true;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label96;
         }

         label93:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label93;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   @Override
   public final boolean isCanceled() {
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
      // 01: getfield com/google/android/gms/common/api/internal/BasePendingResult.zae Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/common/api/internal/BasePendingResult.zam Z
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

   public final boolean isReady() {
      return this.zaf.getCount() == 0L;
   }

   protected final void setCancelToken(ICancelToken param1) {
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
      // 01: getfield com/google/android/gms/common/api/internal/BasePendingResult.zae Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: putfield com/google/android/gms/common/api/internal/BasePendingResult.zao Lcom/google/android/gms/common/internal/ICancelToken;
      // 0c: aload 2
      // 0d: monitorexit
      // 0e: return
      // 0f: astore 1
      // 10: aload 2
      // 11: monitorexit
      // 12: aload 1
      // 13: athrow
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public final void setResult(R var1) {
      Object var2 = this.zae;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label102: {
         try {
            if (!this.zan && !this.zam) {
               this.isReady();
               Preconditions.checkState(this.isReady() ^ true, "Results have already been set");
               Preconditions.checkState(this.zal ^ true, "Result has already been consumed");
               this.zab((R)var1);
               // $VF: monitorexit
               return;
            }
         } catch (Throwable var14) {
            var10000 = var14;
            boolean var10001 = false;
            break label102;
         }

         label99:
         try {
            zal(var1);
            // $VF: monitorexit
            return;
         } catch (Throwable var13) {
            var10000 = var13;
            boolean var16 = false;
            break label99;
         }
      }

      while (true) {
         Throwable var15 = var10000;

         try {
            // $VF: monitorexit
            throw var15;
         } catch (Throwable var12) {
            var10000 = var12;
            boolean var17 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void setResultCallback(ResultCallback<? super R> var1) {
      Object var4 = this.zae;
      synchronized (var4){} // $VF: monitorenter 
      Throwable var10000;
      if (var1 == null) {
         label392:
         try {
            this.zah = null;
            // $VF: monitorexit
            return;
         } catch (Throwable var70) {
            var10000 = var70;
            boolean var10001 = false;
            break label392;
         }
      } else {
         label425: {
            boolean var3;
            try {
               var3 = this.zal;
            } catch (Throwable var76) {
               var10000 = var76;
               boolean var78 = false;
               break label425;
            }

            boolean var2 = true;

            label414: {
               try {
                  Preconditions.checkState(var3 ^ true, "Result has already been consumed.");
                  if (this.zap == null) {
                     break label414;
                  }
               } catch (Throwable var75) {
                  var10000 = var75;
                  boolean var79 = false;
                  break label425;
               }

               var2 = false;
            }

            try {
               Preconditions.checkState(var2, "Cannot set callbacks if then() has been called.");
               if (this.isCanceled()) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var80 = false;
               break label425;
            }

            label403: {
               try {
                  if (this.isReady()) {
                     this.zab.zaa(var1, this.zaa());
                     break label403;
                  }
               } catch (Throwable var73) {
                  var10000 = var73;
                  boolean var81 = false;
                  break label425;
               }

               try {
                  this.zah = var1;
               } catch (Throwable var72) {
                  var10000 = var72;
                  boolean var82 = false;
                  break label425;
               }
            }

            label394:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var71) {
               var10000 = var71;
               boolean var83 = false;
               break label394;
            }
         }
      }

      while (true) {
         Throwable var77 = var10000;

         try {
            // $VF: monitorexit
            throw var77;
         } catch (Throwable var69) {
            var10000 = var69;
            boolean var84 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void setResultCallback(ResultCallback<? super R> var1, long var2, TimeUnit var4) {
      Object var7 = this.zae;
      synchronized (var7){} // $VF: monitorenter 
      Throwable var10000;
      if (var1 == null) {
         label392:
         try {
            this.zah = null;
            // $VF: monitorexit
            return;
         } catch (Throwable var73) {
            var10000 = var73;
            boolean var10001 = false;
            break label392;
         }
      } else {
         label425: {
            boolean var6;
            try {
               var6 = this.zal;
            } catch (Throwable var79) {
               var10000 = var79;
               boolean var83 = false;
               break label425;
            }

            boolean var5 = true;

            label414: {
               try {
                  Preconditions.checkState(var6 ^ true, "Result has already been consumed.");
                  if (this.zap == null) {
                     break label414;
                  }
               } catch (Throwable var78) {
                  var10000 = var78;
                  boolean var84 = false;
                  break label425;
               }

               var5 = false;
            }

            try {
               Preconditions.checkState(var5, "Cannot set callbacks if then() has been called.");
               if (this.isCanceled()) {
                  // $VF: monitorexit
                  return;
               }
            } catch (Throwable var77) {
               var10000 = var77;
               boolean var85 = false;
               break label425;
            }

            label403: {
               try {
                  if (this.isReady()) {
                     this.zab.zaa(var1, this.zaa());
                     break label403;
                  }
               } catch (Throwable var76) {
                  var10000 = var76;
                  boolean var86 = false;
                  break label425;
               }

               try {
                  this.zah = var1;
                  BasePendingResult.CallbackHandler var80 = this.zab;
                  var2 = var4.toMillis(var2);
                  var80.sendMessageDelayed(var80.obtainMessage(2, this), var2);
               } catch (Throwable var75) {
                  var10000 = var75;
                  boolean var87 = false;
                  break label425;
               }
            }

            label394:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var74) {
               var10000 = var74;
               boolean var88 = false;
               break label394;
            }
         }
      }

      while (true) {
         Throwable var81 = var10000;

         try {
            // $VF: monitorexit
            throw var81;
         } catch (Throwable var72) {
            var10000 = var72;
            boolean var89 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final <S extends Result> TransformedResult<S> then(ResultTransform<? super R, ? extends S> var1) {
      Preconditions.checkState(this.zal ^ true, "Result has already been consumed.");
      Object var4 = this.zae;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label362: {
         zada var5;
         try {
            var5 = this.zap;
         } catch (Throwable var61) {
            var10000 = var61;
            boolean var10001 = false;
            break label362;
         }

         boolean var3 = false;
         boolean var2;
         if (var5 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         try {
            Preconditions.checkState(var2, "Cannot call then() twice.");
         } catch (Throwable var60) {
            var10000 = var60;
            boolean var66 = false;
            break label362;
         }

         var2 = var3;

         label348: {
            try {
               if (this.zah != null) {
                  break label348;
               }
            } catch (Throwable var59) {
               var10000 = var59;
               boolean var67 = false;
               break label362;
            }

            var2 = true;
         }

         label341: {
            try {
               Preconditions.checkState(var2, "Cannot call then() if callbacks are set.");
               Preconditions.checkState(this.zam ^ true, "Cannot call then() if result was canceled.");
               this.zaq = true;
               var5 = new zada(this.zac);
               this.zap = var5;
               var62 = this.zap.then(var1);
               if (this.isReady()) {
                  this.zab.zaa(this.zap, this.zaa());
                  break label341;
               }
            } catch (Throwable var58) {
               var10000 = var58;
               boolean var68 = false;
               break label362;
            }

            try {
               this.zah = this.zap;
            } catch (Throwable var57) {
               var10000 = var57;
               boolean var69 = false;
               break label362;
            }
         }

         label332:
         try {
            // $VF: monitorexit
            return var62;
         } catch (Throwable var56) {
            var10000 = var56;
            boolean var70 = false;
            break label332;
         }
      }

      while (true) {
         Throwable var63 = var10000;

         try {
            // $VF: monitorexit
            throw var63;
         } catch (Throwable var55) {
            var10000 = var55;
            boolean var71 = false;
            continue;
         }
      }
   }

   public final void zak() {
      boolean var3 = this.zaq;
      boolean var2 = true;
      boolean var1 = var2;
      if (!var3) {
         if (zaa.get()) {
            var1 = var2;
         } else {
            var1 = false;
         }
      }

      this.zaq = var1;
   }

   public final boolean zam() {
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
      // 00: aload 0
      // 01: getfield com/google/android/gms/common/api/internal/BasePendingResult.zae Ljava/lang/Object;
      // 04: astore 3
      // 05: aload 3
      // 06: monitorenter
      // 07: aload 0
      // 08: getfield com/google/android/gms/common/api/internal/BasePendingResult.zac Ljava/lang/ref/WeakReference;
      // 0b: invokevirtual java/lang/ref/WeakReference.get ()Ljava/lang/Object;
      // 0e: checkcast com/google/android/gms/common/api/GoogleApiClient
      // 11: ifnull 1b
      // 14: aload 0
      // 15: getfield com/google/android/gms/common/api/internal/BasePendingResult.zaq Z
      // 18: ifne 1f
      // 1b: aload 0
      // 1c: invokevirtual com/google/android/gms/common/api/internal/BasePendingResult.cancel ()V
      // 1f: aload 0
      // 20: invokevirtual com/google/android/gms/common/api/internal/BasePendingResult.isCanceled ()Z
      // 23: istore 1
      // 24: aload 3
      // 25: monitorexit
      // 26: iload 1
      // 27: ireturn
      // 28: astore 2
      // 29: aload 3
      // 2a: monitorexit
      // 2b: aload 2
      // 2c: athrow
   }

   public final void zan(zadb var1) {
      this.zai.set(var1);
   }

   public static class CallbackHandler<R extends Result> extends com.google.android.gms.internal.base.zaq {
      public CallbackHandler() {
         super(Looper.getMainLooper());
      }

      public CallbackHandler(Looper var1) {
         super(var1);
      }

      public final void handleMessage(Message var1) {
         int var2 = var1.what;
         if (var2 != 1) {
            if (var2 != 2) {
               var2 = var1.what;
               StringBuilder var9 = new StringBuilder(45);
               var9.append("Don't know how to handle message: ");
               var9.append(var2);
               Exception var6 = new Exception();
               Log.wtf("BasePendingResult", var9.toString(), var6);
            } else {
               ((BasePendingResult)var1.obj).forceFailureUnlessReady(Status.RESULT_TIMEOUT);
            }
         } else {
            Pair var3 = (Pair)var1.obj;
            ResultCallback var5 = (ResultCallback)var3.first;
            Result var8 = (Result)var3.second;

            try {
               var5.onResult(var8);
            } catch (RuntimeException var4) {
               BasePendingResult.zal(var8);
               throw var4;
            }
         }
      }

      public final void zaa(ResultCallback<? super R> var1, R var2) {
         int var3 = BasePendingResult.zad;
         this.sendMessage(this.obtainMessage(1, new Pair(Preconditions.checkNotNull(var1), var2)));
      }
   }
}
