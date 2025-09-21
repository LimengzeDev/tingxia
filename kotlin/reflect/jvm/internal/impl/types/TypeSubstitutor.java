package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.CompositeAnnotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.FilteredAnnotations;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import kotlin.reflect.jvm.internal.impl.utils.ExceptionUtilsKt;

public class TypeSubstitutor {
   static final boolean $assertionsDisabled = false;
   public static final TypeSubstitutor EMPTY = create(TypeSubstitution.EMPTY);
   private final TypeSubstitution substitution;

   protected TypeSubstitutor(TypeSubstitution var1) {
      if (var1 == null) {
         $$$reportNull$$$0(7);
      }

      super();
      this.substitution = var1;
   }

   private static void assertRecursionDepth(int var0, TypeProjection var1, TypeSubstitution var2) {
      if (var0 > 100) {
         StringBuilder var3 = new StringBuilder();
         var3.append("Recursion too deep. Most likely infinite loop while substituting ");
         var3.append(safeToString(var1));
         var3.append("; substitution: ");
         var3.append(safeToString(var2));
         throw new IllegalStateException(var3.toString());
      }
   }

   public static Variance combine(Variance var0, TypeProjection var1) {
      if (var0 == null) {
         $$$reportNull$$$0(34);
      }

      if (var1 == null) {
         $$$reportNull$$$0(35);
      }

      if (var1.isStarProjection()) {
         var0 = Variance.OUT_VARIANCE;
         if (var0 == null) {
            $$$reportNull$$$0(36);
         }

         return var0;
      } else {
         return combine(var0, var1.getProjectionKind());
      }
   }

   public static Variance combine(Variance var0, Variance var1) {
      if (var0 == null) {
         $$$reportNull$$$0(37);
      }

      if (var1 == null) {
         $$$reportNull$$$0(38);
      }

      if (var0 == Variance.INVARIANT) {
         if (var1 == null) {
            $$$reportNull$$$0(39);
         }

         return var1;
      } else if (var1 == Variance.INVARIANT) {
         if (var0 == null) {
            $$$reportNull$$$0(40);
         }

         return var0;
      } else if (var0 == var1) {
         if (var1 == null) {
            $$$reportNull$$$0(41);
         }

         return var1;
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("Variance conflict: type parameter variance '");
         var2.append(var0);
         var2.append("' and ");
         var2.append("projection kind '");
         var2.append(var1);
         var2.append("' cannot be combined");
         throw new AssertionError(var2.toString());
      }
   }

   private static TypeSubstitutor.VarianceConflictType conflictType(Variance var0, Variance var1) {
      if (var0 == Variance.IN_VARIANCE && var1 == Variance.OUT_VARIANCE) {
         return TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION;
      } else {
         return var0 == Variance.OUT_VARIANCE && var1 == Variance.IN_VARIANCE
            ? TypeSubstitutor.VarianceConflictType.IN_IN_OUT_POSITION
            : TypeSubstitutor.VarianceConflictType.NO_CONFLICT;
      }
   }

   public static TypeSubstitutor create(KotlinType var0) {
      if (var0 == null) {
         $$$reportNull$$$0(6);
      }

      return create(TypeConstructorSubstitution.create(var0.getConstructor(), var0.getArguments()));
   }

   public static TypeSubstitutor create(TypeSubstitution var0) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      return new TypeSubstitutor(var0);
   }

   public static TypeSubstitutor createChainedSubstitutor(TypeSubstitution var0, TypeSubstitution var1) {
      if (var0 == null) {
         $$$reportNull$$$0(3);
      }

      if (var1 == null) {
         $$$reportNull$$$0(4);
      }

      return create(DisjointKeysUnionTypeSubstitution.create(var0, var1));
   }

   private static Annotations filterOutUnsafeVariance(Annotations var0) {
      if (var0 == null) {
         $$$reportNull$$$0(32);
      }

      if (!var0.hasAnnotation(StandardNames.FqNames.unsafeVariance)) {
         if (var0 == null) {
            $$$reportNull$$$0(33);
         }

         return var0;
      } else {
         return new FilteredAnnotations(var0, new Function1<FqName, Boolean>() {
            public Boolean invoke(FqName var1) {
               if (var1 == null) {
                  $$$reportNull$$$0(0);
               }

               return var1.equals(StandardNames.FqNames.unsafeVariance) ^ true;
            }
         });
      }
   }

   private static TypeProjection projectedTypeForConflictedTypeWithUnsafeVariance(
      KotlinType var0, TypeProjection var1, TypeParameterDescriptor var2, TypeProjection var3
   ) {
      if (var0 == null) {
         $$$reportNull$$$0(25);
      }

      if (var1 == null) {
         $$$reportNull$$$0(26);
      }

      if (var3 == null) {
         $$$reportNull$$$0(27);
      }

      if (!var0.getAnnotations().hasAnnotation(StandardNames.FqNames.unsafeVariance)) {
         if (var1 == null) {
            $$$reportNull$$$0(28);
         }

         return var1;
      } else {
         TypeConstructor var5 = var1.getType().getConstructor();
         if (!(var5 instanceof NewCapturedTypeConstructor)) {
            if (var1 == null) {
               $$$reportNull$$$0(29);
            }

            return var1;
         } else {
            TypeProjection var4 = ((NewCapturedTypeConstructor)var5).getProjection();
            Variance var6 = var4.getProjectionKind();
            if (conflictType(var3.getProjectionKind(), var6) == TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION) {
               return new TypeProjectionImpl(var4.getType());
            } else if (var2 == null) {
               if (var1 == null) {
                  $$$reportNull$$$0(30);
               }

               return var1;
            } else if (conflictType(var2.getVariance(), var6) == TypeSubstitutor.VarianceConflictType.OUT_IN_IN_POSITION) {
               return new TypeProjectionImpl(var4.getType());
            } else {
               if (var1 == null) {
                  $$$reportNull$$$0(31);
               }

               return var1;
            }
         }
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private static String safeToString(Object var0) {
      try {
         return var0.toString();
      } catch (Throwable var3) {
         if (!ExceptionUtilsKt.isProcessCanceledException(var3)) {
            var0 = new StringBuilder();
            var0.append("[Exception while computing toString(): ");
            var0.append(var3);
            var0.append("]");
            return var0.toString();
         } else {
            throw (RuntimeException)var3;
         }
      }
   }

   private TypeProjection substituteCompoundType(TypeProjection var1, int var2) throws TypeSubstitutor.SubstitutionException {
      KotlinType var3 = var1.getType();
      Variance var5 = var1.getProjectionKind();
      if (var3.getConstructor().getDeclarationDescriptor() instanceof TypeParameterDescriptor) {
         return var1;
      } else {
         KotlinType var6 = null;
         SimpleType var4 = SpecialTypesKt.getAbbreviation(var3);
         if (var4 != null) {
            var6 = this.replaceWithNonApproximatingSubstitution().substitute(var4, Variance.INVARIANT);
         }

         KotlinType var8 = TypeSubstitutionKt.replace(
            var3,
            this.substituteTypeArguments(var3.getConstructor().getParameters(), var3.getArguments(), var2),
            this.substitution.filterAnnotations(var3.getAnnotations())
         );
         var3 = var8;
         if (var8 instanceof SimpleType) {
            var3 = var8;
            if (var6 instanceof SimpleType) {
               var3 = SpecialTypesKt.withAbbreviation((SimpleType)var8, (SimpleType)var6);
            }
         }

         return new TypeProjectionImpl(var5, var3);
      }
   }

   private List<TypeProjection> substituteTypeArguments(List<TypeParameterDescriptor> var1, List<TypeProjection> var2, int var3) throws TypeSubstitutor.SubstitutionException {
      ArrayList var10 = new ArrayList(var1.size());
      int var4 = 0;

      boolean var5;
      for (var5 = false; var4 < var1.size(); var4++) {
         TypeParameterDescriptor var11 = (TypeParameterDescriptor)var1.get(var4);
         TypeProjection var9 = (TypeProjection)var2.get(var4);
         TypeProjection var8 = this.unsafeSubstitute(var9, var11, var3 + 1);
         int var6 = <unrepresentable>.$SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType[conflictType(
               var11.getVariance(), var8.getProjectionKind()
            )
            .ordinal()];
         Object var7;
         if (var6 == 1 || var6 == 2) {
            var7 = TypeUtils.makeStarProjection(var11);
         } else if (var6 != 3) {
            var7 = var8;
         } else {
            var7 = var8;
            if (var11.getVariance() != Variance.INVARIANT) {
               var7 = var8;
               if (!var8.isStarProjection()) {
                  var7 = new TypeProjectionImpl(Variance.INVARIANT, var8.getType());
               }
            }
         }

         if (var7 != var9) {
            var5 = true;
         }

         var10.add(var7);
      }

      return (List<TypeProjection>)(!var5 ? var2 : var10);
   }

   private TypeProjection unsafeSubstitute(TypeProjection var1, TypeParameterDescriptor var2, int var3) throws TypeSubstitutor.SubstitutionException {
      if (var1 == null) {
         $$$reportNull$$$0(18);
      }

      assertRecursionDepth(var3, var1, this.substitution);
      if (var1.isStarProjection()) {
         if (var1 == null) {
            $$$reportNull$$$0(19);
         }

         return var1;
      } else {
         KotlinType var6 = var1.getType();
         if (var6 instanceof TypeWithEnhancement) {
            TypeWithEnhancement var22 = (TypeWithEnhancement)var6;
            UnwrappedType var25 = var22.getOrigin();
            KotlinType var23 = var22.getEnhancement();
            TypeProjection var17 = this.unsafeSubstitute(new TypeProjectionImpl(var1.getProjectionKind(), var25), var2, var3 + 1);
            KotlinType var12 = this.substitute(var23, var1.getProjectionKind());
            UnwrappedType var13 = TypeWithEnhancementKt.wrapEnhancement(var17.getType().unwrap(), var12);
            return new TypeProjectionImpl(var17.getProjectionKind(), var13);
         } else if (!DynamicTypesKt.isDynamic(var6) && !(var6.unwrap() instanceof RawType)) {
            TypeProjection var4 = this.substitution.get(var6);
            if (var4 != null) {
               var4 = projectedTypeForConflictedTypeWithUnsafeVariance(var6, var4, var2, var1);
            } else {
               var4 = null;
            }

            Variance var5 = var1.getProjectionKind();
            if (var4 == null && FlexibleTypesKt.isFlexible(var6) && !TypeCapabilitiesKt.isCustomTypeVariable(var6)) {
               FlexibleType var21 = FlexibleTypesKt.asFlexibleType(var6);
               TypeProjectionImpl var26 = new TypeProjectionImpl(var5, var21.getLowerBound());
               TypeProjection var27 = this.unsafeSubstitute(var26, var2, ++var3);
               TypeProjection var24 = this.unsafeSubstitute(new TypeProjectionImpl(var5, var21.getUpperBound()), var2, var3);
               Variance var16 = var27.getProjectionKind();
               if (var27.getType() == var21.getLowerBound() && var24.getType() == var21.getUpperBound()) {
                  if (var1 == null) {
                     $$$reportNull$$$0(21);
                  }

                  return var1;
               } else {
                  return new TypeProjectionImpl(
                     var16, KotlinTypeFactory.flexibleType(TypeSubstitutionKt.asSimpleType(var27.getType()), TypeSubstitutionKt.asSimpleType(var24.getType()))
                  );
               }
            } else if (!KotlinBuiltIns.isNothing(var6) && !KotlinTypeKt.isError(var6)) {
               if (var4 != null) {
                  TypeSubstitutor.VarianceConflictType var7 = conflictType(var5, var4.getProjectionKind());
                  if (!CapturedTypeConstructorKt.isCaptured(var6)) {
                     var3 = <unrepresentable>.$SwitchMap$org$jetbrains$kotlin$types$TypeSubstitutor$VarianceConflictType[var7.ordinal()];
                     if (var3 == 1) {
                        throw new TypeSubstitutor.SubstitutionException("Out-projection in in-position");
                     }

                     if (var3 == 2) {
                        return new TypeProjectionImpl(Variance.OUT_VARIANCE, var6.getConstructor().getBuiltIns().getNullableAnyType());
                     }
                  }

                  CustomTypeVariable var9 = TypeCapabilitiesKt.getCustomTypeVariable(var6);
                  if (var4.isStarProjection()) {
                     if (var4 == null) {
                        $$$reportNull$$$0(23);
                     }

                     return var4;
                  } else {
                     KotlinType var10;
                     if (var9 != null) {
                        var10 = var9.substitutionResult(var4.getType());
                     } else {
                        var10 = TypeUtils.makeNullableIfNeeded(var4.getType(), var6.isMarkedNullable());
                     }

                     KotlinType var14 = var10;
                     if (!var6.getAnnotations().isEmpty()) {
                        Annotations var15 = filterOutUnsafeVariance(this.substitution.filterAnnotations(var6.getAnnotations()));
                        var14 = TypeUtilsKt.replaceAnnotations(var10, new CompositeAnnotations(var10.getAnnotations(), var15));
                     }

                     Variance var11 = var5;
                     if (var7 == TypeSubstitutor.VarianceConflictType.NO_CONFLICT) {
                        var11 = combine(var5, var4.getProjectionKind());
                     }

                     return new TypeProjectionImpl(var11, var14);
                  }
               } else {
                  var1 = this.substituteCompoundType(var1, var3);
                  if (var1 == null) {
                     $$$reportNull$$$0(24);
                  }

                  return var1;
               }
            } else {
               if (var1 == null) {
                  $$$reportNull$$$0(22);
               }

               return var1;
            }
         } else {
            if (var1 == null) {
               $$$reportNull$$$0(20);
            }

            return var1;
         }
      }
   }

   public TypeSubstitution getSubstitution() {
      TypeSubstitution var1 = this.substitution;
      if (var1 == null) {
         $$$reportNull$$$0(8);
      }

      return var1;
   }

   public boolean isEmpty() {
      return this.substitution.isEmpty();
   }

   public TypeSubstitutor replaceWithNonApproximatingSubstitution() {
      TypeSubstitution var1 = this.substitution;
      return var1 instanceof IndexedParametersSubstitution && var1.approximateContravariantCapturedTypes()
         ? new TypeSubstitutor(
            new IndexedParametersSubstitution(
               ((IndexedParametersSubstitution)this.substitution).getParameters(), ((IndexedParametersSubstitution)this.substitution).getArguments(), false
            )
         )
         : this;
   }

   public KotlinType safeSubstitute(KotlinType var1, Variance var2) {
      if (var1 == null) {
         $$$reportNull$$$0(9);
      }

      if (var2 == null) {
         $$$reportNull$$$0(10);
      }

      if (this.isEmpty()) {
         if (var1 == null) {
            $$$reportNull$$$0(11);
         }

         return var1;
      } else {
         try {
            TypeProjectionImpl var3 = new TypeProjectionImpl(var2, var1);
            var1 = this.unsafeSubstitute(var3, null, 0).getType();
         } catch (TypeSubstitutor.SubstitutionException var4) {
            SimpleType var5 = ErrorUtils.createErrorType(var4.getMessage());
            if (var5 == null) {
               $$$reportNull$$$0(13);
            }

            return var5;
         }

         if (var1 == null) {
            $$$reportNull$$$0(12);
         }

         return var1;
      }
   }

   public KotlinType substitute(KotlinType var1, Variance var2) {
      if (var1 == null) {
         $$$reportNull$$$0(14);
      }

      if (var2 == null) {
         $$$reportNull$$$0(15);
      }

      TypeProjection var3 = this.substitute(new TypeProjectionImpl(var2, this.getSubstitution().prepareTopLevelType(var1, var2)));
      if (var3 == null) {
         var1 = null;
      } else {
         var1 = var3.getType();
      }

      return var1;
   }

   public TypeProjection substitute(TypeProjection var1) {
      if (var1 == null) {
         $$$reportNull$$$0(16);
      }

      var1 = this.substituteWithoutApproximation(var1);
      return !this.substitution.approximateCapturedTypes() && !this.substitution.approximateContravariantCapturedTypes()
         ? var1
         : CapturedTypeApproximationKt.approximateCapturedTypesIfNecessary(var1, this.substitution.approximateContravariantCapturedTypes());
   }

   public TypeProjection substituteWithoutApproximation(TypeProjection var1) {
      if (var1 == null) {
         $$$reportNull$$$0(17);
      }

      if (this.isEmpty()) {
         return var1;
      } else {
         try {
            return this.unsafeSubstitute(var1, null, 0);
         } catch (TypeSubstitutor.SubstitutionException var2) {
            return null;
         }
      }
   }

   private static final class SubstitutionException extends Exception {
      public SubstitutionException(String var1) {
         super(var1);
      }
   }

   private static enum VarianceConflictType {
      IN_IN_OUT_POSITION,
      NO_CONFLICT,
      OUT_IN_IN_POSITION;
      private static final TypeSubstitutor.VarianceConflictType[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         TypeSubstitutor.VarianceConflictType var2 = new TypeSubstitutor.VarianceConflictType();
         NO_CONFLICT = var2;
         TypeSubstitutor.VarianceConflictType var0 = new TypeSubstitutor.VarianceConflictType();
         IN_IN_OUT_POSITION = var0;
         TypeSubstitutor.VarianceConflictType var1 = new TypeSubstitutor.VarianceConflictType();
         OUT_IN_IN_POSITION = var1;
         $VALUES = new TypeSubstitutor.VarianceConflictType[]{var2, var0, var1};
      }
   }
}
