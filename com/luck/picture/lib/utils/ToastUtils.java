package com.luck.picture.lib.utils;

import android.content.Context;
import android.text.TextUtils;
import android.widget.Toast;
import com.luck.picture.lib.app.PictureAppMaster;
import com.luck.picture.lib.thread.PictureThreadUtils;

public class ToastUtils {
   private static final long TIME = 1000L;
   private static long lastClickTime;
   private static String mLastText;

   public static boolean isFastDoubleClick() {
      long var0 = System.currentTimeMillis();
      if (var0 - lastClickTime < 1000L) {
         return true;
      } else {
         lastClickTime = var0;
         return false;
      }
   }

   public static void showToast(Context var0, String var1) {
      if (!isFastDoubleClick() || !TextUtils.equals(var1, mLastText)) {
         Context var3 = PictureAppMaster.getInstance().getAppContext();
         Context var2 = var3;
         if (var3 == null) {
            var2 = var0.getApplicationContext();
         }

         if (PictureThreadUtils.isInUiThread()) {
            Toast.makeText(var2, var1, 0).show();
            mLastText = var1;
         } else {
            PictureThreadUtils.runOnUiThread(new Runnable(var0, var1) {
               final Context val$context;
               final String val$text;

               {
                  this.val$context = var1;
                  this.val$text = var2;
               }

               @Override
               public void run() {
                  Context var2 = PictureAppMaster.getInstance().getAppContext();
                  Context var1 = var2;
                  if (var2 == null) {
                     var1 = this.val$context.getApplicationContext();
                  }

                  Toast.makeText(var1, this.val$text, 0).show();
                  ToastUtils.mLastText = this.val$text;
               }
            });
         }
      }
   }
}
