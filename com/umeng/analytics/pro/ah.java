package com.umeng.analytics.pro;

import android.content.Context;
import com.umeng.commonsdk.debug.UMLog;
import org.repackage.com.vivo.identifier.IdentifierManager;

public class ah implements z {
   @Override
   public String a(Context var1) {
      Object var2 = null;

      try {
         if (IdentifierManager.a(var1)) {
            return IdentifierManager.b(var1);
         }

         UMLog.mutlInfo(2, "当前设备不支持获取OAID");
      } catch (Exception var3) {
         UMLog.mutlInfo(2, "未检测到您集成OAID SDK包");
         return (String)var2;
      }

      return (String)var2;
   }
}
