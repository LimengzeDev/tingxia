package com.just.agentweb;

import android.webkit.DownloadListener;
import android.webkit.WebView;

public interface WebListenerManager {
   WebListenerManager setDownloader(WebView var1, DownloadListener var2);

   WebListenerManager setWebChromeClient(WebView var1, android.webkit.WebChromeClient var2);

   WebListenerManager setWebViewClient(WebView var1, android.webkit.WebViewClient var2);
}
