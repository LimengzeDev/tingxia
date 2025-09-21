package androidx.core.os

import android.os.Handler
import kotlin.jvm.functions.Function0

public inline fun Handler.postAtTime(uptimeMillis: Long, token: Any?, crossinline action: () -> Unit): Runnable {
   var var5: Runnable = new Runnable(var4) {
      final Function0<Unit> $action;

      {
         this.$action = var1;
      }

      @Override
      public final void run() {
         this.$action.invoke();
      }
   };
   var0.postAtTime(var5, var3, var1);
   return var5;
}

@JvmSynthetic
fun `postAtTime$default`(var0: Handler, var1: Long, var3: Any, var4: Function0, var5: Int, var6: Any): Runnable {
   if ((var5 and 2) != 0) {
      var3 = null;
   }

   var var7: Runnable = new Runnable(var4) {
      final Function0<Unit> $action;

      {
         this.$action = var1;
      }

      @Override
      public final void run() {
         this.$action.invoke();
      }
   };
   var0.postAtTime(var7, var3, var1);
   return var7;
}

public inline fun Handler.postDelayed(delayInMillis: Long, token: Any?, crossinline action: () -> Unit): Runnable {
   var var5: Runnable = new Runnable(var4) {
      final Function0<Unit> $action;

      {
         this.$action = var1;
      }

      @Override
      public final void run() {
         this.$action.invoke();
      }
   };
   if (var3 == null) {
      var0.postDelayed(var5, var1);
   } else {
      HandlerCompat.postDelayed(var0, var5, var3, var1);
   }

   return var5;
}

@JvmSynthetic
fun `postDelayed$default`(var0: Handler, var1: Long, var3: Any, var4: Function0, var5: Int, var6: Any): Runnable {
   if ((var5 and 2) != 0) {
      var3 = null;
   }

   var var7: Runnable = new Runnable(var4) {
      final Function0<Unit> $action;

      {
         this.$action = var1;
      }

      @Override
      public final void run() {
         this.$action.invoke();
      }
   };
   if (var3 == null) {
      var0.postDelayed(var7, var1);
   } else {
      HandlerCompat.postDelayed(var0, var7, var3, var1);
   }

   return var7;
}

