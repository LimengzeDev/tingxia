package com.just.agentweb;

import android.app.Activity;
import android.os.Message;
import android.os.Handler.Callback;
import android.webkit.JavascriptInterface;
import java.lang.ref.WeakReference;

public class AgentWebJsInterfaceCompat {
   private String TAG;
   private WeakReference<Activity> mActivityWeakReference;
   private WeakReference<AgentWeb> mReference = null;

   AgentWebJsInterfaceCompat(AgentWeb var1, Activity var2) {
      this.mActivityWeakReference = null;
      this.TAG = this.getClass().getSimpleName();
      this.mReference = new WeakReference<>(var1);
      this.mActivityWeakReference = new WeakReference<>(var2);
   }

   @JavascriptInterface
   public void uploadFile() {
      this.uploadFile("*/*");
   }

   @JavascriptInterface
   public void uploadFile(String var1) {
      String var2 = this.TAG;
      StringBuilder var3 = new StringBuilder();
      var3.append(var1);
      var3.append("  ");
      var3.append(this.mActivityWeakReference.get());
      var3.append("  ");
      var3.append(this.mReference.get());
      LogUtils.i(var2, var3.toString());
      if (this.mActivityWeakReference.get() != null && this.mReference.get() != null) {
         AgentWebUtils.showFileChooserCompat(
            this.mActivityWeakReference.get(),
            this.mReference.get().getWebCreator().getWebView(),
            null,
            null,
            this.mReference.get().getPermissionInterceptor(),
            null,
            var1,
            new Callback(this) {
               final AgentWebJsInterfaceCompat this$0;

               {
                  this.this$0 = var1;
               }

               public boolean handleMessage(Message var1) {
                  if (this.this$0.mReference.get() != null) {
                     JsAccessEntrace var2 = this.this$0.mReference.get().getJsAccessEntrace();
                     Object var3 = var1.obj;
                     if (var3 instanceof String) {
                        var3 = (String)var3;
                     } else {
                        var3 = null;
                     }

                     var2.quickCallJs("uploadFileResult", (String)var3);
                  }

                  return true;
               }
            }
         );
      }
   }
}
