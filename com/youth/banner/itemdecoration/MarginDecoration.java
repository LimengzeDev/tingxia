package com.youth.banner.itemdecoration;

import android.graphics.Rect;
import android.view.View;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.ItemDecoration;
import androidx.recyclerview.widget.RecyclerView.LayoutManager;
import androidx.recyclerview.widget.RecyclerView.State;

public class MarginDecoration extends ItemDecoration {
   private int mMarginPx;

   public MarginDecoration(int var1) {
      this.mMarginPx = var1;
   }

   private LinearLayoutManager requireLinearLayoutManager(RecyclerView var1) {
      LayoutManager var2 = var1.getLayoutManager();
      if (var2 instanceof LinearLayoutManager) {
         return (LinearLayoutManager)var2;
      } else {
         throw new IllegalStateException("The layoutManager must be LinearLayoutManager");
      }
   }

   public void getItemOffsets(Rect var1, View var2, RecyclerView var3, State var4) {
      if (this.requireLinearLayoutManager(var3).getOrientation() == 1) {
         var1.top = this.mMarginPx;
         var1.bottom = this.mMarginPx;
      } else {
         var1.left = this.mMarginPx;
         var1.right = this.mMarginPx;
      }
   }
}
