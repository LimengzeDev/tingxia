package com.google.firebase.database.android;

import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.appcheck.interop.AppCheckTokenListener;
import com.google.firebase.database.core.TokenProvider;
import java.util.concurrent.ExecutorService;

// $VF: synthetic class
public final class AndroidAppCheckTokenProvider$$ExternalSyntheticLambda2 implements AppCheckTokenListener {
   public final ExecutorService f$0;
   public final TokenProvider.TokenChangeListener f$1;

   @Override
   public final void onAppCheckTokenChanged(AppCheckTokenResult var1) {
      AndroidAppCheckTokenProvider.lambda$addTokenChangeListener$4(this.f$0, this.f$1, var1);
   }
}
