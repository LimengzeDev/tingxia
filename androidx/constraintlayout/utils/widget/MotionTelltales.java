package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.util.AttributeSet;
import android.view.ViewParent;
import androidx.constraintlayout.motion.widget.MotionLayout;
import androidx.constraintlayout.widget.R;

public class MotionTelltales extends MockView {
   private static final String TAG = "MotionTelltales";
   Matrix mInvertMatrix;
   MotionLayout mMotionLayout;
   private Paint mPaintTelltales = new Paint();
   int mTailColor;
   float mTailScale;
   int mVelocityMode;
   float[] velocity = new float[2];

   public MotionTelltales(Context var1) {
      super(var1);
      this.mInvertMatrix = new Matrix();
      this.mVelocityMode = 0;
      this.mTailColor = -65281;
      this.mTailScale = 0.25F;
      this.init(var1, null);
   }

   public MotionTelltales(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mInvertMatrix = new Matrix();
      this.mVelocityMode = 0;
      this.mTailColor = -65281;
      this.mTailScale = 0.25F;
      this.init(var1, var2);
   }

   public MotionTelltales(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mInvertMatrix = new Matrix();
      this.mVelocityMode = 0;
      this.mTailColor = -65281;
      this.mTailScale = 0.25F;
      this.init(var1, var2);
   }

   private void init(Context var1, AttributeSet var2) {
      if (var2 != null) {
         TypedArray var6 = var1.obtainStyledAttributes(var2, R.styleable.MotionTelltales);
         int var4 = var6.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            if (var5 == R.styleable.MotionTelltales_telltales_tailColor) {
               this.mTailColor = var6.getColor(var5, this.mTailColor);
            } else if (var5 == R.styleable.MotionTelltales_telltales_velocityMode) {
               this.mVelocityMode = var6.getInt(var5, this.mVelocityMode);
            } else if (var5 == R.styleable.MotionTelltales_telltales_tailScale) {
               this.mTailScale = var6.getFloat(var5, this.mTailScale);
            }
         }

         var6.recycle();
      }

      this.mPaintTelltales.setColor(this.mTailColor);
      this.mPaintTelltales.setStrokeWidth(5.0F);
   }

   protected void onAttachedToWindow() {
      super.onAttachedToWindow();
   }

   @Override
   public void onDraw(Canvas var1) {
      super.onDraw(var1);
      this.getMatrix().invert(this.mInvertMatrix);
      if (this.mMotionLayout == null) {
         ViewParent var14 = this.getParent();
         if (var14 instanceof MotionLayout) {
            this.mMotionLayout = (MotionLayout)var14;
         }
      } else {
         int var10 = this.getWidth();
         int var11 = this.getHeight();
         float[] var12 = new float[]{0.1F, 0.25F, 0.5F, 0.75F, 0.9F};

         for (int var8 = 0; var8 < 5; var8++) {
            float var2 = var12[var8];

            for (int var9 = 0; var9 < 5; var9++) {
               float var3 = var12[var9];
               this.mMotionLayout.getViewVelocity(this, var3, var2, this.velocity, this.mVelocityMode);
               this.mInvertMatrix.mapVectors(this.velocity);
               float var4 = (float)var10 * var3;
               float var7 = (float)var11 * var2;
               float[] var13 = this.velocity;
               float var5 = var13[0];
               var3 = this.mTailScale;
               float var6 = var13[1];
               this.mInvertMatrix.mapVectors(var13);
               var1.drawLine(var4, var7, var4 - var5 * var3, var7 - var6 * var3, this.mPaintTelltales);
            }
         }
      }
   }

   protected void onLayout(boolean var1, int var2, int var3, int var4, int var5) {
      super.onLayout(var1, var2, var3, var4, var5);
      this.postInvalidate();
   }

   public void setText(CharSequence var1) {
      this.mText = var1.toString();
      this.requestLayout();
   }
}
