package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.view.View.MeasureSpec;
import android.widget.LinearLayout;
import android.widget.LinearLayout.LayoutParams;
import androidx.appcompat.R;
import androidx.core.view.ViewCompat;

public class ButtonBarLayout extends LinearLayout {
   private static final int PEEK_BUTTON_DP = 16;
   private boolean mAllowStacking;
   private int mLastWidthSize = -1;
   private boolean mStacked;

   public ButtonBarLayout(Context var1, AttributeSet var2) {
      super(var1, var2);
      TypedArray var3 = var1.obtainStyledAttributes(var2, R.styleable.ButtonBarLayout);
      ViewCompat.saveAttributeDataForStyleable(this, var1, R.styleable.ButtonBarLayout, var2, var3, 0, 0);
      this.mAllowStacking = var3.getBoolean(R.styleable.ButtonBarLayout_allowStacking, true);
      var3.recycle();
      if (this.getOrientation() == 1) {
         this.setStacked(this.mAllowStacking);
      }
   }

   private int getNextVisibleChildIndex(int var1) {
      int var2 = this.getChildCount();

      while (var1 < var2) {
         if (this.getChildAt(var1).getVisibility() == 0) {
            return var1;
         }

         var1++;
      }

      return -1;
   }

   private boolean isStacked() {
      return this.mStacked;
   }

   private void setStacked(boolean var1) {
      if (this.mStacked != var1 && (var1 == 0 || this.mAllowStacking)) {
         this.mStacked = (boolean)var1;
         this.setOrientation(var1);
         int var2;
         if (var1 != 0) {
            var2 = 8388613;
         } else {
            var2 = 80;
         }

         this.setGravity(var2);
         View var3 = this.findViewById(R.id.spacer);
         if (var3 != null) {
            if (var1 != 0) {
               var1 = 8;
            } else {
               var1 = 4;
            }

            var3.setVisibility(var1);
         }

         for (int var5 = this.getChildCount() - 2; var5 >= 0; var5--) {
            this.bringChildToFront(this.getChildAt(var5));
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getSize(var1);
      boolean var7 = this.mAllowStacking;
      byte var6 = 0;
      if (var7) {
         if (var3 > this.mLastWidthSize && this.isStacked()) {
            this.setStacked(false);
         }

         this.mLastWidthSize = var3;
      }

      int var4;
      boolean var10;
      if (!this.isStacked() && MeasureSpec.getMode(var1) == 1073741824) {
         var4 = MeasureSpec.makeMeasureSpec(var3, Integer.MIN_VALUE);
         var10 = 1;
      } else {
         var4 = var1;
         var10 = 0;
      }

      super.onMeasure(var4, var2);
      int var5 = var10;
      if (this.mAllowStacking) {
         var5 = var10;
         if (!this.isStacked()) {
            boolean var12;
            if ((this.getMeasuredWidthAndState() & 0xFF000000) == 16777216) {
               var12 = true;
            } else {
               var12 = false;
            }

            var5 = var10;
            if (var12) {
               this.setStacked(true);
               var5 = 1;
            }
         }
      }

      if (var5) {
         super.onMeasure(var1, var2);
      }

      var5 = this.getNextVisibleChildIndex(0);
      var10 = var6;
      if (var5 >= 0) {
         View var9 = this.getChildAt(var5);
         LayoutParams var8 = (LayoutParams)var9.getLayoutParams();
         var4 = this.getPaddingTop() + var9.getMeasuredHeight() + var8.topMargin + var8.bottomMargin + 0;
         if (this.isStacked()) {
            var5 = this.getNextVisibleChildIndex(var5 + 1);
            var10 = var4;
            if (var5 >= 0) {
               var10 = var4 + this.getChildAt(var5).getPaddingTop() + (int)(this.getResources().getDisplayMetrics().density * 16.0F);
            }
         } else {
            var10 = var4 + this.getPaddingBottom();
         }
      }

      if (ViewCompat.getMinimumHeight(this) != var10) {
         this.setMinimumHeight(var10);
         if (var2 == 0) {
            super.onMeasure(var1, var2);
         }
      }
   }

   public void setAllowStacking(boolean var1) {
      if (this.mAllowStacking != var1) {
         this.mAllowStacking = var1;
         if (!var1 && this.isStacked()) {
            this.setStacked(false);
         }

         this.requestLayout();
      }
   }
}
