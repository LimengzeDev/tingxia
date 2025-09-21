package com.drake.net.exception

import com.drake.net.cache.ForceCache
import okhttp3.Request

class NoCacheException(request: Request, message: String?, cause: Throwable?) : NetException(var1, var2, var3) {
   public override fun getLocalizedMessage(): String {
      var var1: StringBuilder = new StringBuilder();
      var1.append("cacheKey = ");
      var1.append(ForceCache.Companion.key(this.getRequest()));
      var1.append(' ');
      var1.append(super.getLocalizedMessage());
      return var1.toString();
   }
}
