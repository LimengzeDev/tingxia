package com.drake.net.utils

import android.app.Dialog
import android.view.View
import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentActivity
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleEventObserver
import androidx.lifecycle.LifecycleOwner
import androidx.lifecycle.Lifecycle.Event
import com.drake.brv.PageRefreshLayout
import com.drake.net.scope.AndroidScope
import com.drake.net.scope.DialogCoroutineScope
import com.drake.net.scope.NetCoroutineScope
import com.drake.net.scope.PageCoroutineScope
import com.drake.net.scope.StateCoroutineScope
import com.drake.net.scope.ViewCoroutineScope
import com.drake.statelayout.StateLayout
import kotlin.coroutines.Continuation
import kotlin.jvm.functions.Function2
import kotlinx.coroutines.CoroutineDispatcher
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers

@JvmSynthetic
fun `$r8$lambda$TzjPuG4KIKPtCBpDhBAub2jbCw4`(var0: Lifecycle.Event, var1: AndroidScope, var2: LifecycleOwner) {
   scopeLife$lambda-0(var0, var1, var2);
}

@JvmSynthetic
fun `$r8$lambda$XILUDpc09RZDcRseRaQ5jaP8DhA`(var0: Lifecycle.Event, var1: NetCoroutineScope, var2: LifecycleOwner) {
   scopeNetLife$lambda-1(var0, var1, var2);
}

public fun scope(dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): AndroidScope {
   return new AndroidScope(null, null, var0, 3, null).launch(var1);
}

public fun StateLayout.scope(dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): NetCoroutineScope {
   var var3: StateCoroutineScope = new StateCoroutineScope(var0, var1);
   var3.launch(var2);
   return var3;
}

public fun PageRefreshLayout.scope(dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): PageCoroutineScope {
   var var3: PageCoroutineScope = new PageCoroutineScope(var0, var1);
   var3.launch(var2);
   return var3;
}

@JvmSynthetic
fun `scope$default`(var0: CoroutineDispatcher, var1: Function2, var2: Int, var3: Any): AndroidScope {
   if ((var2 and 1) != 0) {
      var0 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scope(var0, var1);
}

@JvmSynthetic
fun `scope$default`(var0: StateLayout, var1: CoroutineDispatcher, var2: Function2, var3: Int, var4: Any): NetCoroutineScope {
   if ((var3 and 1) != 0) {
      var1 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scope(var0, var1, var2);
}

@JvmSynthetic
fun `scope$default`(var0: PageRefreshLayout, var1: CoroutineDispatcher, var2: Function2, var3: Int, var4: Any): PageCoroutineScope {
   if ((var3 and 1) != 0) {
      var1 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scope(var0, var1, var2);
}

public fun Fragment.scopeDialog(dialog: Dialog?, cancelable: Boolean?, dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): NetCoroutineScope {
   var var5: FragmentActivity = var0.requireActivity();
   return new DialogCoroutineScope(var5, var1, var2, var3).launch(var4);
}

public fun FragmentActivity.scopeDialog(
   dialog: Dialog?,
   cancelable: Boolean?,
   dispatcher: CoroutineDispatcher,
   block: (CoroutineScope, Continuation<Unit>) -> Any?
): NetCoroutineScope {
   return new DialogCoroutineScope(var0, var1, var2, var3).launch(var4);
}

@JvmSynthetic
fun `scopeDialog$default`(var0: Fragment, var1: Dialog, var2: java.lang.Boolean, var3: CoroutineDispatcher, var4: Function2, var5: Int, var6: Any): NetCoroutineScope {
   if ((var5 and 1) != 0) {
      var1 = null;
   }

   if ((var5 and 2) != 0) {
      var2 = null;
   }

   if ((var5 and 4) != 0) {
      var3 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeDialog(var0, var1, var2, var3, var4);
}

@JvmSynthetic
fun `scopeDialog$default`(var0: FragmentActivity, var1: Dialog, var2: java.lang.Boolean, var3: CoroutineDispatcher, var4: Function2, var5: Int, var6: Any): NetCoroutineScope {
   if ((var5 and 1) != 0) {
      var1 = null;
   }

   if ((var5 and 2) != 0) {
      var2 = null;
   }

   if ((var5 and 4) != 0) {
      var3 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeDialog(var0, var1, var2, var3, var4);
}

public fun Fragment.scopeLife(lifeEvent: Event, dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): AndroidScope {
   var var4: AndroidScope = new AndroidScope(null, null, var2, 3, null).launch(var3);
   var0.getViewLifecycleOwnerLiveData().observe(var0, new ScopeKt$$ExternalSyntheticLambda0(var1, var4));
   return var4;
}

public fun LifecycleOwner.scopeLife(lifeEvent: Event, dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): AndroidScope {
   return new AndroidScope(var0, var1, var2).launch(var3);
}

@JvmSynthetic
fun `scopeLife$default`(var0: Fragment, var1: Lifecycle.Event, var2: CoroutineDispatcher, var3: Function2, var4: Int, var5: Any): AndroidScope {
   if ((var4 and 1) != 0) {
      var1 = Lifecycle.Event.ON_DESTROY;
   }

   if ((var4 and 2) != 0) {
      var2 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeLife(var0, var1, var2, var3);
}

@JvmSynthetic
fun `scopeLife$default`(var0: LifecycleOwner, var1: Lifecycle.Event, var2: CoroutineDispatcher, var3: Function2, var4: Int, var5: Any): AndroidScope {
   if ((var4 and 1) != 0) {
      var1 = Lifecycle.Event.ON_DESTROY;
   }

   if ((var4 and 2) != 0) {
      var2 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeLife(var0, var1, var2, var3);
}

fun `scopeLife$lambda-0`(var0: Lifecycle.Event, var1: AndroidScope, var2: LifecycleOwner) {
   if (var2 != null) {
      var var3: Lifecycle = var2.getLifecycle();
      if (var3 != null) {
         var3.addObserver(new LifecycleEventObserver(var0, var1) {
            final AndroidScope $coroutineScope;
            final Lifecycle.Event $lifeEvent;

            {
               this.$lifeEvent = var1;
               this.$coroutineScope = var2;
            }

            @Override
            public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
               if (this.$lifeEvent === var2) {
                  AndroidScope.cancel$default(this.$coroutineScope, null, 1, null);
               }
            }
         });
      }
   }
}

public fun scopeNet(dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): NetCoroutineScope {
   return new NetCoroutineScope(null, null, var0, 3, null).launch(var1);
}

@JvmSynthetic
fun `scopeNet$default`(var0: CoroutineDispatcher, var1: Function2, var2: Int, var3: Any): NetCoroutineScope {
   if ((var2 and 1) != 0) {
      var0 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeNet(var0, var1);
}

public fun Fragment.scopeNetLife(lifeEvent: Event, dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): NetCoroutineScope {
   var var4: NetCoroutineScope = new NetCoroutineScope(null, null, var2, 3, null).launch(var3);
   var0.getViewLifecycleOwnerLiveData().observe(var0, new ScopeKt$$ExternalSyntheticLambda1(var1, var4));
   return var4;
}

public fun LifecycleOwner.scopeNetLife(lifeEvent: Event, dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): NetCoroutineScope {
   return new NetCoroutineScope(var0, var1, var2).launch(var3);
}

public fun View.scopeNetLife(dispatcher: CoroutineDispatcher, block: (CoroutineScope, Continuation<Unit>) -> Any?): ViewCoroutineScope {
   var var3: ViewCoroutineScope = new ViewCoroutineScope(var0, var1);
   var3.launch(var2);
   return var3;
}

@JvmSynthetic
fun `scopeNetLife$default`(var0: Fragment, var1: Lifecycle.Event, var2: CoroutineDispatcher, var3: Function2, var4: Int, var5: Any): NetCoroutineScope {
   if ((var4 and 1) != 0) {
      var1 = Lifecycle.Event.ON_DESTROY;
   }

   if ((var4 and 2) != 0) {
      var2 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeNetLife(var0, var1, var2, var3);
}

@JvmSynthetic
fun `scopeNetLife$default`(var0: LifecycleOwner, var1: Lifecycle.Event, var2: CoroutineDispatcher, var3: Function2, var4: Int, var5: Any): NetCoroutineScope {
   if ((var4 and 1) != 0) {
      var1 = Lifecycle.Event.ON_DESTROY;
   }

   if ((var4 and 2) != 0) {
      var2 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeNetLife(var0, var1, var2, var3);
}

@JvmSynthetic
fun `scopeNetLife$default`(var0: View, var1: CoroutineDispatcher, var2: Function2, var3: Int, var4: Any): ViewCoroutineScope {
   if ((var3 and 1) != 0) {
      var1 = Dispatchers.getMain() as CoroutineDispatcher;
   }

   return scopeNetLife(var0, var1, var2);
}

fun `scopeNetLife$lambda-1`(var0: Lifecycle.Event, var1: NetCoroutineScope, var2: LifecycleOwner) {
   if (var2 != null) {
      var var3: Lifecycle = var2.getLifecycle();
      if (var3 != null) {
         var3.addObserver(new LifecycleEventObserver(var0, var1) {
            final NetCoroutineScope $coroutineScope;
            final Lifecycle.Event $lifeEvent;

            {
               this.$lifeEvent = var1;
               this.$coroutineScope = var2;
            }

            @Override
            public void onStateChanged(LifecycleOwner var1, Lifecycle.Event var2) {
               if (this.$lifeEvent === var2) {
                  AndroidScope.cancel$default(this.$coroutineScope, null, 1, null);
               }
            }
         });
      }
   }
}

