package com.google.android.material.navigationrail;

import android.content.Context;
import android.view.View;
import android.view.View.MeasureSpec;
import com.google.android.material.R;
import com.google.android.material.navigation.NavigationBarItemView;

final class NavigationRailItemView extends NavigationBarItemView {
   public NavigationRailItemView(Context var1) {
      super(var1);
   }

   @Override
   protected int getItemDefaultMarginResId() {
      return R.dimen.mtrl_navigation_rail_icon_margin;
   }

   @Override
   protected int getItemLayoutResId() {
      return R.layout.mtrl_navigation_rail_item;
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      if (MeasureSpec.getMode(var2) == 0) {
         var1 = MeasureSpec.getSize(var2);
         var1 = Math.max(this.getMeasuredHeight(), var1);
         this.setMeasuredDimension(this.getMeasuredWidthAndState(), View.resolveSizeAndState(var1, var2, 0));
      }
   }
}
