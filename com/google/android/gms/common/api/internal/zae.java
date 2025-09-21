package com.google.android.gms.common.api.internal;

import android.os.DeadObjectException;
import android.util.Log;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.Result;
import com.google.android.gms.common.api.Status;
import com.google.android.gms.common.internal.Preconditions;

public final class zae<A extends BaseImplementation.ApiMethodImpl<? extends Result, Api.AnyClient>> extends zai {
   protected final A zaa;

   public zae(int var1, A var2) {
      super(var1);
      this.zaa = Preconditions.checkNotNull((A)var2, "Null methods are not runnable.");
   }

   @Override
   public final void zad(Status var1) {
      try {
         this.zaa.setFailedResult(var1);
      } catch (IllegalStateException var2) {
         Log.w("ApiCallRunner", "Exception reporting failure", var2);
      }
   }

   @Override
   public final void zae(Exception var1) {
      String var2 = var1.getClass().getSimpleName();
      String var3 = var1.getLocalizedMessage();
      StringBuilder var5 = new StringBuilder(String.valueOf(var2).length() + 2 + String.valueOf(var3).length());
      var5.append(var2);
      var5.append(": ");
      var5.append(var3);
      Status var6 = new Status(10, var5.toString());

      try {
         this.zaa.setFailedResult(var6);
      } catch (IllegalStateException var4) {
         Log.w("ApiCallRunner", "Exception reporting failure", var4);
      }
   }

   @Override
   public final void zaf(zabq<?> var1) throws DeadObjectException {
      try {
         this.zaa.run(var1.zaf());
      } catch (RuntimeException var2) {
         this.zae(var2);
      }
   }

   @Override
   public final void zag(zaad var1, boolean var2) {
      var1.zac(this.zaa, var2);
   }
}
