package com.just.agentweb;

import android.content.Context;
import android.graphics.Bitmap;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Pair;
import android.view.ViewGroup;
import android.view.accessibility.AccessibilityManager;
import android.webkit.JsPromptResult;
import android.webkit.WebBackForwardList;
import android.webkit.WebView;
import android.widget.Toast;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.net.URI;
import java.net.URLEncoder;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.json.JSONObject;

public class AgentWebView extends LollipopFixedWebView {
   private static final String TAG = "AgentWebView";
   private AgentWebView.FixedOnReceivedTitle mFixedOnReceivedTitle;
   private Map<String, String> mInjectJavaScripts;
   private Boolean mIsAccessibilityEnabledOriginal;
   private boolean mIsInited;
   private Map<String, JsCallJava> mJsCallJavas;

   public AgentWebView(Context var1) {
      this(var1, null);
   }

   public AgentWebView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.removeSearchBoxJavaBridge();
      this.mIsInited = true;
      this.mFixedOnReceivedTitle = new AgentWebView.FixedOnReceivedTitle();
   }

   private void fixedStillAttached() {
      if (this.getParent() instanceof ViewGroup) {
         ((ViewGroup)this.getParent()).removeAllViewsInLayout();
      }
   }

   private void injectExtraJavaScript() {
      for (Entry var2 : this.mInjectJavaScripts.entrySet()) {
         this.loadUrl(this.buildNotRepeatInjectJS((String)var2.getKey(), (String)var2.getValue()));
      }
   }

   private void injectJavaScript() {
      for (Entry var2 : this.mJsCallJavas.entrySet()) {
         this.loadUrl(this.buildNotRepeatInjectJS((String)var2.getKey(), ((JsCallJava)var2.getValue()).getPreloadInterfaceJs()));
      }
   }

   private boolean isAccessibilityEnabled() {
      return ((AccessibilityManager)this.getContext().getSystemService("accessibility")).isEnabled();
   }

   public static Pair<Boolean, String> isWebViewPackageException(Throwable var0) {
      String var1;
      if (var0.getCause() == null) {
         var1 = var0.toString();
      } else {
         var1 = var0.getCause().toString();
      }

      String var2 = Log.getStackTraceString(var0);
      if (!var2.contains("android.content.pm.PackageManager$NameNotFoundException")
         && !var2.contains("java.lang.RuntimeException: Cannot load WebView")
         && !var2.contains("android.webkit.WebViewFactory$MissingWebViewPackageException: Failed to load WebView provider: No WebView installed")) {
         return new Pair(Boolean.FALSE, var1);
      } else {
         LogUtils.safeCheckCrash(TAG, "isWebViewPackageException", var0);
         Boolean var4 = Boolean.TRUE;
         StringBuilder var3 = new StringBuilder();
         var3.append("WebView load failed, ");
         var3.append(var1);
         return new Pair(var4, var3.toString());
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private void releaseConfigCallback() {
      IllegalAccessException var2;
      label83: {
         int var1 = VERSION.SDK_INT;
         NoSuchFieldException var11;
         if (var1 < 16) {
            try {
               Field var12 = WebView.class
                  .getDeclaredField("mWebViewCore")
                  .getType()
                  .getDeclaredField("mBrowserFrame")
                  .getType()
                  .getDeclaredField("sConfigCallback");
               var12.setAccessible(true);
               var12.set(null, null);
               return;
            } catch (NoSuchFieldException var3) {
               var11 = var3;
               if (!LogUtils.isDebug()) {
                  return;
               }
            } catch (IllegalAccessException var4) {
               var2 = var4;
               if (!LogUtils.isDebug()) {
                  return;
               }
               break label83;
            }
         } else {
            label84: {
               if (var1 >= 19) {
                  return;
               }

               ClassNotFoundException var15;
               label59: {
                  label58: {
                     label67: {
                        try {
                           var13 = Class.forName("android.webkit.BrowserFrame").getDeclaredField("sConfigCallback");
                        } catch (NoSuchFieldException var8) {
                           var16 = var8;
                           boolean var18 = false;
                           break label67;
                        } catch (ClassNotFoundException var9) {
                           var15 = var9;
                           boolean var17 = false;
                           break label59;
                        } catch (IllegalAccessException var10) {
                           var10000 = var10;
                           boolean var10001 = false;
                           break label58;
                        }

                        if (var13 == null) {
                           return;
                        }

                        try {
                           var13.setAccessible(true);
                           var13.set(null, null);
                           return;
                        } catch (NoSuchFieldException var5) {
                           var16 = var5;
                           boolean var21 = false;
                        } catch (ClassNotFoundException var6) {
                           var15 = var6;
                           boolean var20 = false;
                           break label59;
                        } catch (IllegalAccessException var7) {
                           var10000 = var7;
                           boolean var19 = false;
                           break label58;
                        }
                     }

                     var11 = var16;
                     if (!LogUtils.isDebug()) {
                        return;
                     }
                     break label84;
                  }

                  var2 = var10000;
                  if (!LogUtils.isDebug()) {
                     return;
                  }
                  break label83;
               }

               ClassNotFoundException var14 = var15;
               if (LogUtils.isDebug()) {
                  var14.printStackTrace();
               }

               return;
            }
         }

         var11.printStackTrace();
         return;
      }

      var2.printStackTrace();
   }

   private void resetAccessibilityEnabled() {
      Boolean var1 = this.mIsAccessibilityEnabledOriginal;
      if (var1 != null) {
         this.setAccessibilityEnabled(var1);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void setAccessibilityEnabled(boolean var1) {
      AccessibilityManager var2 = (AccessibilityManager)this.getContext().getSystemService("accessibility");

      label27:
      try {
         Method var3 = var2.getClass().getDeclaredMethod("setAccessibilityState", boolean.class);
         var3.setAccessible(true);
         var3.invoke(var2, var1);
         var3.setAccessible(false);
      } catch (Throwable var5) {
         if (LogUtils.isDebug()) {
            LogUtils.e(TAG, "setAccessibilityEnabled", var5);
         }
         break label27;
      }
   }

   public void addInjectJavaScript(String var1) {
      if (this.mInjectJavaScripts == null) {
         this.mInjectJavaScripts = new HashMap<>();
      }

      this.mInjectJavaScripts.put(String.valueOf(var1.hashCode()), var1);
      this.injectExtraJavaScript();
   }

   @Deprecated
   public final void addJavascriptInterface(Object var1, String var2) {
      if (VERSION.SDK_INT >= 17) {
         super.addJavascriptInterface(var1, var2);
         Log.i(TAG, "注入");
      } else {
         String var3 = TAG;
         StringBuilder var4 = new StringBuilder();
         var4.append("use mJsCallJavas:");
         var4.append(var2);
         Log.i(var3, var4.toString());
         var4 = new StringBuilder();
         var4.append("addJavascriptInterface:");
         var4.append(var1);
         var4.append("   interfaceName:");
         var4.append(var2);
         LogUtils.i(var3, var4.toString());
         if (this.mJsCallJavas == null) {
            this.mJsCallJavas = new HashMap<>();
         }

         this.mJsCallJavas.put(var2, new JsCallJava(var1, var2));
         this.injectJavaScript();
         if (LogUtils.isDebug()) {
            var4 = new StringBuilder();
            var4.append("injectJavaScript, addJavascriptInterface.interfaceObj = ");
            var4.append(var1);
            var4.append(", interfaceName = ");
            var4.append(var2);
            Log.d(var3, var4.toString());
         }

         this.addJavascriptInterfaceSupport(var1, var2);
      }
   }

   protected void addJavascriptInterfaceSupport(Object var1, String var2) {
   }

   public String buildNotRepeatInjectJS(String var1, String var2) {
      var1 = String.format("__injectFlag_%1$s__", var1);
      StringBuilder var3 = new StringBuilder();
      var3.append("javascript:try{(function(){if(window.");
      var3.append(var1);
      var3.append("){console.log('");
      var3.append(var1);
      var3.append(" has been injected');return;}window.");
      var3.append(var1);
      var3.append("=true;");
      var3.append(var2);
      var3.append("}())}catch(e){console.warn(e)}");
      return var3.toString();
   }

   public String buildTryCatchInjectJS(String var1) {
      StringBuilder var2 = new StringBuilder();
      var2.append("javascript:try{");
      var2.append(var1);
      var2.append("}catch(e){console.warn(e)}");
      return var2.toString();
   }

   public void clearHistory() {
      if (this.mIsInited) {
         super.clearHistory();
      }
   }

   public void destroy() {
      this.setVisibility(8);
      Map var1 = this.mJsCallJavas;
      if (var1 != null) {
         var1.clear();
      }

      var1 = this.mInjectJavaScripts;
      if (var1 != null) {
         var1.clear();
      }

      this.removeAllViewsInLayout();
      this.fixedStillAttached();
      this.releaseConfigCallback();
      if (this.mIsInited) {
         this.resetAccessibilityEnabled();
         LogUtils.i(TAG, "destroy web");
         super.destroy();
      }
   }

   protected void fixedAccessibilityInjectorException() {
      if (VERSION.SDK_INT == 17 && this.mIsAccessibilityEnabledOriginal == null && this.isAccessibilityEnabled()) {
         this.mIsAccessibilityEnabledOriginal = Boolean.TRUE;
         this.setAccessibilityEnabled(false);
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void fixedAccessibilityInjectorExceptionForOnPageFinished(String var1) {
      if (VERSION.SDK_INT == 16 && this.getSettings().getJavaScriptEnabled() && this.mIsAccessibilityEnabledOriginal == null && this.isAccessibilityEnabled()) {
         label45:
         try {
            try {
               URI var9 = new URI(var1);
               URLEncoder.encode(String.valueOf(var9), "utf-8");
            } catch (IllegalArgumentException var7) {
               if ("bad parameter".equals(var7.getMessage())) {
                  this.mIsAccessibilityEnabledOriginal = Boolean.TRUE;
                  this.setAccessibilityEnabled(false);
                  String var2 = TAG;
                  StringBuilder var4 = new StringBuilder();
                  var4.append("fixedAccessibilityInjectorExceptionForOnPageFinished.url = ");
                  var4.append(var1);
                  LogUtils.safeCheckCrash(var2, var4.toString(), var7);
               }
            }
         } catch (Throwable var8) {
            if (LogUtils.isDebug()) {
               LogUtils.e(TAG, "fixedAccessibilityInjectorExceptionForOnPageFinished", var8);
            }
            break label45;
         }
      }
   }

   public boolean isPrivateBrowsingEnabled() {
      return VERSION.SDK_INT == 15 && this.getSettings() == null ? false : super.isPrivateBrowsingEnabled();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   protected boolean removeSearchBoxJavaBridge() {
      Exception var10000;
      label30: {
         int var1;
         try {
            var1 = VERSION.SDK_INT;
         } catch (Exception var4) {
            var10000 = var4;
            boolean var10001 = false;
            break label30;
         }

         if (var1 < 11 || var1 >= 17) {
            return false;
         }

         try {
            this.getClass().getMethod("removeJavascriptInterface", String.class).invoke(this, "searchBoxJavaBridge_");
            return true;
         } catch (Exception var3) {
            var10000 = var3;
            boolean var5 = false;
         }
      }

      Exception var2 = var10000;
      if (LogUtils.isDebug()) {
         var2.printStackTrace();
      }

      return false;
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void setOverScrollMode(int var1) {
      try {
         super.setOverScrollMode(var1);
      } catch (Throwable var5) {
         Pair var3 = isWebViewPackageException(var5);
         if (!(Boolean)var3.first) {
            throw var5;
         }

         Toast.makeText(this.getContext(), (CharSequence)var3.second, 0).show();
         this.destroy();
         return;
      }
   }

   public final void setWebChromeClient(android.webkit.WebChromeClient var1) {
      AgentWebView.AgentWebChrome var2 = new AgentWebView.AgentWebChrome(this);
      var2.setDelegate(var1);
      this.mFixedOnReceivedTitle.setWebChromeClient(var1);
      super.setWebChromeClient(var2);
      this.setWebChromeClientSupport(var2);
   }

   protected final void setWebChromeClientSupport(android.webkit.WebChromeClient var1) {
   }

   public final void setWebViewClient(android.webkit.WebViewClient var1) {
      AgentWebView.AgentWebClient var2 = new AgentWebView.AgentWebClient(this);
      var2.setDelegate(var1);
      super.setWebViewClient(var2);
      this.setWebViewClientSupport(var2);
   }

   public final void setWebViewClientSupport(android.webkit.WebViewClient var1) {
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected void trySetWebDebuggEnabled() {
      if (LogUtils.isDebug() && VERSION.SDK_INT >= 19) {
         label28:
         try {
            WebView.class.getMethod("setWebContentsDebuggingEnabled", boolean.class).invoke(null, Boolean.TRUE);
         } catch (Throwable var3) {
            if (LogUtils.isDebug()) {
               var3.printStackTrace();
            }
            break label28;
         }
      }
   }

   public static class AgentWebChrome extends MiddlewareWebChromeBase {
      private AgentWebView mAgentWebView;

      private AgentWebChrome(AgentWebView var1) {
         this.mAgentWebView = var1;
      }

      @Override
      public boolean onJsPrompt(WebView var1, String var2, String var3, String var4, JsPromptResult var5) {
         String var7 = AgentWebView.TAG;
         StringBuilder var6 = new StringBuilder();
         var6.append("onJsPrompt:");
         var6.append(var2);
         var6.append("  message:");
         var6.append(var3);
         var6.append("  d:");
         var6.append(var4);
         var6.append("  ");
         Log.i(var7, var6.toString());
         if (this.mAgentWebView.mJsCallJavas != null && JsCallJava.isSafeWebViewCallMsg(var3)) {
            JSONObject var8 = JsCallJava.getMsgJSONObject(var3);
            var3 = JsCallJava.getInterfacedName(var8);
            if (var3 != null) {
               JsCallJava var10 = this.mAgentWebView.mJsCallJavas.get(var3);
               if (var10 != null) {
                  var5.confirm(var10.call(var1, var8));
               }
            }

            return true;
         } else {
            return super.onJsPrompt(var1, var2, var3, var4, var5);
         }
      }

      @Override
      public void onProgressChanged(WebView var1, int var2) {
         if (this.mAgentWebView.mJsCallJavas != null) {
            this.mAgentWebView.injectJavaScript();
            if (LogUtils.isDebug()) {
               String var3 = AgentWebView.TAG;
               StringBuilder var4 = new StringBuilder();
               var4.append("injectJavaScript, onProgressChanged.newProgress = ");
               var4.append(var2);
               var4.append(", url = ");
               var4.append(var1.getUrl());
               Log.d(var3, var4.toString());
            }
         }

         if (this.mAgentWebView.mInjectJavaScripts != null) {
            this.mAgentWebView.injectExtraJavaScript();
         }

         super.onProgressChanged(var1, var2);
      }

      @Override
      public void onReceivedTitle(WebView var1, String var2) {
         this.mAgentWebView.mFixedOnReceivedTitle.onReceivedTitle();
         super.onReceivedTitle(var1, var2);
      }
   }

   public static class AgentWebClient extends MiddlewareWebClientBase {
      private AgentWebView mAgentWebView;

      private AgentWebClient(AgentWebView var1) {
         this.mAgentWebView = var1;
      }

      @Override
      public void onPageFinished(WebView var1, String var2) {
         super.onPageFinished(var1, var2);
         this.mAgentWebView.mFixedOnReceivedTitle.onPageFinished(var1);
         if (LogUtils.isDebug()) {
            var2 = AgentWebView.TAG;
            StringBuilder var3 = new StringBuilder();
            var3.append("onPageFinished.url = ");
            var3.append(var1.getUrl());
            Log.d(var2, var3.toString());
         }
      }

      @Override
      public void onPageStarted(WebView var1, String var2, Bitmap var3) {
         super.onPageStarted(var1, var2, var3);
         if (this.mAgentWebView.mJsCallJavas != null) {
            this.mAgentWebView.injectJavaScript();
            if (LogUtils.isDebug()) {
               String var4 = AgentWebView.TAG;
               StringBuilder var5 = new StringBuilder();
               var5.append("injectJavaScript, onPageStarted.url = ");
               var5.append(var1.getUrl());
               Log.d(var4, var5.toString());
            }
         }

         if (this.mAgentWebView.mInjectJavaScripts != null) {
            this.mAgentWebView.injectExtraJavaScript();
         }

         this.mAgentWebView.mFixedOnReceivedTitle.onPageStarted();
         this.mAgentWebView.fixedAccessibilityInjectorExceptionForOnPageFinished(var2);
      }
   }

   private static class FixedOnReceivedTitle {
      private boolean mIsOnReceivedTitle;
      private android.webkit.WebChromeClient mWebChromeClient;

      private FixedOnReceivedTitle() {
      }

      public void onPageFinished(WebView var1) {
         if (!this.mIsOnReceivedTitle && this.mWebChromeClient != null) {
            Object var3 = null;

            WebBackForwardList var2;
            try {
               var2 = var1.copyBackForwardList();
            } catch (NullPointerException var5) {
               var2 = (WebBackForwardList)var3;
               if (LogUtils.isDebug()) {
                  var5.printStackTrace();
                  var2 = (WebBackForwardList)var3;
               }
            }

            if (var2 != null && var2.getSize() > 0 && var2.getCurrentIndex() >= 0 && var2.getItemAtIndex(var2.getCurrentIndex()) != null) {
               String var6 = var2.getItemAtIndex(var2.getCurrentIndex()).getTitle();
               this.mWebChromeClient.onReceivedTitle(var1, var6);
            }
         }
      }

      public void onPageStarted() {
         this.mIsOnReceivedTitle = false;
      }

      public void onReceivedTitle() {
         this.mIsOnReceivedTitle = true;
      }

      public void setWebChromeClient(android.webkit.WebChromeClient var1) {
         this.mWebChromeClient = var1;
      }
   }
}
