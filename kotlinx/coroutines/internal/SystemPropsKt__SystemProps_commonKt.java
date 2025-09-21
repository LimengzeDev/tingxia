package kotlinx.coroutines.internal

@JvmSynthetic
// $VF: Class flags could not be determined
internal class SystemPropsKt__SystemProps_commonKt {
   @JvmStatic
   internal fun systemProp(propertyName: String, defaultValue: Int, minValue: Int, maxValue: Int): Int {
      return (int)SystemPropsKt.systemProp(var0, (long)var1, (long)var2, (long)var3);
   }

   @JvmStatic
   internal fun systemProp(propertyName: String, defaultValue: Long, minValue: Long, maxValue: Long): Long {
      var var9: java.lang.String = SystemPropsKt.systemProp(var0);
      if (var9 == null) {
         return var1;
      } else {
         var var10: java.lang.Long = StringsKt.toLongOrNull(var9);
         if (var10 != null) {
            var1 = var10;
            var var7: Boolean = false;
            if (var3 <= var1) {
               var7 = false;
               if (var1 <= var5) {
                  var7 = true;
               }
            }

            if (var7) {
               return var1;
            } else {
               var var12: StringBuilder = new StringBuilder();
               var12.append("System property '");
               var12.append(var0);
               var12.append("' should be in range ");
               var12.append(var3);
               var12.append("..");
               var12.append(var5);
               var12.append(", but is '");
               var12.append(var1);
               var12.append('\'');
               throw new IllegalStateException(var12.toString().toString());
            }
         } else {
            var var13: StringBuilder = new StringBuilder();
            var13.append("System property '");
            var13.append(var0);
            var13.append("' has unrecognized value '");
            var13.append(var9);
            var13.append('\'');
            throw new IllegalStateException(var13.toString().toString());
         }
      }
   }

   @JvmStatic
   internal fun systemProp(propertyName: String, defaultValue: String): String {
      var0 = SystemPropsKt.systemProp(var0);
      if (var0 != null) {
         var1 = var0;
      }

      return var1;
   }

   @JvmStatic
   internal fun systemProp(propertyName: String, defaultValue: Boolean): Boolean {
      var0 = SystemPropsKt.systemProp(var0);
      if (var0 != null) {
         var1 = java.lang.Boolean.parseBoolean(var0);
      }

      return var1;
   }
}
