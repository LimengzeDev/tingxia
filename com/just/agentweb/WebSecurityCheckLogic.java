package com.just.agentweb;

import android.webkit.WebView;
import androidx.collection.ArrayMap;

public interface WebSecurityCheckLogic {
   void dealHoneyComb(WebView var1);

   void dealJsInterface(ArrayMap<String, Object> var1, AgentWeb.SecurityType var2);
}
