package com.just.agentweb;

import android.os.Build.VERSION;
import android.webkit.WebView;

public class DefaultWebLifeCycleImpl implements WebLifeCycle {
   private WebView mWebView;

   DefaultWebLifeCycleImpl(WebView var1) {
      this.mWebView = var1;
   }

   @Override
   public void onDestroy() {
      WebView var1 = this.mWebView;
      if (var1 != null) {
         var1.resumeTimers();
      }

      AgentWebUtils.clearWebView(this.mWebView);
   }

   @Override
   public void onPause() {
      WebView var1 = this.mWebView;
      if (var1 != null) {
         if (VERSION.SDK_INT >= 11) {
            var1.onPause();
         }

         this.mWebView.pauseTimers();
      }
   }

   @Override
   public void onResume() {
      WebView var1 = this.mWebView;
      if (var1 != null) {
         if (VERSION.SDK_INT >= 11) {
            var1.onResume();
         }

         this.mWebView.resumeTimers();
      }
   }
}
