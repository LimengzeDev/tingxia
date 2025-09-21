package com.gyf.immersionbar;

import android.app.Application;
import android.database.ContentObserver;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Build.VERSION;
import android.provider.Settings.System;
import java.util.ArrayList;

final class EMUI3NavigationBarObserver extends ContentObserver {
   private Application mApplication;
   private ArrayList<ImmersionCallback> mCallbacks;
   private Boolean mIsRegister = false;

   private EMUI3NavigationBarObserver() {
      super(new Handler(Looper.getMainLooper()));
   }

   static EMUI3NavigationBarObserver getInstance() {
      return EMUI3NavigationBarObserver.NavigationBarObserverInstance.INSTANCE;
   }

   void addOnNavigationBarListener(ImmersionCallback var1) {
      if (var1 != null) {
         if (this.mCallbacks == null) {
            this.mCallbacks = new ArrayList<>();
         }

         if (!this.mCallbacks.contains(var1)) {
            this.mCallbacks.add(var1);
         }
      }
   }

   public void onChange(boolean var1) {
      super.onChange(var1);
      if (VERSION.SDK_INT >= 17) {
         Application var3 = this.mApplication;
         if (var3 != null && var3.getContentResolver() != null) {
            ArrayList var7 = this.mCallbacks;
            if (var7 != null && !var7.isEmpty()) {
               int var2 = System.getInt(this.mApplication.getContentResolver(), "navigationbar_is_min", 0);
               NavigationBarType var8 = NavigationBarType.CLASSIC;
               if (var2 == 1) {
                  var8 = NavigationBarType.GESTURES;
               }

               for (ImmersionCallback var5 : this.mCallbacks) {
                  if (var2 == 0) {
                     var1 = true;
                  } else {
                     var1 = false;
                  }

                  var5.onNavigationBarChange(var1, var8);
               }
            }
         }
      }
   }

   void register(Application var1) {
      this.mApplication = var1;
      if (VERSION.SDK_INT >= 17) {
         var1 = this.mApplication;
         if (var1 != null && var1.getContentResolver() != null && !this.mIsRegister) {
            Uri var3 = System.getUriFor("navigationbar_is_min");
            if (var3 != null) {
               this.mApplication.getContentResolver().registerContentObserver(var3, true, this);
               this.mIsRegister = true;
            }
         }
      }
   }

   void removeOnNavigationBarListener(ImmersionCallback var1) {
      if (var1 != null) {
         ArrayList var2 = this.mCallbacks;
         if (var2 != null) {
            var2.remove(var1);
         }
      }
   }

   private static class NavigationBarObserverInstance {
      private static final EMUI3NavigationBarObserver INSTANCE = new EMUI3NavigationBarObserver();
   }
}
