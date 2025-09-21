package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Paint.Style;
import android.util.AttributeSet;
import android.view.View;
import com.lxj.xpopup.util.XPopupUtils;

public class CheckView extends View {
   int color = 0;
   Paint paint;
   Path path = new Path();

   public CheckView(Context var1) {
      this(var1, null);
   }

   public CheckView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public CheckView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      Paint var4 = new Paint(1);
      this.paint = var4;
      var4.setStrokeWidth((float)XPopupUtils.dp2px(var1, 2.0F));
      this.paint.setStyle(Style.STROKE);
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      if (this.color != 0) {
         this.path.moveTo((float)(this.getMeasuredWidth() / 4), (float)(this.getMeasuredHeight() / 2));
         this.path.lineTo((float)(this.getMeasuredWidth() / 2), (float)(this.getMeasuredHeight() * 3 / 4));
         this.path.lineTo((float)this.getMeasuredWidth(), (float)(this.getMeasuredHeight() / 4));
         var1.drawPath(this.path, this.paint);
      }
   }

   public void setColor(int var1) {
      this.color = var1;
      this.paint.setColor(var1);
      this.postInvalidate();
   }
}
