package kotlinx.coroutines.future

import java.util.concurrent.CompletionException
import java.util.function.BiFunction
import kotlin.coroutines.Continuation

private class ContinuationHandler<T>(cont: Continuation<Any>?) : BiFunction<T, java.lang.Throwable, Unit> {
   public final var cont: Continuation<Any>?
      private set

   init {
      this.cont = var1;
   }

   public open fun apply(result: Any?, exception: Throwable?) {
      if (this.cont != null) {
         if (var2 == null) {
            var var6: Result.Companion = Result.Companion;
            this.cont.resumeWith(Result.constructor-impl(var1));
         } else {
            var var3: CompletionException;
            if (var2 is CompletionException) {
               var3 = var2 as CompletionException;
            } else {
               var3 = null;
            }

            var1 = var2;
            if (var3 != null) {
               var1 = var3.getCause();
               if (var1 == null) {
                  var1 = var2;
               }
            }

            var var7: Result.Companion = Result.Companion;
            this.cont.resumeWith(Result.constructor-impl(ResultKt.createFailure(var1)));
         }
      }
   }
}
