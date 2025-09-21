package com.drake.net.exception

import okhttp3.Response

class ServerResponseException(response: Response, message: String?, cause: Throwable?, tag: Any?) : HttpResponseException(var1, var2, var3) {
   public final var tag: Any?
      internal set

   init {
      this.tag = var4;
   }
}
