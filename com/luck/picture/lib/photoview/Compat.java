package com.luck.picture.lib.photoview;

import android.view.View;

class Compat {
   public static void postOnAnimation(View var0, Runnable var1) {
      postOnAnimationJellyBean(var0, var1);
   }

   private static void postOnAnimationJellyBean(View var0, Runnable var1) {
      var0.postOnAnimation(var1);
   }
}
