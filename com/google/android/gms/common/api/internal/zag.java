package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.os.RemoteException;
import com.google.android.gms.common.Feature;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.tasks.TaskCompletionSource;

public final class zag<ResultT> extends zac {
   private final TaskApiCall<Api.AnyClient, ResultT> zaa;
   private final TaskCompletionSource<ResultT> zab;
   private final StatusExceptionMapper zad;

   public zag(int var1, TaskApiCall<Api.AnyClient, ResultT> var2, TaskCompletionSource<ResultT> var3, StatusExceptionMapper var4) {
      super(var1);
      this.zab = var3;
      this.zaa = var2;
      this.zad = var4;
      if (var1 == 2 && var2.shouldAutoResolveMissingFeatures()) {
         throw new IllegalArgumentException("Best-effort write calls cannot pass methods that should auto-resolve missing features.");
      }
   }

   @Override
   public final boolean zaa(zabq<?> var1) {
      return this.zaa.shouldAutoResolveMissingFeatures();
   }

   @Override
   public final Feature[] zab(zabq<?> var1) {
      return this.zaa.zab();
   }

   @Override
   public final void zad(Status var1) {
      this.zab.trySetException(this.zad.getException(var1));
   }

   @Override
   public final void zae(Exception var1) {
      this.zab.trySetException(var1);
   }

   @Override
   public final void zaf(zabq<?> var1) throws DeadObjectException {
      try {
         this.zaa.doExecute(var1.zaf(), this.zab);
      } catch (DeadObjectException var2) {
         throw var2;
      } catch (RemoteException var3) {
         this.zad(zai.zah(var3));
      } catch (RuntimeException var4) {
         this.zab.trySetException(var4);
      }
   }

   @Override
   public final void zag(zaad var1, boolean var2) {
      var1.zad(this.zab, var2);
   }
}
