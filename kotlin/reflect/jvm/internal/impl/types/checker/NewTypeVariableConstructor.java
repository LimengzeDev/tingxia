package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;

public interface NewTypeVariableConstructor {
   TypeParameterDescriptor getOriginalTypeParameter();
}
