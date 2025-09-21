package com.listendown.music.widget

import android.content.Context
import android.util.AttributeSet
import androidx.recyclerview.widget.GridLayoutManager
import com.nmmedit.protect.NativeUtil

class MyGridLayoutManager : GridLayoutManager {
   private final var isScrollEnabled: Boolean = true

   @JvmStatic
   fun {
      NativeUtil.classes2Init0(269);
   }

   public constructor(context: Context?, spanCount: Int) : super(var1, var2)
   public constructor(context: Context?, spanCount: Int, orientation: Int, reverseLayout: Boolean) : super(var1, var2, var3, var4)
   public constructor(context: Context?, attrs: AttributeSet?, defStyleAttr: Int, defStyleRes: Int) : super(var1, var2, var3, var4)
   public open fun canScrollVertically(): Boolean {
   }

   public fun setScrollEnabled(flag: Boolean) {
   }
}
