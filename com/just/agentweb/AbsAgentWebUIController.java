package com.just.agentweb;

import android.app.Activity;
import android.app.Dialog;
import android.net.http.SslError;
import android.os.Handler.Callback;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;

public abstract class AbsAgentWebUIController {
   public static boolean HAS_DESIGN_LIB;
   protected String TAG;
   private Activity mActivity;
   protected AbsAgentWebUIController mAgentWebUIControllerDelegate;
   private volatile boolean mIsBindWebParent = false;
   private WebParentLayout mWebParentLayout;

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   static {
      label24:
      try {
         Class.forName("com.google.android.material.snackbar.Snackbar");
         Class.forName("com.google.android.material.bottomsheet.BottomSheetDialog");
         HAS_DESIGN_LIB = true;
      } catch (Throwable var2) {
         HAS_DESIGN_LIB = false;
         if (LogUtils.isDebug()) {
            var2.printStackTrace();
         }
         break label24;
      }
   }

   public AbsAgentWebUIController() {
      this.TAG = this.getClass().getSimpleName();
   }

   protected abstract void bindSupportWebParent(WebParentLayout var1, Activity var2);

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   final void bindWebParent(WebParentLayout var1, Activity var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (!this.mIsBindWebParent) {
            this.mIsBindWebParent = true;
            this.mWebParentLayout = var1;
            this.mActivity = var2;
            this.bindSupportWebParent(var1, var2);
         }
      } finally {
         // $VF: monitorexit
      }
   }

   protected AbsAgentWebUIController create() {
      Object var1;
      if (HAS_DESIGN_LIB) {
         var1 = new DefaultDesignUIController();
      } else {
         var1 = new DefaultUIController();
      }

      return (AbsAgentWebUIController)var1;
   }

   protected AbsAgentWebUIController getDelegate() {
      AbsAgentWebUIController var2 = this.mAgentWebUIControllerDelegate;
      AbsAgentWebUIController var1 = var2;
      if (var2 == null) {
         var1 = this.create();
         this.mAgentWebUIControllerDelegate = var1;
      }

      return var1;
   }

   public abstract void onCancelLoading();

   public abstract void onForceDownloadAlert(String var1, Callback var2);

   public abstract void onJsAlert(WebView var1, String var2, String var3);

   public abstract void onJsConfirm(WebView var1, String var2, String var3, JsResult var4);

   public abstract void onJsPrompt(WebView var1, String var2, String var3, String var4, JsPromptResult var5);

   public abstract void onLoading(String var1);

   public abstract void onMainFrameError(WebView var1, int var2, String var3, String var4);

   public abstract void onOpenPagePrompt(WebView var1, String var2, Callback var3);

   public abstract void onPermissionRequest(PermissionRequest var1);

   public abstract void onPermissionsDeny(String[] var1, String var2, String var3);

   public abstract void onSelectItemsPrompt(WebView var1, String var2, String[] var3, Callback var4);

   public abstract void onShowMainFrame();

   public abstract void onShowMessage(String var1, String var2);

   public abstract void onShowSslCertificateErrorDialog(WebView var1, SslErrorHandler var2, SslError var3);

   protected void toDismissDialog(Dialog var1) {
      if (var1 != null && var1.isShowing()) {
         var1.dismiss();
      }
   }

   protected void toShowDialog(Dialog var1) {
      if (var1 != null && !var1.isShowing()) {
         var1.show();
      }
   }
}
