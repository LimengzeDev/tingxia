package kotlin.reflect.jvm.internal.impl.load.java;

import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ReceiverParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.descriptors.JavaMethodDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.resolve.ExternalOverridabilityCondition;
import kotlin.reflect.jvm.internal.impl.resolve.OverridingUtil;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt;

public final class ErasedOverridabilityCondition implements ExternalOverridabilityCondition {
   @Override
   public ExternalOverridabilityCondition.Contract getContract() {
      return ExternalOverridabilityCondition.Contract.SUCCESS_ONLY;
   }

   @Override
   public ExternalOverridabilityCondition.Result isOverridable(CallableDescriptor var1, CallableDescriptor var2, ClassDescriptor var3) {
      Intrinsics.checkNotNullParameter(var1, "superDescriptor");
      Intrinsics.checkNotNullParameter(var2, "subDescriptor");
      if (var2 instanceof JavaMethodDescriptor) {
         JavaMethodDescriptor var6 = (JavaMethodDescriptor)var2;
         List var12 = var6.getTypeParameters();
         Intrinsics.checkNotNullExpressionValue(var12, "subDescriptor.typeParameters");
         if (!(var12.isEmpty() ^ true)) {
            OverridingUtil.OverrideCompatibilityInfo var13 = OverridingUtil.getBasicOverridabilityProblem(var1, var2);
            Iterator var5 = null;
            OverridingUtil.OverrideCompatibilityInfo.Result var14;
            if (var13 == null) {
               var14 = null;
            } else {
               var14 = var13.getResult();
            }

            if (var14 != null) {
               return ExternalOverridabilityCondition.Result.UNKNOWN;
            }

            List var15 = var6.getValueParameters();
            Intrinsics.checkNotNullExpressionValue(var15, "subDescriptor.valueParameters");
            Sequence var7 = SequencesKt.map(CollectionsKt.asSequence(var15), <unrepresentable>.INSTANCE);
            KotlinType var16 = var6.getReturnType();
            Intrinsics.checkNotNull(var16);
            var7 = SequencesKt.plus(var7, var16);
            ReceiverParameterDescriptor var17 = var6.getExtensionReceiverParameter();
            KotlinType var18;
            if (var17 == null) {
               var18 = var5;
            } else {
               var18 = var17.getType();
            }

            var5 = SequencesKt.plus(var7, CollectionsKt.listOfNotNull(var18)).iterator();

            boolean var21;
            while (true) {
               if (!var5.hasNext()) {
                  var21 = false;
                  break;
               }

               KotlinType var19 = (KotlinType)var5.next();
               if (var19.getArguments().isEmpty() ^ true && !(var19.unwrap() instanceof RawTypeImpl)) {
                  var21 = true;
               } else {
                  var21 = false;
               }

               if (var21) {
                  var21 = true;
                  break;
               }
            }

            if (var21) {
               return ExternalOverridabilityCondition.Result.UNKNOWN;
            }

            CallableDescriptor var20 = var1.substitute(RawSubstitution.INSTANCE.buildSubstitutor());
            if (var20 == null) {
               return ExternalOverridabilityCondition.Result.UNKNOWN;
            }

            var1 = var20;
            if (var20 instanceof SimpleFunctionDescriptor) {
               SimpleFunctionDescriptor var24 = (SimpleFunctionDescriptor)var20;
               List var23 = var24.getTypeParameters();
               Intrinsics.checkNotNullExpressionValue(var23, "erasedSuper.typeParameters");
               var1 = var20;
               if (var23.isEmpty() ^ true) {
                  SimpleFunctionDescriptor var9 = var24.newCopyBuilder().setTypeParameters(CollectionsKt.emptyList()).build();
                  Intrinsics.checkNotNull(var9);
                  var1 = var9;
               }
            }

            OverridingUtil.OverrideCompatibilityInfo.Result var10 = OverridingUtil.DEFAULT
               .isOverridableByWithoutExternalConditions(var1, var2, false)
               .getResult();
            Intrinsics.checkNotNullExpressionValue(var10, "DEFAULT.isOverridableByWithoutExternalConditions(erasedSuper, subDescriptor, false).result");
            ExternalOverridabilityCondition.Result var11;
            if (ErasedOverridabilityCondition.WhenMappings.$EnumSwitchMapping$0[var10.ordinal()] == 1) {
               var11 = ExternalOverridabilityCondition.Result.OVERRIDABLE;
            } else {
               var11 = ExternalOverridabilityCondition.Result.UNKNOWN;
            }

            return var11;
         }
      }

      return ExternalOverridabilityCondition.Result.UNKNOWN;
   }
}
