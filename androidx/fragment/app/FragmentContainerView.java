package androidx.fragment.app

import android.animation.LayoutTransition
import android.content.Context
import android.content.res.TypedArray
import android.graphics.Canvas
import android.os.Build.VERSION
import android.util.AttributeSet
import android.view.View
import android.view.ViewGroup
import android.view.WindowInsets
import android.view.View.OnApplyWindowInsetsListener
import android.view.ViewGroup.LayoutParams
import android.widget.FrameLayout
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.fragment.R
import java.util.ArrayList
import kotlin.jvm.internal.Intrinsics

class FragmentContainerView : FrameLayout {
   private final var applyWindowInsetsListener: OnApplyWindowInsetsListener?
   private final val disappearingFragmentChildren: MutableList<View> = (new ArrayList()) as java.util.List
   private final var drawDisappearingViewsFirst: Boolean
   private final val transitioningFragmentViews: MutableList<View> = (new ArrayList()) as java.util.List

   public constructor(context: Context) : super(var1) {
      this.drawDisappearingViewsFirst = true;
   }

   fun FragmentContainerView(var1: Context, var2: AttributeSet) {
      this(var1, var2, 0, 4, null);
   }

   public constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(var1, var2, var3) {
      this.drawDisappearingViewsFirst = true;
      if (var2 != null) {
         var var4: java.lang.String = var2.getClassAttribute();
         var var5: IntArray = R.styleable.FragmentContainerView;
         var var9: TypedArray = var1.obtainStyledAttributes(var2, var5, 0, 0);
         var var6: java.lang.String;
         var var7: java.lang.String;
         if (var4 == null) {
            var6 = var9.getString(R.styleable.FragmentContainerView_android_name);
            var7 = "android:name";
         } else {
            var7 = "class";
            var6 = var4;
         }

         var9.recycle();
         if (var6 != null && !this.isInEditMode()) {
            var var8: StringBuilder = new StringBuilder();
            var8.append("FragmentContainerView must be within a FragmentActivity to use ");
            var8.append(var7);
            var8.append("=\"");
            var8.append((Object)var6);
            var8.append('"');
            throw new UnsupportedOperationException(var8.toString());
         }
      }
   }

   internal constructor(context: Context, attrs: AttributeSet, fm: FragmentManager) : super(var1, var2) {
      this.drawDisappearingViewsFirst = true;
      var var6: java.lang.String = var2.getClassAttribute();
      var var5: IntArray = R.styleable.FragmentContainerView;
      var var7: TypedArray = var1.obtainStyledAttributes(var2, var5, 0, 0);
      var var10: java.lang.String = var6;
      if (var6 == null) {
         var10 = var7.getString(R.styleable.FragmentContainerView_android_name);
      }

      var6 = var7.getString(R.styleable.FragmentContainerView_android_tag);
      var7.recycle();
      var var4: Int = this.getId();
      if (var10 != null && var3.findFragmentById(var4) == null) {
         if (var4 == -1) {
            var var8: java.lang.String;
            if (var6 != null) {
               var8 = Intrinsics.stringPlus(" with tag ", var6);
            } else {
               var8 = "";
            }

            var var9: StringBuilder = new StringBuilder();
            var9.append("FragmentContainerView must have an android:id to add Fragment ");
            var9.append((Object)var10);
            var9.append(var8);
            throw new IllegalStateException(var9.toString());
         }

         var var11: Fragment = var3.getFragmentFactory().instantiate(var1.getClassLoader(), var10);
         var11.onInflate(var1, var2, null);
         var3.beginTransaction().setReorderingAllowed(true).add(this as ViewGroup, var11, var6).commitNowAllowingStateLoss();
      }

      var3.onContainerAvailable(this);
   }

   private fun addDisappearingFragmentView(v: View) {
      if (this.transitioningFragmentViews.contains(var1)) {
         this.disappearingFragmentChildren.add(var1);
      }
   }

   public open fun addView(child: View, index: Int, params: LayoutParams?) {
      if (FragmentManager.getViewFragment(var1) != null) {
         super.addView(var1, var2, var3);
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("Views added to a FragmentContainerView must be associated with a Fragment. View ");
         var4.append(var1);
         var4.append(" is not associated with a Fragment.");
         throw (new IllegalStateException(var4.toString().toString())) as java.lang.Throwable;
      }
   }

   public open fun dispatchApplyWindowInsets(insets: WindowInsets): WindowInsets {
      var var5: WindowInsetsCompat = WindowInsetsCompat.toWindowInsetsCompat(var1);
      if (this.applyWindowInsetsListener != null) {
         var var7: FragmentContainerView.Api20Impl = FragmentContainerView.Api20Impl.INSTANCE;
         var var6: OnApplyWindowInsetsListener = this.applyWindowInsetsListener;
         var5 = WindowInsetsCompat.toWindowInsetsCompat(var7.onApplyWindowInsets(var6, this as View, var1));
      } else {
         var5 = ViewCompat.onApplyWindowInsets(this as View, var5);
      }

      if (!var5.isConsumed()) {
         var var2: Int = 0;
         var var4: Int = this.getChildCount();
         if (var4 > 0) {
            while (true) {
               var var3: Int = var2 + 1;
               ViewCompat.dispatchApplyWindowInsets(this.getChildAt(var2), var5);
               if (var3 >= var4) {
                  break;
               }

               var2 = var3;
            }
         }
      }

      return var1;
   }

   protected open fun dispatchDraw(canvas: Canvas) {
      if (this.drawDisappearingViewsFirst) {
         var var2: java.util.Iterator = this.disappearingFragmentChildren.iterator();

         while (var2.hasNext()) {
            super.drawChild(var1, var2.next() as View, this.getDrawingTime());
         }
      }

      super.dispatchDraw(var1);
   }

   protected open fun drawChild(canvas: Canvas, child: View, drawingTime: Long): Boolean {
      return (!this.drawDisappearingViewsFirst || !(this.disappearingFragmentChildren.isEmpty() xor true) || !this.disappearingFragmentChildren.contains(var2))
         && super.drawChild(var1, var2, var3);
   }

   public open fun endViewTransition(view: View) {
      this.transitioningFragmentViews.remove(var1);
      if (this.disappearingFragmentChildren.remove(var1)) {
         this.drawDisappearingViewsFirst = true;
      }

      super.endViewTransition(var1);
   }

   public fun <F : Fragment?> getFragment(): F {
      return (F)FragmentManager.findFragmentManager(this as View).findFragmentById(this.getId());
   }

   public open fun onApplyWindowInsets(insets: WindowInsets): WindowInsets {
      return var1;
   }

   public open fun removeAllViewsInLayout() {
      var var1: Int = this.getChildCount() - 1;
      if (var1 >= 0) {
         while (true) {
            var var2: Int = var1 - 1;
            var var3: View = this.getChildAt(var1);
            this.addDisappearingFragmentView(var3);
            if (var2 < 0) {
               break;
            }

            var1 = var2;
         }
      }

      super.removeAllViewsInLayout();
   }

   public open fun removeView(view: View) {
      this.addDisappearingFragmentView(var1);
      super.removeView(var1);
   }

   public open fun removeViewAt(index: Int) {
      var var2: View = this.getChildAt(var1);
      this.addDisappearingFragmentView(var2);
      super.removeViewAt(var1);
   }

   public open fun removeViewInLayout(view: View) {
      this.addDisappearingFragmentView(var1);
      super.removeViewInLayout(var1);
   }

   public open fun removeViews(start: Int, count: Int) {
      var var5: Int = var1 + var2;
      if (var1 < var1 + var2) {
         var var3: Int = var1;

         while (true) {
            var var4: Int = var3 + 1;
            var var6: View = this.getChildAt(var3);
            this.addDisappearingFragmentView(var6);
            if (var4 >= var5) {
               break;
            }

            var3 = var4;
         }
      }

      super.removeViews(var1, var2);
   }

   public open fun removeViewsInLayout(start: Int, count: Int) {
      var var5: Int = var1 + var2;
      if (var1 < var1 + var2) {
         var var3: Int = var1;

         while (true) {
            var var4: Int = var3 + 1;
            var var6: View = this.getChildAt(var3);
            this.addDisappearingFragmentView(var6);
            if (var4 >= var5) {
               break;
            }

            var3 = var4;
         }
      }

      super.removeViewsInLayout(var1, var2);
   }

   internal fun setDrawDisappearingViewsLast(drawDisappearingViewsFirst: Boolean) {
      this.drawDisappearingViewsFirst = var1;
   }

   public open fun setLayoutTransition(transition: LayoutTransition?) {
      if (VERSION.SDK_INT < 18) {
         super.setLayoutTransition(var1);
      } else {
         throw new UnsupportedOperationException("FragmentContainerView does not support Layout Transitions or animateLayoutChanges=\"true\".");
      }
   }

   public open fun setOnApplyWindowInsetsListener(listener: OnApplyWindowInsetsListener) {
      this.applyWindowInsetsListener = var1;
   }

   public open fun startViewTransition(view: View) {
      if (var1.getParent() === this) {
         this.transitioningFragmentViews.add(var1);
      }

      super.startViewTransition(var1);
   }

   internal object Api20Impl private constructor() {
      @JvmStatic
      public FragmentContainerView.Api20Impl INSTANCE = new FragmentContainerView.Api20Impl();


      public fun onApplyWindowInsets(onApplyWindowInsetsListener: OnApplyWindowInsetsListener, v: View, insets: WindowInsets): WindowInsets {
         var var4: WindowInsets = var1.onApplyWindowInsets(var2, var3);
         return var4;
      }
   }
}
