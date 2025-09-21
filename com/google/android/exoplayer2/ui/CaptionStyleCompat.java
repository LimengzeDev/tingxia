package com.google.android.exoplayer2.ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager.CaptionStyle;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class CaptionStyleCompat {
   public static final CaptionStyleCompat DEFAULT = new CaptionStyleCompat(-1, -16777216, 0, 0, -1, null);
   public static final int EDGE_TYPE_DEPRESSED = 4;
   public static final int EDGE_TYPE_DROP_SHADOW = 2;
   public static final int EDGE_TYPE_NONE = 0;
   public static final int EDGE_TYPE_OUTLINE = 1;
   public static final int EDGE_TYPE_RAISED = 3;
   public static final int USE_TRACK_COLOR_SETTINGS = 1;
   public final int backgroundColor;
   public final int edgeColor;
   public final int edgeType;
   public final int foregroundColor;
   public final Typeface typeface;
   public final int windowColor;

   public CaptionStyleCompat(int var1, int var2, int var3, int var4, int var5, Typeface var6) {
      this.foregroundColor = var1;
      this.backgroundColor = var2;
      this.windowColor = var3;
      this.edgeType = var4;
      this.edgeColor = var5;
      this.typeface = var6;
   }

   public static CaptionStyleCompat createFromCaptionStyle(CaptionStyle var0) {
      return Util.SDK_INT >= 21 ? createFromCaptionStyleV21(var0) : createFromCaptionStyleV19(var0);
   }

   private static CaptionStyleCompat createFromCaptionStyleV19(CaptionStyle var0) {
      return new CaptionStyleCompat(var0.foregroundColor, var0.backgroundColor, 0, var0.edgeType, var0.edgeColor, var0.getTypeface());
   }

   private static CaptionStyleCompat createFromCaptionStyleV21(CaptionStyle var0) {
      int var1;
      if (var0.hasForegroundColor()) {
         var1 = var0.foregroundColor;
      } else {
         var1 = DEFAULT.foregroundColor;
      }

      int var2;
      if (var0.hasBackgroundColor()) {
         var2 = var0.backgroundColor;
      } else {
         var2 = DEFAULT.backgroundColor;
      }

      int var3;
      if (var0.hasWindowColor()) {
         var3 = var0.windowColor;
      } else {
         var3 = DEFAULT.windowColor;
      }

      int var4;
      if (var0.hasEdgeType()) {
         var4 = var0.edgeType;
      } else {
         var4 = DEFAULT.edgeType;
      }

      int var5;
      if (var0.hasEdgeColor()) {
         var5 = var0.edgeColor;
      } else {
         var5 = DEFAULT.edgeColor;
      }

      return new CaptionStyleCompat(var1, var2, var3, var4, var5, var0.getTypeface());
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface EdgeType {
   }
}
