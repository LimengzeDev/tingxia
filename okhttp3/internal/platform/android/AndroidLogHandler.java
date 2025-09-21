package okhttp3.internal.platform.android

import java.util.logging.Handler
import java.util.logging.LogRecord

object AndroidLogHandler private constructor() : Handler {
   @JvmStatic
   public AndroidLogHandler INSTANCE = new AndroidLogHandler();


   public override fun close() {
   }

   public override fun flush() {
   }

   public override fun publish(record: LogRecord) {
      var var3: AndroidLog = AndroidLog.INSTANCE;
      var var5: java.lang.String = var1.getLoggerName();
      var var2: Int = AndroidLogKt.access$getAndroidLevel$p(var1);
      var var4: java.lang.String = var1.getMessage();
      var3.androidLog$okhttp(var5, var2, var4, var1.getThrown());
   }
}
