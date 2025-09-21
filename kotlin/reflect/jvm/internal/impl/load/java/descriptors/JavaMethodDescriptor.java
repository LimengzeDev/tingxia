package kotlin.reflect.jvm.internal.impl.load.java.descriptors;

import java.util.List;
import java.util.Map;
import kotlin.Pair;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.SimpleFunctionDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.util.OperatorChecks;

public class JavaMethodDescriptor extends SimpleFunctionDescriptorImpl implements JavaCallableMemberDescriptor {
   static final boolean $assertionsDisabled = false;
   public static final CallableDescriptor.UserDataKey<ValueParameterDescriptor> ORIGINAL_VALUE_PARAMETER_FOR_EXTENSION_RECEIVER = new CallableDescriptor.UserDataKey<ValueParameterDescriptor>() {
   };
   private final boolean isForRecordComponent;
   private JavaMethodDescriptor.ParameterNamesStatus parameterNamesStatus;

   protected JavaMethodDescriptor(
      DeclarationDescriptor var1,
      SimpleFunctionDescriptor var2,
      Annotations var3,
      Name var4,
      CallableMemberDescriptor.Kind var5,
      SourceElement var6,
      boolean var7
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

      if (var6 == null) {
         $$$reportNull$$$0(4);
      }

      super(var1, var2, var3, var4, var5, var6);
      this.parameterNamesStatus = null;
      this.isForRecordComponent = var7;
   }

   public static JavaMethodDescriptor createJavaMethod(DeclarationDescriptor var0, Annotations var1, Name var2, SourceElement var3, boolean var4) {
      if (var0 == null) {
         $$$reportNull$$$0(5);
      }

      if (var1 == null) {
         $$$reportNull$$$0(6);
      }

      if (var2 == null) {
         $$$reportNull$$$0(7);
      }

      if (var3 == null) {
         $$$reportNull$$$0(8);
      }

      return new JavaMethodDescriptor(var0, null, var1, var2, CallableMemberDescriptor.Kind.DECLARATION, var3, var4);
   }

   protected JavaMethodDescriptor createSubstitutedCopy(
      DeclarationDescriptor var1, FunctionDescriptor var2, CallableMemberDescriptor.Kind var3, Name var4, Annotations var5, SourceElement var6
   ) {
      if (var1 == null) {
         $$$reportNull$$$0(13);
      }

      if (var3 == null) {
         $$$reportNull$$$0(14);
      }

      if (var5 == null) {
         $$$reportNull$$$0(15);
      }

      if (var6 == null) {
         $$$reportNull$$$0(16);
      }

      SimpleFunctionDescriptor var8 = (SimpleFunctionDescriptor)var2;
      if (var4 == null) {
         var4 = this.getName();
      }

      JavaMethodDescriptor var7 = new JavaMethodDescriptor(var1, var8, var5, var4, var3, var6, this.isForRecordComponent);
      var7.setParameterNamesStatus(this.hasStableParameterNames(), this.hasSynthesizedParameterNames());
      return var7;
   }

   public JavaMethodDescriptor enhance(KotlinType var1, List<ValueParameterData> var2, KotlinType var3, Pair<CallableDescriptor.UserDataKey<?>, ?> var4) {
      if (var2 == null) {
         $$$reportNull$$$0(18);
      }

      if (var3 == null) {
         $$$reportNull$$$0(19);
      }

      var2 = UtilKt.copyValueParameters(var2, this.getValueParameters(), this);
      ReceiverParameterDescriptor var5;
      if (var1 == null) {
         var5 = null;
      } else {
         var5 = DescriptorFactory.createExtensionReceiverParameterForCallable(this, var1, Annotations.Companion.getEMPTY());
      }

      JavaMethodDescriptor var6 = (JavaMethodDescriptor)this.newCopyBuilder()
         .setValueParameters(var2)
         .setReturnType(var3)
         .setExtensionReceiverParameter(var5)
         .setDropOriginalInContainingParts()
         .setPreserveSourceElement()
         .build();
      if (var4 != null) {
         var6.putInUserDataMap((CallableDescriptor.UserDataKey)var4.getFirst(), var4.getSecond());
      }

      if (var6 == null) {
         $$$reportNull$$$0(20);
      }

      return var6;
   }

   @Override
   public boolean hasStableParameterNames() {
      return this.parameterNamesStatus.isStable;
   }

   @Override
   public boolean hasSynthesizedParameterNames() {
      return this.parameterNamesStatus.isSynthesized;
   }

   @Override
   public SimpleFunctionDescriptorImpl initialize(
      ReceiverParameterDescriptor var1,
      ReceiverParameterDescriptor var2,
      List<? extends TypeParameterDescriptor> var3,
      List<ValueParameterDescriptor> var4,
      KotlinType var5,
      Modality var6,
      DescriptorVisibility var7,
      Map<? extends CallableDescriptor.UserDataKey<?>, ?> var8
   ) {
      if (var3 == null) {
         $$$reportNull$$$0(9);
      }

      if (var4 == null) {
         $$$reportNull$$$0(10);
      }

      if (var7 == null) {
         $$$reportNull$$$0(11);
      }

      SimpleFunctionDescriptorImpl var9 = super.initialize(var1, var2, var3, var4, var5, var6, var7, var8);
      this.setOperator(OperatorChecks.INSTANCE.check(var9).isSuccess());
      if (var9 == null) {
         $$$reportNull$$$0(12);
      }

      return var9;
   }

   public void setParameterNamesStatus(boolean var1, boolean var2) {
      this.parameterNamesStatus = JavaMethodDescriptor.ParameterNamesStatus.get(var1, var2);
   }

   private static enum ParameterNamesStatus {
      NON_STABLE_DECLARED,
      NON_STABLE_SYNTHESIZED,
      STABLE_DECLARED,
      STABLE_SYNTHESIZED;

      private static final JavaMethodDescriptor.ParameterNamesStatus[] $VALUES;
      public final boolean isStable;
      public final boolean isSynthesized;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         JavaMethodDescriptor.ParameterNamesStatus var3 = new JavaMethodDescriptor.ParameterNamesStatus(false, false);
         NON_STABLE_DECLARED = var3;
         JavaMethodDescriptor.ParameterNamesStatus var1 = new JavaMethodDescriptor.ParameterNamesStatus(true, false);
         STABLE_DECLARED = var1;
         JavaMethodDescriptor.ParameterNamesStatus var0 = new JavaMethodDescriptor.ParameterNamesStatus(false, true);
         NON_STABLE_SYNTHESIZED = var0;
         JavaMethodDescriptor.ParameterNamesStatus var2 = new JavaMethodDescriptor.ParameterNamesStatus(true, true);
         STABLE_SYNTHESIZED = var2;
         $VALUES = new JavaMethodDescriptor.ParameterNamesStatus[]{var3, var1, var0, var2};
      }

      private ParameterNamesStatus(boolean var3, boolean var4) {
         this.isStable = var3;
         this.isSynthesized = var4;
      }

      public static JavaMethodDescriptor.ParameterNamesStatus get(boolean var0, boolean var1) {
         JavaMethodDescriptor.ParameterNamesStatus var2;
         if (var0) {
            if (var1) {
               var2 = STABLE_SYNTHESIZED;
            } else {
               var2 = STABLE_DECLARED;
            }
         } else if (var1) {
            var2 = NON_STABLE_SYNTHESIZED;
         } else {
            var2 = NON_STABLE_DECLARED;
         }

         if (var2 == null) {
            $$$reportNull$$$0(0);
         }

         return var2;
      }
   }
}
