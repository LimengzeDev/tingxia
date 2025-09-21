package com.google.android.exoplayer2.text.ssa;

import android.text.SpannableString;
import android.text.Layout.Alignment;
import android.text.style.ForegroundColorSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.UnderlineSpan;
import com.google.android.exoplayer2.text.Cue;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.Collection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class SsaDecoder extends SimpleSubtitleDecoder {
   private static final float DEFAULT_MARGIN = 0.05F;
   private static final String DIALOGUE_LINE_PREFIX = "Dialogue:";
   static final String FORMAT_LINE_PREFIX = "Format:";
   private static final Pattern SSA_TIMECODE_PATTERN = Pattern.compile("(?:(\\d+):)?(\\d+):(\\d+)[:.](\\d+)");
   static final String STYLE_LINE_PREFIX = "Style:";
   private static final String TAG = "SsaDecoder";
   private final SsaDialogueFormat dialogueFormatFromInitializationData;
   private final boolean haveInitializationData;
   private float screenHeight;
   private float screenWidth = -Float.MAX_VALUE;
   private Map<String, SsaStyle> styles;

   public SsaDecoder() {
      this(null);
   }

   public SsaDecoder(List<byte[]> var1) {
      super("SsaDecoder");
      this.screenHeight = -Float.MAX_VALUE;
      if (var1 != null && !var1.isEmpty()) {
         this.haveInitializationData = true;
         String var2 = Util.fromUtf8Bytes((byte[])var1.get(0));
         Assertions.checkArgument(var2.startsWith("Format:"));
         this.dialogueFormatFromInitializationData = (SsaDialogueFormat)Assertions.checkNotNull(SsaDialogueFormat.fromFormatLine(var2));
         this.parseHeader(new ParsableByteArray((byte[])var1.get(1)));
      } else {
         this.haveInitializationData = false;
         this.dialogueFormatFromInitializationData = null;
      }
   }

   private static int addCuePlacerholderByTime(long var0, List<Long> var2, List<List<Cue>> var3) {
      int var4 = var2.size() - 1;

      while (true) {
         if (var4 < 0) {
            var4 = 0;
            break;
         }

         if ((Long)var2.get(var4) == var0) {
            return var4;
         }

         if ((Long)var2.get(var4) < var0) {
            var4++;
            break;
         }

         var4--;
      }

      var2.add(var4, var0);
      ArrayList var5 = new ArrayList;
      if (var4 == 0) {
         var5./* $VF: Unable to resugar constructor */<init>();
      } else {
         var5./* $VF: Unable to resugar constructor */<init>((Collection)var3.get(var4 - 1));
      }

      var3.add(var4, var5);
      return var4;
   }

   private static float computeDefaultLineOrPosition(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            return var0 != 2 ? -Float.MAX_VALUE : 0.95F;
         } else {
            return 0.5F;
         }
      } else {
         return 0.05F;
      }
   }

   private static Cue createCue(String var0, SsaStyle var1, SsaStyle.Overrides var2, float var3, float var4) {
      SpannableString var8 = new SpannableString(var0);
      Cue.Builder var7 = new Cue.Builder().setText(var8);
      if (var1 != null) {
         if (var1.primaryColor != null) {
            var8.setSpan(new ForegroundColorSpan(var1.primaryColor), 0, var8.length(), 33);
         }

         if (var1.fontSize != -Float.MAX_VALUE && var4 != -Float.MAX_VALUE) {
            var7.setTextSize(var1.fontSize / var4, 1);
         }

         if (var1.bold && var1.italic) {
            var8.setSpan(new StyleSpan(3), 0, var8.length(), 33);
         } else if (var1.bold) {
            var8.setSpan(new StyleSpan(1), 0, var8.length(), 33);
         } else if (var1.italic) {
            var8.setSpan(new StyleSpan(2), 0, var8.length(), 33);
         }

         if (var1.underline) {
            var8.setSpan(new UnderlineSpan(), 0, var8.length(), 33);
         }

         if (var1.strikeout) {
            var8.setSpan(new StrikethroughSpan(), 0, var8.length(), 33);
         }
      }

      int var6 = var2.alignment;
      int var5 = -1;
      if (var6 != -1) {
         var5 = var2.alignment;
      } else if (var1 != null) {
         var5 = var1.alignment;
      }

      var7.setTextAlignment(toTextAlignment(var5)).setPositionAnchor(toPositionAnchor(var5)).setLineAnchor(toLineAnchor(var5));
      if (var2.position != null && var4 != -Float.MAX_VALUE && var3 != -Float.MAX_VALUE) {
         var7.setPosition(var2.position.x / var3);
         var7.setLine(var2.position.y / var4, 0);
      } else {
         var7.setPosition(computeDefaultLineOrPosition(var7.getPositionAnchor()));
         var7.setLine(computeDefaultLineOrPosition(var7.getLineAnchor()), 0);
      }

      return var7.build();
   }

   private void parseDialogueLine(String var1, SsaDialogueFormat var2, List<List<Cue>> var3, List<Long> var4) {
      Assertions.checkArgument(var1.startsWith("Dialogue:"));
      String[] var11 = var1.substring(9).split(",", var2.length);
      if (var11.length != var2.length) {
         var1 = String.valueOf(var1);
         if (var1.length() != 0) {
            var1 = "Skipping dialogue line with fewer columns than format: ".concat(var1);
         } else {
            var1 = new String("Skipping dialogue line with fewer columns than format: ");
         }

         Log.w("SsaDecoder", var1);
      } else {
         long var7 = parseTimecodeUs(var11[var2.startTimeIndex]);
         if (var7 == -9223372036854775807L) {
            var1 = String.valueOf(var1);
            if (var1.length() != 0) {
               var1 = "Skipping invalid timing: ".concat(var1);
            } else {
               var1 = new String("Skipping invalid timing: ");
            }

            Log.w("SsaDecoder", var1);
         } else {
            long var9 = parseTimecodeUs(var11[var2.endTimeIndex]);
            if (var9 == -9223372036854775807L) {
               var1 = String.valueOf(var1);
               if (var1.length() != 0) {
                  var1 = "Skipping invalid timing: ".concat(var1);
               } else {
                  var1 = new String("Skipping invalid timing: ");
               }

               Log.w("SsaDecoder", var1);
            } else {
               SsaStyle var12;
               if (this.styles != null && var2.styleIndex != -1) {
                  var12 = this.styles.get(var11[var2.styleIndex].trim());
               } else {
                  var12 = null;
               }

               String var21 = var11[var2.textIndex];
               SsaStyle.Overrides var20 = SsaStyle.Overrides.parseFromDialogue(var21);
               Cue var13 = createCue(
                  SsaStyle.Overrides.stripStyleOverrides(var21).replace("\\N", "\n").replace("\\n", "\n").replace("\\h", " "),
                  var12,
                  var20,
                  this.screenWidth,
                  this.screenHeight
               );
               int var5 = addCuePlacerholderByTime(var7, var4, var3);

               for (int var6 = addCuePlacerholderByTime(var9, var4, var3); var5 < var6; var5++) {
                  ((List)var3.get(var5)).add(var13);
               }
            }
         }
      }
   }

   private void parseEventBody(ParsableByteArray var1, List<List<Cue>> var2, List<Long> var3) {
      SsaDialogueFormat var4;
      if (this.haveInitializationData) {
         var4 = this.dialogueFormatFromInitializationData;
      } else {
         var4 = null;
      }

      while (true) {
         String var5 = var1.readLine();
         if (var5 == null) {
            return;
         }

         if (var5.startsWith("Format:")) {
            var4 = SsaDialogueFormat.fromFormatLine(var5);
         } else if (var5.startsWith("Dialogue:")) {
            if (var4 == null) {
               var5 = String.valueOf(var5);
               if (var5.length() != 0) {
                  var5 = "Skipping dialogue line before complete format: ".concat(var5);
               } else {
                  var5 = new String("Skipping dialogue line before complete format: ");
               }

               Log.w("SsaDecoder", var5);
            } else {
               this.parseDialogueLine(var5, var4, var2, var3);
            }
         }
      }
   }

   private void parseHeader(ParsableByteArray var1) {
      while (true) {
         String var2 = var1.readLine();
         if (var2 != null) {
            if ("[Script Info]".equalsIgnoreCase(var2)) {
               this.parseScriptInfo(var1);
               continue;
            }

            if ("[V4+ Styles]".equalsIgnoreCase(var2)) {
               this.styles = parseStyles(var1);
               continue;
            }

            if ("[V4 Styles]".equalsIgnoreCase(var2)) {
               Log.i("SsaDecoder", "[V4 Styles] are not supported");
               continue;
            }

            if (!"[Events]".equalsIgnoreCase(var2)) {
               continue;
            }
         }

         return;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void parseScriptInfo(ParsableByteArray var1) {
      while (true) {
         String var2 = var1.readLine();
         if (var2 == null || var1.bytesLeft() != 0 && var1.peekUnsignedByte() == 91) {
            return;
         }

         String[] var6 = var2.split(":");
         if (var6.length == 2) {
            String var3 = Ascii.toLowerCase(var6[0].trim());
            var3.hashCode();
            if (!var3.equals("playresx")) {
               if (var3.equals("playresy")) {
                  try {
                     this.screenHeight = Float.parseFloat(var6[1].trim());
                  } catch (NumberFormatException var4) {
                     boolean var10001 = false;
                  }
               }
            } else {
               try {
                  this.screenWidth = Float.parseFloat(var6[1].trim());
               } catch (NumberFormatException var5) {
                  boolean var7 = false;
               }
            }
         }
      }
   }

   private static Map<String, SsaStyle> parseStyles(ParsableByteArray var0) {
      LinkedHashMap var3 = new LinkedHashMap();
      SsaStyle.Format var1 = null;

      while (true) {
         String var2 = var0.readLine();
         if (var2 == null || var0.bytesLeft() != 0 && var0.peekUnsignedByte() == 91) {
            return var3;
         }

         if (var2.startsWith("Format:")) {
            var1 = SsaStyle.Format.fromFormatLine(var2);
         } else if (var2.startsWith("Style:")) {
            if (var1 == null) {
               var2 = String.valueOf(var2);
               if (var2.length() != 0) {
                  var2 = "Skipping 'Style:' line before 'Format:' line: ".concat(var2);
               } else {
                  var2 = new String("Skipping 'Style:' line before 'Format:' line: ");
               }

               Log.w("SsaDecoder", var2);
            } else {
               SsaStyle var6 = SsaStyle.fromStyleLine(var2, var1);
               if (var6 != null) {
                  var3.put(var6.name, var6);
               }
            }
         }
      }
   }

   private static long parseTimecodeUs(String var0) {
      Matcher var1 = SSA_TIMECODE_PATTERN.matcher(var0.trim());
      return !var1.matches()
         ? -9223372036854775807L
         : Long.parseLong((String)Util.castNonNull(var1.group(1))) * 60L * 60L * 1000000L
            + Long.parseLong((String)Util.castNonNull(var1.group(2))) * 60L * 1000000L
            + Long.parseLong((String)Util.castNonNull(var1.group(3))) * 1000000L
            + Long.parseLong((String)Util.castNonNull(var1.group(4))) * 10000L;
   }

   private static int toLineAnchor(int var0) {
      switch (var0) {
         case -1:
            return Integer.MIN_VALUE;
         case 0:
         default:
            StringBuilder var1 = new StringBuilder(30);
            var1.append("Unknown alignment: ");
            var1.append(var0);
            Log.w("SsaDecoder", var1.toString());
            return Integer.MIN_VALUE;
         case 1:
         case 2:
         case 3:
            return 2;
         case 4:
         case 5:
         case 6:
            return 1;
         case 7:
         case 8:
         case 9:
            return 0;
      }
   }

   private static int toPositionAnchor(int var0) {
      switch (var0) {
         case -1:
            return Integer.MIN_VALUE;
         case 0:
         default:
            StringBuilder var1 = new StringBuilder(30);
            var1.append("Unknown alignment: ");
            var1.append(var0);
            Log.w("SsaDecoder", var1.toString());
            return Integer.MIN_VALUE;
         case 1:
         case 4:
         case 7:
            return 0;
         case 2:
         case 5:
         case 8:
            return 1;
         case 3:
         case 6:
         case 9:
            return 2;
      }
   }

   private static Alignment toTextAlignment(int var0) {
      switch (var0) {
         case -1:
            return null;
         case 0:
         default:
            StringBuilder var1 = new StringBuilder(30);
            var1.append("Unknown alignment: ");
            var1.append(var0);
            Log.w("SsaDecoder", var1.toString());
            return null;
         case 1:
         case 4:
         case 7:
            return Alignment.ALIGN_NORMAL;
         case 2:
         case 5:
         case 8:
            return Alignment.ALIGN_CENTER;
         case 3:
         case 6:
         case 9:
            return Alignment.ALIGN_OPPOSITE;
      }
   }

   @Override
   protected Subtitle decode(byte[] var1, int var2, boolean var3) {
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ParsableByteArray var6 = new ParsableByteArray(var1, var2);
      if (!this.haveInitializationData) {
         this.parseHeader(var6);
      }

      this.parseEventBody(var6, var4, var5);
      return new SsaSubtitle(var4, var5);
   }
}
