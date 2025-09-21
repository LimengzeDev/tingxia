package com.gyf.immersionbar;

import android.app.Activity;
import android.content.Context;
import android.os.Build.VERSION;
import android.util.TypedValue;
import android.view.DisplayCutout;
import android.view.View;
import android.view.WindowInsets;
import java.lang.reflect.InvocationTargetException;

public class NotchUtils {
   private static final String NOTCH_HUA_WEI = "com.huawei.android.util.HwNotchSizeUtil";
   private static final String NOTCH_LENOVO = "config_screen_has_notch";
   private static final String NOTCH_MEIZU = "flyme.config.FlymeFeature";
   private static final String NOTCH_OPPO = "com.oppo.feature.screen.heteromorphism";
   private static final String NOTCH_VIVO = "android.util.FtFeature";
   private static final String NOTCH_XIAO_MI = "ro.miui.notch";
   private static final String SYSTEM_PROPERTIES = "android.os.SystemProperties";

   private static int dp2px(Context var0, int var1) {
      return (int)TypedValue.applyDimension(1, (float)var1, var0.getResources().getDisplayMetrics());
   }

   private static DisplayCutout getDisplayCutout(Activity var0) {
      return getDisplayCutout(var0.getWindow().getDecorView());
   }

   private static DisplayCutout getDisplayCutout(View var0) {
      if (VERSION.SDK_INT >= 28 && var0 != null) {
         WindowInsets var1 = var0.getRootWindowInsets();
         if (var1 != null) {
            return var1.getDisplayCutout();
         }
      }

      return null;
   }

   private static int[] getHuaWeiNotchSize(Context var0) {
      try {
         Class var2 = var0.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
         return (int[])var2.getMethod("getNotchSize").invoke(var2);
      } catch (NoSuchMethodException | Exception | ClassNotFoundException var1) {
         return new int[]{0, 0};
      }
   }

   private static int getLenovoNotchHeight(Context var0) {
      int var1 = var0.getResources().getIdentifier("notch_h", "dimen", "android");
      return var1 > 0 ? var0.getResources().getDimensionPixelSize(var1) : 0;
   }

   private static int getMeizuNotchHeight(Context var0) {
      int var1 = var0.getResources().getIdentifier("fringe_height", "dimen", "android");
      if (var1 > 0) {
         var1 = var0.getResources().getDimensionPixelSize(var1);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public static int getNotchHeight(Activity var0) {
      boolean var4 = hasNotchScreen(var0);
      int var1 = 0;
      if (!var4) {
         return 0;
      } else {
         int var2 = ImmersionBar.getStatusBarHeight(var0);
         DisplayCutout var5 = getDisplayCutout(var0);
         if (VERSION.SDK_INT >= 28 && var5 != null) {
            if (var0.getResources().getConfiguration().orientation == 1) {
               var1 = var5.getSafeInsetTop();
            } else if (var5.getSafeInsetLeft() == 0) {
               var1 = var5.getSafeInsetRight();
            } else {
               var1 = var5.getSafeInsetLeft();
            }
         } else {
            if (hasNotchAtXiaoMi(var0)) {
               var1 = getXiaoMiNotchHeight(var0);
            }

            if (hasNotchAtHuaWei(var0)) {
               var1 = getHuaWeiNotchSize(var0)[1];
            }

            if (hasNotchAtVIVO(var0)) {
               int var3 = dp2px(var0, 32);
               var1 = var3;
               if (var3 < var2) {
                  var1 = var2;
               }
            }

            if (hasNotchAtOPPO(var0)) {
               if (80 < var2) {
                  var1 = var2;
               } else {
                  var1 = 80;
               }
            }

            if (hasNotchAtLenovo(var0)) {
               var1 = getLenovoNotchHeight(var0);
            }

            if (hasNotchAtMeiZu()) {
               var1 = getMeizuNotchHeight(var0);
            }
         }

         return var1;
      }
   }

   public static void getNotchHeight(Activity var0, NotchCallback var1) {
      var0.getWindow().getDecorView().post(new Runnable(var1, var0) {
         final Activity val$activity;
         final NotchCallback val$callback;

         {
            this.val$callback = var1;
            this.val$activity = var2;
         }

         @Override
         public void run() {
            NotchCallback var1 = this.val$callback;
            if (var1 != null) {
               var1.onNotchHeight(NotchUtils.getNotchHeight(this.val$activity));
            }
         }
      });
   }

   private static int getXiaoMiNotchHeight(Context var0) {
      int var1 = var0.getResources().getIdentifier("notch_height", "dimen", "android");
      return var1 > 0 ? var0.getResources().getDimensionPixelSize(var1) : 0;
   }

   private static boolean hasNotchAtAndroidP(Activity var0) {
      boolean var1;
      if (getDisplayCutout(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean hasNotchAtAndroidP(View var0) {
      boolean var1;
      if (getDisplayCutout(var0) != null) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean hasNotchAtHuaWei(Context var0) {
      boolean var3 = OSUtils.isHuaWei();
      boolean var2 = false;
      boolean var1 = var2;
      if (var3) {
         try {
            Class var5 = var0.getClassLoader().loadClass("com.huawei.android.util.HwNotchSizeUtil");
            var1 = (Boolean)var5.getMethod("hasNotchInScreen").invoke(var5);
         } catch (NoSuchMethodException | Exception | ClassNotFoundException var4) {
            var1 = var2;
         }
      }

      return var1;
   }

   private static boolean hasNotchAtLenovo(Context var0) {
      if (OSUtils.isLenovo()) {
         int var1 = var0.getResources().getIdentifier("config_screen_has_notch", "bool", "android");
         if (var1 > 0) {
            return var0.getResources().getBoolean(var1);
         }
      }

      return false;
   }

   private static boolean hasNotchAtMeiZu() {
      if (OSUtils.isMeizu()) {
         try {
            return (Boolean)Class.forName("flyme.config.FlymeFeature").getDeclaredField("IS_FRINGE_DEVICE").get(null);
         } catch (Exception var2) {
         }
      }

      return false;
   }

   private static boolean hasNotchAtOPPO(Context var0) {
      if (OSUtils.isOppo()) {
         try {
            return var0.getPackageManager().hasSystemFeature("com.oppo.feature.screen.heteromorphism");
         } catch (Exception var2) {
         }
      }

      return false;
   }

   private static boolean hasNotchAtVIVO(Context var0) {
      boolean var3 = OSUtils.isVivo();
      boolean var2 = false;
      boolean var1 = var2;
      if (var3) {
         try {
            Class var5 = var0.getClassLoader().loadClass("android.util.FtFeature");
            var1 = (Boolean)var5.getMethod("isFeatureSupport", int.class).invoke(var5, 32);
         } catch (NoSuchMethodException | Exception | ClassNotFoundException var4) {
            var1 = var2;
         }
      }

      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static boolean hasNotchAtXiaoMi(Context var0) {
      int var1;
      boolean var2;
      label33: {
         boolean var3 = OSUtils.isXiaoMi();
         var2 = true;
         label32:
         if (var3) {
            try {
               Class var6 = var0.getClassLoader().loadClass("android.os.SystemProperties");
               var7 = var6.getMethod("getInt", String.class, int.class).invoke(var6, "ro.miui.notch", 0);
            } catch (IllegalAccessException | InvocationTargetException | ClassNotFoundException | NoSuchMethodException var5) {
               boolean var10001 = false;
               break label32;
            }

            if (var7 != null) {
               try {
                  var1 = (Integer)var7;
                  break label33;
               } catch (IllegalAccessException | InvocationTargetException | ClassNotFoundException | NoSuchMethodException var4) {
                  boolean var8 = false;
               }
            }
         }

         var1 = 0;
      }

      if (var1 != 1) {
         var2 = false;
      }

      return var2;
   }

   public static boolean hasNotchScreen(Activity var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 != null) {
         if (VERSION.SDK_INT >= 28) {
            return hasNotchAtAndroidP(var0);
         }

         if (!hasNotchAtXiaoMi(var0)
            && !hasNotchAtHuaWei(var0)
            && !hasNotchAtOPPO(var0)
            && !hasNotchAtVIVO(var0)
            && !hasNotchAtLenovo(var0)
            && !hasNotchAtMeiZu()) {
            return var2;
         }

         var1 = true;
      }

      return var1;
   }

   public static boolean hasNotchScreen(View var0) {
      boolean var2 = false;
      boolean var1 = var2;
      if (var0 != null) {
         if (VERSION.SDK_INT >= 28) {
            return hasNotchAtAndroidP(var0);
         }

         if (!hasNotchAtXiaoMi(var0.getContext())
            && !hasNotchAtHuaWei(var0.getContext())
            && !hasNotchAtOPPO(var0.getContext())
            && !hasNotchAtVIVO(var0.getContext())) {
            return var2;
         }

         var1 = true;
      }

      return var1;
   }
}
