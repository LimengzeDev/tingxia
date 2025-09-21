package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zack extends RegisterListenerMethod {
   final RegistrationMethods.Builder zaa;

   zack(RegistrationMethods.Builder var1, ListenerHolder var2, Feature[] var3, boolean var4, int var5) {
      super(var2, var3, var4, var5);
      this.zaa = var1;
   }

   @Override
   protected final void registerListener(Api.AnyClient var1, TaskCompletionSource<Void> var2) throws RemoteException {
      RegistrationMethods.Builder.zaa(this.zaa).accept(var1, var2);
   }
}
