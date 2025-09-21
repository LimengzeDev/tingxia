package kotlin.reflect.jvm.internal.calls

import java.lang.reflect.Method
import java.lang.reflect.Type
import java.util.Arrays
import java.util.Objects

internal sealed class InternalUnderlyingValOfInlineClass protected constructor(unboxMethod: Method, parameterTypes: List<Type>) : Caller<Method> {
   public final val member: Method?
      public final get() {
         return null;
      }

   public final val parameterTypes: List<Type>
   public final val returnType: Type
   private final val unboxMethod: Method

   init {
      this.unboxMethod = var1;
      this.parameterTypes = var2;
      var var3: Class = var1.getReturnType();
      this.returnType = var3;
   }

   protected fun callMethod(instance: Any?, args: Array<*>): Any? {
      return this.unboxMethod.invoke(var1, Arrays.copyOf(var2, var2.length));
   }

   open fun checkArguments(var1: Array<Any>) {
      Caller.DefaultImpls.checkArguments(this, var1);
   }

   class Bound(unboxMethod: Method, boundReceiver: Any?) : InternalUnderlyingValOfInlineClass(var1, CollectionsKt.emptyList()), BoundCaller {
      private final val boundReceiver: Any?

      init {
         this.boundReceiver = var2;
      }

      public override fun call(args: Array<*>): Any? {
         this.checkArguments(var1);
         return this.callMethod(this.boundReceiver, var1);
      }
   }

   class Unbound(unboxMethod: Method) : InternalUnderlyingValOfInlineClass(var1, CollectionsKt.listOf(var1.getDeclaringClass())) {
      public override fun call(args: Array<*>): Any? {
         this.checkArguments(var1);
         var var2: Any = var1[0];
         var var3: CallerImpl.Companion = CallerImpl.Companion;
         if (var1.length <= 1) {
            var1 = new Object[0];
         } else {
            var1 = ArraysKt.copyOfRange(var1, 1, var1.length);
            Objects.requireNonNull(var1, "null cannot be cast to non-null type kotlin.Array<T>");
         }

         return this.callMethod(var2, var1);
      }
   }
}
