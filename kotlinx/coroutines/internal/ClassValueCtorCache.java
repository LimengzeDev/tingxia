package kotlinx.coroutines.internal

import kotlin.jvm.functions.Function1

private object ClassValueCtorCache private constructor() : CtorCache {
   @JvmStatic
   public ClassValueCtorCache INSTANCE = new ClassValueCtorCache();

   private final val cache: <unrepresentable> = new ClassValue<Function1<? super java.lang.Throwable, ? extends java.lang.Throwable>>() {
      protected Function1<java.lang.Throwable, java.lang.Throwable> computeValue(Class<?> var1) {
         return ExceptionsConstructorKt.access$createConstructor(var1);
      }
   }


   public override fun get(key: Class<out Throwable>): (Throwable) -> Throwable? {
      return cache.get(var1);
   }
}
