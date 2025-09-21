package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.ParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.TransientReceiver;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public abstract class AbstractReceiverParameterDescriptor extends DeclarationDescriptorImpl implements ReceiverParameterDescriptor {
   private static final Name RECEIVER_PARAMETER_NAME = Name.special("<this>");

   public AbstractReceiverParameterDescriptor(Annotations var1) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      super(var1, RECEIVER_PARAMETER_NAME);
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitReceiverParameterDescriptor(this, var2);
   }

   @Override
   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return null;
   }

   @Override
   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return null;
   }

   public ParameterDescriptor getOriginal() {
      return this;
   }

   @Override
   public Collection<? extends CallableDescriptor> getOverriddenDescriptors() {
      Set var1 = Collections.emptySet();
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   @Override
   public KotlinType getReturnType() {
      return this.getType();
   }

   @Override
   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   @Override
   public KotlinType getType() {
      KotlinType var1 = this.getValue().getType();
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      return var1;
   }

   @Override
   public List<TypeParameterDescriptor> getTypeParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(2);
      }

      return var1;
   }

   @Override
   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      return null;
   }

   @Override
   public List<ValueParameterDescriptor> getValueParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.LOCAL;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   @Override
   public boolean hasSynthesizedParameterNames() {
      return false;
   }

   @Override
   public ReceiverParameterDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var1.isEmpty()) {
         return this;
      } else {
         KotlinType var2;
         if (this.getContainingDeclaration() instanceof ClassDescriptor) {
            var2 = var1.substitute(this.getType(), Variance.OUT_VARIANCE);
         } else {
            var2 = var1.substitute(this.getType(), Variance.INVARIANT);
         }

         if (var2 == null) {
            return null;
         } else {
            return (ReceiverParameterDescriptor)(var2 == this.getType()
               ? this
               : new ReceiverParameterDescriptorImpl(this.getContainingDeclaration(), new TransientReceiver(var2), this.getAnnotations()));
         }
      }
   }
}
