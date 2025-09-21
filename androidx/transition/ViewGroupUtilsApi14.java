package androidx.transition;

import android.animation.LayoutTransition;
import android.util.Log;
import android.view.ViewGroup;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

class ViewGroupUtilsApi14 {
   private static final int LAYOUT_TRANSITION_CHANGING = 4;
   private static final String TAG = "ViewGroupUtilsApi14";
   private static Method sCancelMethod;
   private static boolean sCancelMethodFetched;
   private static LayoutTransition sEmptyLayoutTransition;
   private static Field sLayoutSuppressedField;
   private static boolean sLayoutSuppressedFieldFetched;

   private ViewGroupUtilsApi14() {
   }

   private static void cancelLayoutTransition(LayoutTransition var0) {
      if (!sCancelMethodFetched) {
         try {
            Method var1 = LayoutTransition.class.getDeclaredMethod("cancel");
            sCancelMethod = var1;
            var1.setAccessible(true);
         } catch (NoSuchMethodException var4) {
            Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
         }

         sCancelMethodFetched = true;
      }

      Method var5 = sCancelMethod;
      if (var5 != null) {
         try {
            var5.invoke(var0);
         } catch (IllegalAccessException var2) {
            Log.i("ViewGroupUtilsApi14", "Failed to access cancel method by reflection");
         } catch (InvocationTargetException var3) {
            Log.i("ViewGroupUtilsApi14", "Failed to invoke cancel method by reflection");
         }
      }
   }

   static void suppressLayout(ViewGroup var0, boolean var1) {
      LayoutTransition var4 = sEmptyLayoutTransition;
      boolean var3 = false;
      boolean var2 = false;
      if (var4 == null) {
         var4 = new LayoutTransition() {
            public boolean isChangingLayout() {
               return true;
            }
         };
         sEmptyLayoutTransition = var4;
         var4.setAnimator(2, null);
         sEmptyLayoutTransition.setAnimator(0, null);
         sEmptyLayoutTransition.setAnimator(1, null);
         sEmptyLayoutTransition.setAnimator(3, null);
         sEmptyLayoutTransition.setAnimator(4, null);
      }

      if (var1) {
         var4 = var0.getLayoutTransition();
         if (var4 != null) {
            if (var4.isRunning()) {
               cancelLayoutTransition(var4);
            }

            if (var4 != sEmptyLayoutTransition) {
               var0.setTag(R.id.transition_layout_save, var4);
            }
         }

         var0.setLayoutTransition(sEmptyLayoutTransition);
      } else {
         var0.setLayoutTransition(null);
         if (!sLayoutSuppressedFieldFetched) {
            try {
               Field var11 = ViewGroup.class.getDeclaredField("mLayoutSuppressed");
               sLayoutSuppressedField = var11;
               var11.setAccessible(true);
            } catch (NoSuchFieldException var5) {
               Log.i("ViewGroupUtilsApi14", "Failed to access mLayoutSuppressed field by reflection");
            }

            sLayoutSuppressedFieldFetched = true;
         }

         Field var12 = sLayoutSuppressedField;
         var1 = var3;
         label50:
         if (var12 != null) {
            label68: {
               try {
                  var1 = var12.getBoolean(var0);
               } catch (IllegalAccessException var7) {
                  var1 = var2;
                  break label68;
               }

               if (!var1) {
                  break label50;
               }

               try {
                  sLayoutSuppressedField.setBoolean(var0, false);
                  break label50;
               } catch (IllegalAccessException var6) {
               }
            }

            Log.i("ViewGroupUtilsApi14", "Failed to get mLayoutSuppressed field by reflection");
         }

         if (var1) {
            var0.requestLayout();
         }

         var4 = (LayoutTransition)var0.getTag(R.id.transition_layout_save);
         if (var4 != null) {
            var0.setTag(R.id.transition_layout_save, null);
            var0.setLayoutTransition(var4);
         }
      }
   }
}
