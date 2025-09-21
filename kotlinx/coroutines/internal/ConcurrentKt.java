package kotlinx.coroutines.internal

import java.lang.reflect.Method
import java.util.Collections
import java.util.IdentityHashMap
import java.util.concurrent.Executor
import java.util.concurrent.ScheduledThreadPoolExecutor
import java.util.concurrent.locks.Lock
import java.util.concurrent.locks.ReentrantLock
import kotlin.jvm.internal.InlineMarker

private final val REMOVE_FUTURE_ON_CANCEL: Method?

@JvmSynthetic
fun `ReentrantLock$annotations`() {
}

internal inline fun <E> identitySet(expectedSize: Int): MutableSet<E> {
   return Collections.newSetFromMap(new IdentityHashMap(var0));
}

internal fun removeFutureOnCancel(executor: Executor): Boolean {
   label38: {
      try {
         if (var0 is ScheduledThreadPoolExecutor) {
            var0 = var0;
            break label38;
         }
      } catch (java.lang.Throwable var4) {
         return false;
      }

      var0 = null;
   }

   if (var0 == null) {
      return false;
   } else {
      var var1: Method;
      try {
         var1 = REMOVE_FUTURE_ON_CANCEL;
      } catch (java.lang.Throwable var3) {
         return false;
      }

      if (var1 == null) {
         return false;
      } else {
         try {
            var1.invoke(var0, true);
            return true;
         } catch (java.lang.Throwable var2) {
            return false;
         }
      }
   }
}

internal inline fun <T> ReentrantLock.withLock(action: () -> T): T {
   label13: {
      var var4: Lock = var0;
      var0.lock();

      try {
         var var5: Any = var1.invoke();
      } catch (java.lang.Throwable var2) {
         InlineMarker.finallyStart(1);
         var4.unlock();
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      var4.unlock();
      InlineMarker.finallyEnd(1);
   }
}

