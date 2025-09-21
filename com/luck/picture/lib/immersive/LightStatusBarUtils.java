package com.luck.picture.lib.immersive;

import android.app.Activity;
import android.os.Build.VERSION;
import android.view.WindowManager.LayoutParams;
import java.lang.reflect.Field;
import java.lang.reflect.Method;

public class LightStatusBarUtils {
   private static void initStatusBarStyle(Activity var0, boolean var1, boolean var2) {
      if (VERSION.SDK_INT >= 16) {
         if (var1 && var2) {
            var0.getWindow().getDecorView().setSystemUiVisibility(256);
         } else if (!var1 && !var2) {
            var0.getWindow().getDecorView().setSystemUiVisibility(1280);
         } else if (!var1 && var2) {
            var0.getWindow().getDecorView().setSystemUiVisibility(1280);
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void setAndroidNativeLightStatusBar(Activity var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      if (var3) {
         try {
            var15 = var0.getWindow();
            if (VERSION.SDK_INT < 21) {
               return;
            }
         } catch (Exception var11) {
            boolean var10001 = false;
            return;
         }

         if (var1 && var2) {
            if (var4) {
               try {
                  if (VERSION.SDK_INT >= 23) {
                     var15.getDecorView().setSystemUiVisibility(8448);
                     return;
                  }
               } catch (Exception var6) {
                  boolean var21 = false;
                  return;
               }
            }

            try {
               var15.getDecorView().setSystemUiVisibility(256);
            } catch (Exception var5) {
               boolean var22 = false;
            }
         } else if (!var1 && !var2) {
            if (var4) {
               try {
                  if (VERSION.SDK_INT >= 23) {
                     var15.getDecorView().setSystemUiVisibility(9472);
                     return;
                  }
               } catch (Exception var8) {
                  boolean var19 = false;
                  return;
               }
            }

            try {
               var15.getDecorView().setSystemUiVisibility(1280);
            } catch (Exception var7) {
               boolean var20 = false;
            }
         } else {
            if (var1 || !var2) {
               return;
            }

            if (var4) {
               try {
                  if (VERSION.SDK_INT >= 23) {
                     var15.getDecorView().setSystemUiVisibility(9472);
                     return;
                  }
               } catch (Exception var10) {
                  boolean var17 = false;
                  return;
               }
            }

            try {
               var15.getDecorView().setSystemUiVisibility(1280);
            } catch (Exception var9) {
               boolean var18 = false;
            }
         }
      } else {
         try {
            var16 = var0.getWindow().getDecorView();
         } catch (Exception var14) {
            boolean var23 = false;
            return;
         }

         if (var4) {
            try {
               if (VERSION.SDK_INT >= 23) {
                  var16.setSystemUiVisibility(8192);
                  return;
               }
            } catch (Exception var13) {
               boolean var24 = false;
               return;
            }
         }

         try {
            var16.setSystemUiVisibility(0);
         } catch (Exception var12) {
            boolean var25 = false;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static boolean setFlymeLightStatusBar(Activity var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      boolean var9 = true;
      boolean var8 = true;
      boolean var19;
      if (var0 != null) {
         initStatusBarStyle(var0, var1, var2);

         label55: {
            label50: {
               label42: {
                  label51: {
                     int var5;
                     int var6;
                     Field var11;
                     LayoutParams var12;
                     try {
                        var12 = var0.getWindow().getAttributes();
                        Field var10 = LayoutParams.class.getDeclaredField("MEIZU_FLAG_DARK_STATUS_BAR_ICON");
                        var11 = LayoutParams.class.getDeclaredField("meizuFlags");
                        var10.setAccessible(true);
                        var11.setAccessible(true);
                        var6 = var10.getInt(null);
                        var5 = var11.getInt(var12);
                     } catch (Exception var15) {
                        boolean var10001 = false;
                        break label51;
                     }

                     if (var4) {
                        var5 = var6 | var5;
                     } else {
                        var5 = ~var6 & var5;
                     }

                     try {
                        var11.setInt(var12, var5);
                        var0.getWindow().setAttributes(var12);
                        break label42;
                     } catch (Exception var14) {
                        boolean var17 = false;
                     }
                  }

                  var19 = false;
                  break label50;
               }

               var19 = var9;

               try {
                  if (RomUtils.getFlymeVersion() < 7) {
                     return var19;
                  }

                  setAndroidNativeLightStatusBar(var0, var1, var2, var3, var4);
                  break label55;
               } catch (Exception var13) {
                  var19 = var8;
               }
            }

            setAndroidNativeLightStatusBar(var0, var1, var2, var3, var4);
            return var19;
         }

         var19 = var9;
      } else {
         var19 = false;
      }

      return var19;
   }

   public static void setLightStatusBar(Activity var0, boolean var1) {
      setLightStatusBar(var0, false, false, false, var1);
   }

   public static void setLightStatusBar(Activity var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      int var5 = RomUtils.getLightStatausBarAvailableRomType();
      if (var5 != 1) {
         if (var5 != 2) {
            if (var5 == 3) {
               setAndroidNativeLightStatusBar(var0, var1, var2, var3, var4);
            }
         } else {
            setFlymeLightStatusBar(var0, var1, var2, var3, var4);
         }
      } else if (RomUtils.getMIUIVersionCode() >= 7) {
         setAndroidNativeLightStatusBar(var0, var1, var2, var3, var4);
      } else {
         setMIUILightStatusBar(var0, var1, var2, var3, var4);
      }
   }

   public static void setLightStatusBarAboveAPI23(Activity var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      if (VERSION.SDK_INT >= 23) {
         setLightStatusBar(var0, var1, var2, var3, var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static boolean setMIUILightStatusBar(Activity var0, boolean var1, boolean var2, boolean var3, boolean var4) {
      initStatusBarStyle(var0, var1, var2);
      Class var8 = var0.getWindow().getClass();

      label28: {
         int var6;
         Method var11;
         try {
            Class var7 = Class.forName("android.view.MiuiWindowManager$LayoutParams");
            var6 = var7.getField("EXTRA_FLAG_STATUS_BAR_DARK_MODE").getInt(var7);
            var11 = var8.getMethod("setExtraFlags", int.class, int.class);
            var12 = var0.getWindow();
         } catch (Exception var10) {
            boolean var10001 = false;
            break label28;
         }

         int var5;
         if (var4) {
            var5 = var6;
         } else {
            var5 = 0;
         }

         try {
            var11.invoke(var12, var5, var6);
            return true;
         } catch (Exception var9) {
            boolean var13 = false;
         }
      }

      setAndroidNativeLightStatusBar(var0, var1, var2, var3, var4);
      return false;
   }
}
