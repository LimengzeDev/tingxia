package com.luck.picture.lib.utils;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;

public class ActivityCompatHelper {
   private static final int MIN_FRAGMENT_COUNT = 1;

   public static boolean assertValidRequest(Context var0) {
      if (var0 instanceof Activity) {
         return isDestroy((Activity)var0) ^ true;
      } else {
         if (var0 instanceof ContextWrapper) {
            ContextWrapper var1 = (ContextWrapper)var0;
            if (var1.getBaseContext() instanceof Activity) {
               return isDestroy((Activity)var1.getBaseContext()) ^ true;
            }
         }

         return true;
      }
   }

   public static boolean checkFragmentNonExits(FragmentActivity var0, String var1) {
      boolean var3 = isDestroy(var0);
      boolean var2 = false;
      if (var3) {
         return false;
      } else {
         if (var0.getSupportFragmentManager().findFragmentByTag(var1) == null) {
            var2 = true;
         }

         return var2;
      }
   }

   public static boolean checkRootFragment(FragmentActivity var0) {
      boolean var2 = isDestroy(var0);
      boolean var1 = false;
      if (var2) {
         return false;
      } else {
         if (var0.getSupportFragmentManager().getBackStackEntryCount() == 1) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isDestroy(Activity var0) {
      boolean var2 = true;
      if (var0 == null) {
         return true;
      } else {
         boolean var1 = var2;
         if (!var0.isFinishing()) {
            if (var0.isDestroyed()) {
               var1 = var2;
            } else {
               var1 = false;
            }
         }

         return var1;
      }
   }
}
