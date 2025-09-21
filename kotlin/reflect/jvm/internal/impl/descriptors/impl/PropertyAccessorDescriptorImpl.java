package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public abstract class PropertyAccessorDescriptorImpl extends DeclarationDescriptorNonRootImpl implements PropertyAccessorDescriptor {
   static final boolean $assertionsDisabled = false;
   private final PropertyDescriptor correspondingProperty;
   private FunctionDescriptor initialSignatureDescriptor;
   private boolean isDefault;
   private final boolean isExternal;
   private final boolean isInline;
   private final CallableMemberDescriptor.Kind kind;
   private final Modality modality;
   private DescriptorVisibility visibility;

   public PropertyAccessorDescriptorImpl(
      Modality var1,
      DescriptorVisibility var2,
      PropertyDescriptor var3,
      Annotations var4,
      Name var5,
      boolean var6,
      boolean var7,
      boolean var8,
      CallableMemberDescriptor.Kind var9,
      SourceElement var10
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var3 == null) {
         $$$reportNull$$$0(2);
      }

      if (var4 == null) {
         $$$reportNull$$$0(3);
      }

      if (var5 == null) {
         $$$reportNull$$$0(4);
      }

      if (var10 == null) {
         $$$reportNull$$$0(5);
      }

      super(var3.getContainingDeclaration(), var4, var5, var10);
      this.initialSignatureDescriptor = null;
      this.modality = var1;
      this.visibility = var2;
      this.correspondingProperty = var3;
      this.isDefault = var6;
      this.isExternal = var7;
      this.isInline = var8;
      this.kind = var9;
   }

   public PropertyAccessorDescriptor copy(
      DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5
   ) {
      throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
   }

   @Override
   public PropertyDescriptor getCorrespondingProperty() {
      PropertyDescriptor var1 = this.correspondingProperty;
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return var1;
   }

   @Override
   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return this.getCorrespondingProperty().getDispatchReceiverParameter();
   }

   @Override
   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return this.getCorrespondingProperty().getExtensionReceiverParameter();
   }

   @Override
   public FunctionDescriptor getInitialSignatureDescriptor() {
      return this.initialSignatureDescriptor;
   }

   @Override
   public CallableMemberDescriptor.Kind getKind() {
      CallableMemberDescriptor.Kind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   @Override
   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   public abstract PropertyAccessorDescriptor getOriginal();

   protected Collection<PropertyAccessorDescriptor> getOverriddenDescriptors(boolean var1) {
      ArrayList var4 = new ArrayList(0);

      for (PropertyDescriptor var2 : this.getCorrespondingProperty().getOverriddenDescriptors()) {
         Object var5;
         if (var1) {
            var5 = var2.getGetter();
         } else {
            var5 = var2.getSetter();
         }

         if (var5 != null) {
            var4.add(var5);
         }
      }

      return var4;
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
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.visibility;
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   @Override
   public boolean hasSynthesizedParameterNames() {
      return false;
   }

   @Override
   public boolean isActual() {
      return false;
   }

   @Override
   public boolean isDefault() {
      return this.isDefault;
   }

   @Override
   public boolean isExpect() {
      return false;
   }

   @Override
   public boolean isExternal() {
      return this.isExternal;
   }

   @Override
   public boolean isHiddenForResolutionEverywhereBesideSupercalls() {
      return false;
   }

   @Override
   public boolean isHiddenToOvercomeSignatureClash() {
      return false;
   }

   @Override
   public boolean isInfix() {
      return false;
   }

   @Override
   public boolean isInline() {
      return this.isInline;
   }

   @Override
   public boolean isOperator() {
      return false;
   }

   @Override
   public boolean isSuspend() {
      return false;
   }

   @Override
   public boolean isTailrec() {
      return false;
   }

   @Override
   public FunctionDescriptor.CopyBuilder<? extends FunctionDescriptor> newCopyBuilder() {
      throw new UnsupportedOperationException("Accessors must be copied by the corresponding property");
   }

   public void setDefault(boolean var1) {
      this.isDefault = var1;
   }

   public void setInitialSignatureDescriptor(FunctionDescriptor var1) {
      this.initialSignatureDescriptor = var1;
   }

   @Override
   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }
   }

   public void setVisibility(DescriptorVisibility var1) {
      this.visibility = var1;
   }

   @Override
   public FunctionDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      throw new UnsupportedOperationException();
   }
}
