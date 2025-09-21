package kotlin.reflect.full

import kotlin.reflect.KProperty1
import kotlin.reflect.KProperty2
import kotlin.reflect.jvm.internal.KPropertyImpl

public fun KProperty1<*, *>.getExtensionDelegate(): Any? {
   return var0.getDelegate(KPropertyImpl.Companion.getEXTENSION_PROPERTY_DELEGATE());
}

public fun <D> KProperty2<D, *, *>.getExtensionDelegate(receiver: D): Any? {
   return var0.getDelegate(var1, KPropertyImpl.Companion.getEXTENSION_PROPERTY_DELEGATE());
}

