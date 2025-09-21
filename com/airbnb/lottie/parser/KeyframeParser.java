package com.airbnb.lottie.parser;

import android.graphics.PointF;
import android.view.animation.Interpolator;
import android.view.animation.LinearInterpolator;
import androidx.collection.SparseArrayCompat;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.airbnb.lottie.LottieComposition;
import com.airbnb.lottie.parser.moshi.JsonReader;
import com.airbnb.lottie.utils.MiscUtils;
import com.airbnb.lottie.utils.Utils;
import com.airbnb.lottie.value.Keyframe;
import java.io.IOException;
import java.lang.ref.WeakReference;

class KeyframeParser {
   static JsonReader.Options INTERPOLATOR_NAMES = JsonReader.Options.of("x", "y");
   private static final Interpolator LINEAR_INTERPOLATOR = new LinearInterpolator();
   private static final float MAX_CP_VALUE = 100.0F;
   static JsonReader.Options NAMES = JsonReader.Options.of("t", "s", "e", "o", "i", "h", "to", "ti");
   private static SparseArrayCompat<WeakReference<Interpolator>> pathInterpolatorCache;

   private static WeakReference<Interpolator> getInterpolator(int param0) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc com/airbnb/lottie/parser/KeyframeParser
      // 02: astore 1
      // 03: aload 1
      // 04: monitorenter
      // 05: invokestatic com/airbnb/lottie/parser/KeyframeParser.pathInterpolatorCache ()Landroidx/collection/SparseArrayCompat;
      // 08: iload 0
      // 09: invokevirtual androidx/collection/SparseArrayCompat.get (I)Ljava/lang/Object;
      // 0c: checkcast java/lang/ref/WeakReference
      // 0f: astore 2
      // 10: aload 1
      // 11: monitorexit
      // 12: aload 2
      // 13: areturn
      // 14: astore 2
      // 15: aload 1
      // 16: monitorexit
      // 17: aload 2
      // 18: athrow
   }

   private static Interpolator interpolatorFor(PointF var0, PointF var1) {
      var0.x = MiscUtils.clamp(var0.x, -1.0F, 1.0F);
      var0.y = MiscUtils.clamp(var0.y, -100.0F, 100.0F);
      var1.x = MiscUtils.clamp(var1.x, -1.0F, 1.0F);
      var1.y = MiscUtils.clamp(var1.y, -100.0F, 100.0F);
      int var2 = Utils.hashFor(var0.x, var0.y, var1.x, var1.y);
      WeakReference var4 = getInterpolator(var2);
      Interpolator var3;
      if (var4 != null) {
         var3 = (Interpolator)var4.get();
      } else {
         var3 = null;
      }

      if (var4 != null && var3 != null) {
         return var3;
      } else {
         label30: {
            try {
               var3 = PathInterpolatorCompat.create(var0.x, var0.y, var1.x, var1.y);
            } catch (IllegalArgumentException var6) {
               if ("The Path cannot loop back on itself.".equals(var6.getMessage())) {
                  var7 = PathInterpolatorCompat.create(Math.min(var0.x, 1.0F), var0.y, Math.max(var1.x, 0.0F), var1.y);
                  break label30;
               }

               var7 = new LinearInterpolator();
               break label30;
            }

            var7 = var3;
         }

         try {
            WeakReference var8 = new WeakReference<>(var7);
            putInterpolator(var2, var8);
         } catch (ArrayIndexOutOfBoundsException var5) {
            return (Interpolator)var7;
         }

         return (Interpolator)var7;
      }
   }

   static <T> Keyframe<T> parse(JsonReader var0, LottieComposition var1, float var2, ValueParser<T> var3, boolean var4, boolean var5) throws IOException {
      if (var4 && var5) {
         return parseMultiDimensionalKeyframe(var1, var0, var2, var3);
      } else {
         return var4 ? parseKeyframe(var1, var0, var2, var3) : parseStaticValue(var0, var2, var3);
      }
   }

   private static <T> Keyframe<T> parseKeyframe(LottieComposition var0, JsonReader var1, float var2, ValueParser<T> var3) throws IOException {
      var1.beginObject();
      PointF var11 = null;
      Object var12 = null;
      Object var10 = null;
      Object var6 = var10;
      PointF var8 = (PointF)var10;
      boolean var5 = false;
      float var4 = 0.0F;
      PointF var9 = (PointF)var10;
      Object var7 = var10;
      var10 = var12;

      while (var1.hasNext()) {
         switch (var1.selectName(NAMES)) {
            case 0:
               var4 = (float)var1.nextDouble();
               break;
            case 1:
               var6 = var3.parse(var1, var2);
               break;
            case 2:
               var7 = var3.parse(var1, var2);
               break;
            case 3:
               var11 = JsonUtils.jsonToPoint(var1, 1.0F);
               break;
            case 4:
               var10 = JsonUtils.jsonToPoint(var1, 1.0F);
               break;
            case 5:
               if (var1.nextInt() == 1) {
                  var5 = true;
               } else {
                  var5 = false;
               }
               break;
            case 6:
               var9 = JsonUtils.jsonToPoint(var1, var2);
               break;
            case 7:
               var8 = JsonUtils.jsonToPoint(var1, var2);
               break;
            default:
               var1.skipValue();
         }
      }

      var1.endObject();
      Interpolator var14;
      if (var5) {
         var14 = LINEAR_INTERPOLATOR;
         var7 = var6;
      } else if (var11 != null && var10 != null) {
         var14 = interpolatorFor(var11, (PointF)var10);
      } else {
         var14 = LINEAR_INTERPOLATOR;
      }

      Keyframe var13 = new Keyframe<>(var0, var6, var7, var14, var4, null);
      var13.pathCp1 = var9;
      var13.pathCp2 = var8;
      return var13;
   }

   private static <T> Keyframe<T> parseMultiDimensionalKeyframe(LottieComposition var0, JsonReader var1, float var2, ValueParser<T> var3) throws IOException {
      var1.beginObject();
      PointF var11 = null;
      boolean var9 = false;
      PointF var20 = null;
      PointF var19 = null;
      PointF var18 = null;
      Object var14 = null;
      PointF var15 = null;
      PointF var17 = null;
      PointF var16 = null;
      float var4 = 0.0F;
      PointF var12 = null;
      Object var13 = null;

      while (var1.hasNext()) {
         switch (var1.selectName(NAMES)) {
            case 0:
               var4 = (float)var1.nextDouble();
               break;
            case 1:
               var14 = var3.parse(var1, var2);
               break;
            case 2:
               var13 = var3.parse(var1, var2);
               break;
            case 3:
               if (var1.peek() != JsonReader.Token.BEGIN_OBJECT) {
                  var20 = JsonUtils.jsonToPoint(var1, var2);
                  break;
               }

               var1.beginObject();
               float var30 = 0.0F;
               float var28 = 0.0F;
               float var29 = 0.0F;
               float var27 = 0.0F;

               while (var1.hasNext()) {
                  int var31 = var1.selectName(INTERPOLATOR_NAMES);
                  if (var31 != 0) {
                     if (var31 != 1) {
                        var1.skipValue();
                     } else if (var1.peek() == JsonReader.Token.NUMBER) {
                        var27 = (float)var1.nextDouble();
                        var28 = var27;
                     } else {
                        var1.beginArray();
                        var28 = (float)var1.nextDouble();
                        if (var1.peek() == JsonReader.Token.NUMBER) {
                           var27 = (float)var1.nextDouble();
                        } else {
                           var27 = var28;
                        }

                        var1.endArray();
                     }
                  } else if (var1.peek() == JsonReader.Token.NUMBER) {
                     var29 = (float)var1.nextDouble();
                     var30 = var29;
                  } else {
                     var1.beginArray();
                     var30 = (float)var1.nextDouble();
                     if (var1.peek() == JsonReader.Token.NUMBER) {
                        var29 = (float)var1.nextDouble();
                     } else {
                        var29 = var30;
                     }

                     var1.endArray();
                  }
               }

               var18 = new PointF(var30, var28);
               var15 = new PointF(var29, var27);
               var1.endObject();
               break;
            case 4:
               if (var1.peek() != JsonReader.Token.BEGIN_OBJECT) {
                  var19 = JsonUtils.jsonToPoint(var1, var2);
                  break;
               }

               var1.beginObject();
               float var8 = 0.0F;
               float var7 = 0.0F;
               float var5 = 0.0F;
               float var6 = 0.0F;

               while (var1.hasNext()) {
                  int var10 = var1.selectName(INTERPOLATOR_NAMES);
                  if (var10 != 0) {
                     if (var10 != 1) {
                        var1.skipValue();
                     } else if (var1.peek() == JsonReader.Token.NUMBER) {
                        var6 = (float)var1.nextDouble();
                        var7 = var6;
                     } else {
                        var1.beginArray();
                        var7 = (float)var1.nextDouble();
                        if (var1.peek() == JsonReader.Token.NUMBER) {
                           var6 = (float)var1.nextDouble();
                        } else {
                           var6 = var7;
                        }

                        var1.endArray();
                     }
                  } else if (var1.peek() == JsonReader.Token.NUMBER) {
                     var5 = (float)var1.nextDouble();
                     var8 = var5;
                  } else {
                     var1.beginArray();
                     var8 = (float)var1.nextDouble();
                     if (var1.peek() == JsonReader.Token.NUMBER) {
                        var5 = (float)var1.nextDouble();
                     } else {
                        var5 = var8;
                     }

                     var1.endArray();
                  }
               }

               var17 = new PointF(var8, var7);
               var16 = new PointF(var5, var6);
               var1.endObject();
               break;
            case 5:
               if (var1.nextInt() == 1) {
                  var9 = true;
               } else {
                  var9 = false;
               }
               break;
            case 6:
               var12 = JsonUtils.jsonToPoint(var1, var2);
               break;
            case 7:
               var11 = JsonUtils.jsonToPoint(var1, var2);
               break;
            default:
               var1.skipValue();
         }
      }

      label112: {
         var1.endObject();
         Object var22;
         if (var9) {
            var25 = LINEAR_INTERPOLATOR;
            var22 = var14;
         } else {
            if (var20 != null && var19 != null) {
               var25 = interpolatorFor(var20, var19);
            } else {
               if (var18 != null && var15 != null && var17 != null && var16 != null) {
                  var22 = interpolatorFor(var18, var17);
                  Interpolator var26 = interpolatorFor(var15, var16);
                  var32 = (Interpolator)var22;
                  var24 = var26;
                  var25 = null;
                  break label112;
               }

               var25 = LINEAR_INTERPOLATOR;
            }

            var22 = var13;
         }

         var32 = null;
         var16 = null;
         var13 = var22;
         var24 = var16;
      }

      Keyframe var21;
      if (var32 != null && var24 != null) {
         var21 = new Keyframe<>(var0, var14, var13, var32, var24, var4, null);
      } else {
         var21 = new Keyframe<>(var0, var14, var13, var25, var4, null);
      }

      var21.pathCp1 = var12;
      var21.pathCp2 = var11;
      return var21;
   }

   private static <T> Keyframe<T> parseStaticValue(JsonReader var0, float var1, ValueParser<T> var2) throws IOException {
      return new Keyframe<>((T)var2.parse(var0, var1));
   }

   private static SparseArrayCompat<WeakReference<Interpolator>> pathInterpolatorCache() {
      if (pathInterpolatorCache == null) {
         pathInterpolatorCache = new SparseArrayCompat<>();
      }

      return pathInterpolatorCache;
   }

   private static void putInterpolator(int param0, WeakReference<Interpolator> param1) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 00: ldc com/airbnb/lottie/parser/KeyframeParser
      // 02: astore 2
      // 03: aload 2
      // 04: monitorenter
      // 05: getstatic com/airbnb/lottie/parser/KeyframeParser.pathInterpolatorCache Landroidx/collection/SparseArrayCompat;
      // 08: iload 0
      // 09: aload 1
      // 0a: invokevirtual androidx/collection/SparseArrayCompat.put (ILjava/lang/Object;)V
      // 0d: aload 2
      // 0e: monitorexit
      // 0f: return
      // 10: astore 1
      // 11: aload 2
      // 12: monitorexit
      // 13: aload 1
      // 14: athrow
   }
}
