package com.google.firebase.database.connection;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.android.gms.tasks.Task;

// $VF: synthetic class
public final class PersistentConnectionImpl$$ExternalSyntheticLambda1 implements OnSuccessListener {
   public final PersistentConnectionImpl f$0;
   public final long f$1;
   public final Task f$2;
   public final Task f$3;

   @Override
   public final void onSuccess(Object var1) {
      this.f$0.lambda$tryScheduleReconnect$1$PersistentConnectionImpl(this.f$1, this.f$2, this.f$3, (Void)var1);
   }
}
