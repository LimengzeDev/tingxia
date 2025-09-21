package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.OptionalPendingResult;
import com.google.android.gms.common.api.PendingResult;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.ResultCallback;
import com.google.android.gms.common.api.ResultTransform;
import com.google.android.gms.common.api.TransformedResult;
import java.util.concurrent.TimeUnit;

public final class OptionalPendingResultImpl<R extends Result> extends OptionalPendingResult<R> {
   private final BasePendingResult<R> zaa;

   public OptionalPendingResultImpl(PendingResult<R> var1) {
      this.zaa = (BasePendingResult<R>)var1;
   }

   @Override
   public final void addStatusListener(PendingResult.StatusListener var1) {
      this.zaa.addStatusListener(var1);
   }

   @Override
   public final R await() {
      return this.zaa.await();
   }

   @Override
   public final R await(long var1, TimeUnit var3) {
      return this.zaa.await(var1, var3);
   }

   @Override
   public final void cancel() {
      this.zaa.cancel();
   }

   @Override
   public final R get() {
      if (this.zaa.isReady()) {
         TimeUnit var1 = TimeUnit.MILLISECONDS;
         return this.zaa.await(0L, var1);
      } else {
         throw new IllegalStateException("Result is not available. Check that isDone() returns true before calling get().");
      }
   }

   @Override
   public final boolean isCanceled() {
      return this.zaa.isCanceled();
   }

   @Override
   public final boolean isDone() {
      return this.zaa.isReady();
   }

   @Override
   public final void setResultCallback(ResultCallback<? super R> var1) {
      this.zaa.setResultCallback(var1);
   }

   @Override
   public final void setResultCallback(ResultCallback<? super R> var1, long var2, TimeUnit var4) {
      this.zaa.setResultCallback(var1, var2, var4);
   }

   @Override
   public final <S extends Result> TransformedResult<S> then(ResultTransform<? super R, ? extends S> var1) {
      return this.zaa.then(var1);
   }
}
