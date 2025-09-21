package com.efs.sdk.base.http;

import android.text.TextUtils;
import com.efs.sdk.base.core.d.d;
import java.util.HashMap;
import java.util.Map;

public class HttpResponse extends d<Map<String, String>> {
   private static final String KEY_BIZ_CODE = "biz_code";
   private static final String KEY_REQUEST_URL = "req_url";
   public static final int REQUEST_ERROR_DEFAULT = -1;
   public static final int REQUEST_ERROR_NETWORK_DISCONNECT = -2;
   public static final int REQUEST_ERROR_SOCKET_TIMEOUT = -3;

   public HttpResponse() {
      this.extra = new HashMap<>();
   }

   public String getBizCode() {
      return !this.extra.containsKey("biz_code") ? "" : this.extra.get("biz_code");
   }

   public int getHttpCode() {
      return this.code;
   }

   public String getReqUrl() {
      return !this.extra.containsKey("req_url") ? "" : this.extra.get("req_url");
   }

   public void setBizCode(String var1) {
      this.extra.put("biz_code", var1);
   }

   public void setHttpCode(int var1) {
      boolean var2;
      if ((var1 < 200 || var1 >= 300) && var1 != 304) {
         var2 = false;
      } else {
         var2 = true;
      }

      this.succ = var2;
      super.code = var1;
   }

   public void setReqUrl(String var1) {
      String var2 = var1;
      if (TextUtils.isEmpty(var1)) {
         var2 = "";
      }

      var1 = var2;
      if (var2.contains("?")) {
         var1 = var2.substring(0, var2.indexOf("?"));
      }

      this.extra.put("req_url", var1);
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder("HttpResponse {succ=");
      var1.append(this.succ);
      var1.append(", code=");
      var1.append(this.code);
      var1.append(", data='");
      var1.append(this.data);
      var1.append('\'');
      var1.append(", extra=");
      var1.append(this.extra);
      var1.append('}');
      return var1.toString();
   }
}
