package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.List;
import java.util.Map;
import java.util.Objects;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.kotlin.MethodSignatureMappingKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;

public final class BuiltinMethodsWithDifferentJvmName extends SpecialGenericSignatures {
   public static final BuiltinMethodsWithDifferentJvmName INSTANCE = new BuiltinMethodsWithDifferentJvmName();

   private BuiltinMethodsWithDifferentJvmName() {
   }

   public final List<Name> getBuiltinFunctionNamesByJvmName(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "name");
      List var2 = SpecialGenericSignatures.Companion.getJVM_SHORT_NAME_TO_BUILTIN_SHORT_NAMES_MAP().get(var1);
      List var3 = var2;
      if (var2 == null) {
         var3 = CollectionsKt.emptyList();
      }

      return var3;
   }

   public final Name getJvmName(SimpleFunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      Map var2 = SpecialGenericSignatures.Companion.getSIGNATURE_TO_JVM_REPRESENTATION_NAME();
      String var3 = MethodSignatureMappingKt.computeJvmSignature(var1);
      return var3 == null ? null : (Name)var2.get(var3);
   }

   public final boolean getSameAsRenamedInJvmBuiltin(Name var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      return SpecialGenericSignatures.Companion.getORIGINAL_SHORT_NAMES().contains(var1);
   }

   public final boolean isBuiltinFunctionWithDifferentNameInJvm(SimpleFunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "functionDescriptor");
      boolean var3 = KotlinBuiltIns.isBuiltIn(var1);
      boolean var2 = true;
      if (!var3 || DescriptorUtilsKt.firstOverridden$default(var1, false, (Function1)(new Function1<CallableMemberDescriptor, Boolean>(var1) {
         final SimpleFunctionDescriptor $functionDescriptor;

         {
            this.$functionDescriptor = var1;
         }

         public final boolean invoke(CallableMemberDescriptor var1) {
            Intrinsics.checkNotNullParameter(var1, "it");
            Map var2 = SpecialGenericSignatures.Companion.getSIGNATURE_TO_JVM_REPRESENTATION_NAME();
            String var3 = MethodSignatureMappingKt.computeJvmSignature(this.$functionDescriptor);
            Objects.requireNonNull(var2, "null cannot be cast to non-null type kotlin.collections.Map<K, *>");
            return var2.containsKey(var3);
         }
      }), 1, null) == null) {
         var2 = false;
      }

      return var2;
   }

   public final boolean isRemoveAtByIndex(SimpleFunctionDescriptor var1) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      boolean var2;
      if (Intrinsics.areEqual(var1.getName().asString(), "removeAt")
         && Intrinsics.areEqual(
            MethodSignatureMappingKt.computeJvmSignature(var1), SpecialGenericSignatures.Companion.getREMOVE_AT_NAME_AND_SIGNATURE().getSignature()
         )) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }
}
