package com.google.android.gms.common.api.internal;

import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;

final class zaac implements OnCompleteListener {
   final TaskCompletionSource zaa;
   final zaad zab;

   zaac(zaad var1, TaskCompletionSource var2) {
      this.zab = var1;
      this.zaa = var2;
   }

   @Override
   public final void onComplete(Task var1) {
      zaad.zab(this.zab).remove(this.zaa);
   }
}
