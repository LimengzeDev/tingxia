package com.just.agentweb;

import android.webkit.WebView;
import java.util.Map;
import java.util.Map.Entry;

public class JsInterfaceHolderImpl extends JsBaseInterfaceHolder {
   private static final String TAG = "JsInterfaceHolderImpl";
   private AgentWeb.SecurityType mSecurityType;
   private WebCreator mWebCreator;
   private WebView mWebView;

   JsInterfaceHolderImpl(WebCreator var1, AgentWeb.SecurityType var2) {
      super(var1, var2);
      this.mWebCreator = var1;
      this.mWebView = var1.getWebView();
      this.mSecurityType = var2;
   }

   private JsInterfaceHolder addJavaObjectDirect(String var1, Object var2) {
      String var3 = TAG;
      StringBuilder var4 = new StringBuilder();
      var4.append("k:");
      var4.append(var1);
      var4.append("  v:");
      var4.append(var2);
      LogUtils.i(var3, var4.toString());
      this.mWebView.addJavascriptInterface(var2, var1);
      return this;
   }

   static JsInterfaceHolderImpl getJsInterfaceHolder(WebCreator var0, AgentWeb.SecurityType var1) {
      return new JsInterfaceHolderImpl(var0, var1);
   }

   @Override
   public JsInterfaceHolder addJavaObject(String var1, Object var2) {
      if (!this.checkSecurity()) {
         return this;
      } else if (this.checkObject(var2)) {
         this.addJavaObjectDirect(var1, var2);
         return this;
      } else {
         throw new JsInterfaceObjectException(
            "this object has not offer method javascript to call , please check addJavascriptInterface annotation was be added"
         );
      }
   }

   @Override
   public JsInterfaceHolder addJavaObjects(Map<String, Object> var1) {
      if (!this.checkSecurity()) {
         LogUtils.e(TAG, "The injected object is not safe, give up injection");
         return this;
      } else {
         for (Entry var2 : var1.entrySet()) {
            Object var4 = var2.getValue();
            if (!this.checkObject(var4)) {
               throw new JsInterfaceObjectException(
                  "This object has not offer method javascript to call ,please check addJavascriptInterface annotation was be added"
               );
            }

            this.addJavaObjectDirect((String)var2.getKey(), var4);
         }

         return this;
      }
   }
}
