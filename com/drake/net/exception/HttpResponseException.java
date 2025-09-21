package com.drake.net.exception

import okhttp3.Response

open class HttpResponseException(response: Response, message: String?, cause: Throwable?) : NetException(var1.request(), var2, var3) {
   public open val response: Response

   init {
      this.response = var1;
   }
}
