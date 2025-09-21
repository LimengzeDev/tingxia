package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.AnnotationsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class TypeAliasExpander {
   public static final TypeAliasExpander.Companion Companion = new TypeAliasExpander.Companion(null);
   private static final TypeAliasExpander NON_REPORTING = new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.INSTANCE, false);
   private final TypeAliasExpansionReportStrategy reportStrategy;
   private final boolean shouldCheckBounds;

   public TypeAliasExpander(TypeAliasExpansionReportStrategy var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var1, "reportStrategy");
      super();
      this.reportStrategy = var1;
      this.shouldCheckBounds = var2;
   }

   private final void checkRepeatedAnnotations(Annotations var1, Annotations var2) {
      Iterable var3 = var1;
      Collection var4 = new HashSet();
      Iterator var7 = var3.iterator();

      while (var7.hasNext()) {
         var4.add(((AnnotationDescriptor)var7.next()).getFqName());
      }

      HashSet var5 = (HashSet)var4;

      for (AnnotationDescriptor var6 : var2) {
         if (var5.contains(var6.getFqName())) {
            this.reportStrategy.repeatedAnnotation(var6);
         }
      }
   }

   private final void checkTypeArgumentsSubstitution(KotlinType var1, KotlinType var2) {
      TypeSubstitutor var4 = TypeSubstitutor.create(var2);
      Intrinsics.checkNotNullExpressionValue(var4, "create(substitutedType)");
      Iterator var9 = var2.getArguments().iterator();

      for (int var3 = 0; var9.hasNext(); var3++) {
         Object var5 = var9.next();
         if (var3 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         TypeProjection var6 = (TypeProjection)var5;
         if (!var6.isStarProjection()) {
            var5 = var6.getType();
            Intrinsics.checkNotNullExpressionValue(var5, "substitutedArgument.type");
            if (!TypeUtilsKt.containsTypeAliasParameters((KotlinType)var5)) {
               TypeProjection var8 = var1.getArguments().get(var3);
               var5 = var1.getConstructor().getParameters().get(var3);
               if (this.shouldCheckBounds) {
                  TypeAliasExpansionReportStrategy var7 = this.reportStrategy;
                  KotlinType var13 = var8.getType();
                  Intrinsics.checkNotNullExpressionValue(var13, "unsubstitutedArgument.type");
                  KotlinType var12 = var6.getType();
                  Intrinsics.checkNotNullExpressionValue(var12, "substitutedArgument.type");
                  Intrinsics.checkNotNullExpressionValue(var5, "typeParameter");
                  var7.boundsViolationInSubstitution(var4, var13, var12, (TypeParameterDescriptor)var5);
               }
            }
         }
      }
   }

   private final DynamicType combineAnnotations(DynamicType var1, Annotations var2) {
      return var1.replaceAnnotations(this.createCombinedAnnotations(var1, var2));
   }

   private final SimpleType combineAnnotations(SimpleType var1, Annotations var2) {
      KotlinType var3 = var1;
      if (!KotlinTypeKt.isError(var3)) {
         var1 = TypeSubstitutionKt.replace$default(var1, null, this.createCombinedAnnotations(var3, var2), 1, null);
      }

      return var1;
   }

   private final SimpleType combineNullability(SimpleType var1, KotlinType var2) {
      var1 = TypeUtils.makeNullableIfNeeded(var1, var2.isMarkedNullable());
      Intrinsics.checkNotNullExpressionValue(var1, "makeNullableIfNeeded(this, fromType.isMarkedNullable)");
      return var1;
   }

   private final SimpleType combineNullabilityAndAnnotations(SimpleType var1, KotlinType var2) {
      return this.combineAnnotations(this.combineNullability(var1, var2), var2.getAnnotations());
   }

   private final SimpleType createAbbreviation(TypeAliasExpansion var1, Annotations var2, boolean var3) {
      KotlinTypeFactory var4 = KotlinTypeFactory.INSTANCE;
      TypeConstructor var5 = var1.getDescriptor().getTypeConstructor();
      Intrinsics.checkNotNullExpressionValue(var5, "descriptor.typeConstructor");
      return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(var2, var5, var1.getArguments(), var3, MemberScope.Empty.INSTANCE);
   }

   private final Annotations createCombinedAnnotations(KotlinType var1, Annotations var2) {
      return KotlinTypeKt.isError(var1) ? var1.getAnnotations() : AnnotationsKt.composeAnnotations(var2, var1.getAnnotations());
   }

   private final TypeProjection expandNonArgumentTypeProjection(TypeProjection var1, TypeAliasExpansion var2, int var3) {
      KotlinType var5 = var1.getType().unwrap();
      if (DynamicTypesKt.isDynamic(var5)) {
         return var1;
      } else {
         SimpleType var6 = TypeSubstitutionKt.asSimpleType(var5);
         KotlinType var7 = var6;
         TypeProjection var14 = var1;
         if (!KotlinTypeKt.isError(var7)) {
            if (!TypeUtilsKt.requiresTypeAliasExpansion(var7)) {
               var14 = var1;
            } else {
               TypeConstructor var15 = var6.getConstructor();
               ClassifierDescriptor var8 = var15.getDeclarationDescriptor();
               var15.getParameters().size();
               var6.getArguments().size();
               if (var8 instanceof TypeParameterDescriptor) {
                  var14 = var1;
               } else if (var8 instanceof TypeAliasDescriptor) {
                  TypeAliasDescriptor var18 = (TypeAliasDescriptor)var8;
                  if (var2.isRecursion(var18)) {
                     this.reportStrategy.recursiveTypeAlias(var18);
                     return new TypeProjectionImpl(
                        Variance.INVARIANT, ErrorUtils.createErrorType(Intrinsics.stringPlus("Recursive type alias: ", var18.getName()))
                     );
                  }

                  Iterable var9 = var6.getArguments();
                  Collection var19 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10));
                  int var4 = 0;

                  for (Object var10 : var9) {
                     if (var4 < 0) {
                        CollectionsKt.throwIndexOverflow();
                     }

                     var19.add(this.expandTypeProjection((TypeProjection)var10, var2, var15.getParameters().get(var4), var3 + 1));
                     var4++;
                  }

                  List var16 = (List)var19;
                  SimpleType var17 = this.expandRecursively(
                     TypeAliasExpansion.Companion.create(var2, var18, var16), var6.getAnnotations(), var6.isMarkedNullable(), var3 + 1, false
                  );
                  SimpleType var11 = this.substituteArguments(var6, var2, var3);
                  SimpleType var12;
                  if (DynamicTypesKt.isDynamic(var17)) {
                     var12 = var17;
                  } else {
                     var12 = SpecialTypesKt.withAbbreviation(var17, var11);
                  }

                  var14 = new TypeProjectionImpl(var1.getProjectionKind(), var12);
               } else {
                  KotlinType var13 = this.substituteArguments(var6, var2, var3);
                  this.checkTypeArgumentsSubstitution(var7, var13);
                  var14 = new TypeProjectionImpl(var1.getProjectionKind(), var13);
               }
            }
         }

         return var14;
      }
   }

   private final SimpleType expandRecursively(TypeAliasExpansion var1, Annotations var2, boolean var3, int var4, boolean var5) {
      TypeProjection var7 = this.expandTypeProjection(new TypeProjectionImpl(Variance.INVARIANT, var1.getDescriptor().getUnderlyingType()), var1, null, var4);
      KotlinType var6 = var7.getType();
      Intrinsics.checkNotNullExpressionValue(var6, "expandedProjection.type");
      SimpleType var8 = TypeSubstitutionKt.asSimpleType(var6);
      if (KotlinTypeKt.isError(var8)) {
         return var8;
      } else {
         var7.getProjectionKind();
         Variance var10 = Variance.INVARIANT;
         this.checkRepeatedAnnotations(var8.getAnnotations(), var2);
         SimpleType var11 = TypeUtils.makeNullableIfNeeded(this.combineAnnotations(var8, var2), var3);
         Intrinsics.checkNotNullExpressionValue(var11, "expandedType.combineAnnotations(annotations).let { TypeUtils.makeNullableIfNeeded(it, isNullable) }");
         SimpleType var9 = var11;
         if (var5) {
            var9 = SpecialTypesKt.withAbbreviation(var11, this.createAbbreviation(var1, var2, var3));
         }

         return var9;
      }
   }

   private final TypeProjection expandTypeProjection(TypeProjection var1, TypeAliasExpansion var2, TypeParameterDescriptor var3, int var4) {
      Companion.assertRecursionDepth(var4, var2.getDescriptor());
      if (var1.isStarProjection()) {
         Intrinsics.checkNotNull(var3);
         var1 = TypeUtils.makeStarProjection(var3);
         Intrinsics.checkNotNullExpressionValue(var1, "makeStarProjection(typeParameterDescriptor!!)");
         return var1;
      } else {
         KotlinType var7 = var1.getType();
         Intrinsics.checkNotNullExpressionValue(var7, "underlyingProjection.type");
         TypeProjection var5 = var2.getReplacement(var7.getConstructor());
         if (var5 == null) {
            return this.expandNonArgumentTypeProjection(var1, var2, var4);
         } else if (var5.isStarProjection()) {
            Intrinsics.checkNotNull(var3);
            var1 = TypeUtils.makeStarProjection(var3);
            Intrinsics.checkNotNullExpressionValue(var1, "makeStarProjection(typeParameterDescriptor!!)");
            return var1;
         } else {
            UnwrappedType var8 = var5.getType().unwrap();
            TypeAliasExpander var9 = this;
            Variance var14 = var5.getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(var14, "argument.projectionKind");
            Variance var10 = var1.getProjectionKind();
            Intrinsics.checkNotNullExpressionValue(var10, "underlyingProjection.projectionKind");
            if (var10 == var14) {
               var10 = var14;
            } else if (var10 == Variance.INVARIANT) {
               var10 = var14;
            } else if (var14 != Variance.INVARIANT) {
               var9.reportStrategy.conflictingProjection(var2.getDescriptor(), var3, var8);
               var10 = var14;
            }

            Variance var15;
            if (var3 == null) {
               var15 = null;
            } else {
               var15 = var3.getVariance();
            }

            Variance var6 = var15;
            if (var15 == null) {
               var6 = Variance.INVARIANT;
            }

            Intrinsics.checkNotNullExpressionValue(var6, "typeParameterDescriptor?.variance ?: Variance.INVARIANT");
            if (var6 != var10 && var6 != Variance.INVARIANT) {
               if (var10 == Variance.INVARIANT) {
                  var10 = Variance.INVARIANT;
               } else {
                  var9.reportStrategy.conflictingProjection(var2.getDescriptor(), var3, var8);
               }
            }

            this.checkRepeatedAnnotations(var7.getAnnotations(), var8.getAnnotations());
            UnwrappedType var13;
            if (var8 instanceof DynamicType) {
               var13 = this.combineAnnotations((DynamicType)var8, var7.getAnnotations());
            } else {
               var13 = this.combineNullabilityAndAnnotations(TypeSubstitutionKt.asSimpleType(var8), var7);
            }

            return new TypeProjectionImpl(var10, var13);
         }
      }
   }

   private final SimpleType substituteArguments(SimpleType var1, TypeAliasExpansion var2, int var3) {
      TypeConstructor var7 = var1.getConstructor();
      Iterable var5 = var1.getArguments();
      Collection var6 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var5, 10));
      Iterator var8 = var5.iterator();

      for (int var4 = 0; var8.hasNext(); var4++) {
         TypeProjection var10 = (TypeProjection)var8.next();
         if (var4 < 0) {
            CollectionsKt.throwIndexOverflow();
         }

         TypeProjection var9 = var10;
         var10 = this.expandTypeProjection(var9, var2, var7.getParameters().get(var4), var3 + 1);
         if (!var10.isStarProjection()) {
            var10 = new TypeProjectionImpl(var10.getProjectionKind(), TypeUtils.makeNullableIfNeeded(var10.getType(), var9.getType().isMarkedNullable()));
         }

         var6.add(var10);
      }

      return TypeSubstitutionKt.replace$default(var1, (List)var6, null, 2, null);
   }

   public final SimpleType expand(TypeAliasExpansion var1, Annotations var2) {
      Intrinsics.checkNotNullParameter(var1, "typeAliasExpansion");
      Intrinsics.checkNotNullParameter(var2, "annotations");
      return this.expandRecursively(var1, var2, false, 0, true);
   }

   public static final class Companion {
      private Companion() {
      }

      private final void assertRecursionDepth(int var1, TypeAliasDescriptor var2) {
         if (var1 > 100) {
            throw new AssertionError(Intrinsics.stringPlus("Too deep recursion while expanding type alias ", var2.getName()));
         }
      }
   }
}
