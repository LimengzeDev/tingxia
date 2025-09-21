package com.lxj.xpopup.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Paint.Style;
import android.graphics.PorterDuff.Mode;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.lxj.xpopup.util.XPopupUtils;

public class BubbleLayout extends FrameLayout {
   boolean isLookPositionCenter;
   private int mArrowDownLeftRadius;
   private int mArrowDownRightRadius;
   private int mArrowTopLeftRadius;
   private int mArrowTopRightRadius;
   private int mBottom;
   private int mBubbleBgRes;
   private int mBubbleBorderColor;
   private Paint mBubbleBorderPaint;
   private int mBubbleBorderSize;
   private int mBubbleColor;
   private Bitmap mBubbleImageBg;
   private Paint mBubbleImageBgBeforePaint;
   private RectF mBubbleImageBgDstRectF;
   private Paint mBubbleImageBgPaint;
   private Rect mBubbleImageBgSrcRect;
   private int mBubblePadding;
   private int mBubbleRadius;
   private int mHeight;
   private int mLDR = -1;
   private int mLTR;
   private int mLeft;
   private BubbleLayout.Look mLook;
   private int mLookLength;
   private int mLookPosition;
   private int mLookWidth;
   private Paint mPaint;
   private Path mPath;
   private int mRDR;
   private int mRTR;
   private int mRight;
   private int mShadowColor;
   private int mShadowRadius;
   private int mShadowX;
   private int mShadowY;
   private int mTop;
   private int mWidth;

   public BubbleLayout(Context var1) {
      this(var1, null);
   }

   public BubbleLayout(Context var1, AttributeSet var2) {
      this(var1, var2, 0);
   }

   public BubbleLayout(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.mBubbleBgRes = -1;
      this.mBubbleImageBg = null;
      this.mBubbleImageBgDstRectF = new RectF();
      this.mBubbleImageBgSrcRect = new Rect();
      this.mBubbleImageBgPaint = new Paint(5);
      this.mBubbleImageBgBeforePaint = new Paint(5);
      this.mBubbleBorderColor = -16777216;
      this.mBubbleBorderSize = 0;
      this.mBubbleBorderPaint = new Paint(5);
      this.setLayerType(1, null);
      this.setWillNotDraw(false);
      this.initAttr();
      Paint var4 = new Paint(5);
      this.mPaint = var4;
      var4.setStyle(Style.FILL);
      this.mPath = new Path();
      this.mBubbleImageBgPaint.setXfermode(new PorterDuffXfermode(Mode.SRC_IN));
   }

   private void initAttr() {
      this.mLook = BubbleLayout.Look.BOTTOM;
      this.mLookPosition = 0;
      this.mLookWidth = XPopupUtils.dp2px(this.getContext(), 10.0F);
      this.mLookLength = XPopupUtils.dp2px(this.getContext(), 9.0F);
      this.mShadowRadius = 0;
      this.mShadowX = 0;
      this.mShadowY = 0;
      this.mBubbleRadius = XPopupUtils.dp2px(this.getContext(), 8.0F);
      this.mLTR = -1;
      this.mRTR = -1;
      this.mRDR = -1;
      this.mLDR = -1;
      this.mArrowTopLeftRadius = XPopupUtils.dp2px(this.getContext(), 3.0F);
      this.mArrowTopRightRadius = XPopupUtils.dp2px(this.getContext(), 3.0F);
      this.mArrowDownLeftRadius = XPopupUtils.dp2px(this.getContext(), 6.0F);
      this.mArrowDownRightRadius = XPopupUtils.dp2px(this.getContext(), 6.0F);
      this.mBubblePadding = XPopupUtils.dp2px(this.getContext(), 4.0F);
      this.mShadowColor = -12303292;
      this.mBubbleColor = Color.parseColor("#3b3c3d");
      this.mBubbleBorderColor = 0;
      this.mBubbleBorderSize = 0;
   }

   private void initData() {
      this.initPadding();
      if (this.isLookPositionCenter) {
         int var5;
         int var6;
         if (this.mLook != BubbleLayout.Look.LEFT && this.mLook != BubbleLayout.Look.RIGHT) {
            var6 = this.mWidth / 2;
            var5 = this.mLookWidth;
         } else {
            var6 = this.mHeight / 2;
            var5 = this.mLookLength;
         }

         this.mLookPosition = var6 - var5 / 2;
      }

      this.mPaint.setShadowLayer((float)this.mShadowRadius, (float)this.mShadowX, (float)this.mShadowY, this.mShadowColor);
      this.mBubbleBorderPaint.setColor(this.mBubbleBorderColor);
      this.mBubbleBorderPaint.setStrokeWidth((float)this.mBubbleBorderSize);
      this.mBubbleBorderPaint.setStyle(Style.STROKE);
      int var8 = this.mShadowRadius;
      int var41 = this.mShadowX;
      int var7 = 0;
      if (var41 < 0) {
         var41 = -var41;
      } else {
         var41 = 0;
      }

      int var70;
      if (this.mLook == BubbleLayout.Look.LEFT) {
         var70 = this.mLookLength;
      } else {
         var70 = 0;
      }

      this.mLeft = var8 + var41 + var70;
      var8 = this.mShadowRadius;
      var41 = this.mShadowY;
      if (var41 < 0) {
         var41 = -var41;
      } else {
         var41 = 0;
      }

      if (this.mLook == BubbleLayout.Look.TOP) {
         var70 = this.mLookLength;
      } else {
         var70 = 0;
      }

      this.mTop = var8 + var41 + var70;
      int var9 = this.mWidth;
      var8 = this.mShadowRadius;
      var41 = this.mShadowX;
      if (var41 > 0) {
         var41 = -var41;
      } else {
         var41 = 0;
      }

      if (this.mLook == BubbleLayout.Look.RIGHT) {
         var70 = this.mLookLength;
      } else {
         var70 = 0;
      }

      this.mRight = var9 - var8 + var41 - var70;
      var8 = this.mHeight;
      var9 = this.mShadowRadius;
      var41 = this.mShadowY;
      if (var41 > 0) {
         var41 = -var41;
      } else {
         var41 = 0;
      }

      var70 = var7;
      if (this.mLook == BubbleLayout.Look.BOTTOM) {
         var70 = this.mLookLength;
      }

      this.mBottom = var8 - var9 + var41 - var70;
      this.mPaint.setColor(this.mBubbleColor);
      this.mPath.reset();
      var70 = this.mLookPosition;
      var7 = this.mLookLength;
      var8 = this.mBottom;
      var41 = var70;
      if (var7 + var70 > var8) {
         var41 = var8 - this.mLookWidth;
      }

      var7 = Math.max(var41, this.mShadowRadius);
      var70 = this.mLookPosition;
      var9 = this.mLookLength;
      var8 = this.mRight;
      var41 = var70;
      if (var9 + var70 > var8) {
         var41 = var8 - this.mLookWidth;
      }

      var41 = Math.max(var41, this.mShadowRadius);
      var70 = <unrepresentable>.$SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[this.mLook.ordinal()];
      if (var70 != 1) {
         if (var70 != 2) {
            if (var70 != 3) {
               if (var70 == 4) {
                  var70 = this.getRTR();
                  var41 = this.mArrowDownLeftRadius;
                  if (var7 >= var70 + var41) {
                     this.mPath.moveTo((float)this.mRight, (float)(var7 - var41));
                     Path var10 = this.mPath;
                     var70 = this.mArrowDownLeftRadius;
                     float var2 = (float)var70;
                     var41 = this.mLookLength;
                     float var1 = (float)var41;
                     var8 = this.mLookWidth;
                     float var4 = (float)var8 / 2.0F;
                     float var3 = (float)this.mArrowTopLeftRadius;
                     var10.rCubicTo(0.0F, var2, var1, (float)var70 + (var4 - var3), (float)var41, (float)var8 / 2.0F + (float)var70);
                  } else {
                     this.mPath.moveTo((float)(this.mRight + this.mLookLength), (float)var7 + (float)this.mLookWidth / 2.0F);
                  }

                  var9 = this.mLookWidth;
                  var70 = this.mBottom;
                  var8 = this.getRDR();
                  var41 = this.mArrowDownRightRadius;
                  if (var9 + var7 < var70 - var8 - var41) {
                     Path var140 = this.mPath;
                     float var28 = (float)this.mArrowTopRightRadius;
                     var8 = this.mLookLength;
                     float var11 = (float)(-var8);
                     var70 = this.mLookWidth;
                     var140.rCubicTo(0.0F, var28, var11, (float)var70 / 2.0F, (float)(-var8), (float)var70 / 2.0F + (float)var41);
                     this.mPath.lineTo((float)this.mRight, (float)(this.mBottom - this.getRDR()));
                  }

                  Path var141 = this.mPath;
                  var41 = this.mRight;
                  var141.quadTo((float)var41, (float)this.mBottom, (float)(var41 - this.getRDR()), (float)this.mBottom);
                  this.mPath.lineTo((float)(this.mLeft + this.getLDR()), (float)this.mBottom);
                  var141 = this.mPath;
                  var41 = this.mLeft;
                  float var12 = (float)var41;
                  var70 = this.mBottom;
                  var141.quadTo(var12, (float)var70, (float)var41, (float)(var70 - this.getLDR()));
                  this.mPath.lineTo((float)this.mLeft, (float)(this.mTop + this.getLTR()));
                  var141 = this.mPath;
                  var41 = this.mLeft;
                  var141.quadTo((float)var41, (float)this.mTop, (float)(var41 + this.getLTR()), (float)this.mTop);
                  this.mPath.lineTo((float)(this.mRight - this.getRTR()), (float)this.mTop);
                  if (var7 >= this.getRTR() + this.mArrowDownLeftRadius) {
                     var141 = this.mPath;
                     var41 = this.mRight;
                     var12 = (float)var41;
                     var70 = this.mTop;
                     var141.quadTo(var12, (float)var70, (float)var41, (float)(var70 + this.getRTR()));
                  } else {
                     var141 = this.mPath;
                     var41 = this.mRight;
                     var141.quadTo((float)var41, (float)this.mTop, (float)(var41 + this.mLookLength), (float)var7 + (float)this.mLookWidth / 2.0F);
                  }
               }
            } else {
               var41 = this.getLTR();
               var70 = this.mArrowDownRightRadius;
               if (var7 >= var41 + var70) {
                  this.mPath.moveTo((float)this.mLeft, (float)(var7 - var70));
                  Path var146 = this.mPath;
                  var41 = this.mArrowDownRightRadius;
                  float var14 = (float)var41;
                  var8 = this.mLookLength;
                  float var38 = (float)(-var8);
                  var70 = this.mLookWidth;
                  float var29 = (float)var70 / 2.0F;
                  float var35 = (float)this.mArrowTopRightRadius;
                  var146.rCubicTo(0.0F, var14, var38, (float)var41 + (var29 - var35), (float)(-var8), (float)var70 / 2.0F + (float)var41);
               } else {
                  this.mPath.moveTo((float)(this.mLeft - this.mLookLength), (float)var7 + (float)this.mLookWidth / 2.0F);
               }

               var70 = this.mLookWidth;
               var9 = this.mBottom;
               var8 = this.getLDR();
               var41 = this.mArrowDownLeftRadius;
               if (var70 + var7 < var9 - var8 - var41) {
                  Path var147 = this.mPath;
                  float var15 = (float)this.mArrowTopLeftRadius;
                  var8 = this.mLookLength;
                  float var30 = (float)var8;
                  var70 = this.mLookWidth;
                  var147.rCubicTo(0.0F, var15, var30, (float)var70 / 2.0F, (float)var8, (float)var70 / 2.0F + (float)var41);
                  this.mPath.lineTo((float)this.mLeft, (float)(this.mBottom - this.getLDR()));
               }

               Path var148 = this.mPath;
               var41 = this.mLeft;
               var148.quadTo((float)var41, (float)this.mBottom, (float)(var41 + this.getLDR()), (float)this.mBottom);
               this.mPath.lineTo((float)(this.mRight - this.getRDR()), (float)this.mBottom);
               var148 = this.mPath;
               var70 = this.mRight;
               float var16 = (float)var70;
               var41 = this.mBottom;
               var148.quadTo(var16, (float)var41, (float)var70, (float)(var41 - this.getRDR()));
               this.mPath.lineTo((float)this.mRight, (float)(this.mTop + this.getRTR()));
               var148 = this.mPath;
               var41 = this.mRight;
               var148.quadTo((float)var41, (float)this.mTop, (float)(var41 - this.getRTR()), (float)this.mTop);
               this.mPath.lineTo((float)(this.mLeft + this.getLTR()), (float)this.mTop);
               if (var7 >= this.getLTR() + this.mArrowDownRightRadius) {
                  var148 = this.mPath;
                  var70 = this.mLeft;
                  var16 = (float)var70;
                  var41 = this.mTop;
                  var148.quadTo(var16, (float)var41, (float)var70, (float)(var41 + this.getLTR()));
               } else {
                  var148 = this.mPath;
                  var41 = this.mLeft;
                  var148.quadTo((float)var41, (float)this.mTop, (float)(var41 - this.mLookLength), (float)var7 + (float)this.mLookWidth / 2.0F);
               }
            }
         } else {
            var70 = this.getLTR();
            var7 = this.mArrowDownLeftRadius;
            if (var41 >= var70 + var7) {
               this.mPath.moveTo((float)(var41 - var7), (float)this.mTop);
               Path var153 = this.mPath;
               var8 = this.mArrowDownLeftRadius;
               float var36 = (float)var8;
               var70 = this.mLookWidth;
               float var31 = (float)var70 / 2.0F;
               float var39 = (float)this.mArrowTopLeftRadius;
               float var18 = (float)var8;
               var7 = this.mLookLength;
               var153.rCubicTo(var36, 0.0F, var31 - var39 + var18, (float)(-var7), (float)var70 / 2.0F + (float)var8, (float)(-var7));
            } else {
               this.mPath.moveTo((float)var41 + (float)this.mLookWidth / 2.0F, (float)(this.mTop - this.mLookLength));
            }

            var9 = this.mLookWidth;
            var7 = this.mRight;
            var8 = this.getRTR();
            var70 = this.mArrowDownRightRadius;
            if (var9 + var41 < var7 - var8 - var70) {
               Path var154 = this.mPath;
               float var19 = (float)this.mArrowTopRightRadius;
               var8 = this.mLookWidth;
               float var32 = (float)var8 / 2.0F;
               var7 = this.mLookLength;
               var154.rCubicTo(var19, 0.0F, var32, (float)var7, (float)var8 / 2.0F + (float)var70, (float)var7);
               this.mPath.lineTo((float)(this.mRight - this.getRTR()), (float)this.mTop);
            }

            Path var155 = this.mPath;
            var7 = this.mRight;
            float var20 = (float)var7;
            var70 = this.mTop;
            var155.quadTo(var20, (float)var70, (float)var7, (float)(var70 + this.getRTR()));
            this.mPath.lineTo((float)this.mRight, (float)(this.mBottom - this.getRDR()));
            var155 = this.mPath;
            var70 = this.mRight;
            var155.quadTo((float)var70, (float)this.mBottom, (float)(var70 - this.getRDR()), (float)this.mBottom);
            this.mPath.lineTo((float)(this.mLeft + this.getLDR()), (float)this.mBottom);
            var155 = this.mPath;
            var70 = this.mLeft;
            var20 = (float)var70;
            var7 = this.mBottom;
            var155.quadTo(var20, (float)var7, (float)var70, (float)(var7 - this.getLDR()));
            this.mPath.lineTo((float)this.mLeft, (float)(this.mTop + this.getLTR()));
            if (var41 >= this.getLTR() + this.mArrowDownLeftRadius) {
               var155 = this.mPath;
               var41 = this.mLeft;
               var155.quadTo((float)var41, (float)this.mTop, (float)(var41 + this.getLTR()), (float)this.mTop);
            } else {
               var155 = this.mPath;
               var20 = (float)this.mLeft;
               var70 = this.mTop;
               var155.quadTo(var20, (float)var70, (float)var41 + (float)this.mLookWidth / 2.0F, (float)(var70 - this.mLookLength));
            }
         }
      } else {
         var7 = this.getLDR();
         var70 = this.mArrowDownRightRadius;
         if (var41 >= var7 + var70) {
            this.mPath.moveTo((float)(var41 - var70), (float)this.mBottom);
            Path var160 = this.mPath;
            var7 = this.mArrowDownRightRadius;
            float var40 = (float)var7;
            var8 = this.mLookWidth;
            float var37 = (float)var8 / 2.0F;
            float var23 = (float)this.mArrowTopRightRadius;
            float var33 = (float)var7;
            var70 = this.mLookLength;
            var160.rCubicTo(var40, 0.0F, var37 - var23 + var33, (float)var70, (float)var8 / 2.0F + (float)var7, (float)var70);
         } else {
            this.mPath.moveTo((float)var41 + (float)this.mLookWidth / 2.0F, (float)(this.mBottom + this.mLookLength));
         }

         var9 = this.mLookWidth;
         var7 = this.mRight;
         var8 = this.getRDR();
         var70 = this.mArrowDownLeftRadius;
         if (var9 + var41 < var7 - var8 - var70) {
            Path var161 = this.mPath;
            float var24 = (float)this.mArrowTopLeftRadius;
            var7 = this.mLookWidth;
            float var34 = (float)var7 / 2.0F;
            var8 = this.mLookLength;
            var161.rCubicTo(var24, 0.0F, var34, (float)(-var8), (float)var7 / 2.0F + (float)var70, (float)(-var8));
            this.mPath.lineTo((float)(this.mRight - this.getRDR()), (float)this.mBottom);
         }

         Path var162 = this.mPath;
         var7 = this.mRight;
         float var25 = (float)var7;
         var70 = this.mBottom;
         var162.quadTo(var25, (float)var70, (float)var7, (float)(var70 - this.getRDR()));
         this.mPath.lineTo((float)this.mRight, (float)(this.mTop + this.getRTR()));
         var162 = this.mPath;
         var70 = this.mRight;
         var162.quadTo((float)var70, (float)this.mTop, (float)(var70 - this.getRTR()), (float)this.mTop);
         this.mPath.lineTo((float)(this.mLeft + this.getLTR()), (float)this.mTop);
         var162 = this.mPath;
         var7 = this.mLeft;
         var25 = (float)var7;
         var70 = this.mTop;
         var162.quadTo(var25, (float)var70, (float)var7, (float)(var70 + this.getLTR()));
         this.mPath.lineTo((float)this.mLeft, (float)(this.mBottom - this.getLDR()));
         if (var41 >= this.getLDR() + this.mArrowDownRightRadius) {
            var162 = this.mPath;
            var41 = this.mLeft;
            var162.quadTo((float)var41, (float)this.mBottom, (float)(var41 + this.getLDR()), (float)this.mBottom);
         } else {
            var162 = this.mPath;
            var25 = (float)this.mLeft;
            var70 = this.mBottom;
            var162.quadTo(var25, (float)var70, (float)var41 + (float)this.mLookWidth / 2.0F, (float)(var70 + this.mLookLength));
         }
      }

      this.mPath.close();
   }

   public int getArrowDownLeftRadius() {
      return this.mArrowDownLeftRadius;
   }

   public int getArrowDownRightRadius() {
      return this.mArrowDownRightRadius;
   }

   public int getArrowTopLeftRadius() {
      return this.mArrowTopLeftRadius;
   }

   public int getArrowTopRightRadius() {
      return this.mArrowTopRightRadius;
   }

   public int getBubbleColor() {
      return this.mBubbleColor;
   }

   public int getBubbleRadius() {
      return this.mBubbleRadius;
   }

   public int getLDR() {
      int var2 = this.mLDR;
      int var1 = var2;
      if (var2 == -1) {
         var1 = this.mBubbleRadius;
      }

      return var1;
   }

   public int getLTR() {
      int var2 = this.mLTR;
      int var1 = var2;
      if (var2 == -1) {
         var1 = this.mBubbleRadius;
      }

      return var1;
   }

   public BubbleLayout.Look getLook() {
      return this.mLook;
   }

   public int getLookLength() {
      return this.mLookLength;
   }

   public int getLookPosition() {
      return this.mLookPosition;
   }

   public int getLookWidth() {
      return this.mLookWidth;
   }

   public Paint getPaint() {
      return this.mPaint;
   }

   public Path getPath() {
      return this.mPath;
   }

   public int getRDR() {
      int var2 = this.mRDR;
      int var1 = var2;
      if (var2 == -1) {
         var1 = this.mBubbleRadius;
      }

      return var1;
   }

   public int getRTR() {
      int var2 = this.mRTR;
      int var1 = var2;
      if (var2 == -1) {
         var1 = this.mBubbleRadius;
      }

      return var1;
   }

   public int getShadowColor() {
      return this.mShadowColor;
   }

   public int getShadowRadius() {
      return this.mShadowRadius;
   }

   public int getShadowX() {
      return this.mShadowX;
   }

   public int getShadowY() {
      return this.mShadowY;
   }

   public void initPadding() {
      int var2 = this.mBubblePadding + this.mShadowRadius;
      int var1 = <unrepresentable>.$SwitchMap$com$lxj$xpopup$widget$BubbleLayout$Look[this.mLook.ordinal()];
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 != 3) {
               if (var1 == 4) {
                  this.setPadding(var2, var2, this.mLookLength + var2 + this.mShadowX, this.mShadowY + var2);
               }
            } else {
               this.setPadding(this.mLookLength + var2, var2, this.mShadowX + var2, this.mShadowY + var2);
            }
         } else {
            this.setPadding(var2, this.mLookLength + var2, this.mShadowX + var2, this.mShadowY + var2);
         }
      } else {
         this.setPadding(var2, var2, this.mShadowX + var2, this.mLookLength + var2 + this.mShadowY);
      }
   }

   public void invalidate() {
      this.initData();
      super.invalidate();
   }

   protected void onDraw(Canvas var1) {
      super.onDraw(var1);
      var1.drawPath(this.mPath, this.mPaint);
      if (this.mBubbleImageBg != null) {
         this.mPath.computeBounds(this.mBubbleImageBgDstRectF, true);
         int var3 = var1.saveLayer(this.mBubbleImageBgDstRectF, null, 31);
         var1.drawPath(this.mPath, this.mBubbleImageBgBeforePaint);
         float var2 = this.mBubbleImageBgDstRectF.width() / this.mBubbleImageBgDstRectF.height();
         if (var2 > (float)this.mBubbleImageBg.getWidth() * 1.0F / (float)this.mBubbleImageBg.getHeight()) {
            int var4 = (int)(((float)this.mBubbleImageBg.getHeight() - (float)this.mBubbleImageBg.getWidth() / var2) / 2.0F);
            int var5 = (int)((float)this.mBubbleImageBg.getWidth() / var2);
            this.mBubbleImageBgSrcRect.set(0, var4, this.mBubbleImageBg.getWidth(), var5 + var4);
         } else {
            int var6 = (int)(((float)this.mBubbleImageBg.getWidth() - (float)this.mBubbleImageBg.getHeight() * var2) / 2.0F);
            int var7 = (int)((float)this.mBubbleImageBg.getHeight() * var2);
            this.mBubbleImageBgSrcRect.set(var6, 0, var7 + var6, this.mBubbleImageBg.getHeight());
         }

         var1.drawBitmap(this.mBubbleImageBg, this.mBubbleImageBgSrcRect, this.mBubbleImageBgDstRectF, this.mBubbleImageBgPaint);
         var1.restoreToCount(var3);
      }

      if (this.mBubbleBorderSize != 0) {
         var1.drawPath(this.mPath, this.mBubbleBorderPaint);
      }
   }

   public void onRestoreInstanceState(Parcelable var1) {
      if (var1 instanceof Bundle) {
         Bundle var3 = (Bundle)var1;
         this.mLookPosition = var3.getInt("mLookPosition");
         this.mLookWidth = var3.getInt("mLookWidth");
         this.mLookLength = var3.getInt("mLookLength");
         this.mShadowColor = var3.getInt("mShadowColor");
         this.mShadowRadius = var3.getInt("mShadowRadius");
         this.mShadowX = var3.getInt("mShadowX");
         this.mShadowY = var3.getInt("mShadowY");
         this.mBubbleRadius = var3.getInt("mBubbleRadius");
         this.mLTR = var3.getInt("mLTR");
         this.mRTR = var3.getInt("mRTR");
         this.mRDR = var3.getInt("mRDR");
         this.mLDR = var3.getInt("mLDR");
         this.mBubblePadding = var3.getInt("mBubblePadding");
         this.mArrowTopLeftRadius = var3.getInt("mArrowTopLeftRadius");
         this.mArrowTopRightRadius = var3.getInt("mArrowTopRightRadius");
         this.mArrowDownLeftRadius = var3.getInt("mArrowDownLeftRadius");
         this.mArrowDownRightRadius = var3.getInt("mArrowDownRightRadius");
         this.mWidth = var3.getInt("mWidth");
         this.mHeight = var3.getInt("mHeight");
         this.mLeft = var3.getInt("mLeft");
         this.mTop = var3.getInt("mTop");
         this.mRight = var3.getInt("mRight");
         this.mBottom = var3.getInt("mBottom");
         int var2 = var3.getInt("mBubbleBgRes");
         this.mBubbleBgRes = var2;
         if (var2 != -1) {
            this.mBubbleImageBg = BitmapFactory.decodeResource(this.getResources(), this.mBubbleBgRes);
         }

         this.mBubbleBorderSize = var3.getInt("mBubbleBorderSize");
         this.mBubbleBorderColor = var3.getInt("mBubbleBorderColor");
         super.onRestoreInstanceState(var3.getParcelable("instanceState"));
      } else {
         super.onRestoreInstanceState(var1);
      }
   }

   public Parcelable onSaveInstanceState() {
      Bundle var1 = new Bundle();
      var1.putParcelable("instanceState", super.onSaveInstanceState());
      var1.putInt("mLookPosition", this.mLookPosition);
      var1.putInt("mLookWidth", this.mLookWidth);
      var1.putInt("mLookLength", this.mLookLength);
      var1.putInt("mShadowColor", this.mShadowColor);
      var1.putInt("mShadowRadius", this.mShadowRadius);
      var1.putInt("mShadowX", this.mShadowX);
      var1.putInt("mShadowY", this.mShadowY);
      var1.putInt("mBubbleRadius", this.mBubbleRadius);
      var1.putInt("mLTR", this.mLTR);
      var1.putInt("mRTR", this.mRTR);
      var1.putInt("mRDR", this.mRDR);
      var1.putInt("mLDR", this.mLDR);
      var1.putInt("mBubblePadding", this.mBubblePadding);
      var1.putInt("mArrowTopLeftRadius", this.mArrowTopLeftRadius);
      var1.putInt("mArrowTopRightRadius", this.mArrowTopRightRadius);
      var1.putInt("mArrowDownLeftRadius", this.mArrowDownLeftRadius);
      var1.putInt("mArrowDownRightRadius", this.mArrowDownRightRadius);
      var1.putInt("mWidth", this.mWidth);
      var1.putInt("mHeight", this.mHeight);
      var1.putInt("mLeft", this.mLeft);
      var1.putInt("mTop", this.mTop);
      var1.putInt("mRight", this.mRight);
      var1.putInt("mBottom", this.mBottom);
      var1.putInt("mBubbleBgRes", this.mBubbleBgRes);
      var1.putInt("mBubbleBorderColor", this.mBubbleBorderColor);
      var1.putInt("mBubbleBorderSize", this.mBubbleBorderSize);
      return var1;
   }

   protected void onSizeChanged(int var1, int var2, int var3, int var4) {
      super.onSizeChanged(var1, var2, var3, var4);
      this.mWidth = var1;
      this.mHeight = var2;
      this.initData();
   }

   public void postInvalidate() {
      this.initData();
      super.postInvalidate();
   }

   public void setArrowDownLeftRadius(int var1) {
      this.mArrowDownLeftRadius = var1;
   }

   public void setArrowDownRightRadius(int var1) {
      this.mArrowDownRightRadius = var1;
   }

   public void setArrowTopLeftRadius(int var1) {
      this.mArrowTopLeftRadius = var1;
   }

   public void setArrowTopRightRadius(int var1) {
      this.mArrowTopRightRadius = var1;
   }

   public void setBubbleBorderColor(int var1) {
      this.mBubbleBorderColor = var1;
   }

   public void setBubbleBorderSize(int var1) {
      this.mBubbleBorderSize = var1;
   }

   public void setBubbleColor(int var1) {
      this.mBubbleColor = var1;
   }

   public void setBubbleImageBg(Bitmap var1) {
      this.mBubbleImageBg = var1;
   }

   public void setBubbleImageBgRes(int var1) {
      this.mBubbleImageBg = BitmapFactory.decodeResource(this.getResources(), var1);
   }

   public void setBubblePadding(int var1) {
      this.mBubblePadding = var1;
   }

   public void setBubbleRadius(int var1) {
      this.mBubbleRadius = var1;
   }

   public void setLDR(int var1) {
      this.mLDR = var1;
   }

   public void setLTR(int var1) {
      this.mLTR = var1;
   }

   public void setLook(BubbleLayout.Look var1) {
      this.mLook = var1;
      this.initPadding();
   }

   public void setLookLength(int var1) {
      this.mLookLength = var1;
      this.initPadding();
   }

   public void setLookPosition(int var1) {
      this.mLookPosition = var1;
   }

   public void setLookPositionCenter(boolean var1) {
      this.isLookPositionCenter = var1;
   }

   public void setLookWidth(int var1) {
      this.mLookWidth = var1;
   }

   public void setRDR(int var1) {
      this.mRDR = var1;
   }

   public void setRTR(int var1) {
      this.mRTR = var1;
   }

   public void setShadowColor(int var1) {
      this.mShadowColor = var1;
   }

   public void setShadowRadius(int var1) {
      this.mShadowRadius = var1;
   }

   public void setShadowX(int var1) {
      this.mShadowX = var1;
   }

   public void setShadowY(int var1) {
      this.mShadowY = var1;
   }

   public static enum Look {
      BOTTOM,
      LEFT,
      RIGHT,
      TOP;

      private static final BubbleLayout.Look[] $VALUES;
      int value;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         BubbleLayout.Look var3 = new BubbleLayout.Look(1);
         LEFT = var3;
         BubbleLayout.Look var2 = new BubbleLayout.Look(2);
         TOP = var2;
         BubbleLayout.Look var1 = new BubbleLayout.Look(3);
         RIGHT = var1;
         BubbleLayout.Look var0 = new BubbleLayout.Look(4);
         BOTTOM = var0;
         $VALUES = new BubbleLayout.Look[]{var3, var2, var1, var0};
      }

      private Look(int var3) {
         this.value = var3;
      }

      public static BubbleLayout.Look getType(int var0) {
         BubbleLayout.Look var1 = BOTTOM;
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 == 3) {
                  var1 = RIGHT;
               }
            } else {
               var1 = TOP;
            }
         } else {
            var1 = LEFT;
         }

         return var1;
      }
   }
}
