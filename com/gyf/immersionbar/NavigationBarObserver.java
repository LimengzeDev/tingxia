package com.gyf.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.provider.Settings.Global;
import android.provider.Settings.Secure;
import android.provider.Settings.System;
import java.util.ArrayList;
import java.util.Iterator;

final class NavigationBarObserver extends ContentObserver {
   private Application mApplication;
   private boolean mIsRegister = false;
   private ArrayList<OnNavigationBarListener> mListeners;

   private NavigationBarObserver() {
      super(new Handler(Looper.getMainLooper()));
   }

   static NavigationBarObserver getInstance() {
      return NavigationBarObserver.NavigationBarObserverInstance.INSTANCE;
   }

   void addOnNavigationBarListener(OnNavigationBarListener var1) {
      if (var1 != null) {
         if (this.mListeners == null) {
            this.mListeners = new ArrayList<>();
         }

         if (!this.mListeners.contains(var1)) {
            this.mListeners.add(var1);
         }
      }
   }

   public void onChange(boolean var1) {
      super.onChange(var1);
      ArrayList var3 = this.mListeners;
      if (var3 != null && !var3.isEmpty()) {
         label24: {
            var7 = GestureUtils.getGestureBean(this.mApplication);
            var1 = var7.isGesture;
            boolean var2 = false;
            if (var1) {
               var1 = var2;
               if (!var7.checkNavigation) {
                  break label24;
               }

               var1 = var2;
               if (BarConfig.getNavigationBarHeightInternal(this.mApplication) <= 0) {
                  break label24;
               }
            }

            var1 = true;
         }

         Iterator var4 = this.mListeners.iterator();

         while (var4.hasNext()) {
            ((OnNavigationBarListener)var4.next()).onNavigationBarChange(var1, var7.type);
         }
      }
   }

   void register(Application var1) {
      this.mApplication = var1;
      if (VERSION.SDK_INT >= 17) {
         var1 = this.mApplication;
         if (var1 != null && var1.getContentResolver() != null && !this.mIsRegister) {
            Uri var3;
            Uri var4;
            label83: {
               boolean var2 = OSUtils.isHuaWei();
               Object var5 = null;
               Uri var7;
               if (!var2 && !OSUtils.isEMUI()) {
                  if (OSUtils.isXiaoMi() || OSUtils.isMIUI()) {
                     var4 = Global.getUriFor("force_fsg_nav_bar");
                     var8 = Global.getUriFor("hide_gesture_line");
                     var3 = null;
                     break label83;
                  }

                  if (OSUtils.isVivo() || OSUtils.isFuntouchOrOriginOs()) {
                     var7 = Secure.getUriFor("navigation_gesture_on");
                  } else if (OSUtils.isOppo() || OSUtils.isColorOs()) {
                     var7 = Secure.getUriFor("hide_navigationbar_enable");
                  } else if (OSUtils.isSamsung()) {
                     if (Global.getInt(this.mApplication.getContentResolver(), "navigationbar_hide_bar_enabled", -1) == -1) {
                        var4 = Global.getUriFor("navigation_bar_gesture_while_hidden");
                        var8 = Global.getUriFor("navigation_bar_gesture_detail_type");
                        var3 = Global.getUriFor("navigation_bar_gesture_hint");
                        break label83;
                     }

                     var7 = Global.getUriFor("navigationbar_hide_bar_enabled");
                  } else {
                     var7 = Secure.getUriFor("navigation_mode");
                  }
               } else if (!OSUtils.isEMUI3_x() && VERSION.SDK_INT >= 21) {
                  var7 = Global.getUriFor("navigationbar_is_min");
               } else {
                  var7 = System.getUriFor("navigationbar_is_min");
               }

               var3 = null;
               var4 = var7;
               var8 = (Uri)var5;
            }

            if (var4 != null) {
               this.mApplication.getContentResolver().registerContentObserver(var4, true, this);
               this.mIsRegister = true;
            }

            if (var8 != null) {
               this.mApplication.getContentResolver().registerContentObserver(var8, true, this);
            }

            if (var3 != null) {
               this.mApplication.getContentResolver().registerContentObserver(var3, true, this);
            }
         }
      }
   }

   void removeOnNavigationBarListener(OnNavigationBarListener var1) {
      if (var1 != null) {
         ArrayList var2 = this.mListeners;
         if (var2 != null) {
            var2.remove(var1);
         }
      }
   }

   private static class NavigationBarObserverInstance {
      private static final NavigationBarObserver INSTANCE = new NavigationBarObserver();
   }
}
