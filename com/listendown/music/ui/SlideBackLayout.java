package com.listendown.music.ui

import android.app.Activity
import android.content.Context
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.widget.FrameLayout
import androidx.customview.widget.ViewDragHelper
import androidx.customview.widget.ViewDragHelper.Callback
import com.nmmedit.protect.NativeUtil

class SlideBackLayout(context: Context, scrollableView: View) : FrameLayout(var1) {
   private final lateinit var activity: Activity
   private final val cancelHideHeightPercent: Float
   private final lateinit var decorView: ViewGroup
   private final lateinit var myRootView: View
   private final var screenHeight: Int
   private final val scrollableView: View
   private final var slideHeight: Float
   private final lateinit var viewDragHelper: ViewDragHelper
   public final var viewEnabled: Boolean
      internal set

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(632);
   }

   init {
      this.scrollableView = var2;
      this.cancelHideHeightPercent = 0.15F;
      this.viewEnabled = true;
      this.init(var1);
   }

   private fun init(context: Context) {
   }

   public fun bind() {
   }

   public open fun computeScroll() {
   }

   public open fun onInterceptTouchEvent(event: MotionEvent): Boolean {
   }

   public open fun onTouchEvent(event: MotionEvent): Boolean {
   }

   internal inner class DragCallback : Callback {
      SlideBackLayout this$0;

      @JvmStatic
      fun {
         NativeUtil.classes2Init0(58);
      }


      public open fun clampViewPositionHorizontal(child: View, left: Int, dx: Int): Int {
      }

      public open fun clampViewPositionVertical(child: View, top: Int, dy: Int): Int {
      }

      public open fun getViewVerticalDragRange(child: View): Int {
      }

      public open fun onViewPositionChanged(changedView: View, left: Int, top: Int, dx: Int, dy: Int) {
      }

      public open fun onViewReleased(releasedChild: View, xvel: Float, yvel: Float) {
      }

      public open fun tryCaptureView(child: View, pointerId: Int): Boolean {
      }
   }
}
