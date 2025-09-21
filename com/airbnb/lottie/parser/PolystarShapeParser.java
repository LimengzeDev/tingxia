package com.airbnb.lottie.parser;

import android.graphics.PointF;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableValue;
import com.airbnb.lottie.model.content.PolystarShape;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

class PolystarShapeParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "sy", "pt", "p", "r", "or", "os", "ir", "is", "hd", "d");

   private PolystarShapeParser() {
   }

   static PolystarShape parse(JsonReader var0, LottieComposition var1, int var2) throws IOException {
      boolean var3;
      if (var2 == 3) {
         var3 = true;
      } else {
         var3 = false;
      }

      String var13 = null;
      PolystarShape.Type var12 = null;
      Object var5 = var12;
      Object var6 = var12;
      Object var7 = var12;
      Object var8 = var12;
      Object var9 = var12;
      Object var10 = var12;
      Object var11 = var12;
      boolean var4 = false;

      while (var0.hasNext()) {
         switch (var0.selectName(NAMES)) {
            case 0:
               var13 = var0.nextString();
               break;
            case 1:
               var12 = PolystarShape.Type.forValue(var0.nextInt());
               break;
            case 2:
               var5 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 3:
               var6 = AnimatablePathValueParser.parseSplitPath(var0, var1);
               break;
            case 4:
               var7 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 5:
               var9 = AnimatableValueParser.parseFloat(var0, var1);
               break;
            case 6:
               var11 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 7:
               var8 = AnimatableValueParser.parseFloat(var0, var1);
               break;
            case 8:
               var10 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 9:
               var4 = var0.nextBoolean();
               break;
            case 10:
               if (var0.nextInt() == 3) {
                  var3 = true;
               } else {
                  var3 = false;
               }
               break;
            default:
               var0.skipName();
               var0.skipValue();
         }
      }

      return new PolystarShape(
         var13,
         var12,
         (AnimatableFloatValue)var5,
         (AnimatableValue<PointF, PointF>)var6,
         (AnimatableFloatValue)var7,
         (AnimatableFloatValue)var8,
         (AnimatableFloatValue)var9,
         (AnimatableFloatValue)var10,
         (AnimatableFloatValue)var11,
         var4,
         var3
      );
   }
}
