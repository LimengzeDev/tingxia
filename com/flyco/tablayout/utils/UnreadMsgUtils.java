package com.flyco.tablayout.utils;

import android.util.DisplayMetrics;
import android.widget.RelativeLayout.LayoutParams;
import com.flyco.tablayout.widget.MsgView;

public class UnreadMsgUtils {
   public static void setSize(MsgView var0, int var1) {
      if (var0 != null) {
         LayoutParams var2 = (LayoutParams)var0.getLayoutParams();
         var2.width = var1;
         var2.height = var1;
         var0.setLayoutParams(var2);
      }
   }

   public static void show(MsgView var0, int var1) {
      if (var0 != null) {
         LayoutParams var2 = (LayoutParams)var0.getLayoutParams();
         DisplayMetrics var3 = var0.getResources().getDisplayMetrics();
         var0.setVisibility(0);
         if (var1 <= 0) {
            var0.setStrokeWidth(0);
            var0.setText("");
            var2.width = (int)(var3.density * 5.0F);
            var2.height = (int)(var3.density * 5.0F);
            var0.setLayoutParams(var2);
         } else {
            var2.height = (int)(var3.density * 18.0F);
            if (var1 > 0 && var1 < 10) {
               var2.width = (int)(var3.density * 18.0F);
               StringBuilder var5 = new StringBuilder();
               var5.append(var1);
               var5.append("");
               var0.setText(var5.toString());
            } else if (var1 > 9 && var1 < 100) {
               var2.width = -2;
               var0.setPadding((int)(var3.density * 6.0F), 0, (int)(var3.density * 6.0F), 0);
               StringBuilder var4 = new StringBuilder();
               var4.append(var1);
               var4.append("");
               var0.setText(var4.toString());
            } else {
               var2.width = -2;
               var0.setPadding((int)(var3.density * 6.0F), 0, (int)(var3.density * 6.0F), 0);
               var0.setText("99+");
            }

            var0.setLayoutParams(var2);
         }
      }
   }
}
