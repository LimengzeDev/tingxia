package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;

public class BlankView extends View {
   public int color;
   private Paint paint = new Paint();
   public int radius;
   private RectF rect = null;
   public int strokeColor;

   public BlankView(Context var1) {
      super(var1);
      this.radius = 0;
      this.color = -1;
      this.strokeColor = Color.parseColor("#DDDDDD");
   }

   public BlankView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.radius = 0;
      this.color = -1;
      this.strokeColor = Color.parseColor("#DDDDDD");
      this.init();
   }

   public BlankView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.radius = 0;
      this.color = -1;
      this.strokeColor = Color.parseColor("#DDDDDD");
      this.init();
   }

   private void init() {
      this.paint.setAntiAlias(true);
      this.paint.setStrokeWidth(1.0F);
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      this.paint.setColor(this.color);
      RectF var3 = this.rect;
      int var2 = this.radius;
      var1.drawRoundRect(var3, (float)var2, (float)var2, this.paint);
      this.paint.setStyle(Style.STROKE);
      this.paint.setColor(this.strokeColor);
      var3 = this.rect;
      var2 = this.radius;
      var1.drawRoundRect(var3, (float)var2, (float)var2, this.paint);
      this.paint.setStyle(Style.FILL);
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.rect = new RectF(0.0F, 0.0F, (float)this.getMeasuredWidth(), (float)this.getMeasuredHeight());
   }
}
