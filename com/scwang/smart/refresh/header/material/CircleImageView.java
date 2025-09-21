package com.scwang.smart.refresh.header.material;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.RadialGradient;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.shapes.OvalShape;
import android.os.Build.VERSION;
import android.widget.ImageView;

public class CircleImageView extends ImageView {
   protected static final int FILL_SHADOW_COLOR = 1023410176;
   protected static final int KEY_SHADOW_COLOR = 503316480;
   protected static final int SHADOW_ELEVATION = 4;
   protected static final float SHADOW_RADIUS = 3.5F;
   protected static final float X_OFFSET = 0.0F;
   protected static final float Y_OFFSET = 1.75F;
   int mShadowRadius;

   public CircleImageView(Context var1, int var2) {
      super(var1);
      float var3 = this.getResources().getDisplayMetrics().density;
      int var4 = (int)(1.75F * var3);
      int var5 = (int)(0.0F * var3);
      this.mShadowRadius = (int)(3.5F * var3);
      ShapeDrawable var6;
      if (VERSION.SDK_INT >= 21) {
         var6 = new ShapeDrawable(new OvalShape());
         this.setElevation(var3 * 4.0F);
      } else {
         var6 = new ShapeDrawable(new CircleImageView.OvalShadow(this, this.mShadowRadius));
         this.setLayerType(1, var6.getPaint());
         var6.getPaint().setShadowLayer((float)this.mShadowRadius, (float)var5, (float)var4, 503316480);
         var4 = this.mShadowRadius;
         this.setPadding(var4, var4, var4, var4);
      }

      var6.getPaint().setColor(var2);
      this.setBackground(var6);
   }

   protected void onMeasure(int var1, int var2) {
      super.onMeasure(var1, var2);
      if (VERSION.SDK_INT < 21) {
         super.setMeasuredDimension(this.getMeasuredWidth() + this.mShadowRadius * 2, this.getMeasuredHeight() + this.mShadowRadius * 2);
      }
   }

   public void setBackgroundColor(int var1) {
      if (this.getBackground() instanceof ShapeDrawable) {
         ((ShapeDrawable)this.getBackground()).getPaint().setColor(var1);
      }
   }

   private class OvalShadow extends OvalShape {
      private RadialGradient mRadialGradient;
      private Paint mShadowPaint;
      final CircleImageView this$0;

      OvalShadow(CircleImageView var1, int var2) {
         this.this$0 = var1;
         this.mShadowPaint = new Paint();
         var1.mShadowRadius = var2;
         this.updateRadialGradient((int)super.rect().width());
      }

      private void updateRadialGradient(int var1) {
         float var2 = (float)var1 / 2.0F;
         float var3 = (float)this.this$0.mShadowRadius;
         TileMode var4 = TileMode.CLAMP;
         RadialGradient var5 = new RadialGradient(var2, var2, var3, new int[]{1023410176, 0}, null, var4);
         this.mRadialGradient = var5;
         this.mShadowPaint.setShader(var5);
      }

      public void draw(Canvas var1, Paint var2) {
         CircleImageView var7 = this.this$0;
         int var6 = var7.getWidth();
         int var5 = var7.getHeight();
         float var4 = (float)var6 / 2.0F;
         float var3 = (float)var5 / 2.0F;
         var1.drawCircle(var4, var3, var4, this.mShadowPaint);
         var1.drawCircle(var4, var3, var4 - (float)this.this$0.mShadowRadius, var2);
      }

      protected void onResize(float var1, float var2) {
         super.onResize(var1, var2);
         this.updateRadialGradient((int)var1);
      }
   }
}
