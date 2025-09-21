package kotlin.reflect.jvm.internal.impl.descriptors;

import java.util.Collection;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;

public interface ClassDescriptor extends ClassOrPackageFragmentDescriptor, ClassifierDescriptorWithTypeParameters {
   ClassDescriptor getCompanionObjectDescriptor();

   Collection<ClassConstructorDescriptor> getConstructors();

   @Override
   DeclarationDescriptor getContainingDeclaration();

   @Override
   List<TypeParameterDescriptor> getDeclaredTypeParameters();

   @Override
   SimpleType getDefaultType();

   ClassKind getKind();

   MemberScope getMemberScope(TypeSubstitution var1);

   @Override
   Modality getModality();

   ClassDescriptor getOriginal();

   Collection<ClassDescriptor> getSealedSubclasses();

   MemberScope getStaticScope();

   ReceiverParameterDescriptor getThisAsReceiverParameter();

   MemberScope getUnsubstitutedInnerClassesScope();

   MemberScope getUnsubstitutedMemberScope();

   ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor();

   @Override
   DescriptorVisibility getVisibility();

   boolean isCompanionObject();

   boolean isData();

   boolean isFun();

   boolean isInline();

   boolean isValue();
}
