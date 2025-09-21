package com.youth.banner.util;

import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.LinearSmoothScroller;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.State;
import androidx.viewpager2.widget.ViewPager2;
import com.youth.banner.Banner;
import java.lang.reflect.Field;

public class ScrollSpeedManger extends LinearLayoutManager {
   private Banner banner;

   public ScrollSpeedManger(Banner var1, LinearLayoutManager var2) {
      super(var1.getContext(), var2.getOrientation(), false);
      this.banner = var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void reflectLayoutManager(Banner var0) {
      if (var0.getScrollTime() >= 100) {
         Exception var10000;
         label44: {
            ScrollSpeedManger var1;
            ViewPager2 var2;
            try {
               var2 = var0.getViewPager2();
               RecyclerView var3 = (RecyclerView)var2.getChildAt(0);
               var3.setOverScrollMode(2);
               var1 = new ScrollSpeedManger(var0, (LinearLayoutManager)var3.getLayoutManager());
               var3.setLayoutManager(var1);
               Field var8 = ViewPager2.class.getDeclaredField("mLayoutManager");
               var8.setAccessible(true);
               var8.set(var2, var1);
               Field var9 = ViewPager2.class.getDeclaredField("mPageTransformerAdapter");
               var9.setAccessible(true);
               var10 = var9.get(var2);
            } catch (Exception var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label44;
            }

            if (var10 != null) {
               try {
                  Field var15 = var10.getClass().getDeclaredField("mLayoutManager");
                  var15.setAccessible(true);
                  var15.set(var10, var1);
               } catch (Exception var6) {
                  var10000 = var6;
                  boolean var16 = false;
                  break label44;
               }
            }

            try {
               Field var11 = ViewPager2.class.getDeclaredField("mScrollEventAdapter");
               var11.setAccessible(true);
               var12 = var11.get(var2);
            } catch (Exception var5) {
               var10000 = var5;
               boolean var17 = false;
               break label44;
            }

            if (var12 == null) {
               return;
            }

            try {
               Field var14 = var12.getClass().getDeclaredField("mLayoutManager");
               var14.setAccessible(true);
               var14.set(var12, var1);
               return;
            } catch (Exception var4) {
               var10000 = var4;
               boolean var18 = false;
            }
         }

         Exception var13 = var10000;
         var13.printStackTrace();
      }
   }

   public void smoothScrollToPosition(RecyclerView var1, State var2, int var3) {
      LinearSmoothScroller var4 = new LinearSmoothScroller(this, var1.getContext()) {
         final ScrollSpeedManger this$0;

         {
            this.this$0 = var1;
         }

         protected int calculateTimeForDeceleration(int var1) {
            return this.this$0.banner.getScrollTime();
         }
      };
      var4.setTargetPosition(var3);
      this.startSmoothScroll(var4);
   }
}
