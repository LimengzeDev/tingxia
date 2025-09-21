package com.google.android.gms.common.api.internal;

import android.os.Looper;
import com.google.android.gms.common.api.GoogleApiClient;
import com.google.android.gms.common.api.Status;

public class StatusPendingResult extends BasePendingResult<Status> {
   @Deprecated
   public StatusPendingResult(Looper var1) {
      super(var1);
   }

   public StatusPendingResult(GoogleApiClient var1) {
      super(var1);
   }
}
