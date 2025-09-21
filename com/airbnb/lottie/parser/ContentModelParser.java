package com.airbnb.lottie.parser;

import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.content.MergePaths;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Logger;
import java.io.IOException;

class ContentModelParser {
   private static final JsonReader.Options NAMES = JsonReader.Options.of("ty", "d");

   private ContentModelParser() {
   }

   static ContentModel parse(JsonReader var0, LottieComposition var1) throws IOException {
      var0.beginObject();
      byte var2 = 2;
      int var3 = 2;

      String var6;
      Object var7;
      while (true) {
         boolean var5 = var0.hasNext();
         var7 = null;
         if (var5) {
            int var4 = var0.selectName(NAMES);
            if (var4 != 0) {
               if (var4 != 1) {
                  var0.skipName();
                  var0.skipValue();
               } else {
                  var3 = var0.nextInt();
               }
               continue;
            }

            var6 = var0.nextString();
            break;
         }

         var6 = null;
         break;
      }

      if (var6 == null) {
         return null;
      } else {
         label102: {
            var6.hashCode();
            switch (var6.hashCode()) {
               case 3239:
                  if (var6.equals("el")) {
                     var2 = 0;
                     break label102;
                  }
                  break;
               case 3270:
                  if (var6.equals("fl")) {
                     var2 = 1;
                     break label102;
                  }
                  break;
               case 3295:
                  if (var6.equals("gf")) {
                     break label102;
                  }
                  break;
               case 3307:
                  if (var6.equals("gr")) {
                     var2 = 3;
                     break label102;
                  }
                  break;
               case 3308:
                  if (var6.equals("gs")) {
                     var2 = 4;
                     break label102;
                  }
                  break;
               case 3488:
                  if (var6.equals("mm")) {
                     var2 = 5;
                     break label102;
                  }
                  break;
               case 3633:
                  if (var6.equals("rc")) {
                     var2 = 6;
                     break label102;
                  }
                  break;
               case 3634:
                  if (var6.equals("rd")) {
                     var2 = 7;
                     break label102;
                  }
                  break;
               case 3646:
                  if (var6.equals("rp")) {
                     var2 = 8;
                     break label102;
                  }
                  break;
               case 3669:
                  if (var6.equals("sh")) {
                     var2 = 9;
                     break label102;
                  }
                  break;
               case 3679:
                  if (var6.equals("sr")) {
                     var2 = 10;
                     break label102;
                  }
                  break;
               case 3681:
                  if (var6.equals("st")) {
                     var2 = 11;
                     break label102;
                  }
                  break;
               case 3705:
                  if (var6.equals("tm")) {
                     var2 = 12;
                     break label102;
                  }
                  break;
               case 3710:
                  if (var6.equals("tr")) {
                     var2 = 13;
                     break label102;
                  }
            }

            var2 = -1;
         }

         Object var9;
         switch (var2) {
            case 0:
               var9 = CircleShapeParser.parse(var0, var1, var3);
               break;
            case 1:
               var9 = ShapeFillParser.parse(var0, var1);
               break;
            case 2:
               var9 = GradientFillParser.parse(var0, var1);
               break;
            case 3:
               var9 = ShapeGroupParser.parse(var0, var1);
               break;
            case 4:
               var9 = GradientStrokeParser.parse(var0, var1);
               break;
            case 5:
               MergePaths var10 = MergePathsParser.parse(var0);
               var1.addWarning(
                  "Animation contains merge paths. Merge paths are only supported on KitKat+ and must be manually enabled by calling enableMergePathsForKitKatAndAbove()."
               );
               var9 = var10;
               break;
            case 6:
               var9 = RectangleShapeParser.parse(var0, var1);
               break;
            case 7:
               var9 = RoundedCornersParser.parse(var0, var1);
               break;
            case 8:
               var9 = RepeaterParser.parse(var0, var1);
               break;
            case 9:
               var9 = ShapePathParser.parse(var0, var1);
               break;
            case 10:
               var9 = PolystarShapeParser.parse(var0, var1, var3);
               break;
            case 11:
               var9 = ShapeStrokeParser.parse(var0, var1);
               break;
            case 12:
               var9 = ShapeTrimPathParser.parse(var0, var1);
               break;
            case 13:
               var9 = AnimatableTransformParser.parse(var0, var1);
               break;
            default:
               StringBuilder var8 = new StringBuilder();
               var8.append("Unknown shape type ");
               var8.append(var6);
               Logger.warning(var8.toString());
               var9 = var7;
         }

         while (var0.hasNext()) {
            var0.skipValue();
         }

         var0.endObject();
         return (ContentModel)var9;
      }
   }
}
