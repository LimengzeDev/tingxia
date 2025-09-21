package com.drake.net.request

import com.drake.net.NetConfig
import com.drake.net.cache.CacheMode
import com.drake.net.cache.ForceCache
import com.drake.net.convert.NetConverter
import com.drake.net.exception.URLParseException
import com.drake.net.interceptor.RequestInterceptor
import com.drake.net.interfaces.ProgressListener
import com.drake.net.okhttp.OkHttpBuilderKt
import com.drake.net.okhttp.OkHttpExtensionKt
import com.drake.net.response.ResponseExtensionKt
import com.drake.net.tag.NetTag
import java.io.File
import java.lang.reflect.Type
import java.net.URL
import java.util.concurrent.TimeUnit
import okhttp3.Cache
import okhttp3.CacheControl
import okhttp3.Call
import okhttp3.Callback
import okhttp3.Headers
import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.OkHttpUtils
import okhttp3.Request
import okhttp3.HttpUrl.Builder
import okhttp3.HttpUrl.Companion
import okhttp3.internal.cache.DiskLruCache

abstract class BaseRequest {
   public open var converter: NetConverter
      internal final set
   public open var httpUrl: Builder = new Builder()
      internal final set
   public open var method: Method
      internal final set
   public open var okHttpClient: OkHttpClient
      internal open set(value) {
         var1 = OkHttpExtensionKt.toNetOkhttp(var1);
         this.okHttpClient = var1;
         var var3: Cache = var1.cache();
         var var5: ForceCache;
         if (var3 != null) {
            var var4: DiskLruCache = OkHttpUtils.diskLruCache(var3);
            var5 = new ForceCache(var4);
         } else {
            var5 = null;
         }

         this.getOkHttpRequest().tag(ForceCache::class.java, var5);
      }

   public open var okHttpRequest: okhttp3.Request.Builder
      internal final set

   open fun BaseRequest() {
      this.converter = NetConfig.INSTANCE.getConverter();
      this.method = Method.GET;
      this.okHttpRequest = new okhttp3.Request.Builder();
      this.okHttpClient = NetConfig.INSTANCE.getOkHttpClient();
   }

   public fun addDownloadListener(progressListener: ProgressListener) {
      RequestBuilderKt.downloadListeners(this.getOkHttpRequest()).add(var1);
   }

   public fun addHeader(name: String, value: String) {
      this.getOkHttpRequest().addHeader(var1, var2);
   }

   public fun addQuery(name: String, value: Boolean?) {
      if (var2 != null) {
         var var3: java.lang.String = var2.toString();
         if (var3 != null) {
            addQuery$default(this, var1, var3, false, 4, null);
         }
      }
   }

   public fun addQuery(name: String, value: Number?) {
      if (var2 != null) {
         var var3: java.lang.String = var2.toString();
         if (var3 != null) {
            addQuery$default(this, var1, var3, false, 4, null);
         }
      }
   }

   public fun addQuery(name: String, value: String?, encoded: Boolean) {
      if (var3) {
         this.getHttpUrl().addEncodedQueryParameter(var1, var2);
      } else {
         this.getHttpUrl().addQueryParameter(var1, var2);
      }
   }

   public open fun buildRequest(): Request {
      return RequestBuilderKt.setConverter(this.getOkHttpRequest().method(this.getMethod().name(), null).url(this.getHttpUrl().build()), this.getConverter())
         .build();
   }

   public fun enqueue(block: Callback): Call {
      var var2: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
      if (var2 != null) {
         var2.interceptor(this);
      }

      var var4: Call = this.getOkHttpClient().newCall(this.buildRequest());
      var4.enqueue(var1);
      return var4;
   }

   public fun <R> execute(type: Type): R {
      var var2: RequestInterceptor = NetConfig.INSTANCE.getRequestInterceptor();
      if (var2 != null) {
         var2.interceptor(this);
      }

      return (R)ResponseExtensionKt.convert(this.getOkHttpClient().newCall(this.buildRequest()).execute(), var1);
   }

   public fun headers(): okhttp3.Headers.Builder {
      return RequestBuilderKt.headers(this.getOkHttpRequest());
   }

   public abstract fun param(name: String, value: Boolean?) {
   }

   public abstract fun param(name: String, value: Number?) {
   }

   public abstract fun param(name: String, value: String?) {
   }

   public abstract fun param(name: String, value: String?, encoded: Boolean) {
   }

   public fun removeHeader(name: String) {
      this.getOkHttpRequest().removeHeader(var1);
   }

   public fun setCacheControl(cacheControl: CacheControl) {
      this.getOkHttpRequest().cacheControl(var1);
   }

   public fun setCacheKey(key: String) {
      this.getOkHttpRequest().tag(NetTag.CacheKey::class.java, NetTag.CacheKey.box-impl(NetTag.CacheKey.constructor-impl(var1)));
   }

   public fun setCacheMode(mode: CacheMode) {
      this.getOkHttpRequest().tag(CacheMode::class.java, var1);
   }

   public fun setCacheValidTime(duration: Long, unit: TimeUnit) {
      this.getOkHttpRequest()
         .tag(NetTag.CacheValidTime::class.java, NetTag.CacheValidTime.box-impl(NetTag.CacheValidTime.constructor-impl(var3.toMillis(var1))));
   }

   public fun setClient(block: (okhttp3.OkHttpClient.Builder) -> Unit) {
      var var2: okhttp3.OkHttpClient.Builder = this.getOkHttpClient().newBuilder();
      var1.invoke(var2);
      this.setOkHttpClient(OkHttpBuilderKt.toNetOkhttp(var2).build());
   }

   public fun setDownloadDir(name: File) {
      this.getOkHttpRequest().tag(NetTag.DownloadFileDir::class.java, NetTag.DownloadFileDir.box-impl(NetTag.DownloadFileDir.constructor-impl(var1)));
   }

   public fun setDownloadDir(name: String) {
      this.getOkHttpRequest().tag(NetTag.DownloadFileDir::class.java, NetTag.DownloadFileDir.box-impl(NetTag.DownloadFileDir.constructor-impl(var1)));
   }

   public fun setDownloadFileName(name: String) {
      this.getOkHttpRequest().tag(NetTag.DownloadFileName::class.java, NetTag.DownloadFileName.box-impl(NetTag.DownloadFileName.constructor-impl(var1)));
   }

   public fun setDownloadFileNameConflict(enabled: Boolean) {
      this.getOkHttpRequest()
         .tag(
            NetTag.DownloadFileConflictRename::class.java, NetTag.DownloadFileConflictRename.box-impl(NetTag.DownloadFileConflictRename.constructor-impl(var1))
         );
   }

   public fun setDownloadFileNameDecode(enabled: Boolean) {
      this.getOkHttpRequest()
         .tag(NetTag.DownloadFileNameDecode::class.java, NetTag.DownloadFileNameDecode.box-impl(NetTag.DownloadFileNameDecode.constructor-impl(var1)));
   }

   public fun setDownloadMd5Verify(enabled: Boolean) {
      this.getOkHttpRequest()
         .tag(NetTag.DownloadFileMD5Verify::class.java, NetTag.DownloadFileMD5Verify.box-impl(NetTag.DownloadFileMD5Verify.constructor-impl(var1)));
   }

   public fun setDownloadTempFile(enabled: Boolean) {
      this.getOkHttpRequest().tag(NetTag.DownloadTempFile::class.java, NetTag.DownloadTempFile.box-impl(NetTag.DownloadTempFile.constructor-impl(var1)));
   }

   public fun setExtra(name: String, tag: Any?) {
      RequestBuilderKt.setExtra(this.getOkHttpRequest(), var1, var2);
   }

   public fun setGroup(group: Any?) {
      RequestBuilderKt.setGroup(this.getOkHttpRequest(), var1);
   }

   public fun setHeader(name: String, value: String) {
      this.getOkHttpRequest().header(var1, var2);
   }

   public fun setHeaders(headers: Headers) {
      this.getOkHttpRequest().headers(var1);
   }

   public fun setId(id: Any?) {
      RequestBuilderKt.setId(this.getOkHttpRequest(), var1);
   }

   public fun setPath(path: String?) {
      var var2: HttpUrl;
      if (var1 != null) {
         var2 = HttpUrl.Companion.parse(var1);
      } else {
         var2 = null;
      }

      if (var2 == null) {
         try {
            var var7: Companion = HttpUrl.Companion;
            var var3: StringBuilder = new StringBuilder();
            var3.append(NetConfig.INSTANCE.getHost());
            var3.append(var1);
            this.setHttpUrl(var7.get(var3.toString()).newBuilder());
         } catch (java.lang.Throwable var4) {
            var var6: StringBuilder = new StringBuilder();
            var6.append(NetConfig.INSTANCE.getHost());
            var6.append(var1);
            throw new URLParseException(var6.toString(), var4);
         }
      } else {
         this.setHttpUrl(var2.newBuilder());
      }
   }

   public fun setQuery(name: String, value: Boolean?) {
      if (var2 != null) {
         var var3: java.lang.String = var2.toString();
         if (var3 != null) {
            setQuery$default(this, var1, var3, false, 4, null);
         }
      }
   }

   public fun setQuery(name: String, value: Number?) {
      if (var2 != null) {
         var var3: java.lang.String = var2.toString();
         if (var3 != null) {
            setQuery$default(this, var1, var3, false, 4, null);
         }
      }
   }

   public fun setQuery(name: String, value: String?, encoded: Boolean) {
      if (var3) {
         this.getHttpUrl().setEncodedQueryParameter(var1, var2);
      } else {
         this.getHttpUrl().setQueryParameter(var1, var2);
      }
   }

   public open fun setUrl(url: String) {
      try {
         this.setHttpUrl(HttpUrl.Companion.get(var1).newBuilder());
      } catch (Exception var3) {
         throw new URLParseException(var1, var3);
      }
   }

   public open fun setUrl(url: URL) {
      var var2: java.lang.String = var1.toString();
      this.setUrl(var2);
   }

   public open fun setUrl(url: HttpUrl) {
      this.setHttpUrl(var1.newBuilder());
   }

   public fun <T> tag(type: Class<in T>, tag: T?) {
      this.getOkHttpRequest().tag(var1, var2);
   }

   public fun tag(tag: Any?) {
      this.getOkHttpRequest().tag(var1);
   }
}
