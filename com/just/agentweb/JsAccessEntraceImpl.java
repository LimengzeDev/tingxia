package com.just.agentweb;

import android.os.Handler;
import android.os.Looper;
import android.webkit.ValueCallback;
import android.webkit.WebView;

public class JsAccessEntraceImpl extends BaseJsAccessEntrace {
   private Handler mHandler = new Handler(Looper.getMainLooper());
   private WebView mWebView;

   private JsAccessEntraceImpl(WebView var1) {
      super(var1);
      this.mWebView = var1;
   }

   public static JsAccessEntraceImpl getInstance(WebView var0) {
      return new JsAccessEntraceImpl(var0);
   }

   private void safeCallJs(String var1, ValueCallback var2) {
      this.mHandler.post(new Runnable(this, var1, var2) {
         final JsAccessEntraceImpl this$0;
         final String val$s;
         final ValueCallback val$valueCallback;

         {
            this.this$0 = var1;
            this.val$s = var2;
            this.val$valueCallback = var3;
         }

         @Override
         public void run() {
            this.this$0.callJs(this.val$s, this.val$valueCallback);
         }
      });
   }

   @Override
   public void callJs(String var1, ValueCallback<String> var2) {
      if (Thread.currentThread() != Looper.getMainLooper().getThread()) {
         this.safeCallJs(var1, var2);
      } else {
         super.callJs(var1, var2);
      }
   }
}
