package com.drake.net.body

import com.drake.net.interfaces.ProgressListener
import java.util.concurrent.ConcurrentLinkedQueue
import kotlin.jvm.functions.Function0
import okhttp3.Headers
import okhttp3.RequestBody
import okhttp3.ResponseBody
import okhttp3.MultipartBody.Part
import okio.Buffer
import okio.BufferedSink
import okio.BufferedSource
import okio.ByteString

public fun Part.fileName(): String? {
   var var2: Headers = var0.headers();
   var var3: java.lang.String = null;
   if (var2 != null) {
      var var4: java.lang.String = var2.get("Content-Disposition");
      if (var4 == null) {
         var3 = null;
      } else {
         var var5: MatchResult = Regex.find$default(new Regex(";\\sfilename=\"(.+?)\""), var4, 0, 2, null);
         var3 = null;
         if (var5 != null) {
            var var6: java.util.List = var5.getGroupValues();
            var3 = null;
            if (var6 != null) {
               var3 = CollectionsKt.getOrNull(var6, 1) as java.lang.String;
            }
         }
      }
   }

   return var3;
}

public fun Part.name(): String? {
   var var2: Headers = var0.headers();
   var var3: java.lang.String = null;
   if (var2 != null) {
      var var4: java.lang.String = var2.get("Content-Disposition");
      if (var4 == null) {
         var3 = null;
      } else {
         var var5: MatchResult = Regex.find$default(new Regex(";\\sname=\"(.+?)\""), var4, 0, 2, null);
         var3 = null;
         if (var5 != null) {
            var var6: java.util.List = var5.getGroupValues();
            var3 = null;
            if (var6 != null) {
               var3 = CollectionsKt.getOrNull(var6, 1) as java.lang.String;
            }
         }
      }
   }

   return var3;
}

public fun RequestBody.peekBytes(byteCount: Long): ByteString {
   var var3: Buffer = new Buffer();
   var0.writeTo(var3 as BufferedSink);
   if (var1 < 0L) {
      var1 = var3.size();
   } else {
      var1 = Math.min(var3.size(), var1);
   }

   return var3.readByteString(var1);
}

public fun ResponseBody.peekBytes(byteCount: Long): ByteString {
   var var3: BufferedSource = var0.source().peek();
   var3.request(var1);
   if (var1 < 0L) {
      var1 = var3.getBuffer().size();
   } else {
      var1 = Math.min(var1, var3.getBuffer().size());
   }

   return var3.readByteString(var1);
}

@JvmSynthetic
fun `peekBytes$default`(var0: RequestBody, var1: Long, var3: Int, var4: Any): ByteString {
   if ((var3 and 1) != 0) {
      var1 = 1048576L;
   }

   return peekBytes(var0, var1);
}

@JvmSynthetic
fun `peekBytes$default`(var0: ResponseBody, var1: Long, var3: Int, var4: Any): ByteString {
   if ((var3 and 1) != 0) {
      var1 = 1048576L;
   }

   return peekBytes(var0, var1);
}

public fun RequestBody.toNetRequestBody(listeners: ConcurrentLinkedQueue<ProgressListener>?): NetRequestBody {
   return new NetRequestBody(var0, var1);
}

@JvmSynthetic
fun `toNetRequestBody$default`(var0: RequestBody, var1: ConcurrentLinkedQueue, var2: Int, var3: Any): NetRequestBody {
   if ((var2 and 1) != 0) {
      var1 = null;
   }

   return toNetRequestBody(var0, var1);
}

public fun ResponseBody.toNetResponseBody(listeners: ConcurrentLinkedQueue<ProgressListener>?, complete: (() -> Unit)?): NetResponseBody {
   return new NetResponseBody(var0, var1, var2);
}

@JvmSynthetic
fun `toNetResponseBody$default`(var0: ResponseBody, var1: ConcurrentLinkedQueue, var2: Function0, var3: Int, var4: Any): NetResponseBody {
   if ((var3 and 1) != 0) {
      var1 = null;
   }

   if ((var3 and 2) != 0) {
      var2 = null;
   }

   return toNetResponseBody(var0, var1, var2);
}

public fun Part.value(): String? {
   var var2: java.lang.String = fileName(var0);
   var var1: java.lang.String = var2;
   if (var2 == null) {
      var1 = peekBytes$default(var0.body(), 0L, 1, null).utf8();
   }

   return var1;
}

