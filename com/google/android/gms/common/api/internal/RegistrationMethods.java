package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.tasks.TaskCompletionSource;

public class RegistrationMethods<A extends Api.AnyClient, L> {
   public final RegisterListenerMethod<A, L> register;
   public final UnregisterListenerMethod<A, L> zaa;
   public final Runnable zab;

   public static <A extends Api.AnyClient, L> RegistrationMethods.Builder<A, L> builder() {
      return new RegistrationMethods.Builder<>(null);
   }

   public static class Builder<A extends Api.AnyClient, L> {
      private RemoteCall<A, TaskCompletionSource<Void>> zaa;
      private RemoteCall<A, TaskCompletionSource<Boolean>> zab;
      private Runnable zac = zacj.zaa;
      private ListenerHolder<L> zad;
      private Feature[] zae;
      private boolean zaf = true;
      private int zag;

      private Builder() {
      }

      public RegistrationMethods<A, L> build() {
         RemoteCall var3 = this.zaa;
         boolean var2 = true;
         boolean var1;
         if (var3 != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1, "Must set register function");
         if (this.zab != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1, "Must set unregister function");
         if (this.zad != null) {
            var1 = var2;
         } else {
            var1 = false;
         }

         Preconditions.checkArgument(var1, "Must set holder");
         ListenerHolder.ListenerKey var6 = Preconditions.checkNotNull(this.zad.getListenerKey(), "Key must not be null");
         return new RegistrationMethods<>(new zack(this, this.zad, this.zae, this.zaf, this.zag), new zacl(this, var6), this.zac, null);
      }

      public RegistrationMethods.Builder<A, L> onConnectionSuspended(Runnable var1) {
         this.zac = var1;
         return this;
      }

      public RegistrationMethods.Builder<A, L> register(RemoteCall<A, TaskCompletionSource<Void>> var1) {
         this.zaa = var1;
         return this;
      }

      public RegistrationMethods.Builder<A, L> setAutoResolveMissingFeatures(boolean var1) {
         this.zaf = var1;
         return this;
      }

      public RegistrationMethods.Builder<A, L> setFeatures(Feature... var1) {
         this.zae = var1;
         return this;
      }

      public RegistrationMethods.Builder<A, L> setMethodKey(int var1) {
         this.zag = var1;
         return this;
      }

      public RegistrationMethods.Builder<A, L> unregister(RemoteCall<A, TaskCompletionSource<Boolean>> var1) {
         this.zab = var1;
         return this;
      }

      public RegistrationMethods.Builder<A, L> withHolder(ListenerHolder<L> var1) {
         this.zad = var1;
         return this;
      }
   }
}
