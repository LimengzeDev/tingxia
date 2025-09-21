package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FieldDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyAccessorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.DescriptorSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.utils.SmartSet;

public class PropertyDescriptorImpl extends VariableDescriptorWithInitializerImpl implements PropertyDescriptor {
   private FieldDescriptor backingField;
   private FieldDescriptor delegateField;
   private ReceiverParameterDescriptor dispatchReceiverParameter;
   private ReceiverParameterDescriptor extensionReceiverParameter;
   private PropertyGetterDescriptorImpl getter;
   private final boolean isActual;
   private final boolean isConst;
   private final boolean isDelegated;
   private final boolean isExpect;
   private final boolean isExternal;
   private final CallableMemberDescriptor.Kind kind;
   private final boolean lateInit;
   private final Modality modality;
   private final PropertyDescriptor original;
   private Collection<? extends PropertyDescriptor> overriddenProperties;
   private PropertySetterDescriptor setter;
   private boolean setterProjectedOut;
   private List<TypeParameterDescriptor> typeParameters;
   private DescriptorVisibility visibility;

   protected PropertyDescriptorImpl(
      DeclarationDescriptor var1,
      PropertyDescriptor var2,
      Annotations var3,
      Modality var4,
      DescriptorVisibility var5,
      boolean var6,
      Name var7,
      CallableMemberDescriptor.Kind var8,
      SourceElement var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13,
      boolean var14,
      boolean var15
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

      if (var7 == null) {
         $$$reportNull$$$0(4);
      }

      if (var8 == null) {
         $$$reportNull$$$0(5);
      }

      if (var9 == null) {
         $$$reportNull$$$0(6);
      }

      super(var1, var3, var7, null, var6, var9);
      this.overriddenProperties = null;
      this.modality = var4;
      this.visibility = var5;
      Object var16;
      if (var2 == null) {
         var16 = this;
      } else {
         var16 = var2;
      }

      this.original = (PropertyDescriptor)var16;
      this.kind = var8;
      this.lateInit = var10;
      this.isConst = var11;
      this.isExpect = var12;
      this.isActual = var13;
      this.isExternal = var14;
      this.isDelegated = var15;
   }

   public static PropertyDescriptorImpl create(
      DeclarationDescriptor var0,
      Annotations var1,
      Modality var2,
      DescriptorVisibility var3,
      boolean var4,
      Name var5,
      CallableMemberDescriptor.Kind var6,
      SourceElement var7,
      boolean var8,
      boolean var9,
      boolean var10,
      boolean var11,
      boolean var12,
      boolean var13
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      if (var3 == null) {
         $$$reportNull$$$0(10);
      }

      if (var5 == null) {
         $$$reportNull$$$0(11);
      }

      if (var6 == null) {
         $$$reportNull$$$0(12);
      }

      if (var7 == null) {
         $$$reportNull$$$0(13);
      }

      return new PropertyDescriptorImpl(var0, null, var1, var2, var3, var4, var5, var6, var7, var8, var9, var10, var11, var12, var13);
   }

   private SourceElement getSourceToUseForCopy(boolean var1, PropertyDescriptor var2) {
      SourceElement var3;
      if (var1) {
         if (var2 == null) {
            var2 = this.getOriginal();
         }

         var3 = var2.getSource();
      } else {
         var3 = SourceElement.NO_SOURCE;
      }

      if (var3 == null) {
         $$$reportNull$$$0(23);
      }

      return var3;
   }

   private static FunctionDescriptor getSubstitutedInitialSignatureDescriptor(TypeSubstitutor var0, PropertyAccessorDescriptor var1) {
      if (var0 == null) {
         $$$reportNull$$$0(25);
      }

      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      FunctionDescriptor var2;
      if (var1.getInitialSignatureDescriptor() != null) {
         var2 = var1.getInitialSignatureDescriptor().substitute(var0);
      } else {
         var2 = null;
      }

      return var2;
   }

   private static DescriptorVisibility normalizeVisibility(DescriptorVisibility var0, CallableMemberDescriptor.Kind var1) {
      DescriptorVisibility var2 = var0;
      if (var1 == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
         var2 = var0;
         if (DescriptorVisibilities.isPrivate(var0.normalize())) {
            var2 = DescriptorVisibilities.INVISIBLE_FAKE;
         }
      }

      return var2;
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitPropertyDescriptor(this, var2);
   }

   public PropertyDescriptor copy(DeclarationDescriptor var1, Modality var2, DescriptorVisibility var3, CallableMemberDescriptor.Kind var4, boolean var5) {
      PropertyDescriptor var6 = this.newCopyBuilder()
         .setOwner(var1)
         .setOriginal(null)
         .setModality(var2)
         .setVisibility(var3)
         .setKind(var4)
         .setCopyOverrides(var5)
         .build();
      if (var6 == null) {
         $$$reportNull$$$0(37);
      }

      return var6;
   }

   protected PropertyDescriptorImpl createSubstitutedCopy(
      DeclarationDescriptor var1,
      Modality var2,
      DescriptorVisibility var3,
      PropertyDescriptor var4,
      CallableMemberDescriptor.Kind var5,
      Name var6,
      SourceElement var7
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(27);
      }

      if (var2 == null) {
         $$$reportNull$$$0(28);
      }

      if (var3 == null) {
         $$$reportNull$$$0(29);
      }

      if (var5 == null) {
         $$$reportNull$$$0(30);
      }

      if (var6 == null) {
         $$$reportNull$$$0(31);
      }

      if (var7 == null) {
         $$$reportNull$$$0(32);
      }

      return new PropertyDescriptorImpl(
         var1,
         var4,
         this.getAnnotations(),
         var2,
         var3,
         this.isVar(),
         var6,
         var5,
         var7,
         this.isLateInit(),
         this.isConst(),
         this.isExpect(),
         this.isActual(),
         this.isExternal(),
         this.isDelegated()
      );
   }

   protected PropertyDescriptor doSubstitute(PropertyDescriptorImpl.CopyConfiguration var1) {
      if (var1 == null) {
         $$$reportNull$$$0(24);
      }

      PropertyDescriptorImpl var7 = this.createSubstitutedCopy(
         var1.owner, var1.modality, var1.visibility, var1.original, var1.kind, var1.name, this.getSourceToUseForCopy(var1.preserveSourceElement, var1.original)
      );
      List var2;
      if (var1.newTypeParameters == null) {
         var2 = this.getTypeParameters();
      } else {
         var2 = var1.newTypeParameters;
      }

      ArrayList var4 = new ArrayList(var2.size());
      TypeSubstitutor var8 = DescriptorSubstitutor.substituteTypeParameters(var2, var1.substitution, var7, var4);
      KotlinType var6 = var8.substitute(var1.returnType, Variance.OUT_VARIANCE);
      FieldDescriptorImpl var5 = null;
      if (var6 == null) {
         return null;
      } else {
         ReceiverParameterDescriptor var10 = var1.dispatchReceiverParameter;
         ReceiverParameterDescriptor var11;
         if (var10 != null) {
            ReceiverParameterDescriptor var3 = var10.substitute(var8);
            var11 = var3;
            if (var3 == null) {
               return null;
            }
         } else {
            var11 = null;
         }

         ReceiverParameterDescriptor var14 = this.extensionReceiverParameter;
         ReceiverParameterDescriptorImpl var16;
         if (var14 != null) {
            KotlinType var15 = var8.substitute(var14.getType(), Variance.IN_VARIANCE);
            if (var15 == null) {
               return null;
            }

            var16 = new ReceiverParameterDescriptorImpl(
               var7, new ExtensionReceiver(var7, var15, this.extensionReceiverParameter.getValue()), this.extensionReceiverParameter.getAnnotations()
            );
         } else {
            var16 = null;
         }

         var7.setType(var6, var4, var11, var16);
         PropertyGetterDescriptorImpl var12;
         if (this.getter == null) {
            var12 = null;
         } else {
            var12 = new PropertyGetterDescriptorImpl(
               var7,
               this.getter.getAnnotations(),
               var1.modality,
               normalizeVisibility(this.getter.getVisibility(), var1.kind),
               this.getter.isDefault(),
               this.getter.isExternal(),
               this.getter.isInline(),
               var1.kind,
               var1.getOriginalGetter(),
               SourceElement.NO_SOURCE
            );
         }

         if (var12 != null) {
            KotlinType var17 = this.getter.getReturnType();
            var12.setInitialSignatureDescriptor(getSubstitutedInitialSignatureDescriptor(var8, this.getter));
            KotlinType var18;
            if (var17 != null) {
               var18 = var8.substitute(var17, Variance.OUT_VARIANCE);
            } else {
               var18 = null;
            }

            var12.initialize(var18);
         }

         PropertySetterDescriptorImpl var19;
         if (this.setter == null) {
            var19 = null;
         } else {
            var19 = new PropertySetterDescriptorImpl(
               var7,
               this.setter.getAnnotations(),
               var1.modality,
               normalizeVisibility(this.setter.getVisibility(), var1.kind),
               this.setter.isDefault(),
               this.setter.isExternal(),
               this.setter.isInline(),
               var1.kind,
               var1.getOriginalSetter(),
               SourceElement.NO_SOURCE
            );
         }

         if (var19 != null) {
            List var23 = FunctionDescriptorImpl.getSubstitutedValueParameters(var19, this.setter.getValueParameters(), var8, false, false, null);
            List var20 = var23;
            if (var23 == null) {
               var7.setSetterProjectedOut(true);
               var20 = Collections.singletonList(
                  PropertySetterDescriptorImpl.createSetterParameter(
                     var19, DescriptorUtilsKt.getBuiltIns(var1.owner).getNothingType(), this.setter.getValueParameters().get(0).getAnnotations()
                  )
               );
            }

            if (var20.size() != 1) {
               throw new IllegalStateException();
            }

            var19.setInitialSignatureDescriptor(getSubstitutedInitialSignatureDescriptor(var8, this.setter));
            var19.initialize((ValueParameterDescriptor)var20.get(0));
         }

         FieldDescriptor var21 = this.backingField;
         FieldDescriptorImpl var22;
         if (var21 == null) {
            var22 = null;
         } else {
            var22 = new FieldDescriptorImpl(var21.getAnnotations(), var7);
         }

         FieldDescriptor var24 = this.delegateField;
         if (var24 != null) {
            var5 = new FieldDescriptorImpl(var24.getAnnotations(), var7);
         }

         var7.initialize(var12, var19, var22, var5);
         if (var1.copyOverrides) {
            SmartSet var9 = SmartSet.create();
            Iterator var13 = this.getOverriddenDescriptors().iterator();

            while (var13.hasNext()) {
               var9.add(((PropertyDescriptor)var13.next()).substitute(var8));
            }

            var7.setOverriddenDescriptors(var9);
         }

         if (this.isConst() && this.compileTimeInitializer != null) {
            var7.setCompileTimeInitializer(this.compileTimeInitializer);
         }

         return var7;
      }
   }

   @Override
   public List<PropertyAccessorDescriptor> getAccessors() {
      ArrayList var1 = new ArrayList(2);
      PropertyGetterDescriptorImpl var2 = this.getter;
      if (var2 != null) {
         var1.add(var2);
      }

      PropertySetterDescriptor var3 = this.setter;
      if (var3 != null) {
         var1.add(var3);
      }

      return var1;
   }

   @Override
   public FieldDescriptor getBackingField() {
      return this.backingField;
   }

   @Override
   public FieldDescriptor getDelegateField() {
      return this.delegateField;
   }

   @Override
   public ReceiverParameterDescriptor getDispatchReceiverParameter() {
      return this.dispatchReceiverParameter;
   }

   @Override
   public ReceiverParameterDescriptor getExtensionReceiverParameter() {
      return this.extensionReceiverParameter;
   }

   public PropertyGetterDescriptorImpl getGetter() {
      return this.getter;
   }

   @Override
   public CallableMemberDescriptor.Kind getKind() {
      CallableMemberDescriptor.Kind var1 = this.kind;
      if (var1 == null) {
         $$$reportNull$$$0(34);
      }

      return var1;
   }

   @Override
   public Modality getModality() {
      Modality var1 = this.modality;
      if (var1 == null) {
         $$$reportNull$$$0(19);
      }

      return var1;
   }

   @Override
   public PropertyDescriptor getOriginal() {
      PropertyDescriptor var1 = this.original;
      if (var1 == this) {
         var1 = this;
      } else {
         var1 = var1.getOriginal();
      }

      if (var1 == null) {
         $$$reportNull$$$0(33);
      }

      return var1;
   }

   @Override
   public Collection<? extends PropertyDescriptor> getOverriddenDescriptors() {
      Object var1 = this.overriddenProperties;
      if (var1 == null) {
         var1 = Collections.emptyList();
      }

      if (var1 == null) {
         $$$reportNull$$$0(36);
      }

      return (Collection<? extends PropertyDescriptor>)var1;
   }

   @Override
   public KotlinType getReturnType() {
      KotlinType var1 = this.getType();
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      return var1;
   }

   @Override
   public PropertySetterDescriptor getSetter() {
      return this.setter;
   }

   @Override
   public List<TypeParameterDescriptor> getTypeParameters() {
      List var1 = this.typeParameters;
      if (var1 != null) {
         if (var1 == null) {
            $$$reportNull$$$0(17);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("typeParameters == null for ");
         var2.append(this.toString());
         throw new IllegalStateException(var2.toString());
      }
   }

   @Override
   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      return null;
   }

   @Override
   public DescriptorVisibility getVisibility() {
      DescriptorVisibility var1 = this.visibility;
      if (var1 == null) {
         $$$reportNull$$$0(20);
      }

      return var1;
   }

   public void initialize(PropertyGetterDescriptorImpl var1, PropertySetterDescriptor var2) {
      this.initialize(var1, var2, null, null);
   }

   public void initialize(PropertyGetterDescriptorImpl var1, PropertySetterDescriptor var2, FieldDescriptor var3, FieldDescriptor var4) {
      this.getter = var1;
      this.setter = var2;
      this.backingField = var3;
      this.delegateField = var4;
   }

   @Override
   public boolean isActual() {
      return this.isActual;
   }

   @Override
   public boolean isConst() {
      return this.isConst;
   }

   @Override
   public boolean isDelegated() {
      return this.isDelegated;
   }

   @Override
   public boolean isExpect() {
      return this.isExpect;
   }

   @Override
   public boolean isExternal() {
      return this.isExternal;
   }

   @Override
   public boolean isLateInit() {
      return this.lateInit;
   }

   public boolean isSetterProjectedOut() {
      return this.setterProjectedOut;
   }

   public PropertyDescriptorImpl.CopyConfiguration newCopyBuilder() {
      return new PropertyDescriptorImpl.CopyConfiguration(this);
   }

   @Override
   public void setOverriddenDescriptors(Collection<? extends CallableMemberDescriptor> var1) {
      if (var1 == null) {
         $$$reportNull$$$0(35);
      }

      this.overriddenProperties = var1;
   }

   public void setSetterProjectedOut(boolean var1) {
      this.setterProjectedOut = var1;
   }

   public void setType(KotlinType var1, List<? extends TypeParameterDescriptor> var2, ReceiverParameterDescriptor var3, ReceiverParameterDescriptor var4) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (var2 == null) {
         $$$reportNull$$$0(15);
      }

      this.setOutType(var1);
      this.typeParameters = new ArrayList<>(var2);
      this.extensionReceiverParameter = var4;
      this.dispatchReceiverParameter = var3;
   }

   public void setVisibility(DescriptorVisibility var1) {
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      this.visibility = var1;
   }

   @Override
   public PropertyDescriptor substitute(TypeSubstitutor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(22);
      }

      return (PropertyDescriptor)(var1.isEmpty() ? this : this.newCopyBuilder().setSubstitution(var1.getSubstitution()).setOriginal(this.getOriginal()).build());
   }

   public class CopyConfiguration {
      private boolean copyOverrides;
      private ReceiverParameterDescriptor dispatchReceiverParameter;
      private CallableMemberDescriptor.Kind kind;
      private Modality modality;
      private Name name;
      private List<TypeParameterDescriptor> newTypeParameters;
      private PropertyDescriptor original;
      private DeclarationDescriptor owner;
      private boolean preserveSourceElement;
      private KotlinType returnType;
      private TypeSubstitution substitution;
      final PropertyDescriptorImpl this$0;
      private DescriptorVisibility visibility;

      public CopyConfiguration(PropertyDescriptorImpl var1) {
         this.this$0 = var1;
         this.owner = var1.getContainingDeclaration();
         this.modality = var1.getModality();
         this.visibility = var1.getVisibility();
         this.original = null;
         this.preserveSourceElement = false;
         this.kind = var1.getKind();
         this.substitution = TypeSubstitution.EMPTY;
         this.copyOverrides = true;
         this.dispatchReceiverParameter = var1.dispatchReceiverParameter;
         this.newTypeParameters = null;
         this.name = var1.getName();
         this.returnType = var1.getType();
      }

      public PropertyDescriptor build() {
         return this.this$0.doSubstitute(this);
      }

      PropertyGetterDescriptor getOriginalGetter() {
         PropertyDescriptor var1 = this.original;
         return var1 == null ? null : var1.getGetter();
      }

      PropertySetterDescriptor getOriginalSetter() {
         PropertyDescriptor var1 = this.original;
         return var1 == null ? null : var1.getSetter();
      }

      public PropertyDescriptorImpl.CopyConfiguration setCopyOverrides(boolean var1) {
         this.copyOverrides = var1;
         return this;
      }

      public PropertyDescriptorImpl.CopyConfiguration setKind(CallableMemberDescriptor.Kind var1) {
         if (var1 == null) {
            $$$reportNull$$$0(10);
         }

         this.kind = var1;
         return this;
      }

      public PropertyDescriptorImpl.CopyConfiguration setModality(Modality var1) {
         if (var1 == null) {
            $$$reportNull$$$0(6);
         }

         this.modality = var1;
         return this;
      }

      public PropertyDescriptorImpl.CopyConfiguration setOriginal(CallableMemberDescriptor var1) {
         this.original = (PropertyDescriptor)var1;
         return this;
      }

      public PropertyDescriptorImpl.CopyConfiguration setOwner(DeclarationDescriptor var1) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         this.owner = var1;
         return this;
      }

      public PropertyDescriptorImpl.CopyConfiguration setSubstitution(TypeSubstitution var1) {
         if (var1 == null) {
            $$$reportNull$$$0(15);
         }

         this.substitution = var1;
         return this;
      }

      public PropertyDescriptorImpl.CopyConfiguration setVisibility(DescriptorVisibility var1) {
         if (var1 == null) {
            $$$reportNull$$$0(8);
         }

         this.visibility = var1;
         return this;
      }
   }
}
