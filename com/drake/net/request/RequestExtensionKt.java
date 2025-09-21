package com.drake.net.request

import com.drake.net.NetConfig
import com.drake.net.convert.NetConverter
import com.drake.net.interfaces.ProgressListener
import com.drake.net.tag.NetTag
import java.util.HashMap
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.jvm.internal.Intrinsics
import kotlin.reflect.KType
import okhttp3.OkHttpUtils
import okhttp3.Request

public final var group: Any?
   public final get() {
      var var2: NetTag.RequestGroup = var0.tag(NetTag.RequestGroup.class) as NetTag.RequestGroup;
      var var3: Any;
      if (var2 != null) {
         var3 = var2.unbox-impl();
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

      if (var2 == null) {
         tags(var0).remove(NetTag.RequestGroup::class.java);
      } else {
         tags(var0).put(NetTag.RequestGroup::class.java, var2);
      }
   }

public final var id: Any?
   public final get() {
      var var2: NetTag.RequestId = var0.tag(NetTag.RequestId.class) as NetTag.RequestId;
      var var3: Any;
      if (var2 != null) {
         var3 = var2.unbox-impl();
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

      if (var2 == null) {
         tags(var0).remove(NetTag.RequestId::class.java);
      } else {
         tags(var0).put(NetTag.RequestId::class.java, var2);
      }
   }

public final var kType: KType?
   public final get() {
      var var2: NetTag.RequestKType = var0.tag(NetTag.RequestKType.class) as NetTag.RequestKType;
      var var3: KType;
      if (var2 != null) {
         var3 = var2.unbox-impl();
      } else {
         var3 = null;
      }

      if (var3 == null) {
         var3 = null;
      }

      return var3;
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

      if (var2 == null) {
         tags(var0).remove(NetTag.RequestKType::class.java);
      } else {
         tags(var0).put(NetTag.RequestKType::class.java, var2);
      }
   }

public fun Request.converter(): NetConverter {
   var var1: NetConverter = var0.tag(NetConverter.class) as NetConverter;
   var var2: NetConverter = var1;
   if (var1 == null) {
      var2 = NetConfig.INSTANCE.getConverter();
   }

   return var2;
}

public fun Request.downloadConflictRename(): Boolean {
   var var2: NetTag.DownloadFileConflictRename = var0.tag(NetTag.DownloadFileConflictRename.class) as NetTag.DownloadFileConflictRename;
   var var1: Boolean = true;
   if (var2 == null || !var2.unbox-impl()) {
      var1 = false;
   }

   return var1;
}

public fun Request.downloadFileDir(): String {
   var var2: NetTag.DownloadFileDir = var0.tag(NetTag.DownloadFileDir.class) as NetTag.DownloadFileDir;
   var var3: java.lang.String;
   if (var2 != null) {
      var3 = var2.unbox-impl();
   } else {
      var3 = null;
   }

   var var1: java.lang.String = var3;
   if (var3 == null) {
      var1 = NetConfig.INSTANCE.getApp().getFilesDir().getAbsolutePath();
   }

   return var1;
}

public fun Request.downloadFileName(): String? {
   var var2: NetTag.DownloadFileName = var0.tag(NetTag.DownloadFileName.class) as NetTag.DownloadFileName;
   var var3: java.lang.String;
   if (var2 != null) {
      var3 = var2.unbox-impl();
   } else {
      var3 = null;
   }

   if (var3 == null) {
      var3 = null;
   }

   return var3;
}

public fun Request.downloadFileNameDecode(): Boolean {
   var var2: NetTag.DownloadFileNameDecode = var0.tag(NetTag.DownloadFileNameDecode.class) as NetTag.DownloadFileNameDecode;
   var var1: Boolean = true;
   if (var2 == null || !var2.unbox-impl()) {
      var1 = false;
   }

   return var1;
}

public fun Request.downloadListeners(): ConcurrentLinkedQueue<ProgressListener> {
   var var1: NetTag.DownloadListeners = var0.tag(NetTag.DownloadListeners.class) as NetTag.DownloadListeners;
   var var2: NetTag.DownloadListeners;
   if (var1 != null) {
      var2 = var1;
   } else {
      var1 = new NetTag.DownloadListeners();
      tags(var0).put(NetTag.DownloadListeners::class.java, var1);
      var2 = var1;
   }

   return var2;
}

public fun Request.downloadMd5Verify(): Boolean {
   var var2: NetTag.DownloadFileMD5Verify = var0.tag(NetTag.DownloadFileMD5Verify.class) as NetTag.DownloadFileMD5Verify;
   var var1: Boolean = true;
   if (var2 == null || !var2.unbox-impl()) {
      var1 = false;
   }

   return var1;
}

public fun Request.downloadTempFile(): Boolean {
   var var2: NetTag.DownloadTempFile = var0.tag(NetTag.DownloadTempFile.class) as NetTag.DownloadTempFile;
   var var1: Boolean = true;
   if (var2 == null || !var2.unbox-impl()) {
      var1 = false;
   }

   return var1;
}

public fun Request.extra(name: String): Any? {
   var var2: NetTag.Extras = var0.tag(NetTag.Extras.class) as NetTag.Extras;
   var var3: Any;
   if (var2 != null) {
      var3 = var2.get((Object)var1);
   } else {
      var3 = null;
   }

   return var3;
}

public fun Request.extras(): HashMap<String, Any?> {
   var var1: java.util.Map = tags(var0);
   var var2: NetTag.Extras = var1.get(NetTag.Extras.class) as NetTag.Extras;
   if (var2 == null) {
      var2 = new NetTag.Extras();
      var1.put(NetTag.Extras::class.java, var2);
   }

   return var2;
}

@JvmSynthetic
public inline fun <reified T> Request.tagOf(): T? {
   Intrinsics.reifiedOperationMarker(4, "T");
   return (T)var0.tag(Object::class.java);
}

@JvmSynthetic
public inline fun <reified T> Request.tagOf(value: T?): Request {
   var0 = var0;
   if (var1 == null) {
      var1 = tags(var0);
      Intrinsics.reifiedOperationMarker(4, "T");
      var1.remove(Object::class.java);
   } else {
      var var2: java.util.Map = tags(var0);
      Intrinsics.reifiedOperationMarker(4, "T");
      var2.put(Object::class.java, var1);
   }

   return var0;
}

public fun Request.tags(): MutableMap<Class<*>, Any?> {
   var var1: java.util.Map = OkHttpUtils.tags(var0);
   return var1;
}

public fun Request.uploadListeners(): ConcurrentLinkedQueue<ProgressListener> {
   var var1: NetTag.UploadListeners = var0.tag(NetTag.UploadListeners.class) as NetTag.UploadListeners;
   var var2: NetTag.UploadListeners;
   if (var1 != null) {
      var2 = var1;
   } else {
      var1 = new NetTag.UploadListeners();
      tags(var0).put(NetTag.UploadListeners::class.java, var1);
      var2 = var1;
   }

   return var2;
}

