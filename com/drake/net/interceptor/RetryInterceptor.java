package com.drake.net.interceptor

import java.io.Closeable
import okhttp3.Interceptor
import okhttp3.Request
import okhttp3.Response
import okhttp3.Interceptor.Chain
import okhttp3.internal.Util

class RetryInterceptor(retryCount: Int) : Interceptor {
   public final var retryCount: Int
      internal set

   fun RetryInterceptor() {
      this(0, 1, null);
   }

   init {
      this.retryCount = var1;
   }

   public open fun intercept(chain: Chain): Response {
      var var4: Request = var1.request();
      var var3: Response = var1.proceed(var4);

      for (int var2 = 0; !var3.isSuccessful() && var2 < this.retryCount; var3 = var1.proceed(var4)) {
         var2++;
         Util.closeQuietly(var3 as Closeable);
      }

      return var3;
   }
}
