package com.just.agentweb;

import android.os.Build.VERSION;
import android.webkit.WebView;
import androidx.collection.ArrayMap;

public class WebSecurityControllerImpl implements WebSecurityController<WebSecurityCheckLogic> {
   private ArrayMap<String, Object> mMap;
   private AgentWeb.SecurityType mSecurityType;
   private WebView mWebView;

   public WebSecurityControllerImpl(WebView var1, ArrayMap<String, Object> var2, AgentWeb.SecurityType var3) {
      this.mWebView = var1;
      this.mMap = var2;
      this.mSecurityType = var3;
   }

   public void check(WebSecurityCheckLogic var1) {
      if (VERSION.SDK_INT > 11) {
         var1.dealHoneyComb(this.mWebView);
      }

      ArrayMap var2 = this.mMap;
      if (var2 != null && this.mSecurityType == AgentWeb.SecurityType.STRICT_CHECK && !var2.isEmpty()) {
         var1.dealJsInterface(this.mMap, this.mSecurityType);
      }
   }
}
