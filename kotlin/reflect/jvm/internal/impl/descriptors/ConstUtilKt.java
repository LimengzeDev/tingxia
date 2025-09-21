package kotlin.reflect.jvm.internal.impl.descriptors;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.UnsignedTypes;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;

public final class ConstUtilKt {
   public static final boolean canBeUsedForConstVal(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      if (!KotlinBuiltIns.isPrimitiveType(var0)) {
         UnsignedTypes var2 = UnsignedTypes.INSTANCE;
         if (!UnsignedTypes.isUnsignedType(var0)) {
            return KotlinBuiltIns.isString(var0);
         }
      }

      return !TypeUtils.isNullableType(var0) ? true : KotlinBuiltIns.isString(var0);
   }
}
