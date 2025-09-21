package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;

final class zah<R extends Result> extends BasePendingResult<R> {
   public zah(GoogleApiClient var1) {
      super(var1);
   }

   @Override
   protected final R createFailedResult(Status var1) {
      throw new UnsupportedOperationException("Creating failed results is not supported");
   }
}
