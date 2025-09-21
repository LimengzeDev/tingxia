package com.drake.net.exception

import kotlinx.coroutines.CoroutineScope

public fun CoroutineScope.NetCancellationException(message: String?): NetCancellationException {
   return new NetCancellationException(var0, var1);
}

@JvmSynthetic
fun `NetCancellationException$default`(var0: CoroutineScope, var1: java.lang.String, var2: Int, var3: Any): NetCancellationException {
   if ((var2 and 1) != 0) {
      var1 = null;
   }

   return NetCancellationException(var0, var1);
}

