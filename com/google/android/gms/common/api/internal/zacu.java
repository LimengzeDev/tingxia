package com.google.android.gms.common.api.internal;

import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.util.BiConsumer;
import com.google.android.gms.tasks.TaskCompletionSource;

// $VF: synthetic class
public final class zacu implements RemoteCall {
   public final BiConsumer zaa;

   @Override
   public final void accept(Object var1, Object var2) {
      this.zaa.accept((Api.AnyClient)var1, (TaskCompletionSource)var2);
   }
}
