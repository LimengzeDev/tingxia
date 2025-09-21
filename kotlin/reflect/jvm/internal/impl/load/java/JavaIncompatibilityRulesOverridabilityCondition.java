package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.JvmType;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class JavaIncompatibilityRulesOverridabilityCondition implements ExternalOverridabilityCondition {
   public static final JavaIncompatibilityRulesOverridabilityCondition.Companion Companion = new JavaIncompatibilityRulesOverridabilityCondition.Companion(null);

   private final boolean isIncompatibleInAccordanceWithBuiltInOverridabilityRules(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3) {
      if (var1 instanceof CallableMemberDescriptor && var2 instanceof FunctionDescriptor && !KotlinBuiltIns.isBuiltIn(var2)) {
         BuiltinMethodsWithSpecialGenericSignature var7 = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
         FunctionDescriptor var6 = (FunctionDescriptor)var2;
         Name var9 = var6.getName();
         Intrinsics.checkNotNullExpressionValue(var9, "subDescriptor.name");
         if (!var7.getSameAsBuiltinMethodWithErasedValueParameters(var9)) {
            BuiltinMethodsWithDifferentJvmName var10 = BuiltinMethodsWithDifferentJvmName.INSTANCE;
            Name var15 = var6.getName();
            Intrinsics.checkNotNullExpressionValue(var15, "subDescriptor.name");
            if (!var10.getSameAsRenamedInJvmBuiltin(var15)) {
               return false;
            }
         }

         CallableMemberDescriptor var16 = SpecialBuiltinMembers.getOverriddenSpecialBuiltin((CallableMemberDescriptor)var1);
         boolean var5 = var6.isHiddenToOvercomeSignatureClash();
         boolean var4 = var1 instanceof FunctionDescriptor;
         FunctionDescriptor var11;
         if (var4) {
            var11 = (FunctionDescriptor)var1;
         } else {
            var11 = null;
         }

         Boolean var12;
         if (var11 == null) {
            var12 = null;
         } else {
            var12 = var11.isHiddenToOvercomeSignatureClash();
         }

         if (Intrinsics.areEqual(var5, var12) ^ true && (var16 == null || !var6.isHiddenToOvercomeSignatureClash())) {
            return true;
         }

         if (var3 instanceof JavaClassDescriptor
            && var6.getInitialSignatureDescriptor() == null
            && var16 != null
            && !SpecialBuiltinMembers.hasRealKotlinSuperClassWithOverrideOf(var3, var16)) {
            if (var16 instanceof FunctionDescriptor && var4) {
               BuiltinMethodsWithSpecialGenericSignature var13 = BuiltinMethodsWithSpecialGenericSignature.INSTANCE;
               if (BuiltinMethodsWithSpecialGenericSignature.getOverriddenBuiltinFunctionWithErasedValueParametersInJava((FunctionDescriptor)var16) != null) {
                  String var14 = MethodSignatureMappingKt.computeJvmDescriptor$default(var6, false, false, 2, null);
                  FunctionDescriptor var8 = ((FunctionDescriptor)var1).getOriginal();
                  Intrinsics.checkNotNullExpressionValue(var8, "superDescriptor.original");
                  if (Intrinsics.areEqual(var14, MethodSignatureMappingKt.computeJvmDescriptor$default(var8, false, false, 2, null))) {
                     return false;
                  }
               }
            }

            return true;
         }
      }

      return false;
   }

   @Override
   public ExternalOverridabilityCondition.Contract getContract() {
      return ExternalOverridabilityCondition.Contract.CONFLICTS_ONLY;
   }

   @Override
   public ExternalOverridabilityCondition.Result isOverridable(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3) {
      Intrinsics.checkNotNullParameter(var1, "superDescriptor");
      Intrinsics.checkNotNullParameter(var2, "subDescriptor");
      if (this.isIncompatibleInAccordanceWithBuiltInOverridabilityRules(var1, var2, var3)) {
         return ExternalOverridabilityCondition.Result.INCOMPATIBLE;
      } else {
         return Companion.doesJavaOverrideHaveIncompatibleValueParameterKinds(var1, var2)
            ? ExternalOverridabilityCondition.Result.INCOMPATIBLE
            : ExternalOverridabilityCondition.Result.UNKNOWN;
      }
   }

   public static final class Companion {
      private Companion() {
      }

      private final boolean isPrimitiveCompareTo(FunctionDescriptor var1) {
         int var2 = var1.getValueParameters().size();
         boolean var3 = true;
         if (var2 != 1) {
            return false;
         } else {
            DeclarationDescriptor var5 = var1.getContainingDeclaration();
            boolean var4 = var5 instanceof ClassDescriptor;
            Object var6 = null;
            ClassDescriptor var10;
            if (var4) {
               var10 = (ClassDescriptor)var5;
            } else {
               var10 = null;
            }

            if (var10 == null) {
               return false;
            } else {
               List var8 = var1.getValueParameters();
               Intrinsics.checkNotNullExpressionValue(var8, "f.valueParameters");
               ClassifierDescriptor var7 = CollectionsKt.<ValueParameterDescriptor>single(var8).getType().getConstructor().getDeclarationDescriptor();
               ClassDescriptor var9 = (ClassDescriptor)var6;
               if (var7 instanceof ClassDescriptor) {
                  var9 = (ClassDescriptor)var7;
               }

               if (var9 == null) {
                  return false;
               } else {
                  if (!KotlinBuiltIns.isPrimitiveClass(var10)
                     || !Intrinsics.areEqual(DescriptorUtilsKt.getFqNameSafe(var10), DescriptorUtilsKt.getFqNameSafe(var9))) {
                     var3 = false;
                  }

                  return var3;
               }
            }
         }
      }

      private final JvmType mapValueParameterType(FunctionDescriptor var1, ValueParameterDescriptor var2) {
         JvmType var4;
         if (!MethodSignatureMappingKt.forceSingleValueParameterBoxing(var1) && !this.isPrimitiveCompareTo(var1)) {
            KotlinType var5 = var2.getType();
            Intrinsics.checkNotNullExpressionValue(var5, "valueParameterDescriptor.type");
            var4 = MethodSignatureMappingKt.mapToJvmType(var5);
         } else {
            KotlinType var3 = var2.getType();
            Intrinsics.checkNotNullExpressionValue(var3, "valueParameterDescriptor.type");
            var4 = MethodSignatureMappingKt.mapToJvmType(TypeUtilsKt.makeNullable(var3));
         }

         return var4;
      }

      public final boolean doesJavaOverrideHaveIncompatibleValueParameterKinds(CallableDescriptor var1, CallableDescriptor var2) {
         Intrinsics.checkNotNullParameter(var1, "superDescriptor");
         Intrinsics.checkNotNullParameter(var2, "subDescriptor");
         if (var2 instanceof JavaMethodDescriptor && var1 instanceof FunctionDescriptor) {
            JavaMethodDescriptor var4 = (JavaMethodDescriptor)var2;
            var4.getValueParameters().size();
            FunctionDescriptor var8 = (FunctionDescriptor)var1;
            var8.getValueParameters().size();
            List var9 = var4.getOriginal().getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var9, "subDescriptor.original.valueParameters");
            Iterable var5 = var9;
            List var10 = var8.getOriginal().getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var10, "superDescriptor.original.valueParameters");

            for (Pair var6 : CollectionsKt.zip(var5, var10)) {
               ValueParameterDescriptor var11 = (ValueParameterDescriptor)var6.component1();
               ValueParameterDescriptor var13 = (ValueParameterDescriptor)var6.component2();
               FunctionDescriptor var7 = (FunctionDescriptor)var2;
               Intrinsics.checkNotNullExpressionValue(var11, "subParameter");
               boolean var3 = this.mapValueParameterType(var7, var11) instanceof JvmType.Primitive;
               Intrinsics.checkNotNullExpressionValue(var13, "superParameter");
               if (var3 != (this.mapValueParameterType(var8, var13) instanceof JvmType.Primitive)) {
                  return true;
               }
            }
         }

         return false;
      }
   }
}
