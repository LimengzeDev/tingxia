package kotlin.internal

import java.lang.reflect.Method
import java.util.regex.MatchResult
import kotlin.random.FallbackThreadLocalRandom
import kotlin.random.Random

internal open class PlatformImplementations {
   public open fun addSuppressed(cause: kotlin.Throwable, exception: kotlin.Throwable) {
      if (PlatformImplementations.ReflectThrowable.addSuppressed != null) {
         PlatformImplementations.ReflectThrowable.addSuppressed.invoke(var1, var2);
      }
   }

   public open fun defaultPlatformRandom(): Random {
      return new FallbackThreadLocalRandom();
   }

   public open fun getMatchResultNamedGroup(matchResult: MatchResult, name: String): MatchGroup? {
      throw new UnsupportedOperationException("Retrieving groups by name is not supported on this platform.");
   }

   public open fun getSuppressed(exception: kotlin.Throwable): List<kotlin.Throwable> {
      if (PlatformImplementations.ReflectThrowable.getSuppressed != null) {
         var var3: Any = PlatformImplementations.ReflectThrowable.getSuppressed.invoke(var1);
         if (var3 != null) {
            var var5: java.util.List = ArraysKt.asList(var3 as Throwable[]);
            if (var5 != null) {
               return var5;
            }
         }
      }

      return CollectionsKt.emptyList();
   }

   private object ReflectThrowable private constructor() {
      @JvmStatic
      public PlatformImplementations.ReflectThrowable INSTANCE = new PlatformImplementations.ReflectThrowable();

      public final val addSuppressed: Method?
      public final val getSuppressed: Method?

      @JvmStatic
      fun {
         var var7: Class<Throwable> = Throwable::class.java;
         var var6: Array<Method> = Throwable.class.getMethods();
         var var3: Int = var6.length;
         var var0: Int = 0;

         var var4: Method;
         var var5: Any;
         while (true) {
            var5 = null;
            if (var0 >= var3) {
               var4 = null;
               break;
            }

            var var1: Boolean;
            label35: {
               var4 = var6[var0];
               if (var6[var0].getName() == "addSuppressed") {
                  var var8: Array<Class> = var4.getParameterTypes();
                  if (ArraysKt.singleOrNull(var8) == var7) {
                     var1 = true;
                     break label35;
                  }
               }

               var1 = false;
            }

            if (var1) {
               break;
            }

            var0++;
         }

         addSuppressed = var4;
         var var10: Int = var6.length;
         var0 = 0;

         while (true) {
            var4 = (Method)var5;
            if (var0 >= var10) {
               break;
            }

            var4 = var6[var0];
            if (var6[var0].getName() == "getSuppressed") {
               break;
            }

            var0++;
         }

         getSuppressed = var4;
      }

   }
}
