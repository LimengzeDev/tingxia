package com.efs.sdk.base.core.config.a;

import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.content.SharedPreferences.OnSharedPreferenceChangeListener;
import com.efs.sdk.base.core.c.f;
import com.efs.sdk.base.core.config.GlobalEnvStruct;
import com.efs.sdk.base.core.controller.ControllerCenter;
import com.efs.sdk.base.core.util.Log;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import java.io.File;
import java.util.Map.Entry;

public final class e implements OnSharedPreferenceChangeListener {
   volatile SharedPreferences a;

   static boolean a() {
      GlobalEnvStruct var0 = ControllerCenter.getGlobalEnvStruct();
      File var1 = com.efs.sdk.base.core.util.a.b(var0.mAppContext, var0.getAppid());
      if (var1.exists()) {
         com.efs.sdk.base.core.util.b.b(var1);
         return true;
      } else {
         return false;
      }
   }

   static void b() {
      File var0 = com.efs.sdk.base.core.util.a.a(ControllerCenter.getGlobalEnvStruct().mAppContext, ControllerCenter.getGlobalEnvStruct().getAppid());
      if (var0.exists()) {
         var0.delete();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void d() {
      if (this.a == null) {
         Class<com.efs.sdk.base.core.c.b> var1 = com.efs.sdk.base.core.c.b.class;
         synchronized (var1){} // $VF: monitorenter 

         Throwable var10000;
         label104: {
            try {
               if (this.a == null) {
                  String var3 = ControllerCenter.getGlobalEnvStruct().getAppid();
                  StringBuilder var2 = new StringBuilder("config_");
                  var2.append(var3.toLowerCase());
                  String var16 = com.efs.sdk.base.core.util.c.b.a(var2.toString().getBytes());
                  this.a = SharedPreferencesUtils.getSharedPreferences(ControllerCenter.getGlobalEnvStruct().mAppContext, var16);
                  this.a.registerOnSharedPreferenceChangeListener(this);
               }
            } catch (Throwable var15) {
               var10000 = var15;
               boolean var10001 = false;
               break label104;
            }

            label101:
            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var14) {
               var10000 = var14;
               boolean var18 = false;
               break label101;
            }
         }

         while (true) {
            Throwable var17 = var10000;

            try {
               // $VF: monitorexit
               throw var17;
            } catch (Throwable var13) {
               var10000 = var13;
               boolean var19 = false;
               continue;
            }
         }
      }
   }

   final boolean a(b var1) {
      this.c();
      if (this.a == null) {
         return false;
      } else {
         Editor var2 = this.a.edit();
         var2.clear();
         var2.putInt("cver", var1.a);
         var2.putLong("last_refresh_time", System.currentTimeMillis());

         for (Entry var4 : var1.f.entrySet()) {
            var2.putString((String)var4.getKey(), (String)var4.getValue());
         }

         var2.apply();
         return true;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void c() {
      try {
         this.d();
      } catch (Throwable var3) {
         Log.e("efs.config", "init sharedpreferences error", var3);
         return;
      }
   }

   public final void onSharedPreferenceChanged(SharedPreferences var1, String var2) {
      if (!f.a.a().a()) {
         c.a().b();
      }
   }
}
