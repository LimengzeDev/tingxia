package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class ClassDescriptorImpl extends ClassDescriptorBase {
   static final boolean $assertionsDisabled = false;
   private Set<ClassConstructorDescriptor> constructors;
   private final ClassKind kind;
   private final Modality modality;
   private ClassConstructorDescriptor primaryConstructor;
   private final TypeConstructor typeConstructor;
   private MemberScope unsubstitutedMemberScope;

   public ClassDescriptorImpl(
      DeclarationDescriptor var1, Name var2, Modality var3, ClassKind var4, Collection<KotlinType> var5, SourceElement var6, boolean var7, StorageManager var8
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

      if (var6 == null) {
         $$$reportNull$$$0(5);
      }

      if (var8 == null) {
         $$$reportNull$$$0(6);
      }

      super(var8, var1, var2, var6, var7);
      this.modality = var3;
      this.kind = var4;
      this.typeConstructor = new ClassTypeConstructorImpl(this, Collections.emptyList(), var5, var8);
   }

   @Override
   public Annotations getAnnotations() {
      Annotations var1 = Annotations.Companion.getEMPTY();
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      return var1;
   }

   @Override
   public ClassDescriptor getCompanionObjectDescriptor() {
      return null;
   }

   @Override
   public Collection<ClassConstructorDescriptor> getConstructors() {
      Set var1 = this.constructors;
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   @Override
   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   @Override
   public ClassKind getKind() {
      ClassKind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   @Override
   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return var1;
   }

   @Override
   public Collection<ClassDescriptor> getSealedSubclasses() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   @Override
   public MemberScope getStaticScope() {
      MemberScope.Empty var1 = MemberScope.Empty.INSTANCE;
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return var1;
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      TypeConstructor var1 = this.typeConstructor;
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   @Override
   public MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      MemberScope var2 = this.unsubstitutedMemberScope;
      if (var2 == null) {
         $$$reportNull$$$0(13);
      }

      return var2;
   }

   @Override
   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return this.primaryConstructor;
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = DescriptorVisibilities.PUBLIC;
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      return var1;
   }

   public final void initialize(MemberScope var1, Set<ClassConstructorDescriptor> var2, ClassConstructorDescriptor var3) {
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      if (var2 == null) {
         $$$reportNull$$$0(8);
      }

      this.unsubstitutedMemberScope = var1;
      this.constructors = var2;
      this.primaryConstructor = var3;
   }

   @Override
   public boolean isActual() {
      return false;
   }

   @Override
   public boolean isCompanionObject() {
      return false;
   }

   @Override
   public boolean isData() {
      return false;
   }

   @Override
   public boolean isExpect() {
      return false;
   }

   @Override
   public boolean isFun() {
      return false;
   }

   @Override
   public boolean isInline() {
      return false;
   }

   @Override
   public boolean isInner() {
      return false;
   }

   @Override
   public boolean isValue() {
      return false;
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("class ");
      var1.append(this.getName());
      return var1.toString();
   }
}
