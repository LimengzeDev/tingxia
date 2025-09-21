package com.yalantis.ucrop.statusbar;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout.LayoutParams;
import androidx.appcompat.app.AppCompatActivity;
import com.yalantis.ucrop.util.DensityUtil;

public class ImmersiveManager {
   private static final String TAG_FAKE_STATUS_BAR_VIEW = "TAG_FAKE_STATUS_BAR_VIEW";
   private static final String TAG_MARGIN_ADDED = "TAG_MARGIN_ADDED";

   public static void immersiveAboveAPI23(AppCompatActivity var0, int var1, int var2, boolean var3) {
      immersiveAboveAPI23(var0, false, false, var1, var2, var3);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static void immersiveAboveAPI23(AppCompatActivity var0, boolean var1, boolean var2, int var3, int var4, boolean var5) {
      Exception var10000;
      label117: {
         Window var8;
         label127: {
            try {
               var8 = var0.getWindow();
               if (VERSION.SDK_INT < 21) {
                  break label127;
               }
            } catch (Exception var20) {
               var10000 = var20;
               boolean var10001 = false;
               break label117;
            }

            boolean var6 = false;
            boolean var7 = true;
            if (var1 && var2) {
               try {
                  var8.clearFlags(201326592);
               } catch (Exception var18) {
                  var10000 = var18;
                  boolean var31 = false;
                  break label117;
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
                  boolean var32 = false;
                  break label117;
               }
            } else {
               label105:
               if (!var1 && !var2) {
                  label101: {
                     try {
                        if (VERSION.SDK_INT >= 23) {
                           break label101;
                        }
                     } catch (Exception var19) {
                        var10000 = var19;
                        boolean var27 = false;
                        break label117;
                     }

                     if (var5) {
                        try {
                           initBarBelowLOLLIPOP(var0);
                           break label105;
                        } catch (Exception var16) {
                           var10000 = var16;
                           boolean var28 = false;
                           break label117;
                        }
                     }
                  }

                  try {
                     var8.requestFeature(1);
                     var8.clearFlags(201326592);
                  } catch (Exception var15) {
                     var10000 = var15;
                     boolean var29 = false;
                     break label117;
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
                     boolean var30 = false;
                     break label117;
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
                     boolean var25 = false;
                     break label117;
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
                     boolean var26 = false;
                     break label117;
                  }
               }
            }

            try {
               var8.setStatusBarColor(var3);
               var8.setNavigationBarColor(var4);
               return;
            } catch (Exception var11) {
               var10000 = var11;
               boolean var33 = false;
               break label117;
            }
         }

         if (var5) {
            try {
               initBarBelowLOLLIPOP(var0);
               return;
            } catch (Exception var9) {
               var10000 = var9;
               boolean var34 = false;
            }
         } else {
            try {
               var8.setFlags(67108864, 67108864);
               return;
            } catch (Exception var10) {
               var10000 = var10;
               boolean var35 = false;
            }
         }
      }

      Exception var21 = var10000;
      var21.printStackTrace();
   }

   private static void initBarBelowLOLLIPOP(Activity var0) {
      var0.getWindow().addFlags(67108864);
      setupStatusBarView(var0);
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
}
