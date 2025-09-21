package com.google.android.gms.tasks;

import android.os.Looper;
import com.google.android.gms.common.internal.Preconditions;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import java.util.concurrent.CancellationException;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.Executor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;

public final class Tasks {
   private Tasks() {
   }

   public static <TResult> TResult await(Task<TResult> var0) throws ExecutionException, InterruptedException {
      Preconditions.checkNotMainThread();
      Preconditions.checkNotNull(var0, "Task must not be null");
      if (var0.isComplete()) {
         return zza(var0);
      } else {
         zzad var1 = new zzad(null);
         zzb(var0, var1);
         var1.zza();
         return zza(var0);
      }
   }

   public static <TResult> TResult await(Task<TResult> var0, long var1, TimeUnit var3) throws ExecutionException, InterruptedException, TimeoutException {
      Preconditions.checkNotMainThread();
      Preconditions.checkNotNull(var0, "Task must not be null");
      Preconditions.checkNotNull(var3, "TimeUnit must not be null");
      if (var0.isComplete()) {
         return zza(var0);
      } else {
         zzad var4 = new zzad(null);
         zzb(var0, var4);
         if (var4.zzb(var1, var3)) {
            return zza(var0);
         } else {
            throw new TimeoutException("Timed out waiting for Task");
         }
      }
   }

   @Deprecated
   public static <TResult> Task<TResult> call(Callable<TResult> var0) {
      return call(TaskExecutors.MAIN_THREAD, var0);
   }

   @Deprecated
   public static <TResult> Task<TResult> call(Executor var0, Callable<TResult> var1) {
      Preconditions.checkNotNull(var0, "Executor must not be null");
      Preconditions.checkNotNull(var1, "Callback must not be null");
      zzw var2 = new zzw();
      var0.execute(new zzz(var2, var1));
      return var2;
   }

   public static <TResult> Task<TResult> forCanceled() {
      zzw var0 = new zzw();
      var0.zzc();
      return var0;
   }

   public static <TResult> Task<TResult> forException(Exception var0) {
      zzw var1 = new zzw();
      var1.zza(var0);
      return var1;
   }

   public static <TResult> Task<TResult> forResult(TResult var0) {
      zzw var1 = new zzw();
      var1.zzb(var0);
      return var1;
   }

   public static Task<Void> whenAll(Collection<? extends Task<?>> var0) {
      if (var0 != null && !var0.isEmpty()) {
         Iterator var1 = var0.iterator();

         while (var1.hasNext()) {
            Objects.requireNonNull((Task)var1.next(), "null tasks are not accepted");
         }

         zzw var2 = new zzw();
         zzaf var4 = new zzaf(var0.size(), var2);
         Iterator var3 = var0.iterator();

         while (var3.hasNext()) {
            zzb((Task)var3.next(), var4);
         }

         return var2;
      } else {
         return forResult(null);
      }
   }

   public static Task<Void> whenAll(Task<?>... var0) {
      return var0 != null && var0.length != 0 ? whenAll(Arrays.asList(var0)) : forResult(null);
   }

   public static Task<List<Task<?>>> whenAllComplete(Collection<? extends Task<?>> var0) {
      if (var0 != null && !var0.isEmpty()) {
         Task var1 = whenAll(var0);
         zzab var2 = new zzab(var0);
         return var1.continueWithTask(TaskExecutors.MAIN_THREAD, var2);
      } else {
         return forResult(Collections.emptyList());
      }
   }

   public static Task<List<Task<?>>> whenAllComplete(Task<?>... var0) {
      return var0 != null && var0.length != 0 ? whenAllComplete(Arrays.asList(var0)) : forResult(Collections.emptyList());
   }

   public static <TResult> Task<List<TResult>> whenAllSuccess(Collection<? extends Task> var0) {
      if (var0 != null && !var0.isEmpty()) {
         Task var1 = whenAll(var0);
         zzaa var2 = new zzaa(var0);
         return var1.continueWith(TaskExecutors.MAIN_THREAD, var2);
      } else {
         return forResult(Collections.emptyList());
      }
   }

   public static <TResult> Task<List<TResult>> whenAllSuccess(Task... var0) {
      return var0 != null && var0.length != 0 ? whenAllSuccess(Arrays.asList(var0)) : forResult(Collections.emptyList());
   }

   public static <T> Task<T> withTimeout(Task<T> var0, long var1, TimeUnit var3) {
      Preconditions.checkNotNull(var0, "Task must not be null");
      boolean var4;
      if (var1 > 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Timeout must be positive");
      Preconditions.checkNotNull(var3, "TimeUnit must not be null");
      zzb var6 = new zzb();
      TaskCompletionSource var5 = new TaskCompletionSource(var6);
      com.google.android.gms.internal.tasks.zza var7 = new com.google.android.gms.internal.tasks.zza(Looper.getMainLooper());
      var7.postDelayed(new zzy(var5), var3.toMillis(var1));
      var0.addOnCompleteListener(new zzx(var7, var5, var6));
      return var5.getTask();
   }

   private static <TResult> TResult zza(Task<TResult> var0) throws ExecutionException {
      if (var0.isSuccessful()) {
         return (TResult)var0.getResult();
      } else if (var0.isCanceled()) {
         throw new CancellationException("Task is already canceled");
      } else {
         throw new ExecutionException(var0.getException());
      }
   }

   private static <T> void zzb(Task<T> var0, zzae<? super T> var1) {
      var0.addOnSuccessListener(TaskExecutors.zza, var1);
      var0.addOnFailureListener(TaskExecutors.zza, var1);
      var0.addOnCanceledListener(TaskExecutors.zza, var1);
   }
}
