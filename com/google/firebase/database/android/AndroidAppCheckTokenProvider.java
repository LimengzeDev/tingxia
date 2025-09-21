package com.google.firebase.database.android;

import com.google.firebase.appcheck.interop.InternalAppCheckTokenProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

public class AndroidAppCheckTokenProvider implements TokenProvider {
   private final Deferred<InternalAppCheckTokenProvider> deferredAppCheckProvider;
   private final AtomicReference<InternalAppCheckTokenProvider> internalAppCheck;

   public AndroidAppCheckTokenProvider(Deferred<InternalAppCheckTokenProvider> var1) {
      this.deferredAppCheckProvider = var1;
      this.internalAppCheck = new AtomicReference<>();
      var1.whenAvailable(new AndroidAppCheckTokenProvider$$ExternalSyntheticLambda3(this));
   }

   @Override
   public void addTokenChangeListener(ExecutorService var1, TokenProvider.TokenChangeListener var2) {
      this.deferredAppCheckProvider.whenAvailable(new AndroidAppCheckTokenProvider$$ExternalSyntheticLambda4(var1, var2));
   }

   @Override
   public void getToken(boolean var1, TokenProvider.GetTokenCompletionListener var2) {
      InternalAppCheckTokenProvider var3 = this.internalAppCheck.get();
      if (var3 != null) {
         var3.getToken(var1)
            .addOnSuccessListener(new AndroidAppCheckTokenProvider$$ExternalSyntheticLambda1(var2))
            .addOnFailureListener(new AndroidAppCheckTokenProvider$$ExternalSyntheticLambda0(var2));
      } else {
         var2.onSuccess(null);
      }
   }

   @Override
   public void removeTokenChangeListener(TokenProvider.TokenChangeListener var1) {
   }
}
