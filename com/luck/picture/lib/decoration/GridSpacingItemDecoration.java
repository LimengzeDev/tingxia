package com.luck.picture.lib.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;

public class GridSpacingItemDecoration extends ItemDecoration {
   private final boolean includeEdge;
   private final int spacing;
   private final int spanCount;

   public GridSpacingItemDecoration(int var1, int var2, boolean var3) {
      this.spanCount = var1;
      this.spacing = var2;
      this.includeEdge = var3;
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, State var4) {
      int var5 = var3.getChildAdapterPosition(var2);
      int var8 = this.spanCount;
      int var6 = var5 % var8;
      if (this.includeEdge) {
         int var7 = this.spacing;
         var1.left = var7 - var6 * var7 / var8;
         var1.right = (var6 + 1) * this.spacing / this.spanCount;
      } else {
         var1.left = this.spacing * var6 / var8;
         int var9 = this.spacing;
         var1.right = var9 - (var6 + 1) * var9 / this.spanCount;
      }

      if (var5 < this.spanCount) {
         var1.top = this.spacing;
      }

      var1.bottom = this.spacing;
   }
}
