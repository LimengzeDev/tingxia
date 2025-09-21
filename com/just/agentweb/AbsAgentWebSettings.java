package com.just.agentweb;

import android.os.Build.VERSION;
import android.webkit.DownloadListener;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebSettings.LayoutAlgorithm;

public abstract class AbsAgentWebSettings implements IAgentWebSettings, WebListenerManager {
   private static final String TAG = "AbsAgentWebSettings";
   public static final String USERAGENT_AGENTWEB = " AgentWeb/5.0.0 ";
   public static final String USERAGENT_QQ_BROWSER = " MQQBrowser/8.0 ";
   public static final String USERAGENT_UC = " UCBrowser/11.6.4.950 ";
   protected AgentWeb mAgentWeb;
   private WebSettings mWebSettings;

   public static AbsAgentWebSettings getInstance() {
      return new AgentWebSettingsImpl();
   }

   private void settings(WebView var1) {
      WebSettings var3 = var1.getSettings();
      this.mWebSettings = var3;
      var3.setJavaScriptEnabled(true);
      this.mWebSettings.setSupportZoom(true);
      this.mWebSettings.setBuiltInZoomControls(false);
      this.mWebSettings.setSavePassword(false);
      if (AgentWebUtils.checkNetwork(var1.getContext().getApplicationContext())) {
         this.mWebSettings.setCacheMode(-1);
      } else {
         this.mWebSettings.setCacheMode(1);
      }

      int var2;
      label29: {
         var2 = VERSION.SDK_INT;
         if (var2 >= 21) {
            this.mWebSettings.setMixedContentMode(0);
         } else if (var2 < 19) {
            if (var2 < 19) {
               var1.setLayerType(1, null);
            }
            break label29;
         }

         var1.setLayerType(2, null);
      }

      this.mWebSettings.setTextZoom(100);
      this.mWebSettings.setDatabaseEnabled(true);
      this.mWebSettings.setAppCacheEnabled(true);
      this.mWebSettings.setLoadsImagesAutomatically(true);
      this.mWebSettings.setSupportMultipleWindows(false);
      this.mWebSettings.setBlockNetworkImage(false);
      this.mWebSettings.setAllowFileAccess(true);
      if (var2 >= 16) {
         this.mWebSettings.setAllowFileAccessFromFileURLs(false);
         this.mWebSettings.setAllowUniversalAccessFromFileURLs(false);
      }

      this.mWebSettings.setJavaScriptCanOpenWindowsAutomatically(true);
      LayoutAlgorithm var4;
      if (var2 >= 19) {
         var3 = this.mWebSettings;
         var4 = LayoutAlgorithm.SINGLE_COLUMN;
      } else {
         var3 = this.mWebSettings;
         var4 = LayoutAlgorithm.NORMAL;
      }

      var3.setLayoutAlgorithm(var4);
      this.mWebSettings.setLoadWithOverviewMode(false);
      this.mWebSettings.setUseWideViewPort(false);
      this.mWebSettings.setDomStorageEnabled(true);
      this.mWebSettings.setNeedInitialFocus(true);
      this.mWebSettings.setDefaultTextEncodingName("utf-8");
      this.mWebSettings.setDefaultFontSize(16);
      this.mWebSettings.setMinimumFontSize(12);
      this.mWebSettings.setGeolocationEnabled(true);
      String var5 = AgentWebConfig.getCachePath(var1.getContext());
      String var8 = TAG;
      StringBuilder var9 = new StringBuilder();
      var9.append("dir:");
      var9.append(var5);
      var9.append("   appcache:");
      var9.append(AgentWebConfig.getCachePath(var1.getContext()));
      LogUtils.i(var8, var9.toString());
      this.mWebSettings.setGeolocationDatabasePath(var5);
      this.mWebSettings.setDatabasePath(var5);
      this.mWebSettings.setAppCachePath(var5);
      this.mWebSettings.setAppCacheMaxSize(Long.MAX_VALUE);
      this.mWebSettings.setUserAgentString(this.getWebSettings().getUserAgentString().concat(" AgentWeb/5.0.0 ").concat(" UCBrowser/11.6.4.950 "));
      StringBuilder var6 = new StringBuilder();
      var6.append("UserAgentString : ");
      var6.append(this.mWebSettings.getUserAgentString());
      LogUtils.i(var8, var6.toString());
   }

   final void bindAgentWeb(AgentWeb var1) {
      this.mAgentWeb = var1;
      this.bindAgentWebSupport(var1);
   }

   protected abstract void bindAgentWebSupport(AgentWeb var1);

   @Override
   public WebSettings getWebSettings() {
      return this.mWebSettings;
   }

   @Override
   public WebListenerManager setDownloader(WebView var1, DownloadListener var2) {
      var1.setDownloadListener(var2);
      return this;
   }

   @Override
   public WebListenerManager setWebChromeClient(WebView var1, android.webkit.WebChromeClient var2) {
      var1.setWebChromeClient(var2);
      return this;
   }

   @Override
   public WebListenerManager setWebViewClient(WebView var1, android.webkit.WebViewClient var2) {
      var1.setWebViewClient(var2);
      return this;
   }

   @Override
   public IAgentWebSettings toSetting(WebView var1) {
      this.settings(var1);
      return this;
   }
}
