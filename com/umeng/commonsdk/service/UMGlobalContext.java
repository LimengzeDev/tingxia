package com.umeng.commonsdk.service;

import android.content.Context;
import android.text.TextUtils;
import com.umeng.commonsdk.UMConfigure;
import com.umeng.commonsdk.framework.UMFrUtils;
import com.umeng.commonsdk.utils.UMUtils;

public class UMGlobalContext {
   private static final String TAG = "UMGlobalContext";
   private String mAppVersion;
   private String mAppkey;
   private Context mApplicationContext;
   private String mChannel;
   private String mProcessName = "";

   private UMGlobalContext() {
   }

   public static Context getAppContext() {
      return UMGlobalContext.a.a.mApplicationContext;
   }

   public static Context getAppContext(Context var0) {
      if (UMGlobalContext.a.a.mApplicationContext == null && var0 != null) {
         UMGlobalContext.a.a.mApplicationContext = var0.getApplicationContext();
      }

      return UMGlobalContext.a.a.mApplicationContext;
   }

   public static UMGlobalContext getInstance(Context var0) {
      if (UMGlobalContext.a.a.mApplicationContext == null && var0 != null) {
         UMGlobalContext.a.a.mApplicationContext = var0;
      }

      return UMGlobalContext.a.a;
   }

   public String getAppVersion() {
      if (TextUtils.isEmpty(this.mAppVersion)) {
         this.mAppVersion = UMUtils.getAppVersionName(this.mApplicationContext);
      }

      return this.mAppVersion;
   }

   public String getAppkey() {
      if (TextUtils.isEmpty(this.mAppkey)) {
         this.mAppkey = UMConfigure.sAppkey;
      }

      return this.mAppkey;
   }

   public String getChannel() {
      if (TextUtils.isEmpty(this.mChannel)) {
         this.mChannel = UMConfigure.sChannel;
      }

      return this.mChannel;
   }

   public String getProcessName(Context var1) {
      if (TextUtils.isEmpty(this.mProcessName)) {
         if (var1 != null) {
            Context var2 = UMGlobalContext.a.a.mApplicationContext;
            if (var2 != null) {
               this.mProcessName = UMFrUtils.getCurrentProcessName(var2);
            } else {
               this.mProcessName = UMFrUtils.getCurrentProcessName(var1);
            }
         } else {
            this.mProcessName = UMFrUtils.getCurrentProcessName(UMGlobalContext.a.a.mApplicationContext);
         }
      }

      return this.mProcessName;
   }

   public boolean isMainProcess(Context var1) {
      return UMUtils.isMainProgress(var1);
   }

   @Override
   public String toString() {
      if (UMGlobalContext.a.a.mApplicationContext != null) {
         StringBuilder var1 = new StringBuilder("[");
         StringBuilder var2 = new StringBuilder();
         var2.append("appkey:");
         var2.append(this.mAppkey);
         var2.append(",");
         var1.append(var2.toString());
         var2 = new StringBuilder();
         var2.append("channel:");
         var2.append(this.mChannel);
         var2.append(",");
         var1.append(var2.toString());
         var2 = new StringBuilder();
         var2.append("procName:");
         var2.append(this.mProcessName);
         var2.append("]");
         var1.append(var2.toString());
         return var1.toString();
      } else {
         return "uninitialized.";
      }
   }

   private static class a {
      private static final UMGlobalContext a = new UMGlobalContext();
   }
}
