package kotlin.reflect.jvm.internal.impl.descriptors;

public interface MemberDescriptor extends DeclarationDescriptorNonRoot, DeclarationDescriptorWithVisibility {
   Modality getModality();

   @Override
   DescriptorVisibility getVisibility();

   boolean isActual();

   boolean isExpect();

   boolean isExternal();
}
