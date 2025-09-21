package com.just.agentweb;

import android.os.Build.VERSION;
import android.webkit.ValueCallback;
import android.webkit.WebView;

public abstract class BaseJsAccessEntrace implements JsAccessEntrace {
   public static final String TAG = "BaseJsAccessEntrace";
   private WebView mWebView;

   BaseJsAccessEntrace(WebView var1) {
      this.mWebView = var1;
   }

   private String concat(String... var1) {
      StringBuilder var4 = new StringBuilder();

      for (int var2 = 0; var2 < var1.length; var2++) {
         String var3 = var1[var2];
         if (!AgentWebUtils.isJson(var3)) {
            var4.append("\"");
            var4.append(var3);
            var4.append("\"");
         } else {
            var4.append(var3);
         }

         if (var2 != var1.length - 1) {
            var4.append(" , ");
         }
      }

      return var4.toString();
   }

   private void evaluateJs(String var1, ValueCallback<String> var2) {
      this.mWebView.evaluateJavascript(var1, new ValueCallback<String>(this, var2) {
         final BaseJsAccessEntrace this$0;
         final ValueCallback val$callback;

         {
            this.this$0 = var1;
            this.val$callback = var2;
         }

         public void onReceiveValue(String var1) {
            ValueCallback var2 = this.val$callback;
            if (var2 != null) {
               var2.onReceiveValue(var1);
            }
         }
      });
   }

   private void loadJs(String var1) {
      this.mWebView.loadUrl(var1);
   }

   @Override
   public void callJs(String var1) {
      this.callJs(var1, null);
   }

   @Override
   public void callJs(String var1, ValueCallback<String> var2) {
      if (VERSION.SDK_INT >= 19) {
         this.evaluateJs(var1, var2);
      } else {
         this.loadJs(var1);
      }
   }

   @Override
   public void quickCallJs(String var1) {
      this.quickCallJs(var1, null);
   }

   @Override
   public void quickCallJs(String var1, ValueCallback<String> var2, String... var3) {
      StringBuilder var4 = new StringBuilder();
      StringBuilder var5 = new StringBuilder();
      var5.append("javascript:");
      var5.append(var1);
      var4.append(var5.toString());
      if (var3 != null && var3.length != 0) {
         var4.append("(");
         var4.append(this.concat(var3));
         var1 = ")";
      } else {
         var1 = "()";
      }

      var4.append(var1);
      this.callJs(var4.toString(), var2);
   }

   @Override
   public void quickCallJs(String var1, String... var2) {
      this.quickCallJs(var1, null, var2);
   }
}
