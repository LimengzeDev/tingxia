package com.google.android.material.navigationrail;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout.LayoutParams;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.navigation.NavigationBarView;

public class NavigationRailView extends NavigationBarView {
   private static final int DEFAULT_HEADER_GRAVITY = 49;
   static final int DEFAULT_MENU_GRAVITY = 49;
   static final int MAX_ITEM_COUNT = 7;
   static final int NO_ITEM_MINIMUM_HEIGHT = -1;
   private View headerView;
   private final int topMargin = this.getResources().getDimensionPixelSize(R.dimen.mtrl_navigation_rail_margin);

   public NavigationRailView(Context var1) {
      this(var1, null);
   }

   public NavigationRailView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.navigationRailStyle);
   }

   public NavigationRailView(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, R.style.Widget_MaterialComponents_NavigationRailView);
   }

   public NavigationRailView(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      TintTypedArray var5 = ThemeEnforcement.obtainTintedStyledAttributes(this.getContext(), var2, R.styleable.NavigationRailView, var3, var4);
      var3 = var5.getResourceId(R.styleable.NavigationRailView_headerLayout, 0);
      if (var3 != 0) {
         this.addHeaderView(var3);
      }

      this.setMenuGravity(var5.getInt(R.styleable.NavigationRailView_menuGravity, 49));
      if (var5.hasValue(R.styleable.NavigationRailView_itemMinHeight)) {
         this.setItemMinimumHeight(var5.getDimensionPixelSize(R.styleable.NavigationRailView_itemMinHeight, -1));
      }

      var5.recycle();
      this.applyWindowInsets();
   }

   private void applyWindowInsets() {
      ViewUtils.doOnApplyWindowInsets(this, new ViewUtils.OnApplyWindowInsetsListener(this) {
         final NavigationRailView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2, ViewUtils.RelativePadding var3) {
            var3.top = var3.top + var2.getSystemWindowInsetTop();
            var3.bottom = var3.bottom + var2.getSystemWindowInsetBottom();
            int var5 = ViewCompat.getLayoutDirection(var1);
            boolean var4 = true;
            if (var5 != 1) {
               var4 = false;
            }

            var5 = var2.getSystemWindowInsetLeft();
            int var6 = var2.getSystemWindowInsetRight();
            int var7 = var3.start;
            if (var4) {
               var5 = var6;
            }

            var3.start = var7 + var5;
            var3.applyToView(var1);
            return var2;
         }
      });
   }

   private NavigationRailMenuView getNavigationRailMenuView() {
      return (NavigationRailMenuView)this.getMenuView();
   }

   private boolean isHeaderViewVisible() {
      View var2 = this.headerView;
      boolean var1;
      if (var2 != null && var2.getVisibility() != 8) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private int makeMinWidthSpec(int var1) {
      int var3 = this.getSuggestedMinimumWidth();
      int var2 = var1;
      if (MeasureSpec.getMode(var1) != 1073741824) {
         var2 = var1;
         if (var3 > 0) {
            int var4 = this.getPaddingLeft();
            var2 = this.getPaddingRight();
            var2 = MeasureSpec.makeMeasureSpec(Math.min(MeasureSpec.getSize(var1), var3 + var4 + var2), 1073741824);
         }
      }

      return var2;
   }

   public void addHeaderView(int var1) {
      this.addHeaderView(LayoutInflater.from(this.getContext()).inflate(var1, this, false));
   }

   public void addHeaderView(View var1) {
      this.removeHeaderView();
      this.headerView = var1;
      LayoutParams var2 = new LayoutParams(-2, -2);
      var2.gravity = 49;
      var2.topMargin = this.topMargin;
      this.addView(var1, 0, var2);
   }

   protected NavigationRailMenuView createNavigationBarMenuView(Context var1) {
      return new NavigationRailMenuView(var1);
   }

   public View getHeaderView() {
      return this.headerView;
   }

   public int getItemMinimumHeight() {
      return ((NavigationRailMenuView)this.getMenuView()).getItemMinimumHeight();
   }

   @Override
   public int getMaxItemCount() {
      return 7;
   }

   public int getMenuGravity() {
      return this.getNavigationRailMenuView().getMenuGravity();
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      NavigationRailMenuView var6 = this.getNavigationRailMenuView();
      var1 = this.isHeaderViewVisible();
      var2 = 0;
      if (var1) {
         var4 = this.headerView.getBottom() + this.topMargin;
         var3 = var6.getTop();
         if (var3 < var4) {
            var2 = var4 - var3;
         }
      } else if (var6.isTopGravity()) {
         var2 = this.topMargin;
      }

      if (var2 > 0) {
         var6.layout(var6.getLeft(), var6.getTop() + var2, var6.getRight(), var6.getBottom() + var2);
      }
   }

   protected void onMeasure(int var1, int var2) {
      var1 = this.makeMinWidthSpec(var1);
      super.onMeasure(var1, var2);
      if (this.isHeaderViewVisible()) {
         var2 = MeasureSpec.makeMeasureSpec(this.getMeasuredHeight() - this.headerView.getMeasuredHeight() - this.topMargin, Integer.MIN_VALUE);
         this.measureChild(this.getNavigationRailMenuView(), var1, var2);
      }
   }

   public void removeHeaderView() {
      View var1 = this.headerView;
      if (var1 != null) {
         this.removeView(var1);
         this.headerView = null;
      }
   }

   public void setItemMinimumHeight(int var1) {
      ((NavigationRailMenuView)this.getMenuView()).setItemMinimumHeight(var1);
   }

   public void setMenuGravity(int var1) {
      this.getNavigationRailMenuView().setMenuGravity(var1);
   }
}
