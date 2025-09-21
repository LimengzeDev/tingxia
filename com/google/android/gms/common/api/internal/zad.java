package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.api.ApiException;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

abstract class zad<T> extends zac {
   protected final TaskCompletionSource<T> zaa;

   public zad(int var1, TaskCompletionSource<T> var2) {
      super(var1);
      this.zaa = var2;
   }

   protected abstract void zac(zabq<?> var1) throws RemoteException;

   @Override
   public final void zad(Status var1) {
      this.zaa.trySetException(new ApiException(var1));
   }

   @Override
   public final void zae(Exception var1) {
      this.zaa.trySetException(var1);
   }

   @Override
   public final void zaf(zabq<?> var1) throws DeadObjectException {
      try {
         this.zac(var1);
      } catch (DeadObjectException var2) {
         this.zad(zai.zah(var2));
         throw var2;
      } catch (RemoteException var3) {
         this.zad(zai.zah(var3));
      } catch (RuntimeException var4) {
         this.zaa.trySetException(var4);
      }
   }

   @Override
   public void zag(zaad var1, boolean var2) {
   }
}
