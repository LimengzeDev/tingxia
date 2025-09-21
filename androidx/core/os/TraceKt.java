package androidx.core.os

import kotlin.jvm.internal.InlineMarker

@Deprecated(message = "Use androidx.tracing.Trace instead", replaceWith = @ReplaceWith(expression = "trace(sectionName)", imports = ["androidx.tracing.trace"]))
public inline fun <T> trace(sectionName: String, block: () -> T): T {
   label13: {
      TraceCompat.beginSection(var0);

      try {
         var var4: Any = var1.invoke();
      } catch (java.lang.Throwable var2) {
         InlineMarker.finallyStart(1);
         TraceCompat.endSection();
         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      TraceCompat.endSection();
      InlineMarker.finallyEnd(1);
   }
}

