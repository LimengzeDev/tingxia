package me.qinc.lib.edgetranslucent;

import android.content.Context;
import android.util.TypedValue;

class Utils {
   static int d2p(Context var0, float var1) {
      return (int)TypedValue.applyDimension(1, var1, var0.getResources().getDisplayMetrics());
   }
}
