package com.google.android.gms.common.api;

import android.os.Looper;
import com.google.android.gms.common.api.internal.BasePendingResult;

final class zaf<R extends Result> extends BasePendingResult<R> {
   private final R zae;

   public zaf(R var1) {
      super(Looper.getMainLooper());
      this.zae = (R)var1;
   }

   @Override
   protected final R createFailedResult(Status var1) {
      if (var1.getStatusCode() == this.zae.getStatus().getStatusCode()) {
         return this.zae;
      } else {
         throw new UnsupportedOperationException("Creating failed results is not supported");
      }
   }
}
