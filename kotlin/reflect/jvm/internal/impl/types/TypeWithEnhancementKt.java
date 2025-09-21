package kotlin.reflect.jvm.internal.impl.types;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;

public final class TypeWithEnhancementKt {
   public static final KotlinType getEnhancement(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var0 instanceof TypeWithEnhancement) {
         var0 = ((TypeWithEnhancement)var0).getEnhancement();
      } else {
         var0 = null;
      }

      return var0;
   }

   public static final UnwrappedType inheritEnhancement(UnwrappedType var0, KotlinType var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      Intrinsics.checkNotNullParameter(var1, "origin");
      return wrapEnhancement(var0, getEnhancement(var1));
   }

   public static final KotlinType unwrapEnhancement(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      KotlinType var1 = getEnhancement(var0);
      if (var1 != null) {
         var0 = var1;
      }

      return var0;
   }

   public static final UnwrappedType wrapEnhancement(UnwrappedType var0, KotlinType var1) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (var1 == null) {
         return var0;
      } else {
         if (var0 instanceof SimpleType) {
            var0 = new SimpleTypeWithEnhancement((SimpleType)var0, var1);
         } else {
            if (!(var0 instanceof FlexibleType)) {
               throw new NoWhenBranchMatchedException();
            }

            var0 = new FlexibleTypeWithEnhancement((FlexibleType)var0, var1);
         }

         return var0;
      }
   }
}
