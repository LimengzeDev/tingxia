package com.google.android.exoplayer2.text.subrip;

import android.text.Html;
import android.text.Spanned;
import android.text.TextUtils;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.LongArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SubripDecoder extends SimpleSubtitleDecoder {
   private static final String ALIGN_BOTTOM_LEFT = "{\\an1}";
   private static final String ALIGN_BOTTOM_MID = "{\\an2}";
   private static final String ALIGN_BOTTOM_RIGHT = "{\\an3}";
   private static final String ALIGN_MID_LEFT = "{\\an4}";
   private static final String ALIGN_MID_MID = "{\\an5}";
   private static final String ALIGN_MID_RIGHT = "{\\an6}";
   private static final String ALIGN_TOP_LEFT = "{\\an7}";
   private static final String ALIGN_TOP_MID = "{\\an8}";
   private static final String ALIGN_TOP_RIGHT = "{\\an9}";
   private static final float END_FRACTION = 0.92F;
   private static final float MID_FRACTION = 0.5F;
   private static final float START_FRACTION = 0.08F;
   private static final String SUBRIP_ALIGNMENT_TAG = "\\{\\\\an[1-9]\\}";
   private static final Pattern SUBRIP_TAG_PATTERN = Pattern.compile("\\{\\\\.*?\\}");
   private static final String SUBRIP_TIMECODE = "(?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?";
   private static final Pattern SUBRIP_TIMING_LINE = Pattern.compile(
      "\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*-->\\s*((?:(\\d+):)?(\\d+):(\\d+)(?:,(\\d+))?)\\s*"
   );
   private static final String TAG = "SubripDecoder";
   private final ArrayList<String> tags;
   private final StringBuilder textBuilder = new StringBuilder();

   public SubripDecoder() {
      super("SubripDecoder");
      this.tags = new ArrayList<>();
   }

   private Cue buildCue(Spanned var1, String var2) {
      Cue.Builder var4 = new Cue.Builder().setText(var1);
      if (var2 == null) {
         return var4.build();
      } else {
         byte var3;
         label116: {
            switch (var2.hashCode()) {
               case -685620710:
                  if (var2.equals("{\\an1}")) {
                     var3 = 0;
                     break label116;
                  }
                  break;
               case -685620679:
                  if (var2.equals("{\\an2}")) {
                     var3 = 6;
                     break label116;
                  }
                  break;
               case -685620648:
                  if (var2.equals("{\\an3}")) {
                     var3 = 3;
                     break label116;
                  }
                  break;
               case -685620617:
                  if (var2.equals("{\\an4}")) {
                     var3 = 1;
                     break label116;
                  }
                  break;
               case -685620586:
                  if (var2.equals("{\\an5}")) {
                     var3 = 7;
                     break label116;
                  }
                  break;
               case -685620555:
                  if (var2.equals("{\\an6}")) {
                     var3 = 4;
                     break label116;
                  }
                  break;
               case -685620524:
                  if (var2.equals("{\\an7}")) {
                     var3 = 2;
                     break label116;
                  }
                  break;
               case -685620493:
                  if (var2.equals("{\\an8}")) {
                     var3 = 8;
                     break label116;
                  }
                  break;
               case -685620462:
                  if (var2.equals("{\\an9}")) {
                     var3 = 5;
                     break label116;
                  }
            }

            var3 = -1;
         }

         if (var3 == 0 || var3 == 1 || var3 == 2) {
            var4.setPositionAnchor(0);
         } else if (var3 != 3 && var3 != 4 && var3 != 5) {
            var4.setPositionAnchor(1);
         } else {
            var4.setPositionAnchor(2);
         }

         label91: {
            switch (var2.hashCode()) {
               case -685620710:
                  if (var2.equals("{\\an1}")) {
                     var3 = 0;
                     break label91;
                  }
                  break;
               case -685620679:
                  if (var2.equals("{\\an2}")) {
                     var3 = 1;
                     break label91;
                  }
                  break;
               case -685620648:
                  if (var2.equals("{\\an3}")) {
                     var3 = 2;
                     break label91;
                  }
                  break;
               case -685620617:
                  if (var2.equals("{\\an4}")) {
                     var3 = 6;
                     break label91;
                  }
                  break;
               case -685620586:
                  if (var2.equals("{\\an5}")) {
                     var3 = 7;
                     break label91;
                  }
                  break;
               case -685620555:
                  if (var2.equals("{\\an6}")) {
                     var3 = 8;
                     break label91;
                  }
                  break;
               case -685620524:
                  if (var2.equals("{\\an7}")) {
                     var3 = 3;
                     break label91;
                  }
                  break;
               case -685620493:
                  if (var2.equals("{\\an8}")) {
                     var3 = 4;
                     break label91;
                  }
                  break;
               case -685620462:
                  if (var2.equals("{\\an9}")) {
                     var3 = 5;
                     break label91;
                  }
            }

            var3 = -1;
         }

         if (var3 == 0 || var3 == 1 || var3 == 2) {
            var4.setLineAnchor(2);
         } else if (var3 != 3 && var3 != 4 && var3 != 5) {
            var4.setLineAnchor(1);
         } else {
            var4.setLineAnchor(0);
         }

         return var4.setPosition(getFractionalPositionForAnchorType(var4.getPositionAnchor()))
            .setLine(getFractionalPositionForAnchorType(var4.getLineAnchor()), 0)
            .build();
      }
   }

   static float getFractionalPositionForAnchorType(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 == 2) {
               return 0.92F;
            } else {
               throw new IllegalArgumentException();
            }
         } else {
            return 0.5F;
         }
      } else {
         return 0.08F;
      }
   }

   private static long parseTimecode(Matcher var0, int var1) {
      String var6 = var0.group(var1 + 1);
      long var2;
      if (var6 != null) {
         var2 = Long.parseLong(var6) * 60L * 60L * 1000L;
      } else {
         var2 = 0L;
      }

      long var4 = var2
         + Long.parseLong((String)Assertions.checkNotNull(var0.group(var1 + 2))) * 60L * 1000L
         + Long.parseLong((String)Assertions.checkNotNull(var0.group(var1 + 3))) * 1000L;
      String var7 = var0.group(var1 + 4);
      var2 = var4;
      if (var7 != null) {
         var2 = var4 + Long.parseLong(var7);
      }

      return var2 * 1000L;
   }

   private String processLine(String var1, ArrayList<String> var2) {
      String var6 = var1.trim();
      StringBuilder var8 = new StringBuilder(var6);
      Matcher var7 = SUBRIP_TAG_PATTERN.matcher(var6);
      int var3 = 0;

      while (var7.find()) {
         var6 = var7.group();
         var2.add(var6);
         int var5 = var7.start() - var3;
         int var4 = var6.length();
         var8.replace(var5, var5 + var4, "");
         var3 += var4;
      }

      return var8.toString();
   }

   @Override
   protected Subtitle decode(byte[] var1, int var2, boolean var3) {
      ArrayList var5 = new ArrayList();
      LongArray var6 = new LongArray();
      ParsableByteArray var7 = new ParsableByteArray(var1, var2);

      while (true) {
         String var10 = var7.readLine();
         var2 = 0;
         if (var10 == null) {
            break;
         }

         if (var10.length() != 0) {
            try {
               Integer.parseInt(var10);
            } catch (NumberFormatException var9) {
               String var11 = String.valueOf(var10);
               String var12;
               if (var11.length() != 0) {
                  var12 = "Skipping invalid index: ".concat(var11);
               } else {
                  var12 = new String("Skipping invalid index: ");
               }

               Log.w("SubripDecoder", var12);
               continue;
            }

            String var13 = var7.readLine();
            if (var13 == null) {
               Log.w("SubripDecoder", "Unexpected end");
               break;
            }

            Matcher var4 = SUBRIP_TIMING_LINE.matcher(var13);
            if (!var4.matches()) {
               String var16 = String.valueOf(var13);
               String var17;
               if (var16.length() != 0) {
                  var17 = "Skipping invalid timing: ".concat(var16);
               } else {
                  var17 = new String("Skipping invalid timing: ");
               }

               Log.w("SubripDecoder", var17);
            } else {
               var6.add(parseTimecode(var4, 1));
               var6.add(parseTimecode(var4, 6));
               this.textBuilder.setLength(0);
               this.tags.clear();

               for (String var14 = var7.readLine(); !TextUtils.isEmpty(var14); var14 = var7.readLine()) {
                  if (this.textBuilder.length() > 0) {
                     this.textBuilder.append("<br>");
                  }

                  this.textBuilder.append(this.processLine(var14, this.tags));
               }

               Spanned var8 = Html.fromHtml(this.textBuilder.toString());
               var4 = null;

               while (true) {
                  String var15 = var4;
                  if (var2 < this.tags.size()) {
                     var15 = this.tags.get(var2);
                     if (!var15.matches("\\{\\\\an[1-9]\\}")) {
                        var2++;
                        continue;
                     }
                  }

                  var5.add(this.buildCue(var8, var15));
                  var5.add(Cue.EMPTY);
                  break;
               }
            }
         }
      }

      return new SubripSubtitle(var5.toArray(new Cue[0]), var6.toArray());
   }
}
