package com.flyco.tablayout.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.View.MeasureSpec;
import android.widget.TextView;
import com.flyco.tablayout.R;

public class MsgView extends TextView {
   private int backgroundColor;
   private Context context;
   private int cornerRadius;
   private GradientDrawable gd_background = new GradientDrawable();
   private boolean isRadiusHalfHeight;
   private boolean isWidthHeightEqual;
   private int strokeColor;
   private int strokeWidth;

   public MsgView(Context var1) {
      this(var1, null);
   }

   public MsgView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public MsgView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.context = var1;
      this.obtainAttributes(var1, var2);
   }

   private void obtainAttributes(Context var1, AttributeSet var2) {
      TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.MsgView);
      this.backgroundColor = var3.getColor(R.styleable.MsgView_mv_backgroundColor, 0);
      this.cornerRadius = var3.getDimensionPixelSize(R.styleable.MsgView_mv_cornerRadius, 0);
      this.strokeWidth = var3.getDimensionPixelSize(R.styleable.MsgView_mv_strokeWidth, 0);
      this.strokeColor = var3.getColor(R.styleable.MsgView_mv_strokeColor, 0);
      this.isRadiusHalfHeight = var3.getBoolean(R.styleable.MsgView_mv_isRadiusHalfHeight, false);
      this.isWidthHeightEqual = var3.getBoolean(R.styleable.MsgView_mv_isWidthHeightEqual, false);
      var3.recycle();
   }

   private void setDrawable(GradientDrawable var1, int var2, int var3) {
      var1.setColor(var2);
      var1.setCornerRadius((float)this.cornerRadius);
      var1.setStroke(this.strokeWidth, var3);
   }

   protected int dp2px(float var1) {
      return (int)(var1 * this.context.getResources().getDisplayMetrics().density + 0.5F);
   }

   public int getBackgroundColor() {
      return this.backgroundColor;
   }

   public int getCornerRadius() {
      return this.cornerRadius;
   }

   public int getStrokeColor() {
      return this.strokeColor;
   }

   public int getStrokeWidth() {
      return this.strokeWidth;
   }

   public boolean isRadiusHalfHeight() {
      return this.isRadiusHalfHeight;
   }

   public boolean isWidthHeightEqual() {
      return this.isWidthHeightEqual;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      if (this.isRadiusHalfHeight()) {
         this.setCornerRadius(this.getHeight() / 2);
      } else {
         this.setBgSelector();
      }
   }

   protected void onMeasure(int var1, int var2) {
      if (this.isWidthHeightEqual() && this.getWidth() > 0 && this.getHeight() > 0) {
         var1 = MeasureSpec.makeMeasureSpec(Math.max(this.getWidth(), this.getHeight()), 1073741824);
         super.onMeasure(var1, var1);
      } else {
         super.onMeasure(var1, var2);
      }
   }

   public void setBackgroundColor(int var1) {
      this.backgroundColor = var1;
      this.setBgSelector();
   }

   public void setBgSelector() {
      StateListDrawable var1 = new StateListDrawable();
      this.setDrawable(this.gd_background, this.backgroundColor, this.strokeColor);
      GradientDrawable var2 = this.gd_background;
      var1.addState(new int[]{-16842919}, var2);
      if (VERSION.SDK_INT >= 16) {
         this.setBackground(var1);
      } else {
         this.setBackgroundDrawable(var1);
      }
   }

   public void setCornerRadius(int var1) {
      this.cornerRadius = this.dp2px((float)var1);
      this.setBgSelector();
   }

   public void setIsRadiusHalfHeight(boolean var1) {
      this.isRadiusHalfHeight = var1;
      this.setBgSelector();
   }

   public void setIsWidthHeightEqual(boolean var1) {
      this.isWidthHeightEqual = var1;
      this.setBgSelector();
   }

   public void setStrokeColor(int var1) {
      this.strokeColor = var1;
      this.setBgSelector();
   }

   public void setStrokeWidth(int var1) {
      this.strokeWidth = this.dp2px((float)var1);
      this.setBgSelector();
   }

   protected int sp2px(float var1) {
      return (int)(var1 * this.context.getResources().getDisplayMetrics().scaledDensity + 0.5F);
   }
}
