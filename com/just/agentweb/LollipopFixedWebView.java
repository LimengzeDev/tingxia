package com.just.agentweb;

import android.content.Context;
import android.content.res.Configuration;
import android.os.Build.VERSION;
import android.util.AttributeSet;
import android.webkit.WebView;

public class LollipopFixedWebView extends WebView {
   public LollipopFixedWebView(Context var1) {
      super(getFixedContext(var1));
   }

   public LollipopFixedWebView(Context var1, AttributeSet var2) {
      super(getFixedContext(var1), var2);
   }

   public LollipopFixedWebView(Context var1, AttributeSet var2, int var3) {
      super(getFixedContext(var1), var2, var3);
   }

   public LollipopFixedWebView(Context var1, AttributeSet var2, int var3, int var4) {
      super(getFixedContext(var1), var2, var3, var4);
   }

   public LollipopFixedWebView(Context var1, AttributeSet var2, int var3, boolean var4) {
      super(getFixedContext(var1), var2, var3, var4);
   }

   public static Context getFixedContext(Context var0) {
      int var1 = VERSION.SDK_INT;
      Context var2 = var0;
      if (var1 >= 21) {
         var2 = var0;
         if (var1 < 23) {
            var2 = var0.createConfigurationContext(new Configuration());
         }
      }

      return var2;
   }
}
