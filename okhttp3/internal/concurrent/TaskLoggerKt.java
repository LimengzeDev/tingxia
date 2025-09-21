package okhttp3.internal.concurrent

import java.util.Arrays
import java.util.logging.Level
import java.util.logging.Logger
import kotlin.jvm.internal.InlineMarker
import kotlin.jvm.internal.StringCompanionObject

@JvmSynthetic
fun `access$log`(var0: Task, var1: TaskQueue, var2: java.lang.String) {
   log(var0, var1, var2);
}

public fun formatDuration(ns: Long): String {
   var var4: java.lang.String;
   if (var0 <= (long)-999500000) {
      var var2: StringBuilder = new StringBuilder();
      var2.append((var0 - (long)500000000) / (long)1000000000);
      var2.append(" s ");
      var4 = var2.toString();
   } else if (var0 <= (long)-999500) {
      var var5: StringBuilder = new StringBuilder();
      var5.append((var0 - (long)500000) / (long)1000000);
      var5.append(" ms");
      var4 = var5.toString();
   } else if (var0 <= 0L) {
      var var6: StringBuilder = new StringBuilder();
      var6.append((var0 - (long)500) / (long)1000);
      var6.append(" µs");
      var4 = var6.toString();
   } else if (var0 < (long)999500) {
      var var7: StringBuilder = new StringBuilder();
      var7.append((var0 + (long)500) / (long)1000);
      var7.append(" µs");
      var4 = var7.toString();
   } else if (var0 < (long)999500000) {
      var var8: StringBuilder = new StringBuilder();
      var8.append((var0 + (long)500000) / (long)1000000);
      var8.append(" ms");
      var4 = var8.toString();
   } else {
      var var9: StringBuilder = new StringBuilder();
      var9.append((var0 + (long)500000000) / (long)1000000000);
      var9.append(" s ");
      var4 = var9.toString();
   }

   var var3: StringCompanionObject = StringCompanionObject.INSTANCE;
   var4 = java.lang.String.format("%6s", Arrays.copyOf(new Object[]{var4}, 1));
   return var4;
}

private fun log(task: Task, queue: TaskQueue, message: String) {
   var var3: Logger = TaskRunner.Companion.getLogger();
   var var4: StringBuilder = new StringBuilder();
   var4.append(var1.getName$okhttp());
   var4.append(' ');
   var var5: StringCompanionObject = StringCompanionObject.INSTANCE;
   var var6: java.lang.String = java.lang.String.format("%-22s", Arrays.copyOf(new Object[]{var2}, 1));
   var4.append(var6);
   var4.append(": ");
   var4.append(var0.getName());
   var3.fine(var4.toString());
}

internal inline fun <T> logElapsed(task: Task, queue: TaskQueue, block: () -> T): T {
   label26: {
      var var7: Boolean = TaskRunner.Companion.getLogger().isLoggable(Level.FINE);
      var var3: Long;
      if (var7) {
         var3 = var1.getTaskRunner$okhttp().getBackend().nanoTime();
         access$log(var0, var1, "starting");
      } else {
         var3 = -1L;
      }

      try {
         ;
      } catch (java.lang.Throwable var9) {
         InlineMarker.finallyStart(1);
         if (var7) {
            var var5: Long = var1.getTaskRunner$okhttp().getBackend().nanoTime();
            var var12: StringBuilder = new StringBuilder();
            var12.append("failed a run in ");
            var12.append(formatDuration(var5 - var3));
            access$log(var0, var1, var12.toString());
         }

         InlineMarker.finallyEnd(1);
      }

      InlineMarker.finallyStart(1);
      if (var7) {
         var var13: Long = var1.getTaskRunner$okhttp().getBackend().nanoTime();
         var var8: StringBuilder = new StringBuilder();
         var8.append("finished run in ");
         var8.append(formatDuration(var13 - var3));
         access$log(var0, var1, var8.toString());
      }

      InlineMarker.finallyEnd(1);
      return (T)var2;
   }
}

internal inline fun taskLog(task: Task, queue: TaskQueue, messageBlock: () -> String) {
   if (TaskRunner.Companion.getLogger().isLoggable(Level.FINE)) {
      access$log(var0, var1, var2.invoke() as java.lang.String);
   }
}

