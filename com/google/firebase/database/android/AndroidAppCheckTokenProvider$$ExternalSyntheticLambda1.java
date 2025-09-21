package com.google.firebase.database.android;

import com.google.android.gms.tasks.OnSuccessListener;
import com.google.firebase.appcheck.AppCheckTokenResult;
import com.google.firebase.database.core.TokenProvider;

// $VF: synthetic class
public final class AndroidAppCheckTokenProvider$$ExternalSyntheticLambda1 implements OnSuccessListener {
   public final TokenProvider.GetTokenCompletionListener f$0;

   @Override
   public final void onSuccess(Object var1) {
      AndroidAppCheckTokenProvider.lambda$getToken$1(this.f$0, (AppCheckTokenResult)var1);
   }
}
