package com.airbnb.lottie.parser;

import android.graphics.Color;
import android.graphics.Rect;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.model.animatable.AnimatableFloatValue;
import com.airbnb.lottie.model.animatable.AnimatableTextFrame;
import com.airbnb.lottie.model.animatable.AnimatableTextProperties;
import com.airbnb.lottie.model.animatable.AnimatableTransform;
import com.airbnb.lottie.model.content.BlurEffect;
import com.airbnb.lottie.model.content.ContentModel;
import com.airbnb.lottie.model.layer.Layer;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

public class LayerParser {
   private static final JsonReader.Options EFFECTS_NAMES = JsonReader.Options.of("ty", "nm");
   private static final JsonReader.Options NAMES = JsonReader.Options.of(
      "nm",
      "ind",
      "refId",
      "ty",
      "parent",
      "sw",
      "sh",
      "sc",
      "ks",
      "tt",
      "masksProperties",
      "shapes",
      "t",
      "ef",
      "sr",
      "st",
      "w",
      "h",
      "ip",
      "op",
      "tm",
      "cl",
      "hd"
   );
   private static final JsonReader.Options TEXT_NAMES = JsonReader.Options.of("d", "a");

   private LayerParser() {
   }

   public static Layer parse(LottieComposition var0) {
      Rect var1 = var0.getBounds();
      return new Layer(
         Collections.emptyList(),
         var0,
         "__container",
         -1L,
         Layer.LayerType.PRE_COMP,
         -1L,
         null,
         Collections.emptyList(),
         new AnimatableTransform(),
         0,
         0,
         0,
         0.0F,
         0.0F,
         var1.width(),
         var1.height(),
         null,
         null,
         Collections.emptyList(),
         Layer.MatteType.NONE,
         null,
         false,
         null,
         null
      );
   }

   public static Layer parse(JsonReader var0, LottieComposition var1) throws IOException {
      Layer.MatteType var24 = Layer.MatteType.NONE;
      ArrayList var33 = new ArrayList();
      ArrayList var31 = new ArrayList();
      var0.beginObject();
      Float var32 = 1.0F;
      Float var30 = 0.0F;
      StringBuilder var29 = null;
      Object var27 = null;
      AnimatableFloatValue var20 = (AnimatableFloatValue)var27;
      DropShadowEffect var22 = (DropShadowEffect)var27;
      long var12 = -1L;
      float var5 = 0.0F;
      int var10 = 0;
      int var9 = 0;
      int var8 = 0;
      float var4 = 1.0F;
      float var3 = 0.0F;
      int var7 = 0;
      int var6 = 0;
      boolean var16 = false;
      float var2 = 0.0F;
      long var14 = 0L;
      String var26 = (String)var27;
      String var28 = "UNSET";
      BlurEffect var23 = (BlurEffect)var27;
      Layer.MatteType var21 = var24;
      AnimatableTextProperties var40 = (AnimatableTextProperties)var27;
      AnimatableTextFrame var25 = (AnimatableTextFrame)var27;
      AnimatableTransform var18 = (AnimatableTransform)var27;
      String var19 = (String)var27;
      Layer.LayerType var17 = var29;
      var27 = var28;

      while (var0.hasNext()) {
         switch (var0.selectName(NAMES)) {
            case 0:
               var27 = var0.nextString();
               break;
            case 1:
               var14 = (long)var0.nextInt();
               break;
            case 2:
               var19 = var0.nextString();
               break;
            case 3:
               int var39 = var0.nextInt();
               if (var39 < Layer.LayerType.UNKNOWN.ordinal()) {
                  var17 = Layer.LayerType.values()[var39];
               } else {
                  var17 = Layer.LayerType.UNKNOWN;
               }
               break;
            case 4:
               var12 = (long)var0.nextInt();
               break;
            case 5:
               var10 = (int)((float)var0.nextInt() * Utils.dpScale());
               break;
            case 6:
               var9 = (int)((float)var0.nextInt() * Utils.dpScale());
               break;
            case 7:
               var8 = Color.parseColor(var0.nextString());
               break;
            case 8:
               var18 = AnimatableTransformParser.parse(var0, var1);
               break;
            case 9:
               int var37 = var0.nextInt();
               if (var37 >= Layer.MatteType.values().length) {
                  StringBuilder var44 = new StringBuilder();
                  var44.append("Unsupported matte type: ");
                  var44.append(var37);
                  var1.addWarning(var44.toString());
               } else {
                  var21 = Layer.MatteType.values()[var37];
                  var37 = <unrepresentable>.$SwitchMap$com$airbnb$lottie$model$layer$Layer$MatteType[var21.ordinal()];
                  if (var37 != 1) {
                     if (var37 == 2) {
                        var1.addWarning("Unsupported matte type: Luma Inverted");
                     }
                  } else {
                     var1.addWarning("Unsupported matte type: Luma");
                  }

                  var1.incrementMatteOrMaskCount(1);
               }
               break;
            case 10:
               var0.beginArray();

               while (var0.hasNext()) {
                  var33.add(MaskParser.parse(var0, var1));
               }

               var1.incrementMatteOrMaskCount(var33.size());
               var0.endArray();
               break;
            case 11:
               var0.beginArray();

               while (var0.hasNext()) {
                  ContentModel var43 = ContentModelParser.parse(var0, var1);
                  if (var43 != null) {
                     var31.add(var43);
                  }
               }

               var0.endArray();
               break;
            case 12:
               var0.beginObject();

               while (var0.hasNext()) {
                  int var36 = var0.selectName(TEXT_NAMES);
                  if (var36 == 0) {
                     var25 = AnimatableValueParser.parseDocumentData(var0, var1);
                  } else if (var36 != 1) {
                     var0.skipName();
                     var0.skipValue();
                  } else {
                     var0.beginArray();
                     if (var0.hasNext()) {
                        var40 = AnimatableTextPropertiesParser.parse(var0, var1);
                     }

                     while (var0.hasNext()) {
                        var0.skipValue();
                     }

                     var0.endArray();
                  }
               }

               var0.endObject();
               break;
            case 13:
               var0.beginArray();
               ArrayList var42 = new ArrayList();

               while (var0.hasNext()) {
                  var0.beginObject();

                  while (var0.hasNext()) {
                     int var11 = var0.selectName(EFFECTS_NAMES);
                     if (var11 != 0) {
                        if (var11 != 1) {
                           var0.skipName();
                           var0.skipValue();
                        } else {
                           var42.add(var0.nextString());
                        }
                     } else {
                        var11 = var0.nextInt();
                        if (var11 == 29) {
                           var23 = BlurEffectParser.parse(var0, var1);
                        } else if (var11 == 25) {
                           var22 = new DropShadowEffectParser().parse(var0, var1);
                        }
                     }
                  }

                  var0.endObject();
               }

               var0.endArray();
               var29 = new StringBuilder();
               var29.append(
                  "Lottie doesn't support layer effects. If you are using them for  fills, strokes, trim paths etc. then try adding them directly as contents  in your shape. Found: "
               );
               var29.append(var42);
               var1.addWarning(var29.toString());
               break;
            case 14:
               var4 = (float)var0.nextDouble();
               break;
            case 15:
               var3 = (float)var0.nextDouble();
               break;
            case 16:
               var7 = (int)((float)var0.nextInt() * Utils.dpScale());
               break;
            case 17:
               var6 = (int)((float)var0.nextInt() * Utils.dpScale());
               break;
            case 18:
               var5 = (float)var0.nextDouble();
               break;
            case 19:
               var2 = (float)var0.nextDouble();
               break;
            case 20:
               var20 = AnimatableValueParser.parseFloat(var0, var1, false);
               break;
            case 21:
               var26 = var0.nextString();
               break;
            case 22:
               var16 = var0.nextBoolean();
               break;
            default:
               var0.skipName();
               var0.skipValue();
         }
      }

      var0.endObject();
      ArrayList var34 = new ArrayList();
      if (var5 > 0.0F) {
         var34.add(new Keyframe<>(var1, var30, var30, null, 0.0F, var5));
      }

      if (!(var2 > 0.0F)) {
         var2 = var1.getEndFrame();
      }

      var34.add(new Keyframe<>(var1, var32, var32, null, var5, var2));
      var34.add(new Keyframe<>(var1, var30, var30, null, var2, Float.MAX_VALUE));
      if (var27.endsWith(".ai") || "ai".equals(var26)) {
         var1.addWarning("Convert your Illustrator layers to shape layers.");
      }

      return new Layer(
         var31,
         var1,
         (String)var27,
         var14,
         var17,
         var12,
         var19,
         var33,
         var18,
         var10,
         var9,
         var8,
         var4,
         var3,
         var7,
         var6,
         var25,
         var40,
         var34,
         var21,
         var20,
         var16,
         var23,
         var22
      );
   }
}
