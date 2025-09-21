package com.just.agentweb;

import android.webkit.WebView;

public interface IndicatorController {
   void finish();

   BaseIndicatorSpec offerIndicator();

   void progress(WebView var1, int var2);

   void setProgress(int var1);

   void showIndicator();
}
