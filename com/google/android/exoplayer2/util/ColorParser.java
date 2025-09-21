package com.google.android.exoplayer2.util;

import android.graphics.Color;
import android.text.TextUtils;
import com.google.common.base.Ascii;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class ColorParser {
   private static final Map<String, Integer> COLOR_MAP;
   private static final String RGB = "rgb";
   private static final String RGBA = "rgba";
   private static final Pattern RGBA_PATTERN_FLOAT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d*\\.?\\d*?)\\)$");
   private static final Pattern RGBA_PATTERN_INT_ALPHA = Pattern.compile("^rgba\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");
   private static final Pattern RGB_PATTERN = Pattern.compile("^rgb\\((\\d{1,3}),(\\d{1,3}),(\\d{1,3})\\)$");

   static {
      HashMap var0 = new HashMap();
      COLOR_MAP = var0;
      var0.put("aliceblue", -984833);
      var0.put("antiquewhite", -332841);
      Integer var1 = -16711681;
      var0.put("aqua", var1);
      var0.put("aquamarine", -8388652);
      var0.put("azure", -983041);
      var0.put("beige", -657956);
      var0.put("bisque", -6972);
      var0.put("black", -16777216);
      var0.put("blanchedalmond", -5171);
      var0.put("blue", -16776961);
      var0.put("blueviolet", -7722014);
      var0.put("brown", -5952982);
      var0.put("burlywood", -2180985);
      var0.put("cadetblue", -10510688);
      var0.put("chartreuse", -8388864);
      var0.put("chocolate", -2987746);
      var0.put("coral", -32944);
      var0.put("cornflowerblue", -10185235);
      var0.put("cornsilk", -1828);
      var0.put("crimson", -2354116);
      var0.put("cyan", var1);
      var0.put("darkblue", -16777077);
      var0.put("darkcyan", -16741493);
      var0.put("darkgoldenrod", -4684277);
      var1 = -5658199;
      var0.put("darkgray", var1);
      var0.put("darkgreen", -16751616);
      var0.put("darkgrey", var1);
      var0.put("darkkhaki", -4343957);
      var0.put("darkmagenta", -7667573);
      var0.put("darkolivegreen", -11179217);
      var0.put("darkorange", -29696);
      var0.put("darkorchid", -6737204);
      var0.put("darkred", -7667712);
      var0.put("darksalmon", -1468806);
      var0.put("darkseagreen", -7357297);
      var0.put("darkslateblue", -12042869);
      var1 = -13676721;
      var0.put("darkslategray", var1);
      var0.put("darkslategrey", var1);
      var0.put("darkturquoise", -16724271);
      var0.put("darkviolet", -7077677);
      var0.put("deeppink", -60269);
      var0.put("deepskyblue", -16728065);
      var1 = -9868951;
      var0.put("dimgray", var1);
      var0.put("dimgrey", var1);
      var0.put("dodgerblue", -14774017);
      var0.put("firebrick", -5103070);
      var0.put("floralwhite", -1296);
      var0.put("forestgreen", -14513374);
      var1 = -65281;
      var0.put("fuchsia", var1);
      var0.put("gainsboro", -2302756);
      var0.put("ghostwhite", -460545);
      var0.put("gold", -10496);
      var0.put("goldenrod", -2448096);
      Integer var2 = -8355712;
      var0.put("gray", var2);
      var0.put("green", -16744448);
      var0.put("greenyellow", -5374161);
      var0.put("grey", var2);
      var0.put("honeydew", -983056);
      var0.put("hotpink", -38476);
      var0.put("indianred", -3318692);
      var0.put("indigo", -11861886);
      var0.put("ivory", -16);
      var0.put("khaki", -989556);
      var0.put("lavender", -1644806);
      var0.put("lavenderblush", -3851);
      var0.put("lawngreen", -8586240);
      var0.put("lemonchiffon", -1331);
      var0.put("lightblue", -5383962);
      var0.put("lightcoral", -1015680);
      var0.put("lightcyan", -2031617);
      var0.put("lightgoldenrodyellow", -329006);
      var2 = -2894893;
      var0.put("lightgray", var2);
      var0.put("lightgreen", -7278960);
      var0.put("lightgrey", var2);
      var0.put("lightpink", -18751);
      var0.put("lightsalmon", -24454);
      var0.put("lightseagreen", -14634326);
      var0.put("lightskyblue", -7876870);
      var2 = -8943463;
      var0.put("lightslategray", var2);
      var0.put("lightslategrey", var2);
      var0.put("lightsteelblue", -5192482);
      var0.put("lightyellow", -32);
      var0.put("lime", -16711936);
      var0.put("limegreen", -13447886);
      var0.put("linen", -331546);
      var0.put("magenta", var1);
      var0.put("maroon", -8388608);
      var0.put("mediumaquamarine", -10039894);
      var0.put("mediumblue", -16777011);
      var0.put("mediumorchid", -4565549);
      var0.put("mediumpurple", -7114533);
      var0.put("mediumseagreen", -12799119);
      var0.put("mediumslateblue", -8689426);
      var0.put("mediumspringgreen", -16713062);
      var0.put("mediumturquoise", -12004916);
      var0.put("mediumvioletred", -3730043);
      var0.put("midnightblue", -15132304);
      var0.put("mintcream", -655366);
      var0.put("mistyrose", -6943);
      var0.put("moccasin", -6987);
      var0.put("navajowhite", -8531);
      var0.put("navy", -16777088);
      var0.put("oldlace", -133658);
      var0.put("olive", -8355840);
      var0.put("olivedrab", -9728477);
      var0.put("orange", -23296);
      var0.put("orangered", -47872);
      var0.put("orchid", -2461482);
      var0.put("palegoldenrod", -1120086);
      var0.put("palegreen", -6751336);
      var0.put("paleturquoise", -5247250);
      var0.put("palevioletred", -2396013);
      var0.put("papayawhip", -4139);
      var0.put("peachpuff", -9543);
      var0.put("peru", -3308225);
      var0.put("pink", -16181);
      var0.put("plum", -2252579);
      var0.put("powderblue", -5185306);
      var0.put("purple", -8388480);
      var0.put("rebeccapurple", -10079335);
      var0.put("red", -65536);
      var0.put("rosybrown", -4419697);
      var0.put("royalblue", -12490271);
      var0.put("saddlebrown", -7650029);
      var0.put("salmon", -360334);
      var0.put("sandybrown", -744352);
      var0.put("seagreen", -13726889);
      var0.put("seashell", -2578);
      var0.put("sienna", -6270419);
      var0.put("silver", -4144960);
      var0.put("skyblue", -7876885);
      var0.put("slateblue", -9807155);
      var1 = -9404272;
      var0.put("slategray", var1);
      var0.put("slategrey", var1);
      var0.put("snow", -1286);
      var0.put("springgreen", -16711809);
      var0.put("steelblue", -12156236);
      var0.put("tan", -2968436);
      var0.put("teal", -16744320);
      var0.put("thistle", -2572328);
      var0.put("tomato", -40121);
      var0.put("transparent", 0);
      var0.put("turquoise", -12525360);
      var0.put("violet", -1146130);
      var0.put("wheat", -663885);
      var0.put("white", -1);
      var0.put("whitesmoke", -657931);
      var0.put("yellow", -256);
      var0.put("yellowgreen", -6632142);
   }

   private ColorParser() {
   }

   private static int parseColorInternal(String var0, boolean var1) {
      Assertions.checkArgument(TextUtils.isEmpty(var0) ^ true);
      String var3 = var0.replace(" ", "");
      if (var3.charAt(0) == '#') {
         int var8 = (int)Long.parseLong(var3.substring(1), 16);
         if (var3.length() == 7) {
            var8 = 0xFF000000 | var8;
         } else {
            if (var3.length() != 9) {
               throw new IllegalArgumentException();
            }

            var8 = (var8 & 0xFF) << 24 | var8 >>> 8;
         }

         return var8;
      } else {
         if (var3.startsWith("rgba")) {
            Pattern var4;
            if (var1) {
               var4 = RGBA_PATTERN_FLOAT_ALPHA;
            } else {
               var4 = RGBA_PATTERN_INT_ALPHA;
            }

            Matcher var5 = var4.matcher(var3);
            if (var5.matches()) {
               int var2;
               if (var1) {
                  var2 = (int)(Float.parseFloat(Assertions.checkNotNull(var5.group(4))) * 255.0F);
               } else {
                  var2 = Integer.parseInt(Assertions.checkNotNull(var5.group(4)), 10);
               }

               return Color.argb(
                  var2,
                  Integer.parseInt(Assertions.checkNotNull(var5.group(1)), 10),
                  Integer.parseInt(Assertions.checkNotNull(var5.group(2)), 10),
                  Integer.parseInt(Assertions.checkNotNull(var5.group(3)), 10)
               );
            }
         } else if (var3.startsWith("rgb")) {
            Matcher var6 = RGB_PATTERN.matcher(var3);
            if (var6.matches()) {
               return Color.rgb(
                  Integer.parseInt(Assertions.checkNotNull(var6.group(1)), 10),
                  Integer.parseInt(Assertions.checkNotNull(var6.group(2)), 10),
                  Integer.parseInt(Assertions.checkNotNull(var6.group(3)), 10)
               );
            }
         } else {
            Integer var7 = COLOR_MAP.get(Ascii.toLowerCase(var3));
            if (var7 != null) {
               return var7;
            }
         }

         throw new IllegalArgumentException();
      }
   }

   public static int parseCssColor(String var0) {
      return parseColorInternal(var0, true);
   }

   public static int parseTtmlColor(String var0) {
      return parseColorInternal(var0, false);
   }
}
