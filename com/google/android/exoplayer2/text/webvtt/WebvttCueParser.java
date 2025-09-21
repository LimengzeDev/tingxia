package com.google.android.exoplayer2.text.webvtt;

import android.graphics.Color;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.text.TextUtils;
import android.text.Layout.Alignment;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.Cue.Builder;
import com.google.android.exoplayer2.text.span.HorizontalTextInVerticalContextSpan;
import com.google.android.exoplayer2.text.span.RubySpan;
import com.google.android.exoplayer2.text.span.SpanUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class WebvttCueParser {
   private static final char CHAR_AMPERSAND = '&';
   private static final char CHAR_GREATER_THAN = '>';
   private static final char CHAR_LESS_THAN = '<';
   private static final char CHAR_SEMI_COLON = ';';
   private static final char CHAR_SLASH = '/';
   private static final char CHAR_SPACE = ' ';
   public static final Pattern CUE_HEADER_PATTERN = Pattern.compile("^(\\S+)\\s+-->\\s+(\\S+)(.*)?$");
   private static final Pattern CUE_SETTING_PATTERN = Pattern.compile("(\\S+?):(\\S+)");
   private static final Map<String, Integer> DEFAULT_BACKGROUND_COLORS;
   static final float DEFAULT_POSITION = 0.5F;
   private static final Map<String, Integer> DEFAULT_TEXT_COLORS;
   private static final String ENTITY_AMPERSAND = "amp";
   private static final String ENTITY_GREATER_THAN = "gt";
   private static final String ENTITY_LESS_THAN = "lt";
   private static final String ENTITY_NON_BREAK_SPACE = "nbsp";
   private static final int STYLE_BOLD = 1;
   private static final int STYLE_ITALIC = 2;
   private static final String TAG = "WebvttCueParser";
   private static final String TAG_BOLD = "b";
   private static final String TAG_CLASS = "c";
   private static final String TAG_ITALIC = "i";
   private static final String TAG_LANG = "lang";
   private static final String TAG_RUBY = "ruby";
   private static final String TAG_RUBY_TEXT = "rt";
   private static final String TAG_UNDERLINE = "u";
   private static final String TAG_VOICE = "v";
   private static final int TEXT_ALIGNMENT_CENTER = 2;
   private static final int TEXT_ALIGNMENT_END = 3;
   private static final int TEXT_ALIGNMENT_LEFT = 4;
   private static final int TEXT_ALIGNMENT_RIGHT = 5;
   private static final int TEXT_ALIGNMENT_START = 1;

   static {
      HashMap var0 = new HashMap();
      var0.put("white", Color.rgb(255, 255, 255));
      var0.put("lime", Color.rgb(0, 255, 0));
      var0.put("cyan", Color.rgb(0, 255, 255));
      var0.put("red", Color.rgb(255, 0, 0));
      var0.put("yellow", Color.rgb(255, 255, 0));
      var0.put("magenta", Color.rgb(255, 0, 255));
      var0.put("blue", Color.rgb(0, 0, 255));
      var0.put("black", Color.rgb(0, 0, 0));
      DEFAULT_TEXT_COLORS = Collections.unmodifiableMap(var0);
      var0 = new HashMap();
      var0.put("bg_white", Color.rgb(255, 255, 255));
      var0.put("bg_lime", Color.rgb(0, 255, 0));
      var0.put("bg_cyan", Color.rgb(0, 255, 255));
      var0.put("bg_red", Color.rgb(255, 0, 0));
      var0.put("bg_yellow", Color.rgb(255, 255, 0));
      var0.put("bg_magenta", Color.rgb(255, 0, 255));
      var0.put("bg_blue", Color.rgb(0, 0, 255));
      var0.put("bg_black", Color.rgb(0, 0, 0));
      DEFAULT_BACKGROUND_COLORS = Collections.unmodifiableMap(var0);
   }

   private static void applyDefaultColors(SpannableStringBuilder var0, Set<String> var1, int var2, int var3) {
      for (String var6 : var1) {
         Map var5 = DEFAULT_TEXT_COLORS;
         if (var5.containsKey(var6)) {
            var0.setSpan(new ForegroundColorSpan((Integer)var5.get(var6)), var2, var3, 33);
         } else {
            var5 = DEFAULT_BACKGROUND_COLORS;
            if (var5.containsKey(var6)) {
               var0.setSpan(new BackgroundColorSpan((Integer)var5.get(var6)), var2, var3, 33);
            }
         }
      }
   }

   private static void applyEntity(String var0, SpannableStringBuilder var1) {
      var0.hashCode();
      int var3 = var0.hashCode();
      byte var2 = -1;
      switch (var3) {
         case 3309:
            if (var0.equals("gt")) {
               var2 = 0;
            }
            break;
         case 3464:
            if (var0.equals("lt")) {
               var2 = 1;
            }
            break;
         case 96708:
            if (var0.equals("amp")) {
               var2 = 2;
            }
            break;
         case 3374865:
            if (var0.equals("nbsp")) {
               var2 = 3;
            }
      }

      switch (var2) {
         case 0:
            var1.append('>');
            break;
         case 1:
            var1.append('<');
            break;
         case 2:
            var1.append('&');
            break;
         case 3:
            var1.append(' ');
            break;
         default:
            StringBuilder var4 = new StringBuilder(String.valueOf(var0).length() + 33);
            var4.append("ignoring unsupported entity: '&");
            var4.append(var0);
            var4.append(";'");
            Log.w("WebvttCueParser", var4.toString());
      }
   }

   private static void applyRubySpans(
      SpannableStringBuilder var0, String var1, WebvttCueParser.StartTag var2, List<WebvttCueParser.Element> var3, List<WebvttCssStyle> var4
   ) {
      int var9 = getRubyPosition(var4, var1, var2);
      ArrayList var12 = new ArrayList(var3.size());
      var12.addAll(var3);
      Collections.sort(var12, WebvttCueParser.Element.BY_START_POSITION_ASC);
      int var6 = var2.position;
      int var5 = 0;

      for (int var7 = 0; var5 < var12.size(); var5++) {
         if ("rt".equals(((WebvttCueParser.Element)var12.get(var5)).startTag.name)) {
            WebvttCueParser.Element var13 = (WebvttCueParser.Element)var12.get(var5);
            int var11 = firstKnownRubyPosition(getRubyPosition(var4, var1, var13.startTag), var9, 1);
            int var8 = var13.startTag.position - var7;
            int var10 = var13.endPosition - var7;
            CharSequence var14 = var0.subSequence(var8, var10);
            var0.delete(var8, var10);
            var0.setSpan(new RubySpan(var14.toString(), var11), var6, var8, 33);
            var7 += var14.length();
            var6 = var8;
         }
      }
   }

   private static void applySpansForTag(
      String var0, WebvttCueParser.StartTag var1, List<WebvttCueParser.Element> var2, SpannableStringBuilder var3, List<WebvttCssStyle> var4
   ) {
      int var8 = var1.position;
      int var7 = var3.length();
      String var10 = var1.name;
      var10.hashCode();
      int var9 = var10.hashCode();
      byte var6 = 0;
      byte var5 = -1;
      switch (var9) {
         case 0:
            if (var10.equals("")) {
               var5 = 0;
            }
            break;
         case 98:
            if (var10.equals("b")) {
               var5 = 1;
            }
            break;
         case 99:
            if (var10.equals("c")) {
               var5 = 2;
            }
            break;
         case 105:
            if (var10.equals("i")) {
               var5 = 3;
            }
            break;
         case 117:
            if (var10.equals("u")) {
               var5 = 4;
            }
            break;
         case 118:
            if (var10.equals("v")) {
               var5 = 5;
            }
            break;
         case 3314158:
            if (var10.equals("lang")) {
               var5 = 6;
            }
            break;
         case 3511770:
            if (var10.equals("ruby")) {
               var5 = 7;
            }
      }

      switch (var5) {
         case 0:
         case 5:
         case 6:
            break;
         case 1:
            var3.setSpan(new StyleSpan(1), var8, var7, 33);
            break;
         case 2:
            applyDefaultColors(var3, var1.classes, var8, var7);
            break;
         case 3:
            var3.setSpan(new StyleSpan(2), var8, var7, 33);
            break;
         case 4:
            var3.setSpan(new UnderlineSpan(), var8, var7, 33);
            break;
         case 7:
            applyRubySpans(var3, var0, var1, var2, var4);
            break;
         default:
            return;
      }

      List var11 = getApplicableStyles(var4, var0, var1);

      for (int var12 = var6; var12 < var11.size(); var12++) {
         applyStyleToText(var3, ((WebvttCueParser.StyleMatch)var11.get(var12)).style, var8, var7);
      }
   }

   private static void applyStyleToText(SpannableStringBuilder var0, WebvttCssStyle var1, int var2, int var3) {
      if (var1 != null) {
         if (var1.getStyle() != -1) {
            SpanUtil.addOrReplaceSpan(var0, new StyleSpan(var1.getStyle()), var2, var3, 33);
         }

         if (var1.isLinethrough()) {
            var0.setSpan(new StrikethroughSpan(), var2, var3, 33);
         }

         if (var1.isUnderline()) {
            var0.setSpan(new UnderlineSpan(), var2, var3, 33);
         }

         if (var1.hasFontColor()) {
            SpanUtil.addOrReplaceSpan(var0, new ForegroundColorSpan(var1.getFontColor()), var2, var3, 33);
         }

         if (var1.hasBackgroundColor()) {
            SpanUtil.addOrReplaceSpan(var0, new BackgroundColorSpan(var1.getBackgroundColor()), var2, var3, 33);
         }

         if (var1.getFontFamily() != null) {
            SpanUtil.addOrReplaceSpan(var0, new TypefaceSpan(var1.getFontFamily()), var2, var3, 33);
         }

         int var4 = var1.getFontSizeUnit();
         if (var4 != 1) {
            if (var4 != 2) {
               if (var4 == 3) {
                  SpanUtil.addOrReplaceSpan(var0, new RelativeSizeSpan(var1.getFontSize() / 100.0F), var2, var3, 33);
               }
            } else {
               SpanUtil.addOrReplaceSpan(var0, new RelativeSizeSpan(var1.getFontSize()), var2, var3, 33);
            }
         } else {
            SpanUtil.addOrReplaceSpan(var0, new AbsoluteSizeSpan((int)var1.getFontSize(), true), var2, var3, 33);
         }

         if (var1.getCombineUpright()) {
            var0.setSpan(new HorizontalTextInVerticalContextSpan(), var2, var3, 33);
         }
      }
   }

   private static int findEndOfTag(String var0, int var1) {
      var1 = var0.indexOf(62, var1);
      if (var1 == -1) {
         var1 = var0.length();
      } else {
         var1++;
      }

      return var1;
   }

   private static int firstKnownRubyPosition(int var0, int var1, int var2) {
      if (var0 != -1) {
         return var0;
      } else if (var1 != -1) {
         return var1;
      } else if (var2 != -1) {
         return var2;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static List<WebvttCueParser.StyleMatch> getApplicableStyles(List<WebvttCssStyle> var0, String var1, WebvttCueParser.StartTag var2) {
      ArrayList var5 = new ArrayList();

      for (int var3 = 0; var3 < var0.size(); var3++) {
         WebvttCssStyle var6 = (WebvttCssStyle)var0.get(var3);
         int var4 = var6.getSpecificityScore(var1, var2.name, var2.classes, var2.voice);
         if (var4 > 0) {
            var5.add(new WebvttCueParser.StyleMatch(var4, var6));
         }
      }

      Collections.sort(var5);
      return var5;
   }

   private static int getRubyPosition(List<WebvttCssStyle> var0, String var1, WebvttCueParser.StartTag var2) {
      var0 = getApplicableStyles(var0, var1, var2);

      for (int var3 = 0; var3 < var0.size(); var3++) {
         WebvttCssStyle var5 = ((WebvttCueParser.StyleMatch)var0.get(var3)).style;
         if (var5.getRubyPosition() != -1) {
            return var5.getRubyPosition();
         }
      }

      return -1;
   }

   private static String getTagName(String var0) {
      var0 = var0.trim();
      Assertions.checkArgument(var0.isEmpty() ^ true);
      return Util.splitAtFirst(var0, "[ \\.]")[0];
   }

   private static boolean isSupportedTag(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case 98:
            if (var0.equals("b")) {
               var1 = 0;
            }
            break;
         case 99:
            if (var0.equals("c")) {
               var1 = 1;
            }
            break;
         case 105:
            if (var0.equals("i")) {
               var1 = 2;
            }
            break;
         case 117:
            if (var0.equals("u")) {
               var1 = 3;
            }
            break;
         case 118:
            if (var0.equals("v")) {
               var1 = 4;
            }
            break;
         case 3650:
            if (var0.equals("rt")) {
               var1 = 5;
            }
            break;
         case 3314158:
            if (var0.equals("lang")) {
               var1 = 6;
            }
            break;
         case 3511770:
            if (var0.equals("ruby")) {
               var1 = 7;
            }
      }

      switch (var1) {
         case 0:
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
            return true;
         default:
            return false;
      }
   }

   static Cue newCueForText(CharSequence var0) {
      WebvttCueParser.WebvttCueInfoBuilder var1 = new WebvttCueParser.WebvttCueInfoBuilder();
      var1.text = var0;
      return var1.toCueBuilder().build();
   }

   public static WebvttCueInfo parseCue(ParsableByteArray var0, List<WebvttCssStyle> var1) {
      String var2 = var0.readLine();
      if (var2 == null) {
         return null;
      } else {
         Pattern var3 = CUE_HEADER_PATTERN;
         Matcher var4 = var3.matcher(var2);
         if (var4.matches()) {
            return parseCue(null, var4, var0, var1);
         } else {
            String var6 = var0.readLine();
            if (var6 == null) {
               return null;
            } else {
               Matcher var5 = var3.matcher(var6);
               return var5.matches() ? parseCue(var2.trim(), var5, var0, var1) : null;
            }
         }
      }
   }

   private static WebvttCueInfo parseCue(String var0, Matcher var1, ParsableByteArray var2, List<WebvttCssStyle> var3) {
      WebvttCueParser.WebvttCueInfoBuilder var4 = new WebvttCueParser.WebvttCueInfoBuilder();

      try {
         var4.startTimeUs = WebvttParserUtil.parseTimestampUs(Assertions.checkNotNull(var1.group(1)));
         var4.endTimeUs = WebvttParserUtil.parseTimestampUs(Assertions.checkNotNull(var1.group(2)));
      } catch (NumberFormatException var6) {
         var0 = String.valueOf(var1.group());
         if (var0.length() != 0) {
            var0 = "Skipping cue with bad header: ".concat(var0);
         } else {
            var0 = new String("Skipping cue with bad header: ");
         }

         Log.w("WebvttCueParser", var0);
         return null;
      }

      parseCueSettingsList(Assertions.checkNotNull(var1.group(3)), var4);
      StringBuilder var5 = new StringBuilder();

      for (String var9 = var2.readLine(); !TextUtils.isEmpty(var9); var9 = var2.readLine()) {
         if (var5.length() > 0) {
            var5.append("\n");
         }

         var5.append(var9.trim());
      }

      var4.text = parseCueText(var0, var5.toString(), var3);
      return var4.build();
   }

   static Builder parseCueSettingsList(String var0) {
      WebvttCueParser.WebvttCueInfoBuilder var1 = new WebvttCueParser.WebvttCueInfoBuilder();
      parseCueSettingsList(var0, var1);
      return var1.toCueBuilder();
   }

   private static void parseCueSettingsList(String var0, WebvttCueParser.WebvttCueInfoBuilder var1) {
      Matcher var4 = CUE_SETTING_PATTERN.matcher(var0);

      while (var4.find()) {
         String var5 = Assertions.checkNotNull(var4.group(1));
         String var6 = Assertions.checkNotNull(var4.group(2));

         try {
            if ("line".equals(var5)) {
               parseLineAttribute(var6, var1);
            } else if ("align".equals(var5)) {
               var1.textAlignment = parseTextAlignment(var6);
            } else if ("position".equals(var5)) {
               parsePositionAttribute(var6, var1);
            } else if ("size".equals(var5)) {
               var1.size = WebvttParserUtil.parsePercentage(var6);
            } else if ("vertical".equals(var5)) {
               var1.verticalType = parseVerticalAttribute(var6);
            } else {
               int var2 = String.valueOf(var5).length();
               int var3 = String.valueOf(var6).length();
               StringBuilder var10 = new StringBuilder(var2 + 21 + var3);
               var10.append("Unknown cue setting ");
               var10.append(var5);
               var10.append(":");
               var10.append(var6);
               Log.w("WebvttCueParser", var10.toString());
            }
         } catch (NumberFormatException var7) {
            var0 = String.valueOf(var4.group());
            if (var0.length() != 0) {
               var0 = "Skipping bad cue setting: ".concat(var0);
            } else {
               var0 = new String("Skipping bad cue setting: ");
            }

            Log.w("WebvttCueParser", var0);
         }
      }
   }

   static SpannedString parseCueText(String var0, String var1, List<WebvttCssStyle> var2) {
      SpannableStringBuilder var11 = new SpannableStringBuilder();
      ArrayDeque var12 = new ArrayDeque();
      ArrayList var10 = new ArrayList();
      int var15 = 0;

      label97:
      while (var15 < var1.length()) {
         char var3 = var1.charAt(var15);
         if (var3 == '&') {
            int var6 = var15 + 1;
            var15 = var1.indexOf(59, var6);
            int var5 = var1.indexOf(32, var6);
            if (var15 == -1) {
               var15 = var5;
            } else if (var5 != -1) {
               var15 = Math.min(var15, var5);
            }

            if (var15 != -1) {
               applyEntity(var1.substring(var6, var15), var11);
               if (var15 == var5) {
                  var11.append(" ");
               }

               var15++;
            } else {
               var11.append(var3);
               var15 = var6;
            }
         } else if (var3 != '<') {
            var11.append(var3);
            var15++;
         } else {
            int var18 = var15 + 1;
            if (var18 >= var1.length()) {
               var15 = var18;
            } else {
               char var16 = var1.charAt(var18);
               byte var7 = 1;
               boolean var17;
               if (var16 == '/') {
                  var17 = true;
               } else {
                  var17 = false;
               }

               int var9 = findEndOfTag(var1, var18);
               int var8 = var9 - 2;
               boolean var19;
               if (var1.charAt(var8) == '/') {
                  var19 = true;
               } else {
                  var19 = false;
               }

               if (var17) {
                  var7 = 2;
               }

               if (!var19) {
                  var8 = var9 - 1;
               }

               String var14 = var1.substring(var15 + var7, var8);
               if (var14.trim().isEmpty()) {
                  var15 = var9;
               } else {
                  String var13 = getTagName(var14);
                  if (!isSupportedTag(var13)) {
                     var15 = var9;
                  } else if (!var17) {
                     var15 = var9;
                     if (!var19) {
                        var12.push(WebvttCueParser.StartTag.buildStartTag(var14, var11.length()));
                        var15 = var9;
                     }
                  } else {
                     while (!var12.isEmpty()) {
                        WebvttCueParser.StartTag var20 = (WebvttCueParser.StartTag)var12.pop();
                        applySpansForTag(var0, var20, var10, var11, var2);
                        if (!var12.isEmpty()) {
                           var10.add(new WebvttCueParser.Element(var20, var11.length()));
                        } else {
                           var10.clear();
                        }

                        if (var20.name.equals(var13)) {
                           var15 = var9;
                           continue label97;
                        }
                     }

                     var15 = var9;
                  }
               }
            }
         }
      }

      while (!var12.isEmpty()) {
         applySpansForTag(var0, (WebvttCueParser.StartTag)var12.pop(), var10, var11, var2);
      }

      applySpansForTag(var0, WebvttCueParser.StartTag.buildWholeCueVirtualTag(), Collections.emptyList(), var11, var2);
      return SpannedString.valueOf(var11);
   }

   private static int parseLineAnchor(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1364013995:
            if (var0.equals("center")) {
               var1 = 0;
            }
            break;
         case -1074341483:
            if (var0.equals("middle")) {
               var1 = 1;
            }
            break;
         case 100571:
            if (var0.equals("end")) {
               var1 = 2;
            }
            break;
         case 109757538:
            if (var0.equals("start")) {
               var1 = 3;
            }
      }

      switch (var1) {
         case 0:
         case 1:
            return 1;
         case 2:
            return 2;
         case 3:
            return 0;
         default:
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Invalid anchor value: ".concat(var0);
            } else {
               var0 = new String("Invalid anchor value: ");
            }

            Log.w("WebvttCueParser", var0);
            return Integer.MIN_VALUE;
      }
   }

   private static void parseLineAttribute(String var0, WebvttCueParser.WebvttCueInfoBuilder var1) {
      int var2 = var0.indexOf(44);
      String var3 = var0;
      if (var2 != -1) {
         var1.lineAnchor = parseLineAnchor(var0.substring(var2 + 1));
         var3 = var0.substring(0, var2);
      }

      if (var3.endsWith("%")) {
         var1.line = WebvttParserUtil.parsePercentage(var3);
         var1.lineType = 0;
      } else {
         var1.line = (float)Integer.parseInt(var3);
         var1.lineType = 1;
      }
   }

   private static int parsePositionAnchor(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1842484672:
            if (var0.equals("line-left")) {
               var1 = 0;
            }
            break;
         case -1364013995:
            if (var0.equals("center")) {
               var1 = 1;
            }
            break;
         case -1276788989:
            if (var0.equals("line-right")) {
               var1 = 2;
            }
            break;
         case -1074341483:
            if (var0.equals("middle")) {
               var1 = 3;
            }
            break;
         case 100571:
            if (var0.equals("end")) {
               var1 = 4;
            }
            break;
         case 109757538:
            if (var0.equals("start")) {
               var1 = 5;
            }
      }

      switch (var1) {
         case 0:
         case 5:
            return 0;
         case 1:
         case 3:
            return 1;
         case 2:
         case 4:
            return 2;
         default:
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Invalid anchor value: ".concat(var0);
            } else {
               var0 = new String("Invalid anchor value: ");
            }

            Log.w("WebvttCueParser", var0);
            return Integer.MIN_VALUE;
      }
   }

   private static void parsePositionAttribute(String var0, WebvttCueParser.WebvttCueInfoBuilder var1) {
      int var2 = var0.indexOf(44);
      String var3 = var0;
      if (var2 != -1) {
         var1.positionAnchor = parsePositionAnchor(var0.substring(var2 + 1));
         var3 = var0.substring(0, var2);
      }

      var1.position = WebvttParserUtil.parsePercentage(var3);
   }

   private static int parseTextAlignment(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1364013995:
            if (var0.equals("center")) {
               var1 = 0;
            }
            break;
         case -1074341483:
            if (var0.equals("middle")) {
               var1 = 1;
            }
            break;
         case 100571:
            if (var0.equals("end")) {
               var1 = 2;
            }
            break;
         case 3317767:
            if (var0.equals("left")) {
               var1 = 3;
            }
            break;
         case 108511772:
            if (var0.equals("right")) {
               var1 = 4;
            }
            break;
         case 109757538:
            if (var0.equals("start")) {
               var1 = 5;
            }
      }

      switch (var1) {
         case 0:
         case 1:
            return 2;
         case 2:
            return 3;
         case 3:
            return 4;
         case 4:
            return 5;
         case 5:
            return 1;
         default:
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Invalid alignment value: ".concat(var0);
            } else {
               var0 = new String("Invalid alignment value: ");
            }

            Log.w("WebvttCueParser", var0);
            return 2;
      }
   }

   private static int parseVerticalAttribute(String var0) {
      var0.hashCode();
      if (!var0.equals("lr")) {
         if (!var0.equals("rl")) {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Invalid 'vertical' value: ".concat(var0);
            } else {
               var0 = new String("Invalid 'vertical' value: ");
            }

            Log.w("WebvttCueParser", var0);
            return Integer.MIN_VALUE;
         } else {
            return 1;
         }
      } else {
         return 2;
      }
   }

   private static class Element {
      private static final Comparator<WebvttCueParser.Element> BY_START_POSITION_ASC = WebvttCueParser$Element$$ExternalSyntheticLambda0.INSTANCE;
      private final int endPosition;
      private final WebvttCueParser.StartTag startTag;

      private Element(WebvttCueParser.StartTag var1, int var2) {
         this.startTag = var1;
         this.endPosition = var2;
      }
   }

   private static final class StartTag {
      public final Set<String> classes;
      public final String name;
      public final int position;
      public final String voice;

      private StartTag(String var1, int var2, String var3, Set<String> var4) {
         this.position = var2;
         this.name = var1;
         this.voice = var3;
         this.classes = var4;
      }

      public static WebvttCueParser.StartTag buildStartTag(String var0, int var1) {
         String var5 = var0.trim();
         boolean var4 = var5.isEmpty();
         int var2 = 1;
         Assertions.checkArgument(var4 ^ true);
         int var3 = var5.indexOf(" ");
         if (var3 == -1) {
            var0 = "";
         } else {
            var0 = var5.substring(var3).trim();
            var5 = var5.substring(0, var3);
         }

         String[] var6 = Util.split(var5, "\\.");
         String var7 = var6[0];

         for (var9 = new HashSet(); var2 < var6.length; var2++) {
            var9.add(var6[var2]);
         }

         return new WebvttCueParser.StartTag(var7, var1, var0, var9);
      }

      public static WebvttCueParser.StartTag buildWholeCueVirtualTag() {
         return new WebvttCueParser.StartTag("", 0, "", Collections.emptySet());
      }
   }

   private static final class StyleMatch implements Comparable<WebvttCueParser.StyleMatch> {
      public final int score;
      public final WebvttCssStyle style;

      public StyleMatch(int var1, WebvttCssStyle var2) {
         this.score = var1;
         this.style = var2;
      }

      public int compareTo(WebvttCueParser.StyleMatch var1) {
         return Integer.compare(this.score, var1.score);
      }
   }

   private static final class WebvttCueInfoBuilder {
      public long endTimeUs;
      public float line;
      public int lineAnchor;
      public int lineType;
      public float position;
      public int positionAnchor;
      public float size;
      public long startTimeUs = 0L;
      public CharSequence text;
      public int textAlignment;
      public int verticalType;

      public WebvttCueInfoBuilder() {
         this.endTimeUs = 0L;
         this.textAlignment = 2;
         this.line = -Float.MAX_VALUE;
         this.lineType = 1;
         this.lineAnchor = 0;
         this.position = -Float.MAX_VALUE;
         this.positionAnchor = Integer.MIN_VALUE;
         this.size = 1.0F;
         this.verticalType = Integer.MIN_VALUE;
      }

      private static float computeLine(float var0, int var1) {
         float var3;
         int var2 = (var3 = var0 - (-Float.MAX_VALUE)) == 0.0F ? 0 : (var3 < 0.0F ? -1 : 1);
         if (!var2 || var1 != 0 || !(var0 < 0.0F) && !(var0 > 1.0F)) {
            if (var2) {
               return var0;
            } else {
               return var1 == 0 ? 1.0F : -Float.MAX_VALUE;
            }
         } else {
            return 1.0F;
         }
      }

      private static Alignment convertTextAlignment(int var0) {
         if (var0 != 1) {
            if (var0 == 2) {
               return Alignment.ALIGN_CENTER;
            }

            if (var0 == 3) {
               return Alignment.ALIGN_OPPOSITE;
            }

            if (var0 != 4) {
               if (var0 != 5) {
                  StringBuilder var1 = new StringBuilder(34);
                  var1.append("Unknown textAlignment: ");
                  var1.append(var0);
                  Log.w("WebvttCueParser", var1.toString());
                  return null;
               }

               return Alignment.ALIGN_OPPOSITE;
            }
         }

         return Alignment.ALIGN_NORMAL;
      }

      private static float deriveMaxSize(int var0, float var1) {
         if (var0 != 0) {
            if (var0 != 1) {
               if (var0 == 2) {
                  return var1;
               } else {
                  throw new IllegalStateException(String.valueOf(var0));
               }
            } else {
               return var1 <= 0.5F ? var1 * 2.0F : (1.0F - var1) * 2.0F;
            }
         } else {
            return 1.0F - var1;
         }
      }

      private static float derivePosition(int var0) {
         if (var0 != 4) {
            return var0 != 5 ? 0.5F : 1.0F;
         } else {
            return 0.0F;
         }
      }

      private static int derivePositionAnchor(int var0) {
         if (var0 != 1) {
            if (var0 == 3) {
               return 2;
            }

            if (var0 != 4) {
               if (var0 != 5) {
                  return 1;
               }

               return 2;
            }
         }

         return 0;
      }

      public WebvttCueInfo build() {
         return new WebvttCueInfo(this.toCueBuilder().build(), this.startTimeUs, this.endTimeUs);
      }

      public Builder toCueBuilder() {
         float var1 = this.position;
         if (var1 == -Float.MAX_VALUE) {
            var1 = derivePosition(this.textAlignment);
         }

         int var2 = this.positionAnchor;
         if (var2 == Integer.MIN_VALUE) {
            var2 = derivePositionAnchor(this.textAlignment);
         }

         Builder var3 = new Builder()
            .setTextAlignment(convertTextAlignment(this.textAlignment))
            .setLine(computeLine(this.line, this.lineType), this.lineType)
            .setLineAnchor(this.lineAnchor)
            .setPosition(var1)
            .setPositionAnchor(var2)
            .setSize(Math.min(this.size, deriveMaxSize(var2, var1)))
            .setVerticalType(this.verticalType);
         CharSequence var4 = this.text;
         if (var4 != null) {
            var3.setText(var4);
         }

         return var3;
      }
   }
}
