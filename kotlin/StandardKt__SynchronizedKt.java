package kotlin

import kotlin.contracts.InvocationKind
import kotlin.jvm.internal.InlineMarker

// $VF: Class flags could not be determined
internal class StandardKt__SynchronizedKt : StandardKt__StandardKt {
   open fun StandardKt__SynchronizedKt() {
   }

   @JvmStatic
   public inline fun <R> synchronized(lock: Any, block: () -> R): R {
      contract {
         callsInPlace(block, InvocationKind.EXACTLY_ONCE)
      }

      label13: {
         synchronized (var0){} // $VF: monitorenter 

         try {
            var var4: Any = var1.invoke();
         } catch (java.lang.Throwable var2) {
            InlineMarker.finallyStart(1);
            // $VF: monitorexit
            InlineMarker.finallyEnd(1);
         }

         InlineMarker.finallyStart(1);
         // $VF: monitorexit
         InlineMarker.finallyEnd(1);
      }
   }
}
