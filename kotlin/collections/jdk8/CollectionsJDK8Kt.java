package kotlin.collections.jdk8

import kotlin.jvm.internal.TypeIntrinsics

public inline fun <K, V> Map<out K, V>.getOrDefault(key: K, defaultValue: V): V {
   return (V)var0.getOrDefault(var1, var2);
}

public inline fun <K, V> MutableMap<out K, out V>.remove(key: K, value: V): Boolean {
   return TypeIntrinsics.asMutableMap(var0).remove(var1, var2);
}

