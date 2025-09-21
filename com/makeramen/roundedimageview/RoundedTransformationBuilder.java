package com.makeramen.roundedimageview;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.util.DisplayMetrics;
import android.util.TypedValue;
import android.widget.ImageView.ScaleType;
import com.squareup.picasso.Transformation;
import java.util.Arrays;

public final class RoundedTransformationBuilder {
   private ColorStateList mBorderColor;
   private float mBorderWidth;
   private float[] mCornerRadii = new float[]{0.0F, 0.0F, 0.0F, 0.0F};
   private final DisplayMetrics mDisplayMetrics;
   private boolean mOval = false;
   private ScaleType mScaleType;

   public RoundedTransformationBuilder() {
      this.mBorderWidth = 0.0F;
      this.mBorderColor = ColorStateList.valueOf(-16777216);
      this.mScaleType = ScaleType.FIT_CENTER;
      this.mDisplayMetrics = Resources.getSystem().getDisplayMetrics();
   }

   public RoundedTransformationBuilder borderColor(int var1) {
      this.mBorderColor = ColorStateList.valueOf(var1);
      return this;
   }

   public RoundedTransformationBuilder borderColor(ColorStateList var1) {
      this.mBorderColor = var1;
      return this;
   }

   public RoundedTransformationBuilder borderWidth(float var1) {
      this.mBorderWidth = var1;
      return this;
   }

   public RoundedTransformationBuilder borderWidthDp(float var1) {
      this.mBorderWidth = TypedValue.applyDimension(1, var1, this.mDisplayMetrics);
      return this;
   }

   public Transformation build() {
      return new Transformation(this) {
         final RoundedTransformationBuilder this$0;

         {
            this.this$0 = var1;
         }

         public String key() {
            StringBuilder var1 = new StringBuilder();
            var1.append("r:");
            var1.append(Arrays.toString(this.this$0.mCornerRadii));
            var1.append("b:");
            var1.append(this.this$0.mBorderWidth);
            var1.append("c:");
            var1.append(this.this$0.mBorderColor);
            var1.append("o:");
            var1.append(this.this$0.mOval);
            return var1.toString();
         }

         public Bitmap transform(Bitmap var1) {
            Bitmap var2 = RoundedDrawable.fromBitmap(var1)
               .setScaleType(this.this$0.mScaleType)
               .setCornerRadius(this.this$0.mCornerRadii[0], this.this$0.mCornerRadii[1], this.this$0.mCornerRadii[2], this.this$0.mCornerRadii[3])
               .setBorderWidth(this.this$0.mBorderWidth)
               .setBorderColor(this.this$0.mBorderColor)
               .setOval(this.this$0.mOval)
               .toBitmap();
            if (!var1.equals(var2)) {
               var1.recycle();
            }

            return var2;
         }
      };
   }

   public RoundedTransformationBuilder cornerRadius(float var1) {
      float[] var2 = this.mCornerRadii;
      var2[0] = var1;
      var2[1] = var1;
      var2[2] = var1;
      var2[3] = var1;
      return this;
   }

   public RoundedTransformationBuilder cornerRadius(int var1, float var2) {
      this.mCornerRadii[var1] = var2;
      return this;
   }

   public RoundedTransformationBuilder cornerRadiusDp(float var1) {
      return this.cornerRadius(TypedValue.applyDimension(1, var1, this.mDisplayMetrics));
   }

   public RoundedTransformationBuilder cornerRadiusDp(int var1, float var2) {
      return this.cornerRadius(var1, TypedValue.applyDimension(1, var2, this.mDisplayMetrics));
   }

   public RoundedTransformationBuilder oval(boolean var1) {
      this.mOval = var1;
      return this;
   }

   public RoundedTransformationBuilder scaleType(ScaleType var1) {
      this.mScaleType = var1;
      return this;
   }
}
