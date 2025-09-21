package com.just.agentweb;

import android.os.Build.VERSION;
import android.webkit.WebView;
import androidx.collection.ArrayMap;

public class WebSecurityLogicImpl implements WebSecurityCheckLogic {
   private String TAG = this.getClass().getSimpleName();
   private int webviewType;

   public WebSecurityLogicImpl(int var1) {
      this.webviewType = var1;
   }

   public static WebSecurityLogicImpl getInstance(int var0) {
      return new WebSecurityLogicImpl(var0);
   }

   @Override
   public void dealHoneyComb(WebView var1) {
      int var2 = VERSION.SDK_INT;
      if (11 <= var2 && var2 <= 17) {
         var1.removeJavascriptInterface("searchBoxJavaBridge_");
         var1.removeJavascriptInterface("accessibility");
         var1.removeJavascriptInterface("accessibilityTraversal");
      }
   }

   @Override
   public void dealJsInterface(ArrayMap<String, Object> var1, AgentWeb.SecurityType var2) {
      if (var2 == AgentWeb.SecurityType.STRICT_CHECK && this.webviewType != 2 && VERSION.SDK_INT < 17) {
         LogUtils.e(this.TAG, "Give up all inject objects");
         var1.clear();
         System.gc();
      }
   }
}
