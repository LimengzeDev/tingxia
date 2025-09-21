package com.google.firebase.database.core;

import com.google.firebase.database.connection.ConnectionTokenProvider;
import java.util.concurrent.ScheduledExecutorService;

// $VF: synthetic class
public final class Context$$ExternalSyntheticLambda0 implements ConnectionTokenProvider {
   public final TokenProvider f$0;
   public final ScheduledExecutorService f$1;

   @Override
   public final void getToken(boolean var1, ConnectionTokenProvider.GetTokenCallback var2) {
      Context.lambda$wrapTokenProvider$0(this.f$0, this.f$1, var1, var2);
   }
}
