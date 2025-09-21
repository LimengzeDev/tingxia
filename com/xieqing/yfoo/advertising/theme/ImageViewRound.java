package com.xieqing.yfoo.advertising.theme;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.widget.ImageView;
import com.nmmedit.protect.NativeUtil;

public class ImageViewRound extends ImageView {
   public static final int DEFAUT_ROUND_RADIUS = 10;
   public static final int TYPE_CIRCLE = 0;
   public static final int TYPE_OVAL = 2;
   public static final int TYPE_ROUND = 1;
   private BitmapShader mBitmapShader;
   private int mHeight;
   private Matrix mMatrix;
   private Paint mPaint;
   private int mRadius;
   private RectF mRect;
   private int mRoundRadius;
   private int mType;
   private int mWidth;

   static {
      NativeUtil.classes2Init0(104);
   }

   public ImageViewRound(Context var1) {
      this(var1, null);
   }

   public ImageViewRound(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ImageViewRound(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.initView();
   }

   private native Bitmap drawableToBitmap(Drawable var1);

   private native void initView();

   private native void setBitmapShader();

   public native int dpTodx(int var1);

   public native int getRoundRadius();

   public native int getType();

   protected native void onDraw(Canvas var1);

   protected native void onMeasure(int var1, int var2);

   protected native void onSizeChanged(int var1, int var2, int var3, int var4);

   public native void setRoundRadius(int var1);

   public native void setType(int var1);
}
