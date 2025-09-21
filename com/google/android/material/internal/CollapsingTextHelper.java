package com.google.android.material.internal;

import android.animation.TimeInterpolator;
import android.content.res.ColorStateList;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.Bitmap.Config;
import android.os.Build.VERSION;
import android.text.StaticLayout;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.text.TextUtils.TruncateAt;
import android.util.Log;
import android.view.View;
import androidx.core.math.MathUtils;
import androidx.core.text.TextDirectionHeuristicCompat;
import androidx.core.text.TextDirectionHeuristicsCompat;
import androidx.core.util.Preconditions;
import androidx.core.view.GravityCompat;
import androidx.core.view.ViewCompat;
import com.google.android.material.animation.AnimationUtils;
import com.google.android.material.resources.CancelableFontCallback;
import com.google.android.material.resources.TextAppearance;

public final class CollapsingTextHelper {
   private static final boolean DEBUG_DRAW = false;
   private static final Paint DEBUG_DRAW_PAINT;
   private static final String ELLIPSIS_NORMAL = "…";
   private static final float FADE_MODE_THRESHOLD_FRACTION_RELATIVE = 0.5F;
   private static final String TAG = "CollapsingTextHelper";
   private static final boolean USE_SCALING_TEXTURE;
   private boolean boundsChanged;
   private final Rect collapsedBounds;
   private float collapsedDrawX;
   private float collapsedDrawY;
   private CancelableFontCallback collapsedFontCallback;
   private float collapsedLetterSpacing;
   private ColorStateList collapsedShadowColor;
   private float collapsedShadowDx;
   private float collapsedShadowDy;
   private float collapsedShadowRadius;
   private float collapsedTextBlend;
   private ColorStateList collapsedTextColor;
   private int collapsedTextGravity;
   private float collapsedTextSize;
   private float collapsedTextWidth;
   private Typeface collapsedTypeface;
   private final RectF currentBounds;
   private float currentDrawX;
   private float currentDrawY;
   private int currentOffsetY;
   private float currentTextSize;
   private Typeface currentTypeface;
   private boolean drawTitle;
   private final Rect expandedBounds;
   private float expandedDrawX;
   private float expandedDrawY;
   private float expandedFirstLineDrawX;
   private CancelableFontCallback expandedFontCallback;
   private float expandedFraction;
   private float expandedLetterSpacing;
   private int expandedLineCount;
   private ColorStateList expandedShadowColor;
   private float expandedShadowDx;
   private float expandedShadowDy;
   private float expandedShadowRadius;
   private float expandedTextBlend;
   private ColorStateList expandedTextColor;
   private int expandedTextGravity = 16;
   private float expandedTextSize;
   private Bitmap expandedTitleTexture;
   private Typeface expandedTypeface;
   private boolean fadeModeEnabled;
   private float fadeModeStartFraction;
   private float fadeModeThresholdFraction;
   private int hyphenationFrequency;
   private boolean isRtl;
   private boolean isRtlTextDirectionHeuristicsEnabled;
   private float lineSpacingAdd;
   private float lineSpacingMultiplier;
   private int maxLines;
   private TimeInterpolator positionInterpolator;
   private float scale;
   private int[] state;
   private CharSequence text;
   private StaticLayout textLayout;
   private final TextPaint textPaint;
   private TimeInterpolator textSizeInterpolator;
   private CharSequence textToDraw;
   private CharSequence textToDrawCollapsed;
   private Paint texturePaint;
   private final TextPaint tmpPaint;
   private boolean useTexture;
   private final View view;

   static {
      boolean var0;
      if (VERSION.SDK_INT < 18) {
         var0 = true;
      } else {
         var0 = false;
      }

      USE_SCALING_TEXTURE = var0;
      DEBUG_DRAW_PAINT = null;
   }

   public CollapsingTextHelper(View var1) {
      this.collapsedTextGravity = 16;
      this.expandedTextSize = 15.0F;
      this.collapsedTextSize = 15.0F;
      this.isRtlTextDirectionHeuristicsEnabled = true;
      this.maxLines = 1;
      this.lineSpacingAdd = 0.0F;
      this.lineSpacingMultiplier = 1.0F;
      this.hyphenationFrequency = StaticLayoutBuilderCompat.DEFAULT_HYPHENATION_FREQUENCY;
      this.view = var1;
      TextPaint var2 = new TextPaint(129);
      this.textPaint = var2;
      this.tmpPaint = new TextPaint(var2);
      this.collapsedBounds = new Rect();
      this.expandedBounds = new Rect();
      this.currentBounds = new RectF();
      this.fadeModeThresholdFraction = this.calculateFadeModeThresholdFraction();
   }

   private static int blendColors(int var0, int var1, float var2) {
      float var3 = 1.0F - var2;
      float var7 = (float)Color.alpha(var0);
      float var4 = (float)Color.alpha(var1);
      float var9 = (float)Color.red(var0);
      float var8 = (float)Color.red(var1);
      float var10 = (float)Color.green(var0);
      float var6 = (float)Color.green(var1);
      float var5 = (float)Color.blue(var0);
      float var11 = (float)Color.blue(var1);
      return Color.argb(
         (int)(var7 * var3 + var4 * var2), (int)(var9 * var3 + var8 * var2), (int)(var10 * var3 + var6 * var2), (int)(var5 * var3 + var11 * var2)
      );
   }

   private void calculateBaseOffsets(boolean var1) {
      float var6 = this.currentTextSize;
      this.calculateUsingTextSize(this.collapsedTextSize, var1);
      CharSequence var9 = this.textToDraw;
      if (var9 != null) {
         StaticLayout var10 = this.textLayout;
         if (var10 != null) {
            this.textToDrawCollapsed = TextUtils.ellipsize(var9, this.textPaint, (float)var10.getWidth(), TruncateAt.END);
         }
      }

      var9 = this.textToDrawCollapsed;
      float var5 = 0.0F;
      if (var9 != null) {
         TextPaint var20 = new TextPaint(this.textPaint);
         if (VERSION.SDK_INT >= 21) {
            var20.setLetterSpacing(this.collapsedLetterSpacing);
         }

         CharSequence var26 = this.textToDrawCollapsed;
         this.collapsedTextWidth = var20.measureText(var26, 0, var26.length());
      } else {
         this.collapsedTextWidth = 0.0F;
      }

      int var8 = GravityCompat.getAbsoluteGravity(this.collapsedTextGravity, this.isRtl);
      int var7 = var8 & 112;
      if (var7 != 48) {
         if (var7 != 80) {
            float var2 = (this.textPaint.descent() - this.textPaint.ascent()) / 2.0F;
            this.collapsedDrawY = (float)this.collapsedBounds.centerY() - var2;
         } else {
            this.collapsedDrawY = (float)this.collapsedBounds.bottom + this.textPaint.ascent();
         }
      } else {
         this.collapsedDrawY = (float)this.collapsedBounds.top;
      }

      var7 = var8 & 8388615;
      if (var7 != 1) {
         if (var7 != 5) {
            this.collapsedDrawX = (float)this.collapsedBounds.left;
         } else {
            this.collapsedDrawX = (float)this.collapsedBounds.right - this.collapsedTextWidth;
         }
      } else {
         this.collapsedDrawX = (float)this.collapsedBounds.centerX() - this.collapsedTextWidth / 2.0F;
      }

      this.calculateUsingTextSize(this.expandedTextSize, var1);
      StaticLayout var21 = this.textLayout;
      float var3;
      if (var21 != null) {
         var3 = (float)var21.getHeight();
      } else {
         var3 = 0.0F;
      }

      StaticLayout var22 = this.textLayout;
      if (var22 != null) {
         var7 = var22.getLineCount();
      } else {
         var7 = 0;
      }

      this.expandedLineCount = var7;
      var9 = this.textToDraw;
      float var11;
      if (var9 != null) {
         var11 = this.textPaint.measureText(var9, 0, var9.length());
      } else {
         var11 = 0.0F;
      }

      StaticLayout var24 = this.textLayout;
      float var4 = var11;
      if (var24 != null) {
         var4 = var11;
         if (this.maxLines > 1) {
            var4 = (float)var24.getWidth();
         }
      }

      StaticLayout var25 = this.textLayout;
      var11 = var5;
      if (var25 != null) {
         if (this.maxLines > 1) {
            var11 = (float)var25.getLineStart(0);
         } else {
            var11 = var25.getLineLeft(0);
         }
      }

      this.expandedFirstLineDrawX = var11;
      var7 = GravityCompat.getAbsoluteGravity(this.expandedTextGravity, this.isRtl);
      var8 = var7 & 112;
      if (var8 != 48) {
         if (var8 != 80) {
            var11 = var3 / 2.0F;
            this.expandedDrawY = (float)this.expandedBounds.centerY() - var11;
         } else {
            this.expandedDrawY = (float)this.expandedBounds.bottom - var3 + this.textPaint.descent();
         }
      } else {
         this.expandedDrawY = (float)this.expandedBounds.top;
      }

      var7 &= 8388615;
      if (var7 != 1) {
         if (var7 != 5) {
            this.expandedDrawX = (float)this.expandedBounds.left;
         } else {
            this.expandedDrawX = (float)this.expandedBounds.right - var4;
         }
      } else {
         this.expandedDrawX = (float)this.expandedBounds.centerX() - var4 / 2.0F;
      }

      this.clearTexture();
      this.setInterpolatedTextSize(var6);
   }

   private void calculateCurrentOffsets() {
      this.calculateOffsets(this.expandedFraction);
   }

   private float calculateFadeModeTextAlpha(float var1) {
      float var2 = this.fadeModeThresholdFraction;
      return var1 <= var2 ? AnimationUtils.lerp(1.0F, 0.0F, this.fadeModeStartFraction, var2, var1) : AnimationUtils.lerp(0.0F, 1.0F, var2, 1.0F, var1);
   }

   private float calculateFadeModeThresholdFraction() {
      float var1 = this.fadeModeStartFraction;
      return var1 + (1.0F - var1) * 0.5F;
   }

   private boolean calculateIsRtl(CharSequence var1) {
      boolean var3 = this.isDefaultIsRtl();
      boolean var2 = var3;
      if (this.isRtlTextDirectionHeuristicsEnabled) {
         var2 = this.isTextDirectionHeuristicsIsRtl(var1, var3);
      }

      return var2;
   }

   private void calculateOffsets(float var1) {
      this.interpolateBounds(var1);
      float var2;
      if (this.fadeModeEnabled) {
         if (var1 < this.fadeModeThresholdFraction) {
            this.currentDrawX = this.expandedDrawX;
            this.currentDrawY = this.expandedDrawY;
            this.setInterpolatedTextSize(this.expandedTextSize);
            var2 = 0.0F;
         } else {
            this.currentDrawX = this.collapsedDrawX;
            this.currentDrawY = this.collapsedDrawY - (float)Math.max(0, this.currentOffsetY);
            this.setInterpolatedTextSize(this.collapsedTextSize);
            var2 = 1.0F;
         }
      } else {
         this.currentDrawX = lerp(this.expandedDrawX, this.collapsedDrawX, var1, this.positionInterpolator);
         this.currentDrawY = lerp(this.expandedDrawY, this.collapsedDrawY, var1, this.positionInterpolator);
         this.setInterpolatedTextSize(lerp(this.expandedTextSize, this.collapsedTextSize, var1, this.textSizeInterpolator));
         var2 = var1;
      }

      this.setCollapsedTextBlend(1.0F - lerp(0.0F, 1.0F, 1.0F - var1, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
      this.setExpandedTextBlend(lerp(1.0F, 0.0F, var1, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
      if (this.collapsedTextColor != this.expandedTextColor) {
         this.textPaint.setColor(blendColors(this.getCurrentExpandedTextColor(), this.getCurrentCollapsedTextColor(), var2));
      } else {
         this.textPaint.setColor(this.getCurrentCollapsedTextColor());
      }

      if (VERSION.SDK_INT >= 21) {
         var2 = this.collapsedLetterSpacing;
         float var3 = this.expandedLetterSpacing;
         if (var2 != var3) {
            this.textPaint.setLetterSpacing(lerp(var3, var2, var1, AnimationUtils.FAST_OUT_SLOW_IN_INTERPOLATOR));
         } else {
            this.textPaint.setLetterSpacing(var2);
         }
      }

      this.textPaint
         .setShadowLayer(
            lerp(this.expandedShadowRadius, this.collapsedShadowRadius, var1, null),
            lerp(this.expandedShadowDx, this.collapsedShadowDx, var1, null),
            lerp(this.expandedShadowDy, this.collapsedShadowDy, var1, null),
            blendColors(this.getCurrentColor(this.expandedShadowColor), this.getCurrentColor(this.collapsedShadowColor), var1)
         );
      if (this.fadeModeEnabled) {
         int var4 = this.textPaint.getAlpha();
         var4 = (int)(this.calculateFadeModeTextAlpha(var1) * (float)var4);
         this.textPaint.setAlpha(var4);
      }

      ViewCompat.postInvalidateOnAnimation(this.view);
   }

   private void calculateUsingTextSize(float var1) {
      this.calculateUsingTextSize(var1, false);
   }

   private void calculateUsingTextSize(float var1, boolean var2) {
      if (this.text != null) {
         float var4 = (float)this.collapsedBounds.width();
         float var5 = (float)this.expandedBounds.width();
         boolean var10 = isClose(var1, this.collapsedTextSize);
         boolean var9 = false;
         byte var8 = 1;
         float var3;
         boolean var6;
         if (var10) {
            var3 = this.collapsedTextSize;
            this.scale = 1.0F;
            Typeface var12 = this.currentTypeface;
            Typeface var11 = this.collapsedTypeface;
            if (var12 != var11) {
               this.currentTypeface = var11;
               var6 = 1;
               var1 = var4;
            } else {
               var6 = 0;
               var1 = var4;
            }
         } else {
            var3 = this.expandedTextSize;
            Typeface var21 = this.currentTypeface;
            Typeface var18 = this.expandedTypeface;
            if (var21 != var18) {
               this.currentTypeface = var18;
               var6 = 1;
            } else {
               var6 = 0;
            }

            if (isClose(var1, var3)) {
               this.scale = 1.0F;
            } else {
               this.scale = var1 / this.expandedTextSize;
            }

            var1 = this.collapsedTextSize / this.expandedTextSize;
            if (!var2 && var5 * var1 > var4) {
               var1 = Math.min(var4 / var1, var5);
            } else {
               var1 = var5;
            }
         }

         boolean var7 = (boolean)var6;
         if (var1 > 0.0F) {
            if (this.currentTextSize == var3 && !this.boundsChanged && !var6) {
               var6 = (boolean)0;
            } else {
               var6 = (boolean)1;
            }

            this.currentTextSize = var3;
            this.boundsChanged = false;
            var7 = var6;
         }

         if (this.textToDraw == null || var7) {
            this.textPaint.setTextSize(this.currentTextSize);
            this.textPaint.setTypeface(this.currentTypeface);
            TextPaint var19 = this.textPaint;
            var2 = var9;
            if (this.scale != 1.0F) {
               var2 = true;
            }

            var19.setLinearText(var2);
            this.isRtl = this.calculateIsRtl(this.text);
            var6 = var8;
            if (this.shouldDrawMultiline()) {
               var6 = this.maxLines;
            }

            StaticLayout var20 = this.createStaticLayout(var6, var1, this.isRtl);
            this.textLayout = var20;
            this.textToDraw = var20.getText();
         }
      }
   }

   private void clearTexture() {
      Bitmap var1 = this.expandedTitleTexture;
      if (var1 != null) {
         var1.recycle();
         this.expandedTitleTexture = null;
      }
   }

   private StaticLayout createStaticLayout(int var1, float var2, boolean var3) {
      StaticLayout var4;
      try {
         var4 = StaticLayoutBuilderCompat.obtain(this.text, this.textPaint, (int)var2)
            .setEllipsize(TruncateAt.END)
            .setIsRtl(var3)
            .setAlignment(Alignment.ALIGN_NORMAL)
            .setIncludePad(false)
            .setMaxLines(var1)
            .setLineSpacing(this.lineSpacingAdd, this.lineSpacingMultiplier)
            .setHyphenationFrequency(this.hyphenationFrequency)
            .build();
      } catch (StaticLayoutBuilderCompat.StaticLayoutBuilderCompatException var5) {
         Log.e("CollapsingTextHelper", var5.getCause().getMessage(), var5);
         var4 = null;
      }

      return (StaticLayout)Preconditions.checkNotNull(var4);
   }

   private void drawMultilineTransition(Canvas var1, float var2, float var3) {
      int var5 = this.textPaint.getAlpha();
      var1.translate(var2, var3);
      TextPaint var7 = this.textPaint;
      var2 = this.expandedTextBlend;
      var3 = (float)var5;
      var7.setAlpha((int)(var2 * var3));
      this.textLayout.draw(var1);
      this.textPaint.setAlpha((int)(this.collapsedTextBlend * var3));
      int var6 = this.textLayout.getLineBaseline(0);
      CharSequence var12 = this.textToDrawCollapsed;
      int var4 = var12.length();
      var2 = (float)var6;
      var1.drawText(var12, 0, var4, 0.0F, var2, this.textPaint);
      if (!this.fadeModeEnabled) {
         String var8 = this.textToDrawCollapsed.toString().trim();
         String var13 = var8;
         if (var8.endsWith("…")) {
            var13 = var8.substring(0, var8.length() - 1);
         }

         this.textPaint.setAlpha(var5);
         var1.drawText(var13, 0, Math.min(this.textLayout.getLineEnd(0), var13.length()), 0.0F, var2, this.textPaint);
      }
   }

   private void ensureExpandedTexture() {
      if (this.expandedTitleTexture == null && !this.expandedBounds.isEmpty() && !TextUtils.isEmpty(this.textToDraw)) {
         this.calculateOffsets(0.0F);
         int var2 = this.textLayout.getWidth();
         int var1 = this.textLayout.getHeight();
         if (var2 > 0 && var1 > 0) {
            this.expandedTitleTexture = Bitmap.createBitmap(var2, var1, Config.ARGB_8888);
            Canvas var3 = new Canvas(this.expandedTitleTexture);
            this.textLayout.draw(var3);
            if (this.texturePaint == null) {
               this.texturePaint = new Paint(3);
            }
         }
      }
   }

   private float getCollapsedTextLeftBound(int var1, int var2) {
      if (var2 == 17 || (var2 & 7) == 1) {
         return (float)var1 / 2.0F - this.collapsedTextWidth / 2.0F;
      } else if ((var2 & 8388613) != 8388613 && (var2 & 5) != 5) {
         float var4;
         if (this.isRtl) {
            var4 = (float)this.collapsedBounds.right - this.collapsedTextWidth;
         } else {
            var4 = (float)this.collapsedBounds.left;
         }

         return var4;
      } else {
         float var3;
         if (this.isRtl) {
            var3 = (float)this.collapsedBounds.left;
         } else {
            var3 = (float)this.collapsedBounds.right - this.collapsedTextWidth;
         }

         return var3;
      }
   }

   private float getCollapsedTextRightBound(RectF var1, int var2, int var3) {
      if (var3 == 17 || (var3 & 7) == 1) {
         return (float)var2 / 2.0F + this.collapsedTextWidth / 2.0F;
      } else if ((var3 & 8388613) != 8388613 && (var3 & 5) != 5) {
         float var5;
         if (this.isRtl) {
            var5 = (float)this.collapsedBounds.right;
         } else {
            var5 = var1.left + this.collapsedTextWidth;
         }

         return var5;
      } else {
         float var4;
         if (this.isRtl) {
            var4 = var1.left + this.collapsedTextWidth;
         } else {
            var4 = (float)this.collapsedBounds.right;
         }

         return var4;
      }
   }

   private int getCurrentColor(ColorStateList var1) {
      if (var1 == null) {
         return 0;
      } else {
         int[] var2 = this.state;
         return var2 != null ? var1.getColorForState(var2, 0) : var1.getDefaultColor();
      }
   }

   private int getCurrentExpandedTextColor() {
      return this.getCurrentColor(this.expandedTextColor);
   }

   private void getTextPaintCollapsed(TextPaint var1) {
      var1.setTextSize(this.collapsedTextSize);
      var1.setTypeface(this.collapsedTypeface);
      if (VERSION.SDK_INT >= 21) {
         var1.setLetterSpacing(this.collapsedLetterSpacing);
      }
   }

   private void getTextPaintExpanded(TextPaint var1) {
      var1.setTextSize(this.expandedTextSize);
      var1.setTypeface(this.expandedTypeface);
      if (VERSION.SDK_INT >= 21) {
         var1.setLetterSpacing(this.expandedLetterSpacing);
      }
   }

   private void interpolateBounds(float var1) {
      if (this.fadeModeEnabled) {
         RectF var3 = this.currentBounds;
         Rect var2;
         if (var1 < this.fadeModeThresholdFraction) {
            var2 = this.expandedBounds;
         } else {
            var2 = this.collapsedBounds;
         }

         var3.set(var2);
      } else {
         this.currentBounds.left = lerp((float)this.expandedBounds.left, (float)this.collapsedBounds.left, var1, this.positionInterpolator);
         this.currentBounds.top = lerp(this.expandedDrawY, this.collapsedDrawY, var1, this.positionInterpolator);
         this.currentBounds.right = lerp((float)this.expandedBounds.right, (float)this.collapsedBounds.right, var1, this.positionInterpolator);
         this.currentBounds.bottom = lerp((float)this.expandedBounds.bottom, (float)this.collapsedBounds.bottom, var1, this.positionInterpolator);
      }
   }

   private static boolean isClose(float var0, float var1) {
      boolean var2;
      if (Math.abs(var0 - var1) < 0.001F) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   private boolean isDefaultIsRtl() {
      int var1 = ViewCompat.getLayoutDirection(this.view);
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   private boolean isTextDirectionHeuristicsIsRtl(CharSequence var1, boolean var2) {
      TextDirectionHeuristicCompat var3;
      if (var2) {
         var3 = TextDirectionHeuristicsCompat.FIRSTSTRONG_RTL;
      } else {
         var3 = TextDirectionHeuristicsCompat.FIRSTSTRONG_LTR;
      }

      return var3.isRtl(var1, 0, var1.length());
   }

   private static float lerp(float var0, float var1, float var2, TimeInterpolator var3) {
      float var4 = var2;
      if (var3 != null) {
         var4 = var3.getInterpolation(var2);
      }

      return AnimationUtils.lerp(var0, var1, var4);
   }

   private static boolean rectEquals(Rect var0, int var1, int var2, int var3, int var4) {
      boolean var5;
      if (var0.left == var1 && var0.top == var2 && var0.right == var3 && var0.bottom == var4) {
         var5 = true;
      } else {
         var5 = false;
      }

      return var5;
   }

   private void setCollapsedTextBlend(float var1) {
      this.collapsedTextBlend = var1;
      ViewCompat.postInvalidateOnAnimation(this.view);
   }

   private boolean setCollapsedTypefaceInternal(Typeface var1) {
      CancelableFontCallback var2 = this.collapsedFontCallback;
      if (var2 != null) {
         var2.cancel();
      }

      if (this.collapsedTypeface != var1) {
         this.collapsedTypeface = var1;
         return true;
      } else {
         return false;
      }
   }

   private void setExpandedTextBlend(float var1) {
      this.expandedTextBlend = var1;
      ViewCompat.postInvalidateOnAnimation(this.view);
   }

   private boolean setExpandedTypefaceInternal(Typeface var1) {
      CancelableFontCallback var2 = this.expandedFontCallback;
      if (var2 != null) {
         var2.cancel();
      }

      if (this.expandedTypeface != var1) {
         this.expandedTypeface = var1;
         return true;
      } else {
         return false;
      }
   }

   private void setInterpolatedTextSize(float var1) {
      this.calculateUsingTextSize(var1);
      boolean var2;
      if (USE_SCALING_TEXTURE && this.scale != 1.0F) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.useTexture = var2;
      if (var2) {
         this.ensureExpandedTexture();
      }

      ViewCompat.postInvalidateOnAnimation(this.view);
   }

   private boolean shouldDrawMultiline() {
      int var1 = this.maxLines;
      boolean var2 = true;
      if (var1 <= 1 || this.isRtl && !this.fadeModeEnabled || this.useTexture) {
         var2 = false;
      }

      return var2;
   }

   public void draw(Canvas var1) {
      int var9 = var1.save();
      if (this.textToDraw != null && this.drawTitle) {
         int var10 = this.maxLines;
         boolean var8 = true;
         float var2;
         if (var10 > 1) {
            var2 = (float)this.textLayout.getLineStart(0);
         } else {
            var2 = this.textLayout.getLineLeft(0);
         }

         float var6 = this.currentDrawX;
         float var5 = this.expandedFirstLineDrawX;
         this.textPaint.setTextSize(this.currentTextSize);
         float var7 = this.currentDrawX;
         float var3 = this.currentDrawY;
         if (!this.useTexture || this.expandedTitleTexture == null) {
            var8 = false;
         }

         float var4 = this.scale;
         if (var4 != 1.0F && !this.fadeModeEnabled) {
            var1.scale(var4, var4, var7, var3);
         }

         if (var8) {
            var1.drawBitmap(this.expandedTitleTexture, var7, var3, this.texturePaint);
            var1.restoreToCount(var9);
            return;
         }

         if (!this.shouldDrawMultiline() || this.fadeModeEnabled && !(this.expandedFraction > this.fadeModeThresholdFraction)) {
            var1.translate(var7, var3);
            this.textLayout.draw(var1);
         } else {
            this.drawMultilineTransition(var1, var6 + var2 - var5 * 2.0F, var3);
         }

         var1.restoreToCount(var9);
      }
   }

   public void getCollapsedTextActualBounds(RectF var1, int var2, int var3) {
      this.isRtl = this.calculateIsRtl(this.text);
      var1.left = this.getCollapsedTextLeftBound(var2, var3);
      var1.top = (float)this.collapsedBounds.top;
      var1.right = this.getCollapsedTextRightBound(var1, var2, var3);
      var1.bottom = (float)this.collapsedBounds.top + this.getCollapsedTextHeight();
   }

   public ColorStateList getCollapsedTextColor() {
      return this.collapsedTextColor;
   }

   public int getCollapsedTextGravity() {
      return this.collapsedTextGravity;
   }

   public float getCollapsedTextHeight() {
      this.getTextPaintCollapsed(this.tmpPaint);
      return -this.tmpPaint.ascent();
   }

   public float getCollapsedTextSize() {
      return this.collapsedTextSize;
   }

   public Typeface getCollapsedTypeface() {
      Typeface var1 = this.collapsedTypeface;
      if (var1 == null) {
         var1 = Typeface.DEFAULT;
      }

      return var1;
   }

   public int getCurrentCollapsedTextColor() {
      return this.getCurrentColor(this.collapsedTextColor);
   }

   public int getExpandedLineCount() {
      return this.expandedLineCount;
   }

   public ColorStateList getExpandedTextColor() {
      return this.expandedTextColor;
   }

   public float getExpandedTextFullHeight() {
      this.getTextPaintExpanded(this.tmpPaint);
      return -this.tmpPaint.ascent() + this.tmpPaint.descent();
   }

   public int getExpandedTextGravity() {
      return this.expandedTextGravity;
   }

   public float getExpandedTextHeight() {
      this.getTextPaintExpanded(this.tmpPaint);
      return -this.tmpPaint.ascent();
   }

   public float getExpandedTextSize() {
      return this.expandedTextSize;
   }

   public Typeface getExpandedTypeface() {
      Typeface var1 = this.expandedTypeface;
      if (var1 == null) {
         var1 = Typeface.DEFAULT;
      }

      return var1;
   }

   public float getExpansionFraction() {
      return this.expandedFraction;
   }

   public float getFadeModeThresholdFraction() {
      return this.fadeModeThresholdFraction;
   }

   public int getHyphenationFrequency() {
      return this.hyphenationFrequency;
   }

   public int getLineCount() {
      StaticLayout var2 = this.textLayout;
      int var1;
      if (var2 != null) {
         var1 = var2.getLineCount();
      } else {
         var1 = 0;
      }

      return var1;
   }

   public float getLineSpacingAdd() {
      return this.textLayout.getSpacingAdd();
   }

   public float getLineSpacingMultiplier() {
      return this.textLayout.getSpacingMultiplier();
   }

   public int getMaxLines() {
      return this.maxLines;
   }

   public TimeInterpolator getPositionInterpolator() {
      return this.positionInterpolator;
   }

   public CharSequence getText() {
      return this.text;
   }

   public boolean isRtlTextDirectionHeuristicsEnabled() {
      return this.isRtlTextDirectionHeuristicsEnabled;
   }

   public final boolean isStateful() {
      ColorStateList var2 = this.collapsedTextColor;
      if (var2 == null || !var2.isStateful()) {
         var2 = this.expandedTextColor;
         if (var2 == null || !var2.isStateful()) {
            return false;
         }
      }

      return true;
   }

   void onBoundsChanged() {
      boolean var1;
      if (this.collapsedBounds.width() > 0 && this.collapsedBounds.height() > 0 && this.expandedBounds.width() > 0 && this.expandedBounds.height() > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      this.drawTitle = var1;
   }

   public void recalculate() {
      this.recalculate(false);
   }

   public void recalculate(boolean var1) {
      if (this.view.getHeight() > 0 && this.view.getWidth() > 0 || var1) {
         this.calculateBaseOffsets(var1);
         this.calculateCurrentOffsets();
      }
   }

   public void setCollapsedBounds(int var1, int var2, int var3, int var4) {
      if (!rectEquals(this.collapsedBounds, var1, var2, var3, var4)) {
         this.collapsedBounds.set(var1, var2, var3, var4);
         this.boundsChanged = true;
         this.onBoundsChanged();
      }
   }

   public void setCollapsedBounds(Rect var1) {
      this.setCollapsedBounds(var1.left, var1.top, var1.right, var1.bottom);
   }

   public void setCollapsedTextAppearance(int var1) {
      TextAppearance var3 = new TextAppearance(this.view.getContext(), var1);
      if (var3.getTextColor() != null) {
         this.collapsedTextColor = var3.getTextColor();
      }

      if (var3.getTextSize() != 0.0F) {
         this.collapsedTextSize = var3.getTextSize();
      }

      if (var3.shadowColor != null) {
         this.collapsedShadowColor = var3.shadowColor;
      }

      this.collapsedShadowDx = var3.shadowDx;
      this.collapsedShadowDy = var3.shadowDy;
      this.collapsedShadowRadius = var3.shadowRadius;
      this.collapsedLetterSpacing = var3.letterSpacing;
      CancelableFontCallback var2 = this.collapsedFontCallback;
      if (var2 != null) {
         var2.cancel();
      }

      this.collapsedFontCallback = new CancelableFontCallback(new CancelableFontCallback.ApplyFont(this) {
         final CollapsingTextHelper this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void apply(Typeface var1) {
            this.this$0.setCollapsedTypeface(var1);
         }
      }, var3.getFallbackFont());
      var3.getFontAsync(this.view.getContext(), this.collapsedFontCallback);
      this.recalculate();
   }

   public void setCollapsedTextColor(ColorStateList var1) {
      if (this.collapsedTextColor != var1) {
         this.collapsedTextColor = var1;
         this.recalculate();
      }
   }

   public void setCollapsedTextGravity(int var1) {
      if (this.collapsedTextGravity != var1) {
         this.collapsedTextGravity = var1;
         this.recalculate();
      }
   }

   public void setCollapsedTextSize(float var1) {
      if (this.collapsedTextSize != var1) {
         this.collapsedTextSize = var1;
         this.recalculate();
      }
   }

   public void setCollapsedTypeface(Typeface var1) {
      if (this.setCollapsedTypefaceInternal(var1)) {
         this.recalculate();
      }
   }

   public void setCurrentOffsetY(int var1) {
      this.currentOffsetY = var1;
   }

   public void setExpandedBounds(int var1, int var2, int var3, int var4) {
      if (!rectEquals(this.expandedBounds, var1, var2, var3, var4)) {
         this.expandedBounds.set(var1, var2, var3, var4);
         this.boundsChanged = true;
         this.onBoundsChanged();
      }
   }

   public void setExpandedBounds(Rect var1) {
      this.setExpandedBounds(var1.left, var1.top, var1.right, var1.bottom);
   }

   public void setExpandedTextAppearance(int var1) {
      TextAppearance var2 = new TextAppearance(this.view.getContext(), var1);
      if (var2.getTextColor() != null) {
         this.expandedTextColor = var2.getTextColor();
      }

      if (var2.getTextSize() != 0.0F) {
         this.expandedTextSize = var2.getTextSize();
      }

      if (var2.shadowColor != null) {
         this.expandedShadowColor = var2.shadowColor;
      }

      this.expandedShadowDx = var2.shadowDx;
      this.expandedShadowDy = var2.shadowDy;
      this.expandedShadowRadius = var2.shadowRadius;
      this.expandedLetterSpacing = var2.letterSpacing;
      CancelableFontCallback var3 = this.expandedFontCallback;
      if (var3 != null) {
         var3.cancel();
      }

      this.expandedFontCallback = new CancelableFontCallback(new CancelableFontCallback.ApplyFont(this) {
         final CollapsingTextHelper this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void apply(Typeface var1) {
            this.this$0.setExpandedTypeface(var1);
         }
      }, var2.getFallbackFont());
      var2.getFontAsync(this.view.getContext(), this.expandedFontCallback);
      this.recalculate();
   }

   public void setExpandedTextColor(ColorStateList var1) {
      if (this.expandedTextColor != var1) {
         this.expandedTextColor = var1;
         this.recalculate();
      }
   }

   public void setExpandedTextGravity(int var1) {
      if (this.expandedTextGravity != var1) {
         this.expandedTextGravity = var1;
         this.recalculate();
      }
   }

   public void setExpandedTextSize(float var1) {
      if (this.expandedTextSize != var1) {
         this.expandedTextSize = var1;
         this.recalculate();
      }
   }

   public void setExpandedTypeface(Typeface var1) {
      if (this.setExpandedTypefaceInternal(var1)) {
         this.recalculate();
      }
   }

   public void setExpansionFraction(float var1) {
      var1 = MathUtils.clamp(var1, 0.0F, 1.0F);
      if (var1 != this.expandedFraction) {
         this.expandedFraction = var1;
         this.calculateCurrentOffsets();
      }
   }

   public void setFadeModeEnabled(boolean var1) {
      this.fadeModeEnabled = var1;
   }

   public void setFadeModeStartFraction(float var1) {
      this.fadeModeStartFraction = var1;
      this.fadeModeThresholdFraction = this.calculateFadeModeThresholdFraction();
   }

   public void setHyphenationFrequency(int var1) {
      this.hyphenationFrequency = var1;
   }

   public void setLineSpacingAdd(float var1) {
      this.lineSpacingAdd = var1;
   }

   public void setLineSpacingMultiplier(float var1) {
      this.lineSpacingMultiplier = var1;
   }

   public void setMaxLines(int var1) {
      if (var1 != this.maxLines) {
         this.maxLines = var1;
         this.clearTexture();
         this.recalculate();
      }
   }

   public void setPositionInterpolator(TimeInterpolator var1) {
      this.positionInterpolator = var1;
      this.recalculate();
   }

   public void setRtlTextDirectionHeuristicsEnabled(boolean var1) {
      this.isRtlTextDirectionHeuristicsEnabled = var1;
   }

   public final boolean setState(int[] var1) {
      this.state = var1;
      if (this.isStateful()) {
         this.recalculate();
         return true;
      } else {
         return false;
      }
   }

   public void setText(CharSequence var1) {
      if (var1 == null || !TextUtils.equals(this.text, var1)) {
         this.text = var1;
         this.textToDraw = null;
         this.clearTexture();
         this.recalculate();
      }
   }

   public void setTextSizeInterpolator(TimeInterpolator var1) {
      this.textSizeInterpolator = var1;
      this.recalculate();
   }

   public void setTypefaces(Typeface var1) {
      boolean var2 = this.setCollapsedTypefaceInternal(var1);
      boolean var3 = this.setExpandedTypefaceInternal(var1);
      if (var2 || var3) {
         this.recalculate();
      }
   }
}
