package com.airbnb.lottie.animation.content;

import android.graphics.PointF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.model.layer.BaseLayer;
import java.util.ArrayList;
import java.util.List;

public class RoundedCornersContent implements ShapeModifierContent, BaseKeyframeAnimation.AnimationListener {
   private static final float ROUNDED_CORNER_MAGIC_NUMBER = 0.5519F;
   private final LottieDrawable lottieDrawable;
   private final String name;
   private final BaseKeyframeAnimation<Float, Float> roundedCorners;
   private ShapeData shapeData;

   public RoundedCornersContent(LottieDrawable var1, BaseLayer var2, RoundedCorners var3) {
      this.lottieDrawable = var1;
      this.name = var3.getName();
      BaseKeyframeAnimation var4 = var3.getCornerRadius().createAnimation();
      this.roundedCorners = var4;
      var2.addAnimation(var4);
      var4.addUpdateListener(this);
   }

   private static int floorDiv(int var0, int var1) {
      int var3 = var0 / var1;
      int var2 = var3;
      if ((var0 ^ var1) < 0) {
         var2 = var3;
         if (var1 * var3 != var0) {
            var2 = var3 - 1;
         }
      }

      return var2;
   }

   private static int floorMod(int var0, int var1) {
      return var0 - floorDiv(var0, var1) * var1;
   }

   private ShapeData getShapeData(ShapeData var1) {
      List var8 = var1.getCurves();
      boolean var5 = var1.isClosed();
      int var3 = var8.size() - 1;

      int var2;
      for (var2 = 0; var3 >= 0; var3--) {
         CubicCurveData var9 = (CubicCurveData)var8.get(var3);
         CubicCurveData var7 = (CubicCurveData)var8.get(floorMod(var3 - 1, var8.size()));
         PointF var6;
         if (var3 == 0 && !var5) {
            var6 = var1.getInitialPoint();
         } else {
            var6 = var7.getVertex();
         }

         PointF var13;
         if (var3 == 0 && !var5) {
            var13 = var6;
         } else {
            var13 = var7.getControlPoint2();
         }

         PointF var14 = var9.getControlPoint1();
         boolean var4;
         if (!var1.isClosed() && var3 == 0 && var3 == var8.size() - 1) {
            var4 = true;
         } else {
            var4 = false;
         }

         if (var13.equals(var6) && var14.equals(var6) && !var4) {
            var2 += 2;
         } else {
            var2++;
         }
      }

      var1 = this.shapeData;
      if (var1 == null || var1.getCurves().size() != var2) {
         ArrayList var11 = new ArrayList(var2);

         for (int var12 = 0; var12 < var2; var12++) {
            var11.add(new CubicCurveData());
         }

         this.shapeData = new ShapeData(new PointF(0.0F, 0.0F), false, var11);
      }

      this.shapeData.setClosed(var5);
      return this.shapeData;
   }

   @Override
   public String getName() {
      return this.name;
   }

   public BaseKeyframeAnimation<Float, Float> getRoundedCorners() {
      return this.roundedCorners;
   }

   @Override
   public ShapeData modifyShape(ShapeData var1) {
      List var16 = var1.getCurves();
      if (var16.size() <= 2) {
         return var1;
      } else {
         float var2 = this.roundedCorners.getValue();
         if (var2 == 0.0F) {
            return var1;
         } else {
            ShapeData var19 = this.getShapeData(var1);
            var19.setInitialPoint(var1.getInitialPoint().x, var1.getInitialPoint().y);
            List var18 = var19.getCurves();
            boolean var14 = var1.isClosed();
            int var12 = 0;

            for (int var11 = 0; var12 < var16.size(); var12++) {
               CubicCurveData var21 = (CubicCurveData)var16.get(var12);
               CubicCurveData var20 = (CubicCurveData)var16.get(floorMod(var12 - 1, var16.size()));
               CubicCurveData var22 = (CubicCurveData)var16.get(floorMod(var12 - 2, var16.size()));
               PointF var15;
               if (var12 == 0 && !var14) {
                  var15 = var1.getInitialPoint();
               } else {
                  var15 = var20.getVertex();
               }

               PointF var17;
               if (var12 == 0 && !var14) {
                  var17 = var15;
               } else {
                  var17 = var20.getControlPoint2();
               }

               PointF var23 = var21.getControlPoint1();
               PointF var24 = var22.getVertex();
               PointF var43 = var21.getVertex();
               boolean var13;
               if (!var1.isClosed() && var12 == 0 && var12 == var16.size() - 1) {
                  var13 = true;
               } else {
                  var13 = false;
               }

               if (var17.equals(var15) && var23.equals(var15) && !var13) {
                  float var9 = var15.x;
                  float var10 = var24.x;
                  float var7 = var15.y;
                  float var8 = var24.y;
                  float var3 = var43.x;
                  float var6 = var15.x;
                  float var5 = var43.y;
                  float var4 = var15.y;
                  var7 = (float)Math.hypot((double)(var9 - var10), (double)(var7 - var8));
                  var3 = (float)Math.hypot((double)(var3 - var6), (double)(var5 - var4));
                  var4 = Math.min(var2 / var7, 0.5F);
                  var6 = Math.min(var2 / var3, 0.5F);
                  var3 = var15.x + (var24.x - var15.x) * var4;
                  var4 = var15.y + (var24.y - var15.y) * var4;
                  var5 = var15.x + (var43.x - var15.x) * var6;
                  var6 = var15.y + (var43.y - var15.y) * var6;
                  var8 = var15.x;
                  var10 = var15.y;
                  var9 = var15.x;
                  var7 = var15.y;
                  CubicCurveData var41 = (CubicCurveData)var18.get(floorMod(var11 - 1, var18.size()));
                  CubicCurveData var39 = (CubicCurveData)var18.get(var11);
                  var41.setControlPoint2(var3, var4);
                  var41.setVertex(var3, var4);
                  if (var12 == 0) {
                     var19.setInitialPoint(var3, var4);
                  }

                  var39.setControlPoint1(var3 - (var3 - var8) * 0.5519F, var4 - (var4 - var10) * 0.5519F);
                  CubicCurveData var42 = (CubicCurveData)var18.get(++var11);
                  var39.setControlPoint2(var5 - (var5 - var9) * 0.5519F, var6 - (var6 - var7) * 0.5519F);
                  var39.setVertex(var5, var6);
                  var42.setControlPoint1(var5, var6);
                  var11++;
               } else {
                  CubicCurveData var40 = (CubicCurveData)var18.get(floorMod(var11 - 1, var18.size()));
                  CubicCurveData var38 = (CubicCurveData)var18.get(var11);
                  var40.setControlPoint2(var20.getVertex().x, var20.getVertex().y);
                  var40.setVertex(var20.getVertex().x, var20.getVertex().y);
                  var38.setControlPoint1(var21.getVertex().x, var21.getVertex().y);
                  var11++;
               }
            }

            return var19;
         }
      }
   }

   @Override
   public void onValueChanged() {
      this.lottieDrawable.invalidateSelf();
   }

   @Override
   public void setContents(List<Content> var1, List<Content> var2) {
   }
}
