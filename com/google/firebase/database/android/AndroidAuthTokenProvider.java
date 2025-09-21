package com.google.firebase.database.android;

import com.google.firebase.FirebaseApiNotAvailableException;
import com.google.firebase.auth.internal.InternalAuthProvider;
import com.google.firebase.database.core.TokenProvider;
import com.google.firebase.inject.Deferred;
import com.google.firebase.internal.api.FirebaseNoSignedInUserException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.atomic.AtomicReference;

public class AndroidAuthTokenProvider implements TokenProvider {
   private final Deferred<InternalAuthProvider> deferredAuthProvider;
   private final AtomicReference<InternalAuthProvider> internalAuth;

   public AndroidAuthTokenProvider(Deferred<InternalAuthProvider> var1) {
      this.deferredAuthProvider = var1;
      this.internalAuth = new AtomicReference<>();
      var1.whenAvailable(new AndroidAuthTokenProvider$$ExternalSyntheticLambda3(this));
   }

   private static boolean isUnauthenticatedUsage(Exception var0) {
      boolean var1;
      if (!(var0 instanceof FirebaseApiNotAvailableException) && !(var0 instanceof FirebaseNoSignedInUserException)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public void addTokenChangeListener(ExecutorService var1, TokenProvider.TokenChangeListener var2) {
      this.deferredAuthProvider.whenAvailable(new AndroidAuthTokenProvider$$ExternalSyntheticLambda4(var1, var2));
   }

   @Override
   public void getToken(boolean var1, TokenProvider.GetTokenCompletionListener var2) {
      InternalAuthProvider var3 = this.internalAuth.get();
      if (var3 != null) {
         var3.getAccessToken(var1)
            .addOnSuccessListener(new AndroidAuthTokenProvider$$ExternalSyntheticLambda1(var2))
            .addOnFailureListener(new AndroidAuthTokenProvider$$ExternalSyntheticLambda0(var2));
      } else {
         var2.onSuccess(null);
      }
   }

   @Override
   public void removeTokenChangeListener(TokenProvider.TokenChangeListener var1) {
   }
}
