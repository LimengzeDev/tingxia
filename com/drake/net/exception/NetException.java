package com.drake.net.exception

import java.io.IOException
import okhttp3.Request

open class NetException(request: Request, message: String?, cause: Throwable?) : IOException(var2, var3) {
   public final var occurred: String
      internal set
   public open val request: Request

   init {
      this.request = var1;
      this.occurred = "";
   }

   public override fun getLocalizedMessage(): String? {
      var var2: StringBuilder = new StringBuilder();
      var var1: java.lang.String;
      if (this.getMessage() == null) {
         var1 = "";
      } else {
         var var3: StringBuilder = new StringBuilder();
         var3.append(this.getMessage());
         var3.append(' ');
         var1 = var3.toString();
      }

      var2.append(var1);
      var2.append(this.getRequest().url());
      var2.append(this.occurred);
      return var2.toString();
   }
}
