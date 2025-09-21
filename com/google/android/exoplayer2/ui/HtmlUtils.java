package com.google.android.exoplayer2.ui;

import android.graphics.Color;
import com.google.android.exoplayer2.util.Util;

final class HtmlUtils {
   private HtmlUtils() {
   }

   public static String cssAllClassDescendantsSelector(String var0) {
      StringBuilder var1 = new StringBuilder(String.valueOf(var0).length() + 5 + String.valueOf(var0).length());
      var1.append(".");
      var1.append(var0);
      var1.append(",.");
      var1.append(var0);
      var1.append(" *");
      return var1.toString();
   }

   public static String toCssRgba(int var0) {
      return Util.formatInvariant("rgba(%d,%d,%d,%.3f)", Color.red(var0), Color.green(var0), Color.blue(var0), (double)Color.alpha(var0) / 255.0);
   }
}
