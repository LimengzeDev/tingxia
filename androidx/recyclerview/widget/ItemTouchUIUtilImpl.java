package androidx.recyclerview.widget;

import android.graphics.Canvas;
import android.os.Build.VERSION;
import android.view.View;
import androidx.core.view.ViewCompat;
import androidx.recyclerview.R;

class ItemTouchUIUtilImpl implements ItemTouchUIUtil {
   static final ItemTouchUIUtil INSTANCE = new ItemTouchUIUtilImpl();

   private static float findMaxElevation(RecyclerView var0, View var1) {
      int var6 = var0.getChildCount();
      float var3 = 0.0F;
      int var5 = 0;

      while (var5 < var6) {
         View var7 = var0.getChildAt(var5);
         float var2;
         if (var7 == var1) {
            var2 = var3;
         } else {
            float var4 = ViewCompat.getElevation(var7);
            var2 = var3;
            if (var4 > var3) {
               var2 = var4;
            }
         }

         var5++;
         var3 = var2;
      }

      return var3;
   }

   @Override
   public void clearView(View var1) {
      if (VERSION.SDK_INT >= 21) {
         Object var2 = var1.getTag(R.id.item_touch_helper_previous_elevation);
         if (var2 instanceof Float) {
            ViewCompat.setElevation(var1, (Float)var2);
         }

         var1.setTag(R.id.item_touch_helper_previous_elevation, null);
      }

      var1.setTranslationX(0.0F);
      var1.setTranslationY(0.0F);
   }

   @Override
   public void onDraw(Canvas var1, RecyclerView var2, View var3, float var4, float var5, int var6, boolean var7) {
      if (VERSION.SDK_INT >= 21 && var7 && var3.getTag(R.id.item_touch_helper_previous_elevation) == null) {
         float var8 = ViewCompat.getElevation(var3);
         ViewCompat.setElevation(var3, findMaxElevation(var2, var3) + 1.0F);
         var3.setTag(R.id.item_touch_helper_previous_elevation, var8);
      }

      var3.setTranslationX(var4);
      var3.setTranslationY(var5);
   }

   @Override
   public void onDrawOver(Canvas var1, RecyclerView var2, View var3, float var4, float var5, int var6, boolean var7) {
   }

   @Override
   public void onSelected(View var1) {
   }
}
