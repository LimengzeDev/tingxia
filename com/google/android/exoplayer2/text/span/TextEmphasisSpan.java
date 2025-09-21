package com.google.android.exoplayer2.text.span;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class TextEmphasisSpan implements LanguageFeatureSpan {
   public static final int MARK_FILL_FILLED = 1;
   public static final int MARK_FILL_OPEN = 2;
   public static final int MARK_FILL_UNKNOWN = 0;
   public static final int MARK_SHAPE_CIRCLE = 1;
   public static final int MARK_SHAPE_DOT = 2;
   public static final int MARK_SHAPE_NONE = 0;
   public static final int MARK_SHAPE_SESAME = 3;
   public int markFill;
   public int markShape;
   public final int position;

   public TextEmphasisSpan(int var1, int var2, int var3) {
      this.markShape = var1;
      this.markFill = var2;
      this.position = var3;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface MarkFill {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface MarkShape {
   }
}
