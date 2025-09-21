package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.content.RoundedCorners;
import com.airbnb.lottie.parser.moshi.JsonReader;
import java.io.IOException;

public class RoundedCornersParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("nm", "r", "hd");

   private RoundedCornersParser() {
   }

   static RoundedCorners parse(JsonReader var0, LottieComposition var1) throws IOException {
      Object var6 = null;
      boolean var3 = false;
      String var5 = null;
      AnimatableFloatValue var4 = null;

      while (var0.hasNext()) {
         int var2 = var0.selectName(NAMES);
         if (var2 != 0) {
            if (var2 != 1) {
               if (var2 != 2) {
                  var0.skipValue();
               } else {
                  var3 = var0.nextBoolean();
               }
            } else {
               var4 = AnimatableValueParser.parseFloat(var0, var1, true);
            }
         } else {
            var5 = var0.nextString();
         }
      }

      RoundedCorners var7;
      if (var3) {
         var7 = (RoundedCorners)var6;
      } else {
         var7 = new RoundedCorners(var5, var4);
      }

      return var7;
   }
}
