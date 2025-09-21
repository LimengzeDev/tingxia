package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMLog;
import org.repackage.com.heytap.openid.sdk.OpenIDSDK;

public class af implements z {
   private boolean a = false;

   @Override
   public String a(Context var1) {
      Object var2 = null;

      try {
         if (!this.a) {
            OpenIDSDK.a(var1);
            this.a = true;
         }

         if (OpenIDSDK.a()) {
            return OpenIDSDK.c(var1);
         }

         UMLog.mutlInfo(2, "当前设备不支持获取OAID");
      } catch (Exception var3) {
         UMLog.mutlInfo(2, "未检测到您集成OAID SDK包");
         return (String)var2;
      }

      return (String)var2;
   }
}
