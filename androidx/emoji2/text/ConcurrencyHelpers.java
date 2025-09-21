package androidx.emoji2.text;

import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import java.util.Objects;
import java.util.concurrent.Executor;
import java.util.concurrent.LinkedBlockingDeque;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;

class ConcurrencyHelpers {
   private static final int FONT_LOAD_TIMEOUT_SECONDS = 15;

   private ConcurrencyHelpers() {
   }

   @Deprecated
   static Executor convertHandlerToExecutor(Handler var0) {
      Objects.requireNonNull(var0);
      return new ConcurrencyHelpers$$ExternalSyntheticLambda0(var0);
   }

   static ThreadPoolExecutor createBackgroundPriorityExecutor(String var0) {
      ConcurrencyHelpers$$ExternalSyntheticLambda1 var1 = new ConcurrencyHelpers$$ExternalSyntheticLambda1(var0);
      ThreadPoolExecutor var2 = new ThreadPoolExecutor(0, 1, 15L, TimeUnit.SECONDS, new LinkedBlockingDeque<>(), var1);
      var2.allowCoreThreadTimeOut(true);
      return var2;
   }

   static Handler mainHandlerAsync() {
      return VERSION.SDK_INT >= 28 ? ConcurrencyHelpers.Handler28Impl.createAsync(Looper.getMainLooper()) : new Handler(Looper.getMainLooper());
   }

   static class Handler28Impl {
      private Handler28Impl() {
      }

      public static Handler createAsync(Looper var0) {
         return Handler.createAsync(var0);
      }
   }
}
