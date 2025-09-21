package kotlin.reflect.jvm.internal

import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor

internal interface KClassifierImpl {
   public val descriptor: ClassifierDescriptor

   fun getDescriptor(): ClassifierDescriptor
}
