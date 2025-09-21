package com.google.android.gms.common.api.internal;

import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zah extends zad<Boolean> {
   public final ListenerHolder.ListenerKey<?> zab;

   public zah(ListenerHolder.ListenerKey<?> var1, TaskCompletionSource<Boolean> var2) {
      super(4, var2);
      this.zab = var1;
   }

   @Override
   public final boolean zaa(zabq<?> var1) {
      zaci var2 = var1.zah().get(this.zab);
      return var2 != null && var2.zaa.zab();
   }

   @Override
   public final Feature[] zab(zabq<?> var1) {
      zaci var2 = var1.zah().get(this.zab);
      return var2 == null ? null : var2.zaa.getRequiredFeatures();
   }

   @Override
   public final void zac(zabq<?> var1) throws RemoteException {
      zaci var2 = var1.zah().remove(this.zab);
      if (var2 != null) {
         var2.zab.unregisterListener(var1.zaf(), this.zaa);
         var2.zaa.clearListener();
      } else {
         this.zaa.trySetResult(false);
      }
   }
}
