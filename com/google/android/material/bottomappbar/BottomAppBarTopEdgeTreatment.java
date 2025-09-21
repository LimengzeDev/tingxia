package com.google.android.material.bottomappbar;

import com.google.android.material.shape.EdgeTreatment;
import com.google.android.material.shape.ShapePath;

public class BottomAppBarTopEdgeTreatment extends EdgeTreatment implements Cloneable {
   private static final int ANGLE_LEFT = 180;
   private static final int ANGLE_UP = 270;
   private static final int ARC_HALF = 180;
   private static final int ARC_QUARTER = 90;
   private static final float ROUNDED_CORNER_FAB_OFFSET = 1.75F;
   private float cradleVerticalOffset;
   private float fabCornerSize = -1.0F;
   private float fabDiameter;
   private float fabMargin;
   private float horizontalOffset;
   private float roundedCornerRadius;

   public BottomAppBarTopEdgeTreatment(float var1, float var2, float var3) {
      this.fabMargin = var1;
      this.roundedCornerRadius = var2;
      this.setCradleVerticalOffset(var3);
      this.horizontalOffset = 0.0F;
   }

   float getCradleVerticalOffset() {
      return this.cradleVerticalOffset;
   }

   @Override
   public void getEdgePath(float var1, float var2, float var3, ShapePath var4) {
      float var9 = this.fabDiameter;
      if (var9 == 0.0F) {
         var4.lineTo(var1, 0.0F);
      } else {
         float var7 = (this.fabMargin * 2.0F + var9) / 2.0F;
         float var5 = var3 * this.roundedCornerRadius;
         float var8 = var2 + this.horizontalOffset;
         var2 = this.cradleVerticalOffset * var3 + (1.0F - var3) * var7;
         if (var2 / var7 >= 1.0F) {
            var4.lineTo(var1, 0.0F);
         } else {
            float var10 = this.fabCornerSize;
            float var6 = var10 * var3;
            boolean var14;
            if (var10 != -1.0F && !(Math.abs(var10 * 2.0F - var9) < 0.1F)) {
               var14 = false;
            } else {
               var14 = true;
            }

            if (!var14) {
               var3 = 1.75F;
               var2 = 0.0F;
            } else {
               var3 = 0.0F;
            }

            var9 = var7 + var5;
            var10 = var2 + var5;
            float var11 = (float)Math.sqrt((double)(var9 * var9 - var10 * var10));
            float var12 = var8 - var11;
            var9 = var8 + var11;
            var10 = (float)Math.toDegrees(Math.atan((double)(var11 / var10)));
            var11 = 90.0F - var10 + var3;
            var4.lineTo(var12, 0.0F);
            var3 = var5 * 2.0F;
            var4.addArc(var12 - var5, 0.0F, var12 + var5, var3, 270.0F, var10);
            if (var14) {
               var4.addArc(var8 - var7, -var7 - var2, var8 + var7, var7 - var2, 180.0F - var11, var11 * 2.0F - 180.0F);
            } else {
               var12 = this.fabMargin;
               var2 = var6 * 2.0F;
               float var13 = var8 - var7;
               var4.addArc(var13, -(var6 + var12), var13 + var12 + var2, var12 + var6, 180.0F - var11, (var11 * 2.0F - 180.0F) / 2.0F);
               var7 = var8 + var7;
               var8 = this.fabMargin;
               var4.lineTo(var7 - (var8 / 2.0F + var6), var8 + var6);
               var8 = this.fabMargin;
               var4.addArc(var7 - (var2 + var8), -(var6 + var8), var7, var8 + var6, 90.0F, var11 - 90.0F);
            }

            var4.addArc(var9 - var5, 0.0F, var9 + var5, var3, 270.0F - var10, var10);
            var4.lineTo(var1, 0.0F);
         }
      }
   }

   public float getFabCornerRadius() {
      return this.fabCornerSize;
   }

   float getFabCradleMargin() {
      return this.fabMargin;
   }

   float getFabCradleRoundedCornerRadius() {
      return this.roundedCornerRadius;
   }

   public float getFabDiameter() {
      return this.fabDiameter;
   }

   public float getHorizontalOffset() {
      return this.horizontalOffset;
   }

   void setCradleVerticalOffset(float var1) {
      if (!(var1 < 0.0F)) {
         this.cradleVerticalOffset = var1;
      } else {
         throw new IllegalArgumentException("cradleVerticalOffset must be positive.");
      }
   }

   public void setFabCornerSize(float var1) {
      this.fabCornerSize = var1;
   }

   void setFabCradleMargin(float var1) {
      this.fabMargin = var1;
   }

   void setFabCradleRoundedCornerRadius(float var1) {
      this.roundedCornerRadius = var1;
   }

   public void setFabDiameter(float var1) {
      this.fabDiameter = var1;
   }

   void setHorizontalOffset(float var1) {
      this.horizontalOffset = var1;
   }
}
