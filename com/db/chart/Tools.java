package com.db.chart;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Bitmap.Config;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;

public class Tools {
   public static int GCD(int var0, int var1) {
      if (var1 != 0) {
         var0 = GCD(var1, var0 % var1);
      }

      return var0;
   }

   public static Bitmap drawableToBitmap(Drawable var0) {
      if (var0 instanceof BitmapDrawable) {
         return ((BitmapDrawable)var0).getBitmap();
      } else {
         Bitmap var1 = Bitmap.createBitmap(var0.getIntrinsicWidth(), var0.getIntrinsicHeight(), Config.ARGB_8888);
         Canvas var2 = new Canvas(var1);
         var0.setBounds(0, 0, var2.getWidth(), var2.getHeight());
         var0.draw(var2);
         return var1;
      }
   }

   public static float fromDpToPx(float var0) {
      return var0 * Resources.getSystem().getDisplayMetrics().density;
   }
}
