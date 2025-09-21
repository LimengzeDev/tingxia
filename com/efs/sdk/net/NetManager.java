package com.efs.sdk.net;

import android.content.Context;
import com.efs.sdk.base.EfsReporter;
import com.efs.sdk.base.core.util.Log;
import java.util.Map;
import okhttp3.Callback;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.RequestBody;
import okhttp3.OkHttpClient.Builder;

public class NetManager {
   private static final String TAG = "OkHttpManager";
   private static NetConfigManager mNetConfigManager;
   private static EfsReporter mReporter;

   public static void get(String var0, Callback var1) {
      new Builder()
         .eventListenerFactory(OkHttpListener.get())
         .addNetworkInterceptor(new OkHttpInterceptor())
         .build()
         .newCall(new okhttp3.Request.Builder().url(var0).build())
         .enqueue(var1);
   }

   public static NetConfigManager getNetConfigManager() {
      return mNetConfigManager;
   }

   public static EfsReporter getReporter() {
      return mReporter;
   }

   public static void init(Context var0, EfsReporter var1) {
      if (var0 != null && var1 != null) {
         mReporter = var1;
         mNetConfigManager = new NetConfigManager(var0, var1);
      } else {
         Log.e("OkHttpManager", "init net manager error! parameter is null!");
      }
   }

   public static void post(String var0, Map<String, Object> var1, Callback var2) {
      StringBuilder var3 = new StringBuilder();

      for (String var5 : var1.keySet()) {
         var3.append(var5);
         var3.append("=");
         var3.append(var1.get(var5));
         var3.append("&");
      }

      OkHttpClient var6 = new Builder().eventListenerFactory(OkHttpListener.get()).addNetworkInterceptor(new OkHttpInterceptor()).build();
      RequestBody var7 = RequestBody.create(MediaType.parse("application/x-www-form-urlencoded"), var3.toString());
      var6.newCall(new okhttp3.Request.Builder().url(var0).post(var7).build()).enqueue(var2);
   }
}
