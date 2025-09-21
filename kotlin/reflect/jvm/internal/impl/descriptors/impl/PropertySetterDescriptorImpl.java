package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;

public class PropertySetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertySetterDescriptor {
   static final boolean $assertionsDisabled = false;
   private final PropertySetterDescriptor original;
   private ValueParameterDescriptor parameter;

   public PropertySetterDescriptorImpl(
      PropertyDescriptor var1,
      Annotations var2,
      Modality var3,
      DescriptorVisibility var4,
      boolean var5,
      boolean var6,
      boolean var7,
      CallableMemberDescriptor.Kind var8,
      PropertySetterDescriptor var9,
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

      if (var8 == null) {
         $$$reportNull$$$0(4);
      }

      if (var10 == null) {
         $$$reportNull$$$0(5);
      }

      StringBuilder var11 = new StringBuilder();
      var11.append("<set-");
      var11.append(var1.getName());
      var11.append(">");
      super(var3, var4, var1, var2, Name.special(var11.toString()), var5, var6, var7, var8, var10);
      Object var12;
      if (var9 != null) {
         var12 = var9;
      } else {
         var12 = this;
      }

      this.original = (PropertySetterDescriptor)var12;
   }

   public static ValueParameterDescriptorImpl createSetterParameter(PropertySetterDescriptor var0, KotlinType var1, Annotations var2) {
      if (var0 == null) {
         $$$reportNull$$$0(7);
      }

      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      if (var2 == null) {
         $$$reportNull$$$0(9);
      }

      return new ValueParameterDescriptorImpl(var0, null, 0, var2, Name.special("<set-?>"), var1, false, false, false, null, SourceElement.NO_SOURCE);
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitPropertySetterDescriptor(this, var2);
   }

   public PropertySetterDescriptor getOriginal() {
      PropertySetterDescriptor var1 = this.original;
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      return var1;
   }

   @Override
   public Collection<? extends PropertySetterDescriptor> getOverriddenDescriptors() {
      Collection var1 = super.getOverriddenDescriptors(false);
      if (var1 == null) {
         $$$reportNull$$$0(10);
      }

      return var1;
   }

   @Override
   public KotlinType getReturnType() {
      SimpleType var1 = DescriptorUtilsKt.getBuiltIns(this).getUnitType();
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      return var1;
   }

   @Override
   public List<ValueParameterDescriptor> getValueParameters() {
      ValueParameterDescriptor var1 = this.parameter;
      if (var1 != null) {
         List var2 = Collections.singletonList(var1);
         if (var2 == null) {
            $$$reportNull$$$0(11);
         }

         return var2;
      } else {
         throw new IllegalStateException();
      }
   }

   public void initialize(ValueParameterDescriptor var1) {
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      this.parameter = var1;
   }
}
