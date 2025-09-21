package com.google.android.gms.common.api.internal;

import android.content.Context;
import android.os.Looper;
import com.google.android.gms.common.api.Api;
import com.google.android.gms.common.api.GoogleApi;
import com.google.android.gms.common.api.Result;
import org.checkerframework.checker.initialization.qual.NotOnlyInitialized;

public final class zabv<O extends Api.ApiOptions> extends zaag {
   @NotOnlyInitialized
   private final GoogleApi<O> zaa;

   public zabv(GoogleApi<O> var1) {
      super("Method is not supported by connectionless client. APIs supporting connectionless client must not call this method.");
      this.zaa = var1;
   }

   @Override
   public final <A extends Api.AnyClient, R extends Result, T extends BaseImplementation.ApiMethodImpl<R, A>> T enqueue(T var1) {
      return this.zaa.doRead((T)var1);
   }

   @Override
   public final <A extends Api.AnyClient, T extends BaseImplementation.ApiMethodImpl<? extends Result, A>> T execute(T var1) {
      return this.zaa.doWrite((T)var1);
   }

   @Override
   public final Context getContext() {
      return this.zaa.getApplicationContext();
   }

   @Override
   public final Looper getLooper() {
      return this.zaa.getLooper();
   }

   @Override
   public final void zao(zada var1) {
   }

   @Override
   public final void zap(zada var1) {
   }
}
