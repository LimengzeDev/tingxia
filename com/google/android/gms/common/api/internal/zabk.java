package com.google.android.gms.common.api.internal;

import android.os.Handler;
import java.util.concurrent.Executor;

// $VF: synthetic class
public final class zabk implements Executor {
   public final Handler zaa;

   @Override
   public final void execute(Runnable var1) {
      this.zaa.post(var1);
   }
}
