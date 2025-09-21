package com.yfoo.appupdate.util;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.util.AttributeSet;
import android.util.Log;
import android.webkit.JavascriptInterface;
import android.webkit.WebChromeClient;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import java.io.PrintStream;
import java.util.concurrent.TimeUnit;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.json.JSONObject;

public class ParseWebView extends WebView {
   String link = "";
   OkHttpClient okHttpClient;
   ParseWebView.OnCallBack onCallBack = null;

   public ParseWebView(Context var1) {
      super(var1);
      this.okHttpClient = null;
      this.init();
   }

   public ParseWebView(Context var1, AttributeSet var2) {
      super(var1, var2);
      this.okHttpClient = null;
      this.init();
   }

   public ParseWebView(Context var1, AttributeSet var2, int var3) {
      super(var1, var2, var3);
      this.okHttpClient = null;
      this.init();
   }

   public ParseWebView(Context var1, AttributeSet var2, int var3, int var4) {
      super(var1, var2, var3, var4);
      this.okHttpClient = null;
      this.init();
   }

   public ParseWebView(Context var1, AttributeSet var2, int var3, boolean var4) {
      super(var1, var2, var3, var4);
      this.okHttpClient = null;
      this.init();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @JavascriptInterface
   public String ajax(String var1) {
      JSONObject var2;
      Request.Builder var3;
      String var4;
      label71: {
         try {
            var2 = new JSONObject(var1);
            Request.Builder var13 = new Request.Builder();
            var3 = var13.url(var2.getString("url"));
            var4 = var2.getString("method");
            if (var2.has("data")) {
               var14 = RequestBody.create(MediaType.parse("application/x-www-form-urlencoded"), var2.getString("data"));
               break label71;
            }
         } catch (Exception var12) {
            boolean var10001 = false;
            return "{}";
         }

         var14 = null;
      }

      label62: {
         try {
            var15 = var3.method(var4, var14);
            if (!var2.has("header")) {
               break label62;
            }

            var21 = var2.getJSONObject("header");
            var17 = var21.keys();
         } catch (Exception var11) {
            boolean var23 = false;
            return "{}";
         }

         while (true) {
            try {
               if (!var17.hasNext()) {
                  break;
               }

               String var19 = (String)var17.next();
               var15.addHeader(var19, var21.getString(var19));
            } catch (Exception var10) {
               boolean var24 = false;
               return "{}";
            }
         }
      }

      Response var5;
      try {
         var5 = this.okHttpClient.newCall(var15.build()).execute();
         var20 = new JSONObject();
         var16 = new JSONObject();
         var22 = var5.headers().names().iterator();
      } catch (Exception var8) {
         boolean var25 = false;
         return "{}";
      }

      while (true) {
         try {
            if (!var22.hasNext()) {
               break;
            }

            var18 = (String)var22.next();
         } catch (Exception var9) {
            boolean var26 = false;
            return "{}";
         }

         if (var18 != null) {
            try {
               var16.put(var18, var5.headers().get(var18));
            } catch (Exception var7) {
               boolean var27 = false;
               return "{}";
            }
         }
      }

      try {
         var20.put("header", var16);
         var20.put("body", var5.body().string());
         return var20.toString();
      } catch (Exception var6) {
         boolean var28 = false;
         return "{}";
      }
   }

   @JavascriptInterface
   public void error(String var1) {
      if (this.onCallBack != null) {
         new Handler(Looper.getMainLooper()).post(new ParseWebView$$ExternalSyntheticLambda0(this, var1));
      }

      PrintStream var3 = System.out;
      StringBuilder var2 = new StringBuilder();
      var2.append("error ");
      var2.append(var1);
      var3.println(var2.toString());
   }

   @JavascriptInterface
   public String getTarget() {
      return this.link;
   }

   void init() {
      this.okHttpClient = new OkHttpClient.Builder()
         .connectTimeout(5000L, TimeUnit.MILLISECONDS)
         .readTimeout(5000L, TimeUnit.MILLISECONDS)
         .followRedirects(false)
         .build();
      WebSettings var1 = this.getSettings();
      var1.setJavaScriptEnabled(true);
      var1.setCacheMode(2);
      this.setWebChromeClient(new WebChromeClient(this) {
         final ParseWebView this$0;

         {
            this.this$0 = var1;
         }
      });
      this.setWebViewClient(new WebViewClient());
      this.addJavascriptInterface(this, "app");
   }

   public void paresLink(String var1) {
      this.link = var1;
      this.loadUrl("https://company.1foo.com/page/lanzous.html");
      Log.d("paresLink:", this.link);
   }

   public void setOnCallBack(ParseWebView.OnCallBack var1) {
      this.onCallBack = var1;
   }

   @JavascriptInterface
   public void success(String var1) {
      if (this.onCallBack != null) {
         new Handler(Looper.getMainLooper()).post(new ParseWebView$$ExternalSyntheticLambda1(this, var1));
      }
   }

   public interface OnCallBack {
      void onError(String var1);

      void onSuccess(String var1);
   }
}
