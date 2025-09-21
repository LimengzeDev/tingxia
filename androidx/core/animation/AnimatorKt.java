package androidx.core.animation

import android.animation.Animator
import android.animation.Animator.AnimatorListener
import android.animation.Animator.AnimatorPauseListener
import kotlin.jvm.functions.Function1

public inline fun Animator.addListener(
   crossinline onEnd: (Animator) -> Unit,
   crossinline onStart: (Animator) -> Unit,
   crossinline onCancel: (Animator) -> Unit,
   crossinline onRepeat: (Animator) -> Unit
): AnimatorListener {
   var var5: AnimatorListener = new AnimatorListener(var4, var1, var3, var2) {
      final Function1<Animator, Unit> $onCancel;
      final Function1<Animator, Unit> $onEnd;
      final Function1<Animator, Unit> $onRepeat;
      final Function1<Animator, Unit> $onStart;

      {
         this.$onRepeat = var1;
         this.$onEnd = var2;
         this.$onCancel = var3;
         this.$onStart = var4;
      }

      public void onAnimationCancel(Animator var1) {
         this.$onCancel.invoke(var1);
      }

      public void onAnimationEnd(Animator var1) {
         this.$onEnd.invoke(var1);
      }

      public void onAnimationRepeat(Animator var1) {
         this.$onRepeat.invoke(var1);
      }

      public void onAnimationStart(Animator var1) {
         this.$onStart.invoke(var1);
      }
   };
   var0.addListener(var5);
   return var5;
}

@JvmSynthetic
fun `addListener$default`(var0: Animator, var1: Function1, var2: Function1, var3: Function1, var4: Function1, var5: Int, var6: Any): AnimatorListener {
   if ((var5 and 1) != 0) {
      var1 = <unrepresentable>.INSTANCE;
   }

   if ((var5 and 2) != 0) {
      var2 = <unrepresentable>.INSTANCE;
   }

   if ((var5 and 4) != 0) {
      var3 = <unrepresentable>.INSTANCE;
   }

   if ((var5 and 8) != 0) {
      var4 = <unrepresentable>.INSTANCE;
   }

   var var7: AnimatorListener = new AnimatorListener(var4, var1, var3, var2) {
      final Function1<Animator, Unit> $onCancel;
      final Function1<Animator, Unit> $onEnd;
      final Function1<Animator, Unit> $onRepeat;
      final Function1<Animator, Unit> $onStart;

      {
         this.$onRepeat = var1;
         this.$onEnd = var2;
         this.$onCancel = var3;
         this.$onStart = var4;
      }

      public void onAnimationCancel(Animator var1) {
         this.$onCancel.invoke(var1);
      }

      public void onAnimationEnd(Animator var1) {
         this.$onEnd.invoke(var1);
      }

      public void onAnimationRepeat(Animator var1) {
         this.$onRepeat.invoke(var1);
      }

      public void onAnimationStart(Animator var1) {
         this.$onStart.invoke(var1);
      }
   };
   var0.addListener(var7);
   return var7;
}

public inline fun Animator.addPauseListener(crossinline onResume: (Animator) -> Unit, crossinline onPause: (Animator) -> Unit): AnimatorPauseListener {
   var var3: AnimatorPauseListener = new AnimatorPauseListener(var2, var1) {
      final Function1<Animator, Unit> $onPause;
      final Function1<Animator, Unit> $onResume;

      {
         this.$onPause = var1;
         this.$onResume = var2;
      }

      public void onAnimationPause(Animator var1) {
         this.$onPause.invoke(var1);
      }

      public void onAnimationResume(Animator var1) {
         this.$onResume.invoke(var1);
      }
   };
   var0.addPauseListener(var3);
   return var3;
}

@JvmSynthetic
fun `addPauseListener$default`(var0: Animator, var1: Function1, var2: Function1, var3: Int, var4: Any): AnimatorPauseListener {
   if ((var3 and 1) != 0) {
      var1 = <unrepresentable>.INSTANCE;
   }

   if ((var3 and 2) != 0) {
      var2 = <unrepresentable>.INSTANCE;
   }

   var var5: AnimatorPauseListener = new AnimatorPauseListener(var2, var1) {
      final Function1<Animator, Unit> $onPause;
      final Function1<Animator, Unit> $onResume;

      {
         this.$onPause = var1;
         this.$onResume = var2;
      }

      public void onAnimationPause(Animator var1) {
         this.$onPause.invoke(var1);
      }

      public void onAnimationResume(Animator var1) {
         this.$onResume.invoke(var1);
      }
   };
   var0.addPauseListener(var5);
   return var5;
}

public inline fun Animator.doOnCancel(crossinline action: (Animator) -> Unit): AnimatorListener {
   var var2: AnimatorListener = new AnimatorListener(var1) {
      final Function1 $onCancel;

      {
         this.$onCancel = var1;
      }

      public void onAnimationCancel(Animator var1) {
         this.$onCancel.invoke(var1);
      }

      public void onAnimationEnd(Animator var1) {
      }

      public void onAnimationRepeat(Animator var1) {
      }

      public void onAnimationStart(Animator var1) {
      }
   };
   var0.addListener(var2);
   return var2;
}

public inline fun Animator.doOnEnd(crossinline action: (Animator) -> Unit): AnimatorListener {
   var var2: AnimatorListener = new AnimatorListener(var1) {
      final Function1 $onEnd;

      {
         this.$onEnd = var1;
      }

      public void onAnimationCancel(Animator var1) {
      }

      public void onAnimationEnd(Animator var1) {
         this.$onEnd.invoke(var1);
      }

      public void onAnimationRepeat(Animator var1) {
      }

      public void onAnimationStart(Animator var1) {
      }
   };
   var0.addListener(var2);
   return var2;
}

public inline fun Animator.doOnPause(crossinline action: (Animator) -> Unit): AnimatorPauseListener {
   var var2: AnimatorPauseListener = new AnimatorPauseListener(var1) {
      final Function1 $onPause;

      {
         this.$onPause = var1;
      }

      public void onAnimationPause(Animator var1) {
         this.$onPause.invoke(var1);
      }

      public void onAnimationResume(Animator var1) {
      }
   };
   var0.addPauseListener(var2);
   return var2;
}

public inline fun Animator.doOnRepeat(crossinline action: (Animator) -> Unit): AnimatorListener {
   var var2: AnimatorListener = new AnimatorListener(var1) {
      final Function1 $onRepeat;

      {
         this.$onRepeat = var1;
      }

      public void onAnimationCancel(Animator var1) {
      }

      public void onAnimationEnd(Animator var1) {
      }

      public void onAnimationRepeat(Animator var1) {
         this.$onRepeat.invoke(var1);
      }

      public void onAnimationStart(Animator var1) {
      }
   };
   var0.addListener(var2);
   return var2;
}

public inline fun Animator.doOnResume(crossinline action: (Animator) -> Unit): AnimatorPauseListener {
   var var2: AnimatorPauseListener = new AnimatorPauseListener(var1) {
      final Function1 $onResume;

      {
         this.$onResume = var1;
      }

      public void onAnimationPause(Animator var1) {
      }

      public void onAnimationResume(Animator var1) {
         this.$onResume.invoke(var1);
      }
   };
   var0.addPauseListener(var2);
   return var2;
}

public inline fun Animator.doOnStart(crossinline action: (Animator) -> Unit): AnimatorListener {
   var var2: AnimatorListener = new AnimatorListener(var1) {
      final Function1 $onStart;

      {
         this.$onStart = var1;
      }

      public void onAnimationCancel(Animator var1) {
      }

      public void onAnimationEnd(Animator var1) {
      }

      public void onAnimationRepeat(Animator var1) {
      }

      public void onAnimationStart(Animator var1) {
         this.$onStart.invoke(var1);
      }
   };
   var0.addListener(var2);
   return var2;
}

