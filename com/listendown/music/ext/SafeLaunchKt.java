package com.listendown.music.ext

import androidx.fragment.app.Fragment
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function1

public fun Fragment.countLaunch(block: (Continuation<Unit>) -> Any?) {
}

public fun Fragment.safeLaunch(retries: Int, delayMillis: Long, block: (Continuation<Unit>) -> Any?) {
}

@JvmSynthetic
fun `safeLaunch$default`(var0: Fragment, var1: Int, var2: Long, var4: Function1, var5: Int, var6: Any) {
   if ((var5 and 1) != 0) {
      var1 = 3;
   }

   if ((var5 and 2) != 0) {
      var2 = 1000L;
   }

   safeLaunch(var0, var1, var2, var4);
}

