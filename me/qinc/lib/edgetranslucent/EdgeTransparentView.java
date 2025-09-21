package me.qinc.lib.edgetranslucent;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.PorterDuffXfermode;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.graphics.Shader.TileMode;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;

public class EdgeTransparentView extends FrameLayout {
   private int bottomMask;
   private float drawSize;
   private int leftMask;
   private int[] mGradientColors;
   private float[] mGradientPosition;
   private int mHeight;
   private Paint mPaint;
   private int mWidth;
   private int position;
   private int rightMask;
   private int topMask = 1;

   public EdgeTransparentView(Context var1) {
      this(var1, null);
   }

   public EdgeTransparentView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public EdgeTransparentView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.bottomMask = 1 << 1;
      this.leftMask = 1 << 2;
      this.rightMask = 1 << 3;
      this.mGradientColors = new int[]{-1, 0};
      this.mGradientPosition = new float[]{0.0F, 1.0F};
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      Paint var3 = new Paint(1);
      this.mPaint = var3;
      var3.setStyle(Style.FILL);
      this.mPaint.setXfermode(new PorterDuffXfermode(Mode.DST_OUT));
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.EdgeTransparentView);
      this.position = var4.getInt(R.styleable.EdgeTransparentView_edge_position, 0);
      this.drawSize = var4.getDimension(R.styleable.EdgeTransparentView_edge_width, (float)Utils.d2p(this.getContext(), 20.0F));
      var4.recycle();
   }

   private void initShader() {
      this.mPaint.setShader(new LinearGradient(0.0F, 0.0F, 0.0F, this.drawSize, this.mGradientColors, this.mGradientPosition, TileMode.CLAMP));
   }

   protected void dispatchDraw(Canvas var1) {
      super.dispatchDraw(var1);
   }

   protected boolean drawChild(Canvas var1, View var2, long var3) {
      int var6 = var1.saveLayer(0.0F, 0.0F, (float)this.getWidth(), (float)this.getHeight(), null, 31);
      boolean var8 = super.drawChild(var1, var2, var3);
      int var7 = this.position;
      if (var7 == 0 || (var7 & this.topMask) != 0) {
         var1.drawRect(0.0F, 0.0F, (float)this.mWidth, this.drawSize, this.mPaint);
      }

      var7 = this.position;
      if (var7 == 0 || (var7 & this.bottomMask) != 0) {
         var7 = var1.save();
         var1.rotate(180.0F, (float)this.mWidth / 2.0F, (float)this.mHeight / 2.0F);
         var1.drawRect(0.0F, 0.0F, (float)this.mWidth, this.drawSize, this.mPaint);
         var1.restoreToCount(var7);
      }

      float var5 = (float)(this.mHeight - this.mWidth) / 2.0F;
      var7 = this.position;
      if (var7 == 0 || (var7 & this.leftMask) != 0) {
         var7 = var1.save();
         var1.rotate(270.0F, (float)this.mWidth / 2.0F, (float)this.mHeight / 2.0F);
         var1.translate(0.0F, var5);
         var1.drawRect(0.0F - var5, 0.0F, (float)this.mWidth + var5, this.drawSize, this.mPaint);
         var1.restoreToCount(var7);
      }

      var7 = this.position;
      if (var7 == 0 || (var7 & this.rightMask) != 0) {
         var7 = var1.save();
         var1.rotate(90.0F, (float)this.mWidth / 2.0F, (float)this.mHeight / 2.0F);
         var1.translate(0.0F, var5);
         var1.drawRect(0.0F - var5, 0.0F, (float)this.mWidth + var5, this.drawSize, this.mPaint);
         var1.restoreToCount(var7);
      }

      var1.restoreToCount(var6);
      return var8;
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.initShader();
      this.mWidth = this.getWidth();
      this.mHeight = this.getHeight();
   }
}
