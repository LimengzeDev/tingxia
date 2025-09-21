package androidx.transition;

import android.view.View;

class ViewUtilsApi19 extends ViewUtilsBase {
   private static boolean sTryHiddenTransitionAlpha;

   @Override
   public void clearNonTransitionAlpha(View var1) {
   }

   @Override
   public float getTransitionAlpha(View var1) {
      if (sTryHiddenTransitionAlpha) {
         try {
            return var1.getTransitionAlpha();
         } catch (NoSuchMethodError var4) {
            sTryHiddenTransitionAlpha = false;
         }
      }

      return var1.getAlpha();
   }

   @Override
   public void saveNonTransitionAlpha(View var1) {
   }

   @Override
   public void setTransitionAlpha(View var1, float var2) {
      if (sTryHiddenTransitionAlpha) {
         try {
            var1.setTransitionAlpha(var2);
            return;
         } catch (NoSuchMethodError var4) {
            sTryHiddenTransitionAlpha = false;
         }
      }

      var1.setAlpha(var2);
   }
}
