package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.load.java.components.TypeUsage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class RawSubstitution extends TypeSubstitution {
   public static final RawSubstitution INSTANCE = new RawSubstitution();
   private static final JavaTypeAttributes lowerTypeAttr = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null)
      .withFlexibility(JavaTypeFlexibility.FLEXIBLE_LOWER_BOUND);
   private static final JavaTypeAttributes upperTypeAttr = JavaTypeResolverKt.toAttributes$default(TypeUsage.COMMON, false, null, 3, null)
      .withFlexibility(JavaTypeFlexibility.FLEXIBLE_UPPER_BOUND);

   private RawSubstitution() {
   }

   private final Pair<SimpleType, Boolean> eraseInflexibleBasedOnClassDescriptor(SimpleType var1, ClassDescriptor var2, JavaTypeAttributes var3) {
      boolean var4 = var1.getConstructor().getParameters().isEmpty();
      Boolean var5 = false;
      if (var4) {
         return TuplesKt.to(var1, var5);
      } else {
         KotlinType var6 = var1;
         if (KotlinBuiltIns.isArray(var6)) {
            TypeProjection var15 = var1.getArguments().get(0);
            Variance var13 = var15.getProjectionKind();
            KotlinType var16 = var15.getType();
            Intrinsics.checkNotNullExpressionValue(var16, "componentTypeProjection.type");
            List var14 = CollectionsKt.listOf(new TypeProjectionImpl(var13, this.eraseType(var16)));
            KotlinTypeFactory var17 = KotlinTypeFactory.INSTANCE;
            return TuplesKt.to(
               KotlinTypeFactory.simpleType$default(var1.getAnnotations(), var1.getConstructor(), var14, var1.isMarkedNullable(), null, 16, null), var5
            );
         } else if (KotlinTypeKt.isError(var6)) {
            var1 = ErrorUtils.createErrorType(Intrinsics.stringPlus("Raw error type: ", var1.getConstructor()));
            Intrinsics.checkNotNullExpressionValue(var1, "createErrorType(\"Raw error type: ${type.constructor}\")");
            return TuplesKt.to(var1, var5);
         } else {
            MemberScope var18 = var2.getMemberScope(INSTANCE);
            Intrinsics.checkNotNullExpressionValue(var18, "declaration.getMemberScope(RawSubstitution)");
            KotlinTypeFactory var19 = KotlinTypeFactory.INSTANCE;
            Annotations var20 = var1.getAnnotations();
            TypeConstructor var7 = var2.getTypeConstructor();
            Intrinsics.checkNotNullExpressionValue(var7, "declaration.typeConstructor");
            List var8 = var2.getTypeConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var8, "declaration.typeConstructor.parameters");
            Iterable var9 = var8;
            Collection var21 = new ArrayList(CollectionsKt.collectionSizeOrDefault(var9, 10));

            for (TypeParameterDescriptor var22 : var9) {
               RawSubstitution var11 = INSTANCE;
               Intrinsics.checkNotNullExpressionValue(var22, "parameter");
               var21.add(computeProjection$default(var11, var22, var3, null, 4, null));
            }

            return TuplesKt.to(
               KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(
                  var20,
                  var7,
                  (List<? extends TypeProjection>)var21,
                  var1.isMarkedNullable(),
                  var18,
                  (Function1<? super KotlinTypeRefiner, ? extends SimpleType>)(
                     new Function1<KotlinTypeRefiner, SimpleType>(var2, var1, var3) {
                        final JavaTypeAttributes $attr;
                        final ClassDescriptor $declaration;
                        final SimpleType $type;

                        {
                           this.$declaration = var1;
                           this.$type = var2;
                           this.$attr = var3;
                        }

                        public final SimpleType invoke(KotlinTypeRefiner var1) {
                           Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
                           ClassDescriptor var2 = this.$declaration;
                           if (!(var2 instanceof ClassDescriptor)) {
                              var2 = null;
                           }

                           ClassId var4;
                           if (var2 == null) {
                              var4 = null;
                           } else {
                              var4 = DescriptorUtilsKt.getClassId(var2);
                           }

                           if (var4 == null) {
                              return null;
                           } else {
                              ClassDescriptor var3 = var1.findClassAcrossModuleDependencies(var4);
                              if (var3 == null) {
                                 return null;
                              } else {
                                 return Intrinsics.areEqual(var3, this.$declaration)
                                    ? null
                                    : RawSubstitution.INSTANCE.eraseInflexibleBasedOnClassDescriptor(this.$type, var3, this.$attr).getFirst();
                              }
                           }
                        }
                     }
                  )
               ),
               true
            );
         }
      }
   }

   private final KotlinType eraseType(KotlinType var1) {
      ClassifierDescriptor var4 = var1.getConstructor().getDeclarationDescriptor();
      if (var4 instanceof TypeParameterDescriptor) {
         var1 = this.eraseType(JavaTypeResolverKt.getErasedUpperBound$default((TypeParameterDescriptor)var4, null, null, 3, null));
      } else {
         if (!(var4 instanceof ClassDescriptor)) {
            throw (Throwable)(new IllegalStateException(Intrinsics.stringPlus("Unexpected declaration kind: ", var4).toString()));
         }

         ClassifierDescriptor var5 = FlexibleTypesKt.upperIfFlexible(var1).getConstructor().getDeclarationDescriptor();
         if (!(var5 instanceof ClassDescriptor)) {
            StringBuilder var10 = new StringBuilder();
            var10.append("For some reason declaration for upper bound is not a class but \"");
            var10.append(var5);
            var10.append("\" while for lower it's \"");
            var10.append(var4);
            var10.append('"');
            throw (Throwable)(new IllegalStateException(var10.toString().toString()));
         }

         Pair var6 = this.eraseInflexibleBasedOnClassDescriptor(FlexibleTypesKt.lowerIfFlexible(var1), (ClassDescriptor)var4, lowerTypeAttr);
         SimpleType var11 = (SimpleType)var6.component1();
         boolean var2 = (Boolean)var6.component2();
         Pair var12 = this.eraseInflexibleBasedOnClassDescriptor(FlexibleTypesKt.upperIfFlexible(var1), (ClassDescriptor)var5, upperTypeAttr);
         SimpleType var8 = (SimpleType)var12.component1();
         boolean var3 = (Boolean)var12.component2();
         UnwrappedType var9;
         if (!var2 && !var3) {
            KotlinTypeFactory var13 = KotlinTypeFactory.INSTANCE;
            var9 = KotlinTypeFactory.flexibleType(var11, var8);
         } else {
            var9 = new RawTypeImpl(var11, var8);
         }

         var1 = var9;
      }

      return var1;
   }

   public final TypeProjection computeProjection(TypeParameterDescriptor var1, JavaTypeAttributes var2, KotlinType var3) {
      Intrinsics.checkNotNullParameter(var1, "parameter");
      Intrinsics.checkNotNullParameter(var2, "attr");
      Intrinsics.checkNotNullParameter(var3, "erasedUpperBound");
      JavaTypeFlexibility var5 = var2.getFlexibility();
      int var4 = RawSubstitution.WhenMappings.$EnumSwitchMapping$0[var5.ordinal()];
      TypeProjection var6;
      if (var4 != 1) {
         if (var4 != 2 && var4 != 3) {
            throw new NoWhenBranchMatchedException();
         }

         if (!var1.getVariance().getAllowsOutPosition()) {
            var6 = new TypeProjectionImpl(Variance.INVARIANT, DescriptorUtilsKt.getBuiltIns(var1).getNothingType());
         } else {
            List var7 = var3.getConstructor().getParameters();
            Intrinsics.checkNotNullExpressionValue(var7, "erasedUpperBound.constructor.parameters");
            if (var7.isEmpty() ^ true) {
               var6 = new TypeProjectionImpl(Variance.OUT_VARIANCE, var3);
            } else {
               var6 = JavaTypeResolverKt.makeStarProjection(var1, var2);
            }
         }
      } else {
         var6 = new TypeProjectionImpl(Variance.INVARIANT, var3);
      }

      return var6;
   }

   public TypeProjectionImpl get(KotlinType var1) {
      Intrinsics.checkNotNullParameter(var1, "key");
      return new TypeProjectionImpl(this.eraseType(var1));
   }

   @Override
   public boolean isEmpty() {
      return false;
   }
}
