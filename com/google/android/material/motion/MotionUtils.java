package com.google.android.material.motion;

import android.animation.TimeInterpolator;
import android.content.Context;
import android.util.TypedValue;
import androidx.core.graphics.PathParser;
import androidx.core.view.animation.PathInterpolatorCompat;
import com.google.android.material.resources.MaterialAttributes;

public class MotionUtils {
   private static final String EASING_TYPE_CUBIC_BEZIER = "cubic-bezier";
   private static final String EASING_TYPE_FORMAT_END = ")";
   private static final String EASING_TYPE_FORMAT_START = "(";
   private static final String EASING_TYPE_PATH = "path";

   private MotionUtils() {
   }

   private static float getControlPoint(String[] var0, int var1) {
      float var2 = Float.parseFloat(var0[var1]);
      if (!(var2 < 0.0F) && !(var2 > 1.0F)) {
         return var2;
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Motion easing control point value must be between 0 and 1; instead got: ");
         var3.append(var2);
         throw new IllegalArgumentException(var3.toString());
      }
   }

   private static String getEasingContent(String var0, String var1) {
      return var0.substring(var1.length() + 1, var0.length() - 1);
   }

   private static boolean isEasingType(String var0, String var1) {
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append("(");
      boolean var2;
      if (var0.startsWith(var3.toString()) && var0.endsWith(")")) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static int resolveThemeDuration(Context var0, int var1, int var2) {
      return MaterialAttributes.resolveInteger(var0, var1, var2);
   }

   public static TimeInterpolator resolveThemeInterpolator(Context var0, int var1, TimeInterpolator var2) {
      TypedValue var3 = new TypedValue();
      if (var0.getTheme().resolveAttribute(var1, var3, true)) {
         if (var3.type == 3) {
            String var6 = String.valueOf(var3.string);
            if (isEasingType(var6, "cubic-bezier")) {
               String[] var7 = getEasingContent(var6, "cubic-bezier").split(",");
               if (var7.length == 4) {
                  return PathInterpolatorCompat.create(getControlPoint(var7, 0), getControlPoint(var7, 1), getControlPoint(var7, 2), getControlPoint(var7, 3));
               } else {
                  StringBuilder var5 = new StringBuilder();
                  var5.append("Motion easing theme attribute must have 4 control points if using bezier curve format; instead got: ");
                  var5.append(var7.length);
                  throw new IllegalArgumentException(var5.toString());
               }
            } else if (isEasingType(var6, "path")) {
               return PathInterpolatorCompat.create(PathParser.createPathFromPathData(getEasingContent(var6, "path")));
            } else {
               StringBuilder var4 = new StringBuilder();
               var4.append("Invalid motion easing type: ");
               var4.append(var6);
               throw new IllegalArgumentException(var4.toString());
            }
         } else {
            throw new IllegalArgumentException("Motion easing theme attribute must be a string");
         }
      } else {
         return var2;
      }
   }
}
