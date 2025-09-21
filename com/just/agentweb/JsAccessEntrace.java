package com.just.agentweb;

import android.webkit.ValueCallback;

public interface JsAccessEntrace extends QuickCallJs {
   void callJs(String var1);

   void callJs(String var1, ValueCallback<String> var2);
}
