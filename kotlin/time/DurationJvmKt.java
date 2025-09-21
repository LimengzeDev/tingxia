package kotlin.time

import java.math.RoundingMode
import java.text.DecimalFormat

internal final val durationAssertionsEnabled: Boolean = false
private final val precisionFormats: Array<ThreadLocal<DecimalFormat>>
private ThreadLocal<DecimalFormat>[] precisionFormats;

private fun createFormatForDecimals(decimals: Int): DecimalFormat {
   var var1: DecimalFormat = new DecimalFormat("0");
   if (var0 > 0) {
      var1.setMinimumFractionDigits(var0);
   }

   var1.setRoundingMode(RoundingMode.HALF_UP);
   return var1;
}

internal fun formatToExactDecimals(value: Double, decimals: Int): String {
   var var6: DecimalFormat;
   if (var2 < precisionFormats.length) {
      var var4: ThreadLocal = precisionFormats[var2];
      var var5: Any = precisionFormats[var2].get();
      if (var5 == null) {
         var5 = createFormatForDecimals(var2);
         var4.set(var5);
      }

      var6 = var5 as DecimalFormat;
   } else {
      var6 = createFormatForDecimals(var2);
   }

   var var7: java.lang.String = var6.format(var0);
   return var7;
}

internal fun formatUpToDecimals(value: Double, decimals: Int): String {
   var var3: DecimalFormat = createFormatForDecimals(0);
   var3.setMaximumFractionDigits(var2);
   var var4: java.lang.String = var3.format(var0);
   return var4;
}

