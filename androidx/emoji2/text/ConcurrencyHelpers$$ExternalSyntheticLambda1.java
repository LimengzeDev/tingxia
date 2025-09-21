package androidx.emoji2.text;

import java.util.concurrent.ThreadFactory;

// $VF: synthetic class
public final class ConcurrencyHelpers$$ExternalSyntheticLambda1 implements ThreadFactory {
   public final String f$0;

   @Override
   public final Thread newThread(Runnable var1) {
      return ConcurrencyHelpers.lambda$createBackgroundPriorityExecutor$0(this.f$0, var1);
   }
}
