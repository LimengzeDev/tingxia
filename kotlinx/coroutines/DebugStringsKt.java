package kotlinx.coroutines

import kotlin.coroutines.Continuation
import kotlinx.coroutines.internal.DispatchedContinuation

internal final val classSimpleName: String
   internal final get() {
      return var0.getClass().getSimpleName();
   }

internal final val hexAddress: String
   internal final get() {
      return Integer.toHexString(System.identityHashCode(var0));
   }

internal fun Continuation<*>.toDebugString(): String {
   var var5: java.lang.String;
   if (var0 is DispatchedContinuation) {
      var5 = var0.toString();
   } else {
      var var6: StringBuilder;
      label19:
      try {
         var6 = Result.Companion;
         var6 = new StringBuilder();
         var6.append(var0);
         var6.append('@');
         var6.append(getHexAddress(var0));
         var6 = (StringBuilder)Result.constructor-impl(var6.toString());
      } catch (java.lang.Throwable var3) {
         var var1: Result.Companion = Result.Companion;
         var6 = (StringBuilder)Result.constructor-impl(ResultKt.createFailure(var3));
         break label19;
      }

      if (Result.exceptionOrNull-impl(var6) != null) {
         var6 = new StringBuilder();
         var6.append(var0.getClass().getName());
         var6.append('@');
         var6.append(getHexAddress(var0));
         var6 = var6.toString();
      }

      var5 = var6 as java.lang.String;
   }

   return var5;
}

