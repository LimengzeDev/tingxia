package com.google.firebase.database.android;

import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import com.google.firebase.inject.Provider;
import java.util.concurrent.ExecutorService;

// $VF: synthetic class
public final class AndroidAppCheckTokenProvider$$ExternalSyntheticLambda4 implements Deferred.DeferredHandler {
   public final ExecutorService f$0;
   public final TokenProvider.TokenChangeListener f$1;

   @Override
   public final void handle(Provider var1) {
      AndroidAppCheckTokenProvider.lambda$addTokenChangeListener$5(this.f$0, this.f$1, var1);
   }
}
