package com.google.android.material.progressindicator;

import android.content.Context;
import android.util.AttributeSet;
import com.google.android.material.R;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

public final class CircularProgressIndicator extends BaseProgressIndicator<CircularProgressIndicatorSpec> {
   public static final int DEF_STYLE_RES = R.style.Widget_MaterialComponents_CircularProgressIndicator;
   public static final int INDICATOR_DIRECTION_CLOCKWISE = 0;
   public static final int INDICATOR_DIRECTION_COUNTERCLOCKWISE = 1;

   public CircularProgressIndicator(Context var1) {
      this(var1, null);
   }

   public CircularProgressIndicator(Context var1, AttributeSet var2) {
      this(var1, var2, R.attr.circularProgressIndicatorStyle);
   }

   public CircularProgressIndicator(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3, DEF_STYLE_RES);
      this.initializeDrawables();
   }

   private void initializeDrawables() {
      this.setIndeterminateDrawable(IndeterminateDrawable.createCircularDrawable(this.getContext(), this.spec));
      this.setProgressDrawable(DeterminateDrawable.createCircularDrawable(this.getContext(), this.spec));
   }

   CircularProgressIndicatorSpec createSpec(Context var1, AttributeSet var2) {
      return new CircularProgressIndicatorSpec(var1, var2);
   }

   public int getIndicatorDirection() {
      return this.spec.indicatorDirection;
   }

   public int getIndicatorInset() {
      return this.spec.indicatorInset;
   }

   public int getIndicatorSize() {
      return this.spec.indicatorSize;
   }

   public void setIndicatorDirection(int var1) {
      this.spec.indicatorDirection = var1;
      this.invalidate();
   }

   public void setIndicatorInset(int var1) {
      if (this.spec.indicatorInset != var1) {
         this.spec.indicatorInset = var1;
         this.invalidate();
      }
   }

   public void setIndicatorSize(int var1) {
      var1 = Math.max(var1, this.getTrackThickness() * 2);
      if (this.spec.indicatorSize != var1) {
         this.spec.indicatorSize = var1;
         this.spec.validateSpec();
         this.invalidate();
      }
   }

   @Override
   public void setTrackThickness(int var1) {
      super.setTrackThickness(var1);
      this.spec.validateSpec();
   }

   @Retention(RetentionPolicy.SOURCE)
   public @interface IndicatorDirection {
   }
}
