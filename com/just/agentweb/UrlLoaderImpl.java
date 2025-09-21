package com.just.agentweb;

import android.os.Handler;
import android.os.Looper;
import android.webkit.WebView;
import java.util.Map;

public class UrlLoaderImpl implements IUrlLoader {
   public static final String TAG = "UrlLoaderImpl";
   private Handler mHandler = null;
   private HttpHeaders mHttpHeaders;
   private WebView mWebView;

   UrlLoaderImpl(WebView var1, HttpHeaders var2) {
      this.mWebView = var1;
      this.mHttpHeaders = var2;
      if (var2 == null) {
         this.mHttpHeaders = HttpHeaders.create();
      }

      this.mHandler = new Handler(Looper.getMainLooper());
   }

   private void safeLoadUrl(String var1) {
      this.mHandler.post(new Runnable(this, var1) {
         final UrlLoaderImpl this$0;
         final String val$url;

         {
            this.this$0 = var1;
            this.val$url = var2;
         }

         @Override
         public void run() {
            this.this$0.loadUrl(this.val$url);
         }
      });
   }

   private void safeReload() {
      this.mHandler.post(new Runnable(this) {
         final UrlLoaderImpl this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.reload();
         }
      });
   }

   @Override
   public HttpHeaders getHttpHeaders() {
      HttpHeaders var2 = this.mHttpHeaders;
      HttpHeaders var1 = var2;
      if (var2 == null) {
         var1 = HttpHeaders.create();
         this.mHttpHeaders = var1;
      }

      return var1;
   }

   @Override
   public void loadData(String var1, String var2, String var3) {
      if (!AgentWebUtils.isUIThread()) {
         this.mHandler.post(new Runnable(this, var1, var2, var3) {
            final UrlLoaderImpl this$0;
            final String val$data;
            final String val$encoding;
            final String val$mimeType;

            {
               this.this$0 = var1;
               this.val$data = var2;
               this.val$mimeType = var3;
               this.val$encoding = var4;
            }

            @Override
            public void run() {
               this.this$0.loadData(this.val$data, this.val$mimeType, this.val$encoding);
            }
         });
      } else {
         this.mWebView.loadData(var1, var2, var3);
      }
   }

   @Override
   public void loadDataWithBaseURL(String var1, String var2, String var3, String var4, String var5) {
      if (!AgentWebUtils.isUIThread()) {
         this.mHandler.post(new Runnable(this, var1, var2, var3, var4, var5) {
            final UrlLoaderImpl this$0;
            final String val$baseUrl;
            final String val$data;
            final String val$encoding;
            final String val$historyUrl;
            final String val$mimeType;

            {
               this.this$0 = var1;
               this.val$baseUrl = var2;
               this.val$data = var3;
               this.val$mimeType = var4;
               this.val$encoding = var5;
               this.val$historyUrl = var6;
            }

            @Override
            public void run() {
               this.this$0.loadDataWithBaseURL(this.val$baseUrl, this.val$data, this.val$mimeType, this.val$encoding, this.val$historyUrl);
            }
         });
      } else {
         this.mWebView.loadDataWithBaseURL(var1, var2, var3, var4, var5);
      }
   }

   @Override
   public void loadUrl(String var1) {
      this.loadUrl(var1, this.mHttpHeaders.getHeaders(var1));
   }

   @Override
   public void loadUrl(String var1, Map<String, String> var2) {
      if (!AgentWebUtils.isUIThread()) {
         AgentWebUtils.runInUiThread(new Runnable(this, var1, var2) {
            final UrlLoaderImpl this$0;
            final Map val$headers;
            final String val$url;

            {
               this.this$0 = var1;
               this.val$url = var2;
               this.val$headers = var3;
            }

            @Override
            public void run() {
               this.this$0.loadUrl(this.val$url, this.val$headers);
            }
         });
      } else {
         String var4 = TAG;
         StringBuilder var3 = new StringBuilder();
         var3.append("loadUrl:");
         var3.append(var1);
         var3.append(" headers:");
         var3.append(var2);
         LogUtils.i(var4, var3.toString());
         if (var2 != null && !var2.isEmpty()) {
            this.mWebView.loadUrl(var1, var2);
         } else {
            this.mWebView.loadUrl(var1);
         }
      }
   }

   @Override
   public void postUrl(String var1, byte[] var2) {
      if (!AgentWebUtils.isUIThread()) {
         this.mHandler.post(new Runnable(this, var1, var2) {
            final UrlLoaderImpl this$0;
            final byte[] val$postData;
            final String val$url;

            {
               this.this$0 = var1;
               this.val$url = var2;
               this.val$postData = var3;
            }

            @Override
            public void run() {
               this.this$0.postUrl(this.val$url, this.val$postData);
            }
         });
      } else {
         this.mWebView.postUrl(var1, var2);
      }
   }

   @Override
   public void reload() {
      if (!AgentWebUtils.isUIThread()) {
         this.mHandler.post(new Runnable(this) {
            final UrlLoaderImpl this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.reload();
            }
         });
      } else {
         this.mWebView.reload();
      }
   }

   @Override
   public void stopLoading() {
      if (!AgentWebUtils.isUIThread()) {
         this.mHandler.post(new Runnable(this) {
            final UrlLoaderImpl this$0;

            {
               this.this$0 = var1;
            }

            @Override
            public void run() {
               this.this$0.stopLoading();
            }
         });
      } else {
         this.mWebView.stopLoading();
      }
   }
}
