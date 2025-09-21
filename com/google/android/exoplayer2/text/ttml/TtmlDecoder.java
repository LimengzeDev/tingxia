package com.google.android.exoplayer2.text.ttml;

import android.text.Layout.Alignment;
import com.google.android.exoplayer2.text.SimpleSubtitleDecoder;
import com.google.android.exoplayer2.text.Subtitle;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ColorParser;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.base.Ascii;
import java.io.IOException;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public final class TtmlDecoder extends SimpleSubtitleDecoder {
   private static final String ATTR_BEGIN = "begin";
   private static final String ATTR_DURATION = "dur";
   private static final String ATTR_END = "end";
   private static final String ATTR_IMAGE = "backgroundImage";
   private static final String ATTR_REGION = "region";
   private static final String ATTR_STYLE = "style";
   private static final Pattern CELL_RESOLUTION = Pattern.compile("^(\\d+) (\\d+)$");
   private static final Pattern CLOCK_TIME = Pattern.compile("^([0-9][0-9]+):([0-9][0-9]):([0-9][0-9])(?:(\\.[0-9]+)|:([0-9][0-9])(?:\\.([0-9]+))?)?$");
   private static final TtmlDecoder.CellResolution DEFAULT_CELL_RESOLUTION = new TtmlDecoder.CellResolution(32, 15);
   private static final TtmlDecoder.FrameAndTickRate DEFAULT_FRAME_AND_TICK_RATE = new TtmlDecoder.FrameAndTickRate(30.0F, 1, 1);
   private static final int DEFAULT_FRAME_RATE = 30;
   private static final Pattern FONT_SIZE = Pattern.compile("^(([0-9]*.)?[0-9]+)(px|em|%)$");
   private static final Pattern OFFSET_TIME = Pattern.compile("^([0-9]+(?:\\.[0-9]+)?)(h|m|s|ms|f|t)$");
   static final Pattern PERCENTAGE_COORDINATES = Pattern.compile("^(\\d+\\.?\\d*?)% (\\d+\\.?\\d*?)%$");
   private static final Pattern PIXEL_COORDINATES = Pattern.compile("^(\\d+\\.?\\d*?)px (\\d+\\.?\\d*?)px$");
   static final Pattern SIGNED_PERCENTAGE = Pattern.compile("^([-+]?\\d+\\.?\\d*?)%$");
   private static final String TAG = "TtmlDecoder";
   private static final String TTP = "http://www.w3.org/ns/ttml#parameter";
   private final XmlPullParserFactory xmlParserFactory;

   public TtmlDecoder() {
      super("TtmlDecoder");

      try {
         XmlPullParserFactory var1 = XmlPullParserFactory.newInstance();
         this.xmlParserFactory = var1;
         var1.setNamespaceAware(true);
      } catch (XmlPullParserException var2) {
         throw new RuntimeException("Couldn't create XmlPullParserFactory instance", var2);
      }
   }

   private static TtmlStyle createIfNull(TtmlStyle var0) {
      TtmlStyle var1 = var0;
      if (var0 == null) {
         var1 = new TtmlStyle();
      }

      return var1;
   }

   private static boolean isSupportedTag(String var0) {
      boolean var1;
      if (!var0.equals("tt")
         && !var0.equals("head")
         && !var0.equals("body")
         && !var0.equals("div")
         && !var0.equals("p")
         && !var0.equals("span")
         && !var0.equals("br")
         && !var0.equals("style")
         && !var0.equals("styling")
         && !var0.equals("layout")
         && !var0.equals("region")
         && !var0.equals("metadata")
         && !var0.equals("image")
         && !var0.equals("data")
         && !var0.equals("information")) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static Alignment parseAlignment(String var0) {
      var0 = Ascii.toLowerCase(var0);
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1364013995:
            if (var0.equals("center")) {
               var1 = 0;
            }
            break;
         case 100571:
            if (var0.equals("end")) {
               var1 = 1;
            }
            break;
         case 3317767:
            if (var0.equals("left")) {
               var1 = 2;
            }
            break;
         case 108511772:
            if (var0.equals("right")) {
               var1 = 3;
            }
            break;
         case 109757538:
            if (var0.equals("start")) {
               var1 = 4;
            }
      }

      switch (var1) {
         case 0:
            return Alignment.ALIGN_CENTER;
         case 1:
         case 3:
            return Alignment.ALIGN_OPPOSITE;
         case 2:
         case 4:
            return Alignment.ALIGN_NORMAL;
         default:
            return null;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static TtmlDecoder.CellResolution parseCellResolution(XmlPullParser var0, TtmlDecoder.CellResolution var1) throws SubtitleDecoderException {
      String var9 = var0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "cellResolution");
      if (var9 == null) {
         return var1;
      } else {
         Matcher var4 = CELL_RESOLUTION.matcher(var9);
         if (!var4.matches()) {
            String var12 = String.valueOf(var9);
            String var13;
            if (var12.length() != 0) {
               var13 = "Ignoring malformed cell resolution: ".concat(var12);
            } else {
               var13 = new String("Ignoring malformed cell resolution: ");
            }

            Log.w("TtmlDecoder", var13);
            return var1;
         } else {
            label49: {
               int var2;
               int var3;
               try {
                  var3 = Integer.parseInt((String)Assertions.checkNotNull(var4.group(1)));
                  var2 = Integer.parseInt((String)Assertions.checkNotNull(var4.group(2)));
               } catch (NumberFormatException var8) {
                  boolean var10001 = false;
                  break label49;
               }

               if (var3 != 0 && var2 != 0) {
                  try {
                     return new TtmlDecoder.CellResolution(var3, var2);
                  } catch (NumberFormatException var6) {
                     boolean var16 = false;
                  }
               } else {
                  try {
                     StringBuilder var5 = new StringBuilder(47);
                     var5.append("Invalid cell resolution ");
                     var5.append(var3);
                     var5.append(" ");
                     var5.append(var2);
                     SubtitleDecoderException var14 = new SubtitleDecoderException(var5.toString());
                     throw var14;
                  } catch (NumberFormatException var7) {
                     boolean var15 = false;
                  }
               }
            }

            String var10 = String.valueOf(var9);
            String var11;
            if (var10.length() != 0) {
               var11 = "Ignoring malformed cell resolution: ".concat(var10);
            } else {
               var11 = new String("Ignoring malformed cell resolution: ");
            }

            Log.w("TtmlDecoder", var11);
            return var1;
         }
      }
   }

   private static void parseFontSize(String var0, TtmlStyle var1) throws SubtitleDecoderException {
      String[] var3 = Util.split(var0, "\\s+");
      Matcher var9;
      if (var3.length == 1) {
         var9 = FONT_SIZE.matcher(var0);
      } else {
         if (var3.length != 2) {
            int var8 = var3.length;
            StringBuilder var5 = new StringBuilder(52);
            var5.append("Invalid number of entries for fontSize: ");
            var5.append(var8);
            var5.append(".");
            throw new SubtitleDecoderException(var5.toString());
         }

         var9 = FONT_SIZE.matcher(var3[1]);
         Log.w("TtmlDecoder", "Multiple values in fontSize attribute. Picking the second value for vertical font size and ignoring the first.");
      }

      if (var9.matches()) {
         var0 = (String)Assertions.checkNotNull(var9.group(3));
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
               StringBuilder var7 = new StringBuilder(String.valueOf(var0).length() + 30);
               var7.append("Invalid unit for fontSize: '");
               var7.append(var0);
               var7.append("'.");
               throw new SubtitleDecoderException(var7.toString());
         }

         var1.setFontSize(Float.parseFloat((String)Assertions.checkNotNull(var9.group(1))));
      } else {
         StringBuilder var6 = new StringBuilder(String.valueOf(var0).length() + 36);
         var6.append("Invalid expression for fontSize: '");
         var6.append(var0);
         var6.append("'.");
         throw new SubtitleDecoderException(var6.toString());
      }
   }

   private static TtmlDecoder.FrameAndTickRate parseFrameAndTickRates(XmlPullParser var0) throws SubtitleDecoderException {
      String var5 = var0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRate");
      int var2;
      if (var5 != null) {
         var2 = Integer.parseInt(var5);
      } else {
         var2 = 30;
      }

      float var1 = 1.0F;
      var5 = var0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "frameRateMultiplier");
      if (var5 != null) {
         String[] var9 = Util.split(var5, " ");
         if (var9.length != 2) {
            throw new SubtitleDecoderException("frameRateMultiplier doesn't have 2 parts");
         }

         var1 = (float)Integer.parseInt(var9[0]) / (float)Integer.parseInt(var9[1]);
      }

      TtmlDecoder.FrameAndTickRate var6 = DEFAULT_FRAME_AND_TICK_RATE;
      int var3 = var6.subFrameRate;
      var5 = var0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "subFrameRate");
      if (var5 != null) {
         var3 = Integer.parseInt(var5);
      }

      int var4 = var6.tickRate;
      String var7 = var0.getAttributeValue("http://www.w3.org/ns/ttml#parameter", "tickRate");
      if (var7 != null) {
         var4 = Integer.parseInt(var7);
      }

      return new TtmlDecoder.FrameAndTickRate((float)var2 * var1, var3, var4);
   }

   private static Map<String, TtmlStyle> parseHeader(
      XmlPullParser var0,
      Map<String, TtmlStyle> var1,
      TtmlDecoder.CellResolution var2,
      TtmlDecoder.TtsExtent var3,
      Map<String, TtmlRegion> var4,
      Map<String, String> var5
   ) throws IOException, XmlPullParserException {
      do {
         var0.next();
         if (XmlPullParserUtil.isStartTag(var0, "style")) {
            String var9 = XmlPullParserUtil.getAttributeValue(var0, "style");
            TtmlStyle var8 = parseStyleAttributes(var0, new TtmlStyle());
            if (var9 != null) {
               String[] var11 = parseStyleIds(var9);
               int var7 = var11.length;

               for (int var6 = 0; var6 < var7; var6++) {
                  var8.chain((TtmlStyle)var1.get(var11[var6]));
               }
            }

            var9 = var8.getId();
            if (var9 != null) {
               var1.put(var9, var8);
            }
         } else if (XmlPullParserUtil.isStartTag(var0, "region")) {
            TtmlRegion var10 = parseRegionAttributes(var0, var2, var3);
            if (var10 != null) {
               var4.put(var10.id, var10);
            }
         } else if (XmlPullParserUtil.isStartTag(var0, "metadata")) {
            parseMetadata(var0, var5);
         }
      } while (!XmlPullParserUtil.isEndTag(var0, "head"));

      return var1;
   }

   private static void parseMetadata(XmlPullParser var0, Map<String, String> var1) throws IOException, XmlPullParserException {
      do {
         var0.next();
         if (XmlPullParserUtil.isStartTag(var0, "image")) {
            String var2 = XmlPullParserUtil.getAttributeValue(var0, "id");
            if (var2 != null) {
               var1.put(var2, var0.nextText());
            }
         }
      } while (!XmlPullParserUtil.isEndTag(var0, "metadata"));
   }

   private static TtmlNode parseNode(XmlPullParser var0, TtmlNode var1, Map<String, TtmlRegion> var2, TtmlDecoder.FrameAndTickRate var3) throws SubtitleDecoderException {
      int var6 = var0.getAttributeCount();
      TtmlStyle var25 = parseStyleAttributes(var0, null);
      String var19 = null;
      String var23 = "";
      long var7 = -9223372036854775807L;
      long var9 = -9223372036854775807L;
      long var11 = -9223372036854775807L;
      String[] var20 = null;
      int var5 = 0;

      while (var5 < var6) {
         byte var4;
         String var24;
         label84: {
            String var21 = var0.getAttributeName(var5);
            var24 = var0.getAttributeValue(var5);
            var21.hashCode();
            switch (var21.hashCode()) {
               case -934795532:
                  if (var21.equals("region")) {
                     var4 = 0;
                     break label84;
                  }
                  break;
               case 99841:
                  if (var21.equals("dur")) {
                     var4 = 1;
                     break label84;
                  }
                  break;
               case 100571:
                  if (var21.equals("end")) {
                     var4 = 2;
                     break label84;
                  }
                  break;
               case 93616297:
                  if (var21.equals("begin")) {
                     var4 = 3;
                     break label84;
                  }
                  break;
               case 109780401:
                  if (var21.equals("style")) {
                     var4 = 4;
                     break label84;
                  }
                  break;
               case 1292595405:
                  if (var21.equals("backgroundImage")) {
                     var4 = 5;
                     break label84;
                  }
            }

            var4 = -1;
         }

         long var13;
         long var15;
         long var17;
         String[] var22;
         String var30;
         switch (var4) {
            case 0:
               var22 = var20;
               var30 = var19;
               var17 = var7;
               var15 = var9;
               var13 = var11;
               if (var2.containsKey(var24)) {
                  var23 = var24;
                  var13 = var11;
                  var15 = var9;
                  var17 = var7;
                  var30 = var19;
                  var22 = var20;
               }
               break;
            case 1:
               var13 = parseTimeExpression(var24, var3);
               var22 = var20;
               var30 = var19;
               var17 = var7;
               var15 = var9;
               break;
            case 2:
               var15 = parseTimeExpression(var24, var3);
               var22 = var20;
               var30 = var19;
               var17 = var7;
               var13 = var11;
               break;
            case 3:
               var17 = parseTimeExpression(var24, var3);
               var13 = var11;
               var15 = var9;
               var30 = var19;
               var22 = var20;
               break;
            case 4:
               String[] var31 = parseStyleIds(var24);
               var22 = var20;
               var30 = var19;
               var17 = var7;
               var15 = var9;
               var13 = var11;
               if (var31.length > 0) {
                  var22 = var31;
                  var30 = var19;
                  var17 = var7;
                  var15 = var9;
                  var13 = var11;
               }
               break;
            case 5:
               var22 = var20;
               var30 = var19;
               var17 = var7;
               var15 = var9;
               var13 = var11;
               if (var24.startsWith("#")) {
                  var30 = var24.substring(1);
                  var22 = var20;
                  var17 = var7;
                  var15 = var9;
                  var13 = var11;
               }
               break;
            default:
               var22 = var20;
               var30 = var19;
               var17 = var7;
               var15 = var9;
               var13 = var11;
         }

         var5++;
         var20 = var22;
         var19 = var30;
         var7 = var17;
         var9 = var15;
         var11 = var13;
      }

      long var28;
      long var29;
      if (var1 != null) {
         var29 = var7;
         var28 = var9;
         if (var1.startTimeUs != -9223372036854775807L) {
            long var27 = var7;
            if (var7 != -9223372036854775807L) {
               var27 = var7 + var1.startTimeUs;
            }

            var29 = var27;
            var28 = var9;
            if (var9 != -9223372036854775807L) {
               var28 = var9 + var1.startTimeUs;
               var29 = var27;
            }
         }
      } else {
         var28 = var9;
         var29 = var7;
      }

      if (var28 == -9223372036854775807L) {
         if (var11 != -9223372036854775807L) {
            var7 = var29 + var11;
            return TtmlNode.buildNode(var0.getName(), var29, var7, var25, var20, var23, var19, var1);
         }

         if (var1 != null && var1.endTimeUs != -9223372036854775807L) {
            var7 = var1.endTimeUs;
            return TtmlNode.buildNode(var0.getName(), var29, var7, var25, var20, var23, var19, var1);
         }
      }

      return TtmlNode.buildNode(var0.getName(), var29, var28, var25, var20, var23, var19, var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static TtmlRegion parseRegionAttributes(XmlPullParser var0, TtmlDecoder.CellResolution var1, TtmlDecoder.TtsExtent var2) {
      String var10 = XmlPullParserUtil.getAttributeValue(var0, "id");
      if (var10 == null) {
         return null;
      } else {
         String var11 = XmlPullParserUtil.getAttributeValue(var0, "origin");
         if (var11 == null) {
            Log.w("TtmlDecoder", "Ignoring region without an origin");
            return null;
         } else {
            label175: {
               Pattern var13 = PERCENTAGE_COORDINATES;
               Matcher var15 = var13.matcher(var11);
               Pattern var12 = PIXEL_COORDINATES;
               Matcher var14 = var12.matcher(var11);
               float var4;
               float var42;
               if (var15.matches()) {
                  try {
                     var4 = Float.parseFloat((String)Assertions.checkNotNull(var15.group(1))) / 100.0F;
                     var42 = Float.parseFloat((String)Assertions.checkNotNull(var15.group(2)));
                  } catch (NumberFormatException var17) {
                     String var22 = String.valueOf(var11);
                     String var23;
                     if (var22.length() != 0) {
                        var23 = "Ignoring region with malformed origin: ".concat(var22);
                     } else {
                        var23 = new String("Ignoring region with malformed origin: ");
                     }

                     Log.w("TtmlDecoder", var23);
                     return null;
                  }

                  var42 /= 100.0F;
               } else {
                  if (!var14.matches()) {
                     String var38 = String.valueOf(var11);
                     String var39;
                     if (var38.length() != 0) {
                        var39 = "Ignoring region with unsupported origin: ".concat(var38);
                     } else {
                        var39 = new String("Ignoring region with unsupported origin: ");
                     }

                     Log.w("TtmlDecoder", var39);
                     return null;
                  }

                  if (var2 == null) {
                     String var36 = String.valueOf(var11);
                     String var37;
                     if (var36.length() != 0) {
                        var37 = "Ignoring region with missing tts:extent: ".concat(var36);
                     } else {
                        var37 = new String("Ignoring region with missing tts:extent: ");
                     }

                     Log.w("TtmlDecoder", var37);
                     return null;
                  }

                  int var9;
                  try {
                     int var8 = Integer.parseInt((String)Assertions.checkNotNull(var14.group(1)));
                     var9 = Integer.parseInt((String)Assertions.checkNotNull(var14.group(2)));
                     var4 = (float)var8 / (float)var2.width;
                  } catch (NumberFormatException var21) {
                     boolean var10001 = false;
                     break label175;
                  }

                  var42 = (float)var9;

                  int var46;
                  try {
                     var46 = var2.height;
                  } catch (NumberFormatException var20) {
                     boolean var56 = false;
                     break label175;
                  }

                  var42 /= (float)var46;
               }

               String var55 = XmlPullParserUtil.getAttributeValue(var0, "extent");
               if (var55 == null) {
                  Log.w("TtmlDecoder", "Ignoring region without an extent");
                  return null;
               }

               label187: {
                  Matcher var54 = var13.matcher(var55);
                  Matcher var53 = var12.matcher(var55);
                  float var6;
                  float var44;
                  if (var54.matches()) {
                     try {
                        var6 = Float.parseFloat((String)Assertions.checkNotNull(var54.group(1))) / 100.0F;
                        var44 = Float.parseFloat((String)Assertions.checkNotNull(var54.group(2)));
                     } catch (NumberFormatException var16) {
                        String var26 = String.valueOf(var11);
                        String var27;
                        if (var26.length() != 0) {
                           var27 = "Ignoring region with malformed extent: ".concat(var26);
                        } else {
                           var27 = new String("Ignoring region with malformed extent: ");
                        }

                        Log.w("TtmlDecoder", var27);
                        return null;
                     }

                     var44 /= 100.0F;
                  } else {
                     if (!var53.matches()) {
                        String var34 = String.valueOf(var11);
                        String var35;
                        if (var34.length() != 0) {
                           var35 = "Ignoring region with unsupported extent: ".concat(var34);
                        } else {
                           var35 = new String("Ignoring region with unsupported extent: ");
                        }

                        Log.w("TtmlDecoder", var35);
                        return null;
                     }

                     if (var2 == null) {
                        String var32 = String.valueOf(var11);
                        String var33;
                        if (var32.length() != 0) {
                           var33 = "Ignoring region with missing tts:extent: ".concat(var32);
                        } else {
                           var33 = new String("Ignoring region with missing tts:extent: ");
                        }

                        Log.w("TtmlDecoder", var33);
                        return null;
                     }

                     int var51;
                     try {
                        int var47 = Integer.parseInt((String)Assertions.checkNotNull(var53.group(1)));
                        var51 = Integer.parseInt((String)Assertions.checkNotNull(var53.group(2)));
                        var6 = (float)var47 / (float)var2.width;
                     } catch (NumberFormatException var19) {
                        boolean var57 = false;
                        break label187;
                     }

                     var44 = (float)var51;

                     int var48;
                     try {
                        var48 = var2.height;
                     } catch (NumberFormatException var18) {
                        boolean var58 = false;
                        break label187;
                     }

                     var44 /= (float)var48;
                  }

                  byte var49;
                  byte var52;
                  label142: {
                     String var40 = XmlPullParserUtil.getAttributeValue(var0, "displayAlign");
                     var49 = 0;
                     if (var40 != null) {
                        String var41 = Ascii.toLowerCase(var40);
                        var41.hashCode();
                        if (var41.equals("center")) {
                           var42 += var44 / 2.0F;
                           var52 = 1;
                           break label142;
                        }

                        if (var41.equals("after")) {
                           var42 += var44;
                           var52 = 2;
                           break label142;
                        }
                     }

                     var52 = 0;
                  }

                  float var7 = 1.0F / (float)var1.rows;
                  String var30 = XmlPullParserUtil.getAttributeValue(var0, "writingMode");
                  if (var30 != null) {
                     label132: {
                        String var31 = Ascii.toLowerCase(var30);
                        var31.hashCode();
                        switch (var31.hashCode()) {
                           case 3694:
                              if (var31.equals("tb")) {
                                 break label132;
                              }
                              break;
                           case 3553396:
                              if (var31.equals("tblr")) {
                                 var49 = 1;
                                 break label132;
                              }
                              break;
                           case 3553576:
                              if (var31.equals("tbrl")) {
                                 var49 = 2;
                                 break label132;
                              }
                        }

                        var49 = -1;
                     }

                     switch (var49) {
                        case 0:
                        case 1:
                           var49 = (byte)2;
                           return new TtmlRegion(var10, var4, var42, 0, var52, var6, var44, 1, var7, var49);
                        case 2:
                           var49 = (byte)1;
                           return new TtmlRegion(var10, var4, var42, 0, var52, var6, var44, 1, var7, var49);
                     }
                  }

                  var49 = Integer.MIN_VALUE;
                  return new TtmlRegion(var10, var4, var42, 0, var52, var6, var44, 1, var7, var49);
               }

               String var28 = String.valueOf(var11);
               String var29;
               if (var28.length() != 0) {
                  var29 = "Ignoring region with malformed extent: ".concat(var28);
               } else {
                  var29 = new String("Ignoring region with malformed extent: ");
               }

               Log.w("TtmlDecoder", var29);
               return null;
            }

            String var24 = String.valueOf(var11);
            String var25;
            if (var24.length() != 0) {
               var25 = "Ignoring region with malformed origin: ".concat(var24);
            } else {
               var25 = new String("Ignoring region with malformed origin: ");
            }

            Log.w("TtmlDecoder", var25);
            return null;
         }
      }
   }

   private static float parseShear(String var0) {
      Matcher var2 = SIGNED_PERCENTAGE.matcher(var0);
      if (!var2.matches()) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Invalid value for shear: ".concat(var0);
         } else {
            var0 = new String("Invalid value for shear: ");
         }

         Log.w("TtmlDecoder", var0);
         return Float.MAX_VALUE;
      } else {
         try {
            return Math.min(100.0F, Math.max(-100.0F, Float.parseFloat((String)Assertions.checkNotNull(var2.group(1)))));
         } catch (NumberFormatException var3) {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Failed to parse shear: ".concat(var0);
            } else {
               var0 = new String("Failed to parse shear: ");
            }

            Log.w("TtmlDecoder", var0, var3);
            return Float.MAX_VALUE;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static TtmlStyle parseStyleAttributes(XmlPullParser var0, TtmlStyle var1) {
      int var6 = var0.getAttributeCount();
      int var3 = 0;
      TtmlStyle var7 = var1;

      while (var3 < var6) {
         byte var4;
         byte var5;
         String var8;
         int var23;
         label185: {
            var8 = var0.getAttributeValue(var3);
            String var13 = var0.getAttributeName(var3);
            var13.hashCode();
            var23 = var13.hashCode();
            var4 = 5;
            var5 = -1;
            switch (var23) {
               case -1550943582:
                  if (var13.equals("fontStyle")) {
                     var23 = 0;
                     break label185;
                  }
                  break;
               case -1224696685:
                  if (var13.equals("fontFamily")) {
                     var23 = 1;
                     break label185;
                  }
                  break;
               case -1065511464:
                  if (var13.equals("textAlign")) {
                     var23 = 2;
                     break label185;
                  }
                  break;
               case -879295043:
                  if (var13.equals("textDecoration")) {
                     var23 = 3;
                     break label185;
                  }
                  break;
               case -734428249:
                  if (var13.equals("fontWeight")) {
                     var23 = 4;
                     break label185;
                  }
                  break;
               case 3355:
                  if (var13.equals("id")) {
                     var23 = 5;
                     break label185;
                  }
                  break;
               case 3511770:
                  if (var13.equals("ruby")) {
                     var23 = 6;
                     break label185;
                  }
                  break;
               case 94842723:
                  if (var13.equals("color")) {
                     var23 = 7;
                     break label185;
                  }
                  break;
               case 109403361:
                  if (var13.equals("shear")) {
                     var23 = 8;
                     break label185;
                  }
                  break;
               case 110138194:
                  if (var13.equals("textCombine")) {
                     var23 = 9;
                     break label185;
                  }
                  break;
               case 365601008:
                  if (var13.equals("fontSize")) {
                     var23 = 10;
                     break label185;
                  }
                  break;
               case 921125321:
                  if (var13.equals("textEmphasis")) {
                     var23 = 11;
                     break label185;
                  }
                  break;
               case 1115953443:
                  if (var13.equals("rubyPosition")) {
                     var23 = 12;
                     break label185;
                  }
                  break;
               case 1287124693:
                  if (var13.equals("backgroundColor")) {
                     var23 = 13;
                     break label185;
                  }
                  break;
               case 1754920356:
                  if (var13.equals("multiRowAlign")) {
                     var23 = 14;
                     break label185;
                  }
            }

            var23 = -1;
         }

         label212:
         switch (var23) {
            case 0:
               var1 = createIfNull(var7).setItalic("italic".equalsIgnoreCase(var8));
               break;
            case 1:
               var1 = createIfNull(var7).setFontFamily(var8);
               break;
            case 2:
               var1 = createIfNull(var7).setTextAlign(parseAlignment(var8));
               break;
            case 3:
               String var22 = Ascii.toLowerCase(var8);
               var22.hashCode();
               byte var25;
               switch (var22.hashCode()) {
                  case -1461280213:
                     if (!var22.equals("nounderline")) {
                        var25 = var5;
                     } else {
                        var25 = 0;
                     }
                     break;
                  case -1026963764:
                     if (!var22.equals("underline")) {
                        var25 = var5;
                     } else {
                        var25 = 1;
                     }
                     break;
                  case 913457136:
                     if (!var22.equals("nolinethrough")) {
                        var25 = var5;
                     } else {
                        var25 = 2;
                     }
                     break;
                  case 1679736913:
                     if (!var22.equals("linethrough")) {
                        var25 = var5;
                     } else {
                        var25 = 3;
                     }
                     break;
                  default:
                     var25 = var5;
               }

               switch (var25) {
                  case 0:
                     var1 = createIfNull(var7).setUnderline(false);
                     break label212;
                  case 1:
                     var1 = createIfNull(var7).setUnderline(true);
                     break label212;
                  case 2:
                     var1 = createIfNull(var7).setLinethrough(false);
                     break label212;
                  case 3:
                     var1 = createIfNull(var7).setLinethrough(true);
                     break label212;
                  default:
                     var1 = var7;
                     break label212;
               }
            case 4:
               var1 = createIfNull(var7).setBold("bold".equalsIgnoreCase(var8));
               break;
            case 5:
               var1 = var7;
               if ("style".equals(var0.getName())) {
                  var1 = createIfNull(var7).setId(var8);
               }
               break;
            case 6:
               label224: {
                  String var21 = Ascii.toLowerCase(var8);
                  var21.hashCode();
                  switch (var21.hashCode()) {
                     case -618561360:
                        if (var21.equals("baseContainer")) {
                           var24 = 0;
                           break label224;
                        }
                        break;
                     case -410956671:
                        if (var21.equals("container")) {
                           var24 = 1;
                           break label224;
                        }
                        break;
                     case -250518009:
                        if (var21.equals("delimiter")) {
                           var24 = 2;
                           break label224;
                        }
                        break;
                     case -136074796:
                        if (var21.equals("textContainer")) {
                           var24 = 3;
                           break label224;
                        }
                        break;
                     case 3016401:
                        if (var21.equals("base")) {
                           var24 = 4;
                           break label224;
                        }
                        break;
                     case 3556653:
                        var24 = var4;
                        if (var21.equals("text")) {
                           break label224;
                        }
                  }

                  var24 = -1;
               }

               switch (var24) {
                  case 0:
                  case 4:
                     var1 = createIfNull(var7).setRubyType(2);
                     break label212;
                  case 1:
                     var1 = createIfNull(var7).setRubyType(1);
                     break label212;
                  case 2:
                     var1 = createIfNull(var7).setRubyType(4);
                     break label212;
                  case 3:
                  case 5:
                     var1 = createIfNull(var7).setRubyType(3);
                     break label212;
                  default:
                     var1 = var7;
                     break label212;
               }
            case 7:
               var7 = createIfNull(var7);

               try {
                  var7.setFontColor(ColorParser.parseTtmlColor(var8));
               } catch (IllegalArgumentException var10) {
                  String var19 = String.valueOf(var8);
                  String var20;
                  if (var19.length() != 0) {
                     var20 = "Failed parsing color value: ".concat(var19);
                  } else {
                     var20 = new String("Failed parsing color value: ");
                  }

                  Log.w("TtmlDecoder", var20);
                  var1 = var7;
                  break;
               }

               var1 = var7;
               break;
            case 8:
               var1 = createIfNull(var7).setShearPercentage(parseShear(var8));
               break;
            case 9:
               String var18 = Ascii.toLowerCase(var8);
               var18.hashCode();
               if (!var18.equals("all")) {
                  if (!var18.equals("none")) {
                     var1 = var7;
                  } else {
                     var1 = createIfNull(var7).setTextCombine(false);
                  }
               } else {
                  var1 = createIfNull(var7).setTextCombine(true);
               }
               break;
            case 10:
               var1 = var7;

               label234: {
                  label235: {
                     try {
                        var7 = createIfNull(var7);
                     } catch (SubtitleDecoderException var12) {
                        boolean var10001 = false;
                        break label235;
                     }

                     var1 = var7;

                     try {
                        parseFontSize(var8, var7);
                        break label234;
                     } catch (SubtitleDecoderException var11) {
                        boolean var31 = false;
                     }
                  }

                  String var28 = String.valueOf(var8);
                  String var29;
                  if (var28.length() != 0) {
                     var29 = "Failed parsing fontSize value: ".concat(var28);
                  } else {
                     var29 = new String("Failed parsing fontSize value: ");
                  }

                  Log.w("TtmlDecoder", var29);
                  break;
               }

               var1 = var7;
               break;
            case 11:
               var1 = createIfNull(var7).setTextEmphasis(TextEmphasis.parse(var8));
               break;
            case 12:
               String var17 = Ascii.toLowerCase(var8);
               var17.hashCode();
               if (!var17.equals("before")) {
                  if (!var17.equals("after")) {
                     var1 = var7;
                  } else {
                     var1 = createIfNull(var7).setRubyPosition(2);
                  }
               } else {
                  var1 = createIfNull(var7).setRubyPosition(1);
               }
               break;
            case 13:
               var7 = createIfNull(var7);

               try {
                  var7.setBackgroundColor(ColorParser.parseTtmlColor(var8));
               } catch (IllegalArgumentException var9) {
                  String var15 = String.valueOf(var8);
                  String var16;
                  if (var15.length() != 0) {
                     var16 = "Failed parsing background value: ".concat(var15);
                  } else {
                     var16 = new String("Failed parsing background value: ");
                  }

                  Log.w("TtmlDecoder", var16);
                  var1 = var7;
                  break;
               }

               var1 = var7;
               break;
            case 14:
               var1 = createIfNull(var7).setMultiRowAlign(parseAlignment(var8));
               break;
            default:
               var1 = var7;
         }

         var3++;
         var7 = var1;
      }

      return var7;
   }

   private static String[] parseStyleIds(String var0) {
      var0 = var0.trim();
      String[] var2;
      if (var0.isEmpty()) {
         var2 = new String[0];
      } else {
         var2 = Util.split(var0, "\\s+");
      }

      return var2;
   }

   private static long parseTimeExpression(String var0, TtmlDecoder.FrameAndTickRate var1) throws SubtitleDecoderException {
      Matcher var16 = CLOCK_TIME.matcher(var0);
      boolean var15 = var16.matches();
      byte var14 = 4;
      if (var15) {
         double var10 = (double)(Long.parseLong((String)Assertions.checkNotNull(var16.group(1))) * 3600L);
         double var12 = (double)(Long.parseLong((String)Assertions.checkNotNull(var16.group(2))) * 60L);
         double var8 = (double)Long.parseLong((String)Assertions.checkNotNull(var16.group(3)));
         var0 = var16.group(4);
         double var6 = 0.0;
         double var25;
         if (var0 != null) {
            var25 = Double.parseDouble(var0);
         } else {
            var25 = 0.0;
         }

         var0 = var16.group(5);
         double var26;
         if (var0 != null) {
            var26 = (double)((float)Long.parseLong(var0) / var1.effectiveFrameRate);
         } else {
            var26 = 0.0;
         }

         var0 = var16.group(6);
         if (var0 != null) {
            var6 = (double)Long.parseLong(var0) / (double)var1.subFrameRate / (double)var1.effectiveFrameRate;
         }

         return (long)((var10 + var12 + var8 + var25 + var26 + var6) * 1000000.0);
      } else {
         var16 = OFFSET_TIME.matcher(var0);
         if (!var16.matches()) {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Malformed time expression: ".concat(var0);
            } else {
               var0 = new String("Malformed time expression: ");
            }

            throw new SubtitleDecoderException(var0);
         } else {
            double var4;
            label71: {
               var4 = Double.parseDouble((String)Assertions.checkNotNull(var16.group(1)));
               var0 = (String)Assertions.checkNotNull(var16.group(2));
               var0.hashCode();
               switch (var0.hashCode()) {
                  case 102:
                     if (var0.equals("f")) {
                        var14 = 0;
                        break label71;
                     }
                     break;
                  case 104:
                     if (var0.equals("h")) {
                        var14 = 1;
                        break label71;
                     }
                     break;
                  case 109:
                     if (var0.equals("m")) {
                        var14 = 2;
                        break label71;
                     }
                     break;
                  case 116:
                     if (var0.equals("t")) {
                        var14 = 3;
                        break label71;
                     }
                     break;
                  case 3494:
                     if (var0.equals("ms")) {
                        break label71;
                     }
               }

               var14 = -1;
            }

            double var23;
            label87: {
               switch (var14) {
                  case 0:
                     var23 = (double)var1.effectiveFrameRate;
                     break label87;
                  case 1:
                     var23 = 3600.0;
                     break;
                  case 2:
                     var23 = 60.0;
                     break;
                  case 3:
                     var23 = (double)var1.tickRate;
                     break label87;
                  case 4:
                     var23 = 1000.0;
                     break label87;
                  default:
                     return (long)(var4 * 1000000.0);
               }

               var23 = var4 * var23;
               return (long)(var23 * 1000000.0);
            }

            var23 = var4 / var23;
            return (long)(var23 * 1000000.0);
         }
      }
   }

   private static TtmlDecoder.TtsExtent parseTtsExtent(XmlPullParser var0) {
      String var3 = XmlPullParserUtil.getAttributeValue(var0, "extent");
      if (var3 == null) {
         return null;
      } else {
         Matcher var1 = PIXEL_COORDINATES.matcher(var3);
         if (!var1.matches()) {
            String var6 = String.valueOf(var3);
            String var7;
            if (var6.length() != 0) {
               var7 = "Ignoring non-pixel tts extent: ".concat(var6);
            } else {
               var7 = new String("Ignoring non-pixel tts extent: ");
            }

            Log.w("TtmlDecoder", var7);
            return null;
         } else {
            try {
               return new TtmlDecoder.TtsExtent(
                  Integer.parseInt((String)Assertions.checkNotNull(var1.group(1))), Integer.parseInt((String)Assertions.checkNotNull(var1.group(2)))
               );
            } catch (NumberFormatException var2) {
               String var4 = String.valueOf(var3);
               String var5;
               if (var4.length() != 0) {
                  var5 = "Ignoring malformed tts extent: ".concat(var4);
               } else {
                  var5 = new String("Ignoring malformed tts extent: ");
               }

               Log.w("TtmlDecoder", var5);
               return null;
            }
         }
      }
   }

   @Override
   protected Subtitle decode(byte[] param1, int param2, boolean param3) throws SubtitleDecoderException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield com/google/android/exoplayer2/text/ttml/TtmlDecoder.xmlParserFactory Lorg/xmlpull/v1/XmlPullParserFactory;
      // 004: invokevirtual org/xmlpull/v1/XmlPullParserFactory.newPullParser ()Lorg/xmlpull/v1/XmlPullParser;
      // 007: astore 14
      // 009: new java/util/HashMap
      // 00c: astore 13
      // 00e: aload 13
      // 010: invokespecial java/util/HashMap.<init> ()V
      // 013: new java/util/HashMap
      // 016: astore 16
      // 018: aload 16
      // 01a: invokespecial java/util/HashMap.<init> ()V
      // 01d: new java/util/HashMap
      // 020: astore 15
      // 022: aload 15
      // 024: invokespecial java/util/HashMap.<init> ()V
      // 027: new com/google/android/exoplayer2/text/ttml/TtmlRegion
      // 02a: astore 6
      // 02c: aload 6
      // 02e: ldc_w ""
      // 031: invokespecial com/google/android/exoplayer2/text/ttml/TtmlRegion.<init> (Ljava/lang/String;)V
      // 034: aload 16
      // 036: ldc_w ""
      // 039: aload 6
      // 03b: invokeinterface java/util/Map.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object; 3
      // 040: pop
      // 041: new java/io/ByteArrayInputStream
      // 044: astore 6
      // 046: aload 6
      // 048: aload 1
      // 049: bipush 0
      // 04a: iload 2
      // 04b: invokespecial java/io/ByteArrayInputStream.<init> ([BII)V
      // 04e: aconst_null
      // 04f: astore 8
      // 051: aload 14
      // 053: aload 6
      // 055: aconst_null
      // 056: invokeinterface org/xmlpull/v1/XmlPullParser.setInput (Ljava/io/InputStream;Ljava/lang/String;)V 3
      // 05b: new java/util/ArrayDeque
      // 05e: astore 17
      // 060: aload 17
      // 062: invokespecial java/util/ArrayDeque.<init> ()V
      // 065: aload 14
      // 067: invokeinterface org/xmlpull/v1/XmlPullParser.getEventType ()I 1
      // 06c: istore 5
      // 06e: getstatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.DEFAULT_FRAME_AND_TICK_RATE Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$FrameAndTickRate;
      // 071: astore 1
      // 072: getstatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.DEFAULT_CELL_RESOLUTION Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$CellResolution;
      // 075: astore 7
      // 077: aconst_null
      // 078: astore 6
      // 07a: bipush 0
      // 07b: istore 4
      // 07d: iload 5
      // 07f: bipush 1
      // 080: if_icmpeq 278
      // 083: aload 17
      // 085: invokevirtual java/util/ArrayDeque.peek ()Ljava/lang/Object;
      // 088: checkcast com/google/android/exoplayer2/text/ttml/TtmlNode
      // 08b: astore 9
      // 08d: iload 4
      // 08f: ifne 209
      // 092: aload 14
      // 094: invokeinterface org/xmlpull/v1/XmlPullParser.getName ()Ljava/lang/String; 1
      // 099: astore 10
      // 09b: iload 5
      // 09d: bipush 2
      // 09e: if_icmpne 179
      // 0a1: ldc "tt"
      // 0a3: aload 10
      // 0a5: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0a8: ifeq 0c2
      // 0ab: aload 14
      // 0ad: invokestatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.parseFrameAndTickRates (Lorg/xmlpull/v1/XmlPullParser;)Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$FrameAndTickRate;
      // 0b0: astore 1
      // 0b1: aload 14
      // 0b3: getstatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.DEFAULT_CELL_RESOLUTION Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$CellResolution;
      // 0b6: invokestatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.parseCellResolution (Lorg/xmlpull/v1/XmlPullParser;Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$CellResolution;)Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$CellResolution;
      // 0b9: astore 7
      // 0bb: aload 14
      // 0bd: invokestatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.parseTtsExtent (Lorg/xmlpull/v1/XmlPullParser;)Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$TtsExtent;
      // 0c0: astore 8
      // 0c2: aload 10
      // 0c4: invokestatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.isSupportedTag (Ljava/lang/String;)Z
      // 0c7: istore 3
      // 0c8: iload 3
      // 0c9: ifne 10b
      // 0cc: aload 14
      // 0ce: invokeinterface org/xmlpull/v1/XmlPullParser.getName ()Ljava/lang/String; 1
      // 0d3: invokestatic java/lang/String.valueOf (Ljava/lang/Object;)Ljava/lang/String;
      // 0d6: astore 9
      // 0d8: aload 9
      // 0da: invokevirtual java/lang/String.length ()I
      // 0dd: ifeq 0ed
      // 0e0: ldc_w "Ignoring unsupported tag: "
      // 0e3: aload 9
      // 0e5: invokevirtual java/lang/String.concat (Ljava/lang/String;)Ljava/lang/String;
      // 0e8: astore 9
      // 0ea: goto 0f9
      // 0ed: new java/lang/String
      // 0f0: dup
      // 0f1: ldc_w "Ignoring unsupported tag: "
      // 0f4: invokespecial java/lang/String.<init> (Ljava/lang/String;)V
      // 0f7: astore 9
      // 0f9: ldc "TtmlDecoder"
      // 0fb: aload 9
      // 0fd: invokestatic com/google/android/exoplayer2/util/Log.i (Ljava/lang/String;Ljava/lang/String;)V
      // 100: iload 4
      // 102: bipush 1
      // 103: iadd
      // 104: istore 2
      // 105: aload 1
      // 106: astore 9
      // 108: goto 153
      // 10b: ldc "head"
      // 10d: aload 10
      // 10f: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 112: ifeq 12b
      // 115: aload 14
      // 117: aload 13
      // 119: aload 7
      // 11b: aload 8
      // 11d: aload 16
      // 11f: aload 15
      // 121: invokestatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.parseHeader (Lorg/xmlpull/v1/XmlPullParser;Ljava/util/Map;Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$CellResolution;Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$TtsExtent;Ljava/util/Map;Ljava/util/Map;)Ljava/util/Map;
      // 124: pop
      // 125: iload 4
      // 127: istore 2
      // 128: goto 150
      // 12b: aload 14
      // 12d: aload 9
      // 12f: aload 16
      // 131: aload 1
      // 132: invokestatic com/google/android/exoplayer2/text/ttml/TtmlDecoder.parseNode (Lorg/xmlpull/v1/XmlPullParser;Lcom/google/android/exoplayer2/text/ttml/TtmlNode;Ljava/util/Map;Lcom/google/android/exoplayer2/text/ttml/TtmlDecoder$FrameAndTickRate;)Lcom/google/android/exoplayer2/text/ttml/TtmlNode;
      // 135: astore 10
      // 137: aload 17
      // 139: aload 10
      // 13b: invokevirtual java/util/ArrayDeque.push (Ljava/lang/Object;)V
      // 13e: iload 4
      // 140: istore 2
      // 141: aload 9
      // 143: ifnull 150
      // 146: aload 9
      // 148: aload 10
      // 14a: invokevirtual com/google/android/exoplayer2/text/ttml/TtmlNode.addChild (Lcom/google/android/exoplayer2/text/ttml/TtmlNode;)V
      // 14d: iload 4
      // 14f: istore 2
      // 150: aload 1
      // 151: astore 9
      // 153: aload 8
      // 155: astore 9
      // 157: aload 1
      // 158: astore 10
      // 15a: aload 7
      // 15c: astore 11
      // 15e: aload 6
      // 160: astore 12
      // 162: goto 252
      // 165: astore 9
      // 167: ldc "TtmlDecoder"
      // 169: ldc_w "Suppressing parser error"
      // 16c: aload 9
      // 16e: invokestatic com/google/android/exoplayer2/util/Log.w (Ljava/lang/String;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 171: iload 4
      // 173: bipush 1
      // 174: iadd
      // 175: istore 2
      // 176: goto 150
      // 179: iload 5
      // 17b: bipush 4
      // 17c: if_icmpne 1a9
      // 17f: aload 9
      // 181: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 184: checkcast com/google/android/exoplayer2/text/ttml/TtmlNode
      // 187: aload 14
      // 189: invokeinterface org/xmlpull/v1/XmlPullParser.getText ()Ljava/lang/String; 1
      // 18e: invokestatic com/google/android/exoplayer2/text/ttml/TtmlNode.buildTextNode (Ljava/lang/String;)Lcom/google/android/exoplayer2/text/ttml/TtmlNode;
      // 191: invokevirtual com/google/android/exoplayer2/text/ttml/TtmlNode.addChild (Lcom/google/android/exoplayer2/text/ttml/TtmlNode;)V
      // 194: aload 8
      // 196: astore 9
      // 198: aload 1
      // 199: astore 10
      // 19b: aload 7
      // 19d: astore 11
      // 19f: iload 4
      // 1a1: istore 2
      // 1a2: aload 6
      // 1a4: astore 12
      // 1a6: goto 252
      // 1a9: aload 8
      // 1ab: astore 9
      // 1ad: aload 1
      // 1ae: astore 10
      // 1b0: aload 7
      // 1b2: astore 11
      // 1b4: iload 4
      // 1b6: istore 2
      // 1b7: aload 6
      // 1b9: astore 12
      // 1bb: iload 5
      // 1bd: bipush 3
      // 1be: if_icmpne 252
      // 1c1: aload 14
      // 1c3: invokeinterface org/xmlpull/v1/XmlPullParser.getName ()Ljava/lang/String; 1
      // 1c8: ldc "tt"
      // 1ca: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 1cd: ifeq 1ee
      // 1d0: new com/google/android/exoplayer2/text/ttml/TtmlSubtitle
      // 1d3: astore 6
      // 1d5: aload 6
      // 1d7: aload 17
      // 1d9: invokevirtual java/util/ArrayDeque.peek ()Ljava/lang/Object;
      // 1dc: checkcast com/google/android/exoplayer2/text/ttml/TtmlNode
      // 1df: invokestatic com/google/android/exoplayer2/util/Assertions.checkNotNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 1e2: checkcast com/google/android/exoplayer2/text/ttml/TtmlNode
      // 1e5: aload 13
      // 1e7: aload 16
      // 1e9: aload 15
      // 1eb: invokespecial com/google/android/exoplayer2/text/ttml/TtmlSubtitle.<init> (Lcom/google/android/exoplayer2/text/ttml/TtmlNode;Ljava/util/Map;Ljava/util/Map;Ljava/util/Map;)V
      // 1ee: aload 17
      // 1f0: invokevirtual java/util/ArrayDeque.pop ()Ljava/lang/Object;
      // 1f3: pop
      // 1f4: aload 8
      // 1f6: astore 9
      // 1f8: aload 1
      // 1f9: astore 10
      // 1fb: aload 7
      // 1fd: astore 11
      // 1ff: iload 4
      // 201: istore 2
      // 202: aload 6
      // 204: astore 12
      // 206: goto 252
      // 209: iload 5
      // 20b: bipush 2
      // 20c: if_icmpne 226
      // 20f: iload 4
      // 211: bipush 1
      // 212: iadd
      // 213: istore 2
      // 214: aload 8
      // 216: astore 9
      // 218: aload 1
      // 219: astore 10
      // 21b: aload 7
      // 21d: astore 11
      // 21f: aload 6
      // 221: astore 12
      // 223: goto 252
      // 226: aload 8
      // 228: astore 9
      // 22a: aload 1
      // 22b: astore 10
      // 22d: aload 7
      // 22f: astore 11
      // 231: iload 4
      // 233: istore 2
      // 234: aload 6
      // 236: astore 12
      // 238: iload 5
      // 23a: bipush 3
      // 23b: if_icmpne 252
      // 23e: iload 4
      // 240: bipush 1
      // 241: isub
      // 242: istore 2
      // 243: aload 6
      // 245: astore 12
      // 247: aload 7
      // 249: astore 11
      // 24b: aload 1
      // 24c: astore 10
      // 24e: aload 8
      // 250: astore 9
      // 252: aload 14
      // 254: invokeinterface org/xmlpull/v1/XmlPullParser.next ()I 1
      // 259: pop
      // 25a: aload 14
      // 25c: invokeinterface org/xmlpull/v1/XmlPullParser.getEventType ()I 1
      // 261: istore 5
      // 263: aload 9
      // 265: astore 8
      // 267: aload 10
      // 269: astore 1
      // 26a: aload 11
      // 26c: astore 7
      // 26e: iload 2
      // 26f: istore 4
      // 271: aload 12
      // 273: astore 6
      // 275: goto 07d
      // 278: aload 6
      // 27a: ifnull 280
      // 27d: aload 6
      // 27f: areturn
      // 280: new com/google/android/exoplayer2/text/SubtitleDecoderException
      // 283: astore 1
      // 284: aload 1
      // 285: ldc_w "No TTML subtitles found"
      // 288: invokespecial com/google/android/exoplayer2/text/SubtitleDecoderException.<init> (Ljava/lang/String;)V
      // 28b: aload 1
      // 28c: athrow
      // 28d: astore 1
      // 28e: new java/lang/IllegalStateException
      // 291: dup
      // 292: ldc_w "Unexpected error when reading input."
      // 295: aload 1
      // 296: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 299: athrow
      // 29a: astore 1
      // 29b: new com/google/android/exoplayer2/text/SubtitleDecoderException
      // 29e: dup
      // 29f: ldc_w "Unable to decode source"
      // 2a2: aload 1
      // 2a3: invokespecial com/google/android/exoplayer2/text/SubtitleDecoderException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 2a6: athrow
   }

   private static final class CellResolution {
      final int columns;
      final int rows;

      CellResolution(int var1, int var2) {
         this.columns = var1;
         this.rows = var2;
      }
   }

   private static final class FrameAndTickRate {
      final float effectiveFrameRate;
      final int subFrameRate;
      final int tickRate;

      FrameAndTickRate(float var1, int var2, int var3) {
         this.effectiveFrameRate = var1;
         this.subFrameRate = var2;
         this.tickRate = var3;
      }
   }

   private static final class TtsExtent {
      final int height;
      final int width;

      TtsExtent(int var1, int var2) {
         this.width = var1;
         this.height = var2;
      }
   }
}
