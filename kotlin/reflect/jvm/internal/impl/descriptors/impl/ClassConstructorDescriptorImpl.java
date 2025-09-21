package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;

public class ClassConstructorDescriptorImpl extends FunctionDescriptorImpl implements ClassConstructorDescriptor {
   static final boolean $assertionsDisabled = false;
   private static final Name NAME = Name.special("<init>");
   protected final boolean isPrimary;

   protected ClassConstructorDescriptorImpl(
      ClassDescriptor var1, ConstructorDescriptor var2, Annotations var3, boolean var4, CallableMemberDescriptor.Kind var5, SourceElement var6
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var3 == null) {
         $$$reportNull$$$0(1);
      }

      if (var5 == null) {
         $$$reportNull$$$0(2);
      }

      if (var6 == null) {
         $$$reportNull$$$0(3);
      }

      super(var1, var2, var3, NAME, var5, var6);
      this.isPrimary = var4;
   }

   public static ClassConstructorDescriptorImpl create(ClassDescriptor var0, Annotations var1, boolean var2, SourceElement var3) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var3 == null) {
         $$$reportNull$$$0(6);
      }

      return new ClassConstructorDescriptorImpl(var0, null, var1, var2, CallableMemberDescriptor.Kind.DECLARATION, var3);
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitConstructorDescriptor(this, var2);
   }

   public ReceiverParameterDescriptor calculateDispatchReceiverParameter() {
      ClassDescriptor var1 = this.getContainingDeclaration();
      if (var1.isInner()) {
         DeclarationDescriptor var2 = var1.getContainingDeclaration();
         if (var2 instanceof ClassDescriptor) {
            return ((ClassDescriptor)var2).getThisAsReceiverParameter();
         }
      }

      return null;
   }

   public ClassConstructorDescriptor copy(
      DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5
   ) {
      ClassConstructorDescriptor var6 = (ClassConstructorDescriptor)super.copy(var1, var2, var3, var4, var5);
      if (var6 == null) {
         $$$reportNull$$$0(25);
      }

      return var6;
   }

   protected ClassConstructorDescriptorImpl createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      if (var3 == null) {
         $$$reportNull$$$0(22);
      }

      if (var5 == null) {
         $$$reportNull$$$0(23);
      }

      if (var6 == null) {
         $$$reportNull$$$0(24);
      }

      if (var3 != CallableMemberDescriptor.Kind.DECLARATION && var3 != CallableMemberDescriptor.Kind.SYNTHESIZED) {
         StringBuilder var7 = new StringBuilder();
         var7.append("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
         var7.append(this);
         var7.append("\n");
         var7.append("newOwner: ");
         var7.append(var1);
         var7.append("\n");
         var7.append("kind: ");
         var7.append(var3);
         throw new IllegalStateException(var7.toString());
      } else {
         return new ClassConstructorDescriptorImpl((ClassDescriptor)var1, this, var5, this.isPrimary, CallableMemberDescriptor.Kind.DECLARATION, var6);
      }
   }

   @Override
   public ClassDescriptor getConstructedClass() {
      ClassDescriptor var1 = this.getContainingDeclaration();
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return var1;
   }

   public ClassDescriptor getContainingDeclaration() {
      ClassDescriptor var1 = (ClassDescriptor)super.getContainingDeclaration();
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   @Override
   public ClassConstructorDescriptor getOriginal() {
      ClassConstructorDescriptor var1 = (ClassConstructorDescriptor)super.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   @Override
   public Collection<? extends FunctionDescriptor> getOverriddenDescriptors() {
      Set var1 = Collections.emptySet();
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   public ClassConstructorDescriptorImpl initialize(List<ValueParameterDescriptor> var1, DescriptorVisibility var2) {
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      this.initialize(var1, var2, this.getContainingDeclaration().getDeclaredTypeParameters());
      return this;
   }

   public ClassConstructorDescriptorImpl initialize(List<ValueParameterDescriptor> var1, DescriptorVisibility var2, List<TypeParameterDescriptor> var3) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      if (var2 == null) {
         $$$reportNull$$$0(11);
      }

      if (var3 == null) {
         $$$reportNull$$$0(12);
      }

      super.initialize(null, this.calculateDispatchReceiverParameter(), var3, var1, null, Modality.FINAL, var2);
      return this;
   }

   @Override
   public boolean isPrimary() {
      return this.isPrimary;
   }

   @Override
   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }
   }

   @Override
   public ClassConstructorDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return (ClassConstructorDescriptor)super.substitute(var1);
   }
}
