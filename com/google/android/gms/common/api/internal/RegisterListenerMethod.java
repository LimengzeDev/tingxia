package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

public abstract class RegisterListenerMethod<A extends Api.AnyClient, L> {
   private final ListenerHolder<L> zaa;
   private final Feature[] zab;
   private final boolean zac;
   private final int zad;

   protected RegisterListenerMethod(ListenerHolder<L> var1) {
      this(var1, null, false, 0);
   }

   protected RegisterListenerMethod(ListenerHolder<L> var1, Feature[] var2, boolean var3) {
      this(var1, var2, var3, 0);
   }

   protected RegisterListenerMethod(ListenerHolder<L> var1, Feature[] var2, boolean var3, int var4) {
      this.zaa = var1;
      this.zab = var2;
      this.zac = var3;
      this.zad = var4;
   }

   public void clearListener() {
      this.zaa.clear();
   }

   public ListenerHolder.ListenerKey<L> getListenerKey() {
      return this.zaa.getListenerKey();
   }

   public Feature[] getRequiredFeatures() {
      return this.zab;
   }

   protected abstract void registerListener(A var1, TaskCompletionSource<Void> var2) throws RemoteException;

   public final int zaa() {
      return this.zad;
   }

   public final boolean zab() {
      return this.zac;
   }
}
