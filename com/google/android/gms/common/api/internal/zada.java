package com.google.android.gms.common.api.internal;

import android.os.Looper;
import android.util.Log;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Releasable;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultCallbacks;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.api.TransformedResult;
import com.google.android.gms.common.internal.Preconditions;
import java.lang.ref.WeakReference;
import java.util.concurrent.ExecutorService;

public final class zada<R extends Result> extends TransformedResult<R> implements ResultCallback<R> {
   private ResultTransform<? super R, ? extends Result> zaa = null;
   private zada<? extends Result> zab = null;
   private volatile ResultCallbacks<? super R> zac = null;
   private PendingResult<R> zad = null;
   private final Object zae = new Object();
   private Status zaf = null;
   private final WeakReference<GoogleApiClient> zag;
   private final zacz zah;
   private boolean zai = false;

   public zada(WeakReference<GoogleApiClient> var1) {
      Preconditions.checkNotNull(var1, "GoogleApiClient reference must not be null");
      this.zag = var1;
      GoogleApiClient var2 = (GoogleApiClient)var1.get();
      Looper var3;
      if (var2 != null) {
         var3 = var2.getLooper();
      } else {
         var3 = Looper.getMainLooper();
      }

      this.zah = new zacz(this, var3);
   }

   private final void zaj(Status param1) {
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
      // 01: getfield com/google/android/gms/common/api/internal/zada.zae Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: putfield com/google/android/gms/common/api/internal/zada.zaf Lcom/google/android/gms/common/api/Status;
      // 0c: aload 0
      // 0d: aload 1
      // 0e: invokespecial com/google/android/gms/common/api/internal/zada.zal (Lcom/google/android/gms/common/api/Status;)V
      // 11: aload 2
      // 12: monitorexit
      // 13: return
      // 14: astore 1
      // 15: aload 2
      // 16: monitorexit
      // 17: aload 1
      // 18: athrow
   }

   private final void zak() {
      if (this.zaa != null || this.zac != null) {
         GoogleApiClient var1 = this.zag.get();
         if (!this.zai && this.zaa != null && var1 != null) {
            var1.zao(this);
            this.zai = true;
         }

         Status var2 = this.zaf;
         if (var2 != null) {
            this.zal(var2);
         } else {
            PendingResult var3 = this.zad;
            if (var3 != null) {
               var3.setResultCallback(this);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private final void zal(Status var1) {
      Object var2 = this.zae;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label173: {
         ResultTransform var3;
         try {
            var3 = this.zaa;
         } catch (Throwable var33) {
            var10000 = var33;
            boolean var10001 = false;
            break label173;
         }

         if (var3 != null) {
            try {
               var1 = Preconditions.checkNotNull(var3.onFailure(var1), "onFailure must not return null");
               Preconditions.checkNotNull(this.zab).zaj(var1);
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var36 = false;
               break label173;
            }
         } else {
            try {
               if (this.zam()) {
                  Preconditions.checkNotNull(this.zac).onFailure(var1);
               }
            } catch (Throwable var31) {
               var10000 = var31;
               boolean var37 = false;
               break label173;
            }
         }

         label160:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var38 = false;
            break label160;
         }
      }

      while (true) {
         Throwable var35 = var10000;

         try {
            // $VF: monitorexit
            throw var35;
         } catch (Throwable var29) {
            var10000 = var29;
            boolean var39 = false;
            continue;
         }
      }
   }

   private final boolean zam() {
      GoogleApiClient var1 = this.zag.get();
      return this.zac != null && var1 != null;
   }

   private static final void zan(Result var0) {
      if (var0 instanceof Releasable) {
         try {
            ((Releasable)var0).release();
            return;
         } catch (RuntimeException var2) {
            String var3 = String.valueOf(var0);
            String.valueOf(var3).length();
            Log.w("TransformedResultImpl", "Unable to release ".concat(String.valueOf(var3)), var2);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void andFinally(ResultCallbacks<? super R> var1) {
      Object var4 = this.zae;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label162: {
         ResultCallbacks var5;
         try {
            var5 = this.zac;
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var10001 = false;
            break label162;
         }

         boolean var3 = true;
         boolean var2;
         if (var5 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         label153: {
            label152: {
               try {
                  Preconditions.checkState(var2, "Cannot call andFinally() twice.");
                  if (this.zaa == null) {
                     break label152;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var28 = false;
                  break label162;
               }

               var2 = false;
               break label153;
            }

            var2 = var3;
         }

         label146:
         try {
            Preconditions.checkState(var2, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zac = var1;
            this.zak();
            // $VF: monitorexit
            return;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var29 = false;
            break label146;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var30 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public final void onResult(R var1) {
      Object var2 = this.zae;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label236: {
         label228: {
            label234: {
               try {
                  if (!var1.getStatus().isSuccess()) {
                     break label234;
                  }

                  if (this.zaa != null) {
                     ExecutorService var3 = zaco.zaa();
                     zacy var4 = new zacy(this, var1);
                     var3.submit(var4);
                     break label228;
                  }
               } catch (Throwable var34) {
                  var10000 = var34;
                  boolean var10001 = false;
                  break label236;
               }

               try {
                  if (this.zam()) {
                     Preconditions.checkNotNull(this.zac).onSuccess((R)var1);
                  }
                  break label228;
               } catch (Throwable var33) {
                  var10000 = var33;
                  boolean var36 = false;
                  break label236;
               }
            }

            try {
               this.zaj(var1.getStatus());
               zan(var1);
            } catch (Throwable var32) {
               var10000 = var32;
               boolean var37 = false;
               break label236;
            }
         }

         label211:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var31) {
            var10000 = var31;
            boolean var38 = false;
            break label211;
         }
      }

      while (true) {
         Throwable var35 = var10000;

         try {
            // $VF: monitorexit
            throw var35;
         } catch (Throwable var30) {
            var10000 = var30;
            boolean var39 = false;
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
      Object var4 = this.zae;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label162: {
         ResultTransform var5;
         try {
            var5 = this.zaa;
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var10001 = false;
            break label162;
         }

         boolean var3 = true;
         boolean var2;
         if (var5 == null) {
            var2 = true;
         } else {
            var2 = false;
         }

         label153: {
            label152: {
               try {
                  Preconditions.checkState(var2, "Cannot call then() twice.");
                  if (this.zac == null) {
                     break label152;
                  }
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var29 = false;
                  break label162;
               }

               var2 = false;
               break label153;
            }

            var2 = var3;
         }

         label146:
         try {
            Preconditions.checkState(var2, "Cannot call then() and andFinally() on the same TransformedResult.");
            this.zaa = var1;
            zada var27 = new zada(this.zag);
            this.zab = var27;
            this.zak();
            // $VF: monitorexit
            return var27;
         } catch (Throwable var23) {
            var10000 = var23;
            boolean var30 = false;
            break label146;
         }
      }

      while (true) {
         Throwable var26 = var10000;

         try {
            // $VF: monitorexit
            throw var26;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var31 = false;
            continue;
         }
      }
   }

   final void zah() {
      this.zac = null;
   }

   public final void zai(PendingResult<?> param1) {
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
      // 01: getfield com/google/android/gms/common/api/internal/zada.zae Ljava/lang/Object;
      // 04: astore 2
      // 05: aload 2
      // 06: monitorenter
      // 07: aload 0
      // 08: aload 1
      // 09: putfield com/google/android/gms/common/api/internal/zada.zad Lcom/google/android/gms/common/api/PendingResult;
      // 0c: aload 0
      // 0d: invokespecial com/google/android/gms/common/api/internal/zada.zak ()V
      // 10: aload 2
      // 11: monitorexit
      // 12: return
      // 13: astore 1
      // 14: aload 2
      // 15: monitorexit
      // 16: aload 1
      // 17: athrow
   }
}
