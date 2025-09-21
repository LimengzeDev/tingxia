package androidx.constraintlayout.utils.widget;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.BitmapShader;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Outline;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.FontMetrics;
import android.graphics.Paint.Style;
import android.graphics.Path.Direction;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Drawable;
import android.os.Build.VERSION;
import android.text.Layout;
import android.text.TextPaint;
import android.util.AttributeSet;
import android.util.Log;
import android.util.TypedValue;
import android.view.View;
import android.view.ViewOutlineProvider;
import android.view.View.MeasureSpec;
import androidx.constraintlayout.motion.widget.Debug;
import androidx.constraintlayout.motion.widget.FloatLayout;
import androidx.constraintlayout.widget.R;

public class MotionLabel extends View implements FloatLayout {
   private static final int MONOSPACE = 3;
   private static final int SANS = 1;
   private static final int SERIF = 2;
   static String TAG;
   private boolean mAutoSize;
   private int mAutoSizeTextType;
   float mBackgroundPanX;
   float mBackgroundPanY;
   private float mBaseTextSize;
   private float mDeltaLeft;
   private float mFloatHeight;
   private float mFloatWidth;
   private String mFontFamily;
   private int mGravity;
   private Layout mLayout;
   boolean mNotBuilt;
   Matrix mOutlinePositionMatrix;
   private int mPaddingBottom;
   private int mPaddingLeft;
   private int mPaddingRight;
   private int mPaddingTop;
   TextPaint mPaint = new TextPaint();
   Path mPath = new Path();
   RectF mRect;
   float mRotate;
   private float mRound;
   private float mRoundPercent;
   private int mStyleIndex;
   Paint mTempPaint;
   Rect mTempRect;
   private String mText;
   private Drawable mTextBackground;
   private Bitmap mTextBackgroundBitmap;
   private Rect mTextBounds;
   private int mTextFillColor = 65535;
   private int mTextOutlineColor = 65535;
   private float mTextOutlineThickness;
   private float mTextPanX;
   private float mTextPanY;
   private BitmapShader mTextShader;
   private Matrix mTextShaderMatrix;
   private float mTextSize;
   private int mTextureEffect;
   private float mTextureHeight;
   private float mTextureWidth;
   private CharSequence mTransformed;
   private int mTypefaceIndex;
   private boolean mUseOutline = false;
   ViewOutlineProvider mViewOutlineProvider;
   float mZoom;
   Paint paintCache;
   float paintTextSize;

   public MotionLabel(Context var1) {
      super(var1);
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mTextSize = 48.0F;
      this.mBaseTextSize = Float.NaN;
      this.mTextOutlineThickness = 0.0F;
      this.mText = "Hello World";
      this.mNotBuilt = true;
      this.mTextBounds = new Rect();
      this.mPaddingLeft = 1;
      this.mPaddingRight = 1;
      this.mPaddingTop = 1;
      this.mPaddingBottom = 1;
      this.mGravity = 8388659;
      this.mAutoSizeTextType = 0;
      this.mAutoSize = false;
      this.mTextureHeight = Float.NaN;
      this.mTextureWidth = Float.NaN;
      this.mTextPanX = 0.0F;
      this.mTextPanY = 0.0F;
      this.paintCache = new Paint();
      this.mTextureEffect = 0;
      this.mBackgroundPanX = Float.NaN;
      this.mBackgroundPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, null);
   }

   public MotionLabel(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mTextSize = 48.0F;
      this.mBaseTextSize = Float.NaN;
      this.mTextOutlineThickness = 0.0F;
      this.mText = "Hello World";
      this.mNotBuilt = true;
      this.mTextBounds = new Rect();
      this.mPaddingLeft = 1;
      this.mPaddingRight = 1;
      this.mPaddingTop = 1;
      this.mPaddingBottom = 1;
      this.mGravity = 8388659;
      this.mAutoSizeTextType = 0;
      this.mAutoSize = false;
      this.mTextureHeight = Float.NaN;
      this.mTextureWidth = Float.NaN;
      this.mTextPanX = 0.0F;
      this.mTextPanY = 0.0F;
      this.paintCache = new Paint();
      this.mTextureEffect = 0;
      this.mBackgroundPanX = Float.NaN;
      this.mBackgroundPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, var2);
   }

   public MotionLabel(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mRoundPercent = 0.0F;
      this.mRound = Float.NaN;
      this.mTextSize = 48.0F;
      this.mBaseTextSize = Float.NaN;
      this.mTextOutlineThickness = 0.0F;
      this.mText = "Hello World";
      this.mNotBuilt = true;
      this.mTextBounds = new Rect();
      this.mPaddingLeft = 1;
      this.mPaddingRight = 1;
      this.mPaddingTop = 1;
      this.mPaddingBottom = 1;
      this.mGravity = 8388659;
      this.mAutoSizeTextType = 0;
      this.mAutoSize = false;
      this.mTextureHeight = Float.NaN;
      this.mTextureWidth = Float.NaN;
      this.mTextPanX = 0.0F;
      this.mTextPanY = 0.0F;
      this.paintCache = new Paint();
      this.mTextureEffect = 0;
      this.mBackgroundPanX = Float.NaN;
      this.mBackgroundPanY = Float.NaN;
      this.mZoom = Float.NaN;
      this.mRotate = Float.NaN;
      this.init(var1, var2);
   }

   private void adjustTexture(float var1, float var2, float var3, float var4) {
      if (this.mTextShaderMatrix != null) {
         this.mFloatWidth = var3 - var1;
         this.mFloatHeight = var4 - var2;
         this.updateShaderMatrix();
      }
   }

   private float getHorizontalOffset() {
      float var1;
      if (Float.isNaN(this.mBaseTextSize)) {
         var1 = 1.0F;
      } else {
         var1 = this.mTextSize / this.mBaseTextSize;
      }

      TextPaint var4 = this.mPaint;
      String var5 = this.mText;
      float var3 = var4.measureText(var5, 0, var5.length());
      float var2;
      if (Float.isNaN(this.mFloatWidth)) {
         var2 = (float)this.getMeasuredWidth();
      } else {
         var2 = this.mFloatWidth;
      }

      return (var2 - (float)this.getPaddingLeft() - (float)this.getPaddingRight() - var1 * var3) * (this.mTextPanX + 1.0F) / 2.0F;
   }

   private float getVerticalOffset() {
      float var1;
      if (Float.isNaN(this.mBaseTextSize)) {
         var1 = 1.0F;
      } else {
         var1 = this.mTextSize / this.mBaseTextSize;
      }

      FontMetrics var3 = this.mPaint.getFontMetrics();
      float var2;
      if (Float.isNaN(this.mFloatHeight)) {
         var2 = (float)this.getMeasuredHeight();
      } else {
         var2 = this.mFloatHeight;
      }

      return (var2 - (float)this.getPaddingTop() - (float)this.getPaddingBottom() - (var3.descent - var3.ascent) * var1) * (1.0F - this.mTextPanY) / 2.0F
         - var1 * var3.ascent;
   }

   private void init(Context var1, AttributeSet var2) {
      this.setUpTheme(var1, var2);
      if (var2 != null) {
         TypedArray var6 = this.getContext().obtainStyledAttributes(var2, R.styleable.MotionLabel);
         int var4 = var6.getIndexCount();

         for (int var3 = 0; var3 < var4; var3++) {
            int var5 = var6.getIndex(var3);
            if (var5 == R.styleable.MotionLabel_android_text) {
               this.setText(var6.getText(var5));
            } else if (var5 == R.styleable.MotionLabel_android_fontFamily) {
               this.mFontFamily = var6.getString(var5);
            } else if (var5 == R.styleable.MotionLabel_scaleFromTextSize) {
               this.mBaseTextSize = (float)var6.getDimensionPixelSize(var5, (int)this.mBaseTextSize);
            } else if (var5 == R.styleable.MotionLabel_android_textSize) {
               this.mTextSize = (float)var6.getDimensionPixelSize(var5, (int)this.mTextSize);
            } else if (var5 == R.styleable.MotionLabel_android_textStyle) {
               this.mStyleIndex = var6.getInt(var5, this.mStyleIndex);
            } else if (var5 == R.styleable.MotionLabel_android_typeface) {
               this.mTypefaceIndex = var6.getInt(var5, this.mTypefaceIndex);
            } else if (var5 == R.styleable.MotionLabel_android_textColor) {
               this.mTextFillColor = var6.getColor(var5, this.mTextFillColor);
            } else if (var5 == R.styleable.MotionLabel_borderRound) {
               this.mRound = var6.getDimension(var5, this.mRound);
               if (VERSION.SDK_INT >= 21) {
                  this.setRound(this.mRound);
               }
            } else if (var5 == R.styleable.MotionLabel_borderRoundPercent) {
               this.mRoundPercent = var6.getFloat(var5, this.mRoundPercent);
               if (VERSION.SDK_INT >= 21) {
                  this.setRoundPercent(this.mRoundPercent);
               }
            } else if (var5 == R.styleable.MotionLabel_android_gravity) {
               this.setGravity(var6.getInt(var5, -1));
            } else if (var5 == R.styleable.MotionLabel_android_autoSizeTextType) {
               this.mAutoSizeTextType = var6.getInt(var5, 0);
            } else if (var5 == R.styleable.MotionLabel_textOutlineColor) {
               this.mTextOutlineColor = var6.getInt(var5, this.mTextOutlineColor);
               this.mUseOutline = true;
            } else if (var5 == R.styleable.MotionLabel_textOutlineThickness) {
               this.mTextOutlineThickness = var6.getDimension(var5, this.mTextOutlineThickness);
               this.mUseOutline = true;
            } else if (var5 == R.styleable.MotionLabel_textBackground) {
               this.mTextBackground = var6.getDrawable(var5);
               this.mUseOutline = true;
            } else if (var5 == R.styleable.MotionLabel_textBackgroundPanX) {
               this.mBackgroundPanX = var6.getFloat(var5, this.mBackgroundPanX);
            } else if (var5 == R.styleable.MotionLabel_textBackgroundPanY) {
               this.mBackgroundPanY = var6.getFloat(var5, this.mBackgroundPanY);
            } else if (var5 == R.styleable.MotionLabel_textPanX) {
               this.mTextPanX = var6.getFloat(var5, this.mTextPanX);
            } else if (var5 == R.styleable.MotionLabel_textPanY) {
               this.mTextPanY = var6.getFloat(var5, this.mTextPanY);
            } else if (var5 == R.styleable.MotionLabel_textBackgroundRotate) {
               this.mRotate = var6.getFloat(var5, this.mRotate);
            } else if (var5 == R.styleable.MotionLabel_textBackgroundZoom) {
               this.mZoom = var6.getFloat(var5, this.mZoom);
            } else if (var5 == R.styleable.MotionLabel_textureHeight) {
               this.mTextureHeight = var6.getDimension(var5, this.mTextureHeight);
            } else if (var5 == R.styleable.MotionLabel_textureWidth) {
               this.mTextureWidth = var6.getDimension(var5, this.mTextureWidth);
            } else if (var5 == R.styleable.MotionLabel_textureEffect) {
               this.mTextureEffect = var6.getInt(var5, this.mTextureEffect);
            }
         }

         var6.recycle();
      }

      this.setupTexture();
      this.setupPath();
   }

   private void setTypefaceFromAttrs(String var1, int var2, int var3) {
      Typeface var7;
      if (var1 != null) {
         Typeface var6 = Typeface.create(var1, var3);
         var7 = var6;
         if (var6 != null) {
            this.setTypeface(var6);
            return;
         }
      } else {
         var7 = null;
      }

      boolean var5 = true;
      if (var2 != 1) {
         if (var2 != 2) {
            if (var2 == 3) {
               var7 = Typeface.MONOSPACE;
            }
         } else {
            var7 = Typeface.SERIF;
         }
      } else {
         var7 = Typeface.SANS_SERIF;
      }

      float var4 = 0.0F;
      if (var3 > 0) {
         Typeface var8;
         if (var7 == null) {
            var8 = Typeface.defaultFromStyle(var3);
         } else {
            var8 = Typeface.create(var7, var3);
         }

         this.setTypeface(var8);
         if (var8 != null) {
            var2 = var8.getStyle();
         } else {
            var2 = 0;
         }

         var2 = ~var2 & var3;
         TextPaint var9 = this.mPaint;
         if ((var2 & 1) == 0) {
            var5 = false;
         }

         var9.setFakeBoldText(var5);
         TextPaint var10 = this.mPaint;
         if ((var2 & 2) != 0) {
            var4 = -0.25F;
         }

         var10.setTextSkewX(var4);
      } else {
         this.mPaint.setFakeBoldText(false);
         this.mPaint.setTextSkewX(0.0F);
         this.setTypeface(var7);
      }
   }

   private void setUpTheme(Context var1, AttributeSet var2) {
      TypedValue var5 = new TypedValue();
      var1.getTheme().resolveAttribute(androidx.appcompat.R.attr.colorPrimary, var5, true);
      TextPaint var4 = this.mPaint;
      int var3 = var5.data;
      this.mTextFillColor = var3;
      var4.setColor(var3);
   }

   private void setupTexture() {
      if (this.mTextBackground != null) {
         this.mTextShaderMatrix = new Matrix();
         int var2 = this.mTextBackground.getIntrinsicWidth();
         int var4 = this.mTextBackground.getIntrinsicHeight();
         int var3 = 128;
         int var1 = var2;
         if (var2 <= 0) {
            var2 = this.getWidth();
            var1 = var2;
            if (var2 == 0) {
               if (Float.isNaN(this.mTextureWidth)) {
                  var1 = 128;
               } else {
                  var1 = (int)this.mTextureWidth;
               }
            }
         }

         var2 = var4;
         if (var4 <= 0) {
            var4 = this.getHeight();
            var2 = var4;
            if (var4 == 0) {
               if (Float.isNaN(this.mTextureHeight)) {
                  var2 = var3;
               } else {
                  var2 = (int)this.mTextureHeight;
               }
            }
         }

         var4 = var1;
         var3 = var2;
         if (this.mTextureEffect != 0) {
            var4 = var1 / 2;
            var3 = var2 / 2;
         }

         this.mTextBackgroundBitmap = Bitmap.createBitmap(var4, var3, Config.ARGB_8888);
         Canvas var5 = new Canvas(this.mTextBackgroundBitmap);
         this.mTextBackground.setBounds(0, 0, var5.getWidth(), var5.getHeight());
         this.mTextBackground.setFilterBitmap(true);
         this.mTextBackground.draw(var5);
         if (this.mTextureEffect != 0) {
            this.mTextBackgroundBitmap = this.blur(this.mTextBackgroundBitmap, 4);
         }

         this.mTextShader = new BitmapShader(this.mTextBackgroundBitmap, TileMode.REPEAT, TileMode.REPEAT);
      }
   }

   private void updateShaderMatrix() {
      boolean var10 = Float.isNaN(this.mBackgroundPanX);
      float var3 = 0.0F;
      float var1;
      if (var10) {
         var1 = 0.0F;
      } else {
         var1 = this.mBackgroundPanX;
      }

      float var2;
      if (Float.isNaN(this.mBackgroundPanY)) {
         var2 = 0.0F;
      } else {
         var2 = this.mBackgroundPanY;
      }

      float var6;
      if (Float.isNaN(this.mZoom)) {
         var6 = 1.0F;
      } else {
         var6 = this.mZoom;
      }

      if (!Float.isNaN(this.mRotate)) {
         var3 = this.mRotate;
      }

      this.mTextShaderMatrix.reset();
      float var9 = (float)this.mTextBackgroundBitmap.getWidth();
      float var8 = (float)this.mTextBackgroundBitmap.getHeight();
      float var4;
      if (Float.isNaN(this.mTextureWidth)) {
         var4 = this.mFloatWidth;
      } else {
         var4 = this.mTextureWidth;
      }

      float var5;
      if (Float.isNaN(this.mTextureHeight)) {
         var5 = this.mFloatHeight;
      } else {
         var5 = this.mTextureHeight;
      }

      float var7;
      if (var9 * var5 < var8 * var4) {
         var7 = var4 / var9;
      } else {
         var7 = var5 / var8;
      }

      var6 *= var7;
      this.mTextShaderMatrix.postScale(var6, var6);
      var9 *= var6;
      var7 = var4 - var9;
      var8 = var6 * var8;
      var6 = var5 - var8;
      if (!Float.isNaN(this.mTextureHeight)) {
         var6 = this.mTextureHeight / 2.0F;
      }

      if (!Float.isNaN(this.mTextureWidth)) {
         var7 = this.mTextureWidth / 2.0F;
      }

      this.mTextShaderMatrix.postTranslate((var1 * var7 + var4 - var9) * 0.5F, (var2 * var6 + var5 - var8) * 0.5F);
      this.mTextShaderMatrix.postRotate(var3, var4 / 2.0F, var5 / 2.0F);
      this.mTextShader.setLocalMatrix(this.mTextShaderMatrix);
   }

   Bitmap blur(Bitmap var1, int var2) {
      System.nanoTime();
      int var4 = var1.getWidth();
      int var3 = var1.getHeight();
      int var5 = var4 / 2;
      var4 = var3 / 2;
      var1 = Bitmap.createScaledBitmap(var1, var5, var4, true);

      for (int var7 = 0; var7 < var2 && var5 >= 32 && var4 >= 32; var7++) {
         var5 /= 2;
         var4 /= 2;
         var1 = Bitmap.createScaledBitmap(var1, var5, var4, true);
      }

      return var1;
   }

   void buildShape(float var1) {
      if (this.mUseOutline || var1 != 1.0F) {
         this.mPath.reset();
         String var3 = this.mText;
         int var2 = var3.length();
         this.mPaint.getTextBounds(var3, 0, var2, this.mTextBounds);
         this.mPaint.getTextPath(var3, 0, var2, 0.0F, 0.0F, this.mPath);
         if (var1 != 1.0F) {
            String var4 = TAG;
            StringBuilder var5 = new StringBuilder();
            var5.append(Debug.getLoc());
            var5.append(" scale ");
            var5.append(var1);
            Log.v(var4, var5.toString());
            Matrix var6 = new Matrix();
            var6.postScale(var1, var1);
            this.mPath.transform(var6);
         }

         Rect var7 = this.mTextBounds;
         var7.right--;
         Rect var8 = this.mTextBounds;
         var8.left++;
         Rect var9 = this.mTextBounds;
         var9.bottom++;
         Rect var10 = this.mTextBounds;
         var10.top--;
         RectF var11 = new RectF();
         var11.bottom = (float)this.getHeight();
         var11.right = (float)this.getWidth();
         this.mNotBuilt = false;
      }
   }

   public float getRound() {
      return this.mRound;
   }

   public float getRoundPercent() {
      return this.mRoundPercent;
   }

   public float getScaleFromTextSize() {
      return this.mBaseTextSize;
   }

   public float getTextBackgroundPanX() {
      return this.mBackgroundPanX;
   }

   public float getTextBackgroundPanY() {
      return this.mBackgroundPanY;
   }

   public float getTextBackgroundRotate() {
      return this.mRotate;
   }

   public float getTextBackgroundZoom() {
      return this.mZoom;
   }

   public int getTextOutlineColor() {
      return this.mTextOutlineColor;
   }

   public float getTextPanX() {
      return this.mTextPanX;
   }

   public float getTextPanY() {
      return this.mTextPanY;
   }

   public float getTextureHeight() {
      return this.mTextureHeight;
   }

   public float getTextureWidth() {
      return this.mTextureWidth;
   }

   public Typeface getTypeface() {
      return this.mPaint.getTypeface();
   }

   @Override
   public void layout(float var1, float var2, float var3, float var4) {
      int var8 = (int)(var1 + 0.5F);
      this.mDeltaLeft = var1 - (float)var8;
      int var12 = (int)(var3 + 0.5F);
      int var9 = var12 - var8;
      int var11 = (int)(var4 + 0.5F);
      int var7 = (int)(0.5F + var2);
      int var10 = var11 - var7;
      float var6 = var3 - var1;
      this.mFloatWidth = var6;
      float var5 = var4 - var2;
      this.mFloatHeight = var5;
      this.adjustTexture(var1, var2, var3, var4);
      if (this.getMeasuredHeight() == var10 && this.getMeasuredWidth() == var9) {
         super.layout(var8, var7, var12, var11);
      } else {
         this.measure(MeasureSpec.makeMeasureSpec(var9, 1073741824), MeasureSpec.makeMeasureSpec(var10, 1073741824));
         super.layout(var8, var7, var12, var11);
      }

      if (this.mAutoSize) {
         if (this.mTempRect == null) {
            this.mTempPaint = new Paint();
            this.mTempRect = new Rect();
            this.mTempPaint.set(this.mPaint);
            this.paintTextSize = this.mTempPaint.getTextSize();
         }

         this.mFloatWidth = var6;
         this.mFloatHeight = var5;
         Paint var14 = this.mTempPaint;
         String var13 = this.mText;
         var14.getTextBounds(var13, 0, var13.length(), this.mTempRect);
         var7 = this.mTempRect.width();
         var1 = (float)this.mTempRect.height() * 1.3F;
         var2 = var6 - (float)this.mPaddingRight - (float)this.mPaddingLeft;
         var3 = var5 - (float)this.mPaddingBottom - (float)this.mPaddingTop;
         var4 = (float)var7;
         if (var4 * var3 > var1 * var2) {
            this.mPaint.setTextSize(this.paintTextSize * var2 / var4);
         } else {
            this.mPaint.setTextSize(this.paintTextSize * var3 / var1);
         }

         if (this.mUseOutline || !Float.isNaN(this.mBaseTextSize)) {
            if (Float.isNaN(this.mBaseTextSize)) {
               var1 = 1.0F;
            } else {
               var1 = this.mTextSize / this.mBaseTextSize;
            }

            this.buildShape(var1);
         }
      }
   }

   public void layout(int var1, int var2, int var3, int var4) {
      super.layout(var1, var2, var3, var4);
      boolean var12 = Float.isNaN(this.mBaseTextSize);
      float var5;
      if (var12) {
         var5 = 1.0F;
      } else {
         var5 = this.mTextSize / this.mBaseTextSize;
      }

      this.mFloatWidth = (float)(var3 - var1);
      this.mFloatHeight = (float)(var4 - var2);
      float var6 = var5;
      if (this.mAutoSize) {
         if (this.mTempRect == null) {
            this.mTempPaint = new Paint();
            this.mTempRect = new Rect();
            this.mTempPaint.set(this.mPaint);
            this.paintTextSize = this.mTempPaint.getTextSize();
         }

         Paint var14 = this.mTempPaint;
         String var13 = this.mText;
         var14.getTextBounds(var13, 0, var13.length(), this.mTempRect);
         int var10 = this.mTempRect.width();
         int var11 = (int)((float)this.mTempRect.height() * 1.3F);
         var6 = this.mFloatWidth - (float)this.mPaddingRight - (float)this.mPaddingLeft;
         float var7 = this.mFloatHeight - (float)this.mPaddingBottom - (float)this.mPaddingTop;
         if (var12) {
            float var9 = (float)var10;
            float var8 = (float)var11;
            if (var9 * var7 > var8 * var6) {
               this.mPaint.setTextSize(this.paintTextSize * var6 / var9);
               var6 = var5;
            } else {
               this.mPaint.setTextSize(this.paintTextSize * var7 / var8);
               var6 = var5;
            }
         } else {
            var5 = (float)var10;
            float var17 = (float)var11;
            if (var5 * var7 > var17 * var6) {
               var6 /= var5;
            } else {
               var6 = var7 / var17;
            }
         }
      }

      if (this.mUseOutline || !var12) {
         this.adjustTexture((float)var1, (float)var2, (float)var3, (float)var4);
         this.buildShape(var6);
      }
   }

   protected void onDraw(Canvas var1) {
      float var2;
      if (Float.isNaN(this.mBaseTextSize)) {
         var2 = 1.0F;
      } else {
         var2 = this.mTextSize / this.mBaseTextSize;
      }

      super.onDraw(var1);
      if (!this.mUseOutline && var2 == 1.0F) {
         float var10 = (float)this.mPaddingLeft;
         float var5 = this.getHorizontalOffset();
         var2 = (float)this.mPaddingTop;
         float var9 = this.getVerticalOffset();
         var1.drawText(this.mText, this.mDeltaLeft + var10 + var5, var2 + var9, this.mPaint);
      } else {
         if (this.mNotBuilt) {
            this.buildShape(var2);
         }

         if (this.mOutlinePositionMatrix == null) {
            this.mOutlinePositionMatrix = new Matrix();
         }

         if (this.mUseOutline) {
            this.paintCache.set(this.mPaint);
            this.mOutlinePositionMatrix.reset();
            float var4 = (float)this.mPaddingLeft + this.getHorizontalOffset();
            float var3 = (float)this.mPaddingTop + this.getVerticalOffset();
            this.mOutlinePositionMatrix.postTranslate(var4, var3);
            this.mOutlinePositionMatrix.preScale(var2, var2);
            this.mPath.transform(this.mOutlinePositionMatrix);
            if (this.mTextShader != null) {
               this.mPaint.setFilterBitmap(true);
               this.mPaint.setShader(this.mTextShader);
            } else {
               this.mPaint.setColor(this.mTextFillColor);
            }

            this.mPaint.setStyle(Style.FILL);
            this.mPaint.setStrokeWidth(this.mTextOutlineThickness);
            var1.drawPath(this.mPath, this.mPaint);
            if (this.mTextShader != null) {
               this.mPaint.setShader(null);
            }

            this.mPaint.setColor(this.mTextOutlineColor);
            this.mPaint.setStyle(Style.STROKE);
            this.mPaint.setStrokeWidth(this.mTextOutlineThickness);
            var1.drawPath(this.mPath, this.mPaint);
            this.mOutlinePositionMatrix.reset();
            this.mOutlinePositionMatrix.postTranslate(-var4, -var3);
            this.mPath.transform(this.mOutlinePositionMatrix);
            this.mPaint.set(this.paintCache);
         } else {
            var2 = (float)this.mPaddingLeft + this.getHorizontalOffset();
            float var8 = (float)this.mPaddingTop + this.getVerticalOffset();
            this.mOutlinePositionMatrix.reset();
            this.mOutlinePositionMatrix.preTranslate(var2, var8);
            this.mPath.transform(this.mOutlinePositionMatrix);
            this.mPaint.setColor(this.mTextFillColor);
            this.mPaint.setStyle(Style.FILL_AND_STROKE);
            this.mPaint.setStrokeWidth(this.mTextOutlineThickness);
            var1.drawPath(this.mPath, this.mPaint);
            this.mOutlinePositionMatrix.reset();
            this.mOutlinePositionMatrix.preTranslate(-var2, -var8);
            this.mPath.transform(this.mOutlinePositionMatrix);
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      int var3 = MeasureSpec.getMode(var1);
      int var6 = MeasureSpec.getMode(var2);
      var1 = MeasureSpec.getSize(var1);
      int var4 = MeasureSpec.getSize(var2);
      this.mAutoSize = false;
      this.mPaddingLeft = this.getPaddingLeft();
      this.mPaddingRight = this.getPaddingRight();
      this.mPaddingTop = this.getPaddingTop();
      this.mPaddingBottom = this.getPaddingBottom();
      if (var3 == 1073741824 && var6 == 1073741824) {
         var2 = var1;
         var3 = var4;
         if (this.mAutoSizeTextType != 0) {
            this.mAutoSize = true;
            var2 = var1;
            var3 = var4;
         }
      } else {
         TextPaint var7 = this.mPaint;
         String var8 = this.mText;
         var7.getTextBounds(var8, 0, var8.length(), this.mTextBounds);
         if (var3 != 1073741824) {
            var1 = (int)((float)this.mTextBounds.width() + 0.99999F);
         }

         int var5 = var1 + this.mPaddingLeft + this.mPaddingRight;
         var2 = var5;
         var3 = var4;
         if (var6 != 1073741824) {
            var2 = (int)((float)this.mPaint.getFontMetricsInt(null) + 0.99999F);
            var1 = var2;
            if (var6 == Integer.MIN_VALUE) {
               var1 = Math.min(var4, var2);
            }

            var3 = this.mPaddingTop + this.mPaddingBottom + var1;
            var2 = var5;
         }
      }

      this.setMeasuredDimension(var2, var3);
   }

   public void setGravity(int var1) {
      int var2 = var1;
      if ((var1 & 8388615) == 0) {
         var2 = var1 | 8388611;
      }

      var1 = var2;
      if ((var2 & 112) == 0) {
         var1 = var2 | 48;
      }

      if (var1 != this.mGravity) {
         this.invalidate();
      }

      this.mGravity = var1;
      var2 = var1 & 112;
      if (var2 != 48) {
         if (var2 != 80) {
            this.mTextPanY = 0.0F;
         } else {
            this.mTextPanY = 1.0F;
         }
      } else {
         this.mTextPanY = -1.0F;
      }

      label48: {
         var1 &= 8388615;
         if (var1 != 3) {
            if (var1 == 5) {
               break label48;
            }

            if (var1 != 8388611) {
               if (var1 != 8388613) {
                  this.mTextPanX = 0.0F;
                  return;
               }
               break label48;
            }
         }

         this.mTextPanX = -1.0F;
         return;
      }

      this.mTextPanX = 1.0F;
   }

   public void setRound(float var1) {
      if (Float.isNaN(var1)) {
         this.mRound = var1;
         var1 = this.mRoundPercent;
         this.mRoundPercent = -1.0F;
         this.setRoundPercent(var1);
      } else {
         boolean var2;
         if (this.mRound != var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         this.mRound = var1;
         if (var1 != 0.0F) {
            if (this.mPath == null) {
               this.mPath = new Path();
            }

            if (this.mRect == null) {
               this.mRect = new RectF();
            }

            if (VERSION.SDK_INT >= 21) {
               if (this.mViewOutlineProvider == null) {
                  ViewOutlineProvider var5 = new ViewOutlineProvider(this) {
                     final MotionLabel this$0;

                     {
                        this.this$0 = var1;
                     }

                     public void getOutline(View var1, Outline var2) {
                        var2.setRoundRect(0, 0, this.this$0.getWidth(), this.this$0.getHeight(), this.this$0.mRound);
                     }
                  };
                  this.mViewOutlineProvider = var5;
                  this.setOutlineProvider(var5);
               }

               this.setClipToOutline(true);
            }

            int var3 = this.getWidth();
            int var4 = this.getHeight();
            this.mRect.set(0.0F, 0.0F, (float)var3, (float)var4);
            this.mPath.reset();
            Path var6 = this.mPath;
            RectF var9 = this.mRect;
            var1 = this.mRound;
            var6.addRoundRect(var9, var1, var1, Direction.CW);
         } else if (VERSION.SDK_INT >= 21) {
            this.setClipToOutline(false);
         }

         if (var2 && VERSION.SDK_INT >= 21) {
            this.invalidateOutline();
         }
      }
   }

   public void setRoundPercent(float var1) {
      boolean var2;
      if (this.mRoundPercent != var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mRoundPercent = var1;
      if (var1 != 0.0F) {
         if (this.mPath == null) {
            this.mPath = new Path();
         }

         if (this.mRect == null) {
            this.mRect = new RectF();
         }

         if (VERSION.SDK_INT >= 21) {
            if (this.mViewOutlineProvider == null) {
               ViewOutlineProvider var5 = new ViewOutlineProvider(this) {
                  final MotionLabel this$0;

                  {
                     this.this$0 = var1;
                  }

                  public void getOutline(View var1, Outline var2) {
                     int var3 = this.this$0.getWidth();
                     int var4 = this.this$0.getHeight();
                     var2.setRoundRect(0, 0, var3, var4, (float)Math.min(var3, var4) * this.this$0.mRoundPercent / 2.0F);
                  }
               };
               this.mViewOutlineProvider = var5;
               this.setOutlineProvider(var5);
            }

            this.setClipToOutline(true);
         }

         int var4 = this.getWidth();
         int var3 = this.getHeight();
         var1 = (float)Math.min(var4, var3) * this.mRoundPercent / 2.0F;
         this.mRect.set(0.0F, 0.0F, (float)var4, (float)var3);
         this.mPath.reset();
         this.mPath.addRoundRect(this.mRect, var1, var1, Direction.CW);
      } else if (VERSION.SDK_INT >= 21) {
         this.setClipToOutline(false);
      }

      if (var2 && VERSION.SDK_INT >= 21) {
         this.invalidateOutline();
      }
   }

   public void setScaleFromTextSize(float var1) {
      this.mBaseTextSize = var1;
   }

   public void setText(CharSequence var1) {
      this.mText = var1.toString();
      this.invalidate();
   }

   public void setTextBackgroundPanX(float var1) {
      this.mBackgroundPanX = var1;
      this.updateShaderMatrix();
      this.invalidate();
   }

   public void setTextBackgroundPanY(float var1) {
      this.mBackgroundPanY = var1;
      this.updateShaderMatrix();
      this.invalidate();
   }

   public void setTextBackgroundRotate(float var1) {
      this.mRotate = var1;
      this.updateShaderMatrix();
      this.invalidate();
   }

   public void setTextBackgroundZoom(float var1) {
      this.mZoom = var1;
      this.updateShaderMatrix();
      this.invalidate();
   }

   public void setTextFillColor(int var1) {
      this.mTextFillColor = var1;
      this.invalidate();
   }

   public void setTextOutlineColor(int var1) {
      this.mTextOutlineColor = var1;
      this.mUseOutline = true;
      this.invalidate();
   }

   public void setTextOutlineThickness(float var1) {
      this.mTextOutlineThickness = var1;
      this.mUseOutline = true;
      if (Float.isNaN(var1)) {
         this.mTextOutlineThickness = 1.0F;
         this.mUseOutline = false;
      }

      this.invalidate();
   }

   public void setTextPanX(float var1) {
      this.mTextPanX = var1;
      this.invalidate();
   }

   public void setTextPanY(float var1) {
      this.mTextPanY = var1;
      this.invalidate();
   }

   public void setTextSize(float var1) {
      this.mTextSize = var1;
      String var2 = TAG;
      StringBuilder var3 = new StringBuilder();
      var3.append(Debug.getLoc());
      var3.append("  ");
      var3.append(var1);
      var3.append(" / ");
      var3.append(this.mBaseTextSize);
      Log.v(var2, var3.toString());
      TextPaint var5 = this.mPaint;
      if (!Float.isNaN(this.mBaseTextSize)) {
         var1 = this.mBaseTextSize;
      }

      var5.setTextSize(var1);
      if (Float.isNaN(this.mBaseTextSize)) {
         var1 = 1.0F;
      } else {
         var1 = this.mTextSize / this.mBaseTextSize;
      }

      this.buildShape(var1);
      this.requestLayout();
      this.invalidate();
   }

   public void setTextureHeight(float var1) {
      this.mTextureHeight = var1;
      this.updateShaderMatrix();
      this.invalidate();
   }

   public void setTextureWidth(float var1) {
      this.mTextureWidth = var1;
      this.updateShaderMatrix();
      this.invalidate();
   }

   public void setTypeface(Typeface var1) {
      if (this.mPaint.getTypeface() != var1) {
         this.mPaint.setTypeface(var1);
         if (this.mLayout != null) {
            this.mLayout = null;
            this.requestLayout();
            this.invalidate();
         }
      }
   }

   void setupPath() {
      this.mPaddingLeft = this.getPaddingLeft();
      this.mPaddingRight = this.getPaddingRight();
      this.mPaddingTop = this.getPaddingTop();
      this.mPaddingBottom = this.getPaddingBottom();
      this.setTypefaceFromAttrs(this.mFontFamily, this.mTypefaceIndex, this.mStyleIndex);
      this.mPaint.setColor(this.mTextFillColor);
      this.mPaint.setStrokeWidth(this.mTextOutlineThickness);
      this.mPaint.setStyle(Style.FILL_AND_STROKE);
      this.mPaint.setFlags(128);
      this.setTextSize(this.mTextSize);
      this.mPaint.setAntiAlias(true);
   }
}
