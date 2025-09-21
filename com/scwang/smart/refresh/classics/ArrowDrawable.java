package com.scwang.smart.refresh.classics;

import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.Rect;
import com.scwang.smart.drawable.PaintDrawable;

public class ArrowDrawable extends PaintDrawable {
   private int mHeight;
   private Path mPath;
   private int mWidth = 0;

   public ArrowDrawable() {
      this.mHeight = 0;
      this.mPath = new Path();
   }

   public void draw(Canvas var1) {
      Rect var14 = this.getBounds();
      int var11 = var14.width();
      int var12 = var14.height();
      if (this.mWidth != var11 || this.mHeight != var12) {
         int var13 = var11 * 30 / 225;
         this.mPath.reset();
         float var7 = (float)var13;
         float var3 = var7 * 0.70710677F;
         float var9 = var7 / 0.70710677F;
         Path var18 = this.mPath;
         float var5 = (float)var11;
         float var6 = var5 / 2.0F;
         float var10 = (float)var12;
         var18.moveTo(var6, var10);
         Path var19 = this.mPath;
         float var2 = var10 / 2.0F;
         var19.lineTo(0.0F, var2);
         Path var20 = this.mPath;
         float var4 = var2 - var3;
         var20.lineTo(var3, var4);
         Path var21 = this.mPath;
         float var8 = var7 / 2.0F;
         var7 = var6 - var8;
         var9 = var10 - var9 - var8;
         var21.lineTo(var7, var9);
         this.mPath.lineTo(var7, 0.0F);
         Path var22 = this.mPath;
         var6 += var8;
         var22.lineTo(var6, 0.0F);
         this.mPath.lineTo(var6, var9);
         this.mPath.lineTo(var5 - var3, var4);
         this.mPath.lineTo(var5, var2);
         this.mPath.close();
         this.mWidth = var11;
         this.mHeight = var12;
      }

      var1.drawPath(this.mPath, this.mPaint);
   }
}
