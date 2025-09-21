package com.drake.net

import android.util.Log
import com.drake.net.interfaces.ProgressListener
import com.drake.net.request.BodyRequest
import com.drake.net.request.Method
import com.drake.net.request.RequestExtensionKt
import com.drake.net.request.UrlRequest
import java.lang.ref.WeakReference
import java.util.ArrayList
import okhttp3.Call
import okhttp3.Request

object Net private constructor() {
   @JvmStatic
   public Net INSTANCE = new Net();


   @JvmStatic
   public fun addDownloadListener(id: Any, progressListener: ProgressListener): Boolean {
      var0 = getRequestById(var0);
      if (var0 != null) {
         RequestExtensionKt.downloadListeners(var0).add(var1);
         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   public fun addUploadListener(id: Any, progressListener: ProgressListener): Boolean {
      var0 = getRequestById(var0);
      if (var0 != null) {
         RequestExtensionKt.uploadListeners(var0).add(var1);
         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   public fun cancelAll() {
      NetConfig.INSTANCE.getOkHttpClient().dispatcher().cancelAll();
      var var0: java.util.Iterator = NetConfig.INSTANCE.getRunningCalls().iterator();

      for (; var0.hasNext(); var0.remove()) {
         var var1: Call = (var0.next() as WeakReference).get() as Call;
         if (var1 != null) {
            var1.cancel();
         }
      }
   }

   @JvmStatic
   public fun cancelGroup(group: Any?): Boolean {
      var var1: Boolean = false;
      if (var0 == null) {
         return false;
      } else {
         var var3: java.util.Iterator = NetConfig.INSTANCE.getRunningCalls().iterator();

         while (var3.hasNext()) {
            var var2: Call = (var3.next() as WeakReference).get() as Call;
            if (var2 == null) {
               var3.remove();
            } else if (var0 == RequestExtensionKt.getGroup(var2.request())) {
               var2.cancel();
               var3.remove();
               var1 = true;
            }
         }

         return var1;
      }
   }

   @JvmStatic
   public fun cancelId(id: Any?): Boolean {
      if (var0 == null) {
         return false;
      } else {
         var var2: java.util.Iterator = NetConfig.INSTANCE.getRunningCalls().iterator();

         while (var2.hasNext()) {
            var var1: Call = (var2.next() as WeakReference).get() as Call;
            if (var1 == null) {
               var2.remove();
            } else if (var0 == RequestExtensionKt.getId(var1.request())) {
               var1.cancel();
               var2.remove();
               return true;
            }
         }

         return false;
      }
   }

   @JvmStatic
   public fun debug(message: Any) {
      if (NetConfig.INSTANCE.getDebug()) {
         if (var0 is java.lang.Throwable) {
            var0 = ExceptionsKt.stackTraceToString(var0 as java.lang.Throwable);
         } else {
            var var5: java.lang.String;
            label18: {
               var var1: Array<StackTraceElement> = new java.lang.Throwable().getStackTrace();
               var var4: StackTraceElement = ArraysKt.getOrNull(var1, 1) as StackTraceElement;
               if (var4 != null) {
                  var var2: StringBuilder = new StringBuilder();
                  var2.append(" (");
                  var2.append(var4.getFileName());
                  var2.append(':');
                  var2.append(var4.getLineNumber());
                  var2.append(')');
                  var var6: java.lang.String = var2.toString();
                  var5 = var6;
                  if (var6 != null) {
                     break label18;
                  }
               }

               var5 = "";
            }

            var var7: StringBuilder = new StringBuilder();
            var7.append((Object)var0);
            var7.append(var5);
            var0 = var7.toString();
         }

         Log.d(NetConfig.INSTANCE.getTAG(), var0);
      }
   }

   @JvmStatic
   fun delete(var0: java.lang.String): BodyRequest {
      return delete$default(var0, null, null, 6, null);
   }

   @JvmStatic
   fun delete(var0: java.lang.String, var1: Any): BodyRequest {
      return delete$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun delete(path: String, tag: Any?, block: ((BodyRequest) -> Unit)?): BodyRequest {
      var var3: BodyRequest = new BodyRequest();
      var3.setPath(var0);
      var3.setMethod(Method.DELETE);
      var3.tag(var1);
      if (var2 != null) {
         var2.invoke(var3);
      }

      return var3;
   }

   @JvmStatic
   fun get(var0: java.lang.String): UrlRequest {
      return get$default(var0, null, null, 6, null);
   }

   @JvmStatic
   fun get(var0: java.lang.String, var1: Any): UrlRequest {
      return get$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun get(path: String, tag: Any?, block: ((UrlRequest) -> Unit)?): UrlRequest {
      var var3: UrlRequest = new UrlRequest();
      var3.setPath(var0);
      var3.setMethod(Method.GET);
      var3.tag(var1);
      if (var2 != null) {
         var2.invoke(var3);
      }

      return var3;
   }

   @JvmStatic
   public fun getRequestByGroup(group: Any): MutableList<Request> {
      var var1: java.util.List = new ArrayList();
      var var2: java.util.Iterator = NetConfig.INSTANCE.getRunningCalls().iterator();

      while (var2.hasNext()) {
         var var3: Call = (var2.next() as WeakReference).get() as Call;
         if (var3 == null) {
            var2.remove();
         } else {
            var var4: Request = var3.request();
            if (var0 == RequestExtensionKt.getGroup(var4)) {
               var1.add(var4);
            }
         }
      }

      return var1;
   }

   @JvmStatic
   public fun getRequestById(id: Any): Request? {
      var var1: java.util.Iterator = NetConfig.INSTANCE.getRunningCalls().iterator();

      while (var1.hasNext()) {
         var var2: Call = (var1.next() as WeakReference).get() as Call;
         if (var2 == null) {
            var1.remove();
         } else {
            var var3: Request = var2.request();
            if (var0 == RequestExtensionKt.getId(var3)) {
               return var3;
            }
         }
      }

      return null;
   }

   @JvmStatic
   fun head(var0: java.lang.String): UrlRequest {
      return head$default(var0, null, null, 6, null);
   }

   @JvmStatic
   fun head(var0: java.lang.String, var1: Any): UrlRequest {
      return head$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun head(path: String, tag: Any?, block: ((UrlRequest) -> Unit)?): UrlRequest {
      var var3: UrlRequest = new UrlRequest();
      var3.setPath(var0);
      var3.setMethod(Method.HEAD);
      var3.tag(var1);
      if (var2 != null) {
         var2.invoke(var3);
      }

      return var3;
   }

   @JvmStatic
   fun options(var0: java.lang.String): UrlRequest {
      return options$default(var0, null, null, 6, null);
   }

   @JvmStatic
   fun options(var0: java.lang.String, var1: Any): UrlRequest {
      return options$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun options(path: String, tag: Any?, block: ((UrlRequest) -> Unit)?): UrlRequest {
      var var3: UrlRequest = new UrlRequest();
      var3.setPath(var0);
      var3.setMethod(Method.OPTIONS);
      var3.tag(var1);
      if (var2 != null) {
         var2.invoke(var3);
      }

      return var3;
   }

   @JvmStatic
   fun patch(var0: java.lang.String): BodyRequest {
      return patch$default(var0, null, null, 6, null);
   }

   @JvmStatic
   fun patch(var0: java.lang.String, var1: Any): BodyRequest {
      return patch$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun patch(path: String, tag: Any?, block: ((BodyRequest) -> Unit)?): BodyRequest {
      var var3: BodyRequest = new BodyRequest();
      var3.setPath(var0);
      var3.setMethod(Method.PATCH);
      var3.tag(var1);
      if (var2 != null) {
         var2.invoke(var3);
      }

      return var3;
   }

   @JvmStatic
   fun post(var0: java.lang.String): BodyRequest {
      return post$default(var0, null, null, 6, null);
   }

   @JvmStatic
   fun post(var0: java.lang.String, var1: Any): BodyRequest {
      return post$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun post(path: String, tag: Any?, block: ((BodyRequest) -> Unit)?): BodyRequest {
      var var3: BodyRequest = new BodyRequest();
      var3.setPath(var0);
      var3.setMethod(Method.POST);
      var3.tag(var1);
      if (var2 != null) {
         var2.invoke(var3);
      }

      return var3;
   }

   @JvmStatic
   fun put(var0: java.lang.String): BodyRequest {
      return put$default(var0, null, null, 6, null);
   }

   @JvmStatic
   fun put(var0: java.lang.String, var1: Any): BodyRequest {
      return put$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun put(path: String, tag: Any?, block: ((BodyRequest) -> Unit)?): BodyRequest {
      var var3: BodyRequest = new BodyRequest();
      var3.setPath(var0);
      var3.setMethod(Method.PUT);
      var3.tag(var1);
      if (var2 != null) {
         var2.invoke(var3);
      }

      return var3;
   }

   @JvmStatic
   public fun removeDownloadListener(id: Any, progressListener: ProgressListener): Boolean {
      var0 = getRequestById(var0);
      if (var0 != null) {
         RequestExtensionKt.downloadListeners(var0).remove(var1);
         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   public fun removeUploadListener(id: Any, progressListener: ProgressListener): Boolean {
      var0 = getRequestById(var0);
      if (var0 != null) {
         RequestExtensionKt.uploadListeners(var0).remove(var1);
         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   fun trace(var0: java.lang.String): UrlRequest {
      return trace$default(var0, null, null, 6, null);
   }

   @JvmStatic
   fun trace(var0: java.lang.String, var1: Any): UrlRequest {
      return trace$default(var0, var1, null, 4, null);
   }

   @JvmStatic
   public fun trace(path: String, tag: Any?, block: ((UrlRequest) -> Unit)?): UrlRequest {
      var var3: UrlRequest = new UrlRequest();
      var3.setPath(var0);
      var3.setMethod(Method.TRACE);
      var3.tag(var1);
      if (var2 != null) {
         var2.invoke(var3);
      }

      return var3;
   }
}
