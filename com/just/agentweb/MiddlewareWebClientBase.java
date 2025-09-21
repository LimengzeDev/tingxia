package com.just.agentweb;

public class MiddlewareWebClientBase extends WebViewClientDelegate {
   private static String TAG;
   private MiddlewareWebClientBase mMiddleWrareWebClientBase;

   protected MiddlewareWebClientBase() {
      super(null);
   }

   protected MiddlewareWebClientBase(android.webkit.WebViewClient var1) {
      super(var1);
   }

   MiddlewareWebClientBase(MiddlewareWebClientBase var1) {
      super(var1);
      this.mMiddleWrareWebClientBase = var1;
   }

   final MiddlewareWebClientBase enq(MiddlewareWebClientBase var1) {
      this.setDelegate(var1);
      this.mMiddleWrareWebClientBase = var1;
      return var1;
   }

   final MiddlewareWebClientBase next() {
      return this.mMiddleWrareWebClientBase;
   }

   @Override
   final void setDelegate(android.webkit.WebViewClient var1) {
      super.setDelegate(var1);
   }
}
