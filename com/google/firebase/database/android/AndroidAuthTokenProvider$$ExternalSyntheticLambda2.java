package com.google.firebase.database.android;

import com.google.firebase.auth.internal.IdTokenListener;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.internal.InternalTokenResult;
import java.util.concurrent.ExecutorService;

// $VF: synthetic class
public final class AndroidAuthTokenProvider$$ExternalSyntheticLambda2 implements IdTokenListener {
   public final ExecutorService f$0;
   public final TokenProvider.TokenChangeListener f$1;

   @Override
   public final void onIdTokenChanged(InternalTokenResult var1) {
      AndroidAuthTokenProvider.lambda$addTokenChangeListener$4(this.f$0, this.f$1, var1);
   }
}
