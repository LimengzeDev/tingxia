package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptorVisitor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class PropertyGetterDescriptorImpl extends PropertyAccessorDescriptorImpl implements PropertyGetterDescriptor {
   private final PropertyGetterDescriptor original;
   private KotlinType returnType;

   public PropertyGetterDescriptorImpl(
      PropertyDescriptor var1,
      Annotations var2,
      Modality var3,
      DescriptorVisibility var4,
      boolean var5,
      boolean var6,
      boolean var7,
      CallableMemberDescriptor.Kind var8,
      PropertyGetterDescriptor var9,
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
      var11.append("<get-");
      var11.append(var1.getName());
      var11.append(">");
      super(var3, var4, var1, var2, Name.special(var11.toString()), var5, var6, var7, var8, var10);
      Object var12;
      if (var9 != null) {
         var12 = var9;
      } else {
         var12 = this;
      }

      this.original = (PropertyGetterDescriptor)var12;
   }

   @Override
   public <R, D> R accept(DeclarationDescriptorVisitor<R, D> var1, D var2) {
      return (R)var1.visitPropertyGetterDescriptor(this, var2);
   }

   public PropertyGetterDescriptor getOriginal() {
      PropertyGetterDescriptor var1 = this.original;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   @Override
   public Collection<? extends PropertyGetterDescriptor> getOverriddenDescriptors() {
      Collection var1 = super.getOverriddenDescriptors(true);
      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      return var1;
   }

   @Override
   public KotlinType getReturnType() {
      return this.returnType;
   }

   @Override
   public List<ValueParameterDescriptor> getValueParameters() {
      List var1 = Collections.emptyList();
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      return var1;
   }

   public void initialize(KotlinType var1) {
      KotlinType var2 = var1;
      if (var1 == null) {
         var2 = this.getCorrespondingProperty().getType();
      }

      this.returnType = var2;
   }
}
