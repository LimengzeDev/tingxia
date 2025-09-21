package kotlin.coroutines

interface CoroutineContext {
   public abstract fun <R> fold(initial: R, operation: (R, kotlin.coroutines.CoroutineContext.Element) -> R): R {
   }

   public abstract operator fun <E : kotlin.coroutines.CoroutineContext.Element> get(key: kotlin.coroutines.CoroutineContext.Key<E>): E? {
   }

   public abstract fun minusKey(key: kotlin.coroutines.CoroutineContext.Key<*>): CoroutineContext {
   }

   public open operator fun plus(context: CoroutineContext): CoroutineContext {
   }

   // $VF: Class flags could not be determined
   internal class DefaultImpls {
      @JvmStatic
      fun plus(var0: CoroutineContext, var1: CoroutineContext): CoroutineContext {
         if (var1 != EmptyCoroutineContext.INSTANCE) {
            var0 = var1.fold(var0, <unrepresentable>.INSTANCE);
         }

         return var0;
      }
   }

   interface Element : CoroutineContext {
      public val key: kotlin.coroutines.CoroutineContext.Key<*>

      public override fun <R> fold(initial: R, operation: (R, kotlin.coroutines.CoroutineContext.Element) -> R): R {
      }

      public override operator fun <E : kotlin.coroutines.CoroutineContext.Element> get(key: kotlin.coroutines.CoroutineContext.Key<E>): E? {
      }

      public override fun minusKey(key: kotlin.coroutines.CoroutineContext.Key<*>): CoroutineContext {
      }

      // $VF: Class flags could not be determined
      internal class DefaultImpls {
         @JvmStatic
         fun <R> fold(var0: CoroutineContext.Element, var1: R, var2: (R?, CoroutineContext.Element?) -> R): R {
            return (R)var2.invoke(var1, var0);
         }

         @JvmStatic
         fun <E extends CoroutineContext.Element> get(var0: CoroutineContext.Element, var1: CoroutineContextKey<E>): E {
            if (var0.getKey() == var1) {
               ;
            } else {
               var0 = null;
            }

            return (E)var0;
         }

         @JvmStatic
         fun minusKey(var0: CoroutineContext.Element, var1: CoroutineContextKey<?>): CoroutineContext {
            var var2: Any = var0;
            if (var0.getKey() == var1) {
               var2 = EmptyCoroutineContext.INSTANCE;
            }

            return var2 as CoroutineContext;
         }

         @JvmStatic
         fun plus(var0: CoroutineContext.Element, var1: CoroutineContext): CoroutineContext {
            return CoroutineContext.DefaultImpls.plus(var0, var1);
         }
      }
   }

   interface Key<E extends CoroutineContext.Element> {
   }
}
