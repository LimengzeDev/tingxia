package com.drake.net.reflect

import java.lang.reflect.Type
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.TypesJVMKt

@JvmSynthetic
public inline fun <reified T> typeTokenOf(): Type {
   Intrinsics.reifiedOperationMarker(6, "T");
   return TypesJVMKt.getJavaType(null);
}

