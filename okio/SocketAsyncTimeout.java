package okio

import java.io.IOException
import java.net.Socket
import java.net.SocketTimeoutException
import java.util.logging.Level
import java.util.logging.Logger

private class SocketAsyncTimeout(socket: Socket) : AsyncTimeout {
   private final val socket: Socket

   init {
      this.socket = var1;
   }

   protected override fun newTimeoutException(cause: IOException?): IOException {
      var var2: SocketTimeoutException = new SocketTimeoutException("timeout");
      if (var1 != null) {
         var2.initCause(var1);
      }

      return var2;
   }

   protected override fun timedOut() {
      try {
         this.socket.close();
      } catch (Exception var5) {
         var var8: Logger = Okio__JvmOkioKt.access$getLogger$p();
         var var7: Level = Level.WARNING;
         var var2: StringBuilder = new StringBuilder();
         var2.append("Failed to close timed out socket ");
         var2.append(this.socket);
         var8.log(var7, var2.toString(), var5);
      } catch (AssertionError var6) {
         if (!Okio.isAndroidGetsocknameError(var6)) {
            throw var6 as java.lang.Throwable;
         }

         var var4: Logger = Okio__JvmOkioKt.access$getLogger$p();
         var var1: Level = Level.WARNING;
         var var3: StringBuilder = new StringBuilder();
         var3.append("Failed to close timed out socket ");
         var3.append(this.socket);
         var4.log(var1, var3.toString(), var6);
      }
   }
}
