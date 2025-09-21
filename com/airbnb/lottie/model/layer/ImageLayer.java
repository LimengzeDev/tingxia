package com.airbnb.lottie.model.layer;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieImageAsset;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.animation.LPaint;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;

public class ImageLayer extends BaseLayer {
   private BaseKeyframeAnimation<ColorFilter, ColorFilter> colorFilterAnimation;
   private final Rect dst;
   private BaseKeyframeAnimation<Bitmap, Bitmap> imageAnimation;
   private final LottieImageAsset lottieImageAsset;
   private final Paint paint = new LPaint(3);
   private final Rect src = new Rect();

   ImageLayer(LottieDrawable var1, Layer var2) {
      super(var1, var2);
      this.dst = new Rect();
      this.lottieImageAsset = var1.getLottieImageAssetForId(var2.getRefId());
   }

   private Bitmap getBitmap() {
      BaseKeyframeAnimation var1 = this.imageAnimation;
      if (var1 != null) {
         Bitmap var2 = (Bitmap)var1.getValue();
         if (var2 != null) {
            return var2;
         }
      }

      String var3 = this.layerModel.getRefId();
      Bitmap var4 = this.lottieDrawable.getBitmapForId(var3);
      if (var4 != null) {
         return var4;
      } else {
         LottieImageAsset var5 = this.lottieImageAsset;
         return var5 != null ? var5.getBitmap() : null;
      }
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
      } else if (var1 == LottieProperty.IMAGE) {
         if (var2 == null) {
            this.imageAnimation = null;
         } else {
            this.imageAnimation = new ValueCallbackKeyframeAnimation<>(var2);
         }
      }
   }

   @Override
   public void drawLayer(Canvas var1, Matrix var2, int var3) {
      Bitmap var5 = this.getBitmap();
      if (var5 != null && !var5.isRecycled() && this.lottieImageAsset != null) {
         float var4 = Utils.dpScale();
         this.paint.setAlpha(var3);
         BaseKeyframeAnimation var6 = this.colorFilterAnimation;
         if (var6 != null) {
            this.paint.setColorFilter((ColorFilter)var6.getValue());
         }

         var1.save();
         var1.concat(var2);
         this.src.set(0, 0, var5.getWidth(), var5.getHeight());
         if (this.lottieDrawable.getMaintainOriginalImageBounds()) {
            this.dst.set(0, 0, (int)((float)this.lottieImageAsset.getWidth() * var4), (int)((float)this.lottieImageAsset.getHeight() * var4));
         } else {
            this.dst.set(0, 0, (int)((float)var5.getWidth() * var4), (int)((float)var5.getHeight() * var4));
         }

         var1.drawBitmap(var5, this.src, this.dst, this.paint);
         var1.restore();
      }
   }

   @Override
   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      super.getBounds(var1, var2, var3);
      if (this.lottieImageAsset != null) {
         float var4 = Utils.dpScale();
         var1.set(0.0F, 0.0F, (float)this.lottieImageAsset.getWidth() * var4, (float)this.lottieImageAsset.getHeight() * var4);
         this.boundsMatrix.mapRect(var1);
      }
   }
}
