package androidx.emoji2.text;

import android.os.Handler;
import java.util.concurrent.Executor;

// $VF: synthetic class
public final class ConcurrencyHelpers$$ExternalSyntheticLambda0 implements Executor {
   public final Handler f$0;

   @Override
   public final void execute(Runnable var1) {
      this.f$0.post(var1);
   }
}
