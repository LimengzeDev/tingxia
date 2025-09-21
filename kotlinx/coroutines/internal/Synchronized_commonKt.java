package kotlinx.coroutines.internal

import kotlin.contracts.InvocationKind
import kotlin.jvm.internal.InlineMarker

public inline fun <T> synchronized(lock: Any, block: () -> T): T {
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

