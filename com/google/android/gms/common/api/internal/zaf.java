package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zaf extends zad<Void> {
   public final zaci zab;

   public zaf(zaci var1, TaskCompletionSource<Void> var2) {
      super(3, var2);
      this.zab = var1;
   }

   @Override
   public final boolean zaa(zabq<?> var1) {
      return this.zab.zaa.zab();
   }

   @Override
   public final Feature[] zab(zabq<?> var1) {
      return this.zab.zaa.getRequiredFeatures();
   }

   @Override
   public final void zac(zabq<?> var1) throws RemoteException {
      this.zab.zaa.registerListener(var1.zaf(), this.zaa);
      ListenerHolder.ListenerKey var2 = this.zab.zaa.getListenerKey();
      if (var2 != null) {
         var1.zah().put(var2, this.zab);
      }
   }
}
