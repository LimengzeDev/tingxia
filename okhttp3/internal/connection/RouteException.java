package okhttp3.internal.connection

import java.io.IOException

class RouteException internal constructor(firstConnectException: IOException) : RuntimeException(var1) {
   public final val firstConnectException: IOException
   public final var lastConnectException: IOException
      private set

   init {
      this.firstConnectException = var1;
      this.lastConnectException = var1;
   }

   public fun addConnectException(e: IOException) {
      ExceptionsKt.addSuppressed(this.firstConnectException, var1);
      this.lastConnectException = var1;
   }
}
