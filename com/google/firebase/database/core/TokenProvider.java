package com.google.firebase.database.core;

import java.util.concurrent.ExecutorService;

public interface TokenProvider {
   void addTokenChangeListener(ExecutorService var1, TokenProvider.TokenChangeListener var2);

   void getToken(boolean var1, TokenProvider.GetTokenCompletionListener var2);

   void removeTokenChangeListener(TokenProvider.TokenChangeListener var1);

   public interface GetTokenCompletionListener {
      void onError(String var1);

      void onSuccess(String var1);
   }

   public interface TokenChangeListener {
      void onTokenChange();

      void onTokenChange(String var1);
   }
}
