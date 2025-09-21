package com.just.agentweb;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.content.pm.ActivityInfo;
import android.content.pm.PackageManager;
import android.content.pm.ResolveInfo;
import android.graphics.Bitmap;
import android.net.Uri;
import android.net.http.SslError;
import android.os.Message;
import android.os.Handler.Callback;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.webkit.HttpAuthHandler;
import android.webkit.SslErrorHandler;
import android.webkit.WebResourceError;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebView;
import com.alipay.sdk.app.H5PayCallback;
import com.alipay.sdk.app.PayTask;
import com.alipay.sdk.util.H5PayResultModel;
import java.lang.ref.WeakReference;
import java.lang.reflect.Method;
import java.net.URISyntaxException;
import java.util.HashSet;
import java.util.Set;

public class DefaultWebClient extends MiddlewareWebClientBase {
   public static final String ALIPAYS_SCHEME = "alipays://";
   public static final int ASK_USER_OPEN_OTHER_PAGE = 250;
   private static final int CONSTANTS_ABNORMAL_BIG = 7;
   public static final int DERECT_OPEN_OTHER_PAGE = 1001;
   public static final int DISALLOW_OPEN_OTHER_APP = 62;
   private static final boolean HAS_ALIPAY_LIB;
   public static final String HTTPS_SCHEME = "https://";
   public static final String HTTP_SCHEME = "http://";
   public static final String INTENT_SCHEME = "intent://";
   public static final String SCHEME_SMS = "sms:";
   private static final String TAG = "DefaultWebClient";
   public static final String WEBCHAT_PAY_SCHEME = "weixin://wap/pay?";
   private WeakReference<AbsAgentWebUIController> mAgentWebUIController;
   private Callback mCallback;
   private Set<String> mErrorUrlsSet;
   private boolean mIsInterceptUnkownUrl;
   private Object mPayTask;
   private int mUrlHandleWays;
   private Set<String> mWaittingFinishSet;
   private WeakReference<Activity> mWeakReference = null;
   private WebView mWebView;
   private android.webkit.WebViewClient mWebViewClient;
   private Method onMainFrameErrorMethod;
   private boolean webClientHelper = true;

   static {
      try {
         Class.forName("com.alipay.sdk.app.PayTask");
      } finally {
         ;
      }

      boolean var0 = true;
      HAS_ALIPAY_LIB = var0;
      String var1 = TAG;
      StringBuilder var2 = new StringBuilder();
      var2.append("HAS_ALIPAY_LIB:");
      var2.append(var0);
      LogUtils.i(var1, var2.toString());
   }

   DefaultWebClient(DefaultWebClient.Builder var1) {
      super(var1.mClient);
      this.mUrlHandleWays = 250;
      this.mIsInterceptUnkownUrl = true;
      this.mAgentWebUIController = null;
      this.mCallback = null;
      this.onMainFrameErrorMethod = null;
      this.mErrorUrlsSet = new HashSet<>();
      this.mWaittingFinishSet = new HashSet<>();
      this.mWebView = var1.mWebView;
      this.mWebViewClient = var1.mClient;
      this.mWeakReference = new WeakReference<>(var1.mActivity);
      this.webClientHelper = var1.mWebClientHelper;
      this.mAgentWebUIController = new WeakReference<>(AgentWebUtils.getAgentWebUIControllerByWebView(var1.mWebView));
      this.mIsInterceptUnkownUrl = var1.mIsInterceptUnkownScheme;
      if (var1.mUrlHandleWays <= 0) {
         this.mUrlHandleWays = 250;
      } else {
         this.mUrlHandleWays = var1.mUrlHandleWays;
      }
   }

   public static DefaultWebClient.Builder createBuilder() {
      return new DefaultWebClient.Builder();
   }

   private boolean deepLink(String var1) {
      int var2 = this.mUrlHandleWays;
      if (var2 != 250) {
         if (var2 != 1001) {
            return false;
         } else {
            this.lookup(var1);
            return true;
         }
      } else {
         Activity var4 = this.mWeakReference.get();
         if (var4 == null) {
            return false;
         } else {
            ResolveInfo var6 = this.lookupResolveInfo(var1);
            if (var6 == null) {
               return false;
            } else {
               ActivityInfo var5 = var6.activityInfo;
               String var3 = TAG;
               StringBuilder var7 = new StringBuilder();
               var7.append("resolve package:");
               var7.append(var6.activityInfo.packageName);
               var7.append(" app package:");
               var7.append(var4.getPackageName());
               LogUtils.e(var3, var7.toString());
               if (var5 != null && !TextUtils.isEmpty(var5.packageName) && var5.packageName.equals(var4.getPackageName())) {
                  return this.lookup(var1);
               } else {
                  if (this.mAgentWebUIController.get() != null) {
                     AbsAgentWebUIController var8 = this.mAgentWebUIController.get();
                     WebView var9 = this.mWebView;
                     var8.onOpenPagePrompt(var9, var9.getUrl(), this.getCallback(var1));
                  }

                  return true;
               }
            }
         }
      }
   }

   private Callback getCallback(String var1) {
      Callback var2 = this.mCallback;
      if (var2 != null) {
         return var2;
      } else {
         Callback var3 = new Callback(this, var1) {
            final DefaultWebClient this$0;
            final String val$url;

            {
               this.this$0 = var1;
               this.val$url = var2;
            }

            public boolean handleMessage(Message var1) {
               if (var1.what != 1) {
                  return true;
               } else {
                  this.this$0.lookup(this.val$url);
                  return true;
               }
            }
         };
         this.mCallback = var3;
         return var3;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private boolean handleCommonLink(String var1) {
      if (!var1.startsWith("tel:") && !var1.startsWith("sms:") && !var1.startsWith("mailto:") && !var1.startsWith("geo:0,0?q=")) {
         return false;
      } else {
         ActivityNotFoundException var10000;
         label43: {
            Activity var2;
            try {
               var2 = this.mWeakReference.get();
            } catch (ActivityNotFoundException var5) {
               var10000 = var5;
               boolean var10001 = false;
               break label43;
            }

            if (var2 == null) {
               return false;
            }

            try {
               Intent var3 = new Intent("android.intent.action.VIEW");
               var3.setData(Uri.parse(var1));
               var2.startActivity(var3);
               return true;
            } catch (ActivityNotFoundException var4) {
               var10000 = var4;
               boolean var7 = false;
            }
         }

         ActivityNotFoundException var6 = var10000;
         if (AgentWebConfig.DEBUG) {
            var6.printStackTrace();
         }

         return true;
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void handleIntentUrl(String var1) {
      try {
         if (!TextUtils.isEmpty(var1) && var1.startsWith("intent://")) {
            this.lookup(var1);
         }
      } catch (Throwable var3) {
         if (LogUtils.isDebug()) {
            var3.printStackTrace();
         }

         return;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean isAlipay(WebView var1, String var2) {
      label144: {
         Activity var4;
         try {
            var4 = this.mWeakReference.get();
         } catch (Throwable var25) {
            boolean var10001 = false;
            break label144;
         }

         if (var4 == null) {
            return false;
         }

         try {
            if (this.mPayTask == null) {
               this.mPayTask = Class.forName("com.alipay.sdk.app.PayTask").getConstructor(Activity.class).newInstance(var4);
            }
         } catch (Throwable var24) {
            boolean var30 = false;
            break label144;
         }

         boolean var3;
         try {
            PayTask var28 = (PayTask)this.mPayTask;
            H5PayCallback var5 = new H5PayCallback(this, var1) {
               final DefaultWebClient this$0;
               final WebView val$view;

               {
                  this.this$0 = var1;
                  this.val$view = var2;
               }

               public void onPayResult(H5PayResultModel var1) {
                  String var2 = var1.getReturnUrl();
                  if (!TextUtils.isEmpty(var2)) {
                     AgentWebUtils.runInUiThread(new Runnable(this, var2) {
                        final <unrepresentable> this$1;
                        final String val$url;

                        {
                           this.this$1 = var1;
                           this.val$url = var2;
                        }

                        @Override
                        public void run() {
                           this.this$1.val$view.loadUrl(this.val$url);
                        }
                     });
                  }
               }
            };
            var3 = var28.payInterceptorWithUrl(var2, true, var5);
         } catch (Throwable var23) {
            boolean var31 = false;
            break label144;
         }

         if (!var3) {
            return var3;
         }

         label130:
         try {
            String var29 = TAG;
            StringBuilder var26 = new StringBuilder();
            var26.append("alipay-isIntercepted:");
            var26.append(var3);
            var26.append("  url:");
            var26.append(var2);
            LogUtils.i(var29, var26.toString());
            return var3;
         } catch (Throwable var22) {
            boolean var32 = false;
            break label130;
         }
      }

      boolean var27 = AgentWebConfig.DEBUG;
      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean lookup(String var1) {
      Throwable var10000;
      label68: {
         Activity var2;
         try {
            var2 = this.mWeakReference.get();
         } catch (Throwable var9) {
            var10000 = var9;
            boolean var10001 = false;
            break label68;
         }

         if (var2 == null) {
            return true;
         }

         label60:
         try {
            PackageManager var3 = var2.getPackageManager();
            Intent var11 = Intent.parseUri(var1, 1);
            if (var3.resolveActivity(var11, 65536) != null) {
               var2.startActivity(var11);
               return true;
            }

            return false;
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var12 = false;
            break label60;
         }
      }

      Throwable var10 = var10000;
      if (LogUtils.isDebug()) {
         var10.printStackTrace();
      }

      return false;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private ResolveInfo lookupResolveInfo(String var1) {
      Throwable var10000;
      label58: {
         Activity var2;
         try {
            var2 = this.mWeakReference.get();
         } catch (Throwable var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label58;
         }

         if (var2 == null) {
            return null;
         }

         label50:
         try {
            return var2.getPackageManager().resolveActivity(Intent.parseUri(var1, 1), 65536);
         } catch (Throwable var7) {
            var10000 = var7;
            boolean var10 = false;
            break label50;
         }
      }

      Throwable var9 = var10000;
      if (LogUtils.isDebug()) {
         var9.printStackTrace();
      }

      return null;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void onMainFrameError(WebView var1, int var2, String var3, String var4) {
      this.mErrorUrlsSet.add(var4);
      android.webkit.WebViewClient var7 = this.mWebViewClient;
      label54:
      if (var7 != null && this.webClientHelper) {
         Method var6 = this.onMainFrameErrorMethod;
         Method var5 = var6;
         if (var6 == null) {
            var5 = AgentWebUtils.isExistMethod(var7, "onMainFrameError", AbsAgentWebUIController.class, WebView.class, int.class, String.class, String.class);
            this.onMainFrameErrorMethod = var5;
            if (var5 == null) {
               break label54;
            }
         }

         label46:
         try {
            var5.invoke(this.mWebViewClient, this.mAgentWebUIController.get(), var1, var2, var3, var4);
         } catch (Throwable var9) {
            if (LogUtils.isDebug()) {
               var9.printStackTrace();
            }
            break label46;
         }

         return;
      }

      if (this.mAgentWebUIController.get() != null) {
         this.mAgentWebUIController.get().onMainFrameError(var1, var2, var3, var4);
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private int queryActiviesNumber(String var1) {
      int var2 = 0;

      URISyntaxException var10000;
      label41: {
         try {
            if (this.mWeakReference.get() == null) {
               return 0;
            }
         } catch (URISyntaxException var5) {
            var10000 = var5;
            boolean var10001 = false;
            break label41;
         }

         try {
            Intent var6 = Intent.parseUri(var1, 1);
            var7 = this.mWeakReference.get().getPackageManager().queryIntentActivities(var6, 65536);
         } catch (URISyntaxException var4) {
            var10000 = var4;
            boolean var9 = false;
            break label41;
         }

         if (var7 != null) {
            try {
               var2 = var7.size();
            } catch (URISyntaxException var3) {
               var10000 = var3;
               boolean var10 = false;
               break label41;
            }
         }

         return var2;
      }

      URISyntaxException var8 = var10000;
      if (LogUtils.isDebug()) {
         var8.printStackTrace();
      }

      return 0;
   }

   private void startActivity(String var1) {
      try {
         if (this.mWeakReference.get() == null) {
            return;
         }

         Intent var2 = new Intent();
         var2.setAction("android.intent.action.VIEW");
         var2.setData(Uri.parse(var1));
         this.mWeakReference.get().startActivity(var2);
      } catch (Exception var3) {
         if (LogUtils.isDebug()) {
            var3.printStackTrace();
         }
      }
   }

   @Override
   public void doUpdateVisitedHistory(WebView var1, String var2, boolean var3) {
      if (!this.mWaittingFinishSet.contains(var2)) {
         this.mWaittingFinishSet.add(var2);
      }

      super.doUpdateVisitedHistory(var1, var2, var3);
   }

   @Override
   public void onPageFinished(WebView var1, String var2) {
      if (this.mErrorUrlsSet.contains(var2) || !this.mWaittingFinishSet.contains(var2)) {
         var1.setVisibility(0);
      } else if (this.mAgentWebUIController.get() != null) {
         this.mAgentWebUIController.get().onShowMainFrame();
      }

      if (this.mWaittingFinishSet.contains(var2)) {
         this.mWaittingFinishSet.remove(var2);
      }

      if (!this.mErrorUrlsSet.isEmpty()) {
         this.mErrorUrlsSet.clear();
      }

      super.onPageFinished(var1, var2);
   }

   @Override
   public void onPageStarted(WebView var1, String var2, Bitmap var3) {
      if (!this.mWaittingFinishSet.contains(var2)) {
         this.mWaittingFinishSet.add(var2);
      }

      super.onPageStarted(var1, var2, var3);
   }

   @Override
   public void onReceivedError(WebView var1, int var2, String var3, String var4) {
      String var5 = TAG;
      StringBuilder var6 = new StringBuilder();
      var6.append("onReceivedError：");
      var6.append(var3);
      var6.append("  CODE:");
      var6.append(var2);
      LogUtils.i(var5, var6.toString());
      if (var4 != null || var2 == -12) {
         if (var2 != -1) {
            if (var2 == -2 || var4 == null || var4.equals(var1.getUrl()) || var4.equals(var1.getOriginalUrl())) {
               this.onMainFrameError(var1, var2, var3, var4);
            }
         }
      }
   }

   @Override
   public void onReceivedError(WebView var1, WebResourceRequest var2, WebResourceError var3) {
      String var7 = var2.getUrl().toString();
      int var4 = var3.getErrorCode();
      if (var2.isForMainFrame()) {
         if (var7 != null || var4 == -12) {
            if (var4 != -1) {
               String var6 = TAG;
               StringBuilder var5 = new StringBuilder();
               var5.append("onReceivedError:");
               var5.append(var3.getDescription());
               var5.append(" code:");
               var5.append(var3.getErrorCode());
               var5.append(" failingUrl:");
               var5.append(var7);
               var5.append(" getUrl:");
               var5.append(var1.getUrl());
               var5.append(" getOriginalUrl:");
               var5.append(var1.getOriginalUrl());
               LogUtils.i(var6, var5.toString());
               if (var4 == -2 || var7 == null || var7.equals(var1.getUrl()) || var7.equals(var1.getOriginalUrl())) {
                  this.onMainFrameError(var1, var3.getErrorCode(), var3.getDescription().toString(), var2.getUrl().toString());
               }
            }
         }
      }
   }

   @Override
   public void onReceivedHttpAuthRequest(WebView var1, HttpAuthHandler var2, String var3, String var4) {
      super.onReceivedHttpAuthRequest(var1, var2, var3, var4);
   }

   @Override
   public void onReceivedHttpError(WebView var1, WebResourceRequest var2, WebResourceResponse var3) {
      super.onReceivedHttpError(var1, var2, var3);
   }

   @Override
   public void onReceivedSslError(WebView var1, SslErrorHandler var2, SslError var3) {
      if (this.mAgentWebUIController.get() != null) {
         this.mAgentWebUIController.get().onShowSslCertificateErrorDialog(var1, var2, var3);
      }
   }

   @Override
   public void onScaleChanged(WebView var1, float var2, float var3) {
      String var4 = TAG;
      StringBuilder var5 = new StringBuilder();
      var5.append("onScaleChanged:");
      var5.append(var2);
      var5.append("   n:");
      var5.append(var3);
      LogUtils.i(var4, var5.toString());
      if (var3 - var2 > 7.0F) {
         var1.setInitialScale((int)(var2 / var3 * 100.0F));
      }
   }

   @Override
   public WebResourceResponse shouldInterceptRequest(WebView var1, WebResourceRequest var2) {
      return super.shouldInterceptRequest(var1, var2);
   }

   @Override
   public WebResourceResponse shouldInterceptRequest(WebView var1, String var2) {
      return super.shouldInterceptRequest(var1, var2);
   }

   @Override
   public boolean shouldOverrideKeyEvent(WebView var1, KeyEvent var2) {
      return super.shouldOverrideKeyEvent(var1, var2);
   }

   @Override
   public boolean shouldOverrideUrlLoading(WebView var1, WebResourceRequest var2) {
      String var5 = var2.getUrl().toString();
      boolean var4 = var5.startsWith("http://");
      boolean var3 = true;
      if (!var4 && !var5.startsWith("https://")) {
         if (!this.webClientHelper) {
            return super.shouldOverrideUrlLoading(var1, var2);
         } else if (this.handleCommonLink(var5)) {
            return true;
         } else if (var5.startsWith("intent://")) {
            this.handleIntentUrl(var5);
            LogUtils.i(TAG, "intent url ");
            return true;
         } else if (var5.startsWith("weixin://wap/pay?")) {
            LogUtils.i(TAG, "lookup wechat to pay ~~");
            this.startActivity(var5);
            return true;
         } else if (var5.startsWith("alipays://") && this.lookup(var5)) {
            LogUtils.i(TAG, "alipays url lookup alipay ~~ ");
            return true;
         } else if (this.queryActiviesNumber(var5) > 0 && this.deepLink(var5)) {
            String var8 = TAG;
            StringBuilder var7 = new StringBuilder();
            var7.append("intercept url:");
            var7.append(var5);
            LogUtils.i(var8, var7.toString());
            return true;
         } else if (this.mIsInterceptUnkownUrl) {
            String var6 = TAG;
            StringBuilder var9 = new StringBuilder();
            var9.append("intercept UnkownUrl :");
            var9.append(var2.getUrl());
            LogUtils.i(var6, var9.toString());
            return true;
         } else {
            return super.shouldOverrideUrlLoading(var1, var2);
         }
      } else {
         if (!this.webClientHelper || !HAS_ALIPAY_LIB || !this.isAlipay(var1, var5)) {
            var3 = false;
         }

         return var3;
      }
   }

   @Override
   public boolean shouldOverrideUrlLoading(WebView var1, String var2) {
      boolean var3 = var2.startsWith("http://");
      boolean var4 = false;
      if (var3 || var2.startsWith("https://")) {
         var3 = var4;
         if (this.webClientHelper) {
            var3 = var4;
            if (HAS_ALIPAY_LIB) {
               var3 = var4;
               if (this.isAlipay(var1, var2)) {
                  var3 = true;
               }
            }
         }

         return var3;
      } else if (!this.webClientHelper) {
         return false;
      } else if (this.handleCommonLink(var2)) {
         return true;
      } else if (var2.startsWith("intent://")) {
         this.handleIntentUrl(var2);
         return true;
      } else if (var2.startsWith("weixin://wap/pay?")) {
         this.startActivity(var2);
         return true;
      } else if (var2.startsWith("alipays://") && this.lookup(var2)) {
         return true;
      } else {
         String var7;
         if (this.queryActiviesNumber(var2) > 0 && this.deepLink(var2)) {
            var2 = TAG;
            var7 = "intercept OtherAppScheme";
         } else {
            if (!this.mIsInterceptUnkownUrl) {
               return super.shouldOverrideUrlLoading(var1, var2);
            }

            String var6 = TAG;
            StringBuilder var5 = new StringBuilder();
            var5.append("intercept InterceptUnkownScheme : ");
            var5.append(var2);
            String var10 = var5.toString();
            var2 = var6;
            var7 = var10;
         }

         LogUtils.i(var2, var7);
         return true;
      }
   }

   public static class Builder {
      private Activity mActivity;
      private android.webkit.WebViewClient mClient;
      private boolean mIsInterceptUnkownScheme = true;
      private PermissionInterceptor mPermissionInterceptor;
      private int mUrlHandleWays;
      private boolean mWebClientHelper;
      private WebView mWebView;

      public DefaultWebClient build() {
         return new DefaultWebClient(this);
      }

      public DefaultWebClient.Builder setActivity(Activity var1) {
         this.mActivity = var1;
         return this;
      }

      public DefaultWebClient.Builder setClient(android.webkit.WebViewClient var1) {
         this.mClient = var1;
         return this;
      }

      public DefaultWebClient.Builder setInterceptUnkownUrl(boolean var1) {
         this.mIsInterceptUnkownScheme = var1;
         return this;
      }

      public DefaultWebClient.Builder setPermissionInterceptor(PermissionInterceptor var1) {
         this.mPermissionInterceptor = var1;
         return this;
      }

      public DefaultWebClient.Builder setUrlHandleWays(int var1) {
         this.mUrlHandleWays = var1;
         return this;
      }

      public DefaultWebClient.Builder setWebClientHelper(boolean var1) {
         this.mWebClientHelper = var1;
         return this;
      }

      public DefaultWebClient.Builder setWebView(WebView var1) {
         this.mWebView = var1;
         return this;
      }
   }

   public static enum OpenOtherPageWays {
      ASK,
      DERECT,
      DISALLOW;

      private static final DefaultWebClient.OpenOtherPageWays[] $VALUES;
      int code;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         DefaultWebClient.OpenOtherPageWays var2 = new DefaultWebClient.OpenOtherPageWays(1001);
         DERECT = var2;
         DefaultWebClient.OpenOtherPageWays var1 = new DefaultWebClient.OpenOtherPageWays(250);
         ASK = var1;
         DefaultWebClient.OpenOtherPageWays var0 = new DefaultWebClient.OpenOtherPageWays(62);
         DISALLOW = var0;
         $VALUES = new DefaultWebClient.OpenOtherPageWays[]{var2, var1, var0};
      }

      private OpenOtherPageWays(int var3) {
         this.code = var3;
      }
   }
}
