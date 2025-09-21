package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassConstructorDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class JavaClassConstructorDescriptor extends ClassConstructorDescriptorImpl implements JavaCallableMemberDescriptor {
   static final boolean $assertionsDisabled = false;
   private Boolean hasStableParameterNames;
   private Boolean hasSynthesizedParameterNames;

   protected JavaClassConstructorDescriptor(
      ClassDescriptor var1, JavaClassConstructorDescriptor var2, Annotations var3, boolean var4, CallableMemberDescriptor.Kind var5, SourceElement var6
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

      super(var1, var2, var3, var4, var5, var6);
      this.hasStableParameterNames = null;
      this.hasSynthesizedParameterNames = null;
   }

   public static JavaClassConstructorDescriptor createJavaConstructor(ClassDescriptor var0, Annotations var1, boolean var2, SourceElement var3) {
      if (var0 == null) {
         $$$reportNull$$$0(4);
      }

      if (var1 == null) {
         $$$reportNull$$$0(5);
      }

      if (var3 == null) {
         $$$reportNull$$$0(6);
      }

      return new JavaClassConstructorDescriptor(var0, null, var1, var2, CallableMemberDescriptor.Kind.DECLARATION, var3);
   }

   protected JavaClassConstructorDescriptor createDescriptor(
      ClassDescriptor var1, JavaClassConstructorDescriptor var2, CallableMemberDescriptor.Kind var3, SourceElement var4, Annotations var5
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(12);
      }

      if (var3 == null) {
         $$$reportNull$$$0(13);
      }

      if (var4 == null) {
         $$$reportNull$$$0(14);
      }

      if (var5 == null) {
         $$$reportNull$$$0(15);
      }

      return new JavaClassConstructorDescriptor(var1, var2, var5, this.isPrimary, var3, var4);
   }

   protected JavaClassConstructorDescriptor createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      if (var5 == null) {
         $$$reportNull$$$0(9);
      }

      if (var6 == null) {
         $$$reportNull$$$0(10);
      }

      if (var3 != CallableMemberDescriptor.Kind.DECLARATION && var3 != CallableMemberDescriptor.Kind.SYNTHESIZED) {
         StringBuilder var8 = new StringBuilder();
         var8.append("Attempt at creating a constructor that is not a declaration: \ncopy from: ");
         var8.append(this);
         var8.append("\n");
         var8.append("newOwner: ");
         var8.append(var1);
         var8.append("\n");
         var8.append("kind: ");
         var8.append(var3);
         throw new IllegalStateException(var8.toString());
      } else {
         JavaClassConstructorDescriptor var7 = this.createDescriptor((ClassDescriptor)var1, (JavaClassConstructorDescriptor)var2, var3, var6, var5);
         var7.setHasStableParameterNames(this.hasStableParameterNames());
         var7.setHasSynthesizedParameterNames(this.hasSynthesizedParameterNames());
         if (var7 == null) {
            $$$reportNull$$$0(11);
         }

         return var7;
      }
   }

   public JavaClassConstructorDescriptor enhance(
      KotlinType var1, List<ValueParameterData> var2, KotlinType var3, Pair<CallableDescriptor.UserDataKey<?>, ?> var4
   ) {
      if (var2 == null) {
         $$$reportNull$$$0(16);
      }

      if (var3 == null) {
         $$$reportNull$$$0(17);
      }

      JavaClassConstructorDescriptor var5 = this.createSubstitutedCopy(
         this.getContainingDeclaration(), null, this.getKind(), null, this.getAnnotations(), this.getSource()
      );
      ReceiverParameterDescriptor var6;
      if (var1 == null) {
         var6 = null;
      } else {
         var6 = DescriptorFactory.createExtensionReceiverParameterForCallable(var5, var1, Annotations.Companion.getEMPTY());
      }

      var5.initialize(
         var6,
         this.getDispatchReceiverParameter(),
         this.getTypeParameters(),
         UtilKt.copyValueParameters(var2, this.getValueParameters(), var5),
         var3,
         this.getModality(),
         this.getVisibility()
      );
      if (var4 != null) {
         var5.putInUserDataMap((CallableDescriptor.UserDataKey)var4.getFirst(), var4.getSecond());
      }

      if (var5 == null) {
         $$$reportNull$$$0(18);
      }

      return var5;
   }

   @Override
   public boolean hasStableParameterNames() {
      return this.hasStableParameterNames;
   }

   @Override
   public boolean hasSynthesizedParameterNames() {
      return this.hasSynthesizedParameterNames;
   }

   @Override
   public void setHasStableParameterNames(boolean var1) {
      this.hasStableParameterNames = var1;
   }

   @Override
   public void setHasSynthesizedParameterNames(boolean var1) {
      this.hasSynthesizedParameterNames = var1;
   }
}
