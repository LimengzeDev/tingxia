package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

class TypeCheckerProcedureCallbacksImpl implements TypeCheckingProcedureCallbacks {
   @Override
   public boolean assertEqualTypeConstructors(TypeConstructor var1, TypeConstructor var2) {
      if (var1 == null) {
         $$$reportNull$$$0(3);
      }

      if (var2 == null) {
         $$$reportNull$$$0(4);
      }

      return var1.equals(var2);
   }
}
