package kotlin.reflect.full

import kotlin.reflect.KType
import kotlin.reflect.jvm.internal.KTypeImpl
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt

public fun KType.isSubtypeOf(other: KType): Boolean {
   return TypeUtilsKt.isSubtypeOf((var0 as KTypeImpl).getType(), (var1 as KTypeImpl).getType());
}

public fun KType.isSupertypeOf(other: KType): Boolean {
   return isSubtypeOf(var1, var0);
}

public fun KType.withNullability(nullable: Boolean): KType {
   return (var0 as KTypeImpl).makeNullableAsSpecified$kotlin_reflection(var1);
}

