package com.google.android.exoplayer2.ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import com.google.android.exoplayer2.text.Cue.Builder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.Predicate;

final class SubtitleViewUtils {
   private SubtitleViewUtils() {
   }

   public static void removeAllEmbeddedStyling(Builder var0) {
      var0.clearWindowColor();
      if (var0.getText() instanceof Spanned) {
         if (!(var0.getText() instanceof Spannable)) {
            var0.setText(SpannableString.valueOf(var0.getText()));
         }

         removeSpansIf(Assertions.checkNotNull(var0.getText()), SubtitleViewUtils$$ExternalSyntheticLambda0.INSTANCE);
      }

      removeEmbeddedFontSizes(var0);
   }

   public static void removeEmbeddedFontSizes(Builder var0) {
      var0.setTextSize(-Float.MAX_VALUE, Integer.MIN_VALUE);
      if (var0.getText() instanceof Spanned) {
         if (!(var0.getText() instanceof Spannable)) {
            var0.setText(SpannableString.valueOf(var0.getText()));
         }

         removeSpansIf(Assertions.checkNotNull(var0.getText()), SubtitleViewUtils$$ExternalSyntheticLambda1.INSTANCE);
      }
   }

   private static void removeSpansIf(Spannable var0, Predicate<Object> var1) {
      int var3 = var0.length();
      int var2 = 0;
      Object[] var4 = var0.getSpans(0, var3, Object.class);

      for (int var6 = var4.length; var2 < var6; var2++) {
         Object var5 = var4[var2];
         if (var1.apply(var5)) {
            var0.removeSpan(var5);
         }
      }
   }

   public static float resolveTextSize(int var0, float var1, int var2, int var3) {
      if (var1 == -Float.MAX_VALUE) {
         return -Float.MAX_VALUE;
      } else {
         float var4;
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 != 2) {
                  return -Float.MAX_VALUE;
               }

               return var1;
            }

            var4 = (float)var2;
         } else {
            var4 = (float)var3;
         }

         return var1 * var4;
      }
   }
}
