package okhttp3.internal.http

import java.text.DateFormat
import java.text.ParsePosition
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import okhttp3.internal.Util

private final val BROWSER_COMPATIBLE_DATE_FORMATS: Array<DateFormat?>
private final val BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS: Array<String>
internal const val MAX_DATE: Long = 253402300799999L
private final val STANDARD_DATE_FORMAT: <unrepresentable> = new ThreadLocal<DateFormat>() {
   protected DateFormat initialValue() {
      var var1: SimpleDateFormat = new SimpleDateFormat("EEE, dd MMM yyyy HH:mm:ss 'GMT'", Locale.US);
      var1.setLenient(false);
      var1.setTimeZone(Util.UTC);
      return var1;
   }
}
private DateFormat[] BROWSER_COMPATIBLE_DATE_FORMATS;
private java.lang.String[] BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;

internal fun String.toHttpDateOrNull(): Date? {
   var var1: Boolean;
   if (var0.length() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   if (var1) {
      return null;
   } else {
      var var7: ParsePosition = new ParsePosition(0);
      var var4: Date = STANDARD_DATE_FORMAT.get().parse(var0, var7);
      if (var7.getIndex() == var0.length()) {
         return var4;
      } else {
         var var6: Array<java.lang.String> = BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS;
         synchronized (BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS){} // $VF: monitorenter 

         label63: {
            var var10000: java.lang.Throwable;
            label70: {
               var var2: Int;
               try {
                  var2 = var6.length;
               } catch (java.lang.Throwable var13) {
                  var10000 = var13;
                  break label70;
               }

               for (int var41 = 0; var41 < var2; var41++) {
                  var var8: Array<DateFormat>;
                  try {
                     var8 = BROWSER_COMPATIBLE_DATE_FORMATS;
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label70;
                  }

                  var var5: DateFormat = var8[var41];
                  var var42: DateFormat = var8[var41];
                  if (var5 == null) {
                     try {
                        var var43: SimpleDateFormat = new SimpleDateFormat(BROWSER_COMPATIBLE_DATE_FORMAT_STRINGS[var41], Locale.US);
                        var43.setTimeZone(Util.UTC);
                        var42 = var43;
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label70;
                     }

                     var8[var41] = var42;
                  }

                  var var3: Int;
                  try {
                     var7.setIndex(0);
                     var4 = var42.parse(var0, var7);
                     var3 = var7.getIndex();
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break label70;
                  }

                  if (var3 != 0) {
                     // $VF: monitorexit
                     return var4;
                  }
               }

               label44:
               try {
                  break label63;
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break label44;
               }
            }

            // $VF: monitorexit
            throw var10000;
         }

         // $VF: monitorexit
         return null;
      }
   }
}

internal fun Date.toHttpDateString(): String {
   var var1: java.lang.String = STANDARD_DATE_FORMAT.get().format(var0);
   return var1;
}

