package kotlin.reflect.jvm.internal.impl.types;

import kotlin.jvm.internal.Intrinsics;

public final class TypeCapabilitiesKt {
   public static final CustomTypeVariable getCustomTypeVariable(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var3 = var0.unwrap();
      boolean var1 = var3 instanceof CustomTypeVariable;
      CustomTypeVariable var2 = null;
      CustomTypeVariable var4;
      if (var1) {
         var4 = (CustomTypeVariable)var3;
      } else {
         var4 = null;
      }

      if (var4 != null && var4.isTypeVariable()) {
         var2 = var4;
      }

      return var2;
   }

   public static final boolean isCustomTypeVariable(KotlinType var0) {
      Intrinsics.checkNotNullParameter(var0, "<this>");
      UnwrappedType var2 = var0.unwrap();
      CustomTypeVariable var3;
      if (var2 instanceof CustomTypeVariable) {
         var3 = (CustomTypeVariable)var2;
      } else {
         var3 = null;
      }

      boolean var1;
      if (var3 == null) {
         var1 = false;
      } else {
         var1 = var3.isTypeVariable();
      }

      return var1;
   }
}
