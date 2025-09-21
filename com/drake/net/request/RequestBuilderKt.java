package com.drake.net.request

import com.drake.net.convert.NetConverter
import com.drake.net.interfaces.ProgressListener
import com.drake.net.tag.NetTag
import java.util.HashMap
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.KType
import okhttp3.OkHttpUtils
import okhttp3.Request.Builder

public final var group: Any?
   public final get() {
      var var3: NetTag.RequestGroup = (NetTag.RequestGroup)tags(var0).get(NetTag.RequestGroup.class);
      if (var3 !is NetTag.RequestGroup) {
         var3 = null;
      }

      var3 = var3;
      if (var3 != null) {
         var3 = (NetTag.RequestGroup)var3.unbox-impl();
      } else {
         var3 = null;
      }

      if (var3 == null) {
         var3 = null;
      }

      return var3;
   }

   public final set(value) {
      var var2: NetTag.RequestGroup = null;
      if (var1 != null) {
         var1 = NetTag.RequestGroup.constructor-impl(var1);
      } else {
         var1 = null;
      }

      if (var1 != null) {
         var2 = NetTag.RequestGroup.box-impl(var1);
      }

      var0.tag(NetTag.RequestGroup::class.java, var2);
   }

public final var id: Any?
   public final get() {
      var var3: NetTag.RequestId = (NetTag.RequestId)tags(var0).get(NetTag.RequestId.class);
      if (var3 !is NetTag.RequestId) {
         var3 = null;
      }

      var3 = var3;
      if (var3 != null) {
         var3 = (NetTag.RequestId)var3.unbox-impl();
      } else {
         var3 = null;
      }

      if (var3 == null) {
         var3 = null;
      }

      return var3;
   }

   public final set(value) {
      var var2: NetTag.RequestId = null;
      if (var1 != null) {
         var1 = NetTag.RequestId.constructor-impl(var1);
      } else {
         var1 = null;
      }

      if (var1 != null) {
         var2 = NetTag.RequestId.box-impl(var1);
      }

      var0.tag(NetTag.RequestId::class.java, var2);
   }

public final var kType: KType?
   public final get() {
      var var3: NetTag.RequestKType = (NetTag.RequestKType)tags(var0).get(NetTag.RequestKType.class);
      if (var3 !is NetTag.RequestKType) {
         var3 = null;
      }

      var3 = var3;
      var var5: KType;
      if (var3 != null) {
         var5 = var3.unbox-impl();
      } else {
         var5 = null;
      }

      if (var5 == null) {
         var5 = null;
      }

      return var5;
   }

   public final set(value) {
      var var2: NetTag.RequestKType = null;
      if (var1 != null) {
         var1 = NetTag.RequestKType.constructor-impl(var1);
      } else {
         var1 = null;
      }

      if (var1 != null) {
         var2 = NetTag.RequestKType.box-impl(var1);
      }

      var0.tag(NetTag.RequestKType::class.java, var2);
   }

public fun Builder.downloadListeners(): ConcurrentLinkedQueue<ProgressListener> {
   var var2: Any = tags(var0).get(NetTag.DownloadListeners.class);
   var var1: Any = var2;
   if (var2 !is NetTag.DownloadListeners) {
      var1 = null;
   }

   var1 = var1 as NetTag.DownloadListeners;
   var var3: NetTag.DownloadListeners;
   if (var1 as NetTag.DownloadListeners != null) {
      var3 = (NetTag.DownloadListeners)var1;
   } else {
      var1 = new NetTag.DownloadListeners();
      var0.tag(NetTag.DownloadListeners::class.java, var1);
      var3 = (NetTag.DownloadListeners)var1;
   }

   return var3;
}

public fun Builder.extras(): HashMap<String, Any?> {
   var var2: Any = tags(var0).get(NetTag.Extras.class);
   var var1: Any = var2;
   if (var2 !is NetTag.Extras) {
      var1 = null;
   }

   var1 = var1 as NetTag.Extras;
   var var3: NetTag.Extras;
   if (var1 as NetTag.Extras != null) {
      var3 = (NetTag.Extras)var1;
   } else {
      var1 = new NetTag.Extras();
      var0.tag(NetTag.Extras::class.java, var1);
      var3 = (NetTag.Extras)var1;
   }

   return var3;
}

public fun Builder.headers(): okhttp3.Headers.Builder {
   var var1: okhttp3.Headers.Builder = OkHttpUtils.headers(var0);
   return var1;
}

public fun Builder.setConverter(converter: NetConverter): Builder {
   var0.tag(NetConverter::class.java, var1);
   return var0;
}

public fun Builder.setExtra(name: String, value: Any?): Builder {
   var var3: HashMap = extras(var0);
   if (var2 == null) {
      var3.remove(var1);
   } else {
      var3.put(var1, var2);
   }

   return var0;
}

@JvmSynthetic
public inline fun <reified T> Builder.tagOf(): T? {
   var var1: java.util.Map = tags(var0);
   Intrinsics.reifiedOperationMarker(4, "T");
   var var2: Any = var1.get(Object.class);
   Intrinsics.reifiedOperationMarker(2, "T");
   return (T)(var2 as Object);
}

@JvmSynthetic
public inline fun <reified T> Builder.tagOf(value: T?): Builder {
   var0 = var0;
   Intrinsics.reifiedOperationMarker(4, "T");
   var0.tag(Object::class.java, var1);
   return var0;
}

public fun Builder.tags(): MutableMap<Class<*>, Any?> {
   var var1: java.util.Map = OkHttpUtils.tags(var0);
   return var1;
}

public fun Builder.uploadListeners(): ConcurrentLinkedQueue<ProgressListener> {
   var var2: Any = tags(var0).get(NetTag.UploadListeners.class);
   var var1: Any = var2;
   if (var2 !is NetTag.UploadListeners) {
      var1 = null;
   }

   var1 = var1 as NetTag.UploadListeners;
   var var3: NetTag.UploadListeners;
   if (var1 as NetTag.UploadListeners != null) {
      var3 = (NetTag.UploadListeners)var1;
   } else {
      var1 = new NetTag.UploadListeners();
      var0.tag(NetTag.UploadListeners::class.java, var1);
      var3 = (NetTag.UploadListeners)var1;
   }

   return var3;
}

