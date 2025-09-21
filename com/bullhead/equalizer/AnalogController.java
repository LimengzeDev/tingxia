package com.bullhead.equalizer;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Paint.Align;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;

public class AnalogController extends View {
   String angle;
   Paint circlePaint;
   Paint circlePaint2;
   float currdeg;
   float deg = 3.0F;
   float downdeg;
   String label;
   int lineColor;
   Paint linePaint;
   AnalogController.onProgressChangedListener mListener;
   float midx;
   float midy;
   int progressColor;
   Paint textPaint;

   public AnalogController(Context var1) {
      super(var1);
      this.init();
   }

   public AnalogController(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.init();
   }

   public AnalogController(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.init();
   }

   public String getLabel() {
      return this.label;
   }

   public int getLineColor() {
      return this.lineColor;
   }

   public int getProgress() {
      return (int)(this.deg - 2.0F);
   }

   public int getProgressColor() {
      return this.progressColor;
   }

   void init() {
      Paint var1 = new Paint();
      this.textPaint = var1;
      var1.setColor(-1);
      this.textPaint.setStyle(Style.FILL);
      this.textPaint.setTextSize(33.0F);
      this.textPaint.setFakeBoldText(true);
      this.textPaint.setTextAlign(Align.CENTER);
      var1 = new Paint();
      this.circlePaint = var1;
      var1.setColor(Color.parseColor("#222222"));
      this.circlePaint.setStyle(Style.FILL);
      var1 = new Paint();
      this.circlePaint2 = var1;
      var1.setColor(EqualizerFragment.themeColor);
      this.circlePaint2.setStyle(Style.FILL);
      var1 = new Paint();
      this.linePaint = var1;
      var1.setColor(EqualizerFragment.themeColor);
      this.linePaint.setStrokeWidth(7.0F);
      this.angle = "0.0";
      this.label = "";
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      this.midx = (float)(var1.getWidth() / 2);
      float var6 = (float)(var1.getHeight() / 2);
      this.midy = var6;
      int var16 = (int)(Math.min(this.midx, var6) * 0.90625F);
      float var7 = Math.max(3.0F, this.deg);
      var6 = Math.min(this.deg, 21.0F);

      for (int var15 = (int)var7; var15 < 22; var15++) {
         float var8 = (float)var15 / 24.0F;
         var7 = this.midx;
         double var2 = (double)var16;
         double var4 = (1.0 - (double)var8) * (Math.PI * 2);
         var8 = (float)(Math.sin(var4) * var2);
         float var10 = this.midy;
         float var9 = (float)(var2 * Math.cos(var4));
         this.circlePaint.setColor(Color.parseColor("#111111"));
         var1.drawCircle(var7 + var8, var10 + var9, (float)var16 / 15.0F, this.circlePaint);
      }

      int var34 = 3;

      while (true) {
         var7 = (float)var34;
         if (!(var7 <= var6)) {
            float var30 = this.deg / 24.0F;
            var7 = this.midx;
            var6 = (float)var16;
            double var20 = (double)(0.4F * var6);
            double var18 = (1.0 - (double)var30) * (Math.PI * 2);
            float var11 = (float)(Math.sin(var18) * var20);
            float var13 = this.midy;
            float var14 = (float)(var20 * Math.cos(var18));
            float var33 = this.midx;
            var20 = (double)(0.6F * var6);
            var30 = (float)(Math.sin(var18) * var20);
            float var32 = this.midy;
            float var12 = (float)(var20 * Math.cos(var18));
            this.circlePaint.setColor(Color.parseColor("#222222"));
            var1.drawCircle(this.midx, this.midy, 0.8666667F * var6, this.circlePaint);
            this.circlePaint.setColor(Color.parseColor("#000000"));
            var1.drawCircle(this.midx, this.midy, var6 * 0.73333335F, this.circlePaint);
            var1.drawText(this.label, this.midx, this.midy + (float)((double)var16 * 1.1), this.textPaint);
            var1.drawLine(var11 + var7, var13 + var14, var33 + var30, var12 + var32, this.linePaint);
            return;
         }

         var7 /= 24.0F;
         float var29 = this.midx;
         double var17 = (double)var16;
         double var19 = (1.0 - (double)var7) * (Math.PI * 2);
         var1.drawCircle(var29 + (float)(var17 * Math.sin(var19)), this.midy + (float)(var17 * Math.cos(var19)), (float)var16 / 15.0F, this.circlePaint2);
         var34++;
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      this.mListener.onProgressChanged((int)(this.deg - 2.0F));
      int var4 = var1.getAction();
      boolean var6 = true;
      if (var4 == 0) {
         float var10 = var1.getX();
         float var16 = this.midx;
         var10 = (float)(Math.atan2((double)(var1.getY() - this.midy), (double)(var10 - var16)) * 180.0 / Math.PI);
         this.downdeg = var10;
         var10 -= 90.0F;
         this.downdeg = var10;
         if (var10 < 0.0F) {
            this.downdeg = var10 + 360.0F;
         }

         this.downdeg = (float)Math.floor((double)(this.downdeg / 15.0F));
         return true;
      } else if (var1.getAction() == 2) {
         float var2 = var1.getX();
         float var3 = this.midx;
         var2 = (float)(Math.atan2((double)(var1.getY() - this.midy), (double)(var2 - var3)) * 180.0 / Math.PI);
         this.currdeg = var2;
         var2 -= 90.0F;
         this.currdeg = var2;
         if (var2 < 0.0F) {
            this.currdeg = var2 + 360.0F;
         }

         var2 = (float)Math.floor((double)(this.currdeg / 15.0F));
         this.currdeg = var2;
         if (var2 == 0.0F && this.downdeg == 23.0F) {
            var3 = this.deg + 1.0F;
            this.deg = var3;
            if (var3 > 21.0F) {
               this.deg = 21.0F;
            }

            this.downdeg = var2;
         } else if (var2 == 23.0F && this.downdeg == 0.0F) {
            var3 = this.deg - 1.0F;
            this.deg = var3;
            if (var3 < 3.0F) {
               this.deg = 3.0F;
            }

            this.downdeg = var2;
         } else {
            var3 = this.deg + (var2 - this.downdeg);
            this.deg = var3;
            if (var3 > 21.0F) {
               this.deg = 21.0F;
            }

            if (this.deg < 3.0F) {
               this.deg = 3.0F;
            }

            this.downdeg = var2;
         }

         this.angle = String.valueOf(this.deg);
         this.invalidate();
         return true;
      } else {
         boolean var5 = var6;
         if (var1.getAction() != 1) {
            if (super.onTouchEvent(var1)) {
               var5 = var6;
            } else {
               var5 = false;
            }
         }

         return var5;
      }
   }

   public void setLabel(String var1) {
      this.label = var1;
   }

   public void setLineColor(int var1) {
      this.lineColor = var1;
   }

   public void setOnProgressChangedListener(AnalogController.onProgressChangedListener var1) {
      this.mListener = var1;
   }

   public void setProgress(int var1) {
      this.deg = (float)(var1 + 2);
   }

   public void setProgressColor(int var1) {
      this.progressColor = var1;
   }

   public interface onProgressChangedListener {
      void onProgressChanged(int var1);
   }
}
