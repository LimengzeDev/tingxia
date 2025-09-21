package com.google.android.gms.common;

import com.google.android.gms.tasks.SuccessContinuation;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.Tasks;

// $VF: synthetic class
public final class zaa implements SuccessContinuation {
   public static final zaa zaa = new zaa();

   @Override
   public final Task then(Object var1) {
      var1 = var1;
      int var2 = GoogleApiAvailability.GOOGLE_PLAY_SERVICES_VERSION_CODE;
      return Tasks.forResult(null);
   }
}
