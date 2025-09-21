package kotlinx.coroutines.internal

@JvmSynthetic
// $VF: Class flags could not be determined
internal class SystemPropsKt__SystemPropsKt {
   internal final val AVAILABLE_PROCESSORS: Int = Runtime.getRuntime().availableProcessors()

   @JvmStatic
   internal fun systemProp(propertyName: String): String? {
      try {
         var0 = System.getProperty(var0);
      } catch (SecurityException var1) {
         var0 = null;
      }

      return var0;
   }
}
