package androidx.core.os;

import android.os.Handler;
import androidx.core.util.Preconditions;
import java.util.concurrent.Executor;
import java.util.concurrent.RejectedExecutionException;

public final class ExecutorCompat {
   private ExecutorCompat() {
   }

   public static Executor create(Handler var0) {
      return new ExecutorCompat.HandlerExecutor(var0);
   }

   private static class HandlerExecutor implements Executor {
      private final Handler mHandler;

      HandlerExecutor(Handler var1) {
         this.mHandler = Preconditions.checkNotNull(var1);
      }

      @Override
      public void execute(Runnable var1) {
         if (!this.mHandler.post(Preconditions.checkNotNull(var1))) {
            StringBuilder var2 = new StringBuilder();
            var2.append(this.mHandler);
            var2.append(" is shutting down");
            throw new RejectedExecutionException(var2.toString());
         }
      }
   }
}
