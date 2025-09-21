package com.just.agentweb;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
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
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;

public class DefaultChromeClient extends MiddlewareWebChromeBase {
   public static final String ANDROID_WEBCHROMECLIENT_PATH = "android.webkit.WebChromeClient";
   public static final int FROM_CODE_INTENTION = 24;
   public static final int FROM_CODE_INTENTION_LOCATION = 96;
   private String TAG;
   private WeakReference<Activity> mActivityWeakReference = null;
   private WeakReference<AbsAgentWebUIController> mAgentWebUIController;
   private Callback mCallback;
   private Object mFileChooser;
   private IVideo mIVideo;
   private IndicatorController mIndicatorController;
   private boolean mIsWrapper;
   private String mOrigin;
   private PermissionInterceptor mPermissionInterceptor;
   private AgentActionFragment.PermissionListener mPermissionListener;
   private android.webkit.WebChromeClient mWebChromeClient;
   private WebView mWebView;

   DefaultChromeClient(Activity var1, IndicatorController var2, android.webkit.WebChromeClient var3, IVideo var4, PermissionInterceptor var5, WebView var6) {
      super(var3);
      this.TAG = "DefaultChromeClient";
      boolean var7 = false;
      this.mIsWrapper = false;
      this.mOrigin = null;
      this.mCallback = null;
      this.mAgentWebUIController = null;
      this.mPermissionListener = new AgentActionFragment.PermissionListener(this) {
         final DefaultChromeClient this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onRequestPermissionsResult(String[] var1, int[] var2, Bundle var3) {
            if (var3.getInt("KEY_FROM_INTENTION") == 96) {
               boolean var4 = AgentWebUtils.hasPermission((Context)this.this$0.mActivityWeakReference.get(), var1);
               if (this.this$0.mCallback != null) {
                  Callback var5 = this.this$0.mCallback;
                  String var6 = this.this$0.mOrigin;
                  if (var4) {
                     var5.invoke(var6, true, false);
                  } else {
                     var5.invoke(var6, false, false);
                  }

                  this.this$0.mCallback = null;
                  this.this$0.mOrigin = null;
               }

               if (!var4 && this.this$0.mAgentWebUIController.get() != null) {
                  this.this$0.mAgentWebUIController.get().onPermissionsDeny(AgentWebPermissions.LOCATION, "Location", "Location");
               }
            }
         }
      };
      this.mIndicatorController = var2;
      if (var3 != null) {
         var7 = true;
      }

      this.mIsWrapper = var7;
      this.mWebChromeClient = var3;
      this.mActivityWeakReference = new WeakReference<>(var1);
      this.mIVideo = var4;
      this.mPermissionInterceptor = var5;
      this.mWebView = var6;
      this.mAgentWebUIController = new WeakReference<>(AgentWebUtils.getAgentWebUIControllerByWebView(var6));
   }

   private void createAndOpenCommonFileChooser(ValueCallback var1, String var2) {
      if (var1 != null) {
         Activity var3 = this.mActivityWeakReference.get();
         if (var3 != null && !var3.isFinishing()) {
            AgentWebUtils.showFileChooserCompat(var3, this.mWebView, null, null, this.mPermissionInterceptor, var1, var2, null);
         } else {
            var1.onReceiveValue(new Object());
         }
      }
   }

   private void onGeolocationPermissionsShowPromptInternal(String var1, Callback var2) {
      PermissionInterceptor var3 = this.mPermissionInterceptor;
      if (var3 != null && var3.intercept(this.mWebView.getUrl(), AgentWebPermissions.LOCATION, "location")) {
         var2.invoke(var1, false, false);
      } else {
         Activity var5 = this.mActivityWeakReference.get();
         if (var5 == null) {
            var2.invoke(var1, false, false);
         } else {
            List var4 = AgentWebUtils.getDeniedPermissions(var5, AgentWebPermissions.LOCATION);
            if (var4.isEmpty()) {
               LogUtils.i(this.TAG, "onGeolocationPermissionsShowPromptInternal:true");
               var2.invoke(var1, true, false);
            } else {
               Action var6 = Action.createPermissionsAction(var4.toArray(new String[0]));
               var6.setFromIntention(96);
               var6.setPermissionListener(this.mPermissionListener);
               this.mCallback = var2;
               this.mOrigin = var1;
               AgentActionFragment.start(var5, var6);
            }
         }
      }
   }

   private boolean openFileChooserAboveL(WebView var1, ValueCallback<Uri[]> var2, FileChooserParams var3) {
      boolean var5 = false;
      if (var2 == null) {
         return false;
      } else {
         Activity var6 = this.mActivityWeakReference.get();
         boolean var4 = var5;
         if (var6 != null) {
            if (var6.isFinishing()) {
               var4 = var5;
            } else {
               var4 = AgentWebUtils.showFileChooserCompat(var6, this.mWebView, var2, var3, this.mPermissionInterceptor, null, null, null);
            }
         }

         return var4;
      }
   }

   @Override
   public boolean onConsoleMessage(ConsoleMessage var1) {
      super.onConsoleMessage(var1);
      return true;
   }

   @Override
   public void onExceededDatabaseQuota(String var1, String var2, long var3, long var5, long var7, QuotaUpdater var9) {
      var9.updateQuota(var7 * 2L);
   }

   @Override
   public void onGeolocationPermissionsHidePrompt() {
      super.onGeolocationPermissionsHidePrompt();
   }

   @Override
   public void onGeolocationPermissionsShowPrompt(String var1, Callback var2) {
      this.onGeolocationPermissionsShowPromptInternal(var1, var2);
   }

   @Override
   public void onHideCustomView() {
      IVideo var1 = this.mIVideo;
      if (var1 != null) {
         var1.onHideCustomView();
      }
   }

   @Override
   public boolean onJsAlert(WebView var1, String var2, String var3, JsResult var4) {
      if (this.mAgentWebUIController.get() != null) {
         this.mAgentWebUIController.get().onJsAlert(var1, var2, var3);
      }

      var4.confirm();
      return true;
   }

   @Override
   public boolean onJsConfirm(WebView var1, String var2, String var3, JsResult var4) {
      if (this.mAgentWebUIController.get() != null) {
         this.mAgentWebUIController.get().onJsConfirm(var1, var2, var3, var4);
      }

      return true;
   }

   @Override
   public boolean onJsPrompt(WebView var1, String var2, String var3, String var4, JsPromptResult var5) {
      try {
         if (this.mAgentWebUIController.get() != null) {
            this.mAgentWebUIController.get().onJsPrompt(this.mWebView, var2, var3, var4, var5);
         }
      } catch (Exception var6) {
         if (LogUtils.isDebug()) {
            var6.printStackTrace();
         }
      }

      return true;
   }

   @Override
   public void onPermissionRequest(PermissionRequest var1) {
      if (var1 != null) {
         String[] var2 = var1.getResources();
         if (var2 != null && var2.length > 0) {
            HashSet var3 = new HashSet<>(Arrays.asList(var2));
            ArrayList var4 = new ArrayList(var3.size());
            if (var3.contains("android.webkit.resource.VIDEO_CAPTURE")) {
               var4.add("android.permission.CAMERA");
            }

            if (var3.contains("android.webkit.resource.AUDIO_CAPTURE")) {
               var4.add("android.permission.RECORD_AUDIO");
            }

            PermissionInterceptor var5 = this.mPermissionInterceptor;
            if (var5 == null || !var5.intercept(this.mWebView.getUrl(), var4.toArray(new String[0]), "onPermissionRequest")) {
               if (this.mAgentWebUIController.get() != null) {
                  this.mAgentWebUIController.get().onPermissionRequest(var1);
               }
            }
         } else {
            var1.deny();
         }
      }
   }

   @Override
   public void onPermissionRequestCanceled(PermissionRequest var1) {
      super.onPermissionRequestCanceled(var1);
   }

   @Override
   public void onProgressChanged(WebView var1, int var2) {
      super.onProgressChanged(var1, var2);
      IndicatorController var3 = this.mIndicatorController;
      if (var3 != null) {
         var3.progress(var1, var2);
      }
   }

   @Override
   public void onReachedMaxAppCacheSize(long var1, long var3, QuotaUpdater var5) {
      var5.updateQuota(var1 * 2L);
   }

   @Override
   public void onReceivedIcon(WebView var1, Bitmap var2) {
      super.onReceivedIcon(var1, var2);
   }

   @Override
   public void onReceivedTitle(WebView var1, String var2) {
      if (this.mIsWrapper) {
         super.onReceivedTitle(var1, var2);
      }
   }

   @Override
   public void onShowCustomView(View var1, CustomViewCallback var2) {
      IVideo var3 = this.mIVideo;
      if (var3 != null) {
         var3.onShowCustomView(var1, var2);
      }
   }

   @Override
   public boolean onShowFileChooser(WebView var1, ValueCallback<Uri[]> var2, FileChooserParams var3) {
      LogUtils.i(this.TAG, "openFileChooser>=5.0");
      return this.openFileChooserAboveL(var1, var2, var3);
   }

   @Override
   public void openFileChooser(ValueCallback<Uri> var1) {
      Log.i(this.TAG, "openFileChooser<3.0");
      this.createAndOpenCommonFileChooser(var1, "*/*");
   }

   @Override
   public void openFileChooser(ValueCallback var1, String var2) {
      Log.i(this.TAG, "openFileChooser>3.0");
      this.createAndOpenCommonFileChooser(var1, var2);
   }

   @Override
   public void openFileChooser(ValueCallback<Uri> var1, String var2, String var3) {
      LogUtils.i(this.TAG, "openFileChooser>=4.1");
      this.createAndOpenCommonFileChooser(var1, var2);
   }
}
