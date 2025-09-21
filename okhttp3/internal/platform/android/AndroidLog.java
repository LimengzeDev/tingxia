package okhttp3.internal.platform.android

import android.util.Log
import java.util.LinkedHashMap
import java.util.Objects
import java.util.Map.Entry
import java.util.concurrent.CopyOnWriteArraySet
import java.util.logging.Level
import java.util.logging.Logger
import okhttp3.OkHttpClient
import okhttp3.internal.concurrent.TaskRunner
import okhttp3.internal.http2.Http2

object AndroidLog private constructor() {
   @JvmStatic
   public AndroidLog INSTANCE = new AndroidLog();

   private const val MAX_LOG_LENGTH: Int = 4000
   private final val configuredLoggers: CopyOnWriteArraySet<Logger> = new CopyOnWriteArraySet()
   private final val knownLoggers: Map<String, String>

   @JvmStatic
   fun {
      var var1: LinkedHashMap = new LinkedHashMap();
      var var0: Package = OkHttpClient.class.getPackage();
      var var2: java.lang.String;
      if (var0 != null) {
         var2 = var0.getName();
      } else {
         var2 = null;
      }

      if (var2 != null) {
         var1.put(var2, "OkHttp");
      }

      var var3: java.util.Map = var1;
      var var4: java.lang.String = OkHttpClient.class.getName();
      var3.put(var4, "okhttp.OkHttpClient");
      var var5: java.lang.String = Http2.class.getName();
      var3.put(var5, "okhttp.Http2");
      var var6: java.lang.String = TaskRunner.class.getName();
      var3.put(var6, "okhttp.TaskRunner");
      var3.put("okhttp3.mockwebserver.MockWebServer", "okhttp.MockWebServer");
      knownLoggers = MapsKt.toMap(var3);
   }


   private fun enableLogging(logger: String, tag: String) {
      var var3: Logger = Logger.getLogger(var1);
      if (configuredLoggers.add(var3)) {
         var3.setUseParentHandlers(false);
         var var4: Level;
         if (Log.isLoggable(var2, 3)) {
            var4 = Level.FINE;
         } else if (Log.isLoggable(var2, 4)) {
            var4 = Level.INFO;
         } else {
            var4 = Level.WARNING;
         }

         var3.setLevel(var4);
         var3.addHandler(AndroidLogHandler.INSTANCE);
      }
   }

   private fun loggerTag(loggerName: String): String {
      var var2: java.lang.String = knownLoggers.get(var1);
      if (var2 != null) {
         var1 = var2;
      } else {
         var1 = StringsKt.take(var1, 23);
      }

      return var1;
   }

   internal fun androidLog(loggerName: String, logLevel: Int, message: String, t: Throwable?) {
      var var9: java.lang.String = this.loggerTag(var1);
      if (Log.isLoggable(var9, var2)) {
         var1 = var3;
         if (var4 != null) {
            var var11: StringBuilder = new StringBuilder();
            var11.append(var3);
            var11.append("\n");
            var11.append(Log.getStackTraceString(var4));
            var1 = var11.toString();
         }

         var var5: Int = 0;
         var var7: Int = var1.length();

         while (var5 < var7) {
            var var6: Int = StringsKt.indexOf$default(var1, '\n', var5, false, 4, null);
            if (var6 == -1) {
               var6 = var7;
            }

            while (true) {
               var var8: Int = Math.min(var6, var5 + 4000);
               Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
               var3 = var1.substring(var5, var8);
               Log.println(var2, var9, var3);
               if (var8 >= var6) {
                  var5 = var8 + 1;
                  break;
               }

               var5 = var8;
            }
         }
      }
   }

   public fun enable() {
      for (Entry var2 : knownLoggers.entrySet()) {
         this.enableLogging(var2.getKey() as java.lang.String, var2.getValue() as java.lang.String);
      }
   }
}
