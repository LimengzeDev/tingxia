package com.just.agentweb;

import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Message;
import android.view.View;
import android.webkit.ConsoleMessage;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebView;
import android.webkit.GeolocationPermissions.Callback;
import android.webkit.WebChromeClient.CustomViewCallback;
import android.webkit.WebChromeClient.FileChooserParams;
import android.webkit.WebStorage.QuotaUpdater;

public class WebChromeClientDelegate extends android.webkit.WebChromeClient {
   private android.webkit.WebChromeClient mDelegate;

   public WebChromeClientDelegate(android.webkit.WebChromeClient var1) {
      this.mDelegate = var1;
   }

   private void commonRefect(android.webkit.WebChromeClient var1, String var2, Object[] var3, Class... var4) {
      if (var1 != null) {
         try {
            var1.getClass().getMethod(var2, var4).invoke(var1, var3);
         } catch (Exception var5) {
            if (LogUtils.isDebug()) {
               var5.printStackTrace();
            }
         }
      }
   }

   public Bitmap getDefaultVideoPoster() {
      android.webkit.WebChromeClient var1 = this.mDelegate;
      return var1 != null ? var1.getDefaultVideoPoster() : super.getDefaultVideoPoster();
   }

   protected android.webkit.WebChromeClient getDelegate() {
      return this.mDelegate;
   }

   public View getVideoLoadingProgressView() {
      android.webkit.WebChromeClient var1 = this.mDelegate;
      return var1 != null ? var1.getVideoLoadingProgressView() : super.getVideoLoadingProgressView();
   }

   public void getVisitedHistory(ValueCallback<String[]> var1) {
      android.webkit.WebChromeClient var2 = this.mDelegate;
      if (var2 != null) {
         var2.getVisitedHistory(var1);
      } else {
         super.getVisitedHistory(var1);
      }
   }

   public void onCloseWindow(WebView var1) {
      android.webkit.WebChromeClient var2 = this.mDelegate;
      if (var2 != null) {
         var2.onCloseWindow(var1);
      } else {
         super.onCloseWindow(var1);
      }
   }

   @Deprecated
   public void onConsoleMessage(String var1, int var2, String var3) {
      android.webkit.WebChromeClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onConsoleMessage(var1, var2, var3);
      } else {
         super.onConsoleMessage(var1, var2, var3);
      }
   }

   public boolean onConsoleMessage(ConsoleMessage var1) {
      android.webkit.WebChromeClient var2 = this.mDelegate;
      return var2 != null ? var2.onConsoleMessage(var1) : super.onConsoleMessage(var1);
   }

   public boolean onCreateWindow(WebView var1, boolean var2, boolean var3, Message var4) {
      android.webkit.WebChromeClient var5 = this.mDelegate;
      return var5 != null ? var5.onCreateWindow(var1, var2, var3, var4) : super.onCreateWindow(var1, var2, var3, var4);
   }

   @Deprecated
   public void onExceededDatabaseQuota(String var1, String var2, long var3, long var5, long var7, QuotaUpdater var9) {
      android.webkit.WebChromeClient var10 = this.mDelegate;
      if (var10 != null) {
         var10.onExceededDatabaseQuota(var1, var2, var3, var5, var7, var9);
      } else {
         super.onExceededDatabaseQuota(var1, var2, var3, var5, var7, var9);
      }
   }

   public void onGeolocationPermissionsHidePrompt() {
      android.webkit.WebChromeClient var1 = this.mDelegate;
      if (var1 != null) {
         var1.onGeolocationPermissionsHidePrompt();
      } else {
         super.onGeolocationPermissionsHidePrompt();
      }
   }

   public void onGeolocationPermissionsShowPrompt(String var1, Callback var2) {
      android.webkit.WebChromeClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onGeolocationPermissionsShowPrompt(var1, var2);
      } else {
         super.onGeolocationPermissionsShowPrompt(var1, var2);
      }
   }

   public void onHideCustomView() {
      android.webkit.WebChromeClient var1 = this.mDelegate;
      if (var1 != null) {
         var1.onHideCustomView();
      } else {
         super.onHideCustomView();
      }
   }

   public boolean onJsAlert(WebView var1, String var2, String var3, JsResult var4) {
      android.webkit.WebChromeClient var5 = this.mDelegate;
      return var5 != null ? var5.onJsAlert(var1, var2, var3, var4) : super.onJsAlert(var1, var2, var3, var4);
   }

   public boolean onJsBeforeUnload(WebView var1, String var2, String var3, JsResult var4) {
      android.webkit.WebChromeClient var5 = this.mDelegate;
      return var5 != null ? var5.onJsBeforeUnload(var1, var2, var3, var4) : super.onJsBeforeUnload(var1, var2, var3, var4);
   }

   public boolean onJsConfirm(WebView var1, String var2, String var3, JsResult var4) {
      android.webkit.WebChromeClient var5 = this.mDelegate;
      return var5 != null ? var5.onJsConfirm(var1, var2, var3, var4) : super.onJsConfirm(var1, var2, var3, var4);
   }

   public boolean onJsPrompt(WebView var1, String var2, String var3, String var4, JsPromptResult var5) {
      android.webkit.WebChromeClient var6 = this.mDelegate;
      return var6 != null ? var6.onJsPrompt(var1, var2, var3, var4, var5) : super.onJsPrompt(var1, var2, var3, var4, var5);
   }

   public boolean onJsTimeout() {
      android.webkit.WebChromeClient var1 = this.mDelegate;
      return var1 != null ? var1.onJsTimeout() : super.onJsTimeout();
   }

   public void onPermissionRequest(PermissionRequest var1) {
      android.webkit.WebChromeClient var2 = this.mDelegate;
      if (var2 != null) {
         var2.onPermissionRequest(var1);
      } else {
         super.onPermissionRequest(var1);
      }
   }

   public void onPermissionRequestCanceled(PermissionRequest var1) {
      android.webkit.WebChromeClient var2 = this.mDelegate;
      if (var2 != null) {
         var2.onPermissionRequestCanceled(var1);
      } else {
         super.onPermissionRequestCanceled(var1);
      }
   }

   public void onProgressChanged(WebView var1, int var2) {
      super.onProgressChanged(var1, var2);
      android.webkit.WebChromeClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onProgressChanged(var1, var2);
      }
   }

   @Deprecated
   public void onReachedMaxAppCacheSize(long var1, long var3, QuotaUpdater var5) {
      android.webkit.WebChromeClient var6 = this.mDelegate;
      if (var6 != null) {
         var6.onReachedMaxAppCacheSize(var1, var3, var5);
      } else {
         super.onReachedMaxAppCacheSize(var1, var3, var5);
      }
   }

   public void onReceivedIcon(WebView var1, Bitmap var2) {
      android.webkit.WebChromeClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onReceivedIcon(var1, var2);
      } else {
         super.onReceivedIcon(var1, var2);
      }
   }

   public void onReceivedTitle(WebView var1, String var2) {
      android.webkit.WebChromeClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onReceivedTitle(var1, var2);
      } else {
         super.onReceivedTitle(var1, var2);
      }
   }

   public void onReceivedTouchIconUrl(WebView var1, String var2, boolean var3) {
      android.webkit.WebChromeClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onReceivedTouchIconUrl(var1, var2, var3);
      } else {
         super.onReceivedTouchIconUrl(var1, var2, var3);
      }
   }

   public void onRequestFocus(WebView var1) {
      android.webkit.WebChromeClient var2 = this.mDelegate;
      if (var2 != null) {
         var2.onRequestFocus(var1);
      } else {
         super.onRequestFocus(var1);
      }
   }

   public void onShowCustomView(View var1, int var2, CustomViewCallback var3) {
      android.webkit.WebChromeClient var4 = this.mDelegate;
      if (var4 != null) {
         var4.onShowCustomView(var1, var2, var3);
      } else {
         super.onShowCustomView(var1, var2, var3);
      }
   }

   public void onShowCustomView(View var1, CustomViewCallback var2) {
      android.webkit.WebChromeClient var3 = this.mDelegate;
      if (var3 != null) {
         var3.onShowCustomView(var1, var2);
      } else {
         super.onShowCustomView(var1, var2);
      }
   }

   public boolean onShowFileChooser(WebView var1, ValueCallback<Uri[]> var2, FileChooserParams var3) {
      android.webkit.WebChromeClient var4 = this.mDelegate;
      return var4 != null ? var4.onShowFileChooser(var1, var2, var3) : super.onShowFileChooser(var1, var2, var3);
   }

   public void openFileChooser(ValueCallback<Uri> var1) {
      this.commonRefect(this.mDelegate, "openFileChooser", new Object[]{var1}, ValueCallback.class);
   }

   public void openFileChooser(ValueCallback var1, String var2) {
      this.commonRefect(this.mDelegate, "openFileChooser", new Object[]{var1, var2}, ValueCallback.class, String.class);
   }

   public void openFileChooser(ValueCallback<Uri> var1, String var2, String var3) {
      this.commonRefect(this.mDelegate, "openFileChooser", new Object[]{var1, var2, var3}, ValueCallback.class, String.class, String.class);
   }

   void setDelegate(android.webkit.WebChromeClient var1) {
      this.mDelegate = var1;
   }
}
