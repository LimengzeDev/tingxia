package com.luck.picture.lib.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;

public class HorizontalItemDecoration extends ItemDecoration {
   private final int spacing;
   private final int spanCount;

   public HorizontalItemDecoration(int var1, int var2) {
      this.spanCount = var1;
      this.spacing = var2;
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, State var4) {
      int var6 = var3.getChildAdapterPosition(var2);
      int var8 = this.spanCount;
      int var5 = var6 % var8;
      if (var6 == 0) {
         int var7 = this.spacing;
         var1.left = var7 - var5 * var7 / var8;
      } else {
         var1.left = this.spacing * var5 / var8;
      }

      int var9 = this.spacing;
      var1.right = var9 - (var5 + 1) * var9 / this.spanCount;
      if (var6 < this.spanCount) {
         var1.top = this.spacing;
      }

      var1.bottom = this.spacing;
   }
}
