package com.google.android.exoplayer2.ui;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.Paint.Join;
import android.graphics.Paint.Style;
import android.text.SpannableStringBuilder;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

final class SubtitlePainter {
   private static final float INNER_PADDING_RATIO = 0.125F;
   private static final String TAG = "SubtitlePainter";
   private int backgroundColor;
   private final Paint bitmapPaint;
   private Rect bitmapRect;
   private float bottomPaddingFraction;
   private Bitmap cueBitmap;
   private float cueBitmapHeight;
   private float cueLine;
   private int cueLineAnchor;
   private int cueLineType;
   private float cuePosition;
   private int cuePositionAnchor;
   private float cueSize;
   private CharSequence cueText;
   private Alignment cueTextAlignment;
   private float cueTextSizePx;
   private float defaultTextSizePx;
   private int edgeColor;
   private StaticLayout edgeLayout;
   private int edgeType;
   private int foregroundColor;
   private final float outlineWidth;
   private int parentBottom;
   private int parentLeft;
   private int parentRight;
   private int parentTop;
   private final float shadowOffset;
   private final float shadowRadius;
   private final float spacingAdd;
   private final float spacingMult;
   private StaticLayout textLayout;
   private int textLeft;
   private int textPaddingX;
   private final TextPaint textPaint;
   private int textTop;
   private int windowColor;
   private final Paint windowPaint;

   public SubtitlePainter(Context var1) {
      TypedArray var3 = var1.obtainStyledAttributes(null, new int[]{16843287, 16843288}, 0, 0);
      this.spacingAdd = (float)var3.getDimensionPixelSize(0, 0);
      this.spacingMult = var3.getFloat(1, 1.0F);
      var3.recycle();
      float var2 = (float)Math.round((float)var1.getResources().getDisplayMetrics().densityDpi * 2.0F / 160.0F);
      this.outlineWidth = var2;
      this.shadowRadius = var2;
      this.shadowOffset = var2;
      TextPaint var4 = new TextPaint();
      this.textPaint = var4;
      var4.setAntiAlias(true);
      var4.setSubpixelText(true);
      Paint var5 = new Paint();
      this.windowPaint = var5;
      var5.setAntiAlias(true);
      var5.setStyle(Style.FILL);
      Paint var6 = new Paint();
      this.bitmapPaint = var6;
      var6.setAntiAlias(true);
      var6.setFilterBitmap(true);
   }

   private static boolean areCharSequencesEqual(CharSequence var0, CharSequence var1) {
      boolean var2;
      if (var0 == var1 || var0 != null && var0.equals(var1)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   @RequiresNonNull({"cueBitmap", "bitmapRect"})
   private void drawBitmapLayout(Canvas var1) {
      var1.drawBitmap(this.cueBitmap, null, this.bitmapRect, this.bitmapPaint);
   }

   private void drawLayout(Canvas var1, boolean var2) {
      if (var2) {
         this.drawTextLayout(var1);
      } else {
         Assertions.checkNotNull(this.bitmapRect);
         Assertions.checkNotNull(this.cueBitmap);
         this.drawBitmapLayout(var1);
      }
   }

   private void drawTextLayout(Canvas var1) {
      StaticLayout var9 = this.textLayout;
      StaticLayout var11 = this.edgeLayout;
      if (var9 != null && var11 != null) {
         int var8 = var1.save();
         var1.translate((float)this.textLeft, (float)this.textTop);
         if (Color.alpha(this.windowColor) > 0) {
            this.windowPaint.setColor(this.windowColor);
            var1.drawRect((float)(-this.textPaddingX), 0.0F, (float)(var9.getWidth() + this.textPaddingX), (float)var9.getHeight(), this.windowPaint);
         }

         int var6 = this.edgeType;
         boolean var5 = true;
         if (var6 == 1) {
            this.textPaint.setStrokeJoin(Join.ROUND);
            this.textPaint.setStrokeWidth(this.outlineWidth);
            this.textPaint.setColor(this.edgeColor);
            this.textPaint.setStyle(Style.FILL_AND_STROKE);
            var11.draw(var1);
         } else if (var6 == 2) {
            TextPaint var15 = this.textPaint;
            float var13 = this.shadowRadius;
            float var12 = this.shadowOffset;
            var15.setShadowLayer(var13, var12, var12, this.edgeColor);
         } else if (var6 == 3 || var6 == 4) {
            if (var6 != 3) {
               var5 = false;
            }

            int var7 = -1;
            if (var5) {
               var6 = -1;
            } else {
               var6 = this.edgeColor;
            }

            if (var5) {
               var7 = this.edgeColor;
            }

            float var3 = this.shadowRadius / 2.0F;
            this.textPaint.setColor(this.foregroundColor);
            this.textPaint.setStyle(Style.FILL);
            TextPaint var10 = this.textPaint;
            float var2 = this.shadowRadius;
            float var4 = -var3;
            var10.setShadowLayer(var2, var4, var4, var6);
            var11.draw(var1);
            this.textPaint.setShadowLayer(this.shadowRadius, var3, var3, var7);
         }

         this.textPaint.setColor(this.foregroundColor);
         this.textPaint.setStyle(Style.FILL);
         var9.draw(var1);
         this.textPaint.setShadowLayer(0.0F, 0.0F, 0.0F, 0);
         var1.restoreToCount(var8);
      }
   }

   @RequiresNonNull({"cueBitmap"})
   private void setupBitmapLayout() {
      Bitmap var9 = this.cueBitmap;
      int var6 = this.parentRight;
      int var7 = this.parentLeft;
      int var5 = this.parentBottom;
      int var8 = this.parentTop;
      float var1 = (float)var7;
      float var4 = (float)(var6 - var7);
      float var3 = var1 + this.cuePosition * var4;
      float var2 = (float)var8;
      var1 = (float)(var5 - var8);
      var2 += this.cueLine * var1;
      var6 = Math.round(var4 * this.cueSize);
      var4 = this.cueBitmapHeight;
      if (var4 != -Float.MAX_VALUE) {
         var5 = Math.round(var1 * var4);
      } else {
         var5 = Math.round((float)var6 * ((float)var9.getHeight() / (float)var9.getWidth()));
      }

      label29: {
         var7 = this.cuePositionAnchor;
         if (var7 == 2) {
            var1 = (float)var6;
         } else {
            var1 = var3;
            if (var7 != 1) {
               break label29;
            }

            var1 = (float)(var6 / 2);
         }

         var1 = var3 - var1;
      }

      label23: {
         var7 = Math.round(var1);
         var8 = this.cueLineAnchor;
         if (var8 == 2) {
            var1 = (float)var5;
         } else {
            var1 = var2;
            if (var8 != 1) {
               break label23;
            }

            var1 = (float)(var5 / 2);
         }

         var1 = var2 - var1;
      }

      var8 = Math.round(var1);
      this.bitmapRect = new Rect(var7, var8, var6 + var7, var5 + var8);
   }

   @RequiresNonNull({"cueText"})
   private void setupTextLayout() {
      CharSequence var11 = this.cueText;
      SpannableStringBuilder var38;
      if (var11 instanceof SpannableStringBuilder) {
         var38 = (SpannableStringBuilder)var11;
      } else {
         var38 = new SpannableStringBuilder(this.cueText);
      }

      int var8 = this.parentRight - this.parentLeft;
      int var7 = this.parentBottom - this.parentTop;
      this.textPaint.setTextSize(this.defaultTextSizePx);
      int var6 = (int)(this.defaultTextSizePx * 0.125F + 0.5F);
      int var9 = var6 * 2;
      int var3 = var8 - var9;
      float var1 = this.cueSize;
      int var2 = var3;
      if (var1 != -Float.MAX_VALUE) {
         var2 = (int)((float)var3 * var1);
      }

      var3 = var2;
      if (var2 <= 0) {
         Log.w("SubtitlePainter", "Skipped drawing subtitle cue (insufficient space)");
      } else {
         if (this.cueTextSizePx > 0.0F) {
            var38.setSpan(new AbsoluteSizeSpan((int)this.cueTextSizePx), 0, var38.length(), 16711680);
         }

         SpannableStringBuilder var14 = new SpannableStringBuilder(var38);
         if (this.edgeType == 1) {
            ForegroundColorSpan[] var12 = (ForegroundColorSpan[])var14.getSpans(0, var14.length(), ForegroundColorSpan.class);
            int var4 = var12.length;

            for (int var18 = 0; var18 < var4; var18++) {
               var14.removeSpan(var12[var18]);
            }
         }

         if (Color.alpha(this.backgroundColor) > 0) {
            var2 = this.edgeType;
            if (var2 != 0 && var2 != 2) {
               var14.setSpan(new BackgroundColorSpan(this.backgroundColor), 0, var14.length(), 16711680);
            } else {
               var38.setSpan(new BackgroundColorSpan(this.backgroundColor), 0, var38.length(), 16711680);
            }
         }

         Alignment var13 = this.cueTextAlignment;
         Alignment var39 = var13;
         if (var13 == null) {
            var39 = Alignment.ALIGN_CENTER;
         }

         StaticLayout var40 = new StaticLayout(var38, this.textPaint, var2, var39, this.spacingMult, this.spacingAdd, true);
         this.textLayout = var40;
         int var5 = var40.getHeight();
         int var10 = this.textLayout.getLineCount();
         var2 = 0;

         for (int var31 = 0; var31 < var10; var31++) {
            var2 = Math.max((int)Math.ceil((double)this.textLayout.getLineWidth(var31)), var2);
         }

         if (this.cueSize == -Float.MAX_VALUE || var2 >= var2) {
            var3 = var2;
         }

         var3 += var9;
         var1 = this.cuePosition;
         int var33;
         if (var1 != -Float.MAX_VALUE) {
            var2 = Math.round((float)var8 * var1);
            var33 = this.parentLeft;
            var2 += var33;
            var8 = this.cuePositionAnchor;
            if (var8 != 1) {
               if (var8 == 2) {
                  var2 -= var3;
               }
            } else {
               var2 = (var2 * 2 - var3) / 2;
            }

            var33 = Math.max(var2, var33);
            var2 = Math.min(var3 + var33, this.parentRight);
         } else {
            var33 = (var8 - var3) / 2 + this.parentLeft;
            var2 = var33 + var3;
         }

         var8 = var2 - var33;
         if (var8 <= 0) {
            Log.w("SubtitlePainter", "Skipped drawing subtitle cue (invalid horizontal positioning)");
         } else {
            var1 = this.cueLine;
            if (var1 != -Float.MAX_VALUE) {
               label78: {
                  if (this.cueLineType == 0) {
                     var3 = Math.round((float)var7 * var1) + this.parentTop;
                     var7 = this.cueLineAnchor;
                     if (var7 != 2) {
                        var2 = var3;
                        if (var7 == 1) {
                           var2 = (var3 * 2 - var5) / 2;
                        }
                        break label78;
                     }
                  } else {
                     var2 = this.textLayout.getLineBottom(0) - this.textLayout.getLineTop(0);
                     var1 = this.cueLine;
                     if (var1 >= 0.0F) {
                        var2 = Math.round(var1 * (float)var2) + this.parentTop;
                        break label78;
                     }

                     var3 = Math.round((var1 + 1.0F) * (float)var2) + this.parentBottom;
                  }

                  var2 = var3 - var5;
               }

               var3 = this.parentBottom;
               if (var2 + var5 > var3) {
                  var3 -= var5;
               } else {
                  var5 = this.parentTop;
                  var3 = var2;
                  if (var2 < var5) {
                     var3 = var5;
                  }
               }
            } else {
               var3 = this.parentBottom - var5 - (int)((float)var7 * this.bottomPaddingFraction);
            }

            this.textLayout = new StaticLayout(var38, this.textPaint, var8, var39, this.spacingMult, this.spacingAdd, true);
            this.edgeLayout = new StaticLayout(var14, this.textPaint, var8, var39, this.spacingMult, this.spacingAdd, true);
            this.textLeft = var33;
            this.textTop = var3;
            this.textPaddingX = var6;
         }
      }
   }

   public void draw(Cue var1, CaptionStyleCompat var2, float var3, float var4, float var5, Canvas var6, int var7, int var8, int var9, int var10) {
      boolean var12;
      if (var1.bitmap == null) {
         var12 = true;
      } else {
         var12 = false;
      }

      int var11 = -16777216;
      if (var12) {
         if (TextUtils.isEmpty(var1.text)) {
            return;
         }

         if (var1.windowColorSet) {
            var11 = var1.windowColor;
         } else {
            var11 = var2.windowColor;
         }
      }

      if (areCharSequencesEqual(this.cueText, var1.text)
         && Util.areEqual(this.cueTextAlignment, var1.textAlignment)
         && this.cueBitmap == var1.bitmap
         && this.cueLine == var1.line
         && this.cueLineType == var1.lineType
         && Util.areEqual(this.cueLineAnchor, var1.lineAnchor)
         && this.cuePosition == var1.position
         && Util.areEqual(this.cuePositionAnchor, var1.positionAnchor)
         && this.cueSize == var1.size
         && this.cueBitmapHeight == var1.bitmapHeight
         && this.foregroundColor == var2.foregroundColor
         && this.backgroundColor == var2.backgroundColor
         && this.windowColor == var11
         && this.edgeType == var2.edgeType
         && this.edgeColor == var2.edgeColor
         && Util.areEqual(this.textPaint.getTypeface(), var2.typeface)
         && this.defaultTextSizePx == var3
         && this.cueTextSizePx == var4
         && this.bottomPaddingFraction == var5
         && this.parentLeft == var7
         && this.parentTop == var8
         && this.parentRight == var9
         && this.parentBottom == var10) {
         this.drawLayout(var6, var12);
      } else {
         this.cueText = var1.text;
         this.cueTextAlignment = var1.textAlignment;
         this.cueBitmap = var1.bitmap;
         this.cueLine = var1.line;
         this.cueLineType = var1.lineType;
         this.cueLineAnchor = var1.lineAnchor;
         this.cuePosition = var1.position;
         this.cuePositionAnchor = var1.positionAnchor;
         this.cueSize = var1.size;
         this.cueBitmapHeight = var1.bitmapHeight;
         this.foregroundColor = var2.foregroundColor;
         this.backgroundColor = var2.backgroundColor;
         this.windowColor = var11;
         this.edgeType = var2.edgeType;
         this.edgeColor = var2.edgeColor;
         this.textPaint.setTypeface(var2.typeface);
         this.defaultTextSizePx = var3;
         this.cueTextSizePx = var4;
         this.bottomPaddingFraction = var5;
         this.parentLeft = var7;
         this.parentTop = var8;
         this.parentRight = var9;
         this.parentBottom = var10;
         if (var12) {
            Assertions.checkNotNull(this.cueText);
            this.setupTextLayout();
         } else {
            Assertions.checkNotNull(this.cueBitmap);
            this.setupBitmapLayout();
         }

         this.drawLayout(var6, var12);
      }
   }
}
