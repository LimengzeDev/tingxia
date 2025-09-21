package androidx.databinding.adapters;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.OnHierarchyChangeListener;
import android.view.animation.Animation;
import android.view.animation.Animation.AnimationListener;

public class ViewGroupBindingAdapter {
   public static void setAnimateLayoutChanges(ViewGroup var0, boolean var1) {
      if (var1) {
         var0.setLayoutTransition(new LayoutTransition());
      } else {
         var0.setLayoutTransition(null);
      }
   }

   public static void setListener(
      ViewGroup var0,
      ViewGroupBindingAdapter.OnAnimationStart var1,
      ViewGroupBindingAdapter.OnAnimationEnd var2,
      ViewGroupBindingAdapter.OnAnimationRepeat var3
   ) {
      if (var1 == null && var2 == null && var3 == null) {
         var0.setLayoutAnimationListener(null);
      } else {
         var0.setLayoutAnimationListener(new AnimationListener(var1, var2, var3) {
            final ViewGroupBindingAdapter.OnAnimationEnd val$end;
            final ViewGroupBindingAdapter.OnAnimationRepeat val$repeat;
            final ViewGroupBindingAdapter.OnAnimationStart val$start;

            {
               this.val$start = var1;
               this.val$end = var2;
               this.val$repeat = var3;
            }

            public void onAnimationEnd(Animation var1) {
               ViewGroupBindingAdapter.OnAnimationEnd var2 = this.val$end;
               if (var2 != null) {
                  var2.onAnimationEnd(var1);
               }
            }

            public void onAnimationRepeat(Animation var1) {
               ViewGroupBindingAdapter.OnAnimationRepeat var2 = this.val$repeat;
               if (var2 != null) {
                  var2.onAnimationRepeat(var1);
               }
            }

            public void onAnimationStart(Animation var1) {
               ViewGroupBindingAdapter.OnAnimationStart var2 = this.val$start;
               if (var2 != null) {
                  var2.onAnimationStart(var1);
               }
            }
         });
      }
   }

   public static void setListener(ViewGroup var0, ViewGroupBindingAdapter.OnChildViewAdded var1, ViewGroupBindingAdapter.OnChildViewRemoved var2) {
      if (var1 == null && var2 == null) {
         var0.setOnHierarchyChangeListener(null);
      } else {
         var0.setOnHierarchyChangeListener(new OnHierarchyChangeListener(var1, var2) {
            final ViewGroupBindingAdapter.OnChildViewAdded val$added;
            final ViewGroupBindingAdapter.OnChildViewRemoved val$removed;

            {
               this.val$added = var1;
               this.val$removed = var2;
            }

            public void onChildViewAdded(View var1, View var2) {
               ViewGroupBindingAdapter.OnChildViewAdded var3 = this.val$added;
               if (var3 != null) {
                  var3.onChildViewAdded(var1, var2);
               }
            }

            public void onChildViewRemoved(View var1, View var2) {
               ViewGroupBindingAdapter.OnChildViewRemoved var3 = this.val$removed;
               if (var3 != null) {
                  var3.onChildViewRemoved(var1, var2);
               }
            }
         });
      }
   }

   public interface OnAnimationEnd {
      void onAnimationEnd(Animation var1);
   }

   public interface OnAnimationRepeat {
      void onAnimationRepeat(Animation var1);
   }

   public interface OnAnimationStart {
      void onAnimationStart(Animation var1);
   }

   public interface OnChildViewAdded {
      void onChildViewAdded(View var1, View var2);
   }

   public interface OnChildViewRemoved {
      void onChildViewRemoved(View var1, View var2);
   }
}
