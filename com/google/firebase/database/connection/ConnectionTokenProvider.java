package com.google.firebase.database.connection;

public interface ConnectionTokenProvider {
   void getToken(boolean var1, ConnectionTokenProvider.GetTokenCallback var2);

   public interface GetTokenCallback {
      void onError(String var1);

      void onSuccess(String var1);
   }
}
