package com.luck.picture.lib.decoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.State;

public class ViewPage2ItemDecoration extends ItemDecoration {
   private final int spacing;
   private final int spanCount;

   public ViewPage2ItemDecoration(int var1, int var2) {
      this.spanCount = var1;
      this.spacing = var2;
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, State var4) {
      int var6 = var3.getChildAdapterPosition(var2);
      int var5 = this.spanCount;
      var6 %= var5;
      int var7 = this.spacing;
      var1.left = var7 - var6 * var7 / var5;
      var1.right = (var6 + 1) * this.spacing / this.spanCount;
   }
}
