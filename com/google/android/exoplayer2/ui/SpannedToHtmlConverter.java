package com.google.android.exoplayer2.ui;

import android.text.Html;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import android.util.SparseArray;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.TextEmphasisSpan;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableMap;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

final class SpannedToHtmlConverter {
   private static final Pattern NEWLINE_PATTERN = Pattern.compile("(&#13;)?&#10;");

   private SpannedToHtmlConverter() {
   }

   public static SpannedToHtmlConverter.HtmlAndCss convert(CharSequence var0, float var1) {
      if (var0 == null) {
         return new SpannedToHtmlConverter.HtmlAndCss("", ImmutableMap.of());
      } else if (!(var0 instanceof Spanned)) {
         return new SpannedToHtmlConverter.HtmlAndCss(escapeHtml(var0), ImmutableMap.of());
      } else {
         Spanned var10 = (Spanned)var0;
         HashSet var6 = new HashSet();
         int var2 = var10.length();
         int var3 = 0;
         BackgroundColorSpan[] var5 = (BackgroundColorSpan[])var10.getSpans(0, var2, BackgroundColorSpan.class);
         int var4 = var5.length;

         for (int var11 = 0; var11 < var4; var11++) {
            var6.add(var5[var11].getBackgroundColor());
         }

         HashMap var17 = new HashMap();

         for (int var12 : var6) {
            StringBuilder var18 = new StringBuilder(14);
            var18.append("bg_");
            var18.append(var12);
            var17.put(HtmlUtils.cssAllClassDescendantsSelector(var18.toString()), Util.formatInvariant("background-color:%s;", HtmlUtils.toCssRgba(var12)));
         }

         SparseArray var20 = findSpanTransitions(var10, var1);
         StringBuilder var19 = new StringBuilder(var10.length());
         int var15 = 0;
         var2 = var3;
         var3 = var15;

         while (var2 < var20.size()) {
            var15 = var20.keyAt(var2);
            var19.append(escapeHtml(var10.subSequence(var3, var15)));
            SpannedToHtmlConverter.Transition var9 = (SpannedToHtmlConverter.Transition)var20.get(var15);
            Collections.sort(var9.spansRemoved, SpannedToHtmlConverter.SpanInfo.FOR_CLOSING_TAGS);
            Iterator var8 = var9.spansRemoved.iterator();

            while (var8.hasNext()) {
               var19.append(((SpannedToHtmlConverter.SpanInfo)var8.next()).closingTag);
            }

            Collections.sort(var9.spansAdded, SpannedToHtmlConverter.SpanInfo.FOR_OPENING_TAGS);
            var8 = var9.spansAdded.iterator();

            while (var8.hasNext()) {
               var19.append(((SpannedToHtmlConverter.SpanInfo)var8.next()).openingTag);
            }

            var2++;
            var3 = var15;
         }

         var19.append(escapeHtml(var10.subSequence(var3, var10.length())));
         return new SpannedToHtmlConverter.HtmlAndCss(var19.toString(), var17);
      }
   }

   private static String escapeHtml(CharSequence var0) {
      String var1 = Html.escapeHtml(var0);
      return NEWLINE_PATTERN.matcher(var1).replaceAll("<br>");
   }

   private static SparseArray<SpannedToHtmlConverter.Transition> findSpanTransitions(Spanned var0, float var1) {
      SparseArray var7 = new SparseArray();
      int var3 = var0.length();
      int var2 = 0;
      Object[] var6 = var0.getSpans(0, var3, Object.class);

      for (int var11 = var6.length; var2 < var11; var2++) {
         Object var8 = var6[var2];
         String var10 = getOpeningTag(var8, var1);
         String var9 = getClosingTag(var8);
         int var5 = var0.getSpanStart(var8);
         int var4 = var0.getSpanEnd(var8);
         if (var10 != null) {
            Assertions.checkNotNull(var9);
            var8 = new SpannedToHtmlConverter.SpanInfo(var5, var4, var10, var9);
            getOrCreate(var7, var5).spansAdded.add((SpannedToHtmlConverter.SpanInfo)var8);
            getOrCreate(var7, var4).spansRemoved.add((SpannedToHtmlConverter.SpanInfo)var8);
         }
      }

      return var7;
   }

   private static String getClosingTag(Object var0) {
      boolean var2 = var0 instanceof StrikethroughSpan;
      String var3 = "</span>";
      if (var2
         || var0 instanceof ForegroundColorSpan
         || var0 instanceof BackgroundColorSpan
         || var0 instanceof HorizontalTextInVerticalContextSpan
         || var0 instanceof AbsoluteSizeSpan
         || var0 instanceof RelativeSizeSpan
         || var0 instanceof TextEmphasisSpan) {
         return "</span>";
      } else if (var0 instanceof TypefaceSpan) {
         if (((TypefaceSpan)var0).getFamily() != null) {
            var0 = var3;
         } else {
            var0 = null;
         }

         return var0;
      } else {
         if (var0 instanceof StyleSpan) {
            int var1 = ((StyleSpan)var0).getStyle();
            if (var1 == 1) {
               return "</b>";
            }

            if (var1 == 2) {
               return "</i>";
            }

            if (var1 == 3) {
               return "</i></b>";
            }
         } else {
            if (var0 instanceof RubySpan) {
               var3 = escapeHtml(((RubySpan)var0).rubyText);
               StringBuilder var4 = new StringBuilder(String.valueOf(var3).length() + 16);
               var4.append("<rt>");
               var4.append(var3);
               var4.append("</rt></ruby>");
               return var4.toString();
            }

            if (var0 instanceof UnderlineSpan) {
               return "</u>";
            }
         }

         return null;
      }
   }

   private static String getOpeningTag(Object var0, float var1) {
      if (var0 instanceof StrikethroughSpan) {
         return "<span style='text-decoration:line-through;'>";
      } else if (var0 instanceof ForegroundColorSpan) {
         return Util.formatInvariant("<span style='color:%s;'>", HtmlUtils.toCssRgba(((ForegroundColorSpan)var0).getForegroundColor()));
      } else if (var0 instanceof BackgroundColorSpan) {
         return Util.formatInvariant("<span class='bg_%s'>", ((BackgroundColorSpan)var0).getBackgroundColor());
      } else if (var0 instanceof HorizontalTextInVerticalContextSpan) {
         return "<span style='text-combine-upright:all;'>";
      } else if (var0 instanceof AbsoluteSizeSpan) {
         var0 = var0;
         if (var0.getDip()) {
            var1 = (float)var0.getSize();
         } else {
            var1 = (float)var0.getSize() / var1;
         }

         return Util.formatInvariant("<span style='font-size:%.2fpx;'>", var1);
      } else if (var0 instanceof RelativeSizeSpan) {
         return Util.formatInvariant("<span style='font-size:%.2f%%;'>", ((RelativeSizeSpan)var0).getSizeChange() * 100.0F);
      } else {
         boolean var3 = var0 instanceof TypefaceSpan;
         Object var4 = null;
         if (var3) {
            String var5 = ((TypefaceSpan)var0).getFamily();
            String var7 = (String)var4;
            if (var5 != null) {
               var7 = Util.formatInvariant("<span style='font-family:\"%s\";'>", var5);
            }

            return var7;
         } else if (var0 instanceof StyleSpan) {
            int var10 = ((StyleSpan)var0).getStyle();
            if (var10 != 1) {
               if (var10 != 2) {
                  return var10 != 3 ? null : "<b><i>";
               } else {
                  return "<i>";
               }
            } else {
               return "<b>";
            }
         } else if (var0 instanceof RubySpan) {
            int var2 = ((RubySpan)var0).position;
            if (var2 != -1) {
               if (var2 != 1) {
                  return var2 != 2 ? null : "<ruby style='ruby-position:under;'>";
               } else {
                  return "<ruby style='ruby-position:over;'>";
               }
            } else {
               return "<ruby style='ruby-position:unset;'>";
            }
         } else if (var0 instanceof UnderlineSpan) {
            return "<u>";
         } else if (var0 instanceof TextEmphasisSpan) {
            TextEmphasisSpan var6 = (TextEmphasisSpan)var0;
            return Util.formatInvariant(
               "<span style='-webkit-text-emphasis-style:%1$s;text-emphasis-style:%1$s;-webkit-text-emphasis-position:%2$s;text-emphasis-position:%2$s;display:inline-block;'>",
               getTextEmphasisStyle(var6.markShape, var6.markFill),
               getTextEmphasisPosition(var6.position)
            );
         } else {
            return null;
         }
      }
   }

   private static SpannedToHtmlConverter.Transition getOrCreate(SparseArray<SpannedToHtmlConverter.Transition> var0, int var1) {
      SpannedToHtmlConverter.Transition var3 = (SpannedToHtmlConverter.Transition)var0.get(var1);
      SpannedToHtmlConverter.Transition var2 = var3;
      if (var3 == null) {
         var2 = new SpannedToHtmlConverter.Transition();
         var0.put(var1, var2);
      }

      return var2;
   }

   private static String getTextEmphasisPosition(int var0) {
      return var0 != 2 ? "over right" : "under left";
   }

   private static String getTextEmphasisStyle(int var0, int var1) {
      StringBuilder var2 = new StringBuilder();
      if (var1 != 1) {
         if (var1 == 2) {
            var2.append("open ");
         }
      } else {
         var2.append("filled ");
      }

      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               if (var0 != 3) {
                  var2.append("unset");
               } else {
                  var2.append("sesame");
               }
            } else {
               var2.append("dot");
            }
         } else {
            var2.append("circle");
         }
      } else {
         var2.append("none");
      }

      return var2.toString();
   }

   public static class HtmlAndCss {
      public final Map<String, String> cssRuleSets;
      public final String html;

      private HtmlAndCss(String var1, Map<String, String> var2) {
         this.html = var1;
         this.cssRuleSets = var2;
      }
   }

   private static final class SpanInfo {
      private static final Comparator<SpannedToHtmlConverter.SpanInfo> FOR_CLOSING_TAGS = SpannedToHtmlConverter$SpanInfo$$ExternalSyntheticLambda1.INSTANCE;
      private static final Comparator<SpannedToHtmlConverter.SpanInfo> FOR_OPENING_TAGS = SpannedToHtmlConverter$SpanInfo$$ExternalSyntheticLambda0.INSTANCE;
      public final String closingTag;
      public final int end;
      public final String openingTag;
      public final int start;

      private SpanInfo(int var1, int var2, String var3, String var4) {
         this.start = var1;
         this.end = var2;
         this.openingTag = var3;
         this.closingTag = var4;
      }
   }

   private static final class Transition {
      private final List<SpannedToHtmlConverter.SpanInfo> spansAdded = new ArrayList<>();
      private final List<SpannedToHtmlConverter.SpanInfo> spansRemoved = new ArrayList<>();

      public Transition() {
      }
   }
}
