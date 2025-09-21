package kotlin.reflect.jvm.internal.impl.load.java.typeEnhancement;

import kotlin.reflect.jvm.internal.impl.types.FlexibleType;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

public final class SignatureEnhancementKt {
   private static final boolean isNullabilityFlexible(KotlinType var0) {
      UnwrappedType var2 = var0.unwrap();
      FlexibleType var3;
      if (var2 instanceof FlexibleType) {
         var3 = (FlexibleType)var2;
      } else {
         var3 = null;
      }

      boolean var1 = false;
      if (var3 == null) {
         return false;
      } else {
         if (var3.getLowerBound().isMarkedNullable() != var3.getUpperBound().isMarkedNullable()) {
            var1 = true;
         }

         return var1;
      }
   }
}
