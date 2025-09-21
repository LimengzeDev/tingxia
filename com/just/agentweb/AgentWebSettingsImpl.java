package com.just.agentweb;

import android.app.Activity;
import android.content.Context;
import android.content.ContextWrapper;
import android.webkit.DownloadListener;
import android.webkit.WebView;

public class AgentWebSettingsImpl extends AbsAgentWebSettings {
   private AgentWeb mAgentWeb;

   private Activity getActivityByContext(Context var1) {
      Context var2 = var1;
      if (var1 instanceof Activity) {
         return (Activity)var1;
      } else {
         while (var2 instanceof ContextWrapper) {
            if (var2 instanceof Activity) {
               return (Activity)var2;
            }

            var2 = ((ContextWrapper)var2).getBaseContext();
         }

         return null;
      }
   }

   @Override
   protected void bindAgentWebSupport(AgentWeb var1) {
      this.mAgentWeb = var1;
   }

   @Override
   public WebListenerManager setDownloader(WebView var1, DownloadListener var2) {
      Object var3 = var2;
      if (var2 == null) {
         var3 = DefaultDownloadImpl.create(this.mAgentWeb.getActivity(), var1, this.mAgentWeb.getPermissionInterceptor());
      }

      return super.setDownloader(var1, (DownloadListener)var3);
   }
}
