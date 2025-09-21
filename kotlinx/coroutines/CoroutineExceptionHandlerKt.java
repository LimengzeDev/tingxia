package kotlinx.coroutines

import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.internal.CoroutineExceptionHandlerImpl_commonKt

public inline fun CoroutineExceptionHandler(crossinline handler: (CoroutineContext, Throwable) -> Unit): CoroutineExceptionHandler {
   return new CoroutineExceptionHandler(var0, CoroutineExceptionHandler.Key) {
      final Function2<CoroutineContext, java.lang.Throwable, Unit> $handler;

      {
         super(var2);
         this.$handler = var1;
      }

      @Override
      public void handleException(CoroutineContext var1, java.lang.Throwable var2) {
         this.$handler.invoke(var1, var2);
      }
   };
}

public fun handleCoroutineException(context: CoroutineContext, exception: Throwable) {
   var var10000: java.lang.Throwable;
   label23: {
      var var2: CoroutineExceptionHandler;
      try {
         var2 = var0.get(CoroutineExceptionHandler.Key);
      } catch (java.lang.Throwable var4) {
         var10000 = var4;
         break label23;
      }

      if (var2 == null) {
         CoroutineExceptionHandlerImpl_commonKt.handleUncaughtCoroutineException(var0, var1);
         return;
      }

      label16:
      try {
         var2.handleException(var0, var1);
         return;
      } catch (java.lang.Throwable var3) {
         var10000 = var3;
         break label16;
      }
   }

   CoroutineExceptionHandlerImpl_commonKt.handleUncaughtCoroutineException(var0, handlerException(var1, var10000));
}

internal fun handlerException(originalException: Throwable, thrownException: Throwable): Throwable {
   if (var0 === var1) {
      return var0;
   } else {
      var1 = new RuntimeException("Exception while trying to handle coroutine exception", var1);
      kotlin.ExceptionsKt.addSuppressed(var1, var0);
      return var1;
   }
}

