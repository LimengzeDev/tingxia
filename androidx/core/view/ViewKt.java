package androidx.core.view

import android.graphics.Bitmap
import android.graphics.Canvas
import android.graphics.Bitmap.Config
import android.view.View
import android.view.ViewGroup
import android.view.ViewParent
import android.view.View.OnAttachStateChangeListener
import android.view.View.OnLayoutChangeListener
import android.view.ViewGroup.LayoutParams
import android.view.ViewGroup.MarginLayoutParams
import java.util.Objects
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function0
import kotlin.jvm.functions.Function1
import kotlin.jvm.functions.Function2
import kotlin.jvm.internal.Intrinsics

public final val allViews: Sequence<View>
   public final get() {
      return SequencesKt.sequence((new Function2<SequenceScope<? super View>, Continuation<? super Unit>, Object>(var0, null) {
         final View $this_allViews;
         private Object L$0;
         int label;

         {
            super(2, var2);
            this.$this_allViews = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_allViews, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super View> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         public final Object invokeSuspend(Object var1) {
            var var4: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            if (this.label != 0) {
               if (this.label != 1) {
                  if (this.label != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  ResultKt.throwOnFailure(var1);
                  return Unit.INSTANCE;
               }

               var var3: SequenceScope = this.L$0 as SequenceScope;
               ResultKt.throwOnFailure(var1);
               var1 = var3;
            } else {
               ResultKt.throwOnFailure(var1);
               var var8: SequenceScope = this.L$0 as SequenceScope;
               var var5: View = this.$this_allViews;
               var var6: Continuation = this as Continuation;
               this.L$0 = var8;
               this.label = 1;
               var1 = var8;
               if (var8.yield(var5, var6) === var4) {
                  return var4;
               }
            }

            if (this.$this_allViews is ViewGroup) {
               var var10: Sequence = ViewGroupKt.getDescendants(this.$this_allViews as ViewGroup);
               var var11: Continuation = this as Continuation;
               this.L$0 = null;
               this.label = 2;
               if (var1.yieldAll(var10, var11) === var4) {
                  return var4;
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

public final val ancestors: Sequence<ViewParent>
   public final get() {
      return SequencesKt.generateSequence(var0.getParent(), <unrepresentable>.INSTANCE);
   }

public final var isGone: Boolean
   public final inline get() {
      var var1: Boolean;
      if (var0.getVisibility() == 8) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final inline set(value) {
      var var2: Byte;
      if (var1) {
         var2 = 8;
      } else {
         var2 = 0;
      }

      var0.setVisibility(var2);
   }

public final var isInvisible: Boolean
   public final inline get() {
      var var1: Boolean;
      if (var0.getVisibility() == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final inline set(value) {
      var var2: Byte;
      if (var1) {
         var2 = 4;
      } else {
         var2 = 0;
      }

      var0.setVisibility(var2);
   }

public final var isVisible: Boolean
   public final inline get() {
      var var1: Boolean;
      if (var0.getVisibility() == 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public final inline set(value) {
      var var2: Byte;
      if (var1) {
         var2 = 0;
      } else {
         var2 = 8;
      }

      var0.setVisibility(var2);
   }

public final val marginBottom: Int
   public final inline get() {
      var var2: LayoutParams = var0.getLayoutParams();
      var var3: MarginLayoutParams;
      if (var2 is MarginLayoutParams) {
         var3 = var2 as MarginLayoutParams;
      } else {
         var3 = null;
      }

      var var1: Int;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.bottomMargin;
      }

      return var1;
   }

public final val marginEnd: Int
   public final inline get() {
      var var2: LayoutParams = var0.getLayoutParams();
      var var1: Int;
      if (var2 is MarginLayoutParams) {
         var1 = MarginLayoutParamsCompat.getMarginEnd(var2 as MarginLayoutParams);
      } else {
         var1 = 0;
      }

      return var1;
   }

public final val marginLeft: Int
   public final inline get() {
      var var2: LayoutParams = var0.getLayoutParams();
      var var3: MarginLayoutParams;
      if (var2 is MarginLayoutParams) {
         var3 = var2 as MarginLayoutParams;
      } else {
         var3 = null;
      }

      var var1: Int;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.leftMargin;
      }

      return var1;
   }

public final val marginRight: Int
   public final inline get() {
      var var2: LayoutParams = var0.getLayoutParams();
      var var3: MarginLayoutParams;
      if (var2 is MarginLayoutParams) {
         var3 = var2 as MarginLayoutParams;
      } else {
         var3 = null;
      }

      var var1: Int;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.rightMargin;
      }

      return var1;
   }

public final val marginStart: Int
   public final inline get() {
      var var2: LayoutParams = var0.getLayoutParams();
      var var1: Int;
      if (var2 is MarginLayoutParams) {
         var1 = MarginLayoutParamsCompat.getMarginStart(var2 as MarginLayoutParams);
      } else {
         var1 = 0;
      }

      return var1;
   }

public final val marginTop: Int
   public final inline get() {
      var var2: LayoutParams = var0.getLayoutParams();
      var var3: MarginLayoutParams;
      if (var2 is MarginLayoutParams) {
         var3 = var2 as MarginLayoutParams;
      } else {
         var3 = null;
      }

      var var1: Int;
      if (var3 == null) {
         var1 = 0;
      } else {
         var1 = var3.topMargin;
      }

      return var1;
   }

public inline fun View.doOnAttach(crossinline action: (View) -> Unit) {
   if (ViewCompat.isAttachedToWindow(var0)) {
      var1.invoke(var0);
   } else {
      var0.addOnAttachStateChangeListener(new OnAttachStateChangeListener(var0, var1) {
         final Function1<View, Unit> $action;
         final View $this_doOnAttach;

         {
            this.$this_doOnAttach = var1;
            this.$action = var2;
         }

         public void onViewAttachedToWindow(View var1) {
            this.$this_doOnAttach.removeOnAttachStateChangeListener(this);
            this.$action.invoke(var1);
         }

         public void onViewDetachedFromWindow(View var1) {
         }
      });
   }
}

public inline fun View.doOnDetach(crossinline action: (View) -> Unit) {
   if (!ViewCompat.isAttachedToWindow(var0)) {
      var1.invoke(var0);
   } else {
      var0.addOnAttachStateChangeListener(new OnAttachStateChangeListener(var0, var1) {
         final Function1<View, Unit> $action;
         final View $this_doOnDetach;

         {
            this.$this_doOnDetach = var1;
            this.$action = var2;
         }

         public void onViewAttachedToWindow(View var1) {
         }

         public void onViewDetachedFromWindow(View var1) {
            this.$this_doOnDetach.removeOnAttachStateChangeListener(this);
            this.$action.invoke(var1);
         }
      });
   }
}

public inline fun View.doOnLayout(crossinline action: (View) -> Unit) {
   if (ViewCompat.isLaidOut(var0) && !var0.isLayoutRequested()) {
      var1.invoke(var0);
   } else {
      var0.addOnLayoutChangeListener(new OnLayoutChangeListener(var1) {
         final Function1 $action$inlined;

         {
            this.$action$inlined = var1;
         }

         public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
            var1.removeOnLayoutChangeListener(this);
            this.$action$inlined.invoke(var1);
         }
      });
   }
}

public inline fun View.doOnNextLayout(crossinline action: (View) -> Unit) {
   var0.addOnLayoutChangeListener(new OnLayoutChangeListener(var1) {
      final Function1<View, Unit> $action;

      {
         this.$action = var1;
      }

      public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
         var1.removeOnLayoutChangeListener(this);
         this.$action.invoke(var1);
      }
   });
}

public inline fun View.doOnPreDraw(crossinline action: (View) -> Unit): OneShotPreDrawListener {
   var var2: OneShotPreDrawListener = OneShotPreDrawListener.add(var0, new Runnable(var1, var0) {
      final Function1<View, Unit> $action;
      final View $this_doOnPreDraw;

      {
         this.$action = var1;
         this.$this_doOnPreDraw = var2;
      }

      @Override
      public final void run() {
         this.$action.invoke(this.$this_doOnPreDraw);
      }
   });
   return var2;
}

public fun View.drawToBitmap(config: Config): Bitmap {
   if (ViewCompat.isLaidOut(var0)) {
      var var2: Bitmap = Bitmap.createBitmap(var0.getWidth(), var0.getHeight(), var1);
      var var3: Canvas = new Canvas(var2);
      var3.translate(-((float)var0.getScrollX()), -((float)var0.getScrollY()));
      var0.draw(var3);
      return var2;
   } else {
      throw new IllegalStateException("View needs to be laid out before calling drawToBitmap()");
   }
}

@JvmSynthetic
fun `drawToBitmap$default`(var0: View, var1: Config, var2: Int, var3: Any): Bitmap {
   if ((var2 and 1) != 0) {
      var1 = Config.ARGB_8888;
   }

   return drawToBitmap(var0, var1);
}

public inline fun View.postDelayed(delayInMillis: Long, crossinline action: () -> Unit): Runnable {
   var var4: Runnable = new Runnable(var3) {
      final Function0<Unit> $action;

      {
         this.$action = var1;
      }

      @Override
      public final void run() {
         this.$action.invoke();
      }
   };
   var0.postDelayed(var4, var1);
   return var4;
}

public inline fun View.postOnAnimationDelayed(delayInMillis: Long, crossinline action: () -> Unit): Runnable {
   var var4: Runnable = new Runnable(var3) {
      final Function0<Unit> $action;

      {
         this.$action = var1;
      }

      @Override
      public final void run() {
         this.$action.invoke();
      }
   };
   var0.postOnAnimationDelayed(var4, var1);
   return var4;
}

public inline fun View.setPadding(size: Int) {
   var0.setPadding(var1, var1, var1, var1);
}

public inline fun View.updateLayoutParams(block: (LayoutParams) -> Unit) {
   var var2: LayoutParams = var0.getLayoutParams();
   Objects.requireNonNull(var2, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
   var1.invoke(var2);
   var0.setLayoutParams(var2);
}

@JvmSynthetic
public inline fun <reified T : LayoutParams> View.updateLayoutParams(block: (T) -> Unit) {
   var var2: LayoutParams = var0.getLayoutParams();
   Intrinsics.reifiedOperationMarker(1, "T");
   var var3: LayoutParams = var2;
   var1.invoke(var2);
   var0.setLayoutParams(var3);
}

public inline fun View.updatePadding(left: Int, top: Int, right: Int, bottom: Int) {
   var0.setPadding(var1, var2, var3, var4);
}

@JvmSynthetic
fun `updatePadding$default`(var0: View, var1: Int, var2: Int, var3: Int, var4: Int, var5: Int, var6: Any) {
   if ((var5 and 1) != 0) {
      var1 = var0.getPaddingLeft();
   }

   if ((var5 and 2) != 0) {
      var2 = var0.getPaddingTop();
   }

   if ((var5 and 4) != 0) {
      var3 = var0.getPaddingRight();
   }

   if ((var5 and 8) != 0) {
      var4 = var0.getPaddingBottom();
   }

   var0.setPadding(var1, var2, var3, var4);
}

public inline fun View.updatePaddingRelative(start: Int, top: Int, end: Int, bottom: Int) {
   var0.setPaddingRelative(var1, var2, var3, var4);
}

@JvmSynthetic
fun `updatePaddingRelative$default`(var0: View, var1: Int, var2: Int, var3: Int, var4: Int, var5: Int, var6: Any) {
   if ((var5 and 1) != 0) {
      var1 = var0.getPaddingStart();
   }

   if ((var5 and 2) != 0) {
      var2 = var0.getPaddingTop();
   }

   if ((var5 and 4) != 0) {
      var3 = var0.getPaddingEnd();
   }

   if ((var5 and 8) != 0) {
      var4 = var0.getPaddingBottom();
   }

   var0.setPaddingRelative(var1, var2, var3, var4);
}

