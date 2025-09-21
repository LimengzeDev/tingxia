package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class SimpleFunctionDescriptorImpl extends FunctionDescriptorImpl implements SimpleFunctionDescriptor {
   protected SimpleFunctionDescriptorImpl(
      DeclarationDescriptor var1, SimpleFunctionDescriptor var2, Annotations var3, Name var4, CallableMemberDescriptor.Kind var5, SourceElement var6
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var3 == null) {
         $$$reportNull$$$0(1);
      }

      if (var4 == null) {
         $$$reportNull$$$0(2);
      }

      if (var5 == null) {
         $$$reportNull$$$0(3);
      }

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      super(var1, var2, var3, var4, var5, var6);
   }

   public static SimpleFunctionDescriptorImpl create(
      DeclarationDescriptor var0, Annotations var1, Name var2, CallableMemberDescriptor.Kind var3, SourceElement var4
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      if (var2 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      if (var4 == null) {
         $$$reportNull$$$0(9);
      }

      return new SimpleFunctionDescriptorImpl(var0, null, var1, var2, var3, var4);
   }

   public SimpleFunctionDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      SimpleFunctionDescriptor var6 = (SimpleFunctionDescriptor)super.copy(var1, var2, var3, var4, var5);
      if (var6 == null) {
         $$$reportNull$$$0(23);
      }

      return var6;
   }

   @Override
   protected FunctionDescriptorImpl createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      if (var3 == null) {
         $$$reportNull$$$0(20);
      }

      if (var5 == null) {
         $$$reportNull$$$0(21);
      }

      if (var6 == null) {
         $$$reportNull$$$0(22);
      }

      SimpleFunctionDescriptor var7 = (SimpleFunctionDescriptor)var2;
      if (var4 == null) {
         var4 = this.getName();
      }

      return new SimpleFunctionDescriptorImpl(var1, var7, var5, var4, var3, var6);
   }

   public SimpleFunctionDescriptor getOriginal() {
      SimpleFunctionDescriptor var1 = (SimpleFunctionDescriptor)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   public SimpleFunctionDescriptorImpl initialize(
      ReceiverParameterDescriptor var1,
      ReceiverParameterDescriptor var2,
      List<? extends TypeParameterDescriptor> var3,
      List<ValueParameterDescriptor> var4,
      KotlinType var5,
      Modality var6,
      DescriptorVisibility var7
   ) {
      if (var3 == null) {
         $$$reportNull$$$0(10);
      }

      if (var4 == null) {
         $$$reportNull$$$0(11);
      }

      if (var7 == null) {
         $$$reportNull$$$0(12);
      }

      SimpleFunctionDescriptorImpl var8 = this.initialize(var1, var2, var3, var4, var5, var6, var7, null);
      if (var8 == null) {
         $$$reportNull$$$0(13);
      }

      return var8;
   }

   public SimpleFunctionDescriptorImpl initialize(
      ReceiverParameterDescriptor var1,
      ReceiverParameterDescriptor var2,
      List<? extends TypeParameterDescriptor> var3,
      List<ValueParameterDescriptor> var4,
      KotlinType var5,
      Modality var6,
      DescriptorVisibility var7,
      Map<? extends CallableDescriptor.UserDataKey<?>, ?> var8
   ) {
      if (var3 == null) {
         $$$reportNull$$$0(14);
      }

      if (var4 == null) {
         $$$reportNull$$$0(15);
      }

      if (var7 == null) {
         $$$reportNull$$$0(16);
      }

      super.initialize(var1, var2, var3, var4, var5, var6, var7);
      if (var8 != null && !var8.isEmpty()) {
         this.userDataMap = new LinkedHashMap<>(var8);
      }

      return this;
   }

   @Override
   public FunctionDescriptor.CopyBuilder<? extends SimpleFunctionDescriptor> newCopyBuilder() {
      FunctionDescriptor.CopyBuilder var1 = super.newCopyBuilder();
      if (var1 == null) {
         $$$reportNull$$$0(24);
      }

      return var1;
   }
}
