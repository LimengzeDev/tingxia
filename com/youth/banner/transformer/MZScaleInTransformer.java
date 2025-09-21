package com.youth.banner.transformer;

import android.view.View;
import android.view.ViewParent;
import androidx.recyclerview.widget.RecyclerView;
import androidx.viewpager2.widget.ViewPager2;

public class MZScaleInTransformer extends BasePageTransformer {
   private static final float DEFAULT_MIN_SCALE = 0.85F;
   private float mMinScale = 0.85F;

   public MZScaleInTransformer() {
   }

   public MZScaleInTransformer(float var1) {
      this.mMinScale = var1;
   }

   private ViewPager2 requireViewPager(View var1) {
      ViewParent var2 = var1.getParent();
      ViewParent var3 = var2.getParent();
      if (var2 instanceof RecyclerView && var3 instanceof ViewPager2) {
         return (ViewPager2)var3;
      } else {
         throw new IllegalStateException("Expected the page view to be managed by a ViewPager2 instance.");
      }
   }

   public void transformPage(View var1, float var2) {
      ViewPager2 var7 = this.requireViewPager(var1);
      float var6 = (float)var7.getPaddingLeft();
      float var5 = (float)var7.getPaddingRight();
      var2 -= var6 / ((float)var7.getMeasuredWidth() - var6 - var5);
      var6 = (float)var1.getWidth();
      var5 = this.mMinScale;
      var6 = (1.0F - var5) * var6 / 2.0F;
      if (var2 <= -1.0F) {
         var1.setTranslationX(var6);
         var1.setScaleX(this.mMinScale);
         var1.setScaleY(this.mMinScale);
      } else {
         double var3 = (double)var2;
         if (var3 <= 1.0) {
            var5 = (1.0F - var5) * Math.abs(1.0F - Math.abs(var2));
            var6 = -var6 * var2;
            if (var3 <= -0.5) {
               var1.setTranslationX(var6 + Math.abs(Math.abs(var2) - 0.5F) / 0.5F);
            } else if (var2 <= 0.0F) {
               var1.setTranslationX(var6);
            } else if (var3 >= 0.5) {
               var1.setTranslationX(var6 - Math.abs(Math.abs(var2) - 0.5F) / 0.5F);
            } else {
               var1.setTranslationX(var6);
            }

            var1.setScaleX(this.mMinScale + var5);
            var1.setScaleY(var5 + this.mMinScale);
         } else {
            var1.setScaleX(var5);
            var1.setScaleY(this.mMinScale);
            var1.setTranslationX(-var6);
         }
      }
   }
}
