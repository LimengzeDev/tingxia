package kotlinx.coroutines.internal

import kotlin.jvm.internal.InlineMarker

@JvmSynthetic
fun `SynchronizedObject$annotations`() {
}

public inline fun <T> synchronizedImpl(lock: Any, block: () -> T): T {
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

