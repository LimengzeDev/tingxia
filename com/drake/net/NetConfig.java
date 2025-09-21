package com.drake.net

import android.content.Context
import com.drake.net.cache.ForceCache
import com.drake.net.convert.NetConverter
import com.drake.net.interceptor.RequestInterceptor
import com.drake.net.interfaces.NetDialogFactory
import com.drake.net.interfaces.NetErrorHandler
import com.drake.net.okhttp.OkHttpBuilderKt
import com.drake.net.okhttp.OkHttpExtensionKt
import java.lang.ref.WeakReference
import java.util.concurrent.ConcurrentLinkedQueue
import okhttp3.Cache
import okhttp3.Call
import okhttp3.OkHttpClient
import okhttp3.OkHttpUtils
import okhttp3.OkHttpClient.Builder
import okhttp3.internal.cache.DiskLruCache

object NetConfig private constructor() {
   @JvmStatic
   public NetConfig INSTANCE = new NetConfig();

   public final var TAG: String = "NET_LOG"
      internal set
   public final lateinit var app: Context
      internal set
   public final var converter: NetConverter = NetConverter.DEFAULT as NetConverter
      internal set
   public final var debug: Boolean = true
      internal set
   public final var dialogFactory: NetDialogFactory = NetDialogFactory.DEFAULT as NetDialogFactory
      internal set
   public final var errorHandler: NetErrorHandler = NetErrorHandler.DEFAULT as NetErrorHandler
      internal set
   internal final var forceCache: ForceCache?
   public final var host: String = ""
      internal set
   public final var okHttpClient: OkHttpClient = OkHttpBuilderKt.toNetOkhttp(new Builder()).build()
      internal final set(value) {
         var1 = OkHttpExtensionKt.toNetOkhttp(var1);
         okHttpClient = var1;
         var var3: Cache = var1.cache();
         var var5: ForceCache;
         if (var3 != null) {
            var var4: DiskLruCache = OkHttpUtils.diskLruCache(var3);
            var5 = new ForceCache(var4);
         } else {
            var5 = null;
         }

         forceCache = var5;
      }

   public final var requestInterceptor: RequestInterceptor?
      internal set
   public final var runningCalls: ConcurrentLinkedQueue<WeakReference<Call>> = new ConcurrentLinkedQueue()
      private set


   public fun initialize(host: String, context: Context?, config: (Builder) -> Unit) {
      var var4: NetConfig = INSTANCE;
      host = var1;
      if (var2 != null) {
         var4.setApp(var2);
      }

      var var5: Builder = new Builder();
      var3.invoke(var5);
      this.setOkHttpClient(OkHttpBuilderKt.toNetOkhttp(var5).build());
   }

   public fun initialize(host: String, context: Context?, config: Builder) {
      var var4: NetConfig = INSTANCE;
      host = var1;
      if (var2 != null) {
         var4.setApp(var2);
      }

      this.setOkHttpClient(OkHttpBuilderKt.toNetOkhttp(var3).build());
   }
}
