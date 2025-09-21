package com.google.android.exoplayer2.text.webvtt;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class WebvttCssParser {
   private static final Pattern FONT_SIZE_PATTERN = Pattern.compile("^((?:[0-9]*\\.)?[0-9]+)(px|em|%)$");
   private static final String PROPERTY_BGCOLOR = "background-color";
   private static final String PROPERTY_COLOR = "color";
   private static final String PROPERTY_FONT_FAMILY = "font-family";
   private static final String PROPERTY_FONT_SIZE = "font-size";
   private static final String PROPERTY_FONT_STYLE = "font-style";
   private static final String PROPERTY_FONT_WEIGHT = "font-weight";
   private static final String PROPERTY_RUBY_POSITION = "ruby-position";
   private static final String PROPERTY_TEXT_COMBINE_UPRIGHT = "text-combine-upright";
   private static final String PROPERTY_TEXT_DECORATION = "text-decoration";
   private static final String RULE_END = "}";
   private static final String RULE_START = "{";
   private static final String TAG = "WebvttCssParser";
   private static final String VALUE_ALL = "all";
   private static final String VALUE_BOLD = "bold";
   private static final String VALUE_DIGITS = "digits";
   private static final String VALUE_ITALIC = "italic";
   private static final String VALUE_OVER = "over";
   private static final String VALUE_UNDER = "under";
   private static final String VALUE_UNDERLINE = "underline";
   private static final Pattern VOICE_NAME_PATTERN = Pattern.compile("\\[voice=\"([^\"]*)\"\\]");
   private final StringBuilder stringBuilder;
   private final ParsableByteArray styleInput = new ParsableByteArray();

   public WebvttCssParser() {
      this.stringBuilder = new StringBuilder();
   }

   private void applySelectorToStyle(WebvttCssStyle var1, String var2) {
      if (!"".equals(var2)) {
         int var3 = var2.indexOf(91);
         String var4 = var2;
         if (var3 != -1) {
            Matcher var7 = VOICE_NAME_PATTERN.matcher(var2.substring(var3));
            if (var7.matches()) {
               var1.setTargetVoice((String)Assertions.checkNotNull(var7.group(1)));
            }

            var4 = var2.substring(0, var3);
         }

         String[] var5 = Util.split(var4, "\\.");
         var4 = var5[0];
         var3 = var4.indexOf(35);
         if (var3 != -1) {
            var1.setTargetTagName(var4.substring(0, var3));
            var1.setTargetId(var4.substring(var3 + 1));
         } else {
            var1.setTargetTagName(var4);
         }

         if (var5.length > 1) {
            var1.setTargetClasses((String[])Util.nullSafeArrayCopyOfRange(var5, 1, var5.length));
         }
      }
   }

   private static boolean maybeSkipComment(ParsableByteArray var0) {
      int var1 = var0.getPosition();
      int var2 = var0.limit();
      byte[] var4 = var0.getData();
      if (var1 + 2 <= var2) {
         int var3 = var1 + 1;
         if (var4[var1] == 47) {
            var1 = var3 + 1;
            if (var4[var3] == 42) {
               while (true) {
                  var3 = var1 + 1;
                  if (var3 >= var2) {
                     var0.skipBytes(var2 - var0.getPosition());
                     return true;
                  }

                  if ((char)var4[var1] == '*' && (char)var4[var3] == '/') {
                     var1 = var3 + 1;
                     var2 = var1;
                  } else {
                     var1 = var3;
                  }
               }
            }
         }
      }

      return false;
   }

   private static boolean maybeSkipWhitespace(ParsableByteArray var0) {
      char var1 = peekCharAtPosition(var0, var0.getPosition());
      if (var1 != '\t' && var1 != '\n' && var1 != '\f' && var1 != '\r' && var1 != ' ') {
         return false;
      } else {
         var0.skipBytes(1);
         return true;
      }
   }

   private static void parseFontSize(String var0, WebvttCssStyle var1) {
      Matcher var3 = FONT_SIZE_PATTERN.matcher(Ascii.toLowerCase(var0));
      if (!var3.matches()) {
         StringBuilder var5 = new StringBuilder(String.valueOf(var0).length() + 22);
         var5.append("Invalid font-size: '");
         var5.append(var0);
         var5.append("'.");
         Log.w("WebvttCssParser", var5.toString());
      } else {
         var0 = (String)Assertions.checkNotNull(var3.group(2));
         var0.hashCode();
         switch (var0) {
            case "%":
               var1.setFontSizeUnit(3);
               break;
            case "em":
               var1.setFontSizeUnit(2);
               break;
            case "px":
               var1.setFontSizeUnit(1);
               break;
            default:
               throw new IllegalStateException();
         }

         var1.setFontSize(Float.parseFloat((String)Assertions.checkNotNull(var3.group(1))));
      }
   }

   private static String parseIdentifier(ParsableByteArray var0, StringBuilder var1) {
      boolean var4 = false;
      var1.setLength(0);
      int var3 = var0.getPosition();
      int var5 = var0.limit();

      while (var3 < var5 && !var4) {
         char var2 = (char)var0.getData()[var3];
         if ((var2 < 'A' || var2 > 'Z') && (var2 < 'a' || var2 > 'z') && (var2 < '0' || var2 > '9') && var2 != '#' && var2 != '-' && var2 != '.' && var2 != '_'
            )
          {
            var4 = true;
         } else {
            var3++;
            var1.append(var2);
         }
      }

      var0.skipBytes(var3 - var0.getPosition());
      return var1.toString();
   }

   static String parseNextToken(ParsableByteArray var0, StringBuilder var1) {
      skipWhitespaceAndComments(var0);
      if (var0.bytesLeft() == 0) {
         return null;
      } else {
         String var4 = parseIdentifier(var0, var1);
         if (!"".equals(var4)) {
            return var4;
         } else {
            char var2 = (char)var0.readUnsignedByte();
            StringBuilder var3 = new StringBuilder(1);
            var3.append(var2);
            return var3.toString();
         }
      }
   }

   private static String parsePropertyValue(ParsableByteArray var0, StringBuilder var1) {
      StringBuilder var4 = new StringBuilder();
      boolean var2 = false;

      while (!var2) {
         int var3 = var0.getPosition();
         String var5 = parseNextToken(var0, var1);
         if (var5 == null) {
            return null;
         }

         if (!"}".equals(var5) && !";".equals(var5)) {
            var4.append(var5);
         } else {
            var0.setPosition(var3);
            var2 = true;
         }
      }

      return var4.toString();
   }

   private static String parseSelector(ParsableByteArray var0, StringBuilder var1) {
      skipWhitespaceAndComments(var0);
      if (var0.bytesLeft() < 5) {
         return null;
      } else if (!"::cue".equals(var0.readString(5))) {
         return null;
      } else {
         int var2 = var0.getPosition();
         String var3 = parseNextToken(var0, var1);
         if (var3 == null) {
            return null;
         } else if ("{".equals(var3)) {
            var0.setPosition(var2);
            return "";
         } else {
            if ("(".equals(var3)) {
               var3 = readCueTarget(var0);
            } else {
               var3 = null;
            }

            return !")".equals(parseNextToken(var0, var1)) ? null : var3;
         }
      }
   }

   private static void parseStyleDeclaration(ParsableByteArray var0, WebvttCssStyle var1, StringBuilder var2) {
      skipWhitespaceAndComments(var0);
      String var6 = parseIdentifier(var0, var2);
      if (!"".equals(var6)) {
         if (":".equals(parseNextToken(var0, var2))) {
            skipWhitespaceAndComments(var0);
            String var7 = parsePropertyValue(var0, var2);
            if (var7 != null && !"".equals(var7)) {
               int var3 = var0.getPosition();
               String var8 = parseNextToken(var0, var2);
               if (!";".equals(var8)) {
                  if (!"}".equals(var8)) {
                     return;
                  }

                  var0.setPosition(var3);
               }

               if ("color".equals(var6)) {
                  var1.setFontColor(ColorParser.parseCssColor(var7));
               } else if ("background-color".equals(var6)) {
                  var1.setBackgroundColor(ColorParser.parseCssColor(var7));
               } else {
                  boolean var4 = "ruby-position".equals(var6);
                  boolean var5 = true;
                  if (var4) {
                     if ("over".equals(var7)) {
                        var1.setRubyPosition(1);
                     } else if ("under".equals(var7)) {
                        var1.setRubyPosition(2);
                     }
                  } else if ("text-combine-upright".equals(var6)) {
                     var4 = var5;
                     if (!"all".equals(var7)) {
                        if (var7.startsWith("digits")) {
                           var4 = var5;
                        } else {
                           var4 = false;
                        }
                     }

                     var1.setCombineUpright(var4);
                  } else if ("text-decoration".equals(var6)) {
                     if ("underline".equals(var7)) {
                        var1.setUnderline(true);
                     }
                  } else if ("font-family".equals(var6)) {
                     var1.setFontFamily(var7);
                  } else if ("font-weight".equals(var6)) {
                     if ("bold".equals(var7)) {
                        var1.setBold(true);
                     }
                  } else if ("font-style".equals(var6)) {
                     if ("italic".equals(var7)) {
                        var1.setItalic(true);
                     }
                  } else if ("font-size".equals(var6)) {
                     parseFontSize(var7, var1);
                  }
               }
            }
         }
      }
   }

   private static char peekCharAtPosition(ParsableByteArray var0, int var1) {
      return (char)var0.getData()[var1];
   }

   private static String readCueTarget(ParsableByteArray var0) {
      int var2 = var0.getPosition();
      int var3 = var0.limit();

      for (boolean var1 = false; var2 < var3 && !var1; var2++) {
         if ((char)var0.getData()[var2] == ')') {
            var1 = true;
         } else {
            var1 = false;
         }
      }

      return var0.readString(var2 - 1 - var0.getPosition()).trim();
   }

   static void skipStyleBlock(ParsableByteArray var0) {
      while (!TextUtils.isEmpty(var0.readLine())) {
      }
   }

   static void skipWhitespaceAndComments(ParsableByteArray var0) {
      label24:
      while (true) {
         for (boolean var1 = true; var0.bytesLeft() > 0 && var1; var1 = false) {
            if (maybeSkipWhitespace(var0) || maybeSkipComment(var0)) {
               continue label24;
            }
         }

         return;
      }
   }

   public List<WebvttCssStyle> parseBlock(ParsableByteArray var1) {
      this.stringBuilder.setLength(0);
      int var2 = var1.getPosition();
      skipStyleBlock(var1);
      this.styleInput.reset(var1.getData(), var1.getPosition());
      this.styleInput.setPosition(var2);
      ArrayList var4 = new ArrayList();

      while (true) {
         String var6 = parseSelector(this.styleInput, this.stringBuilder);
         if (var6 == null) {
            return var4;
         }

         if (!"{".equals(parseNextToken(this.styleInput, this.stringBuilder))) {
            return var4;
         }

         WebvttCssStyle var5 = new WebvttCssStyle();
         this.applySelectorToStyle(var5, var6);
         String var7 = null;
         boolean var8 = false;

         while (!var8) {
            int var3 = this.styleInput.getPosition();
            var7 = parseNextToken(this.styleInput, this.stringBuilder);
            if (var7 != null && !"}".equals(var7)) {
               var8 = false;
            } else {
               var8 = true;
            }

            if (!var8) {
               this.styleInput.setPosition(var3);
               parseStyleDeclaration(this.styleInput, var5, this.stringBuilder);
            }
         }

         if ("}".equals(var7)) {
            var4.add(var5);
         }
      }
   }
}
