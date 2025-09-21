package com.drake.net.utils

import android.os.Handler
import android.os.Looper
import kotlin.coroutines.Continuation
import kotlin.coroutines.CoroutineContext
import kotlin.jvm.functions.Function0
import kotlinx.coroutines.BuildersKt
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

@JvmSynthetic
fun `$r8$lambda$xQIMk0iRv_-_G2WJvHVrfPX7HAE`(var0: Function0) {
   runMain$lambda-0(var0);
}

public fun runMain(block: () -> Unit) {
   if (Looper.myLooper() == Looper.getMainLooper()) {
      var0.invoke();
   } else {
      new Handler(Looper.getMainLooper()).post(new SuspendKt$$ExternalSyntheticLambda0(var0));
   }
}

fun `runMain$lambda-0`(var0: Function0) {
   var0.invoke();
}

public suspend fun <T> withDefault(block: (CoroutineScope, Continuation<T>) -> Any?): T {
   return BuildersKt.withContext(Dispatchers.getDefault() as CoroutineContext, var0, var1);
}

public suspend fun <T> withIO(block: (CoroutineScope, Continuation<T>) -> Any?): T {
   return BuildersKt.withContext(Dispatchers.getIO() as CoroutineContext, var0, var1);
}

public suspend fun <T> withMain(block: (CoroutineScope, Continuation<T>) -> Any?): T {
   return BuildersKt.withContext(Dispatchers.getMain() as CoroutineContext, var0, var1);
}

public suspend fun <T> withUnconfined(block: (CoroutineScope, Continuation<T>) -> Any?): T {
   return BuildersKt.withContext(Dispatchers.getUnconfined() as CoroutineContext, var0, var1);
}

