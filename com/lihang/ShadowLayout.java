package com.lihang;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.DashPathEffect;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Bitmap.Config;
import android.graphics.Paint.Style;
import android.graphics.Path.Direction;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.ColorDrawable;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.RippleDrawable;
import android.graphics.drawable.ShapeDrawable;
import android.graphics.drawable.GradientDrawable.Orientation;
import android.graphics.drawable.shapes.RoundRectShape;
import android.os.Build.VERSION;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.MotionEvent;
import android.view.View;
import android.view.View.OnClickListener;
import android.view.View.OnLayoutChangeListener;
import android.widget.FrameLayout;
import android.widget.TextView;
import java.util.Objects;

public class ShadowLayout extends FrameLayout {
   private static final int MODE_DASHLINE = 4;
   private static final int MODE_PRESSED = 1;
   private static final int MODE_RIPPLE = 3;
   private static final int MODE_SELECTED = 2;
   private int angle;
   private int bottomPadding;
   private boolean bottomShow;
   private int centerColor;
   private int clickAbleFalseColor;
   private Drawable clickAbleFalseDrawable;
   private int current_stroke_color;
   private Path dashPath;
   private int endColor;
   private View firstView;
   GradientDrawable gradientDrawable;
   private boolean isClickable;
   private boolean isShowShadow;
   private boolean isSym;
   private Drawable layoutBackground;
   private Drawable layoutBackground_true;
   private int leftPadding;
   private boolean leftShow;
   private int mBackGroundColor;
   private int mBackGroundColor_true;
   private float mCornerRadius;
   private float mCornerRadius_leftBottom;
   private float mCornerRadius_leftTop;
   private float mCornerRadius_rightBottom;
   private float mCornerRadius_rightTop;
   private float mDx;
   private float mDy;
   private Paint mPaintDash;
   private int mShadowColor;
   private float mShadowLimit;
   private TextView mTextView;
   private int mTextViewResId;
   private OnClickListener onClickListener;
   private RectF rectf = new RectF();
   private int rightPadding;
   private boolean rightShow;
   private Paint shadowPaint;
   private int shapeModeType;
   private int startColor;
   private int stroke_color;
   private int stroke_color_true;
   private float stroke_dashGap;
   private float stroke_dashWidth;
   private float stroke_with;
   private String text;
   private int textColor;
   private int textColor_true;
   private String text_true;
   private int topPadding;
   private boolean topShow;

   public ShadowLayout(Context var1) {
      this(var1, null);
   }

   public ShadowLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public ShadowLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.isShowShadow = true;
      this.mBackGroundColor_true = -101;
      this.stroke_dashWidth = -1.0F;
      this.stroke_dashGap = -1.0F;
      this.clickAbleFalseColor = -101;
      this.mTextViewResId = -1;
      this.initView(var1, var2);
   }

   private void changeSwitchClickable() {
      if (this.shapeModeType == 1) {
         View var2 = this.firstView;
         if (var2 != null) {
            if (!this.isClickable) {
               if (this.clickAbleFalseColor != -101) {
                  if (this.layoutBackground != null) {
                     var2.getBackground().setAlpha(0);
                  }

                  GradientDrawable var5 = this.gradientDrawable;
                  int var1 = this.clickAbleFalseColor;
                  var5.setColors(new int[]{var1, var1});
                  this.postInvalidate();
               } else {
                  Drawable var6 = this.clickAbleFalseDrawable;
                  if (var6 != null) {
                     this.setmBackGround(var6, "changeSwitchClickable");
                     this.gradientDrawable.setColors(new int[]{Color.parseColor("#00000000"), Color.parseColor("#00000000")});
                     this.postInvalidate();
                  }
               }
            } else {
               Drawable var3 = this.layoutBackground;
               if (var3 != null) {
                  this.setmBackGround(var3, "changeSwitchClickable");
               } else if (var2.getBackground() != null) {
                  this.firstView.getBackground().setAlpha(0);
               }

               GradientDrawable var7 = this.gradientDrawable;
               int var4 = this.mBackGroundColor;
               var7.setColors(new int[]{var4, var4});
               this.postInvalidate();
            }
         }
      }
   }

   private static int convertToColorInt(String var0) throws IllegalArgumentException {
      String var1 = var0;
      if (!var0.startsWith("#")) {
         StringBuilder var2 = new StringBuilder();
         var2.append("#");
         var2.append(var0);
         var1 = var2.toString();
      }

      return Color.parseColor(var1);
   }

   private Bitmap createShadowBitmap(int var1, int var2, float var3, float var4, float var5, float var6, int var7, int var8) {
      float var10 = var5 / 4.0F;
      float var11 = var6 / 4.0F;
      int var13 = var1 / 4;
      var1 = var13;
      if (var13 == 0) {
         var1 = 1;
      }

      var13 = var2 / 4;
      var2 = var13;
      if (var13 == 0) {
         var2 = 1;
      }

      float var12 = var3 / 4.0F;
      var3 = var4 / 4.0F;
      Bitmap var15 = Bitmap.createBitmap(var1, var2, Config.ARGB_4444);
      Canvas var14 = new Canvas(var15);
      if (this.leftShow) {
         var4 = var3;
      } else {
         var4 = Math.max(Math.max(Math.max(var12, this.mCornerRadius_leftTop), Math.max(var12, this.mCornerRadius_leftBottom)), var3) / 2.0F;
      }

      if (this.topShow) {
         var5 = var3;
      } else {
         var5 = Math.max(Math.max(Math.max(var12, this.mCornerRadius_leftTop), Math.max(var12, this.mCornerRadius_rightTop)), var3) / 2.0F;
      }

      if (this.rightShow) {
         var6 = (float)var1 - var3;
      } else {
         var6 = Math.max(Math.max(Math.max(var12, this.mCornerRadius_rightTop), Math.max(var12, this.mCornerRadius_rightBottom)), var3);
         var6 = (float)var1 - var6 / 2.0F;
      }

      float var9;
      if (this.bottomShow) {
         var9 = (float)var2 - var3;
      } else {
         var9 = Math.max(Math.max(Math.max(var12, this.mCornerRadius_leftBottom), Math.max(var12, this.mCornerRadius_rightBottom)), var3);
         var9 = (float)var2 - var9 / 2.0F;
      }

      RectF var16 = new RectF(var4, var5, var6, var9);
      if (this.isSym) {
         if (var11 > 0.0F) {
            var16.top += var11;
            var16.bottom -= var11;
         } else if (var11 < 0.0F) {
            var16.top = var16.top + Math.abs(var11);
            var16.bottom = var16.bottom - Math.abs(var11);
         }

         if (var10 > 0.0F) {
            var16.left += var10;
            var16.right -= var10;
         } else if (var10 < 0.0F) {
            var16.left = var16.left + Math.abs(var10);
            var16.right = var16.right - Math.abs(var10);
         }
      } else {
         var16.top -= var11;
         var16.bottom -= var11;
         var16.right -= var10;
         var16.left -= var10;
      }

      this.shadowPaint.setColor(var8);
      if (!this.isInEditMode()) {
         this.shadowPaint.setShadowLayer(var3 / 2.0F, var10, var11, var7);
      }

      if (this.mCornerRadius_leftBottom == -1.0F
         && this.mCornerRadius_leftTop == -1.0F
         && this.mCornerRadius_rightTop == -1.0F
         && this.mCornerRadius_rightBottom == -1.0F) {
         var14.drawRoundRect(var16, var12, var12, this.shadowPaint);
      } else {
         this.rectf.left = (float)this.leftPadding;
         this.rectf.top = (float)this.topPadding;
         this.rectf.right = (float)(this.getWidth() - this.rightPadding);
         this.rectf.bottom = (float)(this.getHeight() - this.bottomPadding);
         this.shadowPaint.setAntiAlias(true);
         var3 = this.mCornerRadius_leftTop;
         if (var3 == -1.0F) {
            var1 = (int)this.mCornerRadius / 4;
         } else {
            var1 = (int)var3 / 4;
         }

         var3 = this.mCornerRadius_leftBottom;
         if (var3 == -1.0F) {
            var2 = (int)this.mCornerRadius / 4;
         } else {
            var2 = (int)var3 / 4;
         }

         var3 = this.mCornerRadius_rightTop;
         if (var3 == -1.0F) {
            var7 = (int)this.mCornerRadius / 4;
         } else {
            var7 = (int)var3 / 4;
         }

         var3 = this.mCornerRadius_rightBottom;
         if (var3 == -1.0F) {
            var8 = (int)this.mCornerRadius / 4;
         } else {
            var8 = (int)var3 / 4;
         }

         var5 = (float)var1;
         var6 = (float)var7;
         var4 = (float)var8;
         var3 = (float)var2;
         Path var17 = new Path();
         Direction var18 = Direction.CW;
         var17.addRoundRect(var16, new float[]{var5, var5, var6, var6, var4, var4, var3, var3}, var18);
         var14.drawPath(var17, this.shadowPaint);
      }

      return var15;
   }

   private int dip2px(float var1) {
      return (int)(var1 * this.getContext().getResources().getDisplayMetrics().density + 0.5F);
   }

   private float[] getCornerValue(int var1) {
      float var3 = this.mCornerRadius_leftTop;
      float var2 = var3;
      if (var3 == -1.0F) {
         var2 = this.mCornerRadius;
      }

      int var6 = (int)var2;
      var1 /= 2;
      int var7 = var6;
      if (var6 > var1) {
         var7 = var1;
      }

      var3 = this.mCornerRadius_rightTop;
      var2 = var3;
      if (var3 == -1.0F) {
         var2 = this.mCornerRadius;
      }

      var6 = (int)var2;
      int var8 = var6;
      if (var6 > var1) {
         var8 = var1;
      }

      var3 = this.mCornerRadius_rightBottom;
      var2 = var3;
      if (var3 == -1.0F) {
         var2 = this.mCornerRadius;
      }

      var6 = (int)var2;
      int var9 = var6;
      if (var6 > var1) {
         var9 = var1;
      }

      var2 = this.mCornerRadius_leftBottom;
      if (var2 == -1.0F) {
         var6 = (int)this.mCornerRadius;
      } else {
         var6 = (int)var2;
      }

      if (var6 <= var1) {
         var1 = var6;
      }

      var3 = (float)var7;
      var2 = (float)var8;
      float var5 = (float)var9;
      float var4 = (float)var1;
      return new float[]{var3, var3, var2, var2, var5, var5, var4, var4};
   }

   private void gradient(GradientDrawable var1) {
      if (this.isClickable) {
         int var2 = this.centerColor;
         int[] var3;
         if (var2 == -101) {
            var3 = new int[]{this.startColor, this.endColor};
         } else {
            var3 = new int[]{this.startColor, var2, this.endColor};
         }

         var1.setColors(var3);
         var2 = this.angle;
         if (var2 < 0) {
            this.angle = var2 % 360 + 360;
         }

         switch (this.angle % 360 / 45) {
            case 0:
               var1.setOrientation(Orientation.LEFT_RIGHT);
               break;
            case 1:
               var1.setOrientation(Orientation.BL_TR);
               break;
            case 2:
               var1.setOrientation(Orientation.BOTTOM_TOP);
               break;
            case 3:
               var1.setOrientation(Orientation.BR_TL);
               break;
            case 4:
               var1.setOrientation(Orientation.RIGHT_LEFT);
               break;
            case 5:
               var1.setOrientation(Orientation.TR_BL);
               break;
            case 6:
               var1.setOrientation(Orientation.TOP_BOTTOM);
               break;
            case 7:
               var1.setOrientation(Orientation.TL_BR);
         }
      }
   }

   private void initAttributes(AttributeSet var1) {
      TypedArray var7 = this.getContext().obtainStyledAttributes(var1, R.styleable.ShadowLayout);
      this.shapeModeType = var7.getInt(R.styleable.ShadowLayout_hl_shapeMode, 1);
      if (this.isDashLine()) {
         this.stroke_color = var7.getColor(R.styleable.ShadowLayout_hl_strokeColor, -101);
         this.stroke_dashWidth = var7.getDimension(R.styleable.ShadowLayout_hl_stroke_dashWidth, -1.0F);
         float var9 = var7.getDimension(R.styleable.ShadowLayout_hl_stroke_dashGap, -1.0F);
         this.stroke_dashGap = var9;
         if (this.stroke_color != -101) {
            float var10 = this.stroke_dashWidth;
            if (var10 == -1.0F) {
               throw new UnsupportedOperationException("shapeMode为MODE_DASHLINE,需设置stroke_dashWidth值");
            } else if ((var10 != -1.0F || var9 == -1.0F) && (var10 == -1.0F || var9 != -1.0F)) {
               this.initDashLine();
               var7.recycle();
            } else {
               throw new UnsupportedOperationException("使用了虚线边框,必须设置以下2个属性：ShadowLayout_hl_stroke_dashWidth，ShadowLayout_hl_stroke_dashGap");
            }
         } else {
            throw new UnsupportedOperationException("shapeMode为MODE_DASHLINE,需设置stroke_color值");
         }
      } else {
         this.isShowShadow = var7.getBoolean(R.styleable.ShadowLayout_hl_shadowHidden, false) ^ true;
         this.leftShow = var7.getBoolean(R.styleable.ShadowLayout_hl_shadowHiddenLeft, false) ^ true;
         this.rightShow = var7.getBoolean(R.styleable.ShadowLayout_hl_shadowHiddenRight, false) ^ true;
         this.bottomShow = var7.getBoolean(R.styleable.ShadowLayout_hl_shadowHiddenBottom, false) ^ true;
         this.topShow = var7.getBoolean(R.styleable.ShadowLayout_hl_shadowHiddenTop, false) ^ true;
         this.mCornerRadius = var7.getDimension(R.styleable.ShadowLayout_hl_cornerRadius, this.getResources().getDimension(R.dimen.dp_0));
         this.mCornerRadius_leftTop = var7.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_leftTop, -1.0F);
         this.mCornerRadius_leftBottom = var7.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_leftBottom, -1.0F);
         this.mCornerRadius_rightTop = var7.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_rightTop, -1.0F);
         this.mCornerRadius_rightBottom = var7.getDimension(R.styleable.ShadowLayout_hl_cornerRadius_rightBottom, -1.0F);
         float var2 = var7.getDimension(R.styleable.ShadowLayout_hl_shadowLimit, 0.0F);
         this.mShadowLimit = var2;
         if (var2 == 0.0F) {
            this.isShowShadow = false;
         }

         this.mDx = var7.getDimension(R.styleable.ShadowLayout_hl_shadowOffsetX, 0.0F);
         this.mDy = var7.getDimension(R.styleable.ShadowLayout_hl_shadowOffsetY, 0.0F);
         this.mShadowColor = var7.getColor(R.styleable.ShadowLayout_hl_shadowColor, this.getResources().getColor(R.color.default_shadow_color));
         this.isSym = var7.getBoolean(R.styleable.ShadowLayout_hl_shadowSymmetry, true);
         this.mBackGroundColor = this.getResources().getColor(R.color.default_shadowback_color);
         Drawable var6 = var7.getDrawable(R.styleable.ShadowLayout_hl_layoutBackground);
         if (var6 != null) {
            if (var6 instanceof ColorDrawable) {
               this.mBackGroundColor = ((ColorDrawable)var6).getColor();
            } else {
               this.layoutBackground = var6;
            }
         }

         var6 = var7.getDrawable(R.styleable.ShadowLayout_hl_layoutBackground_true);
         if (var6 != null) {
            if (var6 instanceof ColorDrawable) {
               this.mBackGroundColor_true = ((ColorDrawable)var6).getColor();
            } else {
               this.layoutBackground_true = var6;
            }
         }

         if (this.mBackGroundColor_true != -101 && this.layoutBackground != null) {
            throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，必须先设置ShadowLayout_hl_layoutBackground属性。且设置颜色时，必须保持都为颜色");
         } else if (this.layoutBackground == null && this.layoutBackground_true != null) {
            throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，必须先设置ShadowLayout_hl_layoutBackground属性。且设置图片时，必须保持都为图片");
         } else {
            this.stroke_color = var7.getColor(R.styleable.ShadowLayout_hl_strokeColor, -101);
            int var4 = var7.getColor(R.styleable.ShadowLayout_hl_strokeColor_true, -101);
            this.stroke_color_true = var4;
            if (this.stroke_color == -101 && var4 != -101) {
               throw new UnsupportedOperationException("使用了ShadowLayout_hl_strokeColor_true属性，必须先设置ShadowLayout_hl_strokeColor属性");
            } else {
               this.stroke_with = var7.getDimension(R.styleable.ShadowLayout_hl_strokeWith, (float)this.dip2px(1.0F));
               this.stroke_dashWidth = var7.getDimension(R.styleable.ShadowLayout_hl_stroke_dashWidth, -1.0F);
               var2 = var7.getDimension(R.styleable.ShadowLayout_hl_stroke_dashGap, -1.0F);
               this.stroke_dashGap = var2;
               float var3 = this.stroke_dashWidth;
               if ((var3 != -1.0F || var2 == -1.0F) && (var3 == -1.0F || var2 != -1.0F)) {
                  var6 = var7.getDrawable(R.styleable.ShadowLayout_hl_layoutBackground_clickFalse);
                  if (var6 != null) {
                     if (var6 instanceof ColorDrawable) {
                        this.clickAbleFalseColor = ((ColorDrawable)var6).getColor();
                     } else {
                        this.clickAbleFalseDrawable = var6;
                     }
                  }

                  this.startColor = var7.getColor(R.styleable.ShadowLayout_hl_startColor, -101);
                  this.centerColor = var7.getColor(R.styleable.ShadowLayout_hl_centerColor, -101);
                  var4 = var7.getColor(R.styleable.ShadowLayout_hl_endColor, -101);
                  this.endColor = var4;
                  if (this.startColor != -101 && var4 == -101) {
                     throw new UnsupportedOperationException("使用了ShadowLayout_hl_startColor渐变起始色，必须搭配终止色ShadowLayout_hl_endColor");
                  } else {
                     var4 = var7.getInt(R.styleable.ShadowLayout_hl_angle, 0);
                     this.angle = var4;
                     if (var4 % 45 != 0) {
                        throw new IllegalArgumentException("Linear gradient requires 'angle' attribute to be a multiple of 45");
                     } else {
                        if (this.shapeModeType == 3) {
                           if (this.mBackGroundColor == -101 || this.mBackGroundColor_true == -101) {
                              throw new NullPointerException(
                                 "使用了ShadowLayout的水波纹，必须设置使用了ShadowLayout_hl_layoutBackground和使用了ShadowLayout_hl_layoutBackground_true属性，且为颜色值"
                              );
                           }

                           if (this.layoutBackground != null) {
                              this.shapeModeType = 1;
                           }
                        }

                        this.mTextViewResId = var7.getResourceId(R.styleable.ShadowLayout_hl_bindTextView, -1);
                        this.textColor = var7.getColor(R.styleable.ShadowLayout_hl_textColor, -101);
                        this.textColor_true = var7.getColor(R.styleable.ShadowLayout_hl_textColor_true, -101);
                        this.text = var7.getString(R.styleable.ShadowLayout_hl_text);
                        this.text_true = var7.getString(R.styleable.ShadowLayout_hl_text_true);
                        boolean var5 = var7.getBoolean(R.styleable.ShadowLayout_clickable, true);
                        this.isClickable = var5;
                        this.setClickable(var5);
                        var7.recycle();
                     }
                  }
               } else {
                  throw new UnsupportedOperationException("使用了虚线边框,必须设置以下2个属性：ShadowLayout_hl_stroke_dashWidth，ShadowLayout_hl_stroke_dashGap");
               }
            }
         }
      }
   }

   private void initDashLine() {
      Paint var1 = new Paint();
      this.mPaintDash = var1;
      var1.setAntiAlias(true);
      this.mPaintDash.setColor(this.stroke_color);
      this.mPaintDash.setStyle(Style.STROKE);
      this.mPaintDash.setPathEffect(new DashPathEffect(new float[]{this.stroke_dashWidth, this.stroke_dashGap}, 0.0F));
      this.dashPath = new Path();
   }

   private void initView(Context var1, AttributeSet var2) {
      this.initAttributes(var2);
      if (!this.isDashLine()) {
         Paint var4 = new Paint();
         this.shadowPaint = var4;
         var4.setAntiAlias(true);
         this.shadowPaint.setStyle(Style.FILL);
         GradientDrawable var5 = new GradientDrawable();
         this.gradientDrawable = var5;
         int var3 = this.mBackGroundColor;
         var5.setColors(new int[]{var3, var3});
         var3 = this.stroke_color;
         if (var3 != -101) {
            this.current_stroke_color = var3;
         }

         this.setPadding();
      }
   }

   private void isAddAlpha(int var1) {
      if (Color.alpha(var1) == 255) {
         String var3 = Integer.toHexString(Color.red(var1));
         String var4 = Integer.toHexString(Color.green(var1));
         String var5 = Integer.toHexString(Color.blue(var1));
         String var2 = var3;
         if (var3.length() == 1) {
            StringBuilder var6 = new StringBuilder();
            var6.append("0");
            var6.append(var3);
            var2 = var6.toString();
         }

         var3 = var4;
         if (var4.length() == 1) {
            StringBuilder var8 = new StringBuilder();
            var8.append("0");
            var8.append(var4);
            var3 = var8.toString();
         }

         var4 = var5;
         if (var5.length() == 1) {
            StringBuilder var10 = new StringBuilder();
            var10.append("0");
            var10.append(var5);
            var4 = var10.toString();
         }

         StringBuilder var11 = new StringBuilder();
         var11.append("#2a");
         var11.append(var2);
         var11.append(var3);
         var11.append(var4);
         this.mShadowColor = convertToColorInt(var11.toString());
      }
   }

   private boolean isDashLine() {
      boolean var1;
      if (this.shapeModeType == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void isExceptionByDashLine() {
      if (this.isDashLine()) {
         throw new RuntimeException("shapeMode为MODE_DASHLINE,不允许设置此属性");
      }
   }

   private void ripple(float[] var1) {
      int[] var7 = new int[]{16842919};
      int[] var5 = new int[]{16842908};
      int[] var6 = new int[]{16843518};
      int[] var4 = new int[0];
      int var2 = this.mBackGroundColor;
      int var3 = this.mBackGroundColor_true;
      ColorStateList var11 = new ColorStateList(new int[][]{var7, var5, var6, var4}, new int[]{var3, var3, var3, var2});
      RoundRectShape var10 = new RoundRectShape(var1, null, null);
      ShapeDrawable var9 = new ShapeDrawable();
      var9.setShape(var10);
      var9.getPaint().setStyle(Style.FILL);
      if (this.stroke_color != -101) {
         if (this.stroke_dashWidth != -1.0F) {
            this.gradientDrawable.setStroke(Math.round(this.stroke_with), this.current_stroke_color, this.stroke_dashWidth, this.stroke_dashGap);
         } else {
            this.gradientDrawable.setStroke(Math.round(this.stroke_with), this.current_stroke_color);
         }
      }

      this.gradientDrawable.setCornerRadii(var1);
      if (this.startColor != -101) {
         this.gradient(this.gradientDrawable);
      }

      RippleDrawable var8 = new RippleDrawable(var11, this.gradientDrawable, var9);
      this.firstView.setBackground(var8);
   }

   private void setBackgroundCompat(int var1, int var2) {
      if (this.isShowShadow) {
         this.isAddAlpha(this.mShadowColor);
         BitmapDrawable var3 = new BitmapDrawable(
            this.createShadowBitmap(var1, var2, this.mCornerRadius, this.mShadowLimit, this.mDx, this.mDy, this.mShadowColor, 0)
         );
         if (VERSION.SDK_INT <= 16) {
            this.setBackgroundDrawable(var3);
         } else {
            this.setBackground(var3);
         }
      } else if (this.getChildAt(0) == null) {
         Drawable var4 = this.layoutBackground;
         if (var4 != null) {
            this.firstView = this;
            if (this.isClickable) {
               this.setmBackGround(var4, "setBackgroundCompat");
            } else {
               this.changeSwitchClickable();
            }
         } else {
            this.setBackgroundColor(Color.parseColor("#00000000"));
         }
      } else {
         this.setBackgroundColor(Color.parseColor("#00000000"));
      }
   }

   private void setPadding() {
      if (this.isShowShadow) {
         float var1 = this.mShadowLimit;
         if (var1 > 0.0F) {
            if (this.isSym) {
               int var4 = (int)(var1 + Math.abs(this.mDx));
               int var3 = (int)(this.mShadowLimit + Math.abs(this.mDy));
               if (this.leftShow) {
                  this.leftPadding = var4;
               } else {
                  this.leftPadding = 0;
               }

               if (this.topShow) {
                  this.topPadding = var3;
               } else {
                  this.topPadding = 0;
               }

               if (this.rightShow) {
                  this.rightPadding = var4;
               } else {
                  this.rightPadding = 0;
               }

               if (this.bottomShow) {
                  this.bottomPadding = var3;
               } else {
                  this.bottomPadding = 0;
               }
            } else {
               var1 = Math.abs(this.mDy);
               float var2 = this.mShadowLimit;
               if (var1 > var2) {
                  if (this.mDy > 0.0F) {
                     this.mDy = var2;
                  } else {
                     this.mDy = 0.0F - var2;
                  }
               }

               var2 = Math.abs(this.mDx);
               var1 = this.mShadowLimit;
               if (var2 > var1) {
                  if (this.mDx > 0.0F) {
                     this.mDx = var1;
                  } else {
                     this.mDx = 0.0F - var1;
                  }
               }

               if (this.topShow) {
                  this.topPadding = (int)(var1 - this.mDy);
               } else {
                  this.topPadding = 0;
               }

               if (this.bottomShow) {
                  this.bottomPadding = (int)(this.mDy + var1);
               } else {
                  this.bottomPadding = 0;
               }

               if (this.rightShow) {
                  this.rightPadding = (int)(var1 - this.mDx);
               } else {
                  this.rightPadding = 0;
               }

               if (this.leftShow) {
                  this.leftPadding = (int)(var1 + this.mDx);
               } else {
                  this.leftPadding = 0;
               }
            }

            this.setPadding(this.leftPadding, this.topPadding, this.rightPadding, this.bottomPadding);
         }
      }
   }

   private void setmBackGround(Drawable var1, String var2) {
      this.firstView.setTag(R.id.action_container, var2);
      View var9 = this.firstView;
      if (var9 != null && var1 != null) {
         float var4 = this.mCornerRadius_leftTop;
         if (var4 == -1.0F && this.mCornerRadius_leftBottom == -1.0F && this.mCornerRadius_rightTop == -1.0F && this.mCornerRadius_rightBottom == -1.0F) {
            GlideRoundUtils.setRoundCorner(var9, var1, this.mCornerRadius, var2);
         } else {
            float var3 = var4;
            if (var4 == -1.0F) {
               var3 = this.mCornerRadius;
            }

            int var6 = (int)var3;
            var4 = this.mCornerRadius_leftBottom;
            var3 = var4;
            if (var4 == -1.0F) {
               var3 = this.mCornerRadius;
            }

            int var7 = (int)var3;
            var4 = this.mCornerRadius_rightTop;
            var3 = var4;
            if (var4 == -1.0F) {
               var3 = this.mCornerRadius;
            }

            int var8 = (int)var3;
            var3 = this.mCornerRadius_rightBottom;
            int var5;
            if (var3 == -1.0F) {
               var5 = (int)this.mCornerRadius;
            } else {
               var5 = (int)var3;
            }

            GlideRoundUtils.setCorners(var9, var1, (float)var6, (float)var7, (float)var8, (float)var5, var2);
         }
      }
   }

   protected void dispatchDraw(Canvas var1) {
      int var4 = (int)(this.rectf.bottom - this.rectf.top);
      if (this.getChildAt(0) != null) {
         if (this.mCornerRadius_leftTop == -1.0F
            && this.mCornerRadius_leftBottom == -1.0F
            && this.mCornerRadius_rightTop == -1.0F
            && this.mCornerRadius_rightBottom == -1.0F) {
            float var3 = this.mCornerRadius;
            float var2 = (float)(var4 / 2);
            if (var3 > var2) {
               Path var8 = new Path();
               var8.addRoundRect(this.rectf, var2, var2, Direction.CW);
               var1.clipPath(var8);
            } else {
               Path var9 = new Path();
               RectF var10 = this.rectf;
               var2 = this.mCornerRadius;
               var9.addRoundRect(var10, var2, var2, Direction.CW);
               var1.clipPath(var9);
            }
         } else {
            float[] var6 = this.getCornerValue(var4);
            Path var5 = new Path();
            var5.addRoundRect(
               (float)this.leftPadding,
               (float)this.topPadding,
               (float)(this.getWidth() - this.rightPadding),
               (float)(this.getHeight() - this.bottomPadding),
               var6,
               Direction.CW
            );
            var1.clipPath(var5);
         }
      }

      super.dispatchDraw(var1);
   }

   public void drawGradientDrawable(Canvas var1, RectF var2, float[] var3) {
      this.gradientDrawable.setBounds((int)var2.left, (int)var2.top, (int)var2.right, (int)var2.bottom);
      if (this.stroke_color != -101) {
         if (this.stroke_dashWidth != -1.0F) {
            this.gradientDrawable.setStroke(Math.round(this.stroke_with), this.current_stroke_color, this.stroke_dashWidth, this.stroke_dashGap);
         } else {
            this.gradientDrawable.setStroke(Math.round(this.stroke_with), this.current_stroke_color);
         }
      }

      this.gradientDrawable.setCornerRadii(var3);
      this.gradientDrawable.draw(var1);
   }

   public void drawLine(Canvas var1) {
      int var4 = this.getWidth();
      int var3 = this.getHeight();
      if (var4 > var3) {
         this.mPaintDash.setStrokeWidth((float)var3);
         this.dashPath.reset();
         Path var5 = this.dashPath;
         float var2 = (float)(var3 / 2);
         var5.moveTo(0.0F, var2);
         this.dashPath.lineTo((float)var4, var2);
      } else {
         this.mPaintDash.setStrokeWidth((float)var4);
         this.dashPath.reset();
         Path var7 = this.dashPath;
         float var6 = (float)(var4 / 2);
         var7.moveTo(var6, 0.0F);
         this.dashPath.lineTo(var6, (float)var3);
      }

      var1.drawPath(this.dashPath, this.mPaintDash);
   }

   public float getCornerRadius() {
      return this.mCornerRadius;
   }

   public float getShadowLimit() {
      return this.mShadowLimit;
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      if (this.isDashLine()) {
         this.drawLine(var1);
      } else {
         this.rectf.left = (float)this.leftPadding;
         this.rectf.top = (float)this.topPadding;
         this.rectf.right = (float)(this.getWidth() - this.rightPadding);
         this.rectf.bottom = (float)(this.getHeight() - this.bottomPadding);
         int var4 = (int)(this.rectf.bottom - this.rectf.top);
         if (this.stroke_color != -101) {
            float var3 = this.stroke_with;
            float var2 = (float)(var4 / 2);
            if (var3 > var2) {
               this.stroke_with = var2;
            }
         }

         if (this.layoutBackground == null && this.layoutBackground_true == null) {
            float[] var5 = this.getCornerValue(var4);
            if (this.shapeModeType != 3) {
               this.drawGradientDrawable(var1, this.rectf, var5);
            } else {
               this.ripple(var5);
            }
         }
      }
   }

   protected void onFinishInflate() {
      super.onFinishInflate();
      if (this.isDashLine()) {
         if (this.getChildAt(0) != null) {
            throw new UnsupportedOperationException("shapeMode为MODE_DASHLINE，不支持子view");
         }
      } else {
         int var1 = this.mTextViewResId;
         if (var1 != -1) {
            TextView var2 = (TextView)this.findViewById(var1);
            this.mTextView = var2;
            Objects.requireNonNull(var2, "ShadowLayout找不到hl_bindTextView，请确保绑定的资源id在ShadowLayout内");
            if (this.textColor == -101) {
               this.textColor = var2.getCurrentTextColor();
            }

            if (this.textColor_true == -101) {
               this.textColor_true = this.mTextView.getCurrentTextColor();
            }

            this.mTextView.setTextColor(this.textColor);
            if (!TextUtils.isEmpty(this.text)) {
               this.mTextView.setText(this.text);
            }
         }

         this.firstView = this.getChildAt(0);
         if (this.layoutBackground != null && this.isShowShadow && this.mShadowLimit > 0.0F && this.getChildAt(0) == null) {
            throw new UnsupportedOperationException("使用了图片又加上阴影的情况下，必须加上子view才会生效!~");
         } else {
            if (this.firstView == null) {
               this.firstView = this;
               this.isShowShadow = false;
            }

            if (this.firstView != null) {
               if (this.shapeModeType == 2) {
                  this.setmBackGround(this.layoutBackground, "onFinishInflate");
               } else if (this.isClickable) {
                  this.setmBackGround(this.layoutBackground, "onFinishInflate");
               } else {
                  this.setmBackGround(this.clickAbleFalseDrawable, "onFinishInflate");
                  var1 = this.clickAbleFalseColor;
                  if (var1 != -101) {
                     this.gradientDrawable.setColors(new int[]{var1, var1});
                  }
               }
            }
         }
      }
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      if (this.isDashLine()) {
         this.setBackgroundColor(Color.parseColor("#00000000"));
      } else {
         if (var1 > 0 && var2 > 0) {
            this.setBackgroundCompat(var1, var2);
            if (this.startColor != -101) {
               this.gradient(this.gradientDrawable);
            }
         }
      }
   }

   public boolean onTouchEvent(MotionEvent var1) {
      int var2 = this.shapeModeType;
      if (var2 == 3) {
         if (this.isClickable) {
            var2 = var1.getAction();
            if (var2 != 0) {
               if (var2 == 1 || var2 == 3) {
                  TextView var14 = this.mTextView;
                  if (var14 != null) {
                     var14.setTextColor(this.textColor);
                     if (!TextUtils.isEmpty(this.text)) {
                        this.mTextView.setText(this.text);
                     }
                  }
               }
            } else {
               TextView var15 = this.mTextView;
               if (var15 != null) {
                  var15.setTextColor(this.textColor_true);
                  if (!TextUtils.isEmpty(this.text_true)) {
                     this.mTextView.setText(this.text_true);
                  }
               }
            }
         }

         return super.onTouchEvent(var1);
      } else {
         if ((this.mBackGroundColor_true != -101 || this.stroke_color_true != -101 || this.layoutBackground_true != null) && this.isClickable && var2 == 1) {
            var2 = var1.getAction();
            if (var2 != 0) {
               if (var2 == 1 || var2 == 3) {
                  GradientDrawable var3 = this.gradientDrawable;
                  var2 = this.mBackGroundColor;
                  var3.setColors(new int[]{var2, var2});
                  if (this.startColor != -101) {
                     this.gradient(this.gradientDrawable);
                  }

                  var2 = this.stroke_color;
                  if (var2 != -101) {
                     this.current_stroke_color = var2;
                  }

                  Drawable var10 = this.layoutBackground;
                  if (var10 != null) {
                     this.setmBackGround(var10, "onTouchEvent");
                  }

                  this.postInvalidate();
                  TextView var11 = this.mTextView;
                  if (var11 != null) {
                     var11.setTextColor(this.textColor);
                     if (!TextUtils.isEmpty(this.text)) {
                        this.mTextView.setText(this.text);
                     }
                  }
               }
            } else {
               var2 = this.mBackGroundColor_true;
               if (var2 != -101) {
                  this.gradientDrawable.setColors(new int[]{var2, var2});
               }

               var2 = this.stroke_color_true;
               if (var2 != -101) {
                  this.current_stroke_color = var2;
               }

               Drawable var12 = this.layoutBackground_true;
               if (var12 != null) {
                  this.setmBackGround(var12, "onTouchEvent");
               }

               this.postInvalidate();
               TextView var13 = this.mTextView;
               if (var13 != null) {
                  var13.setTextColor(this.textColor_true);
                  if (!TextUtils.isEmpty(this.text_true)) {
                     this.mTextView.setText(this.text_true);
                  }
               }
            }
         }

         return super.onTouchEvent(var1);
      }
   }

   public void setClickable(boolean var1) {
      this.isExceptionByDashLine();
      super.setClickable(var1);
      this.isClickable = var1;
      this.changeSwitchClickable();
      if (this.isClickable) {
         super.setOnClickListener(this.onClickListener);
      }

      GradientDrawable var2 = this.gradientDrawable;
      if (var2 != null && this.startColor != -101 && this.endColor != -101) {
         this.gradient(var2);
      }
   }

   public void setCornerRadius(int var1) {
      this.isExceptionByDashLine();
      this.mCornerRadius = (float)var1;
      if (this.getWidth() != 0 && this.getHeight() != 0) {
         this.setBackgroundCompat(this.getWidth(), this.getHeight());
      }
   }

   public void setGradientColor(int var1, int var2) {
      this.setGradientColor(this.angle, var1, var2);
   }

   public void setGradientColor(int var1, int var2, int var3) {
      this.setGradientColor(var1, var2, -101, var3);
   }

   public void setGradientColor(int var1, int var2, int var3, int var4) {
      this.isExceptionByDashLine();
      if (var1 % 45 == 0) {
         this.angle = var1;
         this.startColor = var2;
         this.centerColor = var3;
         this.endColor = var4;
         this.gradient(this.gradientDrawable);
         this.postInvalidate();
      } else {
         throw new IllegalArgumentException("Linear gradient requires 'angle' attribute to be a multiple of 45");
      }
   }

   public void setLayoutBackground(int var1) {
      this.isExceptionByDashLine();
      if (this.isClickable) {
         if (this.layoutBackground_true == null) {
            this.mBackGroundColor = var1;
            this.startColor = -101;
            this.centerColor = -101;
            this.endColor = -101;
            if (this.shapeModeType == 2) {
               if (!this.isSelected()) {
                  GradientDrawable var2 = this.gradientDrawable;
                  var1 = this.mBackGroundColor;
                  var2.setColors(new int[]{var1, var1});
               }
            } else {
               this.gradientDrawable.setColors(new int[]{var1, var1});
            }

            this.postInvalidate();
         } else {
            throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground_true属性，要与ShadowLayout_hl_layoutBackground属性统一为颜色");
         }
      }
   }

   public void setLayoutBackgroundTrue(int var1) {
      this.isExceptionByDashLine();
      if (this.layoutBackground == null) {
         this.mBackGroundColor_true = var1;
         if (this.shapeModeType == 2 && this.isSelected()) {
            GradientDrawable var2 = this.gradientDrawable;
            var1 = this.mBackGroundColor_true;
            var2.setColors(new int[]{var1, var1});
         }

         this.postInvalidate();
      } else {
         throw new UnsupportedOperationException("使用了ShadowLayout_hl_layoutBackground属性，要与ShadowLayout_hl_layoutBackground_true属性统一为颜色");
      }
   }

   public void setOnClickListener(OnClickListener var1) {
      this.onClickListener = var1;
      if (this.isClickable) {
         super.setOnClickListener(var1);
      }
   }

   public void setSelected(boolean var1) {
      super.setSelected(var1);
      if (this.getWidth() != 0) {
         if (this.shapeModeType == 2) {
            if (var1) {
               int var2 = this.mBackGroundColor_true;
               if (var2 != -101) {
                  this.gradientDrawable.setColors(new int[]{var2, var2});
               }

               var2 = this.stroke_color_true;
               if (var2 != -101) {
                  this.current_stroke_color = var2;
               }

               Drawable var3 = this.layoutBackground_true;
               if (var3 != null) {
                  this.setmBackGround(var3, "setSelected");
               }

               TextView var7 = this.mTextView;
               if (var7 != null) {
                  var7.setTextColor(this.textColor_true);
                  if (!TextUtils.isEmpty(this.text_true)) {
                     this.mTextView.setText(this.text_true);
                  }
               }
            } else {
               GradientDrawable var8 = this.gradientDrawable;
               int var5 = this.mBackGroundColor;
               var8.setColors(new int[]{var5, var5});
               if (this.startColor != -101) {
                  this.gradient(this.gradientDrawable);
               }

               var5 = this.stroke_color;
               if (var5 != -101) {
                  this.current_stroke_color = var5;
               }

               Drawable var9 = this.layoutBackground;
               if (var9 != null) {
                  this.setmBackGround(var9, "setSelected");
               }

               TextView var10 = this.mTextView;
               if (var10 != null) {
                  var10.setTextColor(this.textColor);
                  if (!TextUtils.isEmpty(this.text)) {
                     this.mTextView.setText(this.text);
                  }
               }
            }

            this.postInvalidate();
         }
      } else {
         this.addOnLayoutChangeListener(new OnLayoutChangeListener(this) {
            final ShadowLayout this$0;

            {
               this.this$0 = var1;
            }

            public void onLayoutChange(View var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
               this.this$0.removeOnLayoutChangeListener(this);
               ShadowLayout var10 = this.this$0;
               var10.setSelected(var10.isSelected());
            }
         });
      }
   }

   public void setShadowColor(int var1) {
      this.isExceptionByDashLine();
      this.mShadowColor = var1;
      if (this.getWidth() != 0 && this.getHeight() != 0) {
         this.setBackgroundCompat(this.getWidth(), this.getHeight());
      }
   }

   public void setShadowHidden(boolean var1) {
      this.isExceptionByDashLine();
      this.isShowShadow = var1 ^ true;
      if (this.getWidth() != 0 && this.getHeight() != 0) {
         this.setBackgroundCompat(this.getWidth(), this.getHeight());
      }
   }

   public void setShadowHiddenBottom(boolean var1) {
      this.isExceptionByDashLine();
      this.bottomShow = var1 ^ true;
      this.setPadding();
   }

   public void setShadowHiddenLeft(boolean var1) {
      this.isExceptionByDashLine();
      this.leftShow = var1 ^ true;
      this.setPadding();
   }

   public void setShadowHiddenRight(boolean var1) {
      this.isExceptionByDashLine();
      this.rightShow = var1 ^ true;
      this.setPadding();
   }

   public void setShadowHiddenTop(boolean var1) {
      this.isExceptionByDashLine();
      this.topShow = var1 ^ true;
      this.setPadding();
   }

   public void setShadowLimit(int var1) {
      this.isExceptionByDashLine();
      if (this.isShowShadow) {
         this.mShadowLimit = (float)var1;
         this.setPadding();
      }
   }

   public void setShadowOffsetX(float var1) {
      this.isExceptionByDashLine();
      if (this.isShowShadow) {
         float var2 = Math.abs(var1);
         float var3 = this.mShadowLimit;
         if (var2 > var3) {
            if (var1 > 0.0F) {
               this.mDx = var3;
            } else {
               this.mDx = -var3;
            }
         } else {
            this.mDx = var1;
         }

         this.setPadding();
      }
   }

   public void setShadowOffsetY(float var1) {
      this.isExceptionByDashLine();
      if (this.isShowShadow) {
         float var3 = Math.abs(var1);
         float var2 = this.mShadowLimit;
         if (var3 > var2) {
            if (var1 > 0.0F) {
               this.mDy = var2;
            } else {
               this.mDy = -var2;
            }
         } else {
            this.mDy = var1;
         }

         this.setPadding();
      }
   }

   public void setSpecialCorner(int var1, int var2, int var3, int var4) {
      this.isExceptionByDashLine();
      this.mCornerRadius_leftTop = (float)var1;
      this.mCornerRadius_rightTop = (float)var2;
      this.mCornerRadius_leftBottom = (float)var3;
      this.mCornerRadius_rightBottom = (float)var4;
      if (this.getWidth() != 0 && this.getHeight() != 0) {
         this.setBackgroundCompat(this.getWidth(), this.getHeight());
      }
   }

   public void setStrokeColor(int var1) {
      this.isExceptionByDashLine();
      this.stroke_color = var1;
      if (this.shapeModeType == 2) {
         if (!this.isSelected()) {
            this.current_stroke_color = this.stroke_color;
         }
      } else {
         this.current_stroke_color = var1;
      }

      this.postInvalidate();
   }

   public void setStrokeColorTrue(int var1) {
      this.isExceptionByDashLine();
      this.stroke_color_true = var1;
      if (this.shapeModeType == 2 && this.isSelected()) {
         this.current_stroke_color = this.stroke_color_true;
      }

      this.postInvalidate();
   }

   public void setStrokeWidth(float var1) {
      this.isExceptionByDashLine();
      this.stroke_with = var1;
      this.postInvalidate();
   }
}
