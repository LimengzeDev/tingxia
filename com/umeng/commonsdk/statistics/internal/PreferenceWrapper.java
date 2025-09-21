package com.umeng.commonsdk.statistics.internal;

import android.content.Context;
import android.content.SharedPreferences;

public class PreferenceWrapper {
   private static final String DEFAULT_PREFERENCE = "umeng_general_config";

   private PreferenceWrapper() {
   }

   public static SharedPreferences getDefault(Context var0) {
      return var0 != null ? var0.getSharedPreferences("umeng_general_config", 0) : null;
   }

   public static SharedPreferences getInstance(Context var0, String var1) {
      return var0 != null ? var0.getSharedPreferences(var1, 0) : null;
   }
}
