package de.hdodenhof.circleimageview;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.widget.ImageView;
import android.widget.ImageView.ScaleType;

public class CircleImageView extends ImageView {
   private static final Config BITMAP_CONFIG = Config.ARGB_8888;
   private static final int COLORDRAWABLE_DIMENSION = 2;
   private static final int DEFAULT_BORDER_COLOR = -16777216;
   private static final boolean DEFAULT_BORDER_OVERLAY = false;
   private static final int DEFAULT_BORDER_WIDTH = 0;
   private static final int DEFAULT_CIRCLE_BACKGROUND_COLOR = 0;
   private static final ScaleType SCALE_TYPE = ScaleType.CENTER_CROP;
   private Bitmap mBitmap;
   private int mBitmapHeight;
   private final Paint mBitmapPaint;
   private BitmapShader mBitmapShader;
   private int mBitmapWidth;
   private int mBorderColor;
   private boolean mBorderOverlay;
   private final Paint mBorderPaint;
   private float mBorderRadius;
   private final RectF mBorderRect;
   private int mBorderWidth;
   private int mCircleBackgroundColor;
   private final Paint mCircleBackgroundPaint;
   private ColorFilter mColorFilter;
   private boolean mDisableCircularTransformation;
   private float mDrawableRadius;
   private final RectF mDrawableRect = new RectF();
   private boolean mReady;
   private boolean mSetupPending;
   private final Matrix mShaderMatrix;

   public CircleImageView(Context var1) {
      super(var1);
      this.mBorderRect = new RectF();
      this.mShaderMatrix = new Matrix();
      this.mBitmapPaint = new Paint();
      this.mBorderPaint = new Paint();
      this.mCircleBackgroundPaint = new Paint();
      this.mBorderColor = -16777216;
      this.mBorderWidth = 0;
      this.mCircleBackgroundColor = 0;
      this.init();
   }

   public CircleImageView(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public CircleImageView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mBorderRect = new RectF();
      this.mShaderMatrix = new Matrix();
      this.mBitmapPaint = new Paint();
      this.mBorderPaint = new Paint();
      this.mCircleBackgroundPaint = new Paint();
      this.mBorderColor = -16777216;
      this.mBorderWidth = 0;
      this.mCircleBackgroundColor = 0;
      TypedArray var4 = var1.obtainStyledAttributes(var2, R.styleable.CircleImageView, var3, 0);
      this.mBorderWidth = var4.getDimensionPixelSize(R.styleable.CircleImageView_civ_border_width, 0);
      this.mBorderColor = var4.getColor(R.styleable.CircleImageView_civ_border_color, -16777216);
      this.mBorderOverlay = var4.getBoolean(R.styleable.CircleImageView_civ_border_overlay, false);
      this.mCircleBackgroundColor = var4.getColor(R.styleable.CircleImageView_civ_circle_background_color, 0);
      var4.recycle();
      this.init();
   }

   private void applyColorFilter() {
      Paint var1 = this.mBitmapPaint;
      if (var1 != null) {
         var1.setColorFilter(this.mColorFilter);
      }
   }

   private RectF calculateBounds() {
      int var6 = this.getWidth() - this.getPaddingLeft() - this.getPaddingRight();
      int var4 = this.getHeight() - this.getPaddingTop() - this.getPaddingBottom();
      int var5 = Math.min(var6, var4);
      float var3 = (float)this.getPaddingLeft() + (float)(var6 - var5) / 2.0F;
      float var2 = (float)this.getPaddingTop() + (float)(var4 - var5) / 2.0F;
      float var1 = (float)var5;
      return new RectF(var3, var2, var3 + var1, var1 + var2);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private Bitmap getBitmapFromDrawable(Drawable var1) {
      if (var1 == null) {
         return null;
      } else if (var1 instanceof BitmapDrawable) {
         return ((BitmapDrawable)var1).getBitmap();
      } else {
         Exception var10000;
         label42: {
            Bitmap var2;
            label34: {
               try {
                  if (var1 instanceof ColorDrawable) {
                     var2 = Bitmap.createBitmap(2, 2, BITMAP_CONFIG);
                     break label34;
                  }
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var10001 = false;
                  break label42;
               }

               try {
                  var2 = Bitmap.createBitmap(var1.getIntrinsicWidth(), var1.getIntrinsicHeight(), BITMAP_CONFIG);
               } catch (Exception var5) {
                  var10000 = var5;
                  boolean var8 = false;
                  break label42;
               }
            }

            try {
               Canvas var3 = new Canvas(var2);
               var1.setBounds(0, 0, var3.getWidth(), var3.getHeight());
               var1.draw(var3);
               return var2;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var9 = false;
            }
         }

         Exception var7 = var10000;
         var7.printStackTrace();
         return null;
      }
   }

   private boolean inTouchableArea(float var1, float var2) {
      boolean var4 = this.mBorderRect.isEmpty();
      boolean var3 = true;
      if (var4) {
         return true;
      } else {
         if (!(
            Math.pow((double)(var1 - this.mBorderRect.centerX()), 2.0) + Math.pow((double)(var2 - this.mBorderRect.centerY()), 2.0)
               <= Math.pow((double)this.mBorderRadius, 2.0)
         )) {
            var3 = false;
         }

         return var3;
      }
   }

   private void init() {
      super.setScaleType(SCALE_TYPE);
      this.mReady = true;
      if (VERSION.SDK_INT >= 21) {
         this.setOutlineProvider(new CircleImageView.OutlineProvider(this));
      }

      if (this.mSetupPending) {
         this.setup();
         this.mSetupPending = false;
      }
   }

   private void initializeBitmap() {
      if (this.mDisableCircularTransformation) {
         this.mBitmap = null;
      } else {
         this.mBitmap = this.getBitmapFromDrawable(this.getDrawable());
      }

      this.setup();
   }

   private void setup() {
      if (!this.mReady) {
         this.mSetupPending = true;
      } else if (this.getWidth() != 0 || this.getHeight() != 0) {
         if (this.mBitmap == null) {
            this.invalidate();
         } else {
            this.mBitmapShader = new BitmapShader(this.mBitmap, TileMode.CLAMP, TileMode.CLAMP);
            this.mBitmapPaint.setAntiAlias(true);
            this.mBitmapPaint.setDither(true);
            this.mBitmapPaint.setFilterBitmap(true);
            this.mBitmapPaint.setShader(this.mBitmapShader);
            this.mBorderPaint.setStyle(Style.STROKE);
            this.mBorderPaint.setAntiAlias(true);
            this.mBorderPaint.setColor(this.mBorderColor);
            this.mBorderPaint.setStrokeWidth((float)this.mBorderWidth);
            this.mCircleBackgroundPaint.setStyle(Style.FILL);
            this.mCircleBackgroundPaint.setAntiAlias(true);
            this.mCircleBackgroundPaint.setColor(this.mCircleBackgroundColor);
            this.mBitmapHeight = this.mBitmap.getHeight();
            this.mBitmapWidth = this.mBitmap.getWidth();
            this.mBorderRect.set(this.calculateBounds());
            this.mBorderRadius = Math.min(
               (this.mBorderRect.height() - (float)this.mBorderWidth) / 2.0F, (this.mBorderRect.width() - (float)this.mBorderWidth) / 2.0F
            );
            this.mDrawableRect.set(this.mBorderRect);
            if (!this.mBorderOverlay) {
               int var1 = this.mBorderWidth;
               if (var1 > 0) {
                  this.mDrawableRect.inset((float)var1 - 1.0F, (float)var1 - 1.0F);
               }
            }

            this.mDrawableRadius = Math.min(this.mDrawableRect.height() / 2.0F, this.mDrawableRect.width() / 2.0F);
            this.applyColorFilter();
            this.updateShaderMatrix();
            this.invalidate();
         }
      }
   }

   private void updateShaderMatrix() {
      this.mShaderMatrix.set(null);
      float var2 = (float)this.mBitmapWidth;
      float var5 = this.mDrawableRect.height();
      float var4 = this.mDrawableRect.width();
      float var3 = (float)this.mBitmapHeight;
      float var1 = 0.0F;
      if (var2 * var5 > var4 * var3) {
         var2 = this.mDrawableRect.height() / (float)this.mBitmapHeight;
         var1 = (this.mDrawableRect.width() - (float)this.mBitmapWidth * var2) * 0.5F;
         var3 = 0.0F;
      } else {
         var2 = this.mDrawableRect.width() / (float)this.mBitmapWidth;
         var3 = (this.mDrawableRect.height() - (float)this.mBitmapHeight * var2) * 0.5F;
      }

      this.mShaderMatrix.setScale(var2, var2);
      this.mShaderMatrix.postTranslate((float)((int)(var1 + 0.5F)) + this.mDrawableRect.left, (float)((int)(var3 + 0.5F)) + this.mDrawableRect.top);
      this.mBitmapShader.setLocalMatrix(this.mShaderMatrix);
   }

   public int getBorderColor() {
      return this.mBorderColor;
   }

   public int getBorderWidth() {
      return this.mBorderWidth;
   }

   public int getCircleBackgroundColor() {
      return this.mCircleBackgroundColor;
   }

   public ColorFilter getColorFilter() {
      return this.mColorFilter;
   }

   public ScaleType getScaleType() {
      return SCALE_TYPE;
   }

   public boolean isBorderOverlay() {
      return this.mBorderOverlay;
   }

   public boolean isDisableCircularTransformation() {
      return this.mDisableCircularTransformation;
   }

   protected void onDraw(Canvas var1) {
      if (this.mDisableCircularTransformation) {
         super.onDraw(var1);
      } else if (this.mBitmap != null) {
         if (this.mCircleBackgroundColor != 0) {
            var1.drawCircle(this.mDrawableRect.centerX(), this.mDrawableRect.centerY(), this.mDrawableRadius, this.mCircleBackgroundPaint);
         }

         var1.drawCircle(this.mDrawableRect.centerX(), this.mDrawableRect.centerY(), this.mDrawableRadius, this.mBitmapPaint);
         if (this.mBorderWidth > 0) {
            var1.drawCircle(this.mBorderRect.centerX(), this.mBorderRect.centerY(), this.mBorderRadius, this.mBorderPaint);
         }
      }
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.setup();
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (this.mDisableCircularTransformation) {
         return super.onTouchEvent(var1);
      } else {
         boolean var2;
         if (this.inTouchableArea(var1.getX(), var1.getY()) && super.onTouchEvent(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   public void setAdjustViewBounds(boolean var1) {
      if (var1) {
         throw new IllegalArgumentException("adjustViewBounds not supported.");
      }
   }

   public void setBorderColor(int var1) {
      if (var1 != this.mBorderColor) {
         this.mBorderColor = var1;
         this.mBorderPaint.setColor(var1);
         this.invalidate();
      }
   }

   public void setBorderOverlay(boolean var1) {
      if (var1 != this.mBorderOverlay) {
         this.mBorderOverlay = var1;
         this.setup();
      }
   }

   public void setBorderWidth(int var1) {
      if (var1 != this.mBorderWidth) {
         this.mBorderWidth = var1;
         this.setup();
      }
   }

   public void setCircleBackgroundColor(int var1) {
      if (var1 != this.mCircleBackgroundColor) {
         this.mCircleBackgroundColor = var1;
         this.mCircleBackgroundPaint.setColor(var1);
         this.invalidate();
      }
   }

   public void setCircleBackgroundColorResource(int var1) {
      this.setCircleBackgroundColor(this.getContext().getResources().getColor(var1));
   }

   public void setColorFilter(ColorFilter var1) {
      if (var1 != this.mColorFilter) {
         this.mColorFilter = var1;
         this.applyColorFilter();
         this.invalidate();
      }
   }

   public void setDisableCircularTransformation(boolean var1) {
      if (this.mDisableCircularTransformation != var1) {
         this.mDisableCircularTransformation = var1;
         this.initializeBitmap();
      }
   }

   public void setImageBitmap(Bitmap var1) {
      super.setImageBitmap(var1);
      this.initializeBitmap();
   }

   public void setImageDrawable(Drawable var1) {
      super.setImageDrawable(var1);
      this.initializeBitmap();
   }

   public void setImageResource(int var1) {
      super.setImageResource(var1);
      this.initializeBitmap();
   }

   public void setImageURI(Uri var1) {
      super.setImageURI(var1);
      this.initializeBitmap();
   }

   public void setPadding(int var1, int var2, int var3, int var4) {
      super.setPadding(var1, var2, var3, var4);
      this.setup();
   }

   public void setPaddingRelative(int var1, int var2, int var3, int var4) {
      super.setPaddingRelative(var1, var2, var3, var4);
      this.setup();
   }

   public void setScaleType(ScaleType var1) {
      if (var1 != SCALE_TYPE) {
         throw new IllegalArgumentException(String.format("ScaleType %s not supported.", var1));
      }
   }

   private class OutlineProvider extends ViewOutlineProvider {
      final CircleImageView this$0;

      private OutlineProvider(CircleImageView var1) {
         this.this$0 = var1;
      }

      public void getOutline(View var1, Outline var2) {
         if (this.this$0.mDisableCircularTransformation) {
            ViewOutlineProvider.BACKGROUND.getOutline(var1, var2);
         } else {
            Rect var3 = new Rect();
            this.this$0.mBorderRect.roundOut(var3);
            var2.setRoundRect(var3, (float)var3.width() / 2.0F);
         }
      }
   }
}
