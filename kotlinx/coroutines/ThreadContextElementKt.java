package kotlinx.coroutines

import kotlin.coroutines.Continuation
import kotlin.coroutines.jvm.internal.Boxing
import kotlin.jvm.internal.InlineMarker
import kotlinx.coroutines.internal.ThreadLocalElement
import kotlinx.coroutines.internal.ThreadLocalKey

public fun <T> ThreadLocal<T>.asContextElement(value: T): ThreadContextElement<T> {
   return (ThreadContextElement<T>)(new ThreadLocalElement<>(var1, var0));
}

@JvmSynthetic
fun `asContextElement$default`(var0: ThreadLocal, var1: Any, var2: Int, var3: Any): ThreadContextElement {
   if ((var2 and 1) != 0) {
      var1 = var0.get();
   }

   return asContextElement(var0, var1);
}

public suspend inline fun ThreadLocal<*>.ensurePresent() {
   var var2: Boolean;
   if (var1.getContext().<ThreadLocalElement<?>>get(new ThreadLocalKey(var0)) != null) {
      var2 = true;
   } else {
      var2 = false;
   }

   if (var2) {
      return Unit.INSTANCE;
   } else {
      var var3: StringBuilder = new StringBuilder();
      var3.append("ThreadLocal ");
      var3.append(var0);
      var3.append(" is missing from context ");
      var3.append(var1.getContext());
      throw new IllegalStateException(var3.toString().toString());
   }
}

fun `ensurePresent$$forInline`(var0: ThreadLocal<?>, var1: Continuation<? super Unit>): Any {
   InlineMarker.mark(3);
   throw new NullPointerException();
}

public suspend inline fun ThreadLocal<*>.isPresent(): Boolean {
   var var2: Boolean;
   if (var1.getContext().<ThreadLocalElement<?>>get(new ThreadLocalKey(var0)) != null) {
      var2 = true;
   } else {
      var2 = false;
   }

   return Boxing.boxBoolean(var2);
}

fun `isPresent$$forInline`(var0: ThreadLocal<?>, var1: Continuation<? super java.lang.Boolean>): Any {
   InlineMarker.mark(3);
   throw new NullPointerException();
}

