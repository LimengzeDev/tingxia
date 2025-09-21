package kotlin.jdk7

import kotlin.contracts.InvocationKind
import kotlin.jvm.internal.InlineMarker

internal fun AutoCloseable?.closeFinally(cause: Throwable?) {
   if (var0 != null) {
      if (var1 == null) {
         var0.close();
      } else {
         try {
            var0.close();
         } catch (java.lang.Throwable var2) {
            ExceptionsKt.addSuppressed(var1, var2);
            return;
         }
      }
   }
}

public inline fun <T : AutoCloseable?, R> T.use(block: (T) -> R): R {
   contract {
      callsInPlace(block, InvocationKind.EXACTLY_ONCE)
   }

   label18: {
      try {
         var9 = var1.invoke(var0);
      } catch (java.lang.Throwable var4) {
         var var2: java.lang.Throwable = var4;

         try {
            throw var2;
         } catch (java.lang.Throwable var3) {
            InlineMarker.finallyStart(1);
            closeFinally(var0, var4);
            InlineMarker.finallyEnd(1);
         }
      }

      InlineMarker.finallyStart(1);
      closeFinally(var0, null);
      InlineMarker.finallyEnd(1);
      return (R)var9;
   }
}

