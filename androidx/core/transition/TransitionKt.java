package androidx.core.transition

import android.transition.Transition
import android.transition.Transition.TransitionListener
import kotlin.jvm.functions.Function1

public inline fun Transition.addListener(
   crossinline onEnd: (Transition) -> Unit,
   crossinline onStart: (Transition) -> Unit,
   crossinline onCancel: (Transition) -> Unit,
   crossinline onResume: (Transition) -> Unit,
   crossinline onPause: (Transition) -> Unit
): TransitionListener {
   var var6: TransitionListener = new TransitionListener(var1, var4, var5, var3, var2) {
      final Function1<Transition, Unit> $onCancel;
      final Function1<Transition, Unit> $onEnd;
      final Function1<Transition, Unit> $onPause;
      final Function1<Transition, Unit> $onResume;
      final Function1<Transition, Unit> $onStart;

      {
         this.$onEnd = var1;
         this.$onResume = var2;
         this.$onPause = var3;
         this.$onCancel = var4;
         this.$onStart = var5;
      }

      public void onTransitionCancel(Transition var1) {
         this.$onCancel.invoke(var1);
      }

      public void onTransitionEnd(Transition var1) {
         this.$onEnd.invoke(var1);
      }

      public void onTransitionPause(Transition var1) {
         this.$onPause.invoke(var1);
      }

      public void onTransitionResume(Transition var1) {
         this.$onResume.invoke(var1);
      }

      public void onTransitionStart(Transition var1) {
         this.$onStart.invoke(var1);
      }
   };
   var0.addListener(var6);
   return var6;
}

@JvmSynthetic
fun `addListener$default`(var0: Transition, var1: Function1, var2: Function1, var3: Function1, var4: Function1, var5: Function1, var6: Int, var7: Any): TransitionListener {
   if ((var6 and 1) != 0) {
      var1 = <unrepresentable>.INSTANCE;
   }

   if ((var6 and 2) != 0) {
      var2 = <unrepresentable>.INSTANCE;
   }

   if ((var6 and 4) != 0) {
      var3 = <unrepresentable>.INSTANCE;
   }

   if ((var6 and 8) != 0) {
      var4 = <unrepresentable>.INSTANCE;
   }

   if ((var6 and 16) != 0) {
      var5 = <unrepresentable>.INSTANCE;
   }

   var var8: TransitionListener = new TransitionListener(var1, var4, var5, var3, var2) {
      final Function1<Transition, Unit> $onCancel;
      final Function1<Transition, Unit> $onEnd;
      final Function1<Transition, Unit> $onPause;
      final Function1<Transition, Unit> $onResume;
      final Function1<Transition, Unit> $onStart;

      {
         this.$onEnd = var1;
         this.$onResume = var2;
         this.$onPause = var3;
         this.$onCancel = var4;
         this.$onStart = var5;
      }

      public void onTransitionCancel(Transition var1) {
         this.$onCancel.invoke(var1);
      }

      public void onTransitionEnd(Transition var1) {
         this.$onEnd.invoke(var1);
      }

      public void onTransitionPause(Transition var1) {
         this.$onPause.invoke(var1);
      }

      public void onTransitionResume(Transition var1) {
         this.$onResume.invoke(var1);
      }

      public void onTransitionStart(Transition var1) {
         this.$onStart.invoke(var1);
      }
   };
   var0.addListener(var8);
   return var8;
}

public inline fun Transition.doOnCancel(crossinline action: (Transition) -> Unit): TransitionListener {
   var var2: TransitionListener = new TransitionListener(var1) {
      final Function1 $onCancel;

      {
         this.$onCancel = var1;
      }

      public void onTransitionCancel(Transition var1) {
         this.$onCancel.invoke(var1);
      }

      public void onTransitionEnd(Transition var1) {
      }

      public void onTransitionPause(Transition var1) {
      }

      public void onTransitionResume(Transition var1) {
      }

      public void onTransitionStart(Transition var1) {
      }
   };
   var0.addListener(var2);
   return var2;
}

public inline fun Transition.doOnEnd(crossinline action: (Transition) -> Unit): TransitionListener {
   var var2: TransitionListener = new TransitionListener(var1) {
      final Function1 $onEnd;

      {
         this.$onEnd = var1;
      }

      public void onTransitionCancel(Transition var1) {
      }

      public void onTransitionEnd(Transition var1) {
         this.$onEnd.invoke(var1);
      }

      public void onTransitionPause(Transition var1) {
      }

      public void onTransitionResume(Transition var1) {
      }

      public void onTransitionStart(Transition var1) {
      }
   };
   var0.addListener(var2);
   return var2;
}

public inline fun Transition.doOnPause(crossinline action: (Transition) -> Unit): TransitionListener {
   var var2: TransitionListener = new TransitionListener(var1) {
      final Function1 $onPause;

      {
         this.$onPause = var1;
      }

      public void onTransitionCancel(Transition var1) {
      }

      public void onTransitionEnd(Transition var1) {
      }

      public void onTransitionPause(Transition var1) {
         this.$onPause.invoke(var1);
      }

      public void onTransitionResume(Transition var1) {
      }

      public void onTransitionStart(Transition var1) {
      }
   };
   var0.addListener(var2);
   return var2;
}

public inline fun Transition.doOnResume(crossinline action: (Transition) -> Unit): TransitionListener {
   var var2: TransitionListener = new TransitionListener(var1) {
      final Function1 $onResume;

      {
         this.$onResume = var1;
      }

      public void onTransitionCancel(Transition var1) {
      }

      public void onTransitionEnd(Transition var1) {
      }

      public void onTransitionPause(Transition var1) {
      }

      public void onTransitionResume(Transition var1) {
         this.$onResume.invoke(var1);
      }

      public void onTransitionStart(Transition var1) {
      }
   };
   var0.addListener(var2);
   return var2;
}

public inline fun Transition.doOnStart(crossinline action: (Transition) -> Unit): TransitionListener {
   var var2: TransitionListener = new TransitionListener(var1) {
      final Function1 $onStart;

      {
         this.$onStart = var1;
      }

      public void onTransitionCancel(Transition var1) {
      }

      public void onTransitionEnd(Transition var1) {
      }

      public void onTransitionPause(Transition var1) {
      }

      public void onTransitionResume(Transition var1) {
      }

      public void onTransitionStart(Transition var1) {
         this.$onStart.invoke(var1);
      }
   };
   var0.addListener(var2);
   return var2;
}

