package com.google.android.material.divider;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import androidx.core.content.ContextCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import com.google.android.material.internal.ThemeEnforcement;
import com.google.android.material.resources.MaterialResources;
import com.google.android.material.shape.MaterialShapeDrawable;
import com.google.android.material.theme.overlay.MaterialThemeOverlay;

public class MaterialDivider extends View {
   private static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_MaterialDivider;
   private int color;
   private final MaterialShapeDrawable dividerDrawable;
   private int insetEnd;
   private int insetStart;
   private int thickness;

   public MaterialDivider(Context var1) {
      this(var1, null);
   }

   public MaterialDivider(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.materialDividerStyle);
   }

   public MaterialDivider(Context var1, AttributeSet var2, int var3) {
      int var4 = DEF_STYLE_RES;
      super(MaterialThemeOverlay.wrap(var1, var2, var3, var4), var2, var3);
      var1 = this.getContext();
      this.dividerDrawable = new MaterialShapeDrawable();
      TypedArray var6 = ThemeEnforcement.obtainStyledAttributes(var1, var2, R.styleable.MaterialDivider, var3, var4);
      this.thickness = var6.getDimensionPixelSize(
         R.styleable.MaterialDivider_dividerThickness, this.getResources().getDimensionPixelSize(R.dimen.material_divider_thickness)
      );
      this.insetStart = var6.getDimensionPixelOffset(R.styleable.MaterialDivider_dividerInsetStart, 0);
      this.insetEnd = var6.getDimensionPixelOffset(R.styleable.MaterialDivider_dividerInsetEnd, 0);
      this.setDividerColor(MaterialResources.getColorStateList(var1, var6, R.styleable.MaterialDivider_dividerColor).getDefaultColor());
      var6.recycle();
   }

   public int getDividerColor() {
      return this.color;
   }

   public int getDividerInsetEnd() {
      return this.insetEnd;
   }

   public int getDividerInsetStart() {
      return this.insetStart;
   }

   public int getDividerThickness() {
      return this.thickness;
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      int var2 = ViewCompat.getLayoutDirection(this);
      int var3 = 1;
      if (var2 != 1) {
         var3 = 0;
      }

      if (var3) {
         var2 = this.insetEnd;
      } else {
         var2 = this.insetStart;
      }

      int var4;
      if (var3) {
         var3 = this.getWidth();
         var4 = this.insetStart;
      } else {
         var3 = this.getWidth();
         var4 = this.insetEnd;
      }

      this.dividerDrawable.setBounds(var2, 0, var3 - var4, this.getBottom() - this.getTop());
      this.dividerDrawable.draw(var1);
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      var1 = MeasureSpec.getMode(var2);
      var2 = this.getMeasuredHeight();
      if (var1 == Integer.MIN_VALUE || var1 == 0) {
         int var3 = this.thickness;
         var1 = var2;
         if (var3 > 0) {
            var1 = var2;
            if (var2 != var3) {
               var1 = var3;
            }
         }

         this.setMeasuredDimension(this.getMeasuredWidth(), var1);
      }
   }

   public void setDividerColor(int var1) {
      if (this.color != var1) {
         this.color = var1;
         this.dividerDrawable.setFillColor(ColorStateList.valueOf(var1));
         this.invalidate();
      }
   }

   public void setDividerColorResource(int var1) {
      this.setDividerColor(ContextCompat.getColor(this.getContext(), var1));
   }

   public void setDividerInsetEnd(int var1) {
      this.insetEnd = var1;
   }

   public void setDividerInsetEndResource(int var1) {
      this.setDividerInsetEnd(this.getContext().getResources().getDimensionPixelOffset(var1));
   }

   public void setDividerInsetStart(int var1) {
      this.insetStart = var1;
   }

   public void setDividerInsetStartResource(int var1) {
      this.setDividerInsetStart(this.getContext().getResources().getDimensionPixelOffset(var1));
   }

   public void setDividerThickness(int var1) {
      if (this.thickness != var1) {
         this.thickness = var1;
         this.requestLayout();
      }
   }

   public void setDividerThicknessResource(int var1) {
      this.setDividerThickness(this.getContext().getResources().getDimensionPixelSize(var1));
   }
}
