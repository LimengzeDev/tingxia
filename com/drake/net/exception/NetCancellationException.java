package com.drake.net.exception

import com.drake.net.Net
import java.util.concurrent.CancellationException
import kotlin.coroutines.CoroutineContext.Key
import kotlinx.coroutines.CoroutineExceptionHandler
import kotlinx.coroutines.CoroutineScope

class NetCancellationException(coroutineScope: CoroutineScope, message: String?) : CancellationException(var2) {
   init {
      Net.cancelGroup(var1.getCoroutineContext().get(CoroutineExceptionHandler.Key as Key));
   }
}
