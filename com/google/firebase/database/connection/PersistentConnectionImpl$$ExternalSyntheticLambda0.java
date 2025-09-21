package com.google.firebase.database.connection;

import com.google.android.gms.tasks.OnFailureListener;

// $VF: synthetic class
public final class PersistentConnectionImpl$$ExternalSyntheticLambda0 implements OnFailureListener {
   public final PersistentConnectionImpl f$0;
   public final long f$1;

   @Override
   public final void onFailure(Exception var1) {
      this.f$0.lambda$tryScheduleReconnect$2$PersistentConnectionImpl(this.f$1, var1);
   }
}
