package com.h6ah4i.android.widget.verticalseekbar;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.view.ViewGroup.LayoutParams;
import android.widget.FrameLayout;
import androidx.core.view.ViewCompat;

public class VerticalSeekBarWrapper extends FrameLayout {
   public VerticalSeekBarWrapper(Context var1) {
      this(var1, null, 0);
   }

   public VerticalSeekBarWrapper(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public VerticalSeekBarWrapper(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
   }

   private void applyViewRotation(int var1, int var2) {
      VerticalSeekBar var8 = this.getChildSeekBar();
      if (var8 != null) {
         LayoutParams var7 = var8.getLayoutParams();
         int var6 = var8.getRotationAngle();
         int var3 = var8.getPaddingTop();
         int var4 = var8.getPaddingBottom();
         int var5 = var8.getThumbOffset();
         var7.width = var2;
         var7.height = -2;
         var8.setLayoutParams(var7);
         ViewCompat.setRotation(var8, (float)toRotationAngleToDegrees(var6));
         ViewCompat.setTranslationX(var8, (float)(-(var2 - var1)) * 0.5F);
         ViewCompat.setTranslationY(var8, Math.max(0.0F, (float)(var2 - Math.max(var1, var3 + var4 + var5 * 2)) * 0.5F));
      }
   }

   private VerticalSeekBar getChildSeekBar() {
      int var1 = this.getChildCount();
      VerticalSeekBar var3 = null;
      View var2;
      if (var1 > 0) {
         var2 = this.getChildAt(0);
      } else {
         var2 = null;
      }

      if (var2 instanceof VerticalSeekBar) {
         var3 = (VerticalSeekBar)var2;
      }

      return var3;
   }

   private void onSizeChangedTraditionalRotation(int var1, int var2, int var3, int var4) {
      VerticalSeekBar var6 = this.getChildSeekBar();
      if (var6 != null) {
         android.widget.FrameLayout.LayoutParams var7 = (android.widget.FrameLayout.LayoutParams)var6.getLayoutParams();
         var7.width = -2;
         var7.height = var2;
         var6.setLayoutParams(var7);
         var6.measure(0, 0);
         int var5 = var6.getMeasuredWidth();
         var6.measure(MeasureSpec.makeMeasureSpec(var1, Integer.MIN_VALUE), MeasureSpec.makeMeasureSpec(var2, 1073741824));
         var7.gravity = 51;
         var7.leftMargin = (var1 - var5) / 2;
         var6.setLayoutParams(var7);
      }

      super.onSizeChanged(var1, var2, var3, var4);
   }

   private void onSizeChangedUseViewRotation(int var1, int var2, int var3, int var4) {
      VerticalSeekBar var5 = this.getChildSeekBar();
      if (var5 != null) {
         var5.measure(MeasureSpec.makeMeasureSpec(var2, 1073741824), MeasureSpec.makeMeasureSpec(var1, Integer.MIN_VALUE));
      }

      this.applyViewRotation(var1, var2);
      super.onSizeChanged(var1, var2, var3, var4);
   }

   private static int toRotationAngleToDegrees(int var0) {
      if (var0 != 90) {
         return var0 != 270 ? 0 : -90;
      } else {
         return 90;
      }
   }

   private boolean useViewRotation() {
      VerticalSeekBar var1 = this.getChildSeekBar();
      return var1 != null ? var1.useViewRotation() : false;
   }

   void applyViewRotation() {
      this.applyViewRotation(this.getWidth(), this.getHeight());
   }

   protected void onMeasure(int var1, int var2) {
      VerticalSeekBar var5 = this.getChildSeekBar();
      int var3 = MeasureSpec.getMode(var1);
      if (var5 != null && var3 != 1073741824) {
         int var4;
         if (this.useViewRotation()) {
            var5.measure(var2, var1);
            var4 = var5.getMeasuredHeight();
            var3 = var5.getMeasuredWidth();
         } else {
            var5.measure(var1, var2);
            var4 = var5.getMeasuredWidth();
            var3 = var5.getMeasuredHeight();
         }

         this.setMeasuredDimension(ViewCompat.resolveSizeAndState(var4, var1, 0), ViewCompat.resolveSizeAndState(var3, var2, 0));
      } else {
         super.onMeasure(var1, var2);
      }
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      if (this.useViewRotation()) {
         this.onSizeChangedUseViewRotation(var1, var2, var3, var4);
      } else {
         this.onSizeChangedTraditionalRotation(var1, var2, var3, var4);
      }
   }
}
