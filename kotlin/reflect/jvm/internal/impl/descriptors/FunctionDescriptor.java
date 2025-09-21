package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public interface FunctionDescriptor extends CallableMemberDescriptor {
   @Override
   DeclarationDescriptor getContainingDeclaration();

   FunctionDescriptor getInitialSignatureDescriptor();

   FunctionDescriptor getOriginal();

   @Override
   Collection<? extends FunctionDescriptor> getOverriddenDescriptors();

   boolean isHiddenForResolutionEverywhereBesideSupercalls();

   boolean isHiddenToOvercomeSignatureClash();

   boolean isInfix();

   boolean isInline();

   boolean isOperator();

   boolean isSuspend();

   boolean isTailrec();

   FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> newCopyBuilder();

   FunctionDescriptor substitute(TypeSubstitutor var1);

   public interface CopyBuilder<D extends FunctionDescriptor> {
      D build();

      FunctionDescriptor.CopyBuilder<D> setAdditionalAnnotations(Annotations var1);

      FunctionDescriptor.CopyBuilder<D> setCopyOverrides(boolean var1);

      FunctionDescriptor.CopyBuilder<D> setDispatchReceiverParameter(ReceiverParameterDescriptor var1);

      FunctionDescriptor.CopyBuilder<D> setDropOriginalInContainingParts();

      FunctionDescriptor.CopyBuilder<D> setExtensionReceiverParameter(ReceiverParameterDescriptor var1);

      FunctionDescriptor.CopyBuilder<D> setHiddenForResolutionEverywhereBesideSupercalls();

      FunctionDescriptor.CopyBuilder<D> setHiddenToOvercomeSignatureClash();

      FunctionDescriptor.CopyBuilder<D> setKind(CallableMemberDescriptor.Kind var1);

      FunctionDescriptor.CopyBuilder<D> setModality(Modality var1);

      FunctionDescriptor.CopyBuilder<D> setName(Name var1);

      FunctionDescriptor.CopyBuilder<D> setOriginal(CallableMemberDescriptor var1);

      FunctionDescriptor.CopyBuilder<D> setOwner(DeclarationDescriptor var1);

      FunctionDescriptor.CopyBuilder<D> setPreserveSourceElement();

      FunctionDescriptor.CopyBuilder<D> setReturnType(KotlinType var1);

      FunctionDescriptor.CopyBuilder<D> setSignatureChange();

      FunctionDescriptor.CopyBuilder<D> setSubstitution(TypeSubstitution var1);

      FunctionDescriptor.CopyBuilder<D> setTypeParameters(List<TypeParameterDescriptor> var1);

      FunctionDescriptor.CopyBuilder<D> setValueParameters(List<ValueParameterDescriptor> var1);

      FunctionDescriptor.CopyBuilder<D> setVisibility(DescriptorVisibility var1);
   }
}
