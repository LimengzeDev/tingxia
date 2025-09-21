package androidx.viewpager2.widget;

import android.animation.LayoutTransition;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewGroup.LayoutParams;
import android.view.ViewGroup.MarginLayoutParams;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.Arrays;
import java.util.Comparator;

final class AnimateLayoutChangeDetector {
   private static final MarginLayoutParams ZERO_MARGIN_LAYOUT_PARAMS;
   private LinearLayoutManager mLayoutManager;

   static {
      MarginLayoutParams var0 = new MarginLayoutParams(-1, -1);
      ZERO_MARGIN_LAYOUT_PARAMS = var0;
      var0.setMargins(0, 0, 0, 0);
   }

   AnimateLayoutChangeDetector(LinearLayoutManager var1) {
      this.mLayoutManager = var1;
   }

   private boolean arePagesLaidOutContiguously() {
      int var5 = this.mLayoutManager.getChildCount();
      if (var5 == 0) {
         return true;
      } else {
         boolean var1;
         if (this.mLayoutManager.getOrientation() == 0) {
            var1 = 1;
         } else {
            var1 = 0;
         }

         int[][] var8 = new int[var5][2];

         for (int var2 = 0; var2 < var5; var2++) {
            View var7 = this.mLayoutManager.getChildAt(var2);
            if (var7 == null) {
               throw new IllegalStateException("null view contained in the view hierarchy");
            }

            LayoutParams var6 = var7.getLayoutParams();
            MarginLayoutParams var15;
            if (var6 instanceof MarginLayoutParams) {
               var15 = (MarginLayoutParams)var6;
            } else {
               var15 = ZERO_MARGIN_LAYOUT_PARAMS;
            }

            int[] var9 = var8[var2];
            int var3;
            int var4;
            if (var1) {
               var3 = var7.getLeft();
               var4 = var15.leftMargin;
            } else {
               var3 = var7.getTop();
               var4 = var15.topMargin;
            }

            var9[0] = var3 - var4;
            var9 = var8[var2];
            if (var1) {
               var3 = var7.getRight();
               var4 = var15.rightMargin;
            } else {
               var3 = var7.getBottom();
               var4 = var15.bottomMargin;
            }

            var9[1] = var3 + var4;
         }

         Arrays.sort(var8, new Comparator<int[]>(this) {
            final AnimateLayoutChangeDetector this$0;

            {
               this.this$0 = var1;
            }

            public int compare(int[] var1, int[] var2) {
               return var1[0] - var2[0];
            }
         });

         for (int var10 = 1; var10 < var5; var10++) {
            if (var8[var10 - 1][1] != var8[var10][0]) {
               return false;
            }
         }

         int var12 = var8[0][1];
         var1 = var8[0][0];
         return var8[0][0] <= 0 && var8[var5 - 1][1] >= var12 - var1;
      }
   }

   private boolean hasRunningChangingLayoutTransition() {
      int var2 = this.mLayoutManager.getChildCount();

      for (int var1 = 0; var1 < var2; var1++) {
         if (hasRunningChangingLayoutTransition(this.mLayoutManager.getChildAt(var1))) {
            return true;
         }
      }

      return false;
   }

   private static boolean hasRunningChangingLayoutTransition(View var0) {
      if (var0 instanceof ViewGroup) {
         ViewGroup var3 = (ViewGroup)var0;
         LayoutTransition var4 = var3.getLayoutTransition();
         if (var4 != null && var4.isChangingLayout()) {
            return true;
         }

         int var2 = var3.getChildCount();

         for (int var1 = 0; var1 < var2; var1++) {
            if (hasRunningChangingLayoutTransition(var3.getChildAt(var1))) {
               return true;
            }
         }
      }

      return false;
   }

   boolean mayHaveInterferingAnimations() {
      boolean var2 = this.arePagesLaidOutContiguously();
      boolean var1 = true;
      if (var2 && this.mLayoutManager.getChildCount() > 1 || !this.hasRunningChangingLayoutTransition()) {
         var1 = false;
      }

      return var1;
   }
}
