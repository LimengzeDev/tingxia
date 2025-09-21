package kotlinx.coroutines

import java.util.concurrent.Executors
import java.util.concurrent.atomic.AtomicInteger

@JvmSynthetic
// $VF: Class flags could not be determined
internal class ThreadPoolDispatcherKt__ThreadPoolDispatcherKt {
   @JvmStatic
   public fun newFixedThreadPoolContext(nThreads: Int, name: String): ExecutorCoroutineDispatcher {
      var var2: Boolean = true;
      if (var0 < 1) {
         var2 = false;
      }

      if (var2) {
         return ExecutorsKt.from(
            Executors.newScheduledThreadPool(
               var0, new ThreadPoolDispatcherKt__ThreadPoolDispatcherKt$$ExternalSyntheticLambda0(var0, var1, new AtomicInteger())
            )
         );
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Expected at least one thread, but ");
         var3.append(var0);
         var3.append(" specified");
         throw new IllegalArgumentException(var3.toString().toString());
      }
   }

   @JvmStatic
   fun `newFixedThreadPoolContext$lambda$1$ThreadPoolDispatcherKt__ThreadPoolDispatcherKt`(
      var0: Int, var1: java.lang.String, var2: AtomicInteger, var3: Runnable
   ): Thread {
      if (var0 != 1) {
         var var4: StringBuilder = new StringBuilder();
         var4.append(var1);
         var4.append('-');
         var4.append(var2.incrementAndGet());
         var1 = var4.toString();
      }

      var var5: Thread = new Thread(var3, var1);
      var5.setDaemon(true);
      return var5;
   }
}
