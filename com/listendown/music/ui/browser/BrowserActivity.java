package com.listendown.music.ui.browser;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.webkit.ConsoleMessage;
import android.webkit.SslErrorHandler;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import android.webkit.WebChromeClient.FileChooserParams;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.appcompat.widget.Toolbar;
import com.just.agentweb.AgentWeb;
import com.just.agentweb.WebChromeClient;
import com.just.agentweb.WebViewClient;
import com.listendown.music.ui.base.BaseActivity;
import com.lxj.xpopup.impl.ConfirmPopupView;
import com.nmmedit.protect.NativeUtil;
import java.util.HashMap;
import java.util.Map;

public class BrowserActivity extends BaseActivity {
   private static final int FILE_CHOOSER_RESULT_CODE = 10000;
   private static final String TAG = "BrowserActivity";
   public static boolean mIsShowWeChatButton;
   private FrameLayout closeTipsLayout;
   private String imagePath1 = null;
   private final Map<String, Boolean> loadedUrls = new HashMap<>();
   private AgentWeb mAgentWeb;
   private ConfirmPopupView mCloseTipsDialog;
   private final WebChromeClient mWebChromeClient;
   private final WebViewClient mWebViewClient = new WebViewClient(this) {
      final BrowserActivity this$0;

      static {
         NativeUtil.classes2Init0(871);
      }

      {
         this.this$0 = var1;
      }

      @Override
      public native void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3);

      @Override
      public native WebResourceResponse shouldInterceptRequest(WebView var1, WebResourceRequest var2);

      @Override
      public native WebResourceResponse shouldInterceptRequest(WebView var1, String var2);

      @Override
      public native boolean shouldOverrideUrlLoading(WebView var1, WebResourceRequest var2);

      @Override
      public native boolean shouldOverrideUrlLoading(WebView var1, String var2);
   };
   private LinearLayout root;
   private LinearLayout tipsLayout;
   private Toolbar toolbar;
   private ValueCallback<Uri> uploadMessage;
   private ValueCallback<Uri[]> uploadMessageAboveL;

   static {
      NativeUtil.classes2Init0(335);
   }

   public BrowserActivity() {
      this.mWebChromeClient = new WebChromeClient(this) {
         final BrowserActivity this$0;

         static {
            NativeUtil.classes2Init0(870);
         }

         {
            this.this$0 = var1;
         }

         @Override
         public native boolean onConsoleMessage(ConsoleMessage var1);

         @Override
         public native void onProgressChanged(WebView var1, int var2);

         @Override
         public native void onReceivedTitle(WebView var1, String var2);

         @Override
         public native boolean onShowFileChooser(WebView var1, ValueCallback<Uri[]> var2, FileChooserParams var3);

         @Override
         public native void openFileChooser(ValueCallback<Uri> var1);

         @Override
         public native void openFileChooser(ValueCallback var1, String var2);

         @Override
         public native void openFileChooser(ValueCallback<Uri> var1, String var2, String var3);
      };
   }

   private native void downBlobUrl(String var1);

   private native String getImagePath(String var1);

   private native void initWeChatDialog();

   private native void initWebView();

   private native boolean isBlobUrl(String var1);

   private native void onActivityResultAboveL(int var1, int var2, Intent var3);

   private native void openImageChooserActivity();

   public static native void openUrl(Context var0, String var1);

   public static native void openUrl(Context var0, String var1, String var2);

   private native void saveImage();

   public native void closeTips();

   protected native void onActivityResult(int var1, int var2, Intent var3);

   public native void onBackPressed();

   @Override
   protected native void onCreate(Bundle var1);

   public native boolean onCreateOptionsMenu(Menu var1);

   @Override
   protected native void onDestroy();

   public native boolean onMenuItemClick(MenuItem var1);

   @Override
   public native boolean onOptionsItemSelected(MenuItem var1);
}
