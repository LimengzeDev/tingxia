package com.airbnb.lottie;

import android.graphics.Bitmap;
import android.graphics.ColorFilter;
import android.graphics.PointF;
import android.graphics.Typeface;
import android.graphics.Bitmap.Config;
import com.airbnb.lottie.value.ScaleXY;

public interface LottieProperty {
   Float BLUR_RADIUS;
   Integer COLOR = 1;
   ColorFilter COLOR_FILTER = new ColorFilter();
   Float CORNER_RADIUS;
   Integer DROP_SHADOW_COLOR = 5;
   Float DROP_SHADOW_DIRECTION;
   Float DROP_SHADOW_DISTANCE;
   Float DROP_SHADOW_OPACITY;
   Float DROP_SHADOW_RADIUS = 18.0F;
   PointF ELLIPSE_SIZE = new PointF();
   Integer[] GRADIENT_COLOR = new Integer[0];
   Bitmap IMAGE = Bitmap.createBitmap(1, 1, Config.ALPHA_8);
   Integer OPACITY = 4;
   Float POLYSTAR_INNER_RADIUS = 8.0F;
   Float POLYSTAR_INNER_ROUNDEDNESS = 10.0F;
   Float POLYSTAR_OUTER_RADIUS = 9.0F;
   Float POLYSTAR_OUTER_ROUNDEDNESS = 11.0F;
   Float POLYSTAR_POINTS = 6.0F;
   Float POLYSTAR_ROTATION = 7.0F;
   PointF POSITION = new PointF();
   PointF RECTANGLE_SIZE = new PointF();
   Float REPEATER_COPIES = 4.0F;
   Float REPEATER_OFFSET = 5.0F;
   Integer STROKE_COLOR = 2;
   Float STROKE_WIDTH = 2.0F;
   CharSequence TEXT = "dynamic_text";
   Float TEXT_SIZE = 14.0F;
   Float TEXT_TRACKING = 3.0F;
   Float TIME_REMAP = 13.0F;
   PointF TRANSFORM_ANCHOR_POINT = new PointF();
   Float TRANSFORM_END_OPACITY = 12.1F;
   Integer TRANSFORM_OPACITY = 3;
   PointF TRANSFORM_POSITION = new PointF();
   Float TRANSFORM_POSITION_X;
   Float TRANSFORM_POSITION_Y;
   Float TRANSFORM_ROTATION = 1.0F;
   ScaleXY TRANSFORM_SCALE = new ScaleXY();
   Float TRANSFORM_SKEW;
   Float TRANSFORM_SKEW_ANGLE;
   Float TRANSFORM_START_OPACITY = 12.0F;
   Typeface TYPEFACE = Typeface.DEFAULT;

   static {
      Float var3 = 15.0F;
      TRANSFORM_POSITION_X = var3;
      Float var0 = 16.0F;
      TRANSFORM_POSITION_Y = var0;
      Float var2 = 17.0F;
      BLUR_RADIUS = var2;
      Float var1 = 0.0F;
      CORNER_RADIUS = var1;
      TRANSFORM_SKEW = var1;
      TRANSFORM_SKEW_ANGLE = var1;
      DROP_SHADOW_OPACITY = var3;
      DROP_SHADOW_DIRECTION = var0;
      DROP_SHADOW_DISTANCE = var2;
   }
}
