package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public interface ValueParameterDescriptor extends ParameterDescriptor, VariableDescriptor {
   ValueParameterDescriptor copy(CallableDescriptor var1, Name var2, int var3);

   boolean declaresDefaultValue();

   CallableDescriptor getContainingDeclaration();

   int getIndex();

   ValueParameterDescriptor getOriginal();

   @Override
   Collection<ValueParameterDescriptor> getOverriddenDescriptors();

   KotlinType getVarargElementType();

   boolean isCrossinline();

   boolean isNoinline();

   public static final class DefaultImpls {
      public static boolean isLateInit(ValueParameterDescriptor var0) {
         Intrinsics.checkNotNullParameter(var0, "this");
         return false;
      }
   }
}
