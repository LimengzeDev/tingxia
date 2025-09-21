package com.google.android.exoplayer2.text.span;

import android.text.Spannable;

public final class SpanUtil {
   private SpanUtil() {
   }

   public static void addOrReplaceSpan(Spannable var0, Object var1, int var2, int var3, int var4) {
      for (Object var8 : var0.getSpans(var2, var3, var1.getClass())) {
         if (var0.getSpanStart(var8) == var2 && var0.getSpanEnd(var8) == var3 && var0.getSpanFlags(var8) == var4) {
            var0.removeSpan(var8);
         }
      }

      var0.setSpan(var1, var2, var3, var4);
   }
}
