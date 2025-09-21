package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.KotlinType;

public class TypeCheckingProcedure {
   static final boolean $assertionsDisabled = false;

   public static KotlinType findCorrespondingSupertype(KotlinType var0, KotlinType var1) {
      if (var0 == null) {
         $$$reportNull$$$0(0);
      }

      if (var1 == null) {
         $$$reportNull$$$0(1);
      }

      return findCorrespondingSupertype(var0, var1, new TypeCheckerProcedureCallbacksImpl());
   }

   public static KotlinType findCorrespondingSupertype(KotlinType var0, KotlinType var1, TypeCheckingProcedureCallbacks var2) {
      if (var0 == null) {
         $$$reportNull$$$0(2);
      }

      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      return UtilsKt.findCorrespondingSupertype(var0, var1, var2);
   }
}
