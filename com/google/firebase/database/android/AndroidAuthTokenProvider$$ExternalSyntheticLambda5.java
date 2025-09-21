package com.google.firebase.database.android;

import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.internal.InternalTokenResult;

// $VF: synthetic class
public final class AndroidAuthTokenProvider$$ExternalSyntheticLambda5 implements Runnable {
   public final TokenProvider.TokenChangeListener f$0;
   public final InternalTokenResult f$1;

   @Override
   public final void run() {
      AndroidAuthTokenProvider.lambda$addTokenChangeListener$3(this.f$0, this.f$1);
   }
}
