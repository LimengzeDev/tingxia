package com.umeng.analytics.pro;

import android.content.Context;
import android.os.Build;
import android.text.TextUtils;
import com.umeng.commonsdk.utils.UMUtils;

public class ac {
   public static z a(Context var0) {
      String var1 = Build.BRAND;
      aj.a("Device", "Brand", var1);
      if (TextUtils.isEmpty(var1)) {
         return null;
      } else if (var1.equalsIgnoreCase("huawei") || var1.equalsIgnoreCase("honor") || var1.equalsIgnoreCase("华为")) {
         return new ad();
      } else if (var1.equalsIgnoreCase("xiaomi") || var1.equalsIgnoreCase("redmi") || var1.equalsIgnoreCase("meitu") || var1.equalsIgnoreCase("小米")) {
         return new ai();
      } else if (var1.equalsIgnoreCase("vivo")) {
         return new ah();
      } else if (var1.equalsIgnoreCase("oppo") || var1.equalsIgnoreCase("oneplus")) {
         return new af();
      } else if (var1.equalsIgnoreCase("lenovo") || var1.equalsIgnoreCase("zuk")) {
         return new ae();
      } else if (Build.MANUFACTURER.equalsIgnoreCase("SAMSUNG")) {
         return new ag();
      } else {
         return UMUtils.isAppInstalled(var0, "com.coolpad.deviceidsupport") ? new ab() : null;
      }
   }
}
