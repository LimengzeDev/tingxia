package kotlin.random

internal class FallbackThreadLocalRandom : AbstractPlatformRandom {
   public open val impl: java.util.Random
      public open get() {
         var var1: Any = this.implStorage.get();
         return var1 as java.util.Random;
      }

   private final val implStorage: <unrepresentable> = new ThreadLocal<java.util.Random>() {
      protected java.util.Random initialValue() {
         return new java.util.Random();
      }
   }

}
