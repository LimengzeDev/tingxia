package androidx.lifecycle

import com.drake.net.scope.AndroidScope
import com.drake.net.scope.NetCoroutineScope
import com.drake.net.time.Interval
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

public fun Interval.life(viewModel: ViewModel): Interval {
   var1.setTagIfAbsent(var0.toString(), var0);
   return var0;
}

public fun ViewModel.scopeLife(dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): AndroidScope {
   var var4: AndroidScope = new AndroidScope(null, null, var1, 3, null).launch(var2);
   var var3: Any = var0.setTagIfAbsent(var4.toString(), var4);
   return var3 as AndroidScope;
}

@JvmSynthetic
fun `scopeLife$default`(var0: ViewModel, var1: CoroutineDispatcher, var2: Function2, var3: Int, var4: Any): AndroidScope {
   if ((var3 and 1) != 0) {
      var1 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeLife(var0, var1, var2);
}

public fun ViewModel.scopeNetLife(dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): NetCoroutineScope {
   var var4: NetCoroutineScope = new NetCoroutineScope(null, null, var1, 3, null).launch(var2);
   var var3: Any = var0.setTagIfAbsent(var4.toString(), var4);
   return var3 as NetCoroutineScope;
}

@JvmSynthetic
fun `scopeNetLife$default`(var0: ViewModel, var1: CoroutineDispatcher, var2: Function2, var3: Int, var4: Any): NetCoroutineScope {
   if ((var3 and 1) != 0) {
      var1 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeNetLife(var0, var1, var2);
}

