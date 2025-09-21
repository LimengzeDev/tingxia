package kotlin.jvm.optionals

import java.util.Optional

public fun <T : Any> Optional<out T>.asSequence(): Sequence<T> {
   var var1: Sequence;
   if (var0.isPresent()) {
      var1 = SequencesKt.sequenceOf(new Object[]{var0.get()});
   } else {
      var1 = SequencesKt.emptySequence();
   }

   return var1;
}

public fun <T> Optional<out T>.getOrDefault(defaultValue: T): T {
   if (var0.isPresent()) {
      var1 = var0.get();
   }

   return (T)var1;
}

public inline fun <T> Optional<out T>.getOrElse(defaultValue: () -> T): T {
   var var2: Any;
   if (var0.isPresent()) {
      var2 = var0.get();
   } else {
      var2 = var1.invoke();
   }

   return (T)var2;
}

public fun <T : Any> Optional<T>.getOrNull(): T? {
   return (T)var0.orElse(null);
}

public fun <T : Any, C : MutableCollection<in T>> Optional<T>.toCollection(destination: C): C {
   if (var0.isPresent()) {
      var var2: Any = var0.get();
      var1.add(var2);
   }

   return (C)var1;
}

public fun <T : Any> Optional<out T>.toList(): List<T> {
   var var1: java.util.List;
   if (var0.isPresent()) {
      var1 = CollectionsKt.listOf(var0.get());
   } else {
      var1 = CollectionsKt.emptyList();
   }

   return var1;
}

public fun <T : Any> Optional<out T>.toSet(): Set<T> {
   var var1: java.util.Set;
   if (var0.isPresent()) {
      var1 = SetsKt.setOf(var0.get());
   } else {
      var1 = SetsKt.emptySet();
   }

   return var1;
}

