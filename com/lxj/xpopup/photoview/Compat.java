package com.lxj.xpopup.photoview;

import android.os.Build.VERSION;
import android.view.View;

class Compat {
   private static final int SIXTY_FPS_INTERVAL = 16;

   public static void postOnAnimation(View var0, Runnable var1) {
      if (VERSION.SDK_INT >= 16) {
         postOnAnimationJellyBean(var0, var1);
      } else {
         var0.postDelayed(var1, 16L);
      }
   }

   private static void postOnAnimationJellyBean(View var0, Runnable var1) {
      var0.postOnAnimation(var1);
   }
}
