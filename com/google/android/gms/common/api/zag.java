package com.google.android.gms.common.api;

import com.google.android.gms.common.api.internal.BasePendingResult;

final class zag<R extends Result> extends BasePendingResult<R> {
   private final R zae;

   public zag(GoogleApiClient var1, R var2) {
      super(var1);
      this.zae = (R)var2;
   }

   @Override
   protected final R createFailedResult(Status var1) {
      return this.zae;
   }
}
