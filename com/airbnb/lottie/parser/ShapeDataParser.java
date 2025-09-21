package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.model.CubicCurveData;
import com.airbnb.lottie.model.content.ShapeData;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class ShapeDataParser implements ValueParser<ShapeData> {
   public static final ShapeDataParser INSTANCE = new ShapeDataParser();
   private static final JsonReader.Options NAMES = JsonReader.Options.of("c", "v", "i", "o");

   private ShapeDataParser() {
   }

   public ShapeData parse(JsonReader var1, float var2) throws IOException {
      if (var1.peek() == JsonReader.Token.BEGIN_ARRAY) {
         var1.beginArray();
      }

      var1.beginObject();
      List var9 = null;
      List var7 = null;
      List var8 = null;
      boolean var6 = false;

      while (var1.hasNext()) {
         int var3 = var1.selectName(NAMES);
         if (var3 != 0) {
            if (var3 != 1) {
               if (var3 != 2) {
                  if (var3 != 3) {
                     var1.skipName();
                     var1.skipValue();
                  } else {
                     var8 = JsonUtils.jsonToPoints(var1, var2);
                  }
               } else {
                  var7 = JsonUtils.jsonToPoints(var1, var2);
               }
            } else {
               var9 = JsonUtils.jsonToPoints(var1, var2);
            }
         } else {
            var6 = var1.nextBoolean();
         }
      }

      var1.endObject();
      if (var1.peek() == JsonReader.Token.END_ARRAY) {
         var1.endArray();
      }

      if (var9 == null || var7 == null || var8 == null) {
         throw new IllegalArgumentException("Shape data was missing information.");
      } else if (var9.isEmpty()) {
         return new ShapeData(new PointF(), false, Collections.emptyList());
      } else {
         int var4 = var9.size();
         PointF var15 = (PointF)var9.get(0);
         ArrayList var10 = new ArrayList(var4);

         for (int var16 = 1; var16 < var4; var16++) {
            PointF var11 = (PointF)var9.get(var16);
            int var5 = var16 - 1;
            PointF var14 = (PointF)var9.get(var5);
            PointF var13 = (PointF)var8.get(var5);
            PointF var12 = (PointF)var7.get(var16);
            var10.add(new CubicCurveData(MiscUtils.addPoints(var14, var13), MiscUtils.addPoints(var11, var12), var11));
         }

         if (var6) {
            PointF var21 = (PointF)var9.get(0);
            int var17 = var4 - 1;
            PointF var20 = (PointF)var9.get(var17);
            PointF var19 = (PointF)var8.get(var17);
            PointF var18 = (PointF)var7.get(0);
            var10.add(new CubicCurveData(MiscUtils.addPoints(var20, var19), MiscUtils.addPoints(var21, var18), var21));
         }

         return new ShapeData(var15, var6, var10);
      }
   }
}
