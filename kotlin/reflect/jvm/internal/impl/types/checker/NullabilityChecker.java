package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractNullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.AbstractTypeCheckerContext;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

public final class NullabilityChecker {
   public static final NullabilityChecker INSTANCE = new NullabilityChecker();

   private NullabilityChecker() {
   }

   public final boolean isSubtypeOfAny(UnwrappedType var1) {
      Intrinsics.checkNotNullParameter(var1, "type");
      return AbstractNullabilityChecker.INSTANCE
         .hasNotNullSupertype(
            SimpleClassicTypeSystemContext.INSTANCE.newBaseTypeCheckerContext(false, true),
            FlexibleTypesKt.lowerIfFlexible(var1),
            AbstractTypeCheckerContext.SupertypesPolicy.LowerIfFlexible.INSTANCE
         );
   }
}
