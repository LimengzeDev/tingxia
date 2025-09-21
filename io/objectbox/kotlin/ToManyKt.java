package io.objectbox.kotlin

import io.objectbox.relation.ToMany
import kotlin.jvm.functions.Function1

public inline fun <T> ToMany<T>.applyChangesToDb(resetFirst: Boolean, body: (ToMany<T>) -> Unit) {
   if (var1) {
      var0.reset();
   }

   var2.invoke(var0);
   var0.applyChangesToDb();
}

@JvmSynthetic
fun `applyChangesToDb$default`(var0: ToMany, var1: Boolean, var2: Function1, var3: Int, var4: Any) {
   if ((var3 and 1) != 0) {
      var1 = false;
   }

   if (var1) {
      var0.reset();
   }

   var2.invoke(var0);
   var0.applyChangesToDb();
}

