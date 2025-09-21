package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.SubstitutingScope;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.types.ClassTypeConstructorImpl;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public class LazySubstitutingClassDescriptor extends ModuleAwareClassDescriptor {
   static final boolean $assertionsDisabled = false;
   private List<TypeParameterDescriptor> declaredTypeParameters;
   private TypeSubstitutor newSubstitutor;
   private final ModuleAwareClassDescriptor original;
   private final TypeSubstitutor originalSubstitutor;
   private TypeConstructor typeConstructor;
   private List<TypeParameterDescriptor> typeConstructorParameters;

   public LazySubstitutingClassDescriptor(ModuleAwareClassDescriptor var1, TypeSubstitutor var2) {
      this.original = var1;
      this.originalSubstitutor = var2;
   }

   private TypeSubstitutor getSubstitutor() {
      if (this.newSubstitutor == null) {
         if (this.originalSubstitutor.isEmpty()) {
            this.newSubstitutor = this.originalSubstitutor;
         } else {
            List var1 = this.original.getTypeConstructor().getParameters();
            this.typeConstructorParameters = new ArrayList<>(var1.size());
            this.newSubstitutor = DescriptorSubstitutor.substituteTypeParameters(
               var1, this.originalSubstitutor.getSubstitution(), this, this.typeConstructorParameters
            );
            this.declaredTypeParameters = CollectionsKt.filter(this.typeConstructorParameters, new Function1<TypeParameterDescriptor, Boolean>(this) {
               final LazySubstitutingClassDescriptor this$0;

               {
                  this.this$0 = var1;
               }

               public Boolean invoke(TypeParameterDescriptor var1) {
                  return var1.isCapturedFromOuterDeclaration() ^ true;
               }
            });
         }
      }

      return this.newSubstitutor;
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitClassDescriptor(this, var2);
   }

   @Override
   public Annotations getAnnotations() {
      Annotations var1 = this.original.getAnnotations();
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   @Override
   public ClassDescriptor getCompanionObjectDescriptor() {
      return this.original.getCompanionObjectDescriptor();
   }

   @Override
   public Collection<ClassConstructorDescriptor> getConstructors() {
      Collection var2 = this.original.getConstructors();
      ArrayList var1 = new ArrayList(var2.size());

      for (ClassConstructorDescriptor var4 : var2) {
         var1.add(
            ((ClassConstructorDescriptor)var4.newCopyBuilder()
                  .setOriginal(var4.getOriginal())
                  .setModality(var4.getModality())
                  .setVisibility(var4.getVisibility())
                  .setKind(var4.getKind())
                  .setCopyOverrides(false)
                  .build())
               .substitute(this.getSubstitutor())
         );
      }

      return var1;
   }

   @Override
   public DeclarationDescriptor getContainingDeclaration() {
      DeclarationDescriptor var1 = this.original.getContainingDeclaration();
      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return var1;
   }

   @Override
   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      this.getSubstitutor();
      List var1 = this.declaredTypeParameters;
      if (var1 == null) {
         $$$reportNull$$$0(29);
      }

      return var1;
   }

   @Override
   public SimpleType getDefaultType() {
      List var1 = TypeUtils.getDefaultTypeProjections(this.getTypeConstructor().getParameters());
      SimpleType var2 = KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(
         this.getAnnotations(), this.getTypeConstructor(), var1, false, this.getUnsubstitutedMemberScope()
      );
      if (var2 == null) {
         $$$reportNull$$$0(16);
      }

      return var2;
   }

   @Override
   public ClassKind getKind() {
      ClassKind var1 = this.original.getKind();
      if (var1 == null) {
         $$$reportNull$$$0(24);
      }

      return var1;
   }

   @Override
   public MemberScope getMemberScope(TypeSubstitution var1) {
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      MemberScope var2 = this.getMemberScope(var1, DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this)));
      if (var2 == null) {
         $$$reportNull$$$0(11);
      }

      return var2;
   }

   @Override
   public MemberScope getMemberScope(TypeSubstitution var1, KotlinTypeRefiner var2) {
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var2 == null) {
         $$$reportNull$$$0(6);
      }

      MemberScope var3 = this.original.getMemberScope(var1, var2);
      if (this.originalSubstitutor.isEmpty()) {
         if (var3 == null) {
            $$$reportNull$$$0(7);
         }

         return var3;
      } else {
         return new SubstitutingScope(var3, this.getSubstitutor());
      }
   }

   @Override
   public Modality getModality() {
      Modality var1 = this.original.getModality();
      if (var1 == null) {
         $$$reportNull$$$0(25);
      }

      return var1;
   }

   @Override
   public Name getName() {
      Name var1 = this.original.getName();
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   @Override
   public ClassDescriptor getOriginal() {
      ClassDescriptor var1 = this.original.getOriginal();
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      return var1;
   }

   @Override
   public Collection<ClassDescriptor> getSealedSubclasses() {
      Collection var1 = this.original.getSealedSubclasses();
      if (var1 == null) {
         $$$reportNull$$$0(30);
      }

      return var1;
   }

   @Override
   public SourceElement getSource() {
      SourceElement var1 = SourceElement.NO_SOURCE;
      if (var1 == null) {
         $$$reportNull$$$0(28);
      }

      return var1;
   }

   @Override
   public MemberScope getStaticScope() {
      MemberScope var1 = this.original.getStaticScope();
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   @Override
   public ReceiverParameterDescriptor getThisAsReceiverParameter() {
      throw new UnsupportedOperationException();
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      TypeConstructor var2 = this.original.getTypeConstructor();
      if (this.originalSubstitutor.isEmpty()) {
         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         return var2;
      } else {
         if (this.typeConstructor == null) {
            TypeSubstitutor var1 = this.getSubstitutor();
            Collection var3 = var2.getSupertypes();
            ArrayList var5 = new ArrayList(var3.size());
            Iterator var6 = var3.iterator();

            while (var6.hasNext()) {
               var5.add(var1.substitute((KotlinType)var6.next(), Variance.INVARIANT));
            }

            this.typeConstructor = new ClassTypeConstructorImpl(this, this.typeConstructorParameters, var5, LockBasedStorageManager.NO_LOCKS);
         }

         TypeConstructor var4 = this.typeConstructor;
         if (var4 == null) {
            $$$reportNull$$$0(1);
         }

         return var4;
      }
   }

   @Override
   public MemberScope getUnsubstitutedInnerClassesScope() {
      MemberScope var1 = this.original.getUnsubstitutedInnerClassesScope();
      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      return var1;
   }

   @Override
   public MemberScope getUnsubstitutedMemberScope() {
      MemberScope var1 = this.getUnsubstitutedMemberScope(DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtils.getContainingModule(this.original)));
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return var1;
   }

   @Override
   public MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      MemberScope var2 = this.original.getUnsubstitutedMemberScope(var1);
      if (this.originalSubstitutor.isEmpty()) {
         if (var2 == null) {
            $$$reportNull$$$0(14);
         }

         return var2;
      } else {
         return new SubstitutingScope(var2, this.getSubstitutor());
      }
   }

   @Override
   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
      return this.original.getUnsubstitutedPrimaryConstructor();
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.original.getVisibility();
      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      return var1;
   }

   @Override
   public boolean isActual() {
      return this.original.isActual();
   }

   @Override
   public boolean isCompanionObject() {
      return this.original.isCompanionObject();
   }

   @Override
   public boolean isData() {
      return this.original.isData();
   }

   @Override
   public boolean isExpect() {
      return this.original.isExpect();
   }

   @Override
   public boolean isExternal() {
      return this.original.isExternal();
   }

   @Override
   public boolean isFun() {
      return this.original.isFun();
   }

   @Override
   public boolean isInline() {
      return this.original.isInline();
   }

   @Override
   public boolean isInner() {
      return this.original.isInner();
   }

   @Override
   public boolean isValue() {
      return this.original.isValue();
   }

   public ClassDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return var1.isEmpty()
         ? this
         : new LazySubstitutingClassDescriptor(this, TypeSubstitutor.createChainedSubstitutor(var1.getSubstitution(), this.getSubstitutor().getSubstitution()));
   }
}
