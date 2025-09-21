package kotlin.reflect.jvm.internal.calls

import java.lang.reflect.Type

internal object ThrowingCaller private constructor() : Caller {
   @JvmStatic
   public ThrowingCaller INSTANCE = new ThrowingCaller();

   public open val member: Nothing?
      public open get() {
         return null;
      }

   public open val parameterTypes: List<Type>
      public open get() {
         return CollectionsKt.emptyList();
      }

   public open val returnType: Type
      public open get() {
         var var1: Class = Void::class.javaPrimitiveType;
         return var1;
      }



   public override fun call(args: Array<*>): Any? {
      throw (new UnsupportedOperationException("call/callBy are not supported for this declaration.")) as java.lang.Throwable;
   }
}
