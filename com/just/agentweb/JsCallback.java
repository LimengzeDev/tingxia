package com.just.agentweb;

import android.util.Log;
import android.webkit.WebView;
import java.lang.ref.WeakReference;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class JsCallback {
   private static final String CALLBACK_JS_FORMAT = "javascript:%s.callback(%d, %d %s);";
   private boolean mCouldGoOn = true;
   private int mIndex;
   private String mInjectedName;
   private int mIsPermanent;
   private WeakReference<WebView> mWebViewRef;

   public JsCallback(WebView var1, String var2, int var3) {
      this.mWebViewRef = new WeakReference<>(var1);
      this.mInjectedName = var2;
      this.mIndex = var3;
   }

   private boolean isJavaScriptObject(Object var1) {
      if (!(var1 instanceof JSONObject) && !(var1 instanceof JSONArray)) {
         String var2 = var1.toString();

         try {
            new JSONObject(var2);
         } catch (JSONException var4) {
            try {
               new JSONArray(var2);
            } catch (JSONException var3) {
               return false;
            }
         }

         return true;
      } else {
         return true;
      }
   }

   public void apply(Object... var1) {
      if (this.mWebViewRef.get() != null) {
         if (this.mCouldGoOn) {
            StringBuilder var8 = new StringBuilder();
            int var3 = var1.length;
            boolean var4 = false;

            for (int var2 = 0; var2 < var3; var2++) {
               Object var7 = var1[var2];
               var8.append(",");
               boolean var5 = var7 instanceof String;
               boolean var6 = this.isJavaScriptObject(var7);
               if (var5 && !var6) {
                  var8.append("\"");
               }

               var8.append(String.valueOf(var7));
               if (var5 && !var6) {
                  var8.append("\"");
               }
            }

            String var9 = String.format("javascript:%s.callback(%d, %d %s);", this.mInjectedName, this.mIndex, this.mIsPermanent, var8.toString());
            if (LogUtils.isDebug()) {
               Log.d("JsCallBack", var9);
            }

            this.mWebViewRef.get().loadUrl(var9);
            if (this.mIsPermanent > 0) {
               var4 = true;
            }

            this.mCouldGoOn = var4;
         } else {
            throw new JsCallback.JsCallbackException("the JsCallback isn't permanent,cannot be called more than once");
         }
      } else {
         throw new JsCallback.JsCallbackException("the WebView related to the JsCallback has been recycled");
      }
   }

   public void setPermanent(boolean var1) {
      this.mIsPermanent = var1;
   }

   public static class JsCallbackException extends Exception {
      public JsCallbackException(String var1) {
         super(var1);
      }
   }
}
