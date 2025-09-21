package com.luck.picture.lib.magical;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class BuildRecycleItemViewParams {
   private static final List<ViewParams> viewParams = new ArrayList<>();

   public static void clear() {
      List var0 = viewParams;
      if (var0.size() > 0) {
         var0.clear();
      }
   }

   private static void fillPlaceHolder(List<View> var0, int var1, int var2, int var3) {
      if (var2 > 0) {
         while (var2 >= 1) {
            var0.add(0, null);
            var2--;
         }
      }

      if (var3 < var1) {
         for (int var4 = var1 - 1 - var3; var4 >= 1; var4--) {
            var0.add(null);
         }
      }
   }

   public static void generateViewParams(RecyclerView var0, int var1) {
      ArrayList var6 = new ArrayList();
      int var3 = var0.getChildCount();

      for (int var2 = 0; var2 < var3; var2++) {
         View var7 = var0.getChildAt(var2);
         if (var7 != null) {
            var6.add(var7);
         }
      }

      GridLayoutManager var9 = (GridLayoutManager)var0.getLayoutManager();
      if (var9 != null) {
         int var4 = var9.getItemCount();
         int var5 = var9.findFirstVisibleItemPosition();
         var3 = var9.findLastVisibleItemPosition();
         int var11 = var3;
         if (var3 > var4) {
            var11 = var4 - 1;
         }

         fillPlaceHolder(var6, var4, var5, var11);
         viewParams.clear();

         for (int var12 = 0; var12 < var6.size(); var12++) {
            View var10 = (View)var6.get(var12);
            ViewParams var14 = new ViewParams();
            if (var10 == null) {
               var14.setLeft(0);
               var14.setTop(0);
               var14.setWidth(0);
               var14.setHeight(0);
            } else {
               int[] var8 = new int[2];
               var10.getLocationOnScreen(var8);
               var14.setLeft(var8[0]);
               var14.setTop(var8[1] - var1);
               var14.setWidth(var10.getWidth());
               var14.setHeight(var10.getHeight());
            }

            viewParams.add(var14);
         }
      }
   }

   public static ViewParams getItemViewParams(int var0) {
      List var1 = viewParams;
      ViewParams var2;
      if (var1.size() > var0) {
         var2 = (ViewParams)var1.get(var0);
      } else {
         var2 = null;
      }

      return var2;
   }
}
