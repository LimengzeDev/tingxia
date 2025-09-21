package com.youth.banner.util;

import android.content.res.Resources;
import android.graphics.Outline;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewOutlineProvider;
import android.view.ViewGroup.LayoutParams;

public class BannerUtils {
   public static int dp2px(float var0) {
      return (int)TypedValue.applyDimension(1, var0, Resources.getSystem().getDisplayMetrics());
   }

   public static int getRealPosition(boolean var0, int var1, int var2) {
      if (!var0) {
         return var1;
      } else {
         if (var1 == 0) {
            var1 = var2 - 1;
         } else if (var1 == var2 + 1) {
            var1 = 0;
         } else {
            var1--;
         }

         return var1;
      }
   }

   public static View getView(ViewGroup var0, int var1) {
      View var3 = LayoutInflater.from(var0.getContext()).inflate(var1, var0, false);
      LayoutParams var2 = var3.getLayoutParams();
      if (var2.height != -1 || var2.width != -1) {
         var2.height = -1;
         var2.width = -1;
         var3.setLayoutParams(var2);
      }

      return var3;
   }

   public static void setBannerRound(View var0, float var1) {
      var0.setOutlineProvider(new ViewOutlineProvider(var1) {
         final float val$radius;

         {
            this.val$radius = var1;
         }

         public void getOutline(View var1, Outline var2) {
            var2.setRoundRect(0, 0, var1.getWidth(), var1.getHeight(), this.val$radius);
         }
      });
      var0.setClipToOutline(true);
   }
}
