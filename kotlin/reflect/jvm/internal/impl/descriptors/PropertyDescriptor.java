package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public interface PropertyDescriptor extends CallableMemberDescriptor, VariableDescriptorWithAccessors {
   List<PropertyAccessorDescriptor> getAccessors();

   FieldDescriptor getBackingField();

   FieldDescriptor getDelegateField();

   PropertyGetterDescriptor getGetter();

   PropertyDescriptor getOriginal();

   @Override
   Collection<? extends PropertyDescriptor> getOverriddenDescriptors();

   PropertySetterDescriptor getSetter();

   PropertyDescriptor substitute(TypeSubstitutor var1);
}
