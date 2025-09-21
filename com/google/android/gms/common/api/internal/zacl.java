package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zacl extends UnregisterListenerMethod {
   final RegistrationMethods.Builder zaa;

   zacl(RegistrationMethods.Builder var1, ListenerHolder.ListenerKey var2) {
      super(var2);
      this.zaa = var1;
   }

   @Override
   protected final void unregisterListener(Api.AnyClient var1, TaskCompletionSource<Boolean> var2) throws RemoteException {
      RegistrationMethods.Builder.zab(this.zaa).accept(var1, var2);
   }
}
