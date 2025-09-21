package com.google.android.exoplayer2.text.ttml;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.text.span.TextEmphasisSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.Map;

final class TtmlRenderUtil {
   private static final String TAG = "TtmlRenderUtil";

   private TtmlRenderUtil() {
   }

   public static void applyStylesToSpan(Spannable var0, int var1, int var2, TtmlStyle var3, TtmlNode var4, Map<String, TtmlStyle> var5, int var6) {
      if (var3.getStyle() != -1) {
         var0.setSpan(new StyleSpan(var3.getStyle()), var1, var2, 33);
      }

      if (var3.isLinethrough()) {
         var0.setSpan(new StrikethroughSpan(), var1, var2, 33);
      }

      if (var3.isUnderline()) {
         var0.setSpan(new UnderlineSpan(), var1, var2, 33);
      }

      if (var3.hasFontColor()) {
         SpanUtil.addOrReplaceSpan(var0, new ForegroundColorSpan(var3.getFontColor()), var1, var2, 33);
      }

      if (var3.hasBackgroundColor()) {
         SpanUtil.addOrReplaceSpan(var0, new BackgroundColorSpan(var3.getBackgroundColor()), var1, var2, 33);
      }

      if (var3.getFontFamily() != null) {
         SpanUtil.addOrReplaceSpan(var0, new TypefaceSpan(var3.getFontFamily()), var1, var2, 33);
      }

      if (var3.getTextEmphasis() != null) {
         TextEmphasis var9 = (TextEmphasis)Assertions.checkNotNull(var3.getTextEmphasis());
         int var7;
         if (var9.markShape != -1) {
            var6 = var9.markShape;
            var7 = var9.markFill;
         } else {
            if (var6 != 2 && var6 != 1) {
               var6 = 1;
            } else {
               var6 = 3;
            }

            var7 = 1;
         }

         int var8;
         if (var9.position == -2) {
            var8 = 1;
         } else {
            var8 = var9.position;
         }

         SpanUtil.addOrReplaceSpan(var0, new TextEmphasisSpan(var6, var7, var8), var1, var2, 33);
      }

      var6 = var3.getRubyType();
      if (var6 != 2) {
         if (var6 == 3 || var6 == 4) {
            var0.setSpan(new DeleteTextSpan(), var1, var2, 33);
         }
      } else {
         TtmlNode var18 = findRubyContainerNode(var4, var5);
         if (var18 != null) {
            TtmlNode var10 = findRubyTextNode(var18, var5);
            if (var10 != null) {
               if (var10.getChildCount() == 1 && var10.getChild(0).text != null) {
                  String var11 = (String)Util.castNonNull(var10.getChild(0).text);
                  TtmlStyle var19 = resolveStyle(var10.style, var10.getStyleIds(), var5);
                  if (var19 != null) {
                     var6 = var19.getRubyPosition();
                  } else {
                     var6 = -1;
                  }

                  int var17 = var6;
                  if (var6 == -1) {
                     TtmlStyle var12 = resolveStyle(var18.style, var18.getStyleIds(), var5);
                     var17 = var6;
                     if (var12 != null) {
                        var17 = var12.getRubyPosition();
                     }
                  }

                  var0.setSpan(new RubySpan(var11, var17), var1, var2, 33);
               } else {
                  Log.i("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
               }
            }
         }
      }

      if (var3.getTextCombine()) {
         SpanUtil.addOrReplaceSpan(var0, new HorizontalTextInVerticalContextSpan(), var1, var2, 33);
      }

      var6 = var3.getFontSizeUnit();
      if (var6 != 1) {
         if (var6 != 2) {
            if (var6 == 3) {
               SpanUtil.addOrReplaceSpan(var0, new RelativeSizeSpan(var3.getFontSize() / 100.0F), var1, var2, 33);
            }
         } else {
            SpanUtil.addOrReplaceSpan(var0, new RelativeSizeSpan(var3.getFontSize()), var1, var2, 33);
         }
      } else {
         SpanUtil.addOrReplaceSpan(var0, new AbsoluteSizeSpan((int)var3.getFontSize(), true), var1, var2, 33);
      }
   }

   static String applyTextElementSpacePolicy(String var0) {
      return var0.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
   }

   static void endParagraph(SpannableStringBuilder var0) {
      int var1 = var0.length() - 1;

      while (var1 >= 0 && var0.charAt(var1) == ' ') {
         var1--;
      }

      if (var1 >= 0 && var0.charAt(var1) != '\n') {
         var0.append('\n');
      }
   }

   private static TtmlNode findRubyContainerNode(TtmlNode var0, Map<String, TtmlStyle> var1) {
      while (var0 != null) {
         TtmlStyle var2 = resolveStyle(var0.style, var0.getStyleIds(), var1);
         if (var2 != null && var2.getRubyType() == 1) {
            return var0;
         }

         var0 = var0.parent;
      }

      return null;
   }

   private static TtmlNode findRubyTextNode(TtmlNode var0, Map<String, TtmlStyle> var1) {
      ArrayDeque var3 = new ArrayDeque();
      var3.push(var0);

      while (!var3.isEmpty()) {
         TtmlNode var4 = (TtmlNode)var3.pop();
         TtmlStyle var5 = resolveStyle(var4.style, var4.getStyleIds(), var1);
         if (var5 != null && var5.getRubyType() == 3) {
            return var4;
         }

         for (int var2 = var4.getChildCount() - 1; var2 >= 0; var2--) {
            var3.push(var4.getChild(var2));
         }
      }

      return null;
   }

   public static TtmlStyle resolveStyle(TtmlStyle var0, String[] var1, Map<String, TtmlStyle> var2) {
      byte var4 = 0;
      int var3 = 0;
      if (var0 == null) {
         if (var1 == null) {
            return null;
         }

         if (var1.length == 1) {
            return (TtmlStyle)var2.get(var1[0]);
         }

         if (var1.length > 1) {
            var0 = new TtmlStyle();

            for (int var8 = var1.length; var3 < var8; var3++) {
               var0.chain((TtmlStyle)var2.get(var1[var3]));
            }

            return var0;
         }
      } else {
         if (var1 != null && var1.length == 1) {
            return var0.chain((TtmlStyle)var2.get(var1[0]));
         }

         if (var1 != null && var1.length > 1) {
            int var5 = var1.length;

            for (int var7 = var4; var7 < var5; var7++) {
               var0.chain((TtmlStyle)var2.get(var1[var7]));
            }
         }
      }

      return var0;
   }
}
