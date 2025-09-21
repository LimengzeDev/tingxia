package com.just.agentweb;

import android.webkit.ValueCallback;

public interface QuickCallJs {
   void quickCallJs(String var1);

   void quickCallJs(String var1, ValueCallback<String> var2, String... var3);

   void quickCallJs(String var1, String... var2);
}
