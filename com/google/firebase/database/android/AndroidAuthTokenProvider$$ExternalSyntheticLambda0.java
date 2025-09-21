package com.google.firebase.database.android;

import com.google.android.gms.tasks.OnFailureListener;
import com.google.firebase.database.core.TokenProvider;

// $VF: synthetic class
public final class AndroidAuthTokenProvider$$ExternalSyntheticLambda0 implements OnFailureListener {
   public final TokenProvider.GetTokenCompletionListener f$0;

   @Override
   public final void onFailure(Exception var1) {
      AndroidAuthTokenProvider.lambda$getToken$2(this.f$0, var1);
   }
}
