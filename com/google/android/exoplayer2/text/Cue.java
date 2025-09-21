package com.google.android.exoplayer2.text;

import android.graphics.Bitmap;
import android.os.Bundle;
import android.text.Spanned;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Objects;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import org.checkerframework.dataflow.qual.Pure;

public final class Cue implements Bundleable {
   public static final int ANCHOR_TYPE_END = 2;
   public static final int ANCHOR_TYPE_MIDDLE = 1;
   public static final int ANCHOR_TYPE_START = 0;
   public static final Bundleable.Creator<Cue> CREATOR = Cue$$ExternalSyntheticLambda0.INSTANCE;
   public static final float DIMEN_UNSET = -Float.MAX_VALUE;
   public static final Cue EMPTY = new Cue.Builder().setText("").build();
   private static final int FIELD_BITMAP = 3;
   private static final int FIELD_BITMAP_HEIGHT = 12;
   private static final int FIELD_LINE = 4;
   private static final int FIELD_LINE_ANCHOR = 6;
   private static final int FIELD_LINE_TYPE = 5;
   private static final int FIELD_MULTI_ROW_ALIGNMENT = 2;
   private static final int FIELD_POSITION = 7;
   private static final int FIELD_POSITION_ANCHOR = 8;
   private static final int FIELD_SHEAR_DEGREES = 16;
   private static final int FIELD_SIZE = 11;
   private static final int FIELD_TEXT = 0;
   private static final int FIELD_TEXT_ALIGNMENT = 1;
   private static final int FIELD_TEXT_SIZE = 10;
   private static final int FIELD_TEXT_SIZE_TYPE = 9;
   private static final int FIELD_VERTICAL_TYPE = 15;
   private static final int FIELD_WINDOW_COLOR = 13;
   private static final int FIELD_WINDOW_COLOR_SET = 14;
   public static final int LINE_TYPE_FRACTION = 0;
   public static final int LINE_TYPE_NUMBER = 1;
   public static final int TEXT_SIZE_TYPE_ABSOLUTE = 2;
   public static final int TEXT_SIZE_TYPE_FRACTIONAL = 0;
   public static final int TEXT_SIZE_TYPE_FRACTIONAL_IGNORE_PADDING = 1;
   public static final int TYPE_UNSET = Integer.MIN_VALUE;
   public static final int VERTICAL_TYPE_LR = 2;
   public static final int VERTICAL_TYPE_RL = 1;
   public final Bitmap bitmap;
   public final float bitmapHeight;
   public final float line;
   public final int lineAnchor;
   public final int lineType;
   public final Alignment multiRowAlignment;
   public final float position;
   public final int positionAnchor;
   public final float shearDegrees;
   public final float size;
   public final CharSequence text;
   public final Alignment textAlignment;
   public final float textSize;
   public final int textSizeType;
   public final int verticalType;
   public final int windowColor;
   public final boolean windowColorSet;

   @Deprecated
   public Cue(CharSequence var1) {
      this(var1, null, -Float.MAX_VALUE, Integer.MIN_VALUE, Integer.MIN_VALUE, -Float.MAX_VALUE, Integer.MIN_VALUE, -Float.MAX_VALUE);
   }

   @Deprecated
   public Cue(CharSequence var1, Alignment var2, float var3, int var4, int var5, float var6, int var7, float var8) {
      this(var1, var2, var3, var4, var5, var6, var7, var8, false, -16777216);
   }

   @Deprecated
   public Cue(CharSequence var1, Alignment var2, float var3, int var4, int var5, float var6, int var7, float var8, int var9, float var10) {
      this(var1, var2, null, null, var3, var4, var5, var6, var7, var9, var10, var8, -Float.MAX_VALUE, false, -16777216, Integer.MIN_VALUE, 0.0F);
   }

   @Deprecated
   public Cue(CharSequence var1, Alignment var2, float var3, int var4, int var5, float var6, int var7, float var8, boolean var9, int var10) {
      this(
         var1,
         var2,
         null,
         null,
         var3,
         var4,
         var5,
         var6,
         var7,
         Integer.MIN_VALUE,
         -Float.MAX_VALUE,
         var8,
         -Float.MAX_VALUE,
         var9,
         var10,
         Integer.MIN_VALUE,
         0.0F
      );
   }

   private Cue(
      CharSequence var1,
      Alignment var2,
      Alignment var3,
      Bitmap var4,
      float var5,
      int var6,
      int var7,
      float var8,
      int var9,
      int var10,
      float var11,
      float var12,
      float var13,
      boolean var14,
      int var15,
      int var16,
      float var17
   ) {
      if (var1 == null) {
         Assertions.checkNotNull(var4);
      } else {
         boolean var18;
         if (var4 == null) {
            var18 = true;
         } else {
            var18 = false;
         }

         Assertions.checkArgument(var18);
      }

      if (var1 instanceof Spanned) {
         this.text = SpannedString.valueOf(var1);
      } else if (var1 != null) {
         this.text = var1.toString();
      } else {
         this.text = null;
      }

      this.textAlignment = var2;
      this.multiRowAlignment = var3;
      this.bitmap = var4;
      this.line = var5;
      this.lineType = var6;
      this.lineAnchor = var7;
      this.position = var8;
      this.positionAnchor = var9;
      this.size = var12;
      this.bitmapHeight = var13;
      this.windowColorSet = var14;
      this.windowColor = var15;
      this.textSizeType = var10;
      this.textSize = var11;
      this.verticalType = var16;
      this.shearDegrees = var17;
   }

   private static final Cue fromBundle(Bundle var0) {
      Cue.Builder var1 = new Cue.Builder();
      CharSequence var2 = var0.getCharSequence(keyForField(0));
      if (var2 != null) {
         var1.setText(var2);
      }

      Alignment var3 = (Alignment)var0.getSerializable(keyForField(1));
      if (var3 != null) {
         var1.setTextAlignment(var3);
      }

      Alignment var4 = (Alignment)var0.getSerializable(keyForField(2));
      if (var4 != null) {
         var1.setMultiRowAlignment(var4);
      }

      Bitmap var5 = (Bitmap)var0.getParcelable(keyForField(3));
      if (var5 != null) {
         var1.setBitmap(var5);
      }

      if (var0.containsKey(keyForField(4)) && var0.containsKey(keyForField(5))) {
         var1.setLine(var0.getFloat(keyForField(4)), var0.getInt(keyForField(5)));
      }

      if (var0.containsKey(keyForField(6))) {
         var1.setLineAnchor(var0.getInt(keyForField(6)));
      }

      if (var0.containsKey(keyForField(7))) {
         var1.setPosition(var0.getFloat(keyForField(7)));
      }

      if (var0.containsKey(keyForField(8))) {
         var1.setPositionAnchor(var0.getInt(keyForField(8)));
      }

      if (var0.containsKey(keyForField(10)) && var0.containsKey(keyForField(9))) {
         var1.setTextSize(var0.getFloat(keyForField(10)), var0.getInt(keyForField(9)));
      }

      if (var0.containsKey(keyForField(11))) {
         var1.setSize(var0.getFloat(keyForField(11)));
      }

      if (var0.containsKey(keyForField(12))) {
         var1.setBitmapHeight(var0.getFloat(keyForField(12)));
      }

      if (var0.containsKey(keyForField(13))) {
         var1.setWindowColor(var0.getInt(keyForField(13)));
      }

      if (!var0.getBoolean(keyForField(14), false)) {
         var1.clearWindowColor();
      }

      if (var0.containsKey(keyForField(15))) {
         var1.setVerticalType(var0.getInt(keyForField(15)));
      }

      if (var0.containsKey(keyForField(16))) {
         var1.setShearDegrees(var0.getFloat(keyForField(16)));
      }

      return var1.build();
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   public Cue.Builder buildUpon() {
      return new Cue.Builder(this);
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Cue var4 = (Cue)var1;
         if (TextUtils.equals(this.text, var4.text) && this.textAlignment == var4.textAlignment && this.multiRowAlignment == var4.multiRowAlignment) {
            Bitmap var3 = this.bitmap;
            if (var3 == null) {
               if (var4.bitmap != null) {
                  return false;
               }
            } else {
               var1 = var4.bitmap;
               if (var1 == null || !var3.sameAs(var1)) {
                  return false;
               }
            }

            if (this.line == var4.line
               && this.lineType == var4.lineType
               && this.lineAnchor == var4.lineAnchor
               && this.position == var4.position
               && this.positionAnchor == var4.positionAnchor
               && this.size == var4.size
               && this.bitmapHeight == var4.bitmapHeight
               && this.windowColorSet == var4.windowColorSet
               && this.windowColor == var4.windowColor
               && this.textSizeType == var4.textSizeType
               && this.textSize == var4.textSize
               && this.verticalType == var4.verticalType
               && this.shearDegrees == var4.shearDegrees) {
               return var2;
            }
         }

         return false;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hashCode(
         new Object[]{
            this.text,
            this.textAlignment,
            this.multiRowAlignment,
            this.bitmap,
            this.line,
            this.lineType,
            this.lineAnchor,
            this.position,
            this.positionAnchor,
            this.size,
            this.bitmapHeight,
            this.windowColorSet,
            this.windowColor,
            this.textSizeType,
            this.textSize,
            this.verticalType,
            this.shearDegrees
         }
      );
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putCharSequence(keyForField(0), this.text);
      var1.putSerializable(keyForField(1), this.textAlignment);
      var1.putSerializable(keyForField(2), this.multiRowAlignment);
      var1.putParcelable(keyForField(3), this.bitmap);
      var1.putFloat(keyForField(4), this.line);
      var1.putInt(keyForField(5), this.lineType);
      var1.putInt(keyForField(6), this.lineAnchor);
      var1.putFloat(keyForField(7), this.position);
      var1.putInt(keyForField(8), this.positionAnchor);
      var1.putInt(keyForField(9), this.textSizeType);
      var1.putFloat(keyForField(10), this.textSize);
      var1.putFloat(keyForField(11), this.size);
      var1.putFloat(keyForField(12), this.bitmapHeight);
      var1.putBoolean(keyForField(14), this.windowColorSet);
      var1.putInt(keyForField(13), this.windowColor);
      var1.putInt(keyForField(15), this.verticalType);
      var1.putFloat(keyForField(16), this.shearDegrees);
      return var1;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface AnchorType {
   }

   public static final class Builder {
      private Bitmap bitmap;
      private float bitmapHeight;
      private float line;
      private int lineAnchor;
      private int lineType;
      private Alignment multiRowAlignment;
      private float position;
      private int positionAnchor;
      private float shearDegrees;
      private float size;
      private CharSequence text;
      private Alignment textAlignment;
      private float textSize;
      private int textSizeType;
      private int verticalType;
      private int windowColor;
      private boolean windowColorSet;

      public Builder() {
         this.text = null;
         this.bitmap = null;
         this.textAlignment = null;
         this.multiRowAlignment = null;
         this.line = -Float.MAX_VALUE;
         this.lineType = Integer.MIN_VALUE;
         this.lineAnchor = Integer.MIN_VALUE;
         this.position = -Float.MAX_VALUE;
         this.positionAnchor = Integer.MIN_VALUE;
         this.textSizeType = Integer.MIN_VALUE;
         this.textSize = -Float.MAX_VALUE;
         this.size = -Float.MAX_VALUE;
         this.bitmapHeight = -Float.MAX_VALUE;
         this.windowColorSet = false;
         this.windowColor = -16777216;
         this.verticalType = Integer.MIN_VALUE;
      }

      private Builder(Cue var1) {
         this.text = var1.text;
         this.bitmap = var1.bitmap;
         this.textAlignment = var1.textAlignment;
         this.multiRowAlignment = var1.multiRowAlignment;
         this.line = var1.line;
         this.lineType = var1.lineType;
         this.lineAnchor = var1.lineAnchor;
         this.position = var1.position;
         this.positionAnchor = var1.positionAnchor;
         this.textSizeType = var1.textSizeType;
         this.textSize = var1.textSize;
         this.size = var1.size;
         this.bitmapHeight = var1.bitmapHeight;
         this.windowColorSet = var1.windowColorSet;
         this.windowColor = var1.windowColor;
         this.verticalType = var1.verticalType;
         this.shearDegrees = var1.shearDegrees;
      }

      public Cue build() {
         return new Cue(
            this.text,
            this.textAlignment,
            this.multiRowAlignment,
            this.bitmap,
            this.line,
            this.lineType,
            this.lineAnchor,
            this.position,
            this.positionAnchor,
            this.textSizeType,
            this.textSize,
            this.size,
            this.bitmapHeight,
            this.windowColorSet,
            this.windowColor,
            this.verticalType,
            this.shearDegrees
         );
      }

      public Cue.Builder clearWindowColor() {
         this.windowColorSet = false;
         return this;
      }

      @Pure
      public Bitmap getBitmap() {
         return this.bitmap;
      }

      @Pure
      public float getBitmapHeight() {
         return this.bitmapHeight;
      }

      @Pure
      public float getLine() {
         return this.line;
      }

      @Pure
      public int getLineAnchor() {
         return this.lineAnchor;
      }

      @Pure
      public int getLineType() {
         return this.lineType;
      }

      @Pure
      public float getPosition() {
         return this.position;
      }

      @Pure
      public int getPositionAnchor() {
         return this.positionAnchor;
      }

      @Pure
      public float getSize() {
         return this.size;
      }

      @Pure
      public CharSequence getText() {
         return this.text;
      }

      @Pure
      public Alignment getTextAlignment() {
         return this.textAlignment;
      }

      @Pure
      public float getTextSize() {
         return this.textSize;
      }

      @Pure
      public int getTextSizeType() {
         return this.textSizeType;
      }

      @Pure
      public int getVerticalType() {
         return this.verticalType;
      }

      @Pure
      public int getWindowColor() {
         return this.windowColor;
      }

      public boolean isWindowColorSet() {
         return this.windowColorSet;
      }

      public Cue.Builder setBitmap(Bitmap var1) {
         this.bitmap = var1;
         return this;
      }

      public Cue.Builder setBitmapHeight(float var1) {
         this.bitmapHeight = var1;
         return this;
      }

      public Cue.Builder setLine(float var1, int var2) {
         this.line = var1;
         this.lineType = var2;
         return this;
      }

      public Cue.Builder setLineAnchor(int var1) {
         this.lineAnchor = var1;
         return this;
      }

      public Cue.Builder setMultiRowAlignment(Alignment var1) {
         this.multiRowAlignment = var1;
         return this;
      }

      public Cue.Builder setPosition(float var1) {
         this.position = var1;
         return this;
      }

      public Cue.Builder setPositionAnchor(int var1) {
         this.positionAnchor = var1;
         return this;
      }

      public Cue.Builder setShearDegrees(float var1) {
         this.shearDegrees = var1;
         return this;
      }

      public Cue.Builder setSize(float var1) {
         this.size = var1;
         return this;
      }

      public Cue.Builder setText(CharSequence var1) {
         this.text = var1;
         return this;
      }

      public Cue.Builder setTextAlignment(Alignment var1) {
         this.textAlignment = var1;
         return this;
      }

      public Cue.Builder setTextSize(float var1, int var2) {
         this.textSize = var1;
         this.textSizeType = var2;
         return this;
      }

      public Cue.Builder setVerticalType(int var1) {
         this.verticalType = var1;
         return this;
      }

      public Cue.Builder setWindowColor(int var1) {
         this.windowColor = var1;
         this.windowColorSet = true;
         return this;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface LineType {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface TextSizeType {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface VerticalType {
   }
}
