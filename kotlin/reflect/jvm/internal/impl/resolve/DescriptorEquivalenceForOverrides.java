package kotlin.reflect.jvm.internal.impl.resolve;

import java.util.Collection;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.MemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public final class DescriptorEquivalenceForOverrides {
   public static final DescriptorEquivalenceForOverrides INSTANCE = new DescriptorEquivalenceForOverrides();

   private DescriptorEquivalenceForOverrides() {
   }

   private final boolean areClassesEquivalent(ClassDescriptor var1, ClassDescriptor var2) {
      return Intrinsics.areEqual(var1.getTypeConstructor(), var2.getTypeConstructor());
   }

   private final boolean ownersEquivalent(
      DeclarationDescriptor var1,
      DeclarationDescriptor var2,
      Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> var3,
      boolean var4
   ) {
      var1 = var1.getContainingDeclaration();
      var2 = var2.getContainingDeclaration();
      if (!(var1 instanceof CallableMemberDescriptor) && !(var2 instanceof CallableMemberDescriptor)) {
         var4 = areEquivalent$default(this, var1, var2, var4, false, 8, null);
      } else {
         var4 = (Boolean)var3.invoke(var1, var2);
      }

      return var4;
   }

   private final SourceElement singleSource(CallableDescriptor var1) {
      while (var1 instanceof CallableMemberDescriptor) {
         CallableMemberDescriptor var2 = (CallableMemberDescriptor)var1;
         if (var2.getKind() == CallableMemberDescriptor.Kind.FAKE_OVERRIDE) {
            Collection var3 = var2.getOverriddenDescriptors();
            Intrinsics.checkNotNullExpressionValue(var3, "overriddenDescriptors");
            CallableMemberDescriptor var4 = CollectionsKt.singleOrNull(var3);
            if (var4 == null) {
               return null;
            }

            var1 = var4;
            continue;
         }
         break;
      }

      return var1.getSource();
   }

   public final boolean areCallableDescriptorsEquivalent(
      CallableDescriptor var1, CallableDescriptor var2, boolean var3, boolean var4, boolean var5, KotlinTypeRefiner var6
   ) {
      Intrinsics.checkNotNullParameter(var1, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      Intrinsics.checkNotNullParameter(var6, "kotlinTypeRefiner");
      boolean var8 = Intrinsics.areEqual(var1, var2);
      boolean var7 = true;
      if (var8) {
         return true;
      } else if (!Intrinsics.areEqual(var1.getName(), var2.getName())) {
         return false;
      } else if (var4
         && var1 instanceof MemberDescriptor
         && var2 instanceof MemberDescriptor
         && ((MemberDescriptor)var1).isExpect() != ((MemberDescriptor)var2).isExpect()) {
         return false;
      } else {
         if (Intrinsics.areEqual(var1.getContainingDeclaration(), var2.getContainingDeclaration())) {
            if (!var3) {
               return false;
            }

            if (!Intrinsics.areEqual(this.singleSource(var1), this.singleSource(var2))) {
               return false;
            }
         }

         DeclarationDescriptor var9 = var1;
         if (!DescriptorUtils.isLocal(var9)) {
            DeclarationDescriptor var10 = var2;
            if (!DescriptorUtils.isLocal(var10)) {
               if (!this.ownersEquivalent(var9, var10, <unrepresentable>.INSTANCE, var3)) {
                  return false;
               }

               OverridingUtil var12 = OverridingUtil.create(
                  var6,
                  new KotlinTypeChecker.TypeConstructorEquality(var3, var1, var2) {
                     final CallableDescriptor $a;
                     final boolean $allowCopiesFromTheSameDeclaration;
                     final CallableDescriptor $b;

                     {
                        this.$allowCopiesFromTheSameDeclaration = var1;
                        this.$a = var2;
                        this.$b = var3;
                     }

                     @Override
                     public final boolean equals(TypeConstructor var1, TypeConstructor var2) {
                        Intrinsics.checkNotNullParameter(var1, "c1");
                        Intrinsics.checkNotNullParameter(var2, "c2");
                        if (Intrinsics.areEqual(var1, var2)) {
                           return true;
                        } else {
                           ClassifierDescriptor var3 = var1.getDeclarationDescriptor();
                           ClassifierDescriptor var4 = var2.getDeclarationDescriptor();
                           return var3 instanceof TypeParameterDescriptor && var4 instanceof TypeParameterDescriptor
                              ? DescriptorEquivalenceForOverrides.INSTANCE
                                 .areTypeParametersEquivalent(
                                    (TypeParameterDescriptor)var3,
                                    (TypeParameterDescriptor)var4,
                                    this.$allowCopiesFromTheSameDeclaration,
                                    (Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean>)(
                                       new Function2<DeclarationDescriptor, DeclarationDescriptor, Boolean>(this.$a, this.$b) {
                                          final CallableDescriptor $a;
                                          final CallableDescriptor $b;

                                          {
                                             this.$a = var1;
                                             this.$b = var2;
                                          }

                                          public final boolean invoke(DeclarationDescriptor var1, DeclarationDescriptor var2) {
                                             boolean var3;
                                             if (Intrinsics.areEqual(var1, this.$a) && Intrinsics.areEqual(var2, this.$b)) {
                                                var3 = true;
                                             } else {
                                                var3 = false;
                                             }

                                             return var3;
                                          }
                                       }
                                    )
                                 )
                              : false;
                        }
                     }
                  }
               );
               Intrinsics.checkNotNullExpressionValue(
                  var12,
                  "a: CallableDescriptor,\n        b: CallableDescriptor,\n        allowCopiesFromTheSameDeclaration: Boolean,\n        distinguishExpectsAndNonExpects: Boolean = true,\n        ignoreReturnType: Boolean = false,\n        kotlinTypeRefiner: KotlinTypeRefiner\n    ): Boolean {\n        if (a == b) return true\n        if (a.name != b.name) return false\n        if (distinguishExpectsAndNonExpects && a is MemberDescriptor && b is MemberDescriptor && a.isExpect != b.isExpect) return false\n        if (a.containingDeclaration == b.containingDeclaration) {\n            if (!allowCopiesFromTheSameDeclaration) return false\n            if (a.singleSource() != b.singleSource()) return false\n        }\n\n        // Distinct locals are not equivalent\n        if (DescriptorUtils.isLocal(a) || DescriptorUtils.isLocal(b)) return false\n\n        if (!ownersEquivalent(a, b, { _, _ -> false }, allowCopiesFromTheSameDeclaration)) return false\n\n        val overridingUtil = OverridingUtil.create(kotlinTypeRefiner) eq@{ c1, c2 ->\n            if (c1 == c2) return@eq true\n\n            val d1 = c1.declarationDescriptor\n            val d2 = c2.declarationDescriptor\n\n            if (d1 !is TypeParameterDescriptor || d2 !is TypeParameterDescriptor) return@eq false\n\n            areTypeParametersEquivalent(d1, d2, allowCopiesFromTheSameDeclaration) { x, y -> x == a && y == b }\n        }"
               );
               if (var12.isOverridableBy(var1, var2, null, var5 ^ true).getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE
                  && var12.isOverridableBy(var2, var1, null, var5 ^ true).getResult() == OverridingUtil.OverrideCompatibilityInfo.Result.OVERRIDABLE) {
                  var3 = var7;
               } else {
                  var3 = false;
               }

               return var3;
            }
         }

         return false;
      }
   }

   public final boolean areEquivalent(DeclarationDescriptor var1, DeclarationDescriptor var2, boolean var3, boolean var4) {
      if (var1 instanceof ClassDescriptor && var2 instanceof ClassDescriptor) {
         var3 = this.areClassesEquivalent((ClassDescriptor)var1, (ClassDescriptor)var2);
      } else if (var1 instanceof TypeParameterDescriptor && var2 instanceof TypeParameterDescriptor) {
         var3 = areTypeParametersEquivalent$default(this, (TypeParameterDescriptor)var1, (TypeParameterDescriptor)var2, var3, null, 8, null);
      } else if (var1 instanceof CallableDescriptor && var2 instanceof CallableDescriptor) {
         var3 = areCallableDescriptorsEquivalent$default(
            this, (CallableDescriptor)var1, (CallableDescriptor)var2, var3, var4, false, KotlinTypeRefiner.Default.INSTANCE, 16, null
         );
      } else if (var1 instanceof PackageFragmentDescriptor && var2 instanceof PackageFragmentDescriptor) {
         var3 = Intrinsics.areEqual(((PackageFragmentDescriptor)var1).getFqName(), ((PackageFragmentDescriptor)var2).getFqName());
      } else {
         var3 = Intrinsics.areEqual(var1, var2);
      }

      return var3;
   }

   public final boolean areTypeParametersEquivalent(TypeParameterDescriptor var1, TypeParameterDescriptor var2, boolean var3) {
      Intrinsics.checkNotNullParameter(var1, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      return areTypeParametersEquivalent$default(this, var1, var2, var3, null, 8, null);
   }

   public final boolean areTypeParametersEquivalent(
      TypeParameterDescriptor var1,
      TypeParameterDescriptor var2,
      boolean var3,
      Function2<? super DeclarationDescriptor, ? super DeclarationDescriptor, Boolean> var4
   ) {
      Intrinsics.checkNotNullParameter(var1, "a");
      Intrinsics.checkNotNullParameter(var2, "b");
      Intrinsics.checkNotNullParameter(var4, "equivalentCallables");
      boolean var6 = Intrinsics.areEqual(var1, var2);
      boolean var5 = true;
      if (var6) {
         return true;
      } else if (Intrinsics.areEqual(var1.getContainingDeclaration(), var2.getContainingDeclaration())) {
         return false;
      } else if (!this.ownersEquivalent(var1, var2, var4, var3)) {
         return false;
      } else {
         if (var1.getIndex() == var2.getIndex()) {
            var3 = var5;
         } else {
            var3 = false;
         }

         return var3;
      }
   }
}
