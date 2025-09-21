package com.google.firebase.database.android;

import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.database.core.TokenProvider;

// $VF: synthetic class
public final class AndroidAppCheckTokenProvider$$ExternalSyntheticLambda5 implements Runnable {
   public final TokenProvider.TokenChangeListener f$0;
   public final AppCheckTokenResult f$1;

   @Override
   public final void run() {
      AndroidAppCheckTokenProvider.lambda$addTokenChangeListener$3(this.f$0, this.f$1);
   }
}
