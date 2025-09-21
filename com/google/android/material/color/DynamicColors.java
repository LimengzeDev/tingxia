package com.google.android.material.color;

import android.app.Activity;
import android.app.Application;
import android.app.Application.ActivityLifecycleCallbacks;
import android.content.Context;
import android.content.res.TypedArray;
import android.os.Build;
import android.os.Bundle;
import android.os.Build.VERSION;
import android.view.ContextThemeWrapper;
import com.google.android.material.R;
import java.lang.reflect.Method;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class DynamicColors {
   private static final DynamicColors.Precondition ALWAYS_ALLOW = new DynamicColors.Precondition() {
      @Override
      public boolean shouldApplyDynamicColors(Activity var1, int var2) {
         return true;
      }
   };
   private static final DynamicColors.DeviceSupportCondition DEFAULT_DEVICE_SUPPORT_CONDITION;
   private static final Map<String, DynamicColors.DeviceSupportCondition> DYNAMIC_COLOR_SUPPORTED_BRANDS;
   private static final Map<String, DynamicColors.DeviceSupportCondition> DYNAMIC_COLOR_SUPPORTED_MANUFACTURERS;
   private static final int[] DYNAMIC_COLOR_THEME_OVERLAY_ATTRIBUTE = new int[]{R.attr.dynamicColorThemeOverlay};
   private static final DynamicColors.DeviceSupportCondition SAMSUNG_DEVICE_SUPPORT_CONDITION;
   private static final int USE_DEFAULT_THEME_OVERLAY = 0;

   static {
      DynamicColors.DeviceSupportCondition var0 = new DynamicColors.DeviceSupportCondition() {
         @Override
         public boolean isSupported() {
            return true;
         }
      };
      DEFAULT_DEVICE_SUPPORT_CONDITION = var0;
      DynamicColors.DeviceSupportCondition var2 = new DynamicColors.DeviceSupportCondition() {
         private Long version;

         @Override
         public boolean isSupported() {
            Long var2 = this.version;
            boolean var1 = false;
            if (var2 == null) {
               try {
                  Method var4 = Build.class.getDeclaredMethod("getLong", String.class);
                  var4.setAccessible(true);
                  this.version = (Long)var4.invoke(null, "ro.build.version.oneui");
               } catch (Exception var3) {
                  this.version = -1L;
               }
            }

            if (this.version >= 40100L) {
               var1 = true;
            }

            return var1;
         }
      };
      SAMSUNG_DEVICE_SUPPORT_CONDITION = var2;
      HashMap var1 = new HashMap();
      var1.put("oppo", var0);
      var1.put("realme", var0);
      var1.put("oneplus", var0);
      var1.put("vivo", var0);
      var1.put("xiaomi", var0);
      var1.put("motorola", var0);
      var1.put("itel", var0);
      var1.put("tecno mobile limited", var0);
      var1.put("infinix mobility limited", var0);
      var1.put("hmd global", var0);
      var1.put("sharp", var0);
      var1.put("sony", var0);
      var1.put("tcl", var0);
      var1.put("lenovo", var0);
      var1.put("lge", var0);
      var1.put("google", var0);
      var1.put("robolectric", var0);
      var1.put("samsung", var2);
      DYNAMIC_COLOR_SUPPORTED_MANUFACTURERS = Collections.unmodifiableMap(var1);
      var1 = new HashMap();
      var1.put("asus", var0);
      var1.put("jio", var0);
      DYNAMIC_COLOR_SUPPORTED_BRANDS = Collections.unmodifiableMap(var1);
   }

   private DynamicColors() {
   }

   public static void applyIfAvailable(Activity var0) {
      applyIfAvailable(var0, 0);
   }

   public static void applyIfAvailable(Activity var0, int var1) {
      applyIfAvailable(var0, var1, ALWAYS_ALLOW);
   }

   private static void applyIfAvailable(Activity var0, int var1, DynamicColors.Precondition var2) {
      if (isDynamicColorAvailable()) {
         int var3 = var1;
         if (var1 == 0) {
            var3 = getDefaultThemeOverlay(var0);
         }

         if (var3 != 0 && var2.shouldApplyDynamicColors(var0, var3)) {
            var0.setTheme(var3);
         }
      }
   }

   public static void applyIfAvailable(Activity var0, DynamicColors.Precondition var1) {
      applyIfAvailable(var0, 0, var1);
   }

   public static void applyToActivitiesIfAvailable(Application var0) {
      applyToActivitiesIfAvailable(var0, 0);
   }

   public static void applyToActivitiesIfAvailable(Application var0, int var1) {
      applyToActivitiesIfAvailable(var0, var1, ALWAYS_ALLOW);
   }

   public static void applyToActivitiesIfAvailable(Application var0, int var1, DynamicColors.Precondition var2) {
      var0.registerActivityLifecycleCallbacks(new DynamicColors.DynamicColorsActivityLifecycleCallbacks(var1, var2));
   }

   public static void applyToActivitiesIfAvailable(Application var0, DynamicColors.Precondition var1) {
      applyToActivitiesIfAvailable(var0, 0, var1);
   }

   private static int getDefaultThemeOverlay(Context var0) {
      TypedArray var2 = var0.obtainStyledAttributes(DYNAMIC_COLOR_THEME_OVERLAY_ATTRIBUTE);
      int var1 = var2.getResourceId(0, 0);
      var2.recycle();
      return var1;
   }

   public static boolean isDynamicColorAvailable() {
      int var0 = VERSION.SDK_INT;
      boolean var2 = false;
      if (var0 < 31) {
         return false;
      } else {
         DynamicColors.DeviceSupportCondition var4 = DYNAMIC_COLOR_SUPPORTED_MANUFACTURERS.get(Build.MANUFACTURER.toLowerCase());
         DynamicColors.DeviceSupportCondition var3 = var4;
         if (var4 == null) {
            var3 = DYNAMIC_COLOR_SUPPORTED_BRANDS.get(Build.BRAND.toLowerCase());
         }

         boolean var1 = var2;
         if (var3 != null) {
            var1 = var2;
            if (var3.isSupported()) {
               var1 = true;
            }
         }

         return var1;
      }
   }

   public static Context wrapContextIfAvailable(Context var0) {
      return wrapContextIfAvailable(var0, 0);
   }

   public static Context wrapContextIfAvailable(Context var0, int var1) {
      if (!isDynamicColorAvailable()) {
         return (Context)var0;
      } else {
         int var2 = var1;
         if (var1 == 0) {
            var2 = getDefaultThemeOverlay((Context)var0);
         }

         if (var2 != 0) {
            var0 = new ContextThemeWrapper((Context)var0, var2);
         }

         return (Context)var0;
      }
   }

   private interface DeviceSupportCondition {
      boolean isSupported();
   }

   private static class DynamicColorsActivityLifecycleCallbacks implements ActivityLifecycleCallbacks {
      private final int dynamicColorThemeOverlay;
      private final DynamicColors.Precondition precondition;

      DynamicColorsActivityLifecycleCallbacks(int var1, DynamicColors.Precondition var2) {
         this.dynamicColorThemeOverlay = var1;
         this.precondition = var2;
      }

      public void onActivityCreated(Activity var1, Bundle var2) {
      }

      public void onActivityDestroyed(Activity var1) {
      }

      public void onActivityPaused(Activity var1) {
      }

      public void onActivityPreCreated(Activity var1, Bundle var2) {
         DynamicColors.applyIfAvailable(var1, this.dynamicColorThemeOverlay, this.precondition);
      }

      public void onActivityResumed(Activity var1) {
      }

      public void onActivitySaveInstanceState(Activity var1, Bundle var2) {
      }

      public void onActivityStarted(Activity var1) {
      }

      public void onActivityStopped(Activity var1) {
      }
   }

   public interface Precondition {
      boolean shouldApplyDynamicColors(Activity var1, int var2);
   }
}
