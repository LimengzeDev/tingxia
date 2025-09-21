package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.SpecialTypesKt;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;

public final class ClassicTypeSystemContextKt {
   private static final UnwrappedType makeDefinitelyNotNullOrNotNullInternal(UnwrappedType var0) {
      return SpecialTypesKt.makeDefinitelyNotNullOrNotNull$default(var0, false, 1, null);
   }
}
