package com.just.agentweb;

import android.graphics.Bitmap;
import android.net.http.SslError;
import android.os.Message;
import android.view.KeyEvent;
import android.webkit.ClientCertRequest;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;

public class WebViewClientDelegate extends android.webkit.WebViewClient {
   private static final String TAG = "WebViewClientDelegate";
   private android.webkit.WebViewClient mDelegate;

   WebViewClientDelegate(android.webkit.WebViewClient var1) {
      this.mDelegate = var1;
   }

   public void doUpdateVisitedHistory(WebView var1, String var2, boolean var3) {
      android.webkit.WebViewClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.doUpdateVisitedHistory(var1, var2, var3);
      } else {
         super.doUpdateVisitedHistory(var1, var2, var3);
      }
   }

   protected android.webkit.WebViewClient getDelegate() {
      return this.mDelegate;
   }

   public void onFormResubmission(WebView var1, Message var2, Message var3) {
      android.webkit.WebViewClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onFormResubmission(var1, var2, var3);
      } else {
         super.onFormResubmission(var1, var2, var3);
      }
   }

   public void onLoadResource(WebView var1, String var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onLoadResource(var1, var2);
      } else {
         super.onLoadResource(var1, var2);
      }
   }

   public void onPageCommitVisible(WebView var1, String var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onPageCommitVisible(var1, var2);
      } else {
         super.onPageCommitVisible(var1, var2);
      }
   }

   public void onPageFinished(WebView var1, String var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onPageFinished(var1, var2);
      } else {
         super.onPageFinished(var1, var2);
      }
   }

   public void onPageStarted(WebView var1, String var2, Bitmap var3) {
      android.webkit.WebViewClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onPageStarted(var1, var2, var3);
      } else {
         super.onPageStarted(var1, var2, var3);
      }
   }

   public void onReceivedClientCertRequest(WebView var1, ClientCertRequest var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onReceivedClientCertRequest(var1, var2);
      } else {
         super.onReceivedClientCertRequest(var1, var2);
      }
   }

   @Deprecated
   public void onReceivedError(WebView var1, int var2, String var3, String var4) {
      android.webkit.WebViewClient var5 = this.mDelegate;
      if (var5 != null) {
         var5.onReceivedError(var1, var2, var3, var4);
      } else {
         super.onReceivedError(var1, var2, var3, var4);
      }
   }

   public void onReceivedError(WebView var1, WebResourceRequest var2, WebResourceError var3) {
      android.webkit.WebViewClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onReceivedError(var1, var2, var3);
      } else {
         super.onReceivedError(var1, var2, var3);
      }
   }

   public void onReceivedHttpAuthRequest(WebView var1, HttpAuthHandler var2, String var3, String var4) {
      android.webkit.WebViewClient var5 = this.mDelegate;
      if (var5 != null) {
         var5.onReceivedHttpAuthRequest(var1, var2, var3, var4);
      } else {
         super.onReceivedHttpAuthRequest(var1, var2, var3, var4);
      }
   }

   public void onReceivedHttpError(WebView var1, WebResourceRequest var2, WebResourceResponse var3) {
      android.webkit.WebViewClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onReceivedHttpError(var1, var2, var3);
      } else {
         super.onReceivedHttpError(var1, var2, var3);
      }
   }

   public void onReceivedLoginRequest(WebView var1, String var2, String var3, String var4) {
      android.webkit.WebViewClient var5 = this.mDelegate;
      if (var5 != null) {
         var5.onReceivedLoginRequest(var1, var2, var3, var4);
      } else {
         super.onReceivedLoginRequest(var1, var2, var3, var4);
      }
   }

   public void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3) {
      android.webkit.WebViewClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onReceivedSslError(var1, var2, var3);
      } else {
         super.onReceivedSslError(var1, var2, var3);
      }
   }

   public void onScaleChanged(WebView var1, float var2, float var3) {
      android.webkit.WebViewClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onScaleChanged(var1, var2, var3);
      } else {
         super.onScaleChanged(var1, var2, var3);
      }
   }

   @Deprecated
   public void onTooManyRedirects(WebView var1, Message var2, Message var3) {
      android.webkit.WebViewClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onTooManyRedirects(var1, var2, var3);
      } else {
         super.onTooManyRedirects(var1, var2, var3);
      }
   }

   public void onUnhandledKeyEvent(WebView var1, KeyEvent var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onUnhandledKeyEvent(var1, var2);
      } else {
         super.onUnhandledKeyEvent(var1, var2);
      }
   }

   void setDelegate(android.webkit.WebViewClient var1) {
      this.mDelegate = var1;
   }

   public WebResourceResponse shouldInterceptRequest(WebView var1, WebResourceRequest var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      return var3 != null ? var3.shouldInterceptRequest(var1, var2) : super.shouldInterceptRequest(var1, var2);
   }

   @Deprecated
   public WebResourceResponse shouldInterceptRequest(WebView var1, String var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      return var3 != null ? var3.shouldInterceptRequest(var1, var2) : super.shouldInterceptRequest(var1, var2);
   }

   public boolean shouldOverrideKeyEvent(WebView var1, KeyEvent var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      return var3 != null ? var3.shouldOverrideKeyEvent(var1, var2) : super.shouldOverrideKeyEvent(var1, var2);
   }

   public boolean shouldOverrideUrlLoading(WebView var1, WebResourceRequest var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      return var3 != null ? var3.shouldOverrideUrlLoading(var1, var2) : super.shouldOverrideUrlLoading(var1, var2);
   }

   @Deprecated
   public boolean shouldOverrideUrlLoading(WebView var1, String var2) {
      android.webkit.WebViewClient var3 = this.mDelegate;
      return var3 != null ? var3.shouldOverrideUrlLoading(var1, var2) : super.shouldOverrideUrlLoading(var1, var2);
   }
}
