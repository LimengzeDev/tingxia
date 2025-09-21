package com.google.android.material.bottomnavigation;

import android.content.Context;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.FrameLayout.LayoutParams;
import androidx.appcompat.widget.TintTypedArray;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ViewUtils;
import com.google.android.material.navigation.NavigationBarMenuView;
import com.google.android.material.navigation.NavigationBarView;
import com.google.android.material.shape.MaterialShapeDrawable;

public class BottomNavigationView extends NavigationBarView {
   static final int MAX_ITEM_COUNT = 5;

   public BottomNavigationView(Context var1) {
      this(var1, null);
   }

   public BottomNavigationView(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.bottomNavigationStyle);
   }

   public BottomNavigationView(Context var1, AttributeSet var2, int var3) {
      this(var1, var2, var3, R.style.Widget_Design_BottomNavigationView);
   }

   public BottomNavigationView(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      var1 = this.getContext();
      TintTypedArray var6 = ThemeEnforcement.obtainTintedStyledAttributes(var1, var2, R.styleable.BottomNavigationView, var3, var4);
      this.setItemHorizontalTranslationEnabled(var6.getBoolean(R.styleable.BottomNavigationView_itemHorizontalTranslationEnabled, true));
      if (var6.hasValue(R.styleable.BottomNavigationView_android_minHeight)) {
         this.setMinimumHeight(var6.getDimensionPixelSize(R.styleable.BottomNavigationView_android_minHeight, 0));
      }

      var6.recycle();
      if (this.shouldDrawCompatibilityTopDivider()) {
         this.addCompatibilityTopDivider(var1);
      }

      this.applyWindowInsets();
   }

   private void addCompatibilityTopDivider(Context var1) {
      View var2 = new View(var1);
      var2.setBackgroundColor(ContextCompat.getColor(var1, R.color.design_bottom_navigation_shadow_color));
      var2.setLayoutParams(new LayoutParams(-1, this.getResources().getDimensionPixelSize(R.dimen.design_bottom_navigation_shadow_height)));
      this.addView(var2);
   }

   private void applyWindowInsets() {
      ViewUtils.doOnApplyWindowInsets(this, new ViewUtils.OnApplyWindowInsetsListener(this) {
         final BottomNavigationView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public WindowInsetsCompat onApplyWindowInsets(View var1, WindowInsetsCompat var2, ViewUtils.RelativePadding var3) {
            var3.bottom = var3.bottom + var2.getSystemWindowInsetBottom();
            int var4 = ViewCompat.getLayoutDirection(var1);
            boolean var6 = true;
            if (var4 != 1) {
               var6 = false;
            }

            int var5 = var2.getSystemWindowInsetLeft();
            var4 = var2.getSystemWindowInsetRight();
            int var8 = var3.start;
            int var7;
            if (var6) {
               var7 = var4;
            } else {
               var7 = var5;
            }

            var3.start = var8 + var7;
            var7 = var3.end;
            if (var6) {
               var4 = var5;
            }

            var3.end = var7 + var4;
            var3.applyToView(var1);
            return var2;
         }
      });
   }

   private int makeMinHeightSpec(int var1) {
      int var3 = this.getSuggestedMinimumHeight();
      int var2 = var1;
      if (MeasureSpec.getMode(var1) != 1073741824) {
         var2 = var1;
         if (var3 > 0) {
            int var4 = this.getPaddingTop();
            var2 = this.getPaddingBottom();
            var2 = MeasureSpec.makeMeasureSpec(Math.min(MeasureSpec.getSize(var1), var3 + var4 + var2), 1073741824);
         }
      }

      return var2;
   }

   private boolean shouldDrawCompatibilityTopDivider() {
      boolean var1;
      if (VERSION.SDK_INT < 21 && !(this.getBackground() instanceof MaterialShapeDrawable)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @Override
   protected NavigationBarMenuView createNavigationBarMenuView(Context var1) {
      return new BottomNavigationMenuView(var1);
   }

   @Override
   public int getMaxItemCount() {
      return 5;
   }

   public boolean isItemHorizontalTranslationEnabled() {
      return ((BottomNavigationMenuView)this.getMenuView()).isItemHorizontalTranslationEnabled();
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, this.makeMinHeightSpec(var2));
   }

   public void setItemHorizontalTranslationEnabled(boolean var1) {
      BottomNavigationMenuView var2 = (BottomNavigationMenuView)this.getMenuView();
      if (var2.isItemHorizontalTranslationEnabled() != var1) {
         var2.setItemHorizontalTranslationEnabled(var1);
         this.getPresenter().updateMenuView(false);
      }
   }

   @Deprecated
   public void setOnNavigationItemReselectedListener(BottomNavigationView.OnNavigationItemReselectedListener var1) {
      this.setOnItemReselectedListener(var1);
   }

   @Deprecated
   public void setOnNavigationItemSelectedListener(BottomNavigationView.OnNavigationItemSelectedListener var1) {
      this.setOnItemSelectedListener(var1);
   }

   @Deprecated
   public interface OnNavigationItemReselectedListener extends NavigationBarView.OnItemReselectedListener {
   }

   @Deprecated
   public interface OnNavigationItemSelectedListener extends NavigationBarView.OnItemSelectedListener {
   }
}
