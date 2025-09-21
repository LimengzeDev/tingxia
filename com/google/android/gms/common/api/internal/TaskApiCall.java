package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class TaskApiCall<A extends Api.AnyClient, ResultT> {
   private final Feature[] zaa;
   private final boolean zab;
   private final int zac;

   @Deprecated
   public TaskApiCall() {
      this.zaa = null;
      this.zab = false;
      this.zac = 0;
   }

   protected TaskApiCall(Feature[] var1, boolean var2, int var3) {
      this.zaa = var1;
      boolean var5 = false;
      boolean var4 = var5;
      if (var1 != null) {
         var4 = var5;
         if (var2) {
            var4 = true;
         }
      }

      this.zab = var4;
      this.zac = var3;
   }

   public static <A extends Api.AnyClient, ResultT> TaskApiCall.Builder<A, ResultT> builder() {
      return new TaskApiCall.Builder<>(null);
   }

   protected abstract void doExecute(A var1, TaskCompletionSource<ResultT> var2) throws RemoteException;

   public boolean shouldAutoResolveMissingFeatures() {
      return this.zab;
   }

   public final int zaa() {
      return this.zac;
   }

   public final Feature[] zab() {
      return this.zaa;
   }

   public static class Builder<A extends Api.AnyClient, ResultT> {
      private RemoteCall<A, TaskCompletionSource<ResultT>> zaa;
      private boolean zab = true;
      private Feature[] zac;
      private int zad = 0;

      private Builder() {
      }

      public TaskApiCall<A, ResultT> build() {
         boolean var1;
         if (this.zaa != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1, "execute parameter required");
         return new zacv(this, this.zac, this.zab, this.zad);
      }

      @Deprecated
      public TaskApiCall.Builder<A, ResultT> execute(BiConsumer<A, TaskCompletionSource<ResultT>> var1) {
         this.zaa = new zacu(var1);
         return this;
      }

      public TaskApiCall.Builder<A, ResultT> run(RemoteCall<A, TaskCompletionSource<ResultT>> var1) {
         this.zaa = var1;
         return this;
      }

      public TaskApiCall.Builder<A, ResultT> setAutoResolveMissingFeatures(boolean var1) {
         this.zab = var1;
         return this;
      }

      public TaskApiCall.Builder<A, ResultT> setFeatures(Feature... var1) {
         this.zac = var1;
         return this;
      }

      public TaskApiCall.Builder<A, ResultT> setMethodKey(int var1) {
         this.zad = var1;
         return this;
      }
   }
}
