package kotlinx.coroutines

import java.util.concurrent.CancellationException
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater
import kotlin.coroutines.Continuation
import kotlinx.atomicfu.AtomicBoolean

internal class CancelledContinuation(continuation: Continuation<*>, cause: Throwable?, handled: Boolean) : CompletedExceptionally {
   @JvmStatic
   private AtomicIntegerFieldUpdater _resumed$FU = AtomicIntegerFieldUpdater.newUpdater(CancelledContinuation.class, "_resumed");
   @Volatile
   @Volatile
   private int _resumed;

   private final val _resumed: AtomicBoolean

   init {
      var var4: java.lang.Throwable = var2;
      if (var2 == null) {
         var var5: StringBuilder = new StringBuilder();
         var5.append("Continuation ");
         var5.append(var1);
         var5.append(" was cancelled normally");
         var4 = new CancellationException(var5.toString());
      }

      super(var4, var3);
      this._resumed = 0;
   }

   public fun makeResumed(): Boolean {
      return _resumed$FU.compareAndSet(this, 0, 1);
   }
}
