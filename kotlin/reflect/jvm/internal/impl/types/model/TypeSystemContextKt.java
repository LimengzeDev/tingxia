package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;

public final class TypeSystemContextKt {
   public static final TypeVariance convertVariance(Variance var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      int var1 = TypeSystemContextKt.WhenMappings.$EnumSwitchMapping$0[var0.ordinal()];
      TypeVariance var2;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               throw new NoWhenBranchMatchedException();
            }

            var2 = TypeVariance.OUT;
         } else {
            var2 = TypeVariance.IN;
         }
      } else {
         var2 = TypeVariance.INV;
      }

      return var2;
   }
}
