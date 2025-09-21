package com.drake.net.log

import android.os.Bundle
import android.os.Handler
import android.os.Looper
import android.os.Message
import android.util.Log
import com.drake.net.Net
import java.text.DateFormat
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Map.Entry
import java.util.concurrent.atomic.AtomicLong

object LogRecorder private constructor() {
   @JvmStatic
   public LogRecorder INSTANCE = new LogRecorder();

   private const val DELIMITER: String = "_"
   private const val HEADER_DELIMITER: Char = ':'
   private const val KEY_PARTS_COUNT: String = "PARTS_COUNT"
   private const val KEY_TAG: String = "TAG"
   private const val KEY_VALUE: String = "VALUE"
   private const val LOG_LENGTH: Int = 4000
   private const val LOG_PREFIX: String = "OKPRFL"
   private const val SLOW_DOWN_PARTS_AFTER: Int = 20
   private const val SPACE: Char = ' '
   public final var enabled: Boolean = true
   private final val format: DateFormat = (new SimpleDateFormat("ddhhmmssSSS", Locale.US)) as DateFormat
   private final val handler: com.drake.net.log.LogRecorder.LogBodyHandler by LazyKt.lazy(<unrepresentable>.INSTANCE)
      private final get() {
         return handler$delegate.getValue() as LogRecorder.LogBodyHandler;
      }

   private final val previousTime: AtomicLong = new AtomicLong()


   private fun fastLog(id: String, type: MessageType, message: String?) {
      var var4: StringBuilder = new StringBuilder();
      var4.append("OKPRFL_");
      var4.append(var1);
      var4.append('_');
      var4.append(var2.getType());
      var1 = var4.toString();
      if (var3 != null) {
         Log.v(var1, var3);
      }
   }

   @JvmStatic
   public fun generateId(): String {
      synchronized (LogRecorder::class.java){} // $VF: monitorenter 

      label36: {
         var var10000: java.lang.Throwable;
         label113: {
            try {
               if (!enabled) {
                  break label36;
               }
            } catch (java.lang.Throwable var11) {
               var10000 = var11;
               break label113;
            }

            var var2: Long;
            var var4: Long;
            var var22: AtomicLong;
            try {
               var var21: java.lang.String = format.format(new Date());
               var2 = java.lang.Long.parseLong(var21);
               var22 = previousTime;
               var4 = previousTime.get();
            } catch (java.lang.Throwable var10) {
               var10000 = var10;
               break label113;
            }

            var var0: Long = var2;
            if (var2 <= var4) {
               var0 = 1L + var4;
            }

            try {
               var22.set(var0);
               var24 = java.lang.Long.toString(var0, CharsKt.checkRadix(36));
            } catch (java.lang.Throwable var9) {
               var10000 = var9;
               break label113;
            }

            // $VF: monitorexit
            return var24;
         }

         // $VF: monitorexit
         throw var10000;
      }

      // $VF: monitorexit
      return "";
   }

   private fun largeLog(id: String, type: MessageType, content: String?) {
      if (var3 != null) {
         var var6: Int = var3.length();
         var var4: Int = 0;
         if (var6 > 4000) {
            var var8: Int = var6 / 4000;
            if (var6 / 4000 >= 0) {
               while (true) {
                  var var9: Int = var4 * 4000;
                  var var7: Int = var4 * 4000 + 4000;
                  var var5: Int = var4 * 4000 + 4000;
                  if (var7 > var6) {
                     var5 = var6;
                  }

                  var var10: java.lang.String = var3.substring(var9, var5);
                  this.logWithHandler(var1, var2, var10, var8);
                  if (var4 == var8) {
                     break;
                  }

                  var4++;
               }
            }
         } else {
            this.logWithHandler(var1, var2, var3, 0);
         }
      }
   }

   private fun logWithHandler(id: String, type: MessageType, message: String?, partsCount: Int) {
      if (var3 != null) {
         var var5: Message = this.getHandler().obtainMessage();
         var var6: StringBuilder = new StringBuilder();
         var6.append("OKPRFL_");
         var6.append(var1);
         var6.append('_');
         var6.append(var2.getType());
         var var8: java.lang.String = var6.toString();
         var var7: Bundle = new Bundle();
         var7.putString("TAG", var8);
         var7.putString("VALUE", var3);
         var7.putInt("PARTS_COUNT", var4);
         var5.setData(var7);
         this.getHandler().sendMessage(var5);
      }
   }

   @JvmStatic
   public fun recordException(id: String, requestMillis: Long, code: Int?, response: String?, error: String?) {
      var var6: LogRecorder = INSTANCE;
      if (enabled) {
         INSTANCE.largeLog(var0, MessageType.RESPONSE_BODY, var4);
         var6.logWithHandler(var0, MessageType.RESPONSE_STATUS, java.lang.String.valueOf(var3), 0);
         var6.logWithHandler(var0, MessageType.RESPONSE_ERROR, var5, 0);
         var6.logWithHandler(var0, MessageType.RESPONSE_TIME, java.lang.String.valueOf(System.currentTimeMillis() - var1), 0);
         var6.logWithHandler(var0, MessageType.RESPONSE_END, "-->", 0);
      }
   }

   @JvmStatic
   public fun recordRequest(id: String, url: String, method: String, headers: Map<String, List<String>>, body: String?) {
      var var5: LogRecorder = INSTANCE;
      if (enabled) {
         INSTANCE.fastLog(var0, MessageType.REQUEST_METHOD, var2);
         var5.fastLog(var0, MessageType.REQUEST_URL, var1);
         var5.fastLog(var0, MessageType.REQUEST_TIME, java.lang.String.valueOf(System.currentTimeMillis()));

         for (Entry var8 : var3.entrySet()) {
            var var12: java.lang.String = var8.getKey() as java.lang.String;
            var2 = (var8.getValue() as java.util.List).toString();
            var1 = var2;
            if (var2.length() > 2) {
               var1 = var2.substring(1, var2.length() - 1);
            }

            var var11: LogRecorder = INSTANCE;
            var var6: MessageType = MessageType.REQUEST_HEADER;
            var var7: StringBuilder = new StringBuilder();
            var7.append(var12);
            var7.append(':');
            var7.append(' ');
            var7.append(var1);
            var11.fastLog(var0, var6, var7.toString());
         }

         INSTANCE.largeLog(var0, MessageType.REQUEST_BODY, var4);
      }
   }

   @JvmStatic
   public fun recordResponse(id: String, requestMillis: Long, code: Int, headers: Map<String, List<String>>, body: String?) {
      var var6: LogRecorder = INSTANCE;
      if (enabled) {
         INSTANCE.largeLog(var0, MessageType.RESPONSE_BODY, var5);
         var6.logWithHandler(var0, MessageType.RESPONSE_STATUS, java.lang.String.valueOf(var3), 0);

         for (Entry var10 : var4.entrySet()) {
            var var15: java.lang.String = var10.getKey() as java.lang.String;
            var5 = (var10.getValue() as java.util.List).toString();
            var var11: java.lang.String = var5;
            if (var5.length() > 2) {
               var11 = var5.substring(1, var5.length() - 1);
            }

            var var14: LogRecorder = INSTANCE;
            var var9: MessageType = MessageType.RESPONSE_HEADER;
            var var8: StringBuilder = new StringBuilder();
            var8.append(var15);
            var8.append(':');
            var8.append(var11);
            var14.logWithHandler(var0, var9, var8.toString(), 0);
         }

         var var12: LogRecorder = INSTANCE;
         INSTANCE.logWithHandler(var0, MessageType.RESPONSE_TIME, java.lang.String.valueOf(System.currentTimeMillis() - var1), 0);
         var12.logWithHandler(var0, MessageType.RESPONSE_END, "-->", 0);
      }
   }

   private class LogBodyHandler(looper: Looper) : Handler(var1) {
      public open fun handleMessage(msg: Message) {
         var var3: Bundle = var1.getData();
         if (var3 != null) {
            if (var3.getInt("PARTS_COUNT", 0) > 20) {
               try {
                  Thread.sleep(5L);
               } catch (InterruptedException var4) {
                  Net.debug(var4);
               }
            }

            var var2: java.lang.String = var3.getString("VALUE");
            var var5: java.lang.String = var2;
            if (var2 == null) {
               var5 = "null";
            }

            Log.v(var3.getString("TAG"), var5);
         }
      }
   }
}
