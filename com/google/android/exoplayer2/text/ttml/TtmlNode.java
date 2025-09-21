package com.google.android.exoplayer2.text.ttml;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.text.SpannableStringBuilder;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.util.Assertions;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.TreeMap;
import java.util.TreeSet;
import java.util.Map.Entry;

final class TtmlNode {
   public static final String ANNOTATION_POSITION_AFTER = "after";
   public static final String ANNOTATION_POSITION_BEFORE = "before";
   public static final String ANNOTATION_POSITION_OUTSIDE = "outside";
   public static final String ANONYMOUS_REGION_ID = "";
   public static final String ATTR_EBUTTS_MULTI_ROW_ALIGN = "multiRowAlign";
   public static final String ATTR_ID = "id";
   public static final String ATTR_TTS_BACKGROUND_COLOR = "backgroundColor";
   public static final String ATTR_TTS_COLOR = "color";
   public static final String ATTR_TTS_DISPLAY_ALIGN = "displayAlign";
   public static final String ATTR_TTS_EXTENT = "extent";
   public static final String ATTR_TTS_FONT_FAMILY = "fontFamily";
   public static final String ATTR_TTS_FONT_SIZE = "fontSize";
   public static final String ATTR_TTS_FONT_STYLE = "fontStyle";
   public static final String ATTR_TTS_FONT_WEIGHT = "fontWeight";
   public static final String ATTR_TTS_ORIGIN = "origin";
   public static final String ATTR_TTS_RUBY = "ruby";
   public static final String ATTR_TTS_RUBY_POSITION = "rubyPosition";
   public static final String ATTR_TTS_SHEAR = "shear";
   public static final String ATTR_TTS_TEXT_ALIGN = "textAlign";
   public static final String ATTR_TTS_TEXT_COMBINE = "textCombine";
   public static final String ATTR_TTS_TEXT_DECORATION = "textDecoration";
   public static final String ATTR_TTS_TEXT_EMPHASIS = "textEmphasis";
   public static final String ATTR_TTS_WRITING_MODE = "writingMode";
   public static final String BOLD = "bold";
   public static final String CENTER = "center";
   public static final String COMBINE_ALL = "all";
   public static final String COMBINE_NONE = "none";
   public static final String END = "end";
   public static final String ITALIC = "italic";
   public static final String LEFT = "left";
   public static final String LINETHROUGH = "linethrough";
   public static final String NO_LINETHROUGH = "nolinethrough";
   public static final String NO_UNDERLINE = "nounderline";
   public static final String RIGHT = "right";
   public static final String RUBY_BASE = "base";
   public static final String RUBY_BASE_CONTAINER = "baseContainer";
   public static final String RUBY_CONTAINER = "container";
   public static final String RUBY_DELIMITER = "delimiter";
   public static final String RUBY_TEXT = "text";
   public static final String RUBY_TEXT_CONTAINER = "textContainer";
   public static final String START = "start";
   public static final String TAG_BODY = "body";
   public static final String TAG_BR = "br";
   public static final String TAG_DATA = "data";
   public static final String TAG_DIV = "div";
   public static final String TAG_HEAD = "head";
   public static final String TAG_IMAGE = "image";
   public static final String TAG_INFORMATION = "information";
   public static final String TAG_LAYOUT = "layout";
   public static final String TAG_METADATA = "metadata";
   public static final String TAG_P = "p";
   public static final String TAG_REGION = "region";
   public static final String TAG_SPAN = "span";
   public static final String TAG_STYLE = "style";
   public static final String TAG_STYLING = "styling";
   public static final String TAG_TT = "tt";
   public static final String TEXT_EMPHASIS_AUTO = "auto";
   public static final String TEXT_EMPHASIS_MARK_CIRCLE = "circle";
   public static final String TEXT_EMPHASIS_MARK_DOT = "dot";
   public static final String TEXT_EMPHASIS_MARK_FILLED = "filled";
   public static final String TEXT_EMPHASIS_MARK_OPEN = "open";
   public static final String TEXT_EMPHASIS_MARK_SESAME = "sesame";
   public static final String TEXT_EMPHASIS_NONE = "none";
   public static final String UNDERLINE = "underline";
   public static final String VERTICAL = "tb";
   public static final String VERTICAL_LR = "tblr";
   public static final String VERTICAL_RL = "tbrl";
   private List<TtmlNode> children;
   public final long endTimeUs;
   public final String imageId;
   public final boolean isTextNode;
   private final HashMap<String, Integer> nodeEndsByRegion;
   private final HashMap<String, Integer> nodeStartsByRegion;
   public final TtmlNode parent;
   public final String regionId;
   public final long startTimeUs;
   public final TtmlStyle style;
   private final String[] styleIds;
   public final String tag;
   public final String text;

   private TtmlNode(String var1, String var2, long var3, long var5, TtmlStyle var7, String[] var8, String var9, String var10, TtmlNode var11) {
      this.tag = var1;
      this.text = var2;
      this.imageId = var10;
      this.style = var7;
      this.styleIds = var8;
      boolean var12;
      if (var2 != null) {
         var12 = true;
      } else {
         var12 = false;
      }

      this.isTextNode = var12;
      this.startTimeUs = var3;
      this.endTimeUs = var5;
      this.regionId = (String)Assertions.checkNotNull(var9);
      this.parent = var11;
      this.nodeStartsByRegion = new HashMap<>();
      this.nodeEndsByRegion = new HashMap<>();
   }

   private void applyStyleToOutput(Map<String, TtmlStyle> var1, Cue.Builder var2, int var3, int var4, int var5) {
      TtmlStyle var8 = TtmlRenderUtil.resolveStyle(this.style, this.styleIds, var1);
      SpannableStringBuilder var7 = (SpannableStringBuilder)var2.getText();
      SpannableStringBuilder var6 = var7;
      if (var7 == null) {
         var6 = new SpannableStringBuilder();
         var2.setText(var6);
      }

      if (var8 != null) {
         TtmlRenderUtil.applyStylesToSpan(var6, var3, var4, var8, this.parent, var1, var5);
         if ("p".equals(this.tag)) {
            if (var8.getShearPercentage() != Float.MAX_VALUE) {
               var2.setShearDegrees(var8.getShearPercentage() * -90.0F / 100.0F);
            }

            if (var8.getTextAlign() != null) {
               var2.setTextAlignment(var8.getTextAlign());
            }

            if (var8.getMultiRowAlign() != null) {
               var2.setMultiRowAlignment(var8.getMultiRowAlign());
            }
         }
      }
   }

   public static TtmlNode buildNode(String var0, long var1, long var3, TtmlStyle var5, String[] var6, String var7, String var8, TtmlNode var9) {
      return new TtmlNode(var0, null, var1, var3, var5, var6, var7, var8, var9);
   }

   public static TtmlNode buildTextNode(String var0) {
      return new TtmlNode(null, TtmlRenderUtil.applyTextElementSpacePolicy(var0), -9223372036854775807L, -9223372036854775807L, null, null, "", null, null);
   }

   private static void cleanUpText(SpannableStringBuilder var0) {
      int var1 = var0.length();
      byte var3 = 0;

      for (DeleteTextSpan var5 : (DeleteTextSpan[])var0.getSpans(0, var1, DeleteTextSpan.class)) {
         var0.replace(var0.getSpanStart(var5), var0.getSpanEnd(var5), "");
      }

      for (int var8 = 0; var8 < var0.length(); var8++) {
         if (var0.charAt(var8) == ' ') {
            int var4 = var8 + 1;
            int var11 = var4;

            while (var11 < var0.length() && var0.charAt(var11) == ' ') {
               var11++;
            }

            var11 -= var4;
            if (var11 > 0) {
               var0.delete(var8, var11 + var8);
            }
         }
      }

      if (var0.length() > 0 && var0.charAt(0) == ' ') {
         var0.delete(0, 1);
      }

      for (int var9 = 0; var9 < var0.length() - 1; var9++) {
         if (var0.charAt(var9) == '\n') {
            int var13 = var9 + 1;
            if (var0.charAt(var13) == ' ') {
               var0.delete(var13, var9 + 2);
            }
         }
      }

      var1 = var3;
      if (var0.length() > 0) {
         var1 = var3;
         if (var0.charAt(var0.length() - 1) == ' ') {
            var0.delete(var0.length() - 1, var0.length());
            var1 = var3;
         }
      }

      for (; var1 < var0.length() - 1; var1++) {
         if (var0.charAt(var1) == ' ') {
            int var14 = var1 + 1;
            if (var0.charAt(var14) == '\n') {
               var0.delete(var1, var14);
            }
         }
      }

      if (var0.length() > 0 && var0.charAt(var0.length() - 1) == '\n') {
         var0.delete(var0.length() - 1, var0.length());
      }
   }

   private void getEventTimes(TreeSet<Long> var1, boolean var2) {
      boolean var5 = "p".equals(this.tag);
      boolean var4 = "div".equals(this.tag);
      if (var2 || var5 || var4 && this.imageId != null) {
         long var6 = this.startTimeUs;
         if (var6 != -9223372036854775807L) {
            var1.add(var6);
         }

         var6 = this.endTimeUs;
         if (var6 != -9223372036854775807L) {
            var1.add(var6);
         }
      }

      if (this.children != null) {
         for (int var3 = 0; var3 < this.children.size(); var3++) {
            TtmlNode var8 = this.children.get(var3);
            if (!var2 && !var5) {
               var4 = false;
            } else {
               var4 = true;
            }

            var8.getEventTimes(var1, var4);
         }
      }
   }

   private static SpannableStringBuilder getRegionOutputText(String var0, Map<String, Cue.Builder> var1) {
      if (!var1.containsKey(var0)) {
         Cue.Builder var2 = new Cue.Builder();
         var2.setText(new SpannableStringBuilder());
         var1.put(var0, var2);
      }

      return (SpannableStringBuilder)Assertions.checkNotNull(((Cue.Builder)var1.get(var0)).getText());
   }

   private void traverseForImage(long var1, String var3, List<Pair<String, String>> var4) {
      if (!"".equals(this.regionId)) {
         var3 = this.regionId;
      }

      if (this.isActive(var1) && "div".equals(this.tag) && this.imageId != null) {
         var4.add(new Pair(var3, this.imageId));
      } else {
         for (int var5 = 0; var5 < this.getChildCount(); var5++) {
            this.getChild(var5).traverseForImage(var1, var3, var4);
         }
      }
   }

   private void traverseForStyle(long var1, Map<String, TtmlStyle> var3, Map<String, TtmlRegion> var4, String var5, Map<String, Cue.Builder> var6) {
      if (this.isActive(var1)) {
         if (!"".equals(this.regionId)) {
            var5 = this.regionId;
         }

         Iterator var11 = this.nodeEndsByRegion.entrySet().iterator();

         while (true) {
            boolean var9 = var11.hasNext();
            int var7 = 0;
            if (!var9) {
               while (var7 < this.getChildCount()) {
                  this.getChild(var7).traverseForStyle(var1, var3, var4, var5, var6);
                  var7++;
               }

               return;
            }

            Entry var12 = (Entry)var11.next();
            String var10 = (String)var12.getKey();
            if (this.nodeStartsByRegion.containsKey(var10)) {
               var7 = this.nodeStartsByRegion.get(var10);
            } else {
               var7 = 0;
            }

            int var8 = (Integer)var12.getValue();
            if (var7 != var8) {
               this.applyStyleToOutput(
                  var3,
                  (Cue.Builder)Assertions.checkNotNull((Cue.Builder)var6.get(var10)),
                  var7,
                  var8,
                  ((TtmlRegion)Assertions.checkNotNull((TtmlRegion)var4.get(var5))).verticalType
               );
            }
         }
      }
   }

   private void traverseForText(long var1, boolean var3, String var4, Map<String, Cue.Builder> var5) {
      this.nodeStartsByRegion.clear();
      this.nodeEndsByRegion.clear();
      if (!"metadata".equals(this.tag)) {
         if (!"".equals(this.regionId)) {
            var4 = this.regionId;
         }

         if (this.isTextNode && var3) {
            getRegionOutputText(var4, var5).append((CharSequence)Assertions.checkNotNull(this.text));
         } else if ("br".equals(this.tag) && var3) {
            getRegionOutputText(var4, var5).append('\n');
         } else if (this.isActive(var1)) {
            for (Entry var9 : var5.entrySet()) {
               this.nodeStartsByRegion.put((String)var9.getKey(), ((CharSequence)Assertions.checkNotNull(((Cue.Builder)var9.getValue()).getText())).length());
            }

            boolean var8 = "p".equals(this.tag);

            for (int var6 = 0; var6 < this.getChildCount(); var6++) {
               TtmlNode var13 = this.getChild(var6);
               boolean var7;
               if (!var3 && !var8) {
                  var7 = false;
               } else {
                  var7 = true;
               }

               var13.traverseForText(var1, var7, var4, var5);
            }

            if (var8) {
               TtmlRenderUtil.endParagraph(getRegionOutputText(var4, var5));
            }

            for (Entry var12 : var5.entrySet()) {
               this.nodeEndsByRegion.put((String)var12.getKey(), ((CharSequence)Assertions.checkNotNull(((Cue.Builder)var12.getValue()).getText())).length());
            }
         }
      }
   }

   public void addChild(TtmlNode var1) {
      if (this.children == null) {
         this.children = new ArrayList<>();
      }

      this.children.add(var1);
   }

   public TtmlNode getChild(int var1) {
      List var2 = this.children;
      if (var2 != null) {
         return (TtmlNode)var2.get(var1);
      } else {
         throw new IndexOutOfBoundsException();
      }
   }

   public int getChildCount() {
      List var2 = this.children;
      int var1;
      if (var2 == null) {
         var1 = 0;
      } else {
         var1 = var2.size();
      }

      return var1;
   }

   public List<Cue> getCues(long var1, Map<String, TtmlStyle> var3, Map<String, TtmlRegion> var4, Map<String, String> var5) {
      ArrayList var7 = new ArrayList();
      this.traverseForImage(var1, this.regionId, var7);
      TreeMap var6 = new TreeMap();
      this.traverseForText(var1, false, this.regionId, var6);
      this.traverseForStyle(var1, var3, var4, this.regionId, var6);
      ArrayList var10 = new ArrayList();

      for (Pair var8 : var7) {
         String var9 = (String)var5.get(var8.second);
         if (var9 != null) {
            byte[] var17 = Base64.decode(var9, 0);
            Bitmap var18 = BitmapFactory.decodeByteArray(var17, 0, var17.length);
            TtmlRegion var16 = (TtmlRegion)Assertions.checkNotNull((TtmlRegion)var4.get(var8.first));
            var10.add(
               new Cue.Builder()
                  .setBitmap(var18)
                  .setPosition(var16.position)
                  .setPositionAnchor(0)
                  .setLine(var16.line, 0)
                  .setLineAnchor(var16.lineAnchor)
                  .setSize(var16.width)
                  .setBitmapHeight(var16.height)
                  .setVerticalType(var16.verticalType)
                  .build()
            );
         }
      }

      for (Entry var14 : var6.entrySet()) {
         TtmlRegion var11 = (TtmlRegion)Assertions.checkNotNull((TtmlRegion)var4.get(var14.getKey()));
         Cue.Builder var15 = (Cue.Builder)var14.getValue();
         cleanUpText((SpannableStringBuilder)Assertions.checkNotNull(var15.getText()));
         var15.setLine(var11.line, var11.lineType);
         var15.setLineAnchor(var11.lineAnchor);
         var15.setPosition(var11.position);
         var15.setSize(var11.width);
         var15.setTextSize(var11.textSize, var11.textSizeType);
         var15.setVerticalType(var11.verticalType);
         var10.add(var15.build());
      }

      return var10;
   }

   public long[] getEventTimesUs() {
      TreeSet var3 = new TreeSet();
      int var1 = 0;
      this.getEventTimes(var3, false);
      long[] var2 = new long[var3.size()];

      for (Iterator var4 = var3.iterator(); var4.hasNext(); var1++) {
         var2[var1] = (Long)var4.next();
      }

      return var2;
   }

   public String[] getStyleIds() {
      return this.styleIds;
   }

   public boolean isActive(long var1) {
      long var4 = this.startTimeUs;
      boolean var3;
      if ((var4 != -9223372036854775807L || this.endTimeUs != -9223372036854775807L)
         && (var4 > var1 || this.endTimeUs != -9223372036854775807L)
         && (var4 != -9223372036854775807L || var1 >= this.endTimeUs)
         && (var4 > var1 || var1 >= this.endTimeUs)) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }
}
