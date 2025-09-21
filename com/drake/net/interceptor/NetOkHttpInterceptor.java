package com.drake.net.interceptor

import com.drake.net.NetConfig
import java.lang.ref.WeakReference
import okhttp3.Call
import okhttp3.Interceptor
import okhttp3.Response
import okhttp3.Interceptor.Chain

object NetOkHttpInterceptor private constructor() : Interceptor {
   @JvmStatic
   public NetOkHttpInterceptor INSTANCE = new NetOkHttpInterceptor();


   private fun appendRunningCall(chain: Chain) {
      NetConfig.INSTANCE.getRunningCalls().add(new WeakReference<>(var1.call()));
   }

   private fun removeRunningCall(chain: Chain) {
      var var2: java.util.Iterator = NetConfig.INSTANCE.getRunningCalls().iterator();

      while (var2.hasNext()) {
         var var3: Call = (var2.next() as WeakReference).get() as Call;
         if (var3 == null) {
            var2.remove();
         } else if (var3 == var1.call()) {
            var2.remove();
            break;
         }
      }
   }

   public open fun intercept(chain: Chain): Response {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.code.cfg.ExceptionRangeCFG.isCircular()" because "range" is null
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.graphToStatement(DomHelper.java:84)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:203)
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.createStatement(DomHelper.java:27)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:157)
      //
      // Bytecode:
      // 000: aload 1
      // 001: ldc "chain"
      // 003: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNullParameter (Ljava/lang/Object;Ljava/lang/String;)V
      // 006: aload 1
      // 007: invokeinterface okhttp3/Interceptor$Chain.request ()Lokhttp3/Request; 1
      // 00c: astore 8
      // 00e: aload 8
      // 010: invokevirtual okhttp3/Request.body ()Lokhttp3/RequestBody;
      // 013: astore 3
      // 014: aconst_null
      // 015: astore 6
      // 017: aconst_null
      // 018: astore 5
      // 01a: aload 3
      // 01b: ifnull 030
      // 01e: aload 3
      // 01f: aload 8
      // 021: ldc com/drake/net/tag/NetTag$UploadListeners
      // 023: invokevirtual okhttp3/Request.tag (Ljava/lang/Class;)Ljava/lang/Object;
      // 026: checkcast java/util/concurrent/ConcurrentLinkedQueue
      // 029: invokestatic com/drake/net/body/BodyExtensionKt.toNetRequestBody (Lokhttp3/RequestBody;Ljava/util/concurrent/ConcurrentLinkedQueue;)Lcom/drake/net/body/NetRequestBody;
      // 02c: astore 3
      // 02d: goto 032
      // 030: aconst_null
      // 031: astore 3
      // 032: aload 8
      // 034: ldc com/drake/net/cache/ForceCache
      // 036: invokevirtual okhttp3/Request.tag (Ljava/lang/Class;)Ljava/lang/Object;
      // 039: checkcast com/drake/net/cache/ForceCache
      // 03c: astore 7
      // 03e: aload 7
      // 040: astore 4
      // 042: aload 7
      // 044: ifnonnull 04f
      // 047: getstatic com/drake/net/NetConfig.INSTANCE Lcom/drake/net/NetConfig;
      // 04a: invokevirtual com/drake/net/NetConfig.getForceCache$net_release ()Lcom/drake/net/cache/ForceCache;
      // 04d: astore 4
      // 04f: aload 8
      // 051: ldc com/drake/net/cache/CacheMode
      // 053: invokevirtual okhttp3/Request.tag (Ljava/lang/Class;)Ljava/lang/Object;
      // 056: checkcast com/drake/net/cache/CacheMode
      // 059: astore 7
      // 05b: aload 8
      // 05d: invokevirtual okhttp3/Request.newBuilder ()Lokhttp3/Request$Builder;
      // 060: astore 9
      // 062: aload 4
      // 064: ifnull 082
      // 067: aload 7
      // 069: ifnull 082
      // 06c: aload 9
      // 06e: new okhttp3/CacheControl$Builder
      // 071: dup
      // 072: invokespecial okhttp3/CacheControl$Builder.<init> ()V
      // 075: invokevirtual okhttp3/CacheControl$Builder.noCache ()Lokhttp3/CacheControl$Builder;
      // 078: invokevirtual okhttp3/CacheControl$Builder.noStore ()Lokhttp3/CacheControl$Builder;
      // 07b: invokevirtual okhttp3/CacheControl$Builder.build ()Lokhttp3/CacheControl;
      // 07e: invokevirtual okhttp3/Request$Builder.cacheControl (Lokhttp3/CacheControl;)Lokhttp3/Request$Builder;
      // 081: pop
      // 082: aload 9
      // 084: aload 8
      // 086: invokevirtual okhttp3/Request.method ()Ljava/lang/String;
      // 089: aload 3
      // 08a: checkcast okhttp3/RequestBody
      // 08d: invokevirtual okhttp3/Request$Builder.method (Ljava/lang/String;Lokhttp3/RequestBody;)Lokhttp3/Request$Builder;
      // 090: invokevirtual okhttp3/Request$Builder.build ()Lokhttp3/Request;
      // 093: astore 8
      // 095: aload 0
      // 096: aload 1
      // 097: invokespecial com/drake/net/interceptor/NetOkHttpInterceptor.appendRunningCall (Lokhttp3/Interceptor$Chain;)V
      // 09a: aload 4
      // 09c: ifnull 158
      // 09f: aload 7
      // 0a1: ifnonnull 0a9
      // 0a4: bipush -1
      // 0a5: istore 2
      // 0a6: goto 0b3
      // 0a9: getstatic com/drake/net/interceptor/NetOkHttpInterceptor$WhenMappings.$EnumSwitchMapping$0 [I
      // 0ac: aload 7
      // 0ae: invokevirtual com/drake/net/cache/CacheMode.ordinal ()I
      // 0b1: iaload
      // 0b2: istore 2
      // 0b3: iload 2
      // 0b4: bipush 1
      // 0b5: if_icmpeq 138
      // 0b8: iload 2
      // 0b9: bipush 2
      // 0ba: if_icmpeq 116
      // 0bd: iload 2
      // 0be: bipush 3
      // 0bf: if_icmpeq 0e4
      // 0c2: iload 2
      // 0c3: bipush 4
      // 0c4: if_icmpeq 0d3
      // 0c7: aload 1
      // 0c8: aload 8
      // 0ca: invokeinterface okhttp3/Interceptor$Chain.proceed (Lokhttp3/Request;)Lokhttp3/Response; 2
      // 0cf: astore 3
      // 0d0: goto 161
      // 0d3: aload 4
      // 0d5: aload 1
      // 0d6: aload 8
      // 0d8: invokeinterface okhttp3/Interceptor$Chain.proceed (Lokhttp3/Request;)Lokhttp3/Response; 2
      // 0dd: invokevirtual com/drake/net/cache/ForceCache.put$net_release (Lokhttp3/Response;)Lokhttp3/Response;
      // 0e0: astore 3
      // 0e1: goto 161
      // 0e4: aload 4
      // 0e6: aload 1
      // 0e7: aload 8
      // 0e9: invokeinterface okhttp3/Interceptor$Chain.proceed (Lokhttp3/Request;)Lokhttp3/Response; 2
      // 0ee: invokevirtual com/drake/net/cache/ForceCache.put$net_release (Lokhttp3/Response;)Lokhttp3/Response;
      // 0f1: astore 3
      // 0f2: goto 161
      // 0f5: astore 3
      // 0f6: aload 4
      // 0f8: aload 8
      // 0fa: invokevirtual com/drake/net/cache/ForceCache.get$net_release (Lokhttp3/Request;)Lokhttp3/Response;
      // 0fd: astore 3
      // 0fe: aload 3
      // 0ff: ifnull 105
      // 102: goto 161
      // 105: new com/drake/net/exception/NoCacheException
      // 108: astore 3
      // 109: aload 3
      // 10a: aload 8
      // 10c: aconst_null
      // 10d: aconst_null
      // 10e: bipush 6
      // 110: aconst_null
      // 111: invokespecial com/drake/net/exception/NoCacheException.<init> (Lokhttp3/Request;Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 114: aload 3
      // 115: athrow
      // 116: aload 4
      // 118: aload 8
      // 11a: invokevirtual com/drake/net/cache/ForceCache.get$net_release (Lokhttp3/Request;)Lokhttp3/Response;
      // 11d: astore 7
      // 11f: aload 7
      // 121: astore 3
      // 122: aload 7
      // 124: ifnonnull 161
      // 127: aload 4
      // 129: aload 1
      // 12a: aload 8
      // 12c: invokeinterface okhttp3/Interceptor$Chain.proceed (Lokhttp3/Request;)Lokhttp3/Response; 2
      // 131: invokevirtual com/drake/net/cache/ForceCache.put$net_release (Lokhttp3/Response;)Lokhttp3/Response;
      // 134: astore 3
      // 135: goto 161
      // 138: aload 4
      // 13a: aload 8
      // 13c: invokevirtual com/drake/net/cache/ForceCache.get$net_release (Lokhttp3/Request;)Lokhttp3/Response;
      // 13f: astore 3
      // 140: aload 3
      // 141: ifnull 147
      // 144: goto 161
      // 147: new com/drake/net/exception/NoCacheException
      // 14a: astore 3
      // 14b: aload 3
      // 14c: aload 8
      // 14e: aconst_null
      // 14f: aconst_null
      // 150: bipush 6
      // 152: aconst_null
      // 153: invokespecial com/drake/net/exception/NoCacheException.<init> (Lokhttp3/Request;Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 156: aload 3
      // 157: athrow
      // 158: aload 1
      // 159: aload 8
      // 15b: invokeinterface okhttp3/Interceptor$Chain.proceed (Lokhttp3/Request;)Lokhttp3/Response; 2
      // 160: astore 3
      // 161: aload 3
      // 162: invokevirtual okhttp3/Response.body ()Lokhttp3/ResponseBody;
      // 165: astore 7
      // 167: aload 7
      // 169: ifnull 194
      // 16c: aload 8
      // 16e: ldc com/drake/net/tag/NetTag$DownloadListeners
      // 170: invokevirtual okhttp3/Request.tag (Ljava/lang/Class;)Ljava/lang/Object;
      // 173: checkcast java/util/concurrent/ConcurrentLinkedQueue
      // 176: astore 4
      // 178: new com/drake/net/interceptor/NetOkHttpInterceptor$intercept$respBody$1
      // 17b: astore 9
      // 17d: aload 9
      // 17f: aload 1
      // 180: invokespecial com/drake/net/interceptor/NetOkHttpInterceptor$intercept$respBody$1.<init> (Lokhttp3/Interceptor$Chain;)V
      // 183: aload 7
      // 185: aload 4
      // 187: aload 9
      // 189: checkcast kotlin/jvm/functions/Function0
      // 18c: invokestatic com/drake/net/body/BodyExtensionKt.toNetResponseBody (Lokhttp3/ResponseBody;Ljava/util/concurrent/ConcurrentLinkedQueue;Lkotlin/jvm/functions/Function0;)Lcom/drake/net/body/NetResponseBody;
      // 18f: astore 4
      // 191: goto 197
      // 194: aconst_null
      // 195: astore 4
      // 197: aload 3
      // 198: invokevirtual okhttp3/Response.newBuilder ()Lokhttp3/Response$Builder;
      // 19b: aload 4
      // 19d: checkcast okhttp3/ResponseBody
      // 1a0: invokevirtual okhttp3/Response$Builder.body (Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;
      // 1a3: invokevirtual okhttp3/Response$Builder.build ()Lokhttp3/Response;
      // 1a6: astore 4
      // 1a8: aload 5
      // 1aa: astore 3
      // 1ab: aload 4
      // 1ad: ifnull 1b6
      // 1b0: aload 4
      // 1b2: invokevirtual okhttp3/Response.body ()Lokhttp3/ResponseBody;
      // 1b5: astore 3
      // 1b6: aload 3
      // 1b7: ifnonnull 1bf
      // 1ba: aload 0
      // 1bb: aload 1
      // 1bc: invokespecial com/drake/net/interceptor/NetOkHttpInterceptor.removeRunningCall (Lokhttp3/Interceptor$Chain;)V
      // 1bf: aload 4
      // 1c1: areturn
      // 1c2: astore 5
      // 1c4: aload 3
      // 1c5: astore 4
      // 1c7: goto 1ec
      // 1ca: astore 4
      // 1cc: goto 20d
      // 1cf: astore 5
      // 1d1: aload 3
      // 1d2: astore 4
      // 1d4: goto 21a
      // 1d7: astore 5
      // 1d9: aload 3
      // 1da: astore 4
      // 1dc: goto 23f
      // 1df: astore 5
      // 1e1: aload 3
      // 1e2: astore 4
      // 1e4: goto 264
      // 1e7: astore 5
      // 1e9: aconst_null
      // 1ea: astore 4
      // 1ec: aload 4
      // 1ee: astore 3
      // 1ef: new com/drake/net/exception/HttpFailureException
      // 1f2: astore 7
      // 1f4: aload 4
      // 1f6: astore 3
      // 1f7: aload 7
      // 1f9: aload 8
      // 1fb: aconst_null
      // 1fc: aload 5
      // 1fe: bipush 2
      // 1ff: aconst_null
      // 200: invokespecial com/drake/net/exception/HttpFailureException.<init> (Lokhttp3/Request;Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 203: aload 4
      // 205: astore 3
      // 206: aload 7
      // 208: athrow
      // 209: astore 4
      // 20b: aconst_null
      // 20c: astore 3
      // 20d: aload 4
      // 20f: athrow
      // 210: astore 4
      // 212: goto 288
      // 215: astore 5
      // 217: aconst_null
      // 218: astore 4
      // 21a: aload 4
      // 21c: astore 3
      // 21d: new com/drake/net/exception/NetUnknownHostException
      // 220: astore 7
      // 222: aload 4
      // 224: astore 3
      // 225: aload 7
      // 227: aload 8
      // 229: aload 5
      // 22b: invokevirtual java/net/UnknownHostException.getMessage ()Ljava/lang/String;
      // 22e: aconst_null
      // 22f: bipush 4
      // 230: aconst_null
      // 231: invokespecial com/drake/net/exception/NetUnknownHostException.<init> (Lokhttp3/Request;Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 234: aload 4
      // 236: astore 3
      // 237: aload 7
      // 239: athrow
      // 23a: astore 5
      // 23c: aconst_null
      // 23d: astore 4
      // 23f: aload 4
      // 241: astore 3
      // 242: new com/drake/net/exception/NetConnectException
      // 245: astore 7
      // 247: aload 4
      // 249: astore 3
      // 24a: aload 7
      // 24c: aload 8
      // 24e: aconst_null
      // 24f: aload 5
      // 251: checkcast java/lang/Throwable
      // 254: bipush 2
      // 255: aconst_null
      // 256: invokespecial com/drake/net/exception/NetConnectException.<init> (Lokhttp3/Request;Ljava/lang/String;Ljava/lang/Throwable;ILkotlin/jvm/internal/DefaultConstructorMarker;)V
      // 259: aload 4
      // 25b: astore 3
      // 25c: aload 7
      // 25e: athrow
      // 25f: astore 5
      // 261: aconst_null
      // 262: astore 4
      // 264: aload 4
      // 266: astore 3
      // 267: new com/drake/net/exception/NetSocketTimeoutException
      // 26a: astore 7
      // 26c: aload 4
      // 26e: astore 3
      // 26f: aload 7
      // 271: aload 8
      // 273: aload 5
      // 275: invokevirtual java/net/SocketTimeoutException.getMessage ()Ljava/lang/String;
      // 278: aload 5
      // 27a: checkcast java/lang/Throwable
      // 27d: invokespecial com/drake/net/exception/NetSocketTimeoutException.<init> (Lokhttp3/Request;Ljava/lang/String;Ljava/lang/Throwable;)V
      // 280: aload 4
      // 282: astore 3
      // 283: aload 7
      // 285: athrow
      // 286: astore 4
      // 288: aload 6
      // 28a: astore 5
      // 28c: aload 3
      // 28d: ifnull 296
      // 290: aload 3
      // 291: invokevirtual okhttp3/Response.body ()Lokhttp3/ResponseBody;
      // 294: astore 5
      // 296: aload 5
      // 298: ifnonnull 2a0
      // 29b: aload 0
      // 29c: aload 1
      // 29d: invokespecial com/drake/net/interceptor/NetOkHttpInterceptor.removeRunningCall (Lokhttp3/Interceptor$Chain;)V
      // 2a0: aload 4
      // 2a2: athrow
   }
}
