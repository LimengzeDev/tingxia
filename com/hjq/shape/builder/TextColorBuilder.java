package com.hjq.shape.builder;

import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.text.SpannableString;
import android.widget.TextView;
import com.hjq.shape.span.LinearGradientFontSpan;
import com.hjq.shape.span.MultiFontSpan;
import com.hjq.shape.span.StrokeFontSpan;
import com.hjq.shape.styleable.ITextColorStyleable;

public final class TextColorBuilder {
   private Integer mTextCheckedColor;
   private int mTextColor;
   private Integer mTextDisabledColor;
   private Integer mTextFocusedColor;
   private int[] mTextGradientColors;
   private int mTextGradientOrientation;
   private Integer mTextPressedColor;
   private Integer mTextSelectedColor;
   private int mTextStrokeColor;
   private int mTextStrokeSize;
   private final TextView mTextView;

   public TextColorBuilder(TextView var1, TypedArray var2, ITextColorStyleable var3) {
      this.mTextView = var1;
      this.mTextColor = var2.getColor(var3.getTextColorStyleable(), var1.getTextColors().getDefaultColor());
      if (var2.hasValue(var3.getTextPressedColorStyleable())) {
         this.mTextPressedColor = var2.getColor(var3.getTextPressedColorStyleable(), this.mTextColor);
      }

      if (var3.getTextCheckedColorStyleable() > 0 && var2.hasValue(var3.getTextCheckedColorStyleable())) {
         this.mTextCheckedColor = var2.getColor(var3.getTextCheckedColorStyleable(), this.mTextColor);
      }

      if (var2.hasValue(var3.getTextDisabledColorStyleable())) {
         this.mTextDisabledColor = var2.getColor(var3.getTextDisabledColorStyleable(), this.mTextColor);
      }

      if (var2.hasValue(var3.getTextFocusedColorStyleable())) {
         this.mTextFocusedColor = var2.getColor(var3.getTextFocusedColorStyleable(), this.mTextColor);
      }

      if (var2.hasValue(var3.getTextSelectedColorStyleable())) {
         this.mTextSelectedColor = var2.getColor(var3.getTextSelectedColorStyleable(), this.mTextColor);
      }

      if (var2.hasValue(var3.getTextStartColorStyleable()) && var2.hasValue(var3.getTextEndColorStyleable())) {
         if (var2.hasValue(var3.getTextCenterColorStyleable())) {
            this.mTextGradientColors = new int[]{
               var2.getColor(var3.getTextStartColorStyleable(), this.mTextColor),
               var2.getColor(var3.getTextCenterColorStyleable(), this.mTextColor),
               var2.getColor(var3.getTextEndColorStyleable(), this.mTextColor)
            };
         } else {
            this.mTextGradientColors = new int[]{
               var2.getColor(var3.getTextStartColorStyleable(), this.mTextColor), var2.getColor(var3.getTextEndColorStyleable(), this.mTextColor)
            };
         }
      }

      this.mTextGradientOrientation = var2.getColor(var3.getTextGradientOrientationStyleable(), 0);
      if (var2.hasValue(var3.getTextStrokeColorStyleable())) {
         this.mTextStrokeColor = var2.getColor(var3.getTextStrokeColorStyleable(), 0);
      }

      if (var2.hasValue(var3.getTextStrokeSizeStyleable())) {
         this.mTextStrokeSize = var2.getDimensionPixelSize(var3.getTextStrokeSizeStyleable(), 0);
      }
   }

   public ColorStateList buildColorState() {
      Integer var5 = this.mTextPressedColor;
      if (var5 == null
         && this.mTextCheckedColor == null
         && this.mTextDisabledColor == null
         && this.mTextFocusedColor == null
         && this.mTextSelectedColor == null) {
         return ColorStateList.valueOf(this.mTextColor);
      } else {
         int[][] var3 = new int[6][];
         int[] var4 = new int[6];
         byte var2;
         if (var5 != null) {
            var3[0] = new int[]{16842919};
            var4[0] = var5;
            var2 = 1;
         } else {
            var2 = 0;
         }

         var5 = this.mTextCheckedColor;
         int var1 = var2;
         if (var5 != null) {
            var3[var2] = new int[]{16842912};
            var4[var2] = var5;
            var1 = var2 + 1;
         }

         var5 = this.mTextDisabledColor;
         var2 = var1;
         if (var5 != null) {
            var3[var1] = new int[]{-16842910};
            var4[var1] = var5;
            var2 = var1 + 1;
         }

         var5 = this.mTextFocusedColor;
         var1 = var2;
         if (var5 != null) {
            var3[var2] = new int[]{16842908};
            var4[var2] = var5;
            var1 = var2 + 1;
         }

         var5 = this.mTextSelectedColor;
         var2 = var1;
         if (var5 != null) {
            var3[var1] = new int[]{16842913};
            var4[var1] = var5;
            var2 = var1 + 1;
         }

         var3[var2] = new int[0];
         var4[var2] = this.mTextColor;
         var1 = var2 + 1;
         if (var1 != 6) {
            int[][] var6 = new int[var1][];
            int[] var15 = new int[var1];
            System.arraycopy(var3, 0, var6, 0, var1);
            System.arraycopy(var4, 0, var15, 0, var1);
            var3 = var6;
            var4 = var15;
         }

         return new ColorStateList(var3, var4);
      }
   }

   public SpannableString buildTextSpannable(CharSequence var1) {
      SpannableString var4 = new SpannableString(var1);
      boolean var2 = this.isTextGradientColors();
      StrokeFontSpan var3 = null;
      LinearGradientFontSpan var5;
      if (var2) {
         var5 = new LinearGradientFontSpan()
            .setTextGradientColor(this.mTextGradientColors)
            .setTextGradientOrientation(this.mTextGradientOrientation)
            .setTextGradientPositions(null);
      } else {
         var5 = null;
      }

      if (this.isTextStrokeColor()) {
         var3 = new StrokeFontSpan().setTextStrokeColor(this.mTextStrokeColor).setTextStrokeSize(this.mTextStrokeSize);
      }

      if (var5 != null && var3 != null) {
         var4.setSpan(new MultiFontSpan(var3, var5), 0, var4.length(), 33);
      } else if (var5 != null) {
         var4.setSpan(var5, 0, var4.length(), 33);
      } else if (var3 != null) {
         var4.setSpan(var3, 0, var4.length(), 33);
      }

      return var4;
   }

   public void clearTextSpannable() {
      this.mTextStrokeColor = 0;
      this.mTextStrokeSize = 0;
      if (!this.isTextGradientColors()) {
         this.mTextView.setTextColor(this.mTextColor);
      }

      TextView var1 = this.mTextView;
      var1.setText(var1.getText().toString());
   }

   public Integer getTextCheckedColor() {
      return this.mTextCheckedColor;
   }

   public int getTextColor() {
      return this.mTextColor;
   }

   public Integer getTextDisabledColor() {
      return this.mTextDisabledColor;
   }

   public Integer getTextFocusedColor() {
      return this.mTextFocusedColor;
   }

   public int[] getTextGradientColors() {
      return this.mTextGradientColors;
   }

   public int getTextGradientOrientation() {
      return this.mTextGradientOrientation;
   }

   public Integer getTextPressedColor() {
      return this.mTextPressedColor;
   }

   public Integer getTextSelectedColor() {
      return this.mTextSelectedColor;
   }

   public int getTextStrokeColor() {
      return this.mTextStrokeColor;
   }

   public int getTextStrokeSize() {
      return this.mTextStrokeSize;
   }

   public void intoTextColor() {
      this.mTextView.setTextColor(this.buildColorState());
      if (this.isTextGradientColors() || this.isTextStrokeColor()) {
         TextView var1 = this.mTextView;
         var1.setText(this.buildTextSpannable(var1.getText()));
      }
   }

   public boolean isTextGradientColors() {
      int[] var2 = this.mTextGradientColors;
      boolean var1;
      if (var2 != null && var2.length > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public boolean isTextStrokeColor() {
      boolean var1;
      if (this.mTextStrokeColor != 0 && this.mTextStrokeSize > 0) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public TextColorBuilder setTextCheckedColor(Integer var1) {
      this.mTextCheckedColor = var1;
      return this;
   }

   public TextColorBuilder setTextColor(int var1) {
      this.mTextColor = var1;
      return this;
   }

   public TextColorBuilder setTextDisabledColor(Integer var1) {
      this.mTextDisabledColor = var1;
      return this;
   }

   public TextColorBuilder setTextFocusedColor(Integer var1) {
      this.mTextFocusedColor = var1;
      return this;
   }

   public TextColorBuilder setTextGradientColors(int var1, int var2) {
      return this.setTextGradientColors(new int[]{var1, var2});
   }

   public TextColorBuilder setTextGradientColors(int var1, int var2, int var3) {
      return this.setTextGradientColors(new int[]{var1, var2, var3});
   }

   public TextColorBuilder setTextGradientColors(int[] var1) {
      this.mTextGradientColors = var1;
      return this;
   }

   public TextColorBuilder setTextGradientOrientation(int var1) {
      this.mTextGradientOrientation = var1;
      return this;
   }

   public TextColorBuilder setTextPressedColor(Integer var1) {
      this.mTextPressedColor = var1;
      return this;
   }

   public TextColorBuilder setTextSelectedColor(Integer var1) {
      this.mTextSelectedColor = var1;
      return this;
   }

   public TextColorBuilder setTextStrokeColor(int var1) {
      this.mTextStrokeColor = var1;
      return this;
   }

   public TextColorBuilder setTextStrokeSize(int var1) {
      this.mTextStrokeSize = var1;
      return this;
   }
}
