package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import androidx.core.view.ViewCompat;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class LinearProgressIndicator extends BaseProgressIndicator<LinearProgressIndicatorSpec> {
   public static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_LinearProgressIndicator;
   public static final int INDETERMINATE_ANIMATION_TYPE_CONTIGUOUS = 0;
   public static final int INDETERMINATE_ANIMATION_TYPE_DISJOINT = 1;
   public static final int INDICATOR_DIRECTION_END_TO_START = 3;
   public static final int INDICATOR_DIRECTION_LEFT_TO_RIGHT = 0;
   public static final int INDICATOR_DIRECTION_RIGHT_TO_LEFT = 1;
   public static final int INDICATOR_DIRECTION_START_TO_END = 2;

   public LinearProgressIndicator(Context var1) {
      this(var1, null);
   }

   public LinearProgressIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.linearProgressIndicatorStyle);
   }

   public LinearProgressIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3, DEF_STYLE_RES);
      this.initializeDrawables();
   }

   private void initializeDrawables() {
      this.setIndeterminateDrawable(IndeterminateDrawable.createLinearDrawable(this.getContext(), this.spec));
      this.setProgressDrawable(DeterminateDrawable.createLinearDrawable(this.getContext(), this.spec));
   }

   LinearProgressIndicatorSpec createSpec(Context var1, AttributeSet var2) {
      return new LinearProgressIndicatorSpec(var1, var2);
   }

   public int getIndeterminateAnimationType() {
      return this.spec.indeterminateAnimationType;
   }

   public int getIndicatorDirection() {
      return this.spec.indicatorDirection;
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      LinearProgressIndicatorSpec var7;
      super.onLayout(var1, var2, var3, var4, var5);
      var7 = this.spec;
      var2 = this.spec.indicatorDirection;
      boolean var6 = true;
      var1 = var6;
      label20:
      if (var2 != 1) {
         if (ViewCompat.getLayoutDirection(this) == 1) {
            var1 = var6;
            if (this.spec.indicatorDirection == 2) {
               break label20;
            }
         }

         if (ViewCompat.getLayoutDirection(this) == 0 && this.spec.indicatorDirection == 3) {
            var1 = var6;
         } else {
            var1 = false;
         }
      }

      var7.drawHorizontallyInverse = var1;
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      var1 -= this.getPaddingLeft() + this.getPaddingRight();
      var2 -= this.getPaddingTop() + this.getPaddingBottom();
      IndeterminateDrawable var5 = this.getIndeterminateDrawable();
      if (var5 != null) {
         var5.setBounds(0, 0, var1, var2);
      }

      DeterminateDrawable var8 = this.getProgressDrawable();
      if (var8 != null) {
         var8.setBounds(0, 0, var1, var2);
      }
   }

   public void setIndeterminateAnimationType(int var1) {
      if (this.spec.indeterminateAnimationType != var1) {
         if (this.visibleToUser() && this.isIndeterminate()) {
            throw new IllegalStateException("Cannot change indeterminate animation type while the progress indicator is show in indeterminate mode.");
         } else {
            this.spec.indeterminateAnimationType = var1;
            this.spec.validateSpec();
            if (var1 == 0) {
               this.getIndeterminateDrawable().setAnimatorDelegate(new LinearIndeterminateContiguousAnimatorDelegate(this.spec));
            } else {
               this.getIndeterminateDrawable().setAnimatorDelegate(new LinearIndeterminateDisjointAnimatorDelegate(this.getContext(), this.spec));
            }

            this.invalidate();
         }
      }
   }

   @Override
   public void setIndicatorColor(int... var1) {
      super.setIndicatorColor(var1);
      this.spec.validateSpec();
   }

   public void setIndicatorDirection(int var1) {
      boolean var2;
      LinearProgressIndicatorSpec var4;
      this.spec.indicatorDirection = var1;
      var4 = this.spec;
      boolean var3 = true;
      var2 = var3;
      label20:
      if (var1 != 1) {
         if (ViewCompat.getLayoutDirection(this) == 1) {
            var2 = var3;
            if (this.spec.indicatorDirection == 2) {
               break label20;
            }
         }

         if (ViewCompat.getLayoutDirection(this) == 0 && var1 == 3) {
            var2 = var3;
         } else {
            var2 = false;
         }
      }

      var4.drawHorizontallyInverse = var2;
      this.invalidate();
   }

   @Override
   public void setProgressCompat(int var1, boolean var2) {
      if (this.spec == null || this.spec.indeterminateAnimationType != 0 || !this.isIndeterminate()) {
         super.setProgressCompat(var1, var2);
      }
   }

   @Override
   public void setTrackCornerRadius(int var1) {
      super.setTrackCornerRadius(var1);
      this.spec.validateSpec();
      this.invalidate();
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface IndeterminateAnimationType {
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface IndicatorDirection {
   }
}
