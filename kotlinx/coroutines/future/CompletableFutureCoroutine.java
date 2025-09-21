package kotlinx.coroutines.future

import java.util.concurrent.CompletableFuture
import java.util.function.BiFunction
import kotlin.coroutines.CoroutineContext
import kotlinx.coroutines.AbstractCoroutine
import kotlinx.coroutines.Job

private class CompletableFutureCoroutine<T>(context: CoroutineContext, future: CompletableFuture<Any>) : AbstractCoroutine(var1, true, true),
   BiFunction<T, java.lang.Throwable, Unit> {
   private final val future: CompletableFuture<Any>

   init {
      this.future = var2;
   }

   public open fun apply(value: Any?, exception: Throwable?) {
      Job.DefaultImpls.cancel$default(this, null, 1, null);
   }

   protected override fun onCancelled(cause: Throwable, handled: Boolean) {
      this.future.completeExceptionally(var1);
   }

   protected override fun onCompleted(value: Any) {
      this.future.complete((T)var1);
   }
}
