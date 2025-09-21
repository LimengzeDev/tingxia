package kotlin.reflect.full

import java.util.ArrayList
import java.util.Arrays
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.coroutines.jvm.internal.ContinuationImpl
import kotlin.coroutines.jvm.internal.DebugProbesKt
import kotlin.jvm.internal.Ref
import kotlin.jvm.internal.SpreadBuilder
import kotlin.reflect.KCallable
import kotlin.reflect.KFunction
import kotlin.reflect.KParameter
import kotlin.reflect.jvm.internal.KCallableImpl
import kotlin.reflect.jvm.internal.KotlinReflectionInternalError
import kotlin.reflect.jvm.internal.UtilKt

public final val extensionReceiverParameter: KParameter?
   public final get() {
      var var5: java.util.Iterator = var0.getParameters().iterator();
      var var6: Any = null;
      var var1: Boolean = false;

      while (true) {
         if (!var5.hasNext()) {
            if (!var1) {
               var6 = null;
            }
            break;
         }

         var var4: Any = var5.next();
         var var2: Boolean;
         if ((var4 as KParameter).getKind() === KParameter.Kind.EXTENSION_RECEIVER) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            if (var1) {
               var6 = null;
               break;
            }

            var6 = var4;
            var1 = true;
         }
      }

      return var6 as KParameter;
   }

public final val instanceParameter: KParameter?
   public final get() {
      var var5: java.util.Iterator = var0.getParameters().iterator();
      var var6: Any = null;
      var var1: Boolean = false;

      while (true) {
         if (!var5.hasNext()) {
            if (!var1) {
               var6 = null;
            }
            break;
         }

         var var4: Any = var5.next();
         var var2: Boolean;
         if ((var4 as KParameter).getKind() === KParameter.Kind.INSTANCE) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            if (var1) {
               var6 = null;
               break;
            }

            var6 = var4;
            var1 = true;
         }
      }

      return var6 as KParameter;
   }

public final val valueParameters: List<KParameter>
   public final get() {
      var var2: java.lang.Iterable = var0.getParameters();
      var var4: java.util.Collection = new ArrayList();

      for (Object var3 : var2) {
         var var1: Boolean;
         if ((var3 as KParameter).getKind() === KParameter.Kind.VALUE) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            var4.add(var3);
         }
      }

      return var4 as java.util.List<KParameter>;
   }

public suspend fun <R> KCallable<R>.callSuspend(vararg args: Any?): R {
   label41: {
      if (var2 is <unrepresentable>) {
         var var4: <unrepresentable> = var2 as <unrepresentable>;
         if ((var2.label and Integer.MIN_VALUE) != 0) {
            var4.label += Integer.MIN_VALUE;
            var2 = var4;
            break label41;
         }
      }

      var2 = new ContinuationImpl(var2) {
         Object L$0;
         Object L$1;
         int label;
         Object result;

         {
            super(var1);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            this.result = var1;
            this.label |= Integer.MIN_VALUE;
            return KCallables.callSuspend(null, null, this);
         }
      };
   }

   var var12: Any = var2.result;
   var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   if (var2.label != 0) {
      if (var2.label != 1) {
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      var var6: Array<Any> = var2.L$1 as Object[];
      var0 = var2.L$0 as KCallable;
      ResultKt.throwOnFailure(var12);
      var1 = var12;
   } else {
      ResultKt.throwOnFailure(var12);
      if (!var0.isSuspend()) {
         return var0.call(Arrays.copyOf(var1, ((Object[])var1).length));
      }

      if (var0 !is KFunction) {
         var1 = new StringBuilder();
         var1.append("Cannot callSuspend on a property ");
         var1.append(var0);
         var1.append(": suspend properties are not supported yet");
         throw (new IllegalArgumentException(var1.toString())) as java.lang.Throwable;
      }

      var2.L$0 = var0;
      var2.L$1 = var1;
      var2.label = 1;
      var12 = var2;
      var var10: SpreadBuilder = new SpreadBuilder(2);
      var10.addSpread(var1);
      var10.add(var12);
      var var11: Any = var0.call(var10.toArray(new Object[var10.size()]));
      if (var11 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended((Continuation<?>)var12);
      }

      var1 = var11;
      if (var11 === var5) {
         return var5;
      }
   }

   return if (var0.getReturnType().getClassifier() == Unit::class && !var0.getReturnType().isMarkedNullable()) Unit.INSTANCE else var1;
}

public suspend fun <R> KCallable<R>.callSuspendBy(args: Map<KParameter, Any?>): R {
   label45: {
      if (var2 is <unrepresentable>) {
         var var4: <unrepresentable> = var2 as <unrepresentable>;
         if ((var2.label and Integer.MIN_VALUE) != 0) {
            var4.label += Integer.MIN_VALUE;
            var2 = var4;
            break label45;
         }
      }

      var2 = new ContinuationImpl(var2) {
         Object L$0;
         Object L$1;
         Object L$2;
         int label;
         Object result;

         {
            super(var1);
         }

         @Override
         public final Object invokeSuspend(Object var1) {
            this.result = var1;
            this.label |= Integer.MIN_VALUE;
            return KCallables.callSuspendBy(null, null, this);
         }
      };
   }

   var var14: Ref.ObjectRef = (Ref.ObjectRef)var2.result;
   var var5: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
   var var9: Any;
   if (var2.label != 0) {
      if (var2.label != 1) {
         throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
      }

      var var7: Ref.ObjectRef = var2.L$2 as Ref.ObjectRef;
      var var8: java.util.Map = var2.L$1 as java.util.Map;
      var0 = var2.L$0 as KCallable;
      ResultKt.throwOnFailure(var14);
      var9 = var14;
   } else {
      ResultKt.throwOnFailure(var14);
      if (!var0.isSuspend()) {
         return var0.callBy(var1);
      }

      if (var0 !is KFunction) {
         var9 = new StringBuilder();
         var9.append("Cannot callSuspendBy on a property ");
         var9.append(var0);
         var9.append(": suspend properties are not supported yet");
         throw (new IllegalArgumentException(var9.toString())) as java.lang.Throwable;
      }

      var14 = new Ref.ObjectRef();
      var var6: KCallableImpl = UtilKt.asKCallableImpl(var0);
      if (var6 == null) {
         var9 = new StringBuilder();
         var9.append("This callable does not support a default call: ");
         var9.append(var0);
         throw (new KotlinReflectionInternalError(var9.toString())) as java.lang.Throwable;
      }

      var14.element = (T)var6;
      var2.L$0 = var0;
      var2.L$1 = var1;
      var2.L$2 = var14;
      var2.label = 1;
      var var16: Continuation = var2;
      var var13: Any = (var14.element as KCallableImpl).callDefaultMethod$kotlin_reflection(var1, var2);
      if (var13 === IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
         DebugProbesKt.probeCoroutineSuspended(var16);
      }

      var9 = (StringBuilder)var13;
      if (var13 === var5) {
         return var5;
      }
   }

   return if (var0.getReturnType().getClassifier() == Unit::class && !var0.getReturnType().isMarkedNullable()) Unit.INSTANCE else var9;
}

public fun KCallable<*>.findParameterByName(name: String): KParameter? {
   var var5: java.util.Iterator = var0.getParameters().iterator();
   var var2: Boolean = false;
   var var6: Any = null;

   while (true) {
      if (!var5.hasNext()) {
         if (!var2) {
            var6 = null;
         }
         break;
      }

      var var4: Any = var5.next();
      if ((var4 as KParameter).getName() == var1) {
         if (var2) {
            var6 = null;
            break;
         }

         var2 = true;
         var6 = var4;
      }
   }

   return var6 as KParameter;
}

@JvmSynthetic
fun `getExtensionReceiverParameter$annotations`(var0: KCallable) {
}

@JvmSynthetic
fun `getInstanceParameter$annotations`(var0: KCallable) {
}

@JvmSynthetic
fun `getValueParameters$annotations`(var0: KCallable) {
}

