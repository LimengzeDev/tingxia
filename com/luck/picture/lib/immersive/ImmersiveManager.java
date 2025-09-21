package com.luck.picture.lib.immersive;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout.LayoutParams;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.view.ViewCompat;
import com.luck.picture.lib.utils.DensityUtil;

public class ImmersiveManager {
   private static final String TAG_FAKE_STATUS_BAR_VIEW = "TAG_FAKE_STATUS_BAR_VIEW";
   private static final String TAG_MARGIN_ADDED = "TAG_MARGIN_ADDED";
   private static final String TAG_NAVIGATION_BAR_VIEW = "TAG_NAVIGATION_BAR_VIEW";

   public static void immersiveAboveAPI23(AppCompatActivity var0, int var1, int var2, boolean var3) {
      immersiveAboveAPI23(var0, false, false, var1, var2, var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void immersiveAboveAPI23(AppCompatActivity var0, boolean var1, boolean var2, int var3, int var4, boolean var5) {
      Exception var10000;
      label128: {
         Window var8;
         label138: {
            try {
               var8 = var0.getWindow();
               if (VERSION.SDK_INT >= 19 && VERSION.SDK_INT < 21) {
                  break label138;
               }
            } catch (Exception var21) {
               var10000 = var21;
               boolean var10001 = false;
               break label128;
            }

            try {
               if (VERSION.SDK_INT < 21) {
                  return;
               }
            } catch (Exception var20) {
               var10000 = var20;
               boolean var26 = false;
               break label128;
            }

            boolean var6 = false;
            boolean var7 = true;
            if (var1 && var2) {
               try {
                  var8.clearFlags(201326592);
               } catch (Exception var18) {
                  var10000 = var18;
                  boolean var33 = false;
                  break label128;
               }

               var1 = var6;
               if (var3 == 0) {
                  var1 = true;
               }

               try {
                  LightStatusBarUtils.setLightStatusBar(var0, true, true, var1, var5);
                  var8.addFlags(Integer.MIN_VALUE);
               } catch (Exception var17) {
                  var10000 = var17;
                  boolean var34 = false;
                  break label128;
               }
            } else {
               label110:
               if (!var1 && !var2) {
                  label106: {
                     try {
                        if (VERSION.SDK_INT >= 23) {
                           break label106;
                        }
                     } catch (Exception var19) {
                        var10000 = var19;
                        boolean var29 = false;
                        break label128;
                     }

                     if (var5) {
                        try {
                           initBarBelowLOLLIPOP(var0);
                           break label110;
                        } catch (Exception var16) {
                           var10000 = var16;
                           boolean var30 = false;
                           break label128;
                        }
                     }
                  }

                  try {
                     var8.requestFeature(1);
                     var8.clearFlags(201326592);
                  } catch (Exception var15) {
                     var10000 = var15;
                     boolean var31 = false;
                     break label128;
                  }

                  if (var3 == 0) {
                     var1 = var7;
                  } else {
                     var1 = false;
                  }

                  try {
                     LightStatusBarUtils.setLightStatusBar(var0, false, false, var1, var5);
                     var8.addFlags(Integer.MIN_VALUE);
                  } catch (Exception var14) {
                     var10000 = var14;
                     boolean var32 = false;
                     break label128;
                  }
               } else {
                  if (var1) {
                     return;
                  }

                  try {
                     var8.requestFeature(1);
                     var8.clearFlags(201326592);
                  } catch (Exception var13) {
                     var10000 = var13;
                     boolean var27 = false;
                     break label128;
                  }

                  if (var3 == 0) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  try {
                     LightStatusBarUtils.setLightStatusBar(var0, false, true, var1, var5);
                     var8.addFlags(Integer.MIN_VALUE);
                  } catch (Exception var12) {
                     var10000 = var12;
                     boolean var28 = false;
                     break label128;
                  }
               }
            }

            try {
               var8.setStatusBarColor(var3);
               var8.setNavigationBarColor(var4);
               return;
            } catch (Exception var11) {
               var10000 = var11;
               boolean var35 = false;
               break label128;
            }
         }

         if (var5) {
            try {
               initBarBelowLOLLIPOP(var0);
               return;
            } catch (Exception var9) {
               var10000 = var9;
               boolean var36 = false;
            }
         } else {
            try {
               var8.setFlags(67108864, 67108864);
               return;
            } catch (Exception var10) {
               var10000 = var10;
               boolean var37 = false;
            }
         }
      }

      Exception var22 = var10000;
      var22.printStackTrace();
   }

   private static void initBarBelowLOLLIPOP(Activity var0) {
      Window var1 = var0.getWindow();
      var1.addFlags(67108864);
      setupStatusBarView(var0);
      if (DensityUtil.isNavBarVisible(var0)) {
         var1.addFlags(134217728);
         setupNavBarView(var0);
      }
   }

   private static void setupNavBarView(Activity var0) {
      Window var3 = var0.getWindow();
      View var2 = var3.getDecorView().findViewWithTag("TAG_NAVIGATION_BAR_VIEW");
      View var1 = var2;
      if (var2 == null) {
         var1 = new View(var0);
         var1.setTag("TAG_NAVIGATION_BAR_VIEW");
         ((ViewGroup)var3.getDecorView()).addView(var1);
      }

      LayoutParams var4;
      if (DensityUtil.isNavigationAtBottom(var0)) {
         var4 = new LayoutParams(-1, DensityUtil.getNavigationBarHeight(var0));
         var4.gravity = 80;
      } else {
         var4 = new LayoutParams(DensityUtil.getNavigationBarWidth(var0), -1);
         var4.gravity = 8388613;
      }

      var1.setLayoutParams(var4);
      var1.setBackgroundColor(0);
      var1.setVisibility(0);
   }

   private static void setupStatusBarView(Activity var0) {
      Window var3 = var0.getWindow();
      View var2 = var3.getDecorView().findViewWithTag("TAG_FAKE_STATUS_BAR_VIEW");
      View var1 = var2;
      if (var2 == null) {
         var1 = new View(var0);
         LayoutParams var4 = new LayoutParams(-1, DensityUtil.getStatusBarHeight(var0));
         var4.gravity = 48;
         var1.setLayoutParams(var4);
         var1.setVisibility(0);
         var1.setTag("TAG_MARGIN_ADDED");
         ((ViewGroup)var3.getDecorView()).addView(var1);
      }

      var1.setBackgroundColor(0);
   }

   public static void translucentStatusBar(Activity var0, boolean var1) {
      Window var2 = var0.getWindow();
      var2.addFlags(Integer.MIN_VALUE);
      var2.clearFlags(67108864);
      var2.setStatusBarColor(0);
      View var3 = var2.getDecorView();
      if (VERSION.SDK_INT >= 23) {
         if (var1) {
            var3.setSystemUiVisibility(9472);
         } else {
            var2.getDecorView().setSystemUiVisibility(1280);
         }
      } else if (var1) {
         initBarBelowLOLLIPOP(var0);
      } else {
         var2.getDecorView().setSystemUiVisibility(1280);
      }

      View var4 = ((ViewGroup)var2.findViewById(16908290)).getChildAt(0);
      if (var4 != null) {
         var4.setFitsSystemWindows(false);
         ViewCompat.requestApplyInsets(var4);
      }
   }
}
