package com.google.firebase.database.connection;

import com.google.android.gms.tasks.TaskCompletionSource;
import java.util.Map;

// $VF: synthetic class
public final class PersistentConnectionImpl$$ExternalSyntheticLambda2 implements PersistentConnectionImpl.ConnectionRequestCallback {
   public final PersistentConnectionImpl f$0;
   public final PersistentConnectionImpl.QuerySpec f$1;
   public final TaskCompletionSource f$2;

   @Override
   public final void onResponse(Map var1) {
      this.f$0.lambda$get$0$PersistentConnectionImpl(this.f$1, this.f$2, var1);
   }
}
