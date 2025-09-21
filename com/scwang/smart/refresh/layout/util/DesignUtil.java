package com.scwang.smart.refresh.layout.util;

import android.view.View;
import android.view.ViewGroup;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.google.android.material.appbar.AppBarLayout.OnOffsetChangedListener;
import com.scwang.smart.refresh.layout.api.RefreshKernel;
import com.scwang.smart.refresh.layout.listener.CoordinatorLayoutListener;

public class DesignUtil {
   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void checkCoordinatorLayout(View var0, RefreshKernel var1, CoordinatorLayoutListener var2) {
      Throwable var10000;
      label73: {
         int var3;
         try {
            if (!(var0 instanceof CoordinatorLayout)) {
               return;
            }

            var1.getRefreshLayout().setEnableNestedScroll(false);
            var11 = (ViewGroup)var0;
            var3 = var11.getChildCount() - 1;
         } catch (Throwable var10) {
            var10000 = var10;
            boolean var10001 = false;
            break label73;
         }

         while (true) {
            if (var3 < 0) {
               return;
            }

            try {
               View var13 = var11.getChildAt(var3);
               if (var13 instanceof AppBarLayout) {
                  AppBarLayout var4 = (AppBarLayout)var13;
                  OnOffsetChangedListener var14 = new OnOffsetChangedListener(var2) {
                     final CoordinatorLayoutListener val$listener;

                     {
                        this.val$listener = var1;
                     }

                     public void onOffsetChanged(AppBarLayout var1, int var2) {
                        CoordinatorLayoutListener var5 = this.val$listener;
                        boolean var4 = true;
                        boolean var3;
                        if (var2 >= 0) {
                           var3 = true;
                        } else {
                           var3 = false;
                        }

                        if (var1.getTotalScrollRange() + var2 > 0) {
                           var4 = false;
                        }

                        var5.onCoordinatorUpdate(var3, var4);
                     }
                  };
                  var4.addOnOffsetChangedListener(var14);
               }
            } catch (Throwable var9) {
               var10000 = var9;
               boolean var15 = false;
               break;
            }

            var3--;
         }
      }

      Throwable var12 = var10000;
      var12.printStackTrace();
   }
}
