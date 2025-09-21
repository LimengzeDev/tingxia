package com.listendown.music.widget

import android.content.Context
import android.util.AttributeSet
import android.view.MotionEvent
import androidx.recyclerview.widget.RecyclerView
import com.nmmedit.protect.NativeUtil

internal class RecyclerViewAtViewPager2 : RecyclerView {
   private final var startX: Int
   private final var startY: Int

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(257);
   }

   public constructor(context: Context) : super(var1)
   public constructor(context: Context, attrs: AttributeSet?) : super(var1, var2)
   public constructor(context: Context, attrs: AttributeSet?, defStyleAttr: Int) : super(var1, var2, var3)
   public open fun dispatchTouchEvent(ev: MotionEvent): Boolean {
   }
}
