package com.yalantis.ucrop.util;

import android.content.Context;
import android.content.res.Resources;

public class DensityUtil {
   public static int dip2px(Context var0, float var1) {
      return (int)(var1 * var0.getApplicationContext().getResources().getDisplayMetrics().density + 0.5F);
   }

   public static int getStatusBarHeight(Context var0) {
      int var1 = Resources.getSystem().getIdentifier("status_bar_height", "dimen", "android");
      if (var1 > 0) {
         var1 = var0.getResources().getDimensionPixelSize(var1);
      } else {
         var1 = 0;
      }

      int var2 = var1;
      if (var1 == 0) {
         var2 = dip2px(var0, 26.0F);
      }

      return var2;
   }
}
