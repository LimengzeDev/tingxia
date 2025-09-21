package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.value.LottieValueCallback;

public class SolidLayer extends BaseLayer {
   private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
   private final Layer layerModel;
   private final Paint paint;
   private final Path path;
   private final float[] points;
   private final RectF rect = new RectF();

   SolidLayer(LottieDrawable var1, Layer var2) {
      super(var1, var2);
      LPaint var3 = new LPaint();
      this.paint = var3;
      this.points = new float[8];
      this.path = new Path();
      this.layerModel = var2;
      var3.setAlpha(0);
      var3.setStyle(Style.FILL);
      var3.setColor(var2.getSolidColor());
   }

   @Override
   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      super.addValueCallback(var1, var2);
      if (var1 == LottieProperty.COLOR_FILTER) {
         if (var2 == null) {
            this.colorFilterAnimation = null;
         } else {
            this.colorFilterAnimation = new ValueCallbackKeyframeAnimation<>(var2);
         }
      }
   }

   @Override
   public void drawLayer(Canvas var1, Matrix var2, int var3) {
      int var5 = Color.alpha(this.layerModel.getSolidColor());
      if (var5 != 0) {
         int var4;
         if (this.transform.getOpacity() == null) {
            var4 = 100;
         } else {
            var4 = this.transform.getOpacity().getValue();
         }

         var3 = (int)((float)var3 / 255.0F * ((float)var5 / 255.0F * (float)var4 / 100.0F) * 255.0F);
         this.paint.setAlpha(var3);
         BaseKeyframeAnimation var6 = this.colorFilterAnimation;
         if (var6 != null) {
            this.paint.setColorFilter((ColorFilter)var6.getValue());
         }

         if (var3 > 0) {
            float[] var13 = this.points;
            var13[0] = 0.0F;
            var13[1] = 0.0F;
            var13[2] = (float)this.layerModel.getSolidWidth();
            float[] var14 = this.points;
            var14[3] = 0.0F;
            var14[4] = (float)this.layerModel.getSolidWidth();
            this.points[5] = (float)this.layerModel.getSolidHeight();
            float[] var15 = this.points;
            var15[6] = 0.0F;
            var15[7] = (float)this.layerModel.getSolidHeight();
            var2.mapPoints(this.points);
            this.path.reset();
            Path var16 = this.path;
            float[] var7 = this.points;
            var16.moveTo(var7[0], var7[1]);
            Path var8 = this.path;
            float[] var17 = this.points;
            var8.lineTo(var17[2], var17[3]);
            Path var9 = this.path;
            float[] var18 = this.points;
            var9.lineTo(var18[4], var18[5]);
            Path var19 = this.path;
            float[] var10 = this.points;
            var19.lineTo(var10[6], var10[7]);
            Path var11 = this.path;
            float[] var20 = this.points;
            var11.lineTo(var20[0], var20[1]);
            this.path.close();
            var1.drawPath(this.path, this.paint);
         }
      }
   }

   @Override
   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      super.getBounds(var1, var2, var3);
      this.rect.set(0.0F, 0.0F, (float)this.layerModel.getSolidWidth(), (float)this.layerModel.getSolidHeight());
      this.boundsMatrix.mapRect(this.rect);
      var1.set(this.rect);
   }
}
