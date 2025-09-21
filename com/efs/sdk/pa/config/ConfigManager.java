package com.efs.sdk.pa.config;

import android.content.Context;
import android.content.SharedPreferences;
import android.content.SharedPreferences.Editor;
import android.util.Log;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.newsharedpreferences.SharedPreferencesUtils;
import com.efs.sdk.base.observer.IConfigCallback;
import java.util.Map;
import java.util.Random;

public class ConfigManager {
   private static final int A_DAY = 86400000;
   public static final String FLAG_PA_CHECK_IN_STATE = "8f2f54c08600aa25915617fa1371441b";
   public static final String FLAG_PA_FORE_CHECK_TIME = "03f870871950c148387b251894ed3e88";
   private static final int MAX_ANR_STATS_COUNT = 50;
   private static final int MAX_ANR_TRACE_RATE = 100;
   private static final String MODEL_SP = "paconfig";
   public static final String PA_LEVEL = "pa_level";
   private static final String STATS_ANR_LOG_COUNT = "apm_anr_count";
   private final String APM_PATRACE_SWITCH_RATE_CURRENT;
   private final String APM_PATRACE_SWITCH_RATE_LAST;
   private final int DEF_CLOSE_RATE;
   private final String TAG = "WpkPaConfig";
   private boolean mCheckIn;
   private int mCurrentRate;
   private IEfsReporter mEfsReporter;
   private int mLastRate;
   private PackageLevel mPackageLevel;
   private SharedPreferences mSharedPreferences;

   public ConfigManager(Context var1, PackageLevel var2, IEfsReporter var3, boolean var4) {
      this.APM_PATRACE_SWITCH_RATE_LAST = "apm_patrace_switch_rate_last";
      this.APM_PATRACE_SWITCH_RATE_CURRENT = "apm_patrace_switch_rate";
      boolean var5 = false;
      this.DEF_CLOSE_RATE = 0;
      this.mCheckIn = false;
      this.mPackageLevel = var2;
      this.mEfsReporter = var3;
      this.mSharedPreferences = SharedPreferencesUtils.getSharedPreferences(var1, "paconfig");
      this.initRate();
      if (var4) {
         this.resetUploadSmoothLogCnt();
         var4 = this.enableAnrTracer();
      } else {
         var4 = var5;
         if (this.isCountEnable()) {
            var4 = var5;
            if (this.enableAnrTracer()) {
               var4 = true;
            }
         }
      }

      this.mCheckIn = var4;
      this.resetRate();
   }

   private boolean checkIn(boolean var1, Long var2, boolean var3, int var4) {
      Long var8 = System.currentTimeMillis();
      var2 = var8 - var2;
      boolean var7 = true;
      if (var3 && var2 < 86400000L && !var1) {
         Log.d("WpkPaConfig", " check in allready");
         return true;
      } else {
         long var5 = var2;
         var3 = false;
         if (var5 < 86400000L && !var1) {
            Log.d("WpkPaConfig", "un repeat check in 24 hour!");
            var1 = var3;
         } else {
            if (this.random(var4)) {
               Log.d("WpkPaConfig", "random check in");
               var1 = var7;
            } else {
               Log.d("WpkPaConfig", "random not check in!");
               var1 = false;
            }

            this.putBooleanValue("8f2f54c08600aa25915617fa1371441b", var1);
            this.putLongValue("03f870871950c148387b251894ed3e88", var8);
         }

         return var1;
      }
   }

   private boolean enableAnrTracer() {
      long var4 = this.mSharedPreferences.getLong("03f870871950c148387b251894ed3e88", 0L);
      SharedPreferences var6 = this.mSharedPreferences;
      boolean var2 = false;
      boolean var3 = var6.getBoolean("8f2f54c08600aa25915617fa1371441b", false);
      int var1 = this.mCurrentRate;
      if (var1 == 0) {
         if (var3) {
            this.putBooleanValue("8f2f54c08600aa25915617fa1371441b", false);
         }

         if (var4 != 0L) {
            this.putLongValue("03f870871950c148387b251894ed3e88", 0L);
         }

         return false;
      } else {
         if (var1 != this.mLastRate) {
            var2 = true;
         }

         return this.checkIn(var2, var4, var3, this.mCurrentRate);
      }
   }

   private int getCurrentConfigRate() {
      int var1 = this.mSharedPreferences.getInt("apm_patrace_switch_rate", -1);
      EfsReporter var2 = this.mEfsReporter.getReporter();
      IConfigCallback var3 = new IConfigCallback(this) {
         final ConfigManager a;

         {
            this.a = var1;
         }

         @Override
         public final void onChange(Map<String, Object> var1) {
            Object var4 = var1.get("apm_patrace_switch_rate");
            if (var4 != null) {
               try {
                  this.a.putIntValue("apm_patrace_switch_rate", Integer.parseInt(var4.toString()));
               } finally {
                  return;
               }
            }
         }
      };
      var2.getAllSdkConfig(new String[]{"apm_patrace_switch_rate"}, var3);
      return var1;
   }

   private void initRate() {
      this.mLastRate = this.mSharedPreferences.getInt("apm_patrace_switch_rate_last", 0);
      int var1 = this.getCurrentConfigRate();
      if (var1 == -1) {
         if (this.mPackageLevel == PackageLevel.TRIAL) {
            this.mCurrentRate = 100;
         } else {
            this.mCurrentRate = 0;
         }
      } else {
         this.mCurrentRate = var1;
      }
   }

   private boolean isCountEnable() {
      return this.mSharedPreferences.getLong("apm_anr_count", 0L) <= 50L;
   }

   private void putBooleanValue(String var1, boolean var2) {
      Editor var3 = this.mSharedPreferences.edit();
      var3.putBoolean(var1, var2);
      var3.apply();
   }

   private void putIntValue(String var1, int var2) {
      Editor var3 = this.mSharedPreferences.edit();
      var3.putInt(var1, var2);
      var3.apply();
   }

   private void putLongValue(String var1, long var2) {
      Editor var4 = this.mSharedPreferences.edit();
      var4.putLong(var1, var2);
      var4.apply();
   }

   private boolean random(int var1) {
      if (var1 == 0) {
         return false;
      } else {
         return var1 == 100 ? true : new Random().nextInt(100) <= var1;
      }
   }

   private void resetRate() {
      this.putIntValue("apm_patrace_switch_rate_last", this.mCurrentRate);
   }

   private void resetUploadSmoothLogCnt() {
      this.putLongValue("apm_anr_count", 0L);
   }

   public boolean enableTracer() {
      return this.mCheckIn;
   }

   public void increaseUploadSmoothLogCnt() {
      this.putLongValue("apm_anr_count", this.mSharedPreferences.getLong("apm_anr_count", 0L) + 1L);
   }
}
