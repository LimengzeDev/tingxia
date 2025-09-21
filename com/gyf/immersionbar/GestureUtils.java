package com.gyf.immersionbar;

import android.content.ContentResolver;
import android.content.Context;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.provider.Settings.Secure;
import android.provider.Settings.System;

class GestureUtils {
   public static GestureUtils.GestureBean getGestureBean(Context var0) {
      GestureUtils.GestureBean var8 = new GestureUtils.GestureBean();
      if (VERSION.SDK_INT >= 17 && var0 != null && var0.getContentResolver() != null) {
         int var1;
         boolean var4;
         boolean var5;
         boolean var6;
         ContentResolver var9;
         boolean var17;
         label147: {
            label168: {
               label144: {
                  NavigationBarType var7;
                  label165: {
                     var9 = var0.getContentResolver();
                     var10 = NavigationBarType.UNKNOWN;
                     var17 = OSUtils.isHuaWei();
                     var6 = false;
                     var5 = true;
                     if (!var17 && !OSUtils.isEMUI()) {
                        if (OSUtils.isXiaoMi() || OSUtils.isMIUI()) {
                           int var16 = Global.getInt(var9, "force_fsg_nav_bar", -1);
                           if (var16 == 0) {
                              var10 = NavigationBarType.CLASSIC;
                              var1 = var16;
                              break label144;
                           }

                           var1 = var16;
                           if (var16 != 1) {
                              break label144;
                           }

                           var7 = NavigationBarType.GESTURES;
                           var10 = var7;
                           var1 = var16;
                           if (Global.getInt(var9, "hide_gesture_line", -1) != 1) {
                              var1 = var16;
                              break label165;
                           }
                        } else if (OSUtils.isVivo() || OSUtils.isFuntouchOrOriginOs()) {
                           int var15 = Secure.getInt(var9, "navigation_gesture_on", -1);
                           if (var15 == 0) {
                              var10 = NavigationBarType.CLASSIC;
                              var1 = var15;
                              break label144;
                           }

                           if (var15 == 1) {
                              var10 = NavigationBarType.GESTURES_THREE_STAGE;
                              var1 = var15;
                           } else {
                              var1 = var15;
                              if (var15 != 2) {
                                 break label144;
                              }

                              var10 = NavigationBarType.GESTURES;
                              var1 = var15;
                           }
                        } else if (!OSUtils.isOppo() && !OSUtils.isColorOs()) {
                           if (!OSUtils.isSamsung()) {
                              var1 = -1;
                              break label144;
                           }

                           int var13 = Global.getInt(var9, "navigation_bar_gesture_while_hidden", -1);
                           if (var13 != -1) {
                              if (var13 == 0) {
                                 var10 = NavigationBarType.CLASSIC;
                                 var1 = var13;
                                 break label144;
                              }

                              var1 = var13;
                              if (var13 != 1) {
                                 break label144;
                              }

                              if (Global.getInt(var9, "navigation_bar_gesture_detail_type", 1) == 1) {
                                 var7 = NavigationBarType.GESTURES;
                              } else {
                                 var7 = NavigationBarType.GESTURES_THREE_STAGE;
                              }

                              var10 = var7;
                              var1 = var13;
                              if (Global.getInt(var9, "navigation_bar_gesture_hint", 1) == 1) {
                                 var1 = var13;
                                 break label165;
                              }
                           } else {
                              var13 = Global.getInt(var9, "navigationbar_hide_bar_enabled", -1);
                              if (var13 == 0) {
                                 var10 = NavigationBarType.CLASSIC;
                                 var1 = var13;
                                 break label144;
                              }

                              var1 = var13;
                              if (var13 != 1) {
                                 break label144;
                              }

                              var10 = NavigationBarType.GESTURES;
                              var1 = var13;
                           }
                        } else {
                           int var12 = Secure.getInt(var9, "hide_navigationbar_enable", -1);
                           if (var12 == 0) {
                              var10 = NavigationBarType.CLASSIC;
                              var1 = var12;
                              break label144;
                           }

                           if (var12 != 1 && var12 != 2) {
                              var1 = var12;
                              if (var12 != 3) {
                                 break label144;
                              }
                           }

                           var10 = NavigationBarType.GESTURES;
                           var1 = var12;
                        }
                     } else {
                        int var2;
                        if (!OSUtils.isEMUI3_x() && VERSION.SDK_INT >= 21) {
                           var2 = Global.getInt(var9, "navigationbar_is_min", -1);
                        } else {
                           var2 = System.getInt(var9, "navigationbar_is_min", -1);
                        }

                        if (var2 == 0) {
                           var10 = NavigationBarType.CLASSIC;
                           var1 = var2;
                           break label144;
                        }

                        var1 = var2;
                        if (var2 != 1) {
                           break label144;
                        }

                        var10 = NavigationBarType.GESTURES;
                        var1 = var2;
                     }

                     var17 = false;
                     break label168;
                  }

                  var17 = true;
                  var10 = var7;
                  break label168;
               }

               var17 = false;
               var4 = false;
               break label147;
            }

            var4 = true;
         }

         label85: {
            label84: {
               if (var1 == -1) {
                  var1 = Secure.getInt(var9, "navigation_mode", -1);
                  if (var1 == 0) {
                     var10 = NavigationBarType.CLASSIC;
                     break label84;
                  }

                  if (var1 == 1) {
                     var10 = NavigationBarType.DOUBLE;
                     break label84;
                  }

                  if (var1 == 2) {
                     var10 = NavigationBarType.GESTURES;
                     var17 = true;
                     var4 = var5;
                     break label85;
                  }
               }

               var17 = var4;
               var4 = var17;
               break label85;
            }

            var4 = var17;
            var17 = var6;
         }

         var8.isGesture = var17;
         var8.checkNavigation = var4;
         var8.type = var10;
      }

      return var8;
   }

   static class GestureBean {
      public boolean checkNavigation;
      public boolean isGesture = false;
      public NavigationBarType type;

      GestureBean() {
         this.checkNavigation = false;
      }

      @Override
      public String toString() {
         StringBuilder var1 = new StringBuilder();
         var1.append("GestureBean{isGesture=");
         var1.append(this.isGesture);
         var1.append(", checkNavigation=");
         var1.append(this.checkNavigation);
         var1.append(", type=");
         var1.append(this.type);
         var1.append('}');
         return var1.toString();
      }
   }
}
