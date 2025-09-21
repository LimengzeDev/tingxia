package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstUtil;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyGetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertySetterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertyGetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.PropertySetterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement.TypeEnhancementKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class JavaPropertyDescriptor extends PropertyDescriptorImpl implements JavaCallableMemberDescriptor {
   private final boolean isStaticFinal;
   private final Pair<CallableDescriptor.UserDataKey<?>, ?> singleUserData;

   protected JavaPropertyDescriptor(
      DeclarationDescriptor var1,
      Annotations var2,
      Modality var3,
      DescriptorVisibility var4,
      boolean var5,
      Name var6,
      SourceElement var7,
      PropertyDescriptor var8,
      CallableMemberDescriptor.Kind var9,
      boolean var10,
      Pair<CallableDescriptor.UserDataKey<?>, ?> var11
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

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      if (var7 == null) {
         $$$reportNull$$$0(5);
      }

      if (var9 == null) {
         $$$reportNull$$$0(6);
      }

      super(var1, var8, var2, var3, var4, var5, var6, var9, var7, false, false, false, false, false, false);
      this.isStaticFinal = var10;
      this.singleUserData = var11;
   }

   public static JavaPropertyDescriptor create(
      DeclarationDescriptor var0, Annotations var1, Modality var2, DescriptorVisibility var3, boolean var4, Name var5, SourceElement var6, boolean var7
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

      return new JavaPropertyDescriptor(var0, var1, var2, var3, var4, var5, var6, null, CallableMemberDescriptor.Kind.DECLARATION, var7, null);
   }

   @Override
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
         $$$reportNull$$$0(13);
      }

      if (var2 == null) {
         $$$reportNull$$$0(14);
      }

      if (var3 == null) {
         $$$reportNull$$$0(15);
      }

      if (var5 == null) {
         $$$reportNull$$$0(16);
      }

      if (var6 == null) {
         $$$reportNull$$$0(17);
      }

      if (var7 == null) {
         $$$reportNull$$$0(18);
      }

      return new JavaPropertyDescriptor(var1, this.getAnnotations(), var2, var3, this.isVar(), var6, var7, var4, var5, this.isStaticFinal, this.singleUserData);
   }

   @Override
   public JavaCallableMemberDescriptor enhance(KotlinType var1, List<ValueParameterData> var2, KotlinType var3, Pair<CallableDescriptor.UserDataKey<?>, ?> var4) {
      if (var2 == null) {
         $$$reportNull$$$0(19);
      }

      if (var3 == null) {
         $$$reportNull$$$0(20);
      }

      PropertyDescriptor var15;
      if (this.getOriginal() == this) {
         var15 = null;
      } else {
         var15 = this.getOriginal();
      }

      JavaPropertyDescriptor var8 = new JavaPropertyDescriptor(
         this.getContainingDeclaration(),
         this.getAnnotations(),
         this.getModality(),
         this.getVisibility(),
         this.isVar(),
         this.getName(),
         this.getSource(),
         var15,
         this.getKind(),
         this.isStaticFinal,
         var4
      );
      PropertyGetterDescriptorImpl var9 = this.getGetter();
      PropertyGetterDescriptorImpl var19;
      if (var9 != null) {
         Annotations var11 = var9.getAnnotations();
         Modality var13 = var9.getModality();
         DescriptorVisibility var12 = var9.getVisibility();
         boolean var5 = var9.isDefault();
         boolean var6 = var9.isExternal();
         boolean var7 = var9.isInline();
         CallableMemberDescriptor.Kind var10 = this.getKind();
         PropertyGetterDescriptor var18;
         if (var15 == null) {
            var18 = null;
         } else {
            var18 = var15.getGetter();
         }

         var19 = new PropertyGetterDescriptorImpl(var8, var11, var13, var12, var5, var6, var7, var10, var18, var9.getSource());
         var19.setInitialSignatureDescriptor(var9.getInitialSignatureDescriptor());
         var19.initialize(var3);
      } else {
         var19 = null;
      }

      PropertySetterDescriptor var23 = this.getSetter();
      PropertySetterDescriptorImpl var17;
      if (var23 != null) {
         Annotations var25 = var23.getAnnotations();
         Modality var27 = var23.getModality();
         DescriptorVisibility var24 = var23.getVisibility();
         boolean var20 = var23.isDefault();
         boolean var22 = var23.isExternal();
         boolean var21 = var23.isInline();
         CallableMemberDescriptor.Kind var26 = this.getKind();
         PropertySetterDescriptor var16;
         if (var15 == null) {
            var16 = null;
         } else {
            var16 = var15.getSetter();
         }

         var17 = new PropertySetterDescriptorImpl(var8, var25, var27, var24, var20, var22, var21, var26, var16, var23.getSource());
         var17.setInitialSignatureDescriptor(var17.getInitialSignatureDescriptor());
         var17.initialize(var23.getValueParameters().get(0));
      } else {
         var17 = null;
      }

      var8.initialize(var19, var17, this.getBackingField(), this.getDelegateField());
      var8.setSetterProjectedOut(this.isSetterProjectedOut());
      if (this.compileTimeInitializer != null) {
         var8.setCompileTimeInitializer(this.compileTimeInitializer);
      }

      var8.setOverriddenDescriptors(this.getOverriddenDescriptors());
      ReceiverParameterDescriptor var14;
      if (var1 == null) {
         var14 = null;
      } else {
         var14 = DescriptorFactory.createExtensionReceiverParameterForCallable(this, var1, Annotations.Companion.getEMPTY());
      }

      var8.setType(var3, this.getTypeParameters(), this.getDispatchReceiverParameter(), var14);
      return var8;
   }

   @Override
   public <V> V getUserData(CallableDescriptor.UserDataKey<V> var1) {
      Pair var2 = this.singleUserData;
      return (V)(var2 != null && ((CallableDescriptor.UserDataKey)var2.getFirst()).equals(var1) ? this.singleUserData.getSecond() : null);
   }

   @Override
   public boolean hasSynthesizedParameterNames() {
      return false;
   }

   @Override
   public boolean isConst() {
      KotlinType var2 = this.getType();
      boolean var1;
      if (!this.isStaticFinal || !ConstUtil.canBeUsedForConstVal(var2) || TypeEnhancementKt.hasEnhancedNullability(var2) && !KotlinBuiltIns.isString(var2)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }
}
