package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class BuiltinMethodsWithSpecialGenericSignature extends SpecialGenericSignatures {
   public static final BuiltinMethodsWithSpecialGenericSignature INSTANCE = new BuiltinMethodsWithSpecialGenericSignature();

   private BuiltinMethodsWithSpecialGenericSignature() {
   }

   private final boolean getHasErasedValueParametersInJava(CallableMemberDescriptor var1) {
      return CollectionsKt.contains(
         SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SIGNATURES(), MethodSignatureMappingKt.computeJvmSignature(var1)
      );
   }

   @JvmStatic
   public static final FunctionDescriptor getOverriddenBuiltinFunctionWithErasedValueParametersInJava(FunctionDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "functionDescriptor");
      BuiltinMethodsWithSpecialGenericSignature var2 = INSTANCE;
      Name var1 = var0.getName();
      Intrinsics.checkNotNullExpressionValue(var1, "functionDescriptor.name");
      return !var2.getSameAsBuiltinMethodWithErasedValueParameters(var1)
         ? null
         : (FunctionDescriptor)DescriptorUtilsKt.firstOverridden$default(var0, false, <unrepresentable>.INSTANCE, 1, null);
   }

   @JvmStatic
   public static final SpecialGenericSignatures.SpecialSignatureInfo getSpecialSignatureInfo(CallableMemberDescriptor var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SHORT_NAMES().contains(var0.getName())) {
         return null;
      } else {
         var0 = DescriptorUtilsKt.firstOverridden$default(var0, false, <unrepresentable>.INSTANCE, 1, null);
         String var2;
         if (var0 == null) {
            var2 = null;
         } else {
            var2 = MethodSignatureMappingKt.computeJvmSignature(var0);
         }

         return var2 == null ? null : SpecialGenericSignatures.Companion.getSpecialSignatureInfo(var2);
      }
   }

   public final boolean getSameAsBuiltinMethodWithErasedValueParameters(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return SpecialGenericSignatures.Companion.getERASED_VALUE_PARAMETERS_SHORT_NAMES().contains(var1);
   }
}
