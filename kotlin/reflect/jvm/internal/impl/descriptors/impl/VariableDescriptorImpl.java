package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.VariableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public abstract class VariableDescriptorImpl extends DeclarationDescriptorNonRootImpl implements VariableDescriptor {
   static final boolean $assertionsDisabled = false;
   protected KotlinType outType;

   public VariableDescriptorImpl(DeclarationDescriptor var1, Annotations var2, Name var3, KotlinType var4, SourceElement var5) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var5 == null) {
         $$$reportNull$$$0(3);
      }

      super(var1, var2, var3, var5);
      this.outType = var4;
   }

   @Override
   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return null;
   }

   @Override
   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return null;
   }

   public VariableDescriptor getOriginal() {
      VariableDescriptor var1 = (VariableDescriptor)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   @Override
   public Collection<? extends CallableDescriptor> getOverriddenDescriptors() {
      Set var1 = Collections.emptySet();
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   @Override
   public KotlinType getReturnType() {
      KotlinType var1 = this.getType();
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   @Override
   public KotlinType getType() {
      KotlinType var1 = this.outType;
      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return var1;
   }

   @Override
   public List<TypeParameterDescriptor> getTypeParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(8);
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
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   @Override
   public boolean hasSynthesizedParameterNames() {
      return false;
   }

   @Override
   public boolean isConst() {
      return false;
   }

   public void setOutType(KotlinType var1) {
      this.outType = var1;
   }
}
