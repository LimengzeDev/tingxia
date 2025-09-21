package kotlin.reflect.jvm.internal.impl.types.typesApproximation;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutionKt;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class CapturedTypeApproximationKt {
   public static final ApproximationBounds<KotlinType> approximateCapturedTypes(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "type");
      if (FlexibleTypesKt.isFlexible(var0)) {
         ApproximationBounds var18 = approximateCapturedTypes(FlexibleTypesKt.lowerIfFlexible(var0));
         ApproximationBounds var15 = approximateCapturedTypes(FlexibleTypesKt.upperIfFlexible(var0));
         KotlinTypeFactory var23 = KotlinTypeFactory.INSTANCE;
         UnwrappedType var24 = TypeWithEnhancementKt.inheritEnhancement(
            KotlinTypeFactory.flexibleType(
               FlexibleTypesKt.lowerIfFlexible((KotlinType)var18.getLower()), FlexibleTypesKt.upperIfFlexible((KotlinType)var15.getLower())
            ),
            var0
         );
         KotlinTypeFactory var28 = KotlinTypeFactory.INSTANCE;
         return new ApproximationBounds<>(
            var24,
            TypeWithEnhancementKt.inheritEnhancement(
               KotlinTypeFactory.flexibleType(
                  FlexibleTypesKt.lowerIfFlexible((KotlinType)var18.getUpper()), FlexibleTypesKt.upperIfFlexible((KotlinType)var15.getUpper())
               ),
               var0
            )
         );
      } else {
         TypeConstructor var6 = var0.getConstructor();
         if (CapturedTypeConstructorKt.isCaptured(var0)) {
            TypeProjection var16 = ((CapturedTypeConstructor)var6).getProjection();
            KotlinType var13 = var16.getType();
            Intrinsics.checkNotNullExpressionValue(var13, "typeProjection.type");
            var13 = approximateCapturedTypes$makeNullableIfNeeded(var13, var0);
            Variance var22 = var16.getProjectionKind();
            int var10 = CapturedTypeApproximationKt.WhenMappings.$EnumSwitchMapping$0[var22.ordinal()];
            ApproximationBounds var8;
            if (var10 != 2) {
               if (var10 != 3) {
                  throw new AssertionError(Intrinsics.stringPlus("Only nontrivial projections should have been captured, not: ", var16));
               }

               SimpleType var17 = TypeUtilsKt.getBuiltIns(var0).getNothingType();
               Intrinsics.checkNotNullExpressionValue(var17, "type.builtIns.nothingType");
               var8 = new ApproximationBounds<>(approximateCapturedTypes$makeNullableIfNeeded(var17, var0), var13);
            } else {
               SimpleType var9 = TypeUtilsKt.getBuiltIns(var0).getNullableAnyType();
               Intrinsics.checkNotNullExpressionValue(var9, "type.builtIns.nullableAnyType");
               var8 = new ApproximationBounds<>(var13, var9);
            }

            return var8;
         } else if (!var0.getArguments().isEmpty() && var0.getArguments().size() == var6.getParameters().size()) {
            ArrayList var3 = new ArrayList();
            ArrayList var4 = new ArrayList();
            Iterable var5 = var0.getArguments();
            List var25 = var6.getParameters();
            Intrinsics.checkNotNullExpressionValue(var25, "typeConstructor.parameters");

            for (Pair var7 : CollectionsKt.zip(var5, var25)) {
               TypeProjection var26 = (TypeProjection)var7.component1();
               TypeParameterDescriptor var29 = (TypeParameterDescriptor)var7.component2();
               Intrinsics.checkNotNullExpressionValue(var29, "typeParameter");
               TypeArgument var30 = toTypeArgument(var26, var29);
               if (var26.isStarProjection()) {
                  var3.add(var30);
                  var4.add(var30);
               } else {
                  ApproximationBounds var31 = approximateProjection(var30);
                  TypeArgument var27 = (TypeArgument)var31.component1();
                  TypeArgument var32 = (TypeArgument)var31.component2();
                  var3.add(var27);
                  var4.add(var32);
               }
            }

            boolean var1;
            label71: {
               var5 = var3;
               boolean var2 = var5 instanceof Collection;
               var1 = true;
               if (!var2 || !((Collection)var5).isEmpty()) {
                  Iterator var21 = var5.iterator();

                  while (var21.hasNext()) {
                     if (((TypeArgument)var21.next()).isConsistent() ^ true) {
                        break label71;
                     }
                  }
               }

               var1 = false;
            }

            KotlinType var12;
            if (var1) {
               SimpleType var11 = TypeUtilsKt.getBuiltIns(var0).getNothingType();
               Intrinsics.checkNotNullExpressionValue(var11, "type.builtIns.nothingType");
               var12 = var11;
            } else {
               var12 = replaceTypeArguments(var0, var3);
            }

            return new ApproximationBounds<>(var12, replaceTypeArguments(var0, var4));
         } else {
            return new ApproximationBounds<>(var0, var0);
         }
      }
   }

   private static final KotlinType approximateCapturedTypes$makeNullableIfNeeded(KotlinType var0, KotlinType var1) {
      var0 = TypeUtils.makeNullableIfNeeded(var0, var1.isMarkedNullable());
      Intrinsics.checkNotNullExpressionValue(var0, "makeNullableIfNeeded(this, type.isMarkedNullable)");
      return var0;
   }

   public static final TypeProjection approximateCapturedTypesIfNecessary(TypeProjection var0, boolean var1) {
      if (var0 == null) {
         return null;
      } else if (var0.isStarProjection()) {
         return var0;
      } else {
         KotlinType var3 = var0.getType();
         Intrinsics.checkNotNullExpressionValue(var3, "typeProjection.type");
         if (!TypeUtils.contains(var3, <unrepresentable>.INSTANCE)) {
            return var0;
         } else {
            Variance var2 = var0.getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(var2, "typeProjection.projectionKind");
            if (var2 == Variance.OUT_VARIANCE) {
               return new TypeProjectionImpl(var2, approximateCapturedTypes(var3).getUpper());
            } else {
               return var1 ? new TypeProjectionImpl(var2, approximateCapturedTypes(var3).getLower()) : substituteCapturedTypesWithProjections(var0);
            }
         }
      }
   }

   private static final ApproximationBounds<TypeArgument> approximateProjection(TypeArgument var0) {
      ApproximationBounds var2 = approximateCapturedTypes(var0.getInProjection());
      KotlinType var1 = (KotlinType)var2.component1();
      KotlinType var5 = (KotlinType)var2.component2();
      ApproximationBounds var4 = approximateCapturedTypes(var0.getOutProjection());
      KotlinType var3 = (KotlinType)var4.component1();
      KotlinType var6 = (KotlinType)var4.component2();
      return new ApproximationBounds<>(new TypeArgument(var0.getTypeParameter(), var5, var3), new TypeArgument(var0.getTypeParameter(), var1, var6));
   }

   private static final KotlinType replaceTypeArguments(KotlinType var0, List<TypeArgument> var1) {
      var0.getArguments().size();
      var1.size();
      Iterable var2 = var1;
      Collection var3 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var2, 10));
      Iterator var4 = var2.iterator();

      while (var4.hasNext()) {
         var3.add(toTypeProjection((TypeArgument)var4.next()));
      }

      return TypeSubstitutionKt.replace$default(var0, (List)var3, null, null, 6, null);
   }

   private static final TypeProjection substituteCapturedTypesWithProjections(TypeProjection var0) {
      TypeSubstitutor var1 = TypeSubstitutor.create(
         new TypeConstructorSubstitution() {
            @Override
            public TypeProjection get(TypeConstructor var1) {
               Intrinsics.checkNotNullParameter(var1, "key");
               CapturedTypeConstructor var2;
               if (var1 instanceof CapturedTypeConstructor) {
                  var2 = (CapturedTypeConstructor)var1;
               } else {
                  var2 = null;
               }

               if (var2 == null) {
                  return null;
               } else {
                  return var2.getProjection().isStarProjection()
                     ? new TypeProjectionImpl(Variance.OUT_VARIANCE, var2.getProjection().getType())
                     : var2.getProjection();
               }
            }
         }
      );
      Intrinsics.checkNotNullExpressionValue(
         var1,
         "create(object : TypeConstructorSubstitution() {\n        override fun get(key: TypeConstructor): TypeProjection? {\n            val capturedTypeConstructor = key as? CapturedTypeConstructor ?: return null\n            if (capturedTypeConstructor.projection.isStarProjection) {\n                return TypeProjectionImpl(Variance.OUT_VARIANCE, capturedTypeConstructor.projection.type)\n            }\n            return capturedTypeConstructor.projection\n        }\n    })"
      );
      return var1.substituteWithoutApproximation(var0);
   }

   private static final TypeArgument toTypeArgument(TypeProjection var0, TypeParameterDescriptor var1) {
      Variance var3 = TypeSubstitutor.combine(var1.getVariance(), var0);
      int var2 = CapturedTypeApproximationKt.WhenMappings.$EnumSwitchMapping$0[var3.ordinal()];
      TypeArgument var5;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            SimpleType var8 = DescriptorUtilsKt.getBuiltIns(var1).getNothingType();
            Intrinsics.checkNotNullExpressionValue(var8, "typeParameter.builtIns.nothingType");
            KotlinType var9 = var8;
            KotlinType var4 = var0.getType();
            Intrinsics.checkNotNullExpressionValue(var4, "type");
            var5 = new TypeArgument(var1, var9, var4);
         } else {
            KotlinType var10 = var0.getType();
            Intrinsics.checkNotNullExpressionValue(var10, "type");
            SimpleType var6 = DescriptorUtilsKt.getBuiltIns(var1).getNullableAnyType();
            Intrinsics.checkNotNullExpressionValue(var6, "typeParameter.builtIns.nullableAnyType");
            var5 = new TypeArgument(var1, var10, var6);
         }
      } else {
         KotlinType var11 = var0.getType();
         Intrinsics.checkNotNullExpressionValue(var11, "type");
         KotlinType var7 = var0.getType();
         Intrinsics.checkNotNullExpressionValue(var7, "type");
         var5 = new TypeArgument(var1, var11, var7);
      }

      return var5;
   }

   private static final TypeProjection toTypeProjection(TypeArgument var0) {
      var0.isConsistent();
      TypeProjection var1;
      if (Intrinsics.areEqual(var0.getInProjection(), var0.getOutProjection()) || var0.getTypeParameter().getVariance() == Variance.IN_VARIANCE) {
         var1 = new TypeProjectionImpl(var0.getInProjection());
      } else if (KotlinBuiltIns.isNothing(var0.getInProjection()) && var0.getTypeParameter().getVariance() != Variance.IN_VARIANCE) {
         var1 = new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant(var0, Variance.OUT_VARIANCE), var0.getOutProjection());
      } else if (KotlinBuiltIns.isNullableAny(var0.getOutProjection())) {
         var1 = new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant(var0, Variance.IN_VARIANCE), var0.getInProjection());
      } else {
         var1 = new TypeProjectionImpl(toTypeProjection$removeProjectionIfRedundant(var0, Variance.OUT_VARIANCE), var0.getOutProjection());
      }

      return var1;
   }

   private static final Variance toTypeProjection$removeProjectionIfRedundant(TypeArgument var0, Variance var1) {
      Variance var2 = var1;
      if (var1 == var0.getTypeParameter().getVariance()) {
         var2 = Variance.INVARIANT;
      }

      return var2;
   }
}
