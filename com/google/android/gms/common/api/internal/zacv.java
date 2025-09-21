package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zacv extends TaskApiCall {
   final TaskApiCall.Builder zaa;

   zacv(TaskApiCall.Builder var1, Feature[] var2, boolean var3, int var4) {
      super(var2, var3, var4);
      this.zaa = var1;
   }

   @Override
   protected final void doExecute(Api.AnyClient var1, TaskCompletionSource var2) throws RemoteException {
      TaskApiCall.Builder.zaa(this.zaa).accept(var1, var2);
   }
}
