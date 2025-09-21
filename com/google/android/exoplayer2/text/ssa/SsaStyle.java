package com.google.android.exoplayer2.text.ssa;

import android.graphics.Color;
import android.graphics.PointF;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.primitives.Ints;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class SsaStyle {
   public static final int SSA_ALIGNMENT_BOTTOM_CENTER = 2;
   public static final int SSA_ALIGNMENT_BOTTOM_LEFT = 1;
   public static final int SSA_ALIGNMENT_BOTTOM_RIGHT = 3;
   public static final int SSA_ALIGNMENT_MIDDLE_CENTER = 5;
   public static final int SSA_ALIGNMENT_MIDDLE_LEFT = 4;
   public static final int SSA_ALIGNMENT_MIDDLE_RIGHT = 6;
   public static final int SSA_ALIGNMENT_TOP_CENTER = 8;
   public static final int SSA_ALIGNMENT_TOP_LEFT = 7;
   public static final int SSA_ALIGNMENT_TOP_RIGHT = 9;
   public static final int SSA_ALIGNMENT_UNKNOWN = -1;
   private static final String TAG = "SsaStyle";
   public final int alignment;
   public final boolean bold;
   public final float fontSize;
   public final boolean italic;
   public final String name;
   public final Integer primaryColor;
   public final boolean strikeout;
   public final boolean underline;

   private SsaStyle(String var1, int var2, Integer var3, float var4, boolean var5, boolean var6, boolean var7, boolean var8) {
      this.name = var1;
      this.alignment = var2;
      this.primaryColor = var3;
      this.fontSize = var4;
      this.bold = var5;
      this.italic = var6;
      this.underline = var7;
      this.strikeout = var8;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static SsaStyle fromStyleLine(String var0, SsaStyle.Format var1) {
      Assertions.checkArgument(var0.startsWith("Style:"));
      String[] var9 = TextUtils.split(var0.substring(6), ",");
      if (var9.length != var1.length) {
         Log.w(
            "SsaStyle",
            Util.formatInvariant("Skipping malformed 'Style:' line (expected %s values, found %s): '%s'", new Object[]{var1.length, var9.length, var0})
         );
         return null;
      } else {
         RuntimeException var10000;
         label136: {
            int var3;
            String var10;
            label129: {
               try {
                  var10 = var9[var1.nameIndex].trim();
                  if (var1.alignmentIndex != -1) {
                     var3 = parseAlignment(var9[var1.alignmentIndex].trim());
                     break label129;
                  }
               } catch (RuntimeException var18) {
                  var10000 = var18;
                  boolean var10001 = false;
                  break label136;
               }

               var3 = -1;
            }

            Integer var8;
            label119: {
               try {
                  if (var1.primaryColorIndex != -1) {
                     var8 = parseColor(var9[var1.primaryColorIndex].trim());
                     break label119;
                  }
               } catch (RuntimeException var17) {
                  var10000 = var17;
                  boolean var21 = false;
                  break label136;
               }

               var8 = null;
            }

            float var2;
            label109: {
               try {
                  if (var1.fontSizeIndex != -1) {
                     var2 = parseFontSize(var9[var1.fontSizeIndex].trim());
                     break label109;
                  }
               } catch (RuntimeException var16) {
                  var10000 = var16;
                  boolean var22 = false;
                  break label136;
               }

               var2 = -Float.MAX_VALUE;
            }

            boolean var4;
            label100: {
               label99: {
                  try {
                     if (var1.boldIndex != -1 && parseBooleanValue(var9[var1.boldIndex].trim())) {
                        break label99;
                     }
                  } catch (RuntimeException var15) {
                     var10000 = var15;
                     boolean var23 = false;
                     break label136;
                  }

                  var4 = false;
                  break label100;
               }

               var4 = true;
            }

            boolean var5;
            label89: {
               label88: {
                  try {
                     if (var1.italicIndex != -1 && parseBooleanValue(var9[var1.italicIndex].trim())) {
                        break label88;
                     }
                  } catch (RuntimeException var14) {
                     var10000 = var14;
                     boolean var24 = false;
                     break label136;
                  }

                  var5 = false;
                  break label89;
               }

               var5 = true;
            }

            boolean var6;
            label78: {
               label77: {
                  try {
                     if (var1.underlineIndex != -1 && parseBooleanValue(var9[var1.underlineIndex].trim())) {
                        break label77;
                     }
                  } catch (RuntimeException var13) {
                     var10000 = var13;
                     boolean var25 = false;
                     break label136;
                  }

                  var6 = false;
                  break label78;
               }

               var6 = true;
            }

            boolean var7;
            label67: {
               label66: {
                  try {
                     if (var1.strikeoutIndex != -1 && parseBooleanValue(var9[var1.strikeoutIndex].trim())) {
                        break label66;
                     }
                  } catch (RuntimeException var12) {
                     var10000 = var12;
                     boolean var26 = false;
                     break label136;
                  }

                  var7 = false;
                  break label67;
               }

               var7 = true;
            }

            try {
               return new SsaStyle(var10, var3, var8, var2, var4, var5, var6, var7);
            } catch (RuntimeException var11) {
               var10000 = var11;
               boolean var27 = false;
            }
         }

         RuntimeException var20 = var10000;
         StringBuilder var19 = new StringBuilder(String.valueOf(var0).length() + 36);
         var19.append("Skipping malformed 'Style:' line: '");
         var19.append(var0);
         var19.append("'");
         Log.w("SsaStyle", var19.toString(), var20);
         return null;
      }
   }

   private static boolean isValidAlignment(int var0) {
      switch (var0) {
         case 1:
         case 2:
         case 3:
         case 4:
         case 5:
         case 6:
         case 7:
         case 8:
         case 9:
            return true;
         default:
            return false;
      }
   }

   private static int parseAlignment(String var0) {
      label19: {
         int var1;
         boolean var2;
         try {
            var1 = Integer.parseInt(var0.trim());
            var2 = isValidAlignment(var1);
         } catch (NumberFormatException var4) {
            break label19;
         }

         if (var2) {
            return var1;
         }
      }

      var0 = String.valueOf(var0);
      if (var0.length() != 0) {
         var0 = "Ignoring unknown alignment: ".concat(var0);
      } else {
         var0 = new String("Ignoring unknown alignment: ");
      }

      Log.w("SsaStyle", var0);
      return -1;
   }

   private static boolean parseBooleanValue(String var0) {
      boolean var2 = false;

      int var1;
      try {
         var1 = Integer.parseInt(var0);
      } catch (NumberFormatException var5) {
         StringBuilder var3 = new StringBuilder(String.valueOf(var0).length() + 33);
         var3.append("Failed to parse boolean value: '");
         var3.append(var0);
         var3.append("'");
         Log.w("SsaStyle", var3.toString(), var5);
         return false;
      }

      if (var1 == 1 || var1 == -1) {
         var2 = true;
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static Integer parseColor(String var0) {
      long var5;
      label35: {
         IllegalArgumentException var10000;
         label37: {
            label33: {
               try {
                  if (var0.startsWith("&H")) {
                     var5 = Long.parseLong(var0.substring(2), 16);
                     break label33;
                  }
               } catch (IllegalArgumentException var11) {
                  var10000 = var11;
                  boolean var10001 = false;
                  break label37;
               }

               try {
                  var5 = Long.parseLong(var0);
               } catch (IllegalArgumentException var10) {
                  var10000 = var10;
                  boolean var12 = false;
                  break label37;
               }
            }

            boolean var4;
            if (var5 <= 4294967295L) {
               var4 = true;
            } else {
               var4 = false;
            }

            try {
               Assertions.checkArgument(var4);
               break label35;
            } catch (IllegalArgumentException var9) {
               var10000 = var9;
               boolean var13 = false;
            }
         }

         IllegalArgumentException var8 = var10000;
         StringBuilder var7 = new StringBuilder(String.valueOf(var0).length() + 36);
         var7.append("Failed to parse color expression: '");
         var7.append(var0);
         var7.append("'");
         Log.w("SsaStyle", var7.toString(), var8);
         return null;
      }

      int var3 = Ints.checkedCast(var5 >> 24 & 255L ^ 255L);
      int var1 = Ints.checkedCast(var5 >> 16 & 255L);
      int var2 = Ints.checkedCast(var5 >> 8 & 255L);
      return Color.argb(var3, Ints.checkedCast(var5 & 255L), var2, var1);
   }

   private static float parseFontSize(String var0) {
      try {
         return Float.parseFloat(var0);
      } catch (NumberFormatException var4) {
         StringBuilder var3 = new StringBuilder(String.valueOf(var0).length() + 29);
         var3.append("Failed to parse font size: '");
         var3.append(var0);
         var3.append("'");
         Log.w("SsaStyle", var3.toString(), var4);
         return -Float.MAX_VALUE;
      }
   }

   static final class Format {
      public final int alignmentIndex;
      public final int boldIndex;
      public final int fontSizeIndex;
      public final int italicIndex;
      public final int length;
      public final int nameIndex;
      public final int primaryColorIndex;
      public final int strikeoutIndex;
      public final int underlineIndex;

      private Format(int var1, int var2, int var3, int var4, int var5, int var6, int var7, int var8, int var9) {
         this.nameIndex = var1;
         this.alignmentIndex = var2;
         this.primaryColorIndex = var3;
         this.fontSizeIndex = var4;
         this.boldIndex = var5;
         this.italicIndex = var6;
         this.underlineIndex = var7;
         this.strikeoutIndex = var8;
         this.length = var9;
      }

      public static SsaStyle.Format fromFormatLine(String var0) {
         String[] var11 = TextUtils.split(var0.substring(7), ",");
         int var1 = 0;
         int var10 = -1;
         int var9 = -1;
         int var8 = -1;
         int var7 = -1;
         int var6 = -1;
         int var5 = -1;
         int var4 = -1;

         int var3;
         for (var3 = -1; var1 < var11.length; var1++) {
            byte var2;
            label65: {
               var0 = Ascii.toLowerCase(var11[var1].trim());
               var0.hashCode();
               switch (var0.hashCode()) {
                  case -1178781136:
                     if (var0.equals("italic")) {
                        var2 = 0;
                        break label65;
                     }
                     break;
                  case -1026963764:
                     if (var0.equals("underline")) {
                        var2 = 1;
                        break label65;
                     }
                     break;
                  case -192095652:
                     if (var0.equals("strikeout")) {
                        var2 = 2;
                        break label65;
                     }
                     break;
                  case -70925746:
                     if (var0.equals("primarycolour")) {
                        var2 = 3;
                        break label65;
                     }
                     break;
                  case 3029637:
                     if (var0.equals("bold")) {
                        var2 = 4;
                        break label65;
                     }
                     break;
                  case 3373707:
                     if (var0.equals("name")) {
                        var2 = 5;
                        break label65;
                     }
                     break;
                  case 366554320:
                     if (var0.equals("fontsize")) {
                        var2 = 6;
                        break label65;
                     }
                     break;
                  case 1767875043:
                     if (var0.equals("alignment")) {
                        var2 = 7;
                        break label65;
                     }
               }

               var2 = -1;
            }

            switch (var2) {
               case 0:
                  var5 = var1;
                  break;
               case 1:
                  var4 = var1;
                  break;
               case 2:
                  var3 = var1;
                  break;
               case 3:
                  var8 = var1;
                  break;
               case 4:
                  var6 = var1;
                  break;
               case 5:
                  var10 = var1;
                  break;
               case 6:
                  var7 = var1;
                  break;
               case 7:
                  var9 = var1;
            }
         }

         SsaStyle.Format var13;
         if (var10 != -1) {
            var13 = new SsaStyle.Format(var10, var9, var8, var7, var6, var5, var4, var3, var11.length);
         } else {
            var13 = null;
         }

         return var13;
      }
   }

   static final class Overrides {
      private static final Pattern ALIGNMENT_OVERRIDE_PATTERN = Pattern.compile("\\\\an(\\d+)");
      private static final Pattern BRACES_PATTERN = Pattern.compile("\\{([^}]*)\\}");
      private static final Pattern MOVE_PATTERN = Pattern.compile(
         Util.formatInvariant("\\\\move\\(%1$s,%1$s,(%1$s),(%1$s)(?:,%1$s,%1$s)?\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"})
      );
      private static final String PADDED_DECIMAL_PATTERN = "\\s*\\d+(?:\\.\\d+)?\\s*";
      private static final Pattern POSITION_PATTERN = Pattern.compile(
         Util.formatInvariant("\\\\pos\\((%1$s),(%1$s)\\)", new Object[]{"\\s*\\d+(?:\\.\\d+)?\\s*"})
      );
      private static final String TAG = "SsaStyle.Overrides";
      public final int alignment;
      public final PointF position;

      private Overrides(int var1, PointF var2) {
         this.alignment = var1;
         this.position = var2;
      }

      private static int parseAlignmentOverride(String var0) {
         Matcher var2 = ALIGNMENT_OVERRIDE_PATTERN.matcher(var0);
         int var1;
         if (var2.find()) {
            var1 = SsaStyle.parseAlignment((String)Assertions.checkNotNull(var2.group(1)));
         } else {
            var1 = -1;
         }

         return var1;
      }

      public static SsaStyle.Overrides parseFromDialogue(String var0) {
         Matcher var5 = BRACES_PATTERN.matcher(var0);
         PointF var9 = null;
         int var1 = -1;

         while (var5.find()) {
            String var6 = (String)Assertions.checkNotNull(var5.group(1));

            PointF var3;
            label28: {
               PointF var4;
               try {
                  var4 = parsePosition(var6);
               } catch (RuntimeException var8) {
                  var3 = var9;
                  break label28;
               }

               var3 = var9;
               if (var4 != null) {
                  var3 = var4;
               }
            }

            int var2;
            try {
               var2 = parseAlignmentOverride(var6);
            } catch (RuntimeException var7) {
               var9 = var3;
               continue;
            }

            var9 = var3;
            if (var2 != -1) {
               var1 = var2;
               var9 = var3;
            }
         }

         return new SsaStyle.Overrides(var1, var9);
      }

      private static PointF parsePosition(String var0) {
         Matcher var4 = POSITION_PATTERN.matcher(var0);
         Matcher var5 = MOVE_PATTERN.matcher(var0);
         boolean var2 = var4.find();
         boolean var1 = var5.find();
         String var7;
         if (var2) {
            if (var1) {
               StringBuilder var3 = new StringBuilder(String.valueOf(var0).length() + 82);
               var3.append("Override has both \\pos(x,y) and \\move(x1,y1,x2,y2); using \\pos values. override='");
               var3.append(var0);
               var3.append("'");
               Log.i("SsaStyle.Overrides", var3.toString());
            }

            var7 = var4.group(1);
            var0 = var4.group(2);
         } else {
            if (!var1) {
               return null;
            }

            var7 = var5.group(1);
            var0 = var5.group(2);
         }

         return new PointF(Float.parseFloat(((String)Assertions.checkNotNull(var7)).trim()), Float.parseFloat(((String)Assertions.checkNotNull(var0)).trim()));
      }

      public static String stripStyleOverrides(String var0) {
         return BRACES_PATTERN.matcher(var0).replaceAll("");
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface SsaAlignment {
   }
}
