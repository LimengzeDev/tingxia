package kotlin.properties

import kotlin.reflect.KProperty

fun interface PropertyDelegateProvider<T, D> {
   public abstract operator fun provideDelegate(thisRef: Any, property: KProperty<*>): Any {
   }
}
