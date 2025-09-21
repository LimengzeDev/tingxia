package kotlinx.coroutines.selects

import kotlin.contracts.InvocationKind
import kotlin.coroutines.Continuation
import kotlin.jvm.internal.InlineMarker

public suspend inline fun <R> selectUnbiased(crossinline builder: (SelectBuilder<R>) -> Unit): R {
   contract {
      callsInPlace(builder, InvocationKind.EXACTLY_ONCE)
   }

   var var2: UnbiasedSelectImplementation = new UnbiasedSelectImplementation(var1.getContext());
   var0.invoke(var2);
   return var2.doSelect(var1);
}

fun <R> `selectUnbiased$$forInline`(var0: (SelectBuilder<? super R>?) -> Unit, var1: Continuation<? super R>): Any {
   var var2: UnbiasedSelectImplementation = new UnbiasedSelectImplementation;
   InlineMarker.mark(3);
   throw new NullPointerException();
}

