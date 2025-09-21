package okio

import kotlin.jvm.internal.InlineMarker

internal fun String.asUtf8ToByteArray(): ByteArray {
   var var1: ByteArray = var0.getBytes(Charsets.UTF_8);
   return var1;
}

internal inline fun <R> synchronized(lock: Any, block: () -> R): R {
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

internal fun ByteArray.toUtf8String(): String {
   return new java.lang.String(var0, Charsets.UTF_8);
}

