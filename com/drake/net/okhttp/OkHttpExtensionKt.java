package com.drake.net.okhttp

import com.drake.net.interceptor.NetOkHttpInterceptor
import okhttp3.OkHttpClient

public fun OkHttpClient.toNetOkhttp(): OkHttpClient {
   var var1: OkHttpClient = var0;
   if (!var0.interceptors().contains(NetOkHttpInterceptor.INSTANCE)) {
      var1 = var0.newBuilder().addInterceptor(NetOkHttpInterceptor.INSTANCE).build();
   }

   return var1;
}

