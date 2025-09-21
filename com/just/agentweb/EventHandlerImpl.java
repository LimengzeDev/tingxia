package com.just.agentweb;

import android.view.KeyEvent;
import android.webkit.WebView;

public class EventHandlerImpl implements IEventHandler {
   private EventInterceptor mEventInterceptor;
   private WebView mWebView;

   public EventHandlerImpl(WebView var1, EventInterceptor var2) {
      this.mWebView = var1;
      this.mEventInterceptor = var2;
   }

   public static final EventHandlerImpl getInstantce(WebView var0, EventInterceptor var1) {
      return new EventHandlerImpl(var0, var1);
   }

   @Override
   public boolean back() {
      EventInterceptor var1 = this.mEventInterceptor;
      if (var1 != null && var1.event()) {
         return true;
      } else {
         WebView var2 = this.mWebView;
         if (var2 != null && var2.canGoBack()) {
            this.mWebView.goBack();
            return true;
         } else {
            return false;
         }
      }
   }

   @Override
   public boolean onKeyDown(int var1, KeyEvent var2) {
      return var1 == 4 ? this.back() : false;
   }
}
