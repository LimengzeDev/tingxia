package com.just.agentweb;

import android.app.Activity;
import android.net.http.SslError;
import android.os.Handler.Callback;
import android.webkit.JsPromptResult;
import android.webkit.JsResult;
import android.webkit.PermissionRequest;
import android.webkit.SslErrorHandler;
import android.webkit.WebView;

public class AgentWebUIControllerImplBase extends AbsAgentWebUIController {
   public static AbsAgentWebUIController build() {
      return new AgentWebUIControllerImplBase();
   }

   @Override
   protected void bindSupportWebParent(WebParentLayout var1, Activity var2) {
      this.getDelegate().bindSupportWebParent(var1, var2);
   }

   @Override
   public void onCancelLoading() {
      this.getDelegate().onCancelLoading();
   }

   @Override
   public void onForceDownloadAlert(String var1, Callback var2) {
      this.getDelegate().onForceDownloadAlert(var1, var2);
   }

   @Override
   public void onJsAlert(WebView var1, String var2, String var3) {
      this.getDelegate().onJsAlert(var1, var2, var3);
   }

   @Override
   public void onJsConfirm(WebView var1, String var2, String var3, JsResult var4) {
      this.getDelegate().onJsConfirm(var1, var2, var3, var4);
   }

   @Override
   public void onJsPrompt(WebView var1, String var2, String var3, String var4, JsPromptResult var5) {
      this.getDelegate().onJsPrompt(var1, var2, var3, var4, var5);
   }

   @Override
   public void onLoading(String var1) {
      this.getDelegate().onLoading(var1);
   }

   @Override
   public void onMainFrameError(WebView var1, int var2, String var3, String var4) {
      this.getDelegate().onMainFrameError(var1, var2, var3, var4);
   }

   @Override
   public void onOpenPagePrompt(WebView var1, String var2, Callback var3) {
      this.getDelegate().onOpenPagePrompt(var1, var2, var3);
   }

   @Override
   public void onPermissionRequest(PermissionRequest var1) {
      this.getDelegate().onPermissionRequest(var1);
   }

   @Override
   public void onPermissionsDeny(String[] var1, String var2, String var3) {
      this.getDelegate().onPermissionsDeny(var1, var2, var3);
   }

   @Override
   public void onSelectItemsPrompt(WebView var1, String var2, String[] var3, Callback var4) {
      this.getDelegate().onSelectItemsPrompt(var1, var2, var3, var4);
   }

   @Override
   public void onShowMainFrame() {
      this.getDelegate().onShowMainFrame();
   }

   @Override
   public void onShowMessage(String var1, String var2) {
      this.getDelegate().onShowMessage(var1, var2);
   }

   @Override
   public void onShowSslCertificateErrorDialog(WebView var1, SslErrorHandler var2, SslError var3) {
      this.getDelegate().onShowSslCertificateErrorDialog(var1, var2, var3);
   }
}
