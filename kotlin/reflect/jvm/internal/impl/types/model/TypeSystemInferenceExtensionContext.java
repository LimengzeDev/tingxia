package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.jvm.internal.Intrinsics;

public interface TypeSystemInferenceExtensionContext extends TypeSystemCommonSuperTypesContext, TypeSystemContext {
   public static final class DefaultImpls {
      public static TypeArgumentMarker get(TypeSystemInferenceExtensionContext var0, TypeArgumentListMarker var1, int var2) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemContext.DefaultImpls.get(var0, var1, var2);
      }

      public static boolean isMarkedNullable(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemContext.DefaultImpls.isMarkedNullable(var0, var1);
      }

      public static SimpleTypeMarker lowerBoundIfFlexible(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemContext.DefaultImpls.lowerBoundIfFlexible(var0, var1);
      }

      public static int size(TypeSystemInferenceExtensionContext var0, TypeArgumentListMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemContext.DefaultImpls.size(var0, var1);
      }

      public static TypeConstructorMarker typeConstructor(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemContext.DefaultImpls.typeConstructor(var0, var1);
      }

      public static SimpleTypeMarker upperBoundIfFlexible(TypeSystemInferenceExtensionContext var0, KotlinTypeMarker var1) {
         Intrinsics.checkNotNullParameter(var0, "this");
         Intrinsics.checkNotNullParameter(var1, "receiver");
         return TypeSystemContext.DefaultImpls.upperBoundIfFlexible(var0, var1);
      }
   }
}
