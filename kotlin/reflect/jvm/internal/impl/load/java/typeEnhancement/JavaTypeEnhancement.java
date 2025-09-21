package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.JavaResolverSettings;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawTypeImpl;
import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.RawType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.TypeWithEnhancementKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;

public final class JavaTypeEnhancement {
   private final JavaResolverSettings javaResolverSettings;

   public JavaTypeEnhancement(JavaResolverSettings var1) {
      Intrinsics.checkNotNullParameter(var1, "javaResolverSettings");
      super();
      this.javaResolverSettings = var1;
   }

   private final KotlinType buildEnhancementByFlexibleTypeBounds(KotlinType var1, KotlinType var2) {
      var2 = TypeWithEnhancementKt.getEnhancement(var2);
      KotlinType var3 = TypeWithEnhancementKt.getEnhancement(var1);
      var1 = var3;
      if (var3 == null) {
         if (var2 == null) {
            return null;
         }

         var1 = var2;
      }

      if (var2 == null) {
         return var1;
      } else {
         KotlinTypeFactory var6 = KotlinTypeFactory.INSTANCE;
         return KotlinTypeFactory.flexibleType(FlexibleTypesKt.lowerIfFlexible(var1), FlexibleTypesKt.upperIfFlexible(var2));
      }
   }

   private final JavaTypeEnhancement.SimpleResult enhanceInflexible(
      SimpleType var1, Function1<? super Integer, JavaTypeQualifiers> var2, int var3, TypeComponentPosition var4, boolean var5
   ) {
      if (!TypeComponentPositionKt.shouldEnhance(var4) && var1.getArguments().isEmpty()) {
         return new JavaTypeEnhancement.SimpleResult(var1, 1, false);
      } else {
         ClassifierDescriptor var10 = var1.getConstructor().getDeclarationDescriptor();
         if (var10 == null) {
            return new JavaTypeEnhancement.SimpleResult(var1, 1, false);
         } else {
            JavaTypeQualifiers var11 = (JavaTypeQualifiers)var2.invoke(var3);
            EnhancementResult var32 = TypeEnhancementKt.access$enhanceMutability(var10, var11, var4);
            ClassifierDescriptor var14 = (ClassifierDescriptor)var32.component1();
            Annotations var13 = var32.component2();
            TypeConstructor var12 = var14.getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(var12, "enhancedClassifier.typeConstructor");
            int var8 = var3 + 1;
            boolean var6;
            if (var13 != null) {
               var6 = 1;
            } else {
               var6 = 0;
            }

            Iterable var33 = var1.getArguments();
            Collection var15 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var33, 10));
            Iterator var16 = var33.iterator();
            int var7 = 0;
            boolean var9 = (boolean)var6;

            while (var16.hasNext()) {
               var10 = (ClassifierDescriptor)var16.next();
               if (var7 < 0) {
                  CollectionsKt.throwIndexOverflow();
               }

               TypeProjection var35 = (TypeProjection)var10;
               TypeProjection var36;
               if (var35.isStarProjection()) {
                  if (((JavaTypeQualifiers)var2.invoke(var8)).getNullability() == NullabilityQualifier.NOT_NULL && !var5) {
                     KotlinType var17 = TypeUtilsKt.makeNotNullable(var35.getType().unwrap());
                     Variance var37 = var35.getProjectionKind();
                     Intrinsics.checkNotNullExpressionValue(var37, "arg.projectionKind");
                     var36 = TypeUtilsKt.createProjection(var17, var37, var12.getParameters().get(var7));
                  } else {
                     var36 = TypeUtils.makeStarProjection(var14.getTypeConstructor().getParameters().get(var7));
                     Intrinsics.checkNotNullExpressionValue(
                        var36,
                        "{\n                    TypeUtils.makeStarProjection(enhancedClassifier.typeConstructor.parameters[localArgIndex])\n                }"
                     );
                  }

                  var6 = var8 + 1;
               } else {
                  JavaTypeEnhancement.Result var41 = this.enhancePossiblyFlexible(var35.getType().unwrap(), var2, var8);
                  boolean var27;
                  if (!var9 && !var41.getWereChanges()) {
                     var27 = false;
                  } else {
                     var27 = true;
                  }

                  var8 += var41.getSubtreeSize();
                  KotlinType var42 = var41.getType();
                  Variance var38 = var35.getProjectionKind();
                  Intrinsics.checkNotNullExpressionValue(var38, "arg.projectionKind");
                  var36 = TypeUtilsKt.createProjection(var42, var38, var12.getParameters().get(var7));
                  var9 = var27;
                  var6 = var8;
               }

               var15.add(var36);
               var7++;
               var8 = var6;
            }

            List var19 = (List)var15;
            EnhancementResult var22 = TypeEnhancementKt.access$getEnhancedNullability(var1, var11, var4);
            var5 = (Boolean)var22.component1();
            Annotations var39 = var22.component2();
            boolean var28;
            if (!var9 && var39 == null) {
               var28 = false;
            } else {
               var28 = true;
            }

            var7 = var8 - var3;
            if (!var28) {
               return new JavaTypeEnhancement.SimpleResult(var1, var7, false);
            } else {
               var28 = false;
               Annotations var23 = TypeEnhancementKt.access$compositeAnnotationsOrSingle(
                  CollectionsKt.listOfNotNull(new Annotations[]{var1.getAnnotations(), var13, var39})
               );
               KotlinTypeFactory var40 = KotlinTypeFactory.INSTANCE;
               SimpleType var24 = KotlinTypeFactory.simpleType$default(var23, var12, var19, var5, null, 16, null);
               SimpleType var20 = var24;
               if (var11.isNotNullTypeParameter()) {
                  var20 = this.notNullTypeParameter(var24);
               }

               boolean var21 = var28;
               if (var39 != null) {
                  var21 = var28;
                  if (var11.isNullabilityQualifierForWarning()) {
                     var21 = true;
                  }
               }

               UnwrappedType var18;
               if (var21) {
                  var18 = TypeWithEnhancementKt.wrapEnhancement(var1, var20);
               } else {
                  var18 = var20;
               }

               return new JavaTypeEnhancement.SimpleResult((SimpleType)var18, var7, true);
            }
         }
      }
   }

   private final JavaTypeEnhancement.Result enhancePossiblyFlexible(UnwrappedType var1, Function1<? super Integer, JavaTypeQualifiers> var2, int var3) {
      KotlinType var6 = var1;
      boolean var5 = KotlinTypeKt.isError(var6);
      boolean var4 = false;
      if (var5) {
         return new JavaTypeEnhancement.Result(var6, 1, false);
      } else {
         JavaTypeEnhancement.Result var11;
         if (var1 instanceof FlexibleType) {
            var5 = var1 instanceof RawType;
            FlexibleType var7 = (FlexibleType)var1;
            JavaTypeEnhancement.SimpleResult var14 = this.enhanceInflexible(var7.getLowerBound(), var2, var3, TypeComponentPosition.FLEXIBLE_LOWER, var5);
            JavaTypeEnhancement.SimpleResult var8 = this.enhanceInflexible(var7.getUpperBound(), var2, var3, TypeComponentPosition.FLEXIBLE_UPPER, var5);
            var14.getSubtreeSize();
            var8.getSubtreeSize();
            if (var14.getWereChanges() || var8.getWereChanges()) {
               var4 = true;
            }

            KotlinType var15 = this.buildEnhancementByFlexibleTypeBounds(var14.getType(), var8.getType());
            UnwrappedType var12 = var1;
            if (var4) {
               if (var1 instanceof RawTypeImpl) {
                  var1 = new RawTypeImpl(var14.getType(), var8.getType());
               } else {
                  KotlinTypeFactory var10 = KotlinTypeFactory.INSTANCE;
                  var1 = KotlinTypeFactory.flexibleType(var14.getType(), var8.getType());
               }

               var12 = TypeWithEnhancementKt.wrapEnhancement(var1, var15);
            }

            var11 = new JavaTypeEnhancement.Result(var12, var14.getSubtreeSize(), var4);
         } else {
            if (!(var1 instanceof SimpleType)) {
               throw new NoWhenBranchMatchedException();
            }

            var11 = enhanceInflexible$default(this, (SimpleType)var1, var2, var3, TypeComponentPosition.INFLEXIBLE, false, 8, null);
         }

         return var11;
      }
   }

   private final SimpleType notNullTypeParameter(SimpleType var1) {
      if (this.javaResolverSettings.getCorrectNullabilityForNotNullTypeParameter()) {
         var1 = SpecialTypesKt.makeSimpleTypeDefinitelyNotNullOrNotNull(var1, true);
      } else {
         var1 = new NotNullTypeParameter(var1);
      }

      return var1;
   }

   public final KotlinType enhance(KotlinType var1, Function1<? super Integer, JavaTypeQualifiers> var2) {
      Intrinsics.checkNotNullParameter(var1, "<this>");
      Intrinsics.checkNotNullParameter(var2, "qualifiers");
      return this.enhancePossiblyFlexible(var1.unwrap(), var2, 0).getTypeIfChanged();
   }

   private static class Result {
      private final int subtreeSize;
      private final KotlinType type;
      private final boolean wereChanges;

      public Result(KotlinType var1, int var2, boolean var3) {
         Intrinsics.checkNotNullParameter(var1, "type");
         super();
         this.type = var1;
         this.subtreeSize = var2;
         this.wereChanges = var3;
      }

      public final int getSubtreeSize() {
         return this.subtreeSize;
      }

      public KotlinType getType() {
         return this.type;
      }

      public final KotlinType getTypeIfChanged() {
         KotlinType var1 = this.getType();
         if (!this.getWereChanges()) {
            var1 = null;
         }

         return var1;
      }

      public final boolean getWereChanges() {
         return this.wereChanges;
      }
   }

   private static final class SimpleResult extends JavaTypeEnhancement.Result {
      private final SimpleType type;

      public SimpleResult(SimpleType var1, int var2, boolean var3) {
         Intrinsics.checkNotNullParameter(var1, "type");
         super(var1, var2, var3);
         this.type = var1;
      }

      public SimpleType getType() {
         return this.type;
      }
   }
}
