package com.umeng.analytics.pro;

import android.content.Context;
import android.content.SharedPreferences.Editor;
import com.umeng.analytics.AnalyticsConfig;
import com.umeng.commonsdk.statistics.internal.PreferenceWrapper;
import com.umeng.commonsdk.utils.UMUtils;

class x implements w {
   private long a = AnalyticsConfig.kContinueSessionMillis;

   @Override
   public long a() {
      return this.a;
   }

   @Override
   public String a(Context var1) {
      String var4 = UMUtils.getAppkey(var1);
      long var2 = System.currentTimeMillis();
      if (var4 != null) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var2);
         var5.append(var4);
         var5.append("02:00:00:00:00:00");
         return UMUtils.MD5(var5.toString());
      } else {
         throw new RuntimeException("Appkey is null or empty, Please check!");
      }
   }

   @Override
   public void a(long var1) {
      this.a = var1;
   }

   @Override
   public void a(Context var1, String var2) {
      long var3 = System.currentTimeMillis();

      try {
         Editor var6 = PreferenceWrapper.getDefault(var1).edit();
         var6.putString("session_id", var2);
         var6.putLong("session_end_time", 0L);
         var6.putLong("a_start_time", var3);
         var6.putLong("a_end_time", 0L);
         var6.commit();
      } catch (Exception var5) {
      }
   }

   @Override
   public boolean a(long var1, long var3) {
      long var5 = System.currentTimeMillis();
      return var1 != 0L && var5 - var1 < this.a ? false : var3 > 0L && var5 - var3 > this.a;
   }
}
