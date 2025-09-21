package com.just.agentweb;

public class MiddlewareWebChromeBase extends WebChromeClientDelegate {
   private MiddlewareWebChromeBase mMiddlewareWebChromeBase;

   protected MiddlewareWebChromeBase() {
      super(null);
   }

   protected MiddlewareWebChromeBase(android.webkit.WebChromeClient var1) {
      super(var1);
   }

   final MiddlewareWebChromeBase enq(MiddlewareWebChromeBase var1) {
      this.setDelegate(var1);
      this.mMiddlewareWebChromeBase = var1;
      return var1;
   }

   final MiddlewareWebChromeBase next() {
      return this.mMiddlewareWebChromeBase;
   }

   @Override
   final void setDelegate(android.webkit.WebChromeClient var1) {
      super.setDelegate(var1);
   }
}
