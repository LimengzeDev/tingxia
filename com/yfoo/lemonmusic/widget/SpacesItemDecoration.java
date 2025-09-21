package com.yfoo.lemonmusic.widget

import android.graphics.Rect
import android.view.View
import androidx.recyclerview.widget.RecyclerView
import androidx.recyclerview.widget.RecyclerView.ItemDecoration
import androidx.recyclerview.widget.RecyclerView.State

class SpacesItemDecoration(space: Int) : ItemDecoration {
   private final val space: Int

   init {
      this.space = var1;
   }

   public open fun getItemOffsets(outRect: Rect, view: View, parent: RecyclerView, state: State) {
      var1.left = this.space;
      var1.right = this.space;
      var1.top = this.space;
      var1.bottom = this.space;
   }
}
