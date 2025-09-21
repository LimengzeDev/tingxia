package com.google.android.exoplayer2.text.ttml;

import android.text.Layout.Alignment;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

final class TtmlStyle {
   public static final int FONT_SIZE_UNIT_EM = 2;
   public static final int FONT_SIZE_UNIT_PERCENT = 3;
   public static final int FONT_SIZE_UNIT_PIXEL = 1;
   private static final int OFF = 0;
   private static final int ON = 1;
   public static final int RUBY_TYPE_BASE = 2;
   public static final int RUBY_TYPE_CONTAINER = 1;
   public static final int RUBY_TYPE_DELIMITER = 4;
   public static final int RUBY_TYPE_TEXT = 3;
   public static final int STYLE_BOLD = 1;
   public static final int STYLE_BOLD_ITALIC = 3;
   public static final int STYLE_ITALIC = 2;
   public static final int STYLE_NORMAL = 0;
   public static final int UNSPECIFIED = -1;
   public static final float UNSPECIFIED_SHEAR = Float.MAX_VALUE;
   private int backgroundColor;
   private int bold;
   private int fontColor;
   private String fontFamily;
   private float fontSize;
   private int fontSizeUnit;
   private boolean hasBackgroundColor;
   private boolean hasFontColor;
   private String id;
   private int italic;
   private int linethrough = -1;
   private Alignment multiRowAlign;
   private int rubyPosition;
   private int rubyType;
   private float shearPercentage;
   private Alignment textAlign;
   private int textCombine;
   private TextEmphasis textEmphasis;
   private int underline = -1;

   public TtmlStyle() {
      this.bold = -1;
      this.italic = -1;
      this.fontSizeUnit = -1;
      this.rubyType = -1;
      this.rubyPosition = -1;
      this.textCombine = -1;
      this.shearPercentage = Float.MAX_VALUE;
   }

   private TtmlStyle inherit(TtmlStyle var1, boolean var2) {
      if (var1 != null) {
         if (!this.hasFontColor && var1.hasFontColor) {
            this.setFontColor(var1.fontColor);
         }

         if (this.bold == -1) {
            this.bold = var1.bold;
         }

         if (this.italic == -1) {
            this.italic = var1.italic;
         }

         if (this.fontFamily == null) {
            String var4 = var1.fontFamily;
            if (var4 != null) {
               this.fontFamily = var4;
            }
         }

         if (this.linethrough == -1) {
            this.linethrough = var1.linethrough;
         }

         if (this.underline == -1) {
            this.underline = var1.underline;
         }

         if (this.rubyPosition == -1) {
            this.rubyPosition = var1.rubyPosition;
         }

         if (this.textAlign == null) {
            Alignment var5 = var1.textAlign;
            if (var5 != null) {
               this.textAlign = var5;
            }
         }

         if (this.multiRowAlign == null) {
            Alignment var6 = var1.multiRowAlign;
            if (var6 != null) {
               this.multiRowAlign = var6;
            }
         }

         if (this.textCombine == -1) {
            this.textCombine = var1.textCombine;
         }

         if (this.fontSizeUnit == -1) {
            this.fontSizeUnit = var1.fontSizeUnit;
            this.fontSize = var1.fontSize;
         }

         if (this.textEmphasis == null) {
            this.textEmphasis = var1.textEmphasis;
         }

         if (this.shearPercentage == Float.MAX_VALUE) {
            this.shearPercentage = var1.shearPercentage;
         }

         if (var2 && !this.hasBackgroundColor && var1.hasBackgroundColor) {
            this.setBackgroundColor(var1.backgroundColor);
         }

         if (var2 && this.rubyType == -1) {
            int var3 = var1.rubyType;
            if (var3 != -1) {
               this.rubyType = var3;
            }
         }
      }

      return this;
   }

   public TtmlStyle chain(TtmlStyle var1) {
      return this.inherit(var1, true);
   }

   public int getBackgroundColor() {
      if (this.hasBackgroundColor) {
         return this.backgroundColor;
      } else {
         throw new IllegalStateException("Background color has not been defined.");
      }
   }

   public int getFontColor() {
      if (this.hasFontColor) {
         return this.fontColor;
      } else {
         throw new IllegalStateException("Font color has not been defined.");
      }
   }

   public String getFontFamily() {
      return this.fontFamily;
   }

   public float getFontSize() {
      return this.fontSize;
   }

   public int getFontSizeUnit() {
      return this.fontSizeUnit;
   }

   public String getId() {
      return this.id;
   }

   public Alignment getMultiRowAlign() {
      return this.multiRowAlign;
   }

   public int getRubyPosition() {
      return this.rubyPosition;
   }

   public int getRubyType() {
      return this.rubyType;
   }

   public float getShearPercentage() {
      return this.shearPercentage;
   }

   public int getStyle() {
      int var1 = this.bold;
      if (var1 == -1 && this.italic == -1) {
         return -1;
      } else {
         byte var2 = 0;
         byte var3;
         if (var1 == 1) {
            var3 = 1;
         } else {
            var3 = 0;
         }

         if (this.italic == 1) {
            var2 = 2;
         }

         return var3 | var2;
      }
   }

   public Alignment getTextAlign() {
      return this.textAlign;
   }

   public boolean getTextCombine() {
      int var1 = this.textCombine;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public TextEmphasis getTextEmphasis() {
      return this.textEmphasis;
   }

   public boolean hasBackgroundColor() {
      return this.hasBackgroundColor;
   }

   public boolean hasFontColor() {
      return this.hasFontColor;
   }

   public TtmlStyle inherit(TtmlStyle var1) {
      return this.inherit(var1, false);
   }

   public boolean isLinethrough() {
      int var1 = this.linethrough;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public boolean isUnderline() {
      int var1 = this.underline;
      boolean var2 = true;
      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public TtmlStyle setBackgroundColor(int var1) {
      this.backgroundColor = var1;
      this.hasBackgroundColor = true;
      return this;
   }

   public TtmlStyle setBold(boolean var1) {
      this.bold = var1;
      return this;
   }

   public TtmlStyle setFontColor(int var1) {
      this.fontColor = var1;
      this.hasFontColor = true;
      return this;
   }

   public TtmlStyle setFontFamily(String var1) {
      this.fontFamily = var1;
      return this;
   }

   public TtmlStyle setFontSize(float var1) {
      this.fontSize = var1;
      return this;
   }

   public TtmlStyle setFontSizeUnit(int var1) {
      this.fontSizeUnit = var1;
      return this;
   }

   public TtmlStyle setId(String var1) {
      this.id = var1;
      return this;
   }

   public TtmlStyle setItalic(boolean var1) {
      this.italic = var1;
      return this;
   }

   public TtmlStyle setLinethrough(boolean var1) {
      this.linethrough = var1;
      return this;
   }

   public TtmlStyle setMultiRowAlign(Alignment var1) {
      this.multiRowAlign = var1;
      return this;
   }

   public TtmlStyle setRubyPosition(int var1) {
      this.rubyPosition = var1;
      return this;
   }

   public TtmlStyle setRubyType(int var1) {
      this.rubyType = var1;
      return this;
   }

   public TtmlStyle setShearPercentage(float var1) {
      this.shearPercentage = var1;
      return this;
   }

   public TtmlStyle setTextAlign(Alignment var1) {
      this.textAlign = var1;
      return this;
   }

   public TtmlStyle setTextCombine(boolean var1) {
      this.textCombine = var1;
      return this;
   }

   public TtmlStyle setTextEmphasis(TextEmphasis var1) {
      this.textEmphasis = var1;
      return this;
   }

   public TtmlStyle setUnderline(boolean var1) {
      this.underline = var1;
      return this;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface FontSizeUnit {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface RubyType {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface StyleFlags {
   }
}
