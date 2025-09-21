package androidx.fragment.app;

import android.os.Build.VERSION;
import android.view.View;
import androidx.collection.ArrayMap;
import androidx.core.app.SharedElementCallback;
import java.util.ArrayList;

class FragmentTransition {
   static final FragmentTransitionImpl PLATFORM_IMPL;
   static final FragmentTransitionImpl SUPPORT_IMPL;

   static {
      FragmentTransitionCompat21 var0;
      if (VERSION.SDK_INT >= 21) {
         var0 = new FragmentTransitionCompat21();
      } else {
         var0 = null;
      }

      PLATFORM_IMPL = var0;
      SUPPORT_IMPL = resolveSupportImpl();
   }

   private FragmentTransition() {
   }

   static void callSharedElementStartEnd(Fragment var0, Fragment var1, boolean var2, ArrayMap<String, View> var3, boolean var4) {
      SharedElementCallback var8;
      if (var2) {
         var8 = var1.getEnterTransitionCallback();
      } else {
         var8 = var0.getEnterTransitionCallback();
      }

      if (var8 != null) {
         ArrayList var9 = new ArrayList();
         ArrayList var7 = new ArrayList();
         int var6 = 0;
         int var5;
         if (var3 == null) {
            var5 = 0;
         } else {
            var5 = var3.size();
         }

         while (var6 < var5) {
            var7.add((String)var3.keyAt(var6));
            var9.add((View)var3.valueAt(var6));
            var6++;
         }

         if (var4) {
            var8.onSharedElementStart(var7, var9, null);
         } else {
            var8.onSharedElementEnd(var7, var9, null);
         }
      }
   }

   static String findKeyForValue(ArrayMap<String, String> var0, String var1) {
      int var3 = var0.size();

      for (int var2 = 0; var2 < var3; var2++) {
         if (var1.equals(var0.valueAt(var2))) {
            return (String)var0.keyAt(var2);
         }
      }

      return null;
   }

   private static FragmentTransitionImpl resolveSupportImpl() {
      try {
         return (FragmentTransitionImpl)Class.forName("androidx.transition.FragmentTransitionSupport").getDeclaredConstructor().newInstance();
      } catch (Exception var1) {
         return null;
      }
   }

   static void retainValues(ArrayMap<String, String> var0, ArrayMap<String, View> var1) {
      for (int var2 = var0.size() - 1; var2 >= 0; var2--) {
         if (!var1.containsKey((String)var0.valueAt(var2))) {
            var0.removeAt(var2);
         }
      }
   }

   static void setViewVisibility(ArrayList<View> var0, int var1) {
      if (var0 != null) {
         for (int var2 = var0.size() - 1; var2 >= 0; var2--) {
            ((View)var0.get(var2)).setVisibility(var1);
         }
      }
   }

   static boolean supportsTransition() {
      boolean var0;
      if (PLATFORM_IMPL == null && SUPPORT_IMPL == null) {
         var0 = false;
      } else {
         var0 = true;
      }

      return var0;
   }
}
