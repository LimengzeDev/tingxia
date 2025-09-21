package com.airbnb.lottie.model.layer;

import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.Typeface;
import android.graphics.Paint.Style;
import androidx.collection.LongSparseArray;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.LottieDrawable;
import com.airbnb.lottie.LottieProperty;
import com.airbnb.lottie.TextDelegate;
import com.airbnb.lottie.animation.content.ContentGroup;
import com.airbnb.lottie.animation.keyframe.BaseKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.TextKeyframeAnimation;
import com.airbnb.lottie.animation.keyframe.ValueCallbackKeyframeAnimation;
import com.airbnb.lottie.model.DocumentData;
import com.airbnb.lottie.model.Font;
import com.airbnb.lottie.model.FontCharacter;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.content.ShapeGroup;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.LottieValueCallback;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TextLayer extends BaseLayer {
   private final LongSparseArray<String> codePointCache;
   private BaseKeyframeAnimation<Integer, Integer> colorAnimation;
   private BaseKeyframeAnimation<Integer, Integer> colorCallbackAnimation;
   private final LottieComposition composition;
   private final Map<FontCharacter, List<ContentGroup>> contentsForCharacter;
   private final Paint fillPaint;
   private final LottieDrawable lottieDrawable;
   private final Matrix matrix;
   private final RectF rectF;
   private final StringBuilder stringBuilder = new StringBuilder(2);
   private BaseKeyframeAnimation<Integer, Integer> strokeColorAnimation;
   private BaseKeyframeAnimation<Integer, Integer> strokeColorCallbackAnimation;
   private final Paint strokePaint;
   private BaseKeyframeAnimation<Float, Float> strokeWidthAnimation;
   private BaseKeyframeAnimation<Float, Float> strokeWidthCallbackAnimation;
   private final TextKeyframeAnimation textAnimation;
   private BaseKeyframeAnimation<Float, Float> textSizeCallbackAnimation;
   private BaseKeyframeAnimation<Float, Float> trackingAnimation;
   private BaseKeyframeAnimation<Float, Float> trackingCallbackAnimation;
   private BaseKeyframeAnimation<Typeface, Typeface> typefaceCallbackAnimation;

   TextLayer(LottieDrawable var1, Layer var2) {
      super(var1, var2);
      this.rectF = new RectF();
      this.matrix = new Matrix();
      this.fillPaint = new Paint(this, 1) {
         final TextLayer this$0;

         {
            this.this$0 = var1;
            this.setStyle(Style.FILL);
         }
      };
      this.strokePaint = new Paint(this, 1) {
         final TextLayer this$0;

         {
            this.this$0 = var1;
            this.setStyle(Style.STROKE);
         }
      };
      this.contentsForCharacter = new HashMap<>();
      this.codePointCache = new LongSparseArray<>();
      this.lottieDrawable = var1;
      this.composition = var2.getComposition();
      TextKeyframeAnimation var3 = var2.getText().createAnimation();
      this.textAnimation = var3;
      var3.addUpdateListener(this);
      this.addAnimation(var3);
      AnimatableTextProperties var4 = var2.getTextProperties();
      if (var4 != null && var4.color != null) {
         BaseKeyframeAnimation var6 = var4.color.createAnimation();
         this.colorAnimation = var6;
         var6.addUpdateListener(this);
         this.addAnimation(this.colorAnimation);
      }

      if (var4 != null && var4.stroke != null) {
         BaseKeyframeAnimation var7 = var4.stroke.createAnimation();
         this.strokeColorAnimation = var7;
         var7.addUpdateListener(this);
         this.addAnimation(this.strokeColorAnimation);
      }

      if (var4 != null && var4.strokeWidth != null) {
         BaseKeyframeAnimation var8 = var4.strokeWidth.createAnimation();
         this.strokeWidthAnimation = var8;
         var8.addUpdateListener(this);
         this.addAnimation(this.strokeWidthAnimation);
      }

      if (var4 != null && var4.tracking != null) {
         BaseKeyframeAnimation var5 = var4.tracking.createAnimation();
         this.trackingAnimation = var5;
         var5.addUpdateListener(this);
         this.addAnimation(this.trackingAnimation);
      }
   }

   private void applyJustification(DocumentData.Justification var1, Canvas var2, float var3) {
      int var4 = <unrepresentable>.$SwitchMap$com$airbnb$lottie$model$DocumentData$Justification[var1.ordinal()];
      if (var4 != 2) {
         if (var4 == 3) {
            var2.translate(-var3 / 2.0F, 0.0F);
         }
      } else {
         var2.translate(-var3, 0.0F);
      }
   }

   private String codePointToString(String var1, int var2) {
      int var4 = var1.codePointAt(var2);
      int var3 = Character.charCount(var4) + var2;

      while (var3 < var1.length()) {
         int var5 = var1.codePointAt(var3);
         if (!this.isModifier(var5)) {
            break;
         }

         var3 += Character.charCount(var5);
         var4 = var4 * 31 + var5;
      }

      LongSparseArray var8 = this.codePointCache;
      long var6 = (long)var4;
      if (var8.containsKey(var6)) {
         return this.codePointCache.get(var6);
      } else {
         this.stringBuilder.setLength(0);

         while (var2 < var3) {
            var4 = var1.codePointAt(var2);
            this.stringBuilder.appendCodePoint(var4);
            var2 += Character.charCount(var4);
         }

         var1 = this.stringBuilder.toString();
         this.codePointCache.put(var6, var1);
         return var1;
      }
   }

   private void drawCharacter(String var1, Paint var2, Canvas var3) {
      if (var2.getColor() != 0) {
         if (var2.getStyle() != Style.STROKE || var2.getStrokeWidth() != 0.0F) {
            var3.drawText(var1, 0, var1.length(), 0.0F, 0.0F, var2);
         }
      }
   }

   private void drawCharacterAsGlyph(FontCharacter var1, Matrix var2, float var3, DocumentData var4, Canvas var5) {
      List var7 = this.getContentsForCharacter(var1);

      for (int var6 = 0; var6 < var7.size(); var6++) {
         Path var8 = ((ContentGroup)var7.get(var6)).getPath();
         var8.computeBounds(this.rectF, false);
         this.matrix.set(var2);
         this.matrix.preTranslate(0.0F, -var4.baselineShift * Utils.dpScale());
         this.matrix.preScale(var3, var3);
         var8.transform(this.matrix);
         if (var4.strokeOverFill) {
            this.drawGlyph(var8, this.fillPaint, var5);
            this.drawGlyph(var8, this.strokePaint, var5);
         } else {
            this.drawGlyph(var8, this.strokePaint, var5);
            this.drawGlyph(var8, this.fillPaint, var5);
         }
      }
   }

   private void drawCharacterFromFont(String var1, DocumentData var2, Canvas var3) {
      if (var2.strokeOverFill) {
         this.drawCharacter(var1, this.fillPaint, var3);
         this.drawCharacter(var1, this.strokePaint, var3);
      } else {
         this.drawCharacter(var1, this.strokePaint, var3);
         this.drawCharacter(var1, this.fillPaint, var3);
      }
   }

   private void drawFontTextLine(String var1, DocumentData var2, Canvas var3, float var4) {
      int var5 = 0;

      while (var5 < var1.length()) {
         String var6 = this.codePointToString(var1, var5);
         var5 += var6.length();
         this.drawCharacterFromFont(var6, var2, var3);
         var3.translate(this.fillPaint.measureText(var6) + var4, 0.0F);
      }
   }

   private void drawGlyph(Path var1, Paint var2, Canvas var3) {
      if (var2.getColor() != 0) {
         if (var2.getStyle() != Style.STROKE || var2.getStrokeWidth() != 0.0F) {
            var3.drawPath(var1, var2);
         }
      }
   }

   private void drawGlyphTextLine(String var1, DocumentData var2, Matrix var3, Font var4, Canvas var5, float var6, float var7) {
      for (int var12 = 0; var12 < var1.length(); var12++) {
         int var13 = FontCharacter.hashFor(var1.charAt(var12), var4.getFamily(), var4.getStyle());
         FontCharacter var14 = this.composition.getCharacters().get(var13);
         if (var14 != null) {
            float var10;
            float var11;
            float var15;
            label22: {
               this.drawCharacterAsGlyph(var14, var3, var7, var2, var5);
               var11 = (float)var14.getWidth();
               var10 = Utils.dpScale();
               float var9 = (float)var2.tracking / 10.0F;
               BaseKeyframeAnimation var16 = this.trackingCallbackAnimation;
               if (var16 != null) {
                  var15 = (Float)var16.getValue();
               } else {
                  BaseKeyframeAnimation var17 = this.trackingAnimation;
                  var15 = var9;
                  if (var17 == null) {
                     break label22;
                  }

                  var15 = (Float)var17.getValue();
               }

               var15 = var9 + var15;
            }

            var5.translate(var11 * var7 * var10 * var6 + var15 * var6, 0.0F);
         }
      }
   }

   private void drawTextGlyphs(DocumentData var1, Matrix var2, Font var3, Canvas var4) {
      BaseKeyframeAnimation var11 = this.textSizeCallbackAnimation;
      float var5;
      if (var11 != null) {
         var5 = (Float)var11.getValue();
      } else {
         var5 = var1.size;
      }

      float var6 = var5 / 100.0F;
      var5 = Utils.getScale(var2);
      String var15 = var1.text;
      float var7 = var1.lineHeight * Utils.dpScale();
      List var16 = this.getTextLines(var15);
      int var10 = var16.size();

      for (int var9 = 0; var9 < var10; var9++) {
         String var12 = (String)var16.get(var9);
         float var8 = this.getTextLineWidthForGlyphs(var12, var3, var6, var5);
         var4.save();
         this.applyJustification(var1.justification, var4, var8);
         var8 = (float)(var10 - 1) * var7 / 2.0F;
         var4.translate(0.0F, (float)var9 * var7 - var8);
         this.drawGlyphTextLine(var12, var1, var2, var3, var4, var5, var6);
         var4.restore();
      }
   }

   private void drawTextWithFont(DocumentData var1, Font var2, Canvas var3) {
      Typeface var11 = this.getTypeface(var2);
      if (var11 != null) {
         String var10 = var1.text;
         TextDelegate var12 = this.lottieDrawable.getTextDelegate();
         String var13 = var10;
         if (var12 != null) {
            var13 = var12.getTextInternal(this.getName(), var10);
         }

         this.fillPaint.setTypeface(var11);
         BaseKeyframeAnimation var20 = this.textSizeCallbackAnimation;
         float var4;
         if (var20 != null) {
            var4 = (Float)var20.getValue();
         } else {
            var4 = var1.size;
         }

         float var7;
         float var16;
         label32: {
            this.fillPaint.setTextSize(Utils.dpScale() * var4);
            this.strokePaint.setTypeface(this.fillPaint.getTypeface());
            this.strokePaint.setTextSize(this.fillPaint.getTextSize());
            var7 = var1.lineHeight * Utils.dpScale();
            float var6 = (float)var1.tracking / 10.0F;
            BaseKeyframeAnimation var21 = this.trackingCallbackAnimation;
            if (var21 != null) {
               var16 = (Float)var21.getValue();
            } else {
               BaseKeyframeAnimation var22 = this.trackingAnimation;
               var16 = var6;
               if (var22 == null) {
                  break label32;
               }

               var16 = (Float)var22.getValue();
            }

            var16 = var6 + var16;
         }

         var4 = var16 * Utils.dpScale() * var4 / 100.0F;
         List var23 = this.getTextLines(var13);
         int var9 = var23.size();

         for (int var8 = 0; var8 < var9; var8++) {
            String var14 = (String)var23.get(var8);
            float var19 = this.strokePaint.measureText(var14);
            var16 = (float)(var14.length() - 1);
            var3.save();
            this.applyJustification(var1.justification, var3, var19 + var16 * var4);
            var16 = (float)(var9 - 1) * var7 / 2.0F;
            var3.translate(0.0F, (float)var8 * var7 - var16);
            this.drawFontTextLine(var14, var1, var3, var4);
            var3.restore();
         }
      }
   }

   private List<ContentGroup> getContentsForCharacter(FontCharacter var1) {
      if (this.contentsForCharacter.containsKey(var1)) {
         return this.contentsForCharacter.get(var1);
      } else {
         List var6 = var1.getShapes();
         int var3 = var6.size();
         ArrayList var5 = new ArrayList(var3);

         for (int var2 = 0; var2 < var3; var2++) {
            ShapeGroup var4 = (ShapeGroup)var6.get(var2);
            var5.add(new ContentGroup(this.lottieDrawable, this, var4));
         }

         this.contentsForCharacter.put(var1, var5);
         return var5;
      }
   }

   private float getTextLineWidthForGlyphs(String var1, Font var2, float var3, float var4) {
      float var5 = 0.0F;

      for (int var6 = 0; var6 < var1.length(); var6++) {
         int var7 = FontCharacter.hashFor(var1.charAt(var6), var2.getFamily(), var2.getStyle());
         FontCharacter var8 = this.composition.getCharacters().get(var7);
         if (var8 != null) {
            var5 = (float)((double)var5 + var8.getWidth() * (double)var3 * (double)Utils.dpScale() * (double)var4);
         }
      }

      return var5;
   }

   private List<String> getTextLines(String var1) {
      return Arrays.asList(var1.replaceAll("\r\n", "\r").replaceAll("\n", "\r").split("\r"));
   }

   private Typeface getTypeface(Font var1) {
      BaseKeyframeAnimation var2 = this.typefaceCallbackAnimation;
      if (var2 != null) {
         Typeface var3 = (Typeface)var2.getValue();
         if (var3 != null) {
            return var3;
         }
      }

      Typeface var4 = this.lottieDrawable.getTypeface(var1.getFamily(), var1.getStyle());
      return var4 != null ? var4 : var1.getTypeface();
   }

   private boolean isModifier(int var1) {
      boolean var2;
      if (Character.getType(var1) != 16
         && Character.getType(var1) != 27
         && Character.getType(var1) != 6
         && Character.getType(var1) != 28
         && Character.getType(var1) != 8
         && Character.getType(var1) != 19) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   @Override
   public <T> void addValueCallback(T var1, LottieValueCallback<T> var2) {
      super.addValueCallback(var1, var2);
      if (var1 == LottieProperty.COLOR) {
         var1 = this.colorCallbackAnimation;
         if (var1 != null) {
            this.removeAnimation(var1);
         }

         if (var2 == null) {
            this.colorCallbackAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var4 = new ValueCallbackKeyframeAnimation(var2);
            this.colorCallbackAnimation = var4;
            var4.addUpdateListener(this);
            this.addAnimation(this.colorCallbackAnimation);
         }
      } else if (var1 == LottieProperty.STROKE_COLOR) {
         var1 = this.strokeColorCallbackAnimation;
         if (var1 != null) {
            this.removeAnimation(var1);
         }

         if (var2 == null) {
            this.strokeColorCallbackAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var6 = new ValueCallbackKeyframeAnimation(var2);
            this.strokeColorCallbackAnimation = var6;
            var6.addUpdateListener(this);
            this.addAnimation(this.strokeColorCallbackAnimation);
         }
      } else if (var1 == LottieProperty.STROKE_WIDTH) {
         var1 = this.strokeWidthCallbackAnimation;
         if (var1 != null) {
            this.removeAnimation(var1);
         }

         if (var2 == null) {
            this.strokeWidthCallbackAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var8 = new ValueCallbackKeyframeAnimation(var2);
            this.strokeWidthCallbackAnimation = var8;
            var8.addUpdateListener(this);
            this.addAnimation(this.strokeWidthCallbackAnimation);
         }
      } else if (var1 == LottieProperty.TEXT_TRACKING) {
         var1 = this.trackingCallbackAnimation;
         if (var1 != null) {
            this.removeAnimation(var1);
         }

         if (var2 == null) {
            this.trackingCallbackAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var10 = new ValueCallbackKeyframeAnimation(var2);
            this.trackingCallbackAnimation = var10;
            var10.addUpdateListener(this);
            this.addAnimation(this.trackingCallbackAnimation);
         }
      } else if (var1 == LottieProperty.TEXT_SIZE) {
         var1 = this.textSizeCallbackAnimation;
         if (var1 != null) {
            this.removeAnimation(var1);
         }

         if (var2 == null) {
            this.textSizeCallbackAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var12 = new ValueCallbackKeyframeAnimation(var2);
            this.textSizeCallbackAnimation = var12;
            var12.addUpdateListener(this);
            this.addAnimation(this.textSizeCallbackAnimation);
         }
      } else if (var1 == LottieProperty.TYPEFACE) {
         var1 = this.typefaceCallbackAnimation;
         if (var1 != null) {
            this.removeAnimation(var1);
         }

         if (var2 == null) {
            this.typefaceCallbackAnimation = null;
         } else {
            ValueCallbackKeyframeAnimation var14 = new ValueCallbackKeyframeAnimation(var2);
            this.typefaceCallbackAnimation = var14;
            var14.addUpdateListener(this);
            this.addAnimation(this.typefaceCallbackAnimation);
         }
      } else if (var1 == LottieProperty.TEXT) {
         this.textAnimation.setStringValueCallback(var2);
      }
   }

   @Override
   void drawLayer(Canvas var1, Matrix var2, int var3) {
      var1.save();
      if (!this.lottieDrawable.useTextGlyphs()) {
         var1.concat(var2);
      }

      DocumentData var5 = this.textAnimation.getValue();
      Font var6 = this.composition.getFonts().get(var5.fontName);
      if (var6 == null) {
         var1.restore();
      } else {
         BaseKeyframeAnimation var7 = this.colorCallbackAnimation;
         if (var7 != null) {
            this.fillPaint.setColor((Integer)var7.getValue());
         } else {
            var7 = this.colorAnimation;
            if (var7 != null) {
               this.fillPaint.setColor((Integer)var7.getValue());
            } else {
               this.fillPaint.setColor(var5.color);
            }
         }

         var7 = this.strokeColorCallbackAnimation;
         if (var7 != null) {
            this.strokePaint.setColor((Integer)var7.getValue());
         } else {
            var7 = this.strokeColorAnimation;
            if (var7 != null) {
               this.strokePaint.setColor((Integer)var7.getValue());
            } else {
               this.strokePaint.setColor(var5.strokeColor);
            }
         }

         if (this.transform.getOpacity() == null) {
            var3 = 100;
         } else {
            var3 = this.transform.getOpacity().getValue();
         }

         var3 = var3 * 255 / 100;
         this.fillPaint.setAlpha(var3);
         this.strokePaint.setAlpha(var3);
         var7 = this.strokeWidthCallbackAnimation;
         if (var7 != null) {
            this.strokePaint.setStrokeWidth((Float)var7.getValue());
         } else {
            var7 = this.strokeWidthAnimation;
            if (var7 != null) {
               this.strokePaint.setStrokeWidth((Float)var7.getValue());
            } else {
               float var4 = Utils.getScale(var2);
               this.strokePaint.setStrokeWidth(var5.strokeWidth * Utils.dpScale() * var4);
            }
         }

         if (this.lottieDrawable.useTextGlyphs()) {
            this.drawTextGlyphs(var5, var2, var6, var1);
         } else {
            this.drawTextWithFont(var5, var6, var1);
         }

         var1.restore();
      }
   }

   @Override
   public void getBounds(RectF var1, Matrix var2, boolean var3) {
      super.getBounds(var1, var2, var3);
      var1.set(0.0F, 0.0F, (float)this.composition.getBounds().width(), (float)this.composition.getBounds().height());
   }
}
