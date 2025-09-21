package com.drake.net.interceptor

import com.drake.net.body.BodyExtensionKt
import com.drake.net.log.LogRecorder
import okhttp3.FormBody
import okhttp3.Interceptor
import okhttp3.MediaType
import okhttp3.MultipartBody
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.Interceptor.Chain

open class LogRecordInterceptor  public constructor(enabled: Boolean, requestByteCount: Long, responseByteCount: Long) : Interceptor {
   public final var enabled: Boolean
      internal set
   public final var requestByteCount: Long
      internal set
   public final var responseByteCount: Long
      internal set

   open fun LogRecordInterceptor(var1: Boolean) {
      this(var1, 0L, 0L, 6, null);
   }

   open fun LogRecordInterceptor(var1: Boolean, var2: Long) {
      this(var1, var2, 0L, 4, null);
   }

   init {
      this.enabled = var1;
      this.requestByteCount = var2;
      this.responseByteCount = var4;
   }

   protected open fun getRequestLog(request: Request): String? {
      var var3: RequestBody = var1.body();
      var var4: java.lang.String = null;
      if (var3 == null) {
         return null;
      } else {
         var var2: MediaType = var3.contentType();
         var var5: java.lang.String;
         if (var3 is MultipartBody) {
            var5 = CollectionsKt.joinToString$default((var3 as MultipartBody).parts(), "&", null, null, 0, null, <unrepresentable>.INSTANCE, 30, null);
         } else if (var3 is FormBody) {
            var5 = BodyExtensionKt.peekBytes(var3, this.requestByteCount).utf8();
         } else {
            if (var2 != null) {
               var4 = var2.subtype();
            }

            if (ArraysKt.contains(new java.lang.String[]{"plain", "json", "xml", "html"}, var4)) {
               var5 = BodyExtensionKt.peekBytes(var3, this.requestByteCount).utf8();
            } else {
               var var6: StringBuilder = new StringBuilder();
               var6.append(var2);
               var6.append(" does not support output logs");
               var5 = var6.toString();
            }
         }

         return var5;
      }
   }

   protected open fun getResponseLog(response: Response): String? {
      var var3: ResponseBody = var1.body();
      var var4: java.lang.String = null;
      if (var3 == null) {
         return null;
      } else {
         var var2: MediaType = var3.contentType();
         if (var2 != null) {
            var4 = var2.subtype();
         }

         var var5: java.lang.String;
         if (ArraysKt.contains(new java.lang.String[]{"plain", "json", "xml", "html"}, var4)) {
            var5 = BodyExtensionKt.peekBytes(var3, this.responseByteCount).utf8();
         } else {
            var var6: StringBuilder = new StringBuilder();
            var6.append(var2);
            var6.append(" does not support output logs");
            var5 = var6.toString();
         }

         return var5;
      }
   }

   public open fun intercept(chain: Chain): Response {
      var var3: Request = var1.request();
      if (!this.enabled) {
         return var1.proceed(var3);
      } else {
         var var2: java.lang.String = LogRecorder.generateId();
         LogRecorder.recordRequest(var2, var3.url().toString(), var3.method(), var3.headers().toMultimap(), this.getRequestLog(var3));

         try {
            var var5: Response = var1.proceed(var3);
            LogRecorder.recordResponse(var2, System.currentTimeMillis(), var5.code(), var5.headers().toMultimap(), this.getResponseLog(var5));
            return var5;
         } catch (Exception var4) {
            var var6: StringBuilder = new StringBuilder();
            var6.append("Review LogCat for details, occurred exception: ");
            var6.append(var4.getClass().getSimpleName());
            LogRecorder.recordException(var2, System.currentTimeMillis(), -1, null, var6.toString());
            throw var4;
         }
      }
   }
}
