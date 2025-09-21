package com.one.yfoo.host.utils;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.TypedValue;

public class UiKit {
   private static final Handler gUiHandler = new Handler(Looper.getMainLooper());

   public static int dpToPx(Context var0, int var1) {
      return (int)TypedValue.applyDimension(1, (float)var1, var0.getResources().getDisplayMetrics());
   }

   public static Handler getUiHandler() {
      return gUiHandler;
   }

   public static void post(Runnable var0) {
      gUiHandler.post(var0);
   }

   public static void postDelayed(long var0, Runnable var2) {
      gUiHandler.postDelayed(var2, var0);
   }

   public static void sleep() {
      try {
         Thread.sleep(500L);
      } catch (InterruptedException var1) {
         var1.printStackTrace();
      }
   }

   public static void sleep(long var0) {
      try {
         Thread.sleep(var0);
      } catch (InterruptedException var3) {
         var3.printStackTrace();
      }
   }
}
