package com.google.android.material.appbar;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.util.Pair;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.TextView;
import androidx.appcompat.widget.Toolbar;
import androidx.core.graphics.drawable.DrawableCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.internal.ToolbarUtils;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.shape.MaterialShapeUtils;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialToolbar extends Toolbar {
   private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_Toolbar;
   private Integer navigationIconTint;
   private boolean subtitleCentered;
   private boolean titleCentered;

   public MaterialToolbar(Context var1) {
      this(var1, null);
   }

   public MaterialToolbar(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.toolbarStyle);
   }

   public MaterialToolbar(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      var1 = this.getContext();
      TypedArray var6 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.MaterialToolbar, var3, var4);
      if (var6.hasValue(R.styleable.MaterialToolbar_navigationIconTint)) {
         this.setNavigationIconTint(var6.getColor(R.styleable.MaterialToolbar_navigationIconTint, -1));
      }

      this.titleCentered = var6.getBoolean(R.styleable.MaterialToolbar_titleCentered, false);
      this.subtitleCentered = var6.getBoolean(R.styleable.MaterialToolbar_subtitleCentered, false);
      var6.recycle();
      this.initBackground(var1);
   }

   private Pair<Integer, Integer> calculateTitleBoundLimits(TextView var1, TextView var2) {
      int var4 = this.getMeasuredWidth();
      int var9 = var4 / 2;
      int var3 = this.getPaddingLeft();
      int var6 = var4 - this.getPaddingRight();
      int var5 = 0;

      while (var5 < this.getChildCount()) {
         View var10 = this.getChildAt(var5);
         int var8 = var6;
         int var7 = var3;
         if (var10.getVisibility() != 8) {
            var8 = var6;
            var7 = var3;
            if (var10 != var1) {
               var8 = var6;
               var7 = var3;
               if (var10 != var2) {
                  var4 = var3;
                  if (var10.getRight() < var9) {
                     var4 = var3;
                     if (var10.getRight() > var3) {
                        var4 = var10.getRight();
                     }
                  }

                  var8 = var6;
                  var7 = var4;
                  if (var10.getLeft() > var9) {
                     var8 = var6;
                     var7 = var4;
                     if (var10.getLeft() < var6) {
                        var8 = var10.getLeft();
                        var7 = var4;
                     }
                  }
               }
            }
         }

         var5++;
         var6 = var8;
         var3 = var7;
      }

      return new Pair(var3, var6);
   }

   private void initBackground(Context var1) {
      Drawable var3 = this.getBackground();
      if (var3 == null || var3 instanceof ColorDrawable) {
         MaterialShapeDrawable var4 = new MaterialShapeDrawable();
         int var2;
         if (var3 != null) {
            var2 = ((ColorDrawable)var3).getColor();
         } else {
            var2 = 0;
         }

         var4.setFillColor(ColorStateList.valueOf(var2));
         var4.initializeElevationOverlay(var1);
         var4.setElevation(ViewCompat.getElevation(this));
         ViewCompat.setBackground(this, var4);
      }
   }

   private void layoutTitleCenteredHorizontally(View var1, Pair<Integer, Integer> var2) {
      int var4 = this.getMeasuredWidth();
      int var3 = var1.getMeasuredWidth();
      int var5 = var4 / 2 - var3 / 2;
      int var6 = var3 + var5;
      int var7 = Math.max(Math.max((Integer)var2.first - var5, 0), Math.max(var6 - (Integer)var2.second, 0));
      var4 = var5;
      var3 = var6;
      if (var7 > 0) {
         var4 = var5 + var7;
         var3 = var6 - var7;
         var1.measure(MeasureSpec.makeMeasureSpec(var3 - var4, 1073741824), var1.getMeasuredHeightAndState());
      }

      var1.layout(var4, var1.getTop(), var3, var1.getBottom());
   }

   private void maybeCenterTitleViews() {
      if (this.titleCentered || this.subtitleCentered) {
         TextView var1 = ToolbarUtils.getTitleTextView(this);
         TextView var2 = ToolbarUtils.getSubtitleTextView(this);
         if (var1 != null || var2 != null) {
            Pair var3 = this.calculateTitleBoundLimits(var1, var2);
            if (this.titleCentered && var1 != null) {
               this.layoutTitleCenteredHorizontally(var1, var3);
            }

            if (this.subtitleCentered && var2 != null) {
               this.layoutTitleCenteredHorizontally(var2, var3);
            }
         }
      }
   }

   private Drawable maybeTintNavigationIcon(Drawable var1) {
      Drawable var2 = var1;
      if (var1 != null) {
         var2 = var1;
         if (this.navigationIconTint != null) {
            var2 = DrawableCompat.wrap(var1.mutate());
            DrawableCompat.setTint(var2, this.navigationIconTint);
         }
      }

      return var2;
   }

   public Integer getNavigationIconTint() {
      return this.navigationIconTint;
   }

   public boolean isSubtitleCentered() {
      return this.subtitleCentered;
   }

   public boolean isTitleCentered() {
      return this.titleCentered;
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      MaterialShapeUtils.setParentAbsoluteElevation(this);
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      this.maybeCenterTitleViews();
   }

   public void setElevation(float var1) {
      super.setElevation(var1);
      MaterialShapeUtils.setElevation(this, var1);
   }

   public void setNavigationIcon(Drawable var1) {
      super.setNavigationIcon(this.maybeTintNavigationIcon(var1));
   }

   public void setNavigationIconTint(int var1) {
      this.navigationIconTint = var1;
      Drawable var2 = this.getNavigationIcon();
      if (var2 != null) {
         this.setNavigationIcon(var2);
      }
   }

   public void setSubtitleCentered(boolean var1) {
      if (this.subtitleCentered != var1) {
         this.subtitleCentered = var1;
         this.requestLayout();
      }
   }

   public void setTitleCentered(boolean var1) {
      if (this.titleCentered != var1) {
         this.titleCentered = var1;
         this.requestLayout();
      }
   }
}
