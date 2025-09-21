package kotlin.reflect.jvm.internal.impl.descriptors.impl;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.types.TypeSubstitution;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

public abstract class ModuleAwareClassDescriptor implements ClassDescriptor {
   public static final ModuleAwareClassDescriptor.Companion Companion = new ModuleAwareClassDescriptor.Companion(null);

   protected abstract MemberScope getMemberScope(TypeSubstitution var1, KotlinTypeRefiner var2);

   protected abstract MemberScope getUnsubstitutedMemberScope(KotlinTypeRefiner var1);

   public static final class Companion {
      private Companion() {
      }

      public final MemberScope getRefinedMemberScopeIfPossible$descriptors(ClassDescriptor var1, TypeSubstitution var2, KotlinTypeRefiner var3) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "typeSubstitution");
         Intrinsics.checkNotNullParameter(var3, "kotlinTypeRefiner");
         ModuleAwareClassDescriptor var4;
         if (var1 instanceof ModuleAwareClassDescriptor) {
            var4 = (ModuleAwareClassDescriptor)var1;
         } else {
            var4 = null;
         }

         MemberScope var5;
         if (var4 == null) {
            var5 = var1.getMemberScope(var2);
            Intrinsics.checkNotNullExpressionValue(var5, "this.getMemberScope(\n                typeSubstitution\n            )");
         } else {
            var5 = var4.getMemberScope(var2, var3);
         }

         return var5;
      }

      public final MemberScope getRefinedUnsubstitutedMemberScopeIfPossible$descriptors(ClassDescriptor var1, KotlinTypeRefiner var2) {
         Intrinsics.checkNotNullParameter(var1, "<this>");
         Intrinsics.checkNotNullParameter(var2, "kotlinTypeRefiner");
         ModuleAwareClassDescriptor var3;
         if (var1 instanceof ModuleAwareClassDescriptor) {
            var3 = (ModuleAwareClassDescriptor)var1;
         } else {
            var3 = null;
         }

         MemberScope var4;
         if (var3 == null) {
            var4 = var1.getUnsubstitutedMemberScope();
            Intrinsics.checkNotNullExpressionValue(var4, "this.unsubstitutedMemberScope");
         } else {
            var4 = var3.getUnsubstitutedMemberScope(var2);
         }

         return var4;
      }
   }
}
