package androidx.core.util

public inline operator fun <F, S> android.util.Pair<F, S>.component1(): F {
   return (F)var0.first;
}

public inline operator fun <F, S> Pair<F, S>.component1(): F {
   return var0.first;
}

public inline operator fun <F, S> android.util.Pair<F, S>.component2(): S {
   return (S)var0.second;
}

public inline operator fun <F, S> Pair<F, S>.component2(): S {
   return var0.second;
}

public inline fun <F, S> kotlin.Pair<F, S>.toAndroidPair(): android.util.Pair<F, S> {
   return new android.util.Pair(var0.getFirst(), var0.getSecond());
}

public inline fun <F, S> kotlin.Pair<F, S>.toAndroidXPair(): Pair<F, S> {
   return (Pair<F, S>)(new Pair<>(var0.getFirst(), var0.getSecond()));
}

public inline fun <F, S> android.util.Pair<F, S>.toKotlinPair(): kotlin.Pair<F, S> {
   return new kotlin.Pair(var0.first, var0.second);
}

public inline fun <F, S> Pair<F, S>.toKotlinPair(): kotlin.Pair<F, S> {
   return new kotlin.Pair(var0.first, var0.second);
}

