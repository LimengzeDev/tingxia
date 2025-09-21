package com.hjq.shape.drawable;

import android.graphics.BlurMaskFilter;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.DashPathEffect;
import android.graphics.LinearGradient;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.SweepGradient;
import android.graphics.BlurMaskFilter.Blur;
import android.graphics.Paint.Style;
import android.graphics.Path.Direction;
import android.graphics.Path.FillType;
import android.graphics.Shader.TileMode;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.Drawable.Callback;
import android.graphics.drawable.Drawable.ConstantState;
import android.os.Build.VERSION;
import android.view.Gravity;
import android.view.View;
import androidx.core.graphics.ColorUtils;

public class ShapeDrawable extends Drawable {
   private int mAlpha;
   private ColorFilter mColorFilter;
   private boolean mDither;
   private final Paint mFillPaint = new Paint(1);
   private Paint mLayerPaint;
   private int mLayoutDirection;
   private boolean mMutated;
   private Rect mPadding;
   private final Path mPath;
   private boolean mPathIsDirty;
   private final RectF mRect;
   private boolean mRectIsDirty;
   private Path mRingPath;
   private Paint mShadowPaint;
   private final Path mShadowPath;
   private final RectF mShadowRect;
   private ShapeState mShapeState;
   private final Paint mStrokePaint;

   public ShapeDrawable() {
      this(new ShapeState());
   }

   public ShapeDrawable(ShapeState var1) {
      Paint var2 = new Paint(1);
      this.mStrokePaint = var2;
      this.mAlpha = 255;
      this.mPath = new Path();
      this.mRect = new RectF();
      this.mShadowRect = new RectF();
      this.mShadowPath = new Path();
      this.mPathIsDirty = true;
      this.mShapeState = var1;
      this.initializeWithState(var1);
      this.mRectIsDirty = true;
      this.mMutated = false;
      var2.setStyle(Style.STROKE);
   }

   private Path buildRing(ShapeState var1) {
      if (this.mRingPath == null || var1.mUseLevelForShape && this.mPathIsDirty) {
         this.mPathIsDirty = false;
         float var2;
         if (var1.mUseLevelForShape) {
            var2 = (float)this.getLevel() * 360.0F / 10000.0F;
         } else {
            var2 = 360.0F;
         }

         RectF var8 = new RectF(this.mRect);
         float var6 = var8.width() / 2.0F;
         float var5 = var8.height() / 2.0F;
         float var3;
         if (var1.mThickness != -1) {
            var3 = (float)var1.mThickness;
         } else {
            var3 = var8.width() / var1.mThicknessRatio;
         }

         float var4;
         if (var1.mInnerRadius != -1) {
            var4 = (float)var1.mInnerRadius;
         } else {
            var4 = var8.width() / var1.mInnerRadiusRatio;
         }

         RectF var10 = new RectF(var8);
         var10.inset(var6 - var4, var5 - var4);
         var8 = new RectF(var10);
         float var7 = -var3;
         var8.inset(var7, var7);
         Path var9 = this.mRingPath;
         if (var9 == null) {
            this.mRingPath = new Path();
         } else {
            var9.reset();
         }

         var9 = this.mRingPath;
         if (var2 < 360.0F && var2 > -360.0F) {
            var9.setFillType(FillType.EVEN_ODD);
            var4 = var6 + var4;
            var9.moveTo(var4, var5);
            var9.lineTo(var4 + var3, var5);
            var9.arcTo(var8, 0.0F, var2, false);
            var9.arcTo(var10, var2, -var2, false);
            var9.close();
         } else {
            var9.addOval(var8, Direction.CW);
            var9.addOval(var10, Direction.CCW);
         }

         return var9;
      } else {
         return this.mRingPath;
      }
   }

   private boolean ensureValidRect() {
      if (this.mRectIsDirty) {
         byte var7 = 0;
         this.mRectIsDirty = false;
         Rect var9 = this.getBounds();
         float var3 = this.mStrokePaint.getStrokeWidth() * 0.5F;
         ShapeState var13 = this.mShapeState;
         float var1 = (float)var9.left + var3 + (float)this.mShapeState.mShadowSize;
         float var4 = (float)var9.top + var3 + (float)this.mShapeState.mShadowSize;
         float var2 = (float)var9.right - var3 - (float)this.mShapeState.mShadowSize;
         var3 = (float)var9.bottom - var3 - (float)this.mShapeState.mShadowSize;
         this.mRect.set(var1, var4, var2, var3);
         if (this.mShapeState.mShadowOffsetX > 0) {
            var1 += (float)this.mShapeState.mShadowOffsetX;
         } else {
            var2 += (float)this.mShapeState.mShadowOffsetX;
         }

         if (this.mShapeState.mShadowOffsetY > 0) {
            var4 += (float)this.mShapeState.mShadowOffsetY;
         } else {
            var3 += (float)this.mShapeState.mShadowOffsetY;
         }

         this.mShadowRect.set(var1, var4, var2, var3);
         int[] var39 = var13.mSolidColors;
         Object var11 = null;
         if (var39 == null) {
            this.mFillPaint.setShader(null);
         }

         if (var13.mStrokeColors == null) {
            this.mStrokePaint.setShader(null);
         }

         if (var13.mSolidColors != null || var13.mStrokeColors != null) {
            RectF var40 = this.mRect;
            int var6 = var13.mGradientType;
            var1 = 1.0F;
            if (var6 == 0) {
               float var5 = var1;
               if (var13.mUseLevel) {
                  var5 = (float)this.getLevel() / 10000.0F;
               }

               label101: {
                  label100: {
                     label99: {
                        switch (<unrepresentable>.$SwitchMap$com$hjq$shape$drawable$ShapeGradientOrientation[var13.mGradientOrientation.ordinal()]) {
                           case 1:
                              var1 = var40.left;
                              var2 = var40.top;
                              var3 = var40.bottom;
                              break;
                           case 2:
                              var1 = var40.right;
                              var2 = var40.top;
                              var3 = var40.left * var5;
                              var4 = var40.bottom;
                              break label99;
                           case 3:
                              var4 = var40.right;
                              var1 = var40.top;
                              var3 = var40.left;
                              break label100;
                           case 4:
                              var1 = var40.right;
                              var2 = var40.bottom;
                              var3 = var40.left * var5;
                              var4 = var40.top;
                              break label99;
                           case 5:
                              var1 = var40.left;
                              var2 = var40.bottom;
                              var3 = var40.top;
                              break;
                           case 6:
                              var1 = var40.left;
                              var2 = var40.bottom;
                              var3 = var40.right * var5;
                              var4 = var40.top;
                              break label99;
                           case 7:
                              var4 = var40.left;
                              var1 = var40.top;
                              var3 = var40.right;
                              break label100;
                           default:
                              var1 = var40.left;
                              var2 = var40.top;
                              var3 = var40.right * var5;
                              var4 = var40.bottom;
                              break label99;
                        }

                        var5 = var3 * var5;
                        var3 = var1;
                        var4 = var1;
                        break label101;
                     }

                     var5 = var4 * var5;
                     var4 = var1;
                     break label101;
                  }

                  var3 = var5 * var3;
                  var5 = var1;
                  var2 = var1;
               }

               if (var13.mSolidColors != null) {
                  this.mFillPaint.setShader(new LinearGradient(var4, var2, var3, var5, var13.mSolidColors, var13.mPositions, TileMode.CLAMP));
               }

               if (var13.mStrokeColors != null) {
                  this.mStrokePaint.setShader(new LinearGradient(var4, var2, var3, var5, var13.mStrokeColors, var13.mPositions, TileMode.CLAMP));
               }
            } else if (var13.mGradientType == 1) {
               var2 = var40.left + (var40.right - var40.left) * var13.mCenterX;
               var3 = var40.top + (var40.bottom - var40.top) * var13.mCenterY;
               if (var13.mUseLevel) {
                  var1 = (float)this.getLevel() / 10000.0F;
               }

               if (var13.mSolidColors != null) {
                  this.mFillPaint.setShader(new RadialGradient(var2, var3, var1 * var13.mGradientRadius, var13.mSolidColors, null, TileMode.CLAMP));
               }

               if (var13.mStrokeColors != null) {
                  this.mStrokePaint.setShader(new RadialGradient(var2, var3, var1 * var13.mGradientRadius, var13.mStrokeColors, null, TileMode.CLAMP));
               }
            } else if (var13.mGradientType == 2) {
               var2 = var40.left + (var40.right - var40.left) * var13.mCenterX;
               var1 = var40.top + (var40.bottom - var40.top) * var13.mCenterY;
               if (var13.mSolidColors != null) {
                  int[] var41 = var13.mSolidColors;
                  float[] var44;
                  if (!var13.mUseLevel) {
                     var44 = null;
                  } else {
                     int var8;
                     label140: {
                        int[] var10 = var13.mTempSolidColors;
                        var8 = var13.mSolidColors.length;
                        if (var10 != null) {
                           var41 = var10;
                           if (var10.length == var8 + 1) {
                              break label140;
                           }
                        }

                        var41 = new int[var8 + 1];
                        var13.mTempSolidColors = var41;
                     }

                     label135: {
                        System.arraycopy(var13.mSolidColors, 0, var41, 0, var8);
                        int[] var43 = var13.mSolidColors;
                        var6 = var8 - 1;
                        var41[var8] = var43[var6];
                        float[] var12 = var13.mTempSolidPositions;
                        var4 = 1.0F / (float)var6;
                        if (var12 != null) {
                           var44 = var12;
                           if (var12.length == var8 + 1) {
                              break label135;
                           }
                        }

                        var44 = new float[var8 + 1];
                        var13.mTempSolidPositions = var44;
                     }

                     var3 = (float)this.getLevel() / 10000.0F;

                     for (int var35 = 0; var35 < var8; var35++) {
                        var44[var35] = (float)var35 * var4 * var3;
                     }

                     var44[var8] = 1.0F;
                  }

                  this.mFillPaint.setShader(new SweepGradient(var2, var1, var41, var44));
               }

               if (var13.mStrokeColors != null) {
                  int[] var42 = var13.mStrokeColors;
                  float[] var45 = (float[])var11;
                  if (var13.mUseLevel) {
                     int var38;
                     label119: {
                        int[] var46 = var13.mTempStrokeColors;
                        var38 = var13.mStrokeColors.length;
                        if (var46 != null) {
                           var42 = var46;
                           if (var46.length == var38 + 1) {
                              break label119;
                           }
                        }

                        var42 = new int[var38 + 1];
                        var13.mTempStrokeColors = var42;
                     }

                     label114: {
                        System.arraycopy(var13.mStrokeColors, 0, var42, 0, var38);
                        int[] var47 = var13.mStrokeColors;
                        var6 = var38 - 1;
                        var42[var38] = var47[var6];
                        var11 = var13.mTempStrokePositions;
                        var4 = 1.0F / (float)var6;
                        if (var11 != null) {
                           var45 = (float[])var11;
                           if (((Object[])var11).length == var38 + 1) {
                              break label114;
                           }
                        }

                        var45 = new float[var38 + 1];
                        var13.mTempStrokePositions = var45;
                     }

                     var3 = (float)this.getLevel() / 10000.0F;

                     for (int var37 = var7; var37 < var38; var37++) {
                        var45[var37] = (float)var37 * var4 * var3;
                     }

                     var45[var38] = 1.0F;
                  }

                  this.mStrokePaint.setShader(new SweepGradient(var2, var1, var42, var45));
               }
            }

            if (!var13.mHasSolidColor) {
               this.mFillPaint.setColor(-16777216);
            }

            if (!var13.mHasStrokeColor) {
               this.mStrokePaint.setColor(-16777216);
            }
         }
      }

      return this.mRect.isEmpty() ^ true;
   }

   private void initializeWithState(ShapeState var1) {
      if (var1.mHasSolidColor) {
         this.mFillPaint.setColor(var1.mSolidColor);
      } else if (var1.mSolidColors == null) {
         this.mFillPaint.setColor(0);
      } else {
         this.mFillPaint.setColor(-16777216);
      }

      this.mPadding = var1.mPadding;
      if (var1.mStrokeWidth >= 0) {
         if (var1.mHasStrokeColor) {
            this.setStrokeColor(var1.mStrokeColor);
         } else {
            this.setStrokeColor(var1.mStrokeColors);
         }

         this.setStrokeWidth(var1.mStrokeWidth);
         this.setStrokeDash(var1.mStrokeDashWidth, var1.mStrokeDashGap);
      }
   }

   private int modulateAlpha(int var1) {
      int var2 = this.mAlpha;
      return var1 * (var2 + (var2 >> 7)) >> 8;
   }

   public void draw(Canvas var1) {
      if (this.ensureValidRect()) {
         int var11 = this.mFillPaint.getAlpha();
         int var10 = this.mStrokePaint.getAlpha();
         int var12 = this.modulateAlpha(var11);
         int var9 = this.modulateAlpha(var10);
         boolean var6;
         if (this.mShapeState.mShadowSize > 0) {
            var6 = true;
         } else {
            var6 = false;
         }

         boolean var7;
         if (var9 > 0 && this.mStrokePaint.getStrokeWidth() > 0.0F) {
            var7 = true;
         } else {
            var7 = false;
         }

         boolean var8;
         if (var12 > 0) {
            var8 = true;
         } else {
            var8 = false;
         }

         ShapeState var13 = this.mShapeState;
         if (!var7 || !var8 || var13.mShapeType == 2 || var9 >= 255 || this.mAlpha >= 255 && this.mColorFilter == null) {
            var8 = false;
         } else {
            var8 = true;
         }

         if (var8) {
            if (this.mLayerPaint == null) {
               this.mLayerPaint = new Paint();
            }

            this.mLayerPaint.setDither(this.mDither);
            this.mLayerPaint.setAlpha(this.mAlpha);
            this.mLayerPaint.setColorFilter(this.mColorFilter);
            float var2 = this.mStrokePaint.getStrokeWidth();
            if (VERSION.SDK_INT >= 21) {
               var1.saveLayer(this.mRect.left - var2, this.mRect.top - var2, this.mRect.right + var2, this.mRect.bottom + var2, this.mLayerPaint);
            } else {
               var1.saveLayer(this.mRect.left - var2, this.mRect.top - var2, this.mRect.right + var2, this.mRect.bottom + var2, this.mLayerPaint, 4);
            }

            this.mFillPaint.setColorFilter(null);
            this.mStrokePaint.setColorFilter(null);
         } else {
            this.mFillPaint.setAlpha(var12);
            this.mFillPaint.setDither(this.mDither);
            this.mFillPaint.setColorFilter(this.mColorFilter);
            if (this.mColorFilter != null && !this.mShapeState.mHasSolidColor) {
               this.mFillPaint.setColor(this.mAlpha << 24);
            }

            if (var7) {
               this.mStrokePaint.setAlpha(var9);
               this.mStrokePaint.setDither(this.mDither);
               this.mStrokePaint.setColorFilter(this.mColorFilter);
            }
         }

         if (var6) {
            if (this.mShadowPaint == null) {
               Paint var14 = new Paint();
               this.mShadowPaint = var14;
               var14.setColor(0);
               this.mShadowPaint.setStyle(Style.STROKE);
            }

            if (var7) {
               this.mShadowPaint.setStrokeWidth(this.mStrokePaint.getStrokeWidth());
            } else {
               this.mShadowPaint.setStrokeWidth((float)this.mShapeState.mShadowSize / 4.0F);
            }

            var9 = this.mShapeState.mShadowColor;
            if (ColorUtils.setAlphaComponent(this.mShapeState.mShadowColor, 255) == this.mShapeState.mShadowColor) {
               var9 = ColorUtils.setAlphaComponent(this.mShapeState.mShadowColor, 254);
            }

            this.mShadowPaint.setColor(var9);
            this.mShadowPaint.setMaskFilter(new BlurMaskFilter((float)this.mShapeState.mShadowSize / 1.2F, Blur.NORMAL));
         } else {
            Paint var26 = this.mShadowPaint;
            if (var26 != null) {
               var26.clearShadowLayer();
            }
         }

         var9 = var13.mShapeType;
         if (var9 != 0) {
            if (var9 != 1) {
               if (var9 != 2) {
                  if (var9 == 3) {
                     Path var25 = this.buildRing(var13);
                     if (var6) {
                        var1.drawPath(var25, this.mShadowPaint);
                     }

                     var1.drawPath(var25, this.mFillPaint);
                     if (var7) {
                        var1.drawPath(var25, this.mStrokePaint);
                     }
                  }
               } else {
                  RectF var15 = this.mRect;
                  Callback var27 = this.getCallback();
                  if (VERSION.SDK_INT >= 17 && var27 instanceof View) {
                     var9 = ((View)var27).getContext().getResources().getConfiguration().getLayoutDirection();
                     var9 = Gravity.getAbsoluteGravity(var13.mLineGravity, var9);
                  } else {
                     var9 = var13.mLineGravity;
                  }

                  float var3;
                  float var4;
                  float var5;
                  float var16;
                  label154: {
                     if (var9 != 3) {
                        if (var9 == 5) {
                           var5 = var15.right;
                           var3 = var15.right;
                           var4 = var15.bottom;
                           var16 = 0.0F;
                           break label154;
                        }

                        if (var9 != 48) {
                           if (var9 != 80) {
                              var16 = var15.centerY();
                              var5 = var15.left;
                              var3 = var15.right;
                              var4 = var16;
                              break label154;
                           }

                           var16 = var15.bottom;
                           var3 = var15.right;
                           var4 = var15.bottom;
                        } else {
                           var3 = var15.right;
                           var16 = 0.0F;
                           var4 = 0.0F;
                        }
                     } else {
                        var4 = var15.bottom;
                        var16 = 0.0F;
                        var3 = 0.0F;
                     }

                     var5 = 0.0F;
                  }

                  if (var6) {
                     var1.drawLine(var5, var16, var3, var4, this.mShadowPaint);
                  }

                  var1.drawLine(var5, var16, var3, var4, this.mStrokePaint);
               }
            } else {
               if (var6) {
                  var1.drawOval(this.mShadowRect, this.mShadowPaint);
               }

               var1.drawOval(this.mRect, this.mFillPaint);
               if (var7) {
                  var1.drawOval(this.mRect, this.mStrokePaint);
               }
            }
         } else if (var13.mRadiusArray != null) {
            if (this.mPathIsDirty || this.mRectIsDirty) {
               this.mPath.reset();
               this.mPath.addRoundRect(this.mRect, var13.mRadiusArray, Direction.CW);
               this.mRectIsDirty = false;
               this.mPathIsDirty = false;
            }

            if (var6) {
               this.mShadowPath.reset();
               this.mShadowPath.addRoundRect(this.mShadowRect, var13.mRadiusArray, Direction.CW);
               var1.drawPath(this.mShadowPath, this.mShadowPaint);
            }

            var1.drawPath(this.mPath, this.mFillPaint);
            if (var7) {
               var1.drawPath(this.mPath, this.mStrokePaint);
            }
         } else if (var13.mRadius > 0.0F) {
            float var18 = var13.mRadius;
            float var19 = Math.min(this.mRect.width(), this.mRect.height()) * 0.5F;
            float var17 = var18;
            if (var18 > var19) {
               var17 = var19;
            }

            if (var6) {
               var1.drawRoundRect(this.mShadowRect, var17, var17, this.mShadowPaint);
            }

            var1.drawRoundRect(this.mRect, var17, var17, this.mFillPaint);
            if (var7) {
               var1.drawRoundRect(this.mRect, var17, var17, this.mStrokePaint);
            }
         } else {
            if (var6) {
               var1.drawRect(this.mShadowRect, this.mShadowPaint);
            }

            if (this.mFillPaint.getColor() != 0 || this.mColorFilter != null || this.mFillPaint.getShader() != null) {
               var1.drawRect(this.mRect, this.mFillPaint);
            }

            if (var7) {
               var1.drawRect(this.mRect, this.mStrokePaint);
            }
         }

         if (var8) {
            var1.restore();
         } else {
            this.mFillPaint.setAlpha(var11);
            if (var7) {
               this.mStrokePaint.setAlpha(var10);
            }
         }
      }
   }

   public int getAlpha() {
      return this.mAlpha;
   }

   public int getChangingConfigurations() {
      return super.getChangingConfigurations() | this.mShapeState.mChangingConfigurations;
   }

   public ConstantState getConstantState() {
      this.mShapeState.mChangingConfigurations = this.getChangingConfigurations();
      return this.mShapeState;
   }

   public int getIntrinsicHeight() {
      return this.mShapeState.mHeight;
   }

   public int getIntrinsicWidth() {
      return this.mShapeState.mWidth;
   }

   public int getOpacity() {
      byte var1;
      if (this.mShapeState.mOpaque) {
         var1 = -1;
      } else {
         var1 = -3;
      }

      return var1;
   }

   public boolean getPadding(Rect var1) {
      Rect var2 = this.mPadding;
      if (var2 != null) {
         var1.set(var2);
         return true;
      } else {
         return super.getPadding(var1);
      }
   }

   public ShapeState getShapeState() {
      return this.mShapeState;
   }

   public void intoBackground(View var1) {
      if (this.mShapeState.mStrokeDashGap > 0.0F || this.mShapeState.mShadowSize > 0) {
         var1.setLayerType(1, null);
      }

      var1.setBackground(this);
      if (VERSION.SDK_INT >= 17) {
         this.mLayoutDirection = var1.getLayoutDirection();
         if (VERSION.SDK_INT >= 23) {
            this.setLayoutDirection(this.mLayoutDirection);
         }
      }
   }

   public Drawable mutate() {
      if (!this.mMutated && super.mutate() == this) {
         ShapeState var1 = new ShapeState(this.mShapeState);
         this.mShapeState = var1;
         this.initializeWithState(var1);
         this.mMutated = true;
      }

      return this;
   }

   protected void onBoundsChange(Rect var1) {
      super.onBoundsChange(var1);
      this.mRingPath = null;
      this.mPathIsDirty = true;
      this.mRectIsDirty = true;
   }

   public boolean onLayoutDirectionChanged(int var1) {
      boolean var2;
      if (this.mShapeState.mShapeType == 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   protected boolean onLevelChange(int var1) {
      super.onLevelChange(var1);
      this.mRectIsDirty = true;
      this.mPathIsDirty = true;
      this.invalidateSelf();
      return true;
   }

   public void setAlpha(int var1) {
      if (var1 != this.mAlpha) {
         this.mAlpha = var1;
         this.invalidateSelf();
      }
   }

   public void setColorFilter(ColorFilter var1) {
      if (var1 != this.mColorFilter) {
         this.mColorFilter = var1;
         this.invalidateSelf();
      }
   }

   public void setDither(boolean var1) {
      if (var1 != this.mDither) {
         this.mDither = var1;
         this.invalidateSelf();
      }
   }

   public ShapeDrawable setGradientAngle(int var1) {
      var1 %= 360;
      if (var1 % 45 == 0) {
         if (var1 != 0) {
            if (var1 != 45) {
               if (var1 != 90) {
                  if (var1 != 135) {
                     if (var1 != 180) {
                        if (var1 != 225) {
                           if (var1 != 270) {
                              if (var1 == 315) {
                                 this.setGradientOrientation(ShapeGradientOrientation.TL_BR);
                              }
                           } else {
                              this.setGradientOrientation(ShapeGradientOrientation.TOP_BOTTOM);
                           }
                        } else {
                           this.setGradientOrientation(ShapeGradientOrientation.TR_BL);
                        }
                     } else {
                        this.setGradientOrientation(ShapeGradientOrientation.RIGHT_LEFT);
                     }
                  } else {
                     this.setGradientOrientation(ShapeGradientOrientation.BR_TL);
                  }
               } else {
                  this.setGradientOrientation(ShapeGradientOrientation.BOTTOM_TOP);
               }
            } else {
               this.setGradientOrientation(ShapeGradientOrientation.BL_TR);
            }
         } else {
            this.setGradientOrientation(ShapeGradientOrientation.LEFT_RIGHT);
         }
      }

      return this;
   }

   public ShapeDrawable setGradientCenter(float var1, float var2) {
      this.mShapeState.setGradientCenter(var1, var2);
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setGradientOrientation(ShapeGradientOrientation var1) {
      this.mShapeState.mGradientOrientation = var1;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setGradientRadius(float var1) {
      this.mShapeState.setGradientRadius(var1);
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setGradientType(int var1) {
      this.mShapeState.setGradientType(var1);
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setInnerRadius(int var1) {
      this.mShapeState.mInnerRadius = var1;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setInnerRadiusRatio(float var1) {
      this.mShapeState.mInnerRadiusRatio = var1;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setLineGravity(int var1) {
      this.mShapeState.mLineGravity = var1;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setPadding(Rect var1) {
      this.mPadding = var1;
      this.mPathIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setRadius(float var1) {
      this.mShapeState.setCornerRadius(var1);
      this.mPathIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setRadius(float var1, float var2, float var3, float var4) {
      if (var1 == var2 && var1 == var3 && var1 == var4) {
         return this.setRadius(var1);
      } else {
         this.mShapeState.setCornerRadii(new float[]{var1, var1, var2, var2, var4, var4, var3, var3});
         this.mPathIsDirty = true;
         this.invalidateSelf();
         return this;
      }
   }

   public ShapeDrawable setShadowColor(int var1) {
      this.mShapeState.setShadowColor(var1);
      this.mPathIsDirty = true;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setShadowOffsetX(int var1) {
      this.mShapeState.setShadowOffsetX(var1);
      this.mPathIsDirty = true;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setShadowOffsetY(int var1) {
      this.mShapeState.setShadowOffsetY(var1);
      this.mPathIsDirty = true;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setShadowSize(int var1) {
      this.mShapeState.setShadowSize(var1);
      this.mPathIsDirty = true;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setShape(int var1) {
      this.mRingPath = null;
      this.mShapeState.setShape(var1);
      this.mPathIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setSize(int var1, int var2) {
      this.mShapeState.setSize(var1, var2);
      this.mPathIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setSolidColor(int var1, int var2) {
      return this.setSolidColor(var1, var2);
   }

   public ShapeDrawable setSolidColor(int var1, int var2, int var3) {
      return this.setSolidColor(var1, var2, var3);
   }

   public ShapeDrawable setSolidColor(int... var1) {
      this.mShapeState.setSolidColor(var1);
      if (var1 == null) {
         this.mFillPaint.setColor(0);
      } else if (var1.length == 1) {
         this.mFillPaint.setColor(var1[0]);
         this.mFillPaint.clearShadowLayer();
      }

      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setStrokeColor(int var1, int var2) {
      return this.setStrokeColor(var1, var2);
   }

   public ShapeDrawable setStrokeColor(int var1, int var2, int var3) {
      return this.setStrokeColor(var1, var2, var3);
   }

   public ShapeDrawable setStrokeColor(int... var1) {
      this.mShapeState.setStrokeColor(var1);
      if (var1 == null) {
         this.mStrokePaint.setColor(0);
      } else if (var1.length == 1) {
         this.mStrokePaint.setColor(var1[0]);
         this.mStrokePaint.clearShadowLayer();
      }

      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setStrokeDash(float var1, float var2) {
      this.mShapeState.setStrokeDash(var1, var2);
      Paint var4 = this.mStrokePaint;
      DashPathEffect var3;
      if (var1 > 0.0F) {
         var3 = new DashPathEffect(new float[]{var1, var2}, 0.0F);
      } else {
         var3 = null;
      }

      var4.setPathEffect(var3);
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setStrokeWidth(int var1) {
      this.mShapeState.setStrokeWidth(var1);
      this.mStrokePaint.setStrokeWidth((float)var1);
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setThickness(int var1) {
      this.mShapeState.mThickness = var1;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setThicknessRatio(float var1) {
      this.mShapeState.mThicknessRatio = var1;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }

   public ShapeDrawable setUseLevel(boolean var1) {
      this.mShapeState.mUseLevel = var1;
      this.mRectIsDirty = true;
      this.invalidateSelf();
      return this;
   }
}
