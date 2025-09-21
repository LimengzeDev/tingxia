package kotlin.reflect.jvm.internal.impl.types;

import java.util.List;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeAliasDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleAwareClassDescriptorKt;
import kotlin.reflect.jvm.internal.impl.resolve.constants.IntegerLiteralTypeConstructor;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class KotlinTypeFactory {
   private static final Function1<KotlinTypeRefiner, SimpleType> EMPTY_REFINED_TYPE_FACTORY = <unrepresentable>.INSTANCE;
   public static final KotlinTypeFactory INSTANCE = new KotlinTypeFactory();

   private KotlinTypeFactory() {
   }

   @JvmStatic
   public static final SimpleType computeExpandedType(TypeAliasDescriptor var0, List<? extends TypeProjection> var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "arguments");
      return new TypeAliasExpander(TypeAliasExpansionReportStrategy.DO_NOTHING.INSTANCE, false)
         .expand(TypeAliasExpansion.Companion.create(null, var0, var1), Annotations.Companion.getEMPTY());
   }

   private final MemberScope computeMemberScope(TypeConstructor var1, List<? extends TypeProjection> var2, KotlinTypeRefiner var3) {
      ClassifierDescriptor var5 = var1.getDeclarationDescriptor();
      MemberScope var6;
      if (var5 instanceof TypeParameterDescriptor) {
         var6 = ((TypeParameterDescriptor)var5).getDefaultType().getMemberScope();
      } else if (var5 instanceof ClassDescriptor) {
         KotlinTypeRefiner var4 = var3;
         if (var3 == null) {
            var4 = DescriptorUtilsKt.getKotlinTypeRefiner(DescriptorUtilsKt.getModule(var5));
         }

         if (var2.isEmpty()) {
            var6 = ModuleAwareClassDescriptorKt.getRefinedUnsubstitutedMemberScopeIfPossible((ClassDescriptor)var5, var4);
         } else {
            var6 = ModuleAwareClassDescriptorKt.getRefinedMemberScopeIfPossible(
               (ClassDescriptor)var5, TypeConstructorSubstitution.Companion.create(var1, var2), var4
            );
         }
      } else {
         if (!(var5 instanceof TypeAliasDescriptor)) {
            if (var1 instanceof IntersectionTypeConstructor) {
               return ((IntersectionTypeConstructor)var1).createScopeForKotlinType();
            }

            StringBuilder var7 = new StringBuilder();
            var7.append("Unsupported classifier: ");
            var7.append(var5);
            var7.append(" for constructor: ");
            var7.append(var1);
            throw new IllegalStateException(var7.toString());
         }

         var6 = ErrorUtils.createErrorScope(Intrinsics.stringPlus("Scope for abbreviation: ", ((TypeAliasDescriptor)var5).getName()), true);
         Intrinsics.checkNotNullExpressionValue(var6, "createErrorScope(\"Scope for abbreviation: ${descriptor.name}\", true)");
      }

      return var6;
   }

   @JvmStatic
   public static final UnwrappedType flexibleType(SimpleType var0, SimpleType var1) {
      Intrinsics.checkNotNullParameter(var0, "lowerBound");
      Intrinsics.checkNotNullParameter(var1, "upperBound");
      return Intrinsics.areEqual(var0, var1) ? var0 : new FlexibleTypeImpl(var0, var1);
   }

   @JvmStatic
   public static final SimpleType integerLiteralType(Annotations var0, IntegerLiteralTypeConstructor var1, boolean var2) {
      Intrinsics.checkNotNullParameter(var0, "annotations");
      Intrinsics.checkNotNullParameter(var1, "constructor");
      TypeConstructor var4 = var1;
      List var5 = CollectionsKt.emptyList();
      MemberScope var3 = ErrorUtils.createErrorScope("Scope for integer literal type", true);
      Intrinsics.checkNotNullExpressionValue(var3, "createErrorScope(\"Scope for integer literal type\", true)");
      return simpleTypeWithNonTrivialMemberScope(var0, var4, var5, var2, var3);
   }

   private final KotlinTypeFactory.ExpandedTypeOrRefinedConstructor refineConstructor(
      TypeConstructor var1, KotlinTypeRefiner var2, List<? extends TypeProjection> var3
   ) {
      ClassifierDescriptor var4 = var1.getDeclarationDescriptor();
      ClassifierDescriptor var5;
      if (var4 == null) {
         var5 = null;
      } else {
         var5 = var2.refineDescriptor(var4);
      }

      if (var5 == null) {
         return null;
      } else if (var5 instanceof TypeAliasDescriptor) {
         return new KotlinTypeFactory.ExpandedTypeOrRefinedConstructor(computeExpandedType((TypeAliasDescriptor)var5, var3), null);
      } else {
         var1 = var5.getTypeConstructor().refine(var2);
         Intrinsics.checkNotNullExpressionValue(var1, "descriptor.typeConstructor.refine(kotlinTypeRefiner)");
         return new KotlinTypeFactory.ExpandedTypeOrRefinedConstructor(null, var1);
      }
   }

   @JvmStatic
   public static final SimpleType simpleNotNullType(Annotations var0, ClassDescriptor var1, List<? extends TypeProjection> var2) {
      Intrinsics.checkNotNullParameter(var0, "annotations");
      Intrinsics.checkNotNullParameter(var1, "descriptor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      TypeConstructor var3 = var1.getTypeConstructor();
      Intrinsics.checkNotNullExpressionValue(var3, "descriptor.typeConstructor");
      return simpleType$default(var0, var3, var2, false, null, 16, null);
   }

   @JvmStatic
   public static final SimpleType simpleType(Annotations var0, TypeConstructor var1, List<? extends TypeProjection> var2, boolean var3, KotlinTypeRefiner var4) {
      Intrinsics.checkNotNullParameter(var0, "annotations");
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      if (var0.isEmpty() && var2.isEmpty() && !var3 && var1.getDeclarationDescriptor() != null) {
         ClassifierDescriptor var5 = var1.getDeclarationDescriptor();
         Intrinsics.checkNotNull(var5);
         SimpleType var6 = var5.getDefaultType();
         Intrinsics.checkNotNullExpressionValue(var6, "constructor.declarationDescriptor!!.defaultType");
         return var6;
      } else {
         return simpleTypeWithNonTrivialMemberScope(
            var0,
            var1,
            var2,
            var3,
            INSTANCE.computeMemberScope(var1, var2, var4),
            (Function1<? super KotlinTypeRefiner, ? extends SimpleType>)(
               new Function1<KotlinTypeRefiner, SimpleType>(var1, var2, var0, var3) {
                  final Annotations $annotations;
                  final List<TypeProjection> $arguments;
                  final TypeConstructor $constructor;
                  final boolean $nullable;

                  {
                     this.$constructor = var1;
                     this.$arguments = var2;
                     this.$annotations = var3;
                     this.$nullable = var4;
                  }

                  public final SimpleType invoke(KotlinTypeRefiner var1) {
                     Intrinsics.checkNotNullParameter(var1, "refiner");
                     KotlinTypeFactory.ExpandedTypeOrRefinedConstructor var2 = KotlinTypeFactory.INSTANCE
                        .refineConstructor(this.$constructor, var1, this.$arguments);
                     if (var2 == null) {
                        return null;
                     } else {
                        SimpleType var3 = var2.getExpandedType();
                        if (var3 == null) {
                           KotlinTypeFactory var5 = KotlinTypeFactory.INSTANCE;
                           Annotations var6 = this.$annotations;
                           TypeConstructor var4 = var2.getRefinedConstructor();
                           Intrinsics.checkNotNull(var4);
                           return KotlinTypeFactory.simpleType(var6, var4, this.$arguments, this.$nullable, var1);
                        } else {
                           return var3;
                        }
                     }
                  }
               }
            )
         );
      }
   }

   @JvmStatic
   public static final SimpleType simpleTypeWithNonTrivialMemberScope(
      Annotations var0, TypeConstructor var1, List<? extends TypeProjection> var2, boolean var3, MemberScope var4
   ) {
      Intrinsics.checkNotNullParameter(var0, "annotations");
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      Intrinsics.checkNotNullParameter(var4, "memberScope");
      SimpleTypeImpl var6 = new SimpleTypeImpl(
         var1,
         var2,
         var3,
         var4,
         (Function1<? super KotlinTypeRefiner, ? extends SimpleType>)(new Function1<KotlinTypeRefiner, SimpleType>(var1, var2, var0, var3, var4) {
            final Annotations $annotations;
            final List<TypeProjection> $arguments;
            final TypeConstructor $constructor;
            final MemberScope $memberScope;
            final boolean $nullable;

            {
               this.$constructor = var1;
               this.$arguments = var2;
               this.$annotations = var3;
               this.$nullable = var4;
               this.$memberScope = var5;
            }

            public final SimpleType invoke(KotlinTypeRefiner var1) {
               Intrinsics.checkNotNullParameter(var1, "kotlinTypeRefiner");
               KotlinTypeFactory.ExpandedTypeOrRefinedConstructor var3 = KotlinTypeFactory.INSTANCE.refineConstructor(this.$constructor, var1, this.$arguments);
               if (var3 == null) {
                  return null;
               } else {
                  SimpleType var2 = var3.getExpandedType();
                  if (var2 == null) {
                     KotlinTypeFactory var5 = KotlinTypeFactory.INSTANCE;
                     Annotations var6 = this.$annotations;
                     TypeConstructor var4 = var3.getRefinedConstructor();
                     Intrinsics.checkNotNull(var4);
                     return KotlinTypeFactory.simpleTypeWithNonTrivialMemberScope(var6, var4, this.$arguments, this.$nullable, this.$memberScope);
                  } else {
                     return var2;
                  }
               }
            }
         })
      );
      SimpleType var5;
      if (var0.isEmpty()) {
         var5 = var6;
      } else {
         var5 = new AnnotatedSimpleType(var6, var0);
      }

      return var5;
   }

   @JvmStatic
   public static final SimpleType simpleTypeWithNonTrivialMemberScope(
      Annotations var0,
      TypeConstructor var1,
      List<? extends TypeProjection> var2,
      boolean var3,
      MemberScope var4,
      Function1<? super KotlinTypeRefiner, ? extends SimpleType> var5
   ) {
      Intrinsics.checkNotNullParameter(var0, "annotations");
      Intrinsics.checkNotNullParameter(var1, "constructor");
      Intrinsics.checkNotNullParameter(var2, "arguments");
      Intrinsics.checkNotNullParameter(var4, "memberScope");
      Intrinsics.checkNotNullParameter(var5, "refinedTypeFactory");
      SimpleTypeImpl var7 = new SimpleTypeImpl(var1, var2, var3, var4, var5);
      SimpleType var6;
      if (var0.isEmpty()) {
         var6 = var7;
      } else {
         var6 = new AnnotatedSimpleType(var7, var0);
      }

      return var6;
   }

   private static final class ExpandedTypeOrRefinedConstructor {
      private final SimpleType expandedType;
      private final TypeConstructor refinedConstructor;

      public ExpandedTypeOrRefinedConstructor(SimpleType var1, TypeConstructor var2) {
         this.expandedType = var1;
         this.refinedConstructor = var2;
      }

      public final SimpleType getExpandedType() {
         return this.expandedType;
      }

      public final TypeConstructor getRefinedConstructor() {
         return this.refinedConstructor;
      }
   }
}
