package com.kyleduo.switchbutton;

import android.animation.ValueAnimator;
import android.animation.ValueAnimator.AnimatorUpdateListener;
import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.PointF;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.StateListDrawable;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Build.VERSION;
import android.os.Parcelable.Creator;
import android.text.Layout;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import android.view.ViewParent;
import android.view.View.BaseSavedState;
import android.view.View.MeasureSpec;
import android.view.animation.AccelerateDecelerateInterpolator;
import android.widget.CompoundButton;
import android.widget.CompoundButton.OnCheckedChangeListener;

public class SwitchButton extends CompoundButton {
   private static final int[] CHECKED_PRESSED_STATE = new int[]{16842912, 16842910, 16842919};
   public static final int DEFAULT_ANIMATION_DURATION = 250;
   public static final int DEFAULT_THUMB_MARGIN_DP = 2;
   public static final float DEFAULT_THUMB_RANGE_RATIO = 1.8F;
   public static final int DEFAULT_THUMB_SIZE_DP = 20;
   public static final int DEFAULT_TINT_COLOR = 3309506;
   private static final int[] UNCHECKED_PRESSED_STATE = new int[]{-16842912, 16842910, 16842919};
   private long mAnimationDuration;
   private ColorStateList mBackColor;
   private Drawable mBackDrawable;
   private int mBackHeight;
   private float mBackRadius;
   private RectF mBackRectF;
   private int mBackWidth;
   private boolean mCatch;
   private OnCheckedChangeListener mChildOnCheckedChangeListener;
   private int mClickTimeout;
   private int mCurrBackColor;
   private int mCurrThumbColor;
   private Drawable mCurrentBackDrawable;
   private boolean mDrawDebugRect = false;
   private boolean mFadeBack;
   private boolean mIsBackUseDrawable;
   private boolean mIsThumbUseDrawable;
   private float mLastX;
   private int mNextBackColor;
   private Drawable mNextBackDrawable;
   private Layout mOffLayout;
   private int mOffTextColor;
   private Layout mOnLayout;
   private int mOnTextColor;
   private Paint mPaint;
   private RectF mPresentThumbRectF;
   private float mProgress;
   private ValueAnimator mProgressAnimator;
   private boolean mReady;
   private Paint mRectPaint;
   private boolean mRestoring = false;
   private RectF mSafeRectF;
   private float mStartX;
   private float mStartY;
   private int mTextAdjust;
   private int mTextExtra;
   private float mTextHeight;
   private CharSequence mTextOff;
   private RectF mTextOffRectF;
   private CharSequence mTextOn;
   private RectF mTextOnRectF;
   private TextPaint mTextPaint;
   private int mTextThumbInset;
   private float mTextWidth;
   private ColorStateList mThumbColor;
   private Drawable mThumbDrawable;
   private int mThumbHeight;
   private RectF mThumbMargin;
   private float mThumbRadius;
   private float mThumbRangeRatio;
   private RectF mThumbRectF;
   private int mThumbWidth;
   private int mTintColor;
   private int mTouchSlop;
   private SwitchButton.UnsetPressedState mUnsetPressedState;

   public SwitchButton(Context var1) {
      super(var1);
      this.mReady = false;
      this.mCatch = false;
      this.init(null);
   }

   public SwitchButton(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.mReady = false;
      this.mCatch = false;
      this.init(var2);
   }

   public SwitchButton(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mReady = false;
      this.mCatch = false;
      this.init(var2);
   }

   private void catchView() {
      ViewParent var1 = this.getParent();
      if (var1 != null) {
         var1.requestDisallowInterceptTouchEvent(true);
      }

      this.mCatch = true;
   }

   private int ceil(double var1) {
      return (int)Math.ceil(var1);
   }

   private ColorStateList getColorStateListCompat(Context var1, int var2) {
      return VERSION.SDK_INT >= 23 ? var1.getColorStateList(var2) : var1.getResources().getColorStateList(var2);
   }

   private Drawable getDrawableCompat(Context var1, int var2) {
      return VERSION.SDK_INT >= 21 ? var1.getDrawable(var2) : var1.getResources().getDrawable(var2);
   }

   private float getProgress() {
      return this.mProgress;
   }

   private boolean getStatusBasedOnPos() {
      boolean var1;
      if (this.getProgress() > 0.5F) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static int getThemeAccentColorOrDefault(Context var0, int var1) {
      int var2;
      if (VERSION.SDK_INT >= 21) {
         var2 = 16843829;
      } else {
         var2 = var0.getResources().getIdentifier("colorAccent", "attr", var0.getPackageName());
      }

      TypedValue var3 = new TypedValue();
      if (var0.getTheme().resolveAttribute(var2, var3, true)) {
         var1 = var3.data;
      }

      return var1;
   }

   private void init(AttributeSet var1) {
      this.mTouchSlop = ViewConfiguration.get(this.getContext()).getScaledTouchSlop();
      this.mClickTimeout = ViewConfiguration.getPressedStateDuration() + ViewConfiguration.getTapTimeout();
      this.mPaint = new Paint(1);
      Paint var22 = new Paint(1);
      this.mRectPaint = var22;
      var22.setStyle(Style.STROKE);
      this.mRectPaint.setStrokeWidth(this.getResources().getDisplayMetrics().density);
      this.mTextPaint = this.getPaint();
      this.mThumbRectF = new RectF();
      this.mBackRectF = new RectF();
      this.mSafeRectF = new RectF();
      this.mThumbMargin = new RectF();
      this.mTextOnRectF = new RectF();
      this.mTextOffRectF = new RectF();
      ValueAnimator var39 = ValueAnimator.ofFloat(new float[]{0.0F, 0.0F}).setDuration(250L);
      this.mProgressAnimator = var39;
      var39.setInterpolator(new AccelerateDecelerateInterpolator());
      this.mProgressAnimator.addUpdateListener(new AnimatorUpdateListener(this) {
         final SwitchButton this$0;

         {
            this.this$0 = var1;
         }

         public void onAnimationUpdate(ValueAnimator var1) {
            this.this$0.setProgress((Float)var1.getAnimatedValue());
         }
      });
      this.mPresentThumbRectF = new RectF();
      float var2 = this.getResources().getDisplayMetrics().density;
      TypedArray var40;
      if (var1 == null) {
         var40 = null;
      } else {
         var40 = this.getContext().obtainStyledAttributes(var1, R.styleable.SwitchButton);
      }

      float var3;
      float var5;
      float var6;
      float var8;
      float var9;
      float var10;
      int var12;
      int var13;
      int var14;
      int var15;
      int var16;
      boolean var17;
      ColorStateList var23;
      ColorStateList var24;
      String var25;
      Drawable var26;
      String var27;
      float var34;
      float var35;
      Drawable var41;
      if (var40 != null) {
         var26 = var40.getDrawable(R.styleable.SwitchButton_kswThumbDrawable);
         var24 = var40.getColorStateList(R.styleable.SwitchButton_kswThumbColor);
         var2 = var40.getDimension(R.styleable.SwitchButton_kswThumbMargin, var2 * 2.0F);
         var6 = var40.getDimension(R.styleable.SwitchButton_kswThumbMarginLeft, var2);
         var35 = var40.getDimension(R.styleable.SwitchButton_kswThumbMarginRight, var2);
         var9 = var40.getDimension(R.styleable.SwitchButton_kswThumbMarginTop, var2);
         var3 = var40.getDimension(R.styleable.SwitchButton_kswThumbMarginBottom, var2);
         var10 = var40.getDimension(R.styleable.SwitchButton_kswThumbWidth, 0.0F);
         var34 = var40.getDimension(R.styleable.SwitchButton_kswThumbHeight, 0.0F);
         var5 = var40.getDimension(R.styleable.SwitchButton_kswThumbRadius, -1.0F);
         float var11 = var40.getDimension(R.styleable.SwitchButton_kswBackRadius, -1.0F);
         Drawable var28 = var40.getDrawable(R.styleable.SwitchButton_kswBackDrawable);
         var23 = var40.getColorStateList(R.styleable.SwitchButton_kswBackColor);
         var2 = var40.getFloat(R.styleable.SwitchButton_kswThumbRangeRatio, 1.8F);
         var12 = var40.getInteger(R.styleable.SwitchButton_kswAnimationDuration, 250);
         var17 = var40.getBoolean(R.styleable.SwitchButton_kswFadeBack, true);
         var13 = var40.getColor(R.styleable.SwitchButton_kswTintColor, 0);
         var25 = var40.getString(R.styleable.SwitchButton_kswTextOn);
         var27 = var40.getString(R.styleable.SwitchButton_kswTextOff);
         var15 = var40.getDimensionPixelSize(R.styleable.SwitchButton_kswTextThumbInset, 0);
         var16 = var40.getDimensionPixelSize(R.styleable.SwitchButton_kswTextExtra, 0);
         var14 = var40.getDimensionPixelSize(R.styleable.SwitchButton_kswTextAdjust, 0);
         var40.recycle();
         var41 = var28;
         var8 = var35;
         var35 = var34;
         var34 = var11;
      } else {
         var27 = null;
         var8 = 0.0F;
         var24 = null;
         var25 = null;
         var15 = 0;
         var16 = 0;
         var14 = 0;
         var13 = 0;
         var41 = null;
         var10 = 0.0F;
         var9 = 0.0F;
         var26 = null;
         var23 = null;
         var35 = 0.0F;
         var17 = true;
         var34 = -1.0F;
         var5 = -1.0F;
         var2 = 1.8F;
         var3 = 0.0F;
         var6 = 0.0F;
         var12 = 250;
      }

      TypedArray var29;
      if (var1 == null) {
         var29 = null;
      } else {
         var29 = this.getContext().obtainStyledAttributes(var1, new int[]{16842970, 16842981});
      }

      if (var29 != null) {
         boolean var19 = var29.getBoolean(0, true);
         boolean var18 = var29.getBoolean(1, var19);
         this.setFocusable(var19);
         this.setClickable(var18);
         var29.recycle();
      } else {
         this.setFocusable(true);
         this.setClickable(true);
      }

      this.mTextOn = var25;
      this.mTextOff = var27;
      this.mTextThumbInset = var15;
      this.mTextExtra = var16;
      this.mTextAdjust = var14;
      this.mThumbDrawable = var26;
      this.mThumbColor = var24;
      boolean var37;
      if (var26 != null) {
         var37 = true;
      } else {
         var37 = false;
      }

      this.mIsThumbUseDrawable = var37;
      this.mTintColor = var13;
      if (var13 == 0) {
         this.mTintColor = getThemeAccentColorOrDefault(this.getContext(), 3309506);
      }

      if (!this.mIsThumbUseDrawable && this.mThumbColor == null) {
         ColorStateList var30 = ColorUtils.generateThumbColorWithTintColor(this.mTintColor);
         this.mThumbColor = var30;
         this.mCurrThumbColor = var30.getDefaultColor();
      }

      this.mThumbWidth = this.ceil((double)var10);
      this.mThumbHeight = this.ceil((double)var35);
      this.mBackDrawable = var41;
      this.mBackColor = var23;
      if (var41 != null) {
         var37 = true;
      } else {
         var37 = false;
      }

      this.mIsBackUseDrawable = var37;
      if (!var37 && var23 == null) {
         ColorStateList var31 = ColorUtils.generateBackColorWithTintColor(this.mTintColor);
         this.mBackColor = var31;
         var13 = var31.getDefaultColor();
         this.mCurrBackColor = var13;
         this.mNextBackColor = this.mBackColor.getColorForState(CHECKED_PRESSED_STATE, var13);
      }

      this.mThumbMargin.set(var6, var9, var8, var3);
      if (this.mThumbMargin.width() >= 0.0F) {
         var2 = Math.max(var2, 1.0F);
      }

      this.mThumbRangeRatio = var2;
      this.mThumbRadius = var5;
      this.mBackRadius = var34;
      long var20 = (long)var12;
      this.mAnimationDuration = var20;
      this.mFadeBack = var17;
      this.mProgressAnimator.setDuration(var20);
      if (this.isChecked()) {
         this.setProgress(1.0F);
      }
   }

   private Layout makeLayout(CharSequence var1) {
      TextPaint var2 = this.mTextPaint;
      return new StaticLayout(var1, var2, (int)Math.ceil((double)Layout.getDesiredWidth(var1, var2)), Alignment.ALIGN_CENTER, 1.0F, 0.0F, false);
   }

   private int measureHeight(int var1) {
      int var2 = MeasureSpec.getSize(var1);
      var1 = MeasureSpec.getMode(var1);
      if (this.mThumbHeight == 0 && this.mIsThumbUseDrawable) {
         this.mThumbHeight = this.mThumbDrawable.getIntrinsicHeight();
      }

      if (var1 == 1073741824) {
         var1 = this.mThumbHeight;
         if (var1 != 0) {
            var1 = this.ceil((double)((float)var1 + this.mThumbMargin.top + this.mThumbMargin.bottom));
            this.mBackHeight = var1;
            var1 = this.ceil((double)Math.max((float)var1, this.mTextHeight));
            this.mBackHeight = var1;
            if ((float)(var1 + this.getPaddingTop() + this.getPaddingBottom())
                  - Math.min(0.0F, this.mThumbMargin.top)
                  - Math.min(0.0F, this.mThumbMargin.bottom)
               > (float)var2) {
               this.mThumbHeight = 0;
            }
         }

         if (this.mThumbHeight == 0) {
            var1 = this.ceil(
               (double)(
                  (float)(var2 - this.getPaddingTop() - this.getPaddingBottom())
                     + Math.min(0.0F, this.mThumbMargin.top)
                     + Math.min(0.0F, this.mThumbMargin.bottom)
               )
            );
            this.mBackHeight = var1;
            if (var1 < 0) {
               this.mBackHeight = 0;
               this.mThumbHeight = 0;
               return var2;
            }

            this.mThumbHeight = this.ceil((double)((float)var1 - this.mThumbMargin.top - this.mThumbMargin.bottom));
         }

         var1 = var2;
         if (this.mThumbHeight < 0) {
            this.mBackHeight = 0;
            this.mThumbHeight = 0;
            return var2;
         }
      } else {
         if (this.mThumbHeight == 0) {
            this.mThumbHeight = this.ceil((double)(this.getResources().getDisplayMetrics().density * 20.0F));
         }

         var1 = this.ceil((double)((float)this.mThumbHeight + this.mThumbMargin.top + this.mThumbMargin.bottom));
         this.mBackHeight = var1;
         if (var1 < 0) {
            this.mBackHeight = 0;
            this.mThumbHeight = 0;
            return var2;
         }

         var1 = this.ceil((double)(this.mTextHeight - (float)var1));
         if (var1 > 0) {
            this.mBackHeight += var1;
            this.mThumbHeight += var1;
         }

         var1 = Math.max(this.mThumbHeight, this.mBackHeight);
         var1 = Math.max(Math.max(var1, this.getPaddingTop() + var1 + this.getPaddingBottom()), this.getSuggestedMinimumHeight());
      }

      return var1;
   }

   private int measureWidth(int var1) {
      int var3 = MeasureSpec.getSize(var1);
      var1 = MeasureSpec.getMode(var1);
      if (this.mThumbWidth == 0 && this.mIsThumbUseDrawable) {
         this.mThumbWidth = this.mThumbDrawable.getIntrinsicWidth();
      }

      int var4 = this.ceil((double)this.mTextWidth);
      if (this.mThumbRangeRatio == 0.0F) {
         this.mThumbRangeRatio = 1.8F;
      }

      if (var1 == 1073741824) {
         int var5 = this.getPaddingLeft();
         var1 = this.getPaddingRight();
         int var6 = this.mThumbWidth;
         if (var6 != 0) {
            int var7 = this.ceil((double)((float)var6 * this.mThumbRangeRatio));
            var6 = this.mTextExtra + var4 - (var7 - this.mThumbWidth + this.ceil((double)Math.max(this.mThumbMargin.left, this.mThumbMargin.right)));
            float var2 = (float)var7;
            var7 = this.ceil((double)(this.mThumbMargin.left + var2 + this.mThumbMargin.right + (float)Math.max(var6, 0)));
            this.mBackWidth = var7;
            if (var7 < 0) {
               this.mThumbWidth = 0;
            }

            if (var2 + Math.max(this.mThumbMargin.left, 0.0F) + Math.max(this.mThumbMargin.right, 0.0F) + (float)Math.max(var6, 0)
               > (float)(var3 - var5 - var1)) {
               this.mThumbWidth = 0;
            }
         }

         var1 = var3;
         if (this.mThumbWidth == 0) {
            var1 = this.ceil(
               (double)(
                  (float)(var3 - this.getPaddingLeft() - this.getPaddingRight())
                     - Math.max(this.mThumbMargin.left, 0.0F)
                     - Math.max(this.mThumbMargin.right, 0.0F)
               )
            );
            if (var1 < 0) {
               this.mThumbWidth = 0;
               this.mBackWidth = 0;
               return var3;
            }

            float var16 = (float)var1;
            this.mThumbWidth = this.ceil((double)(var16 / this.mThumbRangeRatio));
            var5 = this.ceil((double)(var16 + this.mThumbMargin.left + this.mThumbMargin.right));
            this.mBackWidth = var5;
            if (var5 < 0) {
               this.mThumbWidth = 0;
               this.mBackWidth = 0;
               return var3;
            }

            var1 = var4 + this.mTextExtra - (var1 - this.mThumbWidth + this.ceil((double)Math.max(this.mThumbMargin.left, this.mThumbMargin.right)));
            if (var1 > 0) {
               this.mThumbWidth -= var1;
            }

            var1 = var3;
            if (this.mThumbWidth < 0) {
               this.mThumbWidth = 0;
               this.mBackWidth = 0;
               return var3;
            }
         }
      } else {
         if (this.mThumbWidth == 0) {
            this.mThumbWidth = this.ceil((double)(this.getResources().getDisplayMetrics().density * 20.0F));
         }

         if (this.mThumbRangeRatio == 0.0F) {
            this.mThumbRangeRatio = 1.8F;
         }

         var1 = this.ceil((double)((float)this.mThumbWidth * this.mThumbRangeRatio));
         var4 = this.ceil(
            (double)(
               (float)(var4 + this.mTextExtra)
                  - ((float)(var1 - this.mThumbWidth) + Math.max(this.mThumbMargin.left, this.mThumbMargin.right) + (float)this.mTextThumbInset)
            )
         );
         float var17 = (float)var1;
         var1 = this.ceil((double)(this.mThumbMargin.left + var17 + this.mThumbMargin.right + (float)Math.max(0, var4)));
         this.mBackWidth = var1;
         if (var1 < 0) {
            this.mThumbWidth = 0;
            this.mBackWidth = 0;
            return var3;
         }

         var1 = this.ceil((double)(var17 + Math.max(0.0F, this.mThumbMargin.left) + Math.max(0.0F, this.mThumbMargin.right) + (float)Math.max(0, var4)));
         var1 = Math.max(var1, this.getPaddingLeft() + var1 + this.getPaddingRight());
      }

      return var1;
   }

   private void setDrawableState(Drawable var1) {
      if (var1 != null) {
         var1.setState(this.getDrawableState());
         this.invalidate();
      }
   }

   private void setProgress(float var1) {
      float var2;
      if (var1 > 1.0F) {
         var2 = 1.0F;
      } else {
         var2 = var1;
         if (var1 < 0.0F) {
            var2 = 0.0F;
         }
      }

      this.mProgress = var2;
      this.invalidate();
   }

   private void setup() {
      int var5 = this.mThumbWidth;
      if (var5 != 0) {
         int var4 = this.mThumbHeight;
         if (var4 != 0 && this.mBackWidth != 0 && this.mBackHeight != 0) {
            if (this.mThumbRadius == -1.0F) {
               this.mThumbRadius = (float)Math.min(var5, var4) / 2.0F;
            }

            if (this.mBackRadius == -1.0F) {
               this.mBackRadius = (float)Math.min(this.mBackWidth, this.mBackHeight) / 2.0F;
            }

            var4 = this.getMeasuredWidth() - this.getPaddingLeft() - this.getPaddingRight();
            int var7 = this.getMeasuredHeight() - this.getPaddingTop() - this.getPaddingBottom();
            var5 = this.ceil((double)((float)this.mBackWidth - Math.min(0.0F, this.mThumbMargin.left) - Math.min(0.0F, this.mThumbMargin.right)));
            int var6 = this.ceil((double)((float)this.mBackHeight - Math.min(0.0F, this.mThumbMargin.top) - Math.min(0.0F, this.mThumbMargin.bottom)));
            float var1;
            if (var7 <= var6) {
               var1 = (float)this.getPaddingTop() + Math.max(0.0F, this.mThumbMargin.top);
            } else {
               var1 = (float)this.getPaddingTop();
               float var2 = Math.max(0.0F, this.mThumbMargin.top);
               var1 = (float)(var7 - var6 + 1) / 2.0F + var1 + var2;
            }

            float var13;
            if (var4 <= this.mBackWidth) {
               var13 = (float)this.getPaddingLeft() + Math.max(0.0F, this.mThumbMargin.left);
            } else {
               float var3 = (float)this.getPaddingLeft();
               var13 = Math.max(0.0F, this.mThumbMargin.left);
               var13 = (float)(var4 - var5 + 1) / 2.0F + var3 + var13;
            }

            this.mThumbRectF.set(var13, var1, (float)this.mThumbWidth + var13, (float)this.mThumbHeight + var1);
            var1 = this.mThumbRectF.left - this.mThumbMargin.left;
            this.mBackRectF
               .set(
                  var1,
                  this.mThumbRectF.top - this.mThumbMargin.top,
                  (float)this.mBackWidth + var1,
                  this.mThumbRectF.top - this.mThumbMargin.top + (float)this.mBackHeight
               );
            this.mSafeRectF.set(this.mThumbRectF.left, 0.0F, this.mBackRectF.right - this.mThumbMargin.right - this.mThumbRectF.width(), 0.0F);
            this.mBackRadius = Math.min(Math.min(this.mBackRectF.width(), this.mBackRectF.height()) / 2.0F, this.mBackRadius);
            Drawable var8 = this.mBackDrawable;
            if (var8 != null) {
               var8.setBounds(
                  (int)this.mBackRectF.left, (int)this.mBackRectF.top, this.ceil((double)this.mBackRectF.right), this.ceil((double)this.mBackRectF.bottom)
               );
            }

            if (this.mOnLayout != null) {
               var13 = this.mBackRectF.left
                  + (
                        this.mBackRectF.width()
                           + (float)this.mTextThumbInset
                           - (float)this.mThumbWidth
                           - this.mThumbMargin.right
                           - (float)this.mOnLayout.getWidth()
                     )
                     / 2.0F
                  - (float)this.mTextAdjust;
               var1 = this.mBackRectF.top + (this.mBackRectF.height() - (float)this.mOnLayout.getHeight()) / 2.0F;
               this.mTextOnRectF.set(var13, var1, (float)this.mOnLayout.getWidth() + var13, (float)this.mOnLayout.getHeight() + var1);
            }

            if (this.mOffLayout != null) {
               var13 = this.mBackRectF.right
                  - (
                        this.mBackRectF.width()
                           + (float)this.mTextThumbInset
                           - (float)this.mThumbWidth
                           - this.mThumbMargin.left
                           - (float)this.mOffLayout.getWidth()
                     )
                     / 2.0F
                  - (float)this.mOffLayout.getWidth()
                  + (float)this.mTextAdjust;
               var1 = this.mBackRectF.top + (this.mBackRectF.height() - (float)this.mOffLayout.getHeight()) / 2.0F;
               this.mTextOffRectF.set(var13, var1, (float)this.mOffLayout.getWidth() + var13, (float)this.mOffLayout.getHeight() + var1);
            }

            this.mReady = true;
         }
      }
   }

   protected void animateToState(boolean var1) {
      ValueAnimator var2 = this.mProgressAnimator;
      if (var2 != null) {
         if (var2.isRunning()) {
            this.mProgressAnimator.cancel();
         }

         this.mProgressAnimator.setDuration(this.mAnimationDuration);
         if (var1) {
            this.mProgressAnimator.setFloatValues(new float[]{this.mProgress, 1.0F});
         } else {
            this.mProgressAnimator.setFloatValues(new float[]{this.mProgress, 0.0F});
         }

         this.mProgressAnimator.start();
      }
   }

   protected void drawableStateChanged() {
      label41: {
         super.drawableStateChanged();
         if (!this.mIsThumbUseDrawable) {
            ColorStateList var2 = this.mThumbColor;
            if (var2 != null) {
               this.mCurrThumbColor = var2.getColorForState(this.getDrawableState(), this.mCurrThumbColor);
               break label41;
            }
         }

         this.setDrawableState(this.mThumbDrawable);
      }

      int[] var5;
      if (this.isChecked()) {
         var5 = UNCHECKED_PRESSED_STATE;
      } else {
         var5 = CHECKED_PRESSED_STATE;
      }

      ColorStateList var3 = this.getTextColors();
      if (var3 != null) {
         int var1 = var3.getDefaultColor();
         this.mOnTextColor = var3.getColorForState(CHECKED_PRESSED_STATE, var1);
         this.mOffTextColor = var3.getColorForState(UNCHECKED_PRESSED_STATE, var1);
      }

      if (!this.mIsBackUseDrawable) {
         var3 = this.mBackColor;
         if (var3 != null) {
            int var4 = var3.getColorForState(this.getDrawableState(), this.mCurrBackColor);
            this.mCurrBackColor = var4;
            this.mNextBackColor = this.mBackColor.getColorForState(var5, var4);
            return;
         }
      }

      Drawable var8 = this.mBackDrawable;
      if (var8 instanceof StateListDrawable && this.mFadeBack) {
         var8.setState(var5);
         this.mNextBackDrawable = this.mBackDrawable.getCurrent().mutate();
      } else {
         this.mNextBackDrawable = null;
      }

      this.setDrawableState(this.mBackDrawable);
      Drawable var6 = this.mBackDrawable;
      if (var6 != null) {
         this.mCurrentBackDrawable = var6.getCurrent().mutate();
      }
   }

   public long getAnimationDuration() {
      return this.mAnimationDuration;
   }

   public ColorStateList getBackColor() {
      return this.mBackColor;
   }

   public Drawable getBackDrawable() {
      return this.mBackDrawable;
   }

   public float getBackRadius() {
      return this.mBackRadius;
   }

   public PointF getBackSizeF() {
      return new PointF(this.mBackRectF.width(), this.mBackRectF.height());
   }

   public CharSequence getTextOff() {
      return this.mTextOff;
   }

   public CharSequence getTextOn() {
      return this.mTextOn;
   }

   public ColorStateList getThumbColor() {
      return this.mThumbColor;
   }

   public Drawable getThumbDrawable() {
      return this.mThumbDrawable;
   }

   public float getThumbHeight() {
      return (float)this.mThumbHeight;
   }

   public RectF getThumbMargin() {
      return this.mThumbMargin;
   }

   public float getThumbRadius() {
      return this.mThumbRadius;
   }

   public float getThumbRangeRatio() {
      return this.mThumbRangeRatio;
   }

   public float getThumbWidth() {
      return (float)this.mThumbWidth;
   }

   public int getTintColor() {
      return this.mTintColor;
   }

   public boolean isDrawDebugRect() {
      return this.mDrawDebugRect;
   }

   public boolean isFadeBack() {
      return this.mFadeBack;
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      if (!this.mReady) {
         this.setup();
      }

      if (this.mReady) {
         if (this.mIsBackUseDrawable) {
            if (this.mFadeBack && this.mCurrentBackDrawable != null && this.mNextBackDrawable != null) {
               Drawable var10;
               if (this.isChecked()) {
                  var10 = this.mCurrentBackDrawable;
               } else {
                  var10 = this.mNextBackDrawable;
               }

               Drawable var11;
               if (this.isChecked()) {
                  var11 = this.mNextBackDrawable;
               } else {
                  var11 = this.mCurrentBackDrawable;
               }

               int var6 = (int)(this.getProgress() * 255.0F);
               var10.setAlpha(var6);
               var10.draw(var1);
               var11.setAlpha(255 - var6);
               var11.draw(var1);
            } else {
               this.mBackDrawable.setAlpha(255);
               this.mBackDrawable.draw(var1);
            }
         } else if (this.mFadeBack) {
            int var18;
            if (this.isChecked()) {
               var18 = this.mCurrBackColor;
            } else {
               var18 = this.mNextBackColor;
            }

            int var7;
            if (this.isChecked()) {
               var7 = this.mNextBackColor;
            } else {
               var7 = this.mCurrBackColor;
            }

            int var9 = (int)(this.getProgress() * 255.0F);
            int var8 = Color.alpha(var18) * var9 / 255;
            this.mPaint.setARGB(var8, Color.red(var18), Color.green(var18), Color.blue(var18));
            RectF var23 = this.mBackRectF;
            float var4 = this.mBackRadius;
            var1.drawRoundRect(var23, var4, var4, this.mPaint);
            var18 = Color.alpha(var7) * (255 - var9) / 255;
            this.mPaint.setARGB(var18, Color.red(var7), Color.green(var7), Color.blue(var7));
            var23 = this.mBackRectF;
            var4 = this.mBackRadius;
            var1.drawRoundRect(var23, var4, var4, this.mPaint);
            this.mPaint.setAlpha(255);
         } else {
            this.mPaint.setColor(this.mCurrBackColor);
            RectF var25 = this.mBackRectF;
            float var13 = this.mBackRadius;
            var1.drawRoundRect(var25, var13, var13, this.mPaint);
         }

         Layout var26;
         if ((double)this.getProgress() > 0.5) {
            var26 = this.mOnLayout;
         } else {
            var26 = this.mOffLayout;
         }

         RectF var29;
         if ((double)this.getProgress() > 0.5) {
            var29 = this.mTextOnRectF;
         } else {
            var29 = this.mTextOffRectF;
         }

         if (var26 != null && var29 != null) {
            float var16;
            label81: {
               double var2 = (double)this.getProgress();
               var16 = this.getProgress();
               float var5;
               if (var2 >= 0.75) {
                  var5 = var16 * 4.0F;
                  var16 = 3.0F;
               } else {
                  if (!((double)var16 < 0.25)) {
                     var16 = 0.0F;
                     break label81;
                  }

                  var5 = 1.0F;
                  var16 = this.getProgress() * 4.0F;
               }

               var16 = var5 - var16;
            }

            int var21 = (int)(var16 * 255.0F);
            int var20;
            if ((double)this.getProgress() > 0.5) {
               var20 = this.mOnTextColor;
            } else {
               var20 = this.mOffTextColor;
            }

            var21 = Color.alpha(var20) * var21 / 255;
            var26.getPaint().setARGB(var21, Color.red(var20), Color.green(var20), Color.blue(var20));
            var1.save();
            var1.translate(var29.left, var29.top);
            var26.draw(var1);
            var1.restore();
         }

         this.mPresentThumbRectF.set(this.mThumbRectF);
         this.mPresentThumbRectF.offset(this.mProgress * this.mSafeRectF.width(), 0.0F);
         if (this.mIsThumbUseDrawable) {
            this.mThumbDrawable
               .setBounds(
                  (int)this.mPresentThumbRectF.left,
                  (int)this.mPresentThumbRectF.top,
                  this.ceil((double)this.mPresentThumbRectF.right),
                  this.ceil((double)this.mPresentThumbRectF.bottom)
               );
            this.mThumbDrawable.draw(var1);
         } else {
            this.mPaint.setColor(this.mCurrThumbColor);
            RectF var27 = this.mPresentThumbRectF;
            float var17 = this.mThumbRadius;
            var1.drawRoundRect(var27, var17, var17, this.mPaint);
         }

         if (this.mDrawDebugRect) {
            this.mRectPaint.setColor(Color.parseColor("#AA0000"));
            var1.drawRect(this.mBackRectF, this.mRectPaint);
            this.mRectPaint.setColor(Color.parseColor("#0000FF"));
            var1.drawRect(this.mPresentThumbRectF, this.mRectPaint);
            this.mRectPaint.setColor(Color.parseColor("#000000"));
            var1.drawLine(this.mSafeRectF.left, this.mThumbRectF.top, this.mSafeRectF.right, this.mThumbRectF.top, this.mRectPaint);
            this.mRectPaint.setColor(Color.parseColor("#00CC00"));
            RectF var28;
            if ((double)this.getProgress() > 0.5) {
               var28 = this.mTextOnRectF;
            } else {
               var28 = this.mTextOffRectF;
            }

            var1.drawRect(var28, this.mRectPaint);
         }
      }
   }

   protected void onMeasure(int var1, int var2) {
      if (this.mOnLayout == null && !TextUtils.isEmpty(this.mTextOn)) {
         this.mOnLayout = this.makeLayout(this.mTextOn);
      }

      if (this.mOffLayout == null && !TextUtils.isEmpty(this.mTextOff)) {
         this.mOffLayout = this.makeLayout(this.mTextOff);
      }

      Layout var5 = this.mOnLayout;
      float var3;
      if (var5 != null) {
         var3 = (float)var5.getWidth();
      } else {
         var3 = 0.0F;
      }

      var5 = this.mOffLayout;
      float var4;
      if (var5 != null) {
         var4 = (float)var5.getWidth();
      } else {
         var4 = 0.0F;
      }

      if (var3 == 0.0F && var4 == 0.0F) {
         this.mTextWidth = 0.0F;
      } else {
         this.mTextWidth = Math.max(var3, var4);
      }

      var5 = this.mOnLayout;
      if (var5 != null) {
         var3 = (float)var5.getHeight();
      } else {
         var3 = 0.0F;
      }

      var5 = this.mOffLayout;
      if (var5 != null) {
         var4 = (float)var5.getHeight();
      } else {
         var4 = 0.0F;
      }

      if (var3 == 0.0F && var4 == 0.0F) {
         this.mTextHeight = 0.0F;
      } else {
         this.mTextHeight = Math.max(var3, var4);
      }

      this.setMeasuredDimension(this.measureWidth(var1), this.measureHeight(var2));
   }

   public void onRestoreInstanceState(Parcelable var1) {
      SwitchButton.SavedState var2 = (SwitchButton.SavedState)var1;
      this.setText(var2.onText, var2.offText);
      this.mRestoring = true;
      super.onRestoreInstanceState(var2.getSuperState());
      this.mRestoring = false;
   }

   public Parcelable onSaveInstanceState() {
      SwitchButton.SavedState var1 = new SwitchButton.SavedState(super.onSaveInstanceState());
      var1.onText = this.mTextOn;
      var1.offText = this.mTextOff;
      return var1;
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      if (var1 != var3 || var2 != var4) {
         this.setup();
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      if (this.isEnabled() && this.isClickable() && this.isFocusable() && this.mReady) {
         int var5 = var1.getAction();
         float var3 = var1.getX() - this.mStartX;
         float var2 = var1.getY() - this.mStartY;
         if (var5 != 0) {
            if (var5 != 1) {
               if (var5 == 2) {
                  float var7 = var1.getX();
                  this.setProgress(this.getProgress() + (var7 - this.mLastX) / this.mSafeRectF.width());
                  this.mLastX = var7;
                  if (!this.mCatch && (Math.abs(var3) > (float)this.mTouchSlop / 2.0F || Math.abs(var2) > (float)this.mTouchSlop / 2.0F)) {
                     if (var2 != 0.0F && !(Math.abs(var3) > Math.abs(var2))) {
                        if (Math.abs(var2) > Math.abs(var3)) {
                           return false;
                        }
                     } else {
                        this.catchView();
                     }

                     return true;
                  }

                  return true;
               }

               if (var5 != 3) {
                  return true;
               }
            }

            this.mCatch = false;
            float var4 = (float)(var1.getEventTime() - var1.getDownTime());
            if (Math.abs(var3) < (float)this.mTouchSlop && Math.abs(var2) < (float)this.mTouchSlop && var4 < (float)this.mClickTimeout) {
               this.performClick();
            } else {
               boolean var6 = this.getStatusBasedOnPos();
               if (var6 != this.isChecked()) {
                  this.playSoundEffect(0);
                  this.setChecked(var6);
               } else {
                  this.animateToState(var6);
               }
            }

            if (this.isPressed()) {
               if (this.mUnsetPressedState == null) {
                  this.mUnsetPressedState = new SwitchButton.UnsetPressedState(this);
               }

               if (!this.post(this.mUnsetPressedState)) {
                  this.mUnsetPressedState.run();
               }
            }
         } else {
            this.mStartX = var1.getX();
            this.mStartY = var1.getY();
            this.mLastX = this.mStartX;
            this.setPressed(true);
         }

         return true;
      } else {
         return false;
      }
   }

   public boolean performClick() {
      return super.performClick();
   }

   public void setAnimationDuration(long var1) {
      this.mAnimationDuration = var1;
   }

   public void setBackColor(ColorStateList var1) {
      this.mBackColor = var1;
      if (var1 != null) {
         this.setBackDrawable(null);
      }

      this.invalidate();
   }

   public void setBackColorRes(int var1) {
      this.setBackColor(this.getColorStateListCompat(this.getContext(), var1));
   }

   public void setBackDrawable(Drawable var1) {
      this.mBackDrawable = var1;
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mIsBackUseDrawable = var2;
      this.refreshDrawableState();
      this.mReady = false;
      this.requestLayout();
      this.invalidate();
   }

   public void setBackDrawableRes(int var1) {
      this.setBackDrawable(this.getDrawableCompat(this.getContext(), var1));
   }

   public void setBackRadius(float var1) {
      this.mBackRadius = var1;
      if (!this.mIsBackUseDrawable) {
         this.invalidate();
      }
   }

   public void setChecked(boolean var1) {
      if (this.isChecked() != var1) {
         this.animateToState(var1);
      }

      if (this.mRestoring) {
         this.setCheckedImmediatelyNoEvent(var1);
      } else {
         super.setChecked(var1);
      }
   }

   public void setCheckedImmediately(boolean var1) {
      super.setChecked(var1);
      ValueAnimator var3 = this.mProgressAnimator;
      if (var3 != null && var3.isRunning()) {
         this.mProgressAnimator.cancel();
      }

      float var2;
      if (var1) {
         var2 = 1.0F;
      } else {
         var2 = 0.0F;
      }

      this.setProgress(var2);
      this.invalidate();
   }

   public void setCheckedImmediatelyNoEvent(boolean var1) {
      if (this.mChildOnCheckedChangeListener == null) {
         this.setCheckedImmediately(var1);
      } else {
         super.setOnCheckedChangeListener(null);
         this.setCheckedImmediately(var1);
         super.setOnCheckedChangeListener(this.mChildOnCheckedChangeListener);
      }
   }

   public void setCheckedNoEvent(boolean var1) {
      if (this.mChildOnCheckedChangeListener == null) {
         this.setChecked(var1);
      } else {
         super.setOnCheckedChangeListener(null);
         this.setChecked(var1);
         super.setOnCheckedChangeListener(this.mChildOnCheckedChangeListener);
      }
   }

   public void setDrawDebugRect(boolean var1) {
      this.mDrawDebugRect = var1;
      this.invalidate();
   }

   public void setFadeBack(boolean var1) {
      this.mFadeBack = var1;
   }

   public void setOnCheckedChangeListener(OnCheckedChangeListener var1) {
      super.setOnCheckedChangeListener(var1);
      this.mChildOnCheckedChangeListener = var1;
   }

   public void setText(CharSequence var1, CharSequence var2) {
      this.mTextOn = var1;
      this.mTextOff = var2;
      this.mOnLayout = null;
      this.mOffLayout = null;
      this.mReady = false;
      this.requestLayout();
      this.invalidate();
   }

   public void setTextAdjust(int var1) {
      this.mTextAdjust = var1;
      this.mReady = false;
      this.requestLayout();
      this.invalidate();
   }

   public void setTextExtra(int var1) {
      this.mTextExtra = var1;
      this.mReady = false;
      this.requestLayout();
      this.invalidate();
   }

   public void setTextThumbInset(int var1) {
      this.mTextThumbInset = var1;
      this.mReady = false;
      this.requestLayout();
      this.invalidate();
   }

   public void setThumbColor(ColorStateList var1) {
      this.mThumbColor = var1;
      if (var1 != null) {
         this.setThumbDrawable(null);
      }

      this.invalidate();
   }

   public void setThumbColorRes(int var1) {
      this.setThumbColor(this.getColorStateListCompat(this.getContext(), var1));
   }

   public void setThumbDrawable(Drawable var1) {
      this.mThumbDrawable = var1;
      boolean var2;
      if (var1 != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.mIsThumbUseDrawable = var2;
      this.refreshDrawableState();
      this.mReady = false;
      this.requestLayout();
      this.invalidate();
   }

   public void setThumbDrawableRes(int var1) {
      this.setThumbDrawable(this.getDrawableCompat(this.getContext(), var1));
   }

   public void setThumbMargin(float var1, float var2, float var3, float var4) {
      this.mThumbMargin.set(var1, var2, var3, var4);
      this.mReady = false;
      this.requestLayout();
   }

   public void setThumbMargin(RectF var1) {
      if (var1 == null) {
         this.setThumbMargin(0.0F, 0.0F, 0.0F, 0.0F);
      } else {
         this.setThumbMargin(var1.left, var1.top, var1.right, var1.bottom);
      }
   }

   public void setThumbRadius(float var1) {
      this.mThumbRadius = var1;
      if (!this.mIsThumbUseDrawable) {
         this.invalidate();
      }
   }

   public void setThumbRangeRatio(float var1) {
      this.mThumbRangeRatio = var1;
      this.mReady = false;
      this.requestLayout();
   }

   public void setThumbSize(int var1, int var2) {
      this.mThumbWidth = var1;
      this.mThumbHeight = var2;
      this.mReady = false;
      this.requestLayout();
   }

   public void setTintColor(int var1) {
      this.mTintColor = var1;
      this.mThumbColor = ColorUtils.generateThumbColorWithTintColor(var1);
      this.mBackColor = ColorUtils.generateBackColorWithTintColor(this.mTintColor);
      this.mIsBackUseDrawable = false;
      this.mIsThumbUseDrawable = false;
      this.refreshDrawableState();
      this.invalidate();
   }

   public void toggleImmediately() {
      this.setCheckedImmediately(this.isChecked() ^ true);
   }

   public void toggleImmediatelyNoEvent() {
      if (this.mChildOnCheckedChangeListener == null) {
         this.toggleImmediately();
      } else {
         super.setOnCheckedChangeListener(null);
         this.toggleImmediately();
         super.setOnCheckedChangeListener(this.mChildOnCheckedChangeListener);
      }
   }

   public void toggleNoEvent() {
      if (this.mChildOnCheckedChangeListener == null) {
         this.toggle();
      } else {
         super.setOnCheckedChangeListener(null);
         this.toggle();
         super.setOnCheckedChangeListener(this.mChildOnCheckedChangeListener);
      }
   }

   static class SavedState extends BaseSavedState {
      public static final Creator<SwitchButton.SavedState> CREATOR = new Creator<SwitchButton.SavedState>() {
         public SwitchButton.SavedState createFromParcel(Parcel var1) {
            return new SwitchButton.SavedState(var1);
         }

         public SwitchButton.SavedState[] newArray(int var1) {
            return new SwitchButton.SavedState[var1];
         }
      };
      CharSequence offText;
      CharSequence onText;

      private SavedState(Parcel var1) {
         super(var1);
         this.onText = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
         this.offText = (CharSequence)TextUtils.CHAR_SEQUENCE_CREATOR.createFromParcel(var1);
      }

      SavedState(Parcelable var1) {
         super(var1);
      }

      public void writeToParcel(Parcel var1, int var2) {
         super.writeToParcel(var1, var2);
         TextUtils.writeToParcel(this.onText, var1, var2);
         TextUtils.writeToParcel(this.offText, var1, var2);
      }
   }

   private final class UnsetPressedState implements Runnable {
      final SwitchButton this$0;

      private UnsetPressedState(SwitchButton var1) {
         this.this$0 = var1;
      }

      @Override
      public void run() {
         this.this$0.setPressed(false);
      }
   }
}
