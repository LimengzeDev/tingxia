package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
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

public class MutableClassDescriptor extends ClassDescriptorBase {
   static final boolean $assertionsDisabled = false;
   private final boolean isInner;
   private final ClassKind kind;
   private Modality modality;
   private final StorageManager storageManager;
   private final Collection<KotlinType> supertypes;
   private TypeConstructor typeConstructor;
   private List<TypeParameterDescriptor> typeParameters;
   private DescriptorVisibility visibility;

   public MutableClassDescriptor(DeclarationDescriptor var1, ClassKind var2, boolean var3, boolean var4, Name var5, SourceElement var6, StorageManager var7) {
      if (var1 == null) {
         $$$reportNull$$$0(0);
      }

      if (var2 == null) {
         $$$reportNull$$$0(1);
      }

      if (var5 == null) {
         $$$reportNull$$$0(2);
      }

      if (var6 == null) {
         $$$reportNull$$$0(3);
      }

      if (var7 == null) {
         $$$reportNull$$$0(4);
      }

      super(var7, var1, var5, var6, var4);
      this.supertypes = new ArrayList<>();
      this.storageManager = var7;
      this.kind = var2;
      this.isInner = var3;
   }

   public void createTypeConstructor() {
      this.typeConstructor = new ClassTypeConstructorImpl(this, this.typeParameters, this.supertypes, this.storageManager);
      Iterator var1 = this.getConstructors().iterator();

      while (var1.hasNext()) {
         ((ClassConstructorDescriptorImpl)((ClassConstructorDescriptor)var1.next())).setReturnType(this.getDefaultType());
      }
   }

   @Override
   public Annotations getAnnotations() {
      Annotations var1 = Annotations.Companion.getEMPTY();
      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      return var1;
   }

   @Override
   public ClassDescriptor getCompanionObjectDescriptor() {
      return null;
   }

   public Set<ClassConstructorDescriptor> getConstructors() {
      Set var1 = Collections.emptySet();
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   @Override
   public List<TypeParameterDescriptor> getDeclaredTypeParameters() {
      List var1 = this.typeParameters;
      if (var1 == null) {
         $$$reportNull$$$0(15);
      }

      return var1;
   }

   @Override
   public ClassKind getKind() {
      ClassKind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   @Override
   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(7);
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
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   @Override
   public TypeConstructor getTypeConstructor() {
      TypeConstructor var1 = this.typeConstructor;
      if (var1 == null) {
         $$$reportNull$$$0(11);
      }

      return var1;
   }

   @Override
   public MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1) {
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      MemberScope.Empty var2 = MemberScope.Empty.INSTANCE;
      if (var2 == null) {
         $$$reportNull$$$0(17);
      }

      return var2;
   }

   @Override
   public ClassConstructorDescriptor getUnsubstitutedPrimaryConstructor() {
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
      return this.isInner;
   }

   @Override
   public boolean isValue() {
      return false;
   }

   public void setModality(Modality var1) {
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      this.modality = var1;
   }

   public void setTypeParameterDescriptors(List<TypeParameterDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (this.typeParameters == null) {
         this.typeParameters = new ArrayList<>(var1);
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Type parameters are already set for ");
         var2.append(this.getName());
         throw new IllegalStateException(var2.toString());
      }
   }

   public void setVisibility(DescriptorVisibility var1) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      this.visibility = var1;
   }

   @Override
   public String toString() {
      return DeclarationDescriptorImpl.toString(this);
   }
}
