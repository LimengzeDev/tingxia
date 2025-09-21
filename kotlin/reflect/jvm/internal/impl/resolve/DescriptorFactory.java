package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collections;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ReceiverParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ValueParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.receivers.ExtensionReceiver;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public class DescriptorFactory {
   public static PropertyGetterDescriptorImpl createDefaultGetter(PropertyDescriptor var0, Annotations var1) {
      if (var0 == null) {
         $$$reportNull$$$0(13);
      }

      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      return createGetter(var0, var1, true, false, false);
   }

   public static PropertySetterDescriptorImpl createDefaultSetter(PropertyDescriptor var0, Annotations var1, Annotations var2) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      if (var2 == null) {
         $$$reportNull$$$0(2);
      }

      return createSetter(var0, var1, var2, true, false, false, var0.getSource());
   }

   public static SimpleFunctionDescriptor createEnumValueOfMethod(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(24);
      }

      SimpleFunctionDescriptorImpl var1 = SimpleFunctionDescriptorImpl.create(
         var0, Annotations.Companion.getEMPTY(), StandardNames.ENUM_VALUE_OF, CallableMemberDescriptor.Kind.SYNTHESIZED, var0.getSource()
      );
      ValueParameterDescriptorImpl var2 = new ValueParameterDescriptorImpl(
         var1,
         null,
         0,
         Annotations.Companion.getEMPTY(),
         Name.identifier("value"),
         DescriptorUtilsKt.getBuiltIns(var0).getStringType(),
         false,
         false,
         false,
         null,
         var0.getSource()
      );
      SimpleFunctionDescriptorImpl var3 = var1.initialize(
         null, null, Collections.emptyList(), Collections.singletonList(var2), var0.getDefaultType(), Modality.FINAL, DescriptorVisibilities.PUBLIC
      );
      if (var3 == null) {
         $$$reportNull$$$0(25);
      }

      return var3;
   }

   public static SimpleFunctionDescriptor createEnumValuesMethod(ClassDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(22);
      }

      SimpleFunctionDescriptorImpl var1 = SimpleFunctionDescriptorImpl.create(
            var0, Annotations.Companion.getEMPTY(), StandardNames.ENUM_VALUES, CallableMemberDescriptor.Kind.SYNTHESIZED, var0.getSource()
         )
         .initialize(
            null,
            null,
            Collections.emptyList(),
            Collections.emptyList(),
            DescriptorUtilsKt.getBuiltIns(var0).getArrayType(Variance.INVARIANT, var0.getDefaultType()),
            Modality.FINAL,
            DescriptorVisibilities.PUBLIC
         );
      if (var1 == null) {
         $$$reportNull$$$0(23);
      }

      return var1;
   }

   public static ReceiverParameterDescriptor createExtensionReceiverParameterForCallable(CallableDescriptor var0, KotlinType var1, Annotations var2) {
      if (var0 == null) {
         $$$reportNull$$$0(29);
      }

      if (var2 == null) {
         $$$reportNull$$$0(30);
      }

      Object var3 = null;
      ReceiverParameterDescriptorImpl var4;
      if (var1 == null) {
         var4 = (ReceiverParameterDescriptorImpl)var3;
      } else {
         var4 = new ReceiverParameterDescriptorImpl(var0, new ExtensionReceiver(var0, var1, null), var2);
      }

      return var4;
   }

   public static PropertyGetterDescriptorImpl createGetter(PropertyDescriptor var0, Annotations var1, boolean var2, boolean var3, boolean var4) {
      if (var0 == null) {
         $$$reportNull$$$0(15);
      }

      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      return createGetter(var0, var1, var2, var3, var4, var0.getSource());
   }

   public static PropertyGetterDescriptorImpl createGetter(
      PropertyDescriptor var0, Annotations var1, boolean var2, boolean var3, boolean var4, SourceElement var5
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(17);
      }

      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      if (var5 == null) {
         $$$reportNull$$$0(19);
      }

      return new PropertyGetterDescriptorImpl(
         var0, var1, var0.getModality(), var0.getVisibility(), var2, var3, var4, CallableMemberDescriptor.Kind.DECLARATION, null, var5
      );
   }

   public static ClassConstructorDescriptorImpl createPrimaryConstructorForObject(ClassDescriptor var0, SourceElement var1) {
      if (var0 == null) {
         $$$reportNull$$$0(20);
      }

      if (var1 == null) {
         $$$reportNull$$$0(21);
      }

      return new DescriptorFactory.DefaultClassConstructorDescriptor(var0, var1, false);
   }

   public static PropertySetterDescriptorImpl createSetter(
      PropertyDescriptor var0, Annotations var1, Annotations var2, boolean var3, boolean var4, boolean var5, DescriptorVisibility var6, SourceElement var7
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

      if (var6 == null) {
         $$$reportNull$$$0(10);
      }

      if (var7 == null) {
         $$$reportNull$$$0(11);
      }

      PropertySetterDescriptorImpl var8 = new PropertySetterDescriptorImpl(
         var0, var1, var0.getModality(), var6, var3, var4, var5, CallableMemberDescriptor.Kind.DECLARATION, null, var7
      );
      var8.initialize(PropertySetterDescriptorImpl.createSetterParameter(var8, var0.getType(), var2));
      return var8;
   }

   public static PropertySetterDescriptorImpl createSetter(
      PropertyDescriptor var0, Annotations var1, Annotations var2, boolean var3, boolean var4, boolean var5, SourceElement var6
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      if (var2 == null) {
         $$$reportNull$$$0(5);
      }

      if (var6 == null) {
         $$$reportNull$$$0(6);
      }

      return createSetter(var0, var1, var2, var3, var4, var5, var0.getVisibility(), var6);
   }

   private static boolean isEnumSpecialMethod(FunctionDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(28);
      }

      boolean var1;
      if (var0.getKind() == CallableMemberDescriptor.Kind.SYNTHESIZED && DescriptorUtils.isEnumClass(var0.getContainingDeclaration())) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isEnumValueOfMethod(FunctionDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(27);
      }

      boolean var1;
      if (var0.getName().equals(StandardNames.ENUM_VALUE_OF) && isEnumSpecialMethod(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static boolean isEnumValuesMethod(FunctionDescriptor var0) {
      if (var0 == null) {
         $$$reportNull$$$0(26);
      }

      boolean var1;
      if (var0.getName().equals(StandardNames.ENUM_VALUES) && isEnumSpecialMethod(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static class DefaultClassConstructorDescriptor extends ClassConstructorDescriptorImpl {
      public DefaultClassConstructorDescriptor(ClassDescriptor var1, SourceElement var2, boolean var3) {
         if (var1 == null) {
            $$$reportNull$$$0(0);
         }

         if (var2 == null) {
            $$$reportNull$$$0(1);
         }

         super(var1, null, Annotations.Companion.getEMPTY(), true, CallableMemberDescriptor.Kind.DECLARATION, var2);
         this.initialize(Collections.emptyList(), DescriptorUtils.getDefaultConstructorVisibility(var1, var3));
      }
   }
}
