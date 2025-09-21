package androidx.core.view

import android.view.View
import android.view.ViewGroup
import android.view.ViewGroup.MarginLayoutParams
import kotlin.coroutines.Continuation
import kotlin.coroutines.intrinsics.IntrinsicsKt
import kotlin.jvm.functions.Function2

public final val children: Sequence<View>
   public final get() {
      return new Sequence<View>(var0) {
         final ViewGroup $this_children;

         {
            this.$this_children = var1;
         }

         public java.util.Iterator<View> iterator() {
            return ViewGroupKt.iterator(this.$this_children);
         }
      };
   }

public final val descendants: Sequence<View>
   public final get() {
      return SequencesKt.sequence((new Function2<SequenceScope<? super View>, Continuation<? super Unit>, Object>(var0, null) {
         final ViewGroup $this_descendants;
         int I$0;
         int I$1;
         private Object L$0;
         Object L$1;
         Object L$2;
         int label;

         {
            super(2, var2);
            this.$this_descendants = var1;
         }

         public final Continuation<Unit> create(Object var1, Continuation<?> var2) {
            var var3: Function2 = new <anonymous constructor>(this.$this_descendants, var2);
            var3.L$0 = var1;
            return var3 as Continuation<Unit>;
         }

         public final Object invoke(SequenceScope<? super View> var1, Continuation<? super Unit> var2) {
            return (this.create(var1, var2) as <unrepresentable>).invokeSuspend(Unit.INSTANCE);
         }

         // $VF: Irreducible bytecode was duplicated to produce valid code
         public final Object invokeSuspend(Object var1) {
            var var9: Any = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            var var5: Int;
            var var6: SequenceScope;
            var var14: Int;
            var var22: ViewGroup;
            if (this.label != 0) {
               if (this.label != 1) {
                  if (this.label != 2) {
                     throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                  }

                  var var3: Int = this.I$1;
                  var14 = this.I$0;
                  var var8: ViewGroup = this.L$1 as ViewGroup;
                  var var7: SequenceScope = this.L$0 as SequenceScope;
                  ResultKt.throwOnFailure(var1);
                  var22 = var8;
                  var1 = this;
                  var6 = var7;
                  var5 = var14;
                  var14 = var3;
                  if (var14 >= var3) {
                     return Unit.INSTANCE;
                  }
               } else {
                  var var16: Int = this.I$1;
                  var14 = this.I$0;
                  var var25: View = this.L$2 as View;
                  var22 = this.L$1 as ViewGroup;
                  var6 = this.L$0 as SequenceScope;
                  ResultKt.throwOnFailure(var1);
                  var1 = this;
                  if (var25 is ViewGroup) {
                     var var26: Sequence = ViewGroupKt.getDescendants(var25 as ViewGroup);
                     this.L$0 = var6;
                     this.L$1 = var22;
                     this.L$2 = null;
                     this.I$0 = var14;
                     this.I$1 = var16;
                     this.label = 2;
                     if (var6.yieldAll(var26, this) === var9) {
                        return var9;
                     }

                     var22 = var22;
                     var1 = this;
                     var6 = var6;
                     var5 = var14;
                     var14 = var16;
                     if (var14 >= var16) {
                        return Unit.INSTANCE;
                     }
                  } else {
                     var5 = var14;
                     var14 = var16;
                     if (var14 >= var16) {
                        return Unit.INSTANCE;
                     }
                  }
               }
            } else {
               ResultKt.throwOnFailure(var1);
               var6 = this.L$0 as SequenceScope;
               var22 = this.$this_descendants;
               var5 = 0;
               var14 = this.$this_descendants.getChildCount();
               if (var14 <= 0) {
                  return Unit.INSTANCE;
               }

               var1 = this;
            }

            while (true) {
               var var20: Int = var5 + 1;
               var var27: View = var22.getChildAt(var5);
               var1.L$0 = var6;
               var1.L$1 = var22;
               var1.L$2 = var27;
               var1.I$0 = var20;
               var1.I$1 = var14;
               var1.label = 1;
               if (var6.yield(var27, var1) === var9) {
                  return var9;
               }

               var var17: Int = var14;
               if (var27 is ViewGroup) {
                  var var28: Sequence = ViewGroupKt.getDescendants(var27 as ViewGroup);
                  var1.L$0 = var6;
                  var1.L$1 = var22;
                  var1.L$2 = null;
                  var1.I$0 = var20;
                  var1.I$1 = var14;
                  var1.label = 2;
                  if (var6.yieldAll(var28, var1) === var9) {
                     return var9;
                  }

                  var22 = var22;
                  var1 = var1;
                  var6 = var6;
                  var5 = var20;
                  var14 = var14;
                  if (var20 >= var17) {
                     break;
                  }
               } else {
                  var5 = var20;
                  var14 = var14;
                  if (var20 >= var17) {
                     break;
                  }
               }
            }

            return Unit.INSTANCE;
         }
      }) as Function2);
   }

public final val size: Int
   public final inline get() {
      return var0.getChildCount();
   }

public inline operator fun ViewGroup.contains(view: View): Boolean {
   var var2: Boolean;
   if (var0.indexOfChild(var1) != -1) {
      var2 = true;
   } else {
      var2 = false;
   }

   return var2;
}

public inline fun ViewGroup.forEach(action: (View) -> Unit) {
   var var4: Int = var0.getChildCount();
   if (var4 > 0) {
      var var2: Int = 0;

      while (true) {
         var var3: Int = var2 + 1;
         var var5: View = var0.getChildAt(var2);
         var1.invoke(var5);
         if (var3 >= var4) {
            break;
         }

         var2 = var3;
      }
   }
}

public inline fun ViewGroup.forEachIndexed(action: (Int, View) -> Unit) {
   var var4: Int = var0.getChildCount();
   if (var4 > 0) {
      var var2: Int = 0;

      while (true) {
         var var3: Int = var2 + 1;
         var var5: View = var0.getChildAt(var2);
         var1.invoke(var2, var5);
         if (var3 >= var4) {
            break;
         }

         var2 = var3;
      }
   }
}

public operator fun ViewGroup.get(index: Int): View {
   var var2: View = var0.getChildAt(var1);
   if (var2 != null) {
      return var2;
   } else {
      var var3: StringBuilder = new StringBuilder();
      var3.append("Index: ");
      var3.append(var1);
      var3.append(", Size: ");
      var3.append(var0.getChildCount());
      throw new IndexOutOfBoundsException(var3.toString());
   }
}

public inline fun ViewGroup.isEmpty(): Boolean {
   var var1: Boolean;
   if (var0.getChildCount() == 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public inline fun ViewGroup.isNotEmpty(): Boolean {
   var var1: Boolean;
   if (var0.getChildCount() != 0) {
      var1 = true;
   } else {
      var1 = false;
   }

   return var1;
}

public operator fun ViewGroup.iterator(): MutableIterator<View> {
   return new java.util.Iterator<View>(var0) {
      final ViewGroup $this_iterator;
      private int index;

      {
         this.$this_iterator = var1;
      }

      @Override
      public boolean hasNext() {
         var var1: Boolean;
         if (this.index < this.$this_iterator.getChildCount()) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }

      public View next() {
         var var3: View = this.$this_iterator.getChildAt(this.index++);
         if (var3 != null) {
            return var3;
         } else {
            throw new IndexOutOfBoundsException();
         }
      }

      @Override
      public void remove() {
         var var2: ViewGroup = this.$this_iterator;
         var var1: Int = this.index - 1;
         this.index--;
         var2.removeViewAt(var1);
      }
   };
}

public inline operator fun ViewGroup.minusAssign(view: View) {
   var0.removeView(var1);
}

public inline operator fun ViewGroup.plusAssign(view: View) {
   var0.addView(var1);
}

public inline fun MarginLayoutParams.setMargins(size: Int) {
   var0.setMargins(var1, var1, var1, var1);
}

public inline fun MarginLayoutParams.updateMargins(left: Int, top: Int, right: Int, bottom: Int) {
   var0.setMargins(var1, var2, var3, var4);
}

@JvmSynthetic
fun `updateMargins$default`(var0: MarginLayoutParams, var1: Int, var2: Int, var3: Int, var4: Int, var5: Int, var6: Any) {
   if ((var5 and 1) != 0) {
      var1 = var0.leftMargin;
   }

   if ((var5 and 2) != 0) {
      var2 = var0.topMargin;
   }

   if ((var5 and 4) != 0) {
      var3 = var0.rightMargin;
   }

   if ((var5 and 8) != 0) {
      var4 = var0.bottomMargin;
   }

   var0.setMargins(var1, var2, var3, var4);
}

public inline fun MarginLayoutParams.updateMarginsRelative(start: Int, top: Int, end: Int, bottom: Int) {
   var0.setMarginStart(var1);
   var0.topMargin = var2;
   var0.setMarginEnd(var3);
   var0.bottomMargin = var4;
}

@JvmSynthetic
fun `updateMarginsRelative$default`(var0: MarginLayoutParams, var1: Int, var2: Int, var3: Int, var4: Int, var5: Int, var6: Any) {
   if ((var5 and 1) != 0) {
      var1 = var0.getMarginStart();
   }

   if ((var5 and 2) != 0) {
      var2 = var0.topMargin;
   }

   if ((var5 and 4) != 0) {
      var3 = var0.getMarginEnd();
   }

   if ((var5 and 8) != 0) {
      var4 = var0.bottomMargin;
   }

   var0.setMarginStart(var1);
   var0.topMargin = var2;
   var0.setMarginEnd(var3);
   var0.bottomMargin = var4;
}

