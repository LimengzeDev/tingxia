package com.lxj.xpopup.widget;

import android.animation.ArgbEvaluator;
import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.util.XPopupUtils;

public class LoadingView extends View {
   private ArgbEvaluator argbEvaluator;
   float avgAngle;
   float centerX;
   float centerY;
   private int endColor;
   float endX;
   private Runnable increaseTask;
   int lineCount;
   private Paint paint;
   private float radius;
   private float radiusOffset;
   private int startColor;
   float startX;
   private float stokeWidth = 2.0F;
   int time;

   public LoadingView(Context var1) {
      this(var1, null);
   }

   public LoadingView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public LoadingView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.argbEvaluator = new ArgbEvaluator();
      this.startColor = Color.parseColor("#EEEEEE");
      this.endColor = Color.parseColor("#111111");
      this.lineCount = 10;
      this.avgAngle = 360.0F / (float)10;
      this.time = 0;
      this.increaseTask = new Runnable(this) {
         final LoadingView this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            LoadingView var1 = this.this$0;
            var1.time++;
            var1 = this.this$0;
            var1.postInvalidate(0, 0, var1.getMeasuredWidth(), this.this$0.getMeasuredHeight());
            var1 = this.this$0;
            var1.postDelayed(var1.increaseTask, 80L);
         }
      };
      this.paint = new Paint(1);
      float var4 = (float)XPopupUtils.dp2px(var1, this.stokeWidth);
      this.stokeWidth = var4;
      this.paint.setStrokeWidth(var4);
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
      this.start();
   }

   protected void onDetachedFromWindow() {
      super.onDetachedFromWindow();
      this.removeCallbacks(this.increaseTask);
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);

      for (int var4 = this.lineCount - 1; var4 >= 0; var4--) {
         int var5 = Math.abs(this.time + var4);
         int var6 = this.lineCount;
         float var2 = (float)(var5 % var6 + 1) * 1.0F / (float)var6;
         var5 = (Integer)this.argbEvaluator.evaluate(var2, this.startColor, this.endColor);
         this.paint.setColor(var5);
         var2 = this.startX;
         float var3 = this.centerY;
         var1.drawLine(var2, var3, this.endX, var3, this.paint);
         var1.drawCircle(this.startX, this.centerY, this.stokeWidth / 2.0F, this.paint);
         var1.drawCircle(this.endX, this.centerY, this.stokeWidth / 2.0F, this.paint);
         var1.rotate(this.avgAngle, this.centerX, this.centerY);
      }
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      float var5 = (float)(this.getMeasuredWidth() / 2);
      this.radius = var5;
      this.radiusOffset = var5 / 2.5F;
      this.centerX = (float)(this.getMeasuredWidth() / 2);
      this.centerY = (float)(this.getMeasuredHeight() / 2);
      var5 = (float)XPopupUtils.dp2px(this.getContext(), 2.0F);
      this.stokeWidth = var5;
      this.paint.setStrokeWidth(var5);
      var5 = this.centerX + this.radiusOffset;
      this.startX = var5;
      this.endX = var5 + this.radius / 3.0F;
   }

   public void start() {
      this.removeCallbacks(this.increaseTask);
      this.postDelayed(this.increaseTask, 80L);
   }
}
