package com.drake.net.cache

import com.drake.net.tag.NetTag
import java.io.Closeable
import java.io.File
import java.io.Flushable
import java.io.IOException
import java.security.cert.Certificate
import java.security.cert.CertificateEncodingException
import java.security.cert.CertificateException
import java.security.cert.CertificateFactory
import java.util.ArrayList
import java.util.NoSuchElementException
import java.util.TreeSet
import java.util.concurrent.TimeUnit
import kotlin.jvm.internal.StringCompanionObject
import okhttp3.Handshake
import okhttp3.Headers
import okhttp3.MediaType
import okhttp3.Protocol
import okhttp3.Request
import okhttp3.RequestBody
import okhttp3.Response
import okhttp3.ResponseBody
import okhttp3.Headers.Builder
import okhttp3.internal.Util
import okhttp3.internal.cache.CacheRequest
import okhttp3.internal.cache.DiskLruCache
import okhttp3.internal.cache.DiskLruCache.Editor
import okhttp3.internal.cache.DiskLruCache.Snapshot
import okhttp3.internal.http.RealResponseBody
import okhttp3.internal.http.StatusLine
import okhttp3.internal.platform.Platform
import okio.Buffer
import okio.BufferedSink
import okio.BufferedSource
import okio.ByteString
import okio.ForwardingSink
import okio.ForwardingSource
import okio.Okio
import okio.Sink
import okio.Source
import okio.Timeout

class ForceCache internal constructor(cache: DiskLruCache) : Closeable, Flushable {
   @JvmStatic
   public ForceCache.Companion Companion = new ForceCache.Companion(null);
   @JvmStatic
   private int ENTRY_BODY = 1;
   @JvmStatic
   private int ENTRY_METADATA = 0;

   public final val cache: DiskLruCache
   public final val directory: File
      public final get() {
         return this.cache.getDirectory();
      }

   public final val isClosed: Boolean
      public final get() {
         return this.cache.isClosed();
      }

   internal final var writeAbortCount: Int
   internal final var writeSuccessCount: Int

   init {
      this.cache = var1;
   }

   private fun abortQuietly(editor: Editor?) {
      if (var1 != null) {
         try {
            var1.abort();
         } catch (IOException var2) {
         }
      }
   }

   @JvmStatic
   fun key(var0: Request): java.lang.String {
      return Companion.key(var0);
   }

   @Throws(java/io/IOException::class)
   public override fun close() {
      this.cache.close();
   }

   @Throws(java/io/IOException::class)
   public fun delete() {
      this.cache.delete();
   }

   @Throws(java/io/IOException::class)
   public fun evictAll() {
      this.cache.evictAll();
   }

   @Throws(java/io/IOException::class)
   public override fun flush() {
      this.cache.flush();
   }

   internal fun get(request: Request): Response? {
      var var2: Snapshot;
      try {
         var2 = this.cache.get(Companion.key(var1));
      } catch (IOException var5) {
         return null;
      }

      if (var2 == null) {
         return null;
      } else {
         var var3: ForceCache.Entry;
         try {
            var3 = new ForceCache.Entry(var2.getSource(0));
         } catch (IOException var4) {
            Util.closeQuietly(var2 as Closeable);
            return null;
         }

         var var9: Response = var3.response(var2, var1.body());
         var var7: NetTag.CacheValidTime = var1.tag(NetTag.CacheValidTime.class) as NetTag.CacheValidTime;
         var var8: java.lang.Long;
         if (var7 != null) {
            var8 = var7.unbox-impl();
         } else {
            var8 = null;
         }

         var var6: Response;
         if (var8 != null && System.currentTimeMillis() - var9.receivedResponseAtMillis() > var8) {
            var6 = null as Response;
         } else {
            var6 = var9.newBuilder().request(var1).build();
         }

         return var6;
      }
   }

   @Throws(java/io/IOException::class)
   public fun initialize() {
      this.cache.initialize();
   }

   public fun maxSize(): Long {
      return this.cache.getMaxSize();
   }

   internal fun put(response: Response): Response {
      if (!var1.isSuccessful()) {
         return var1;
      } else {
         label50: {
            var var5: ForceCache.Entry = new ForceCache.Entry(var1);

            var var9: CacheRequest;
            label39: {
               label38: {
                  label47: {
                     try {
                        var4 = DiskLruCache.edit$default(this.cache, Companion.key(var1.request()), 0L, 2, null);
                     } catch (IOException var8) {
                        var4 = null;
                        break label47;
                     }

                     if (var4 == null) {
                        return var1;
                     }

                     try {
                        var5.writeTo(var4);
                        var12 = new ForceCache.RealCacheRequest(this, var4);
                        break label38;
                     } catch (IOException var7) {
                     }
                  }

                  this.abortQuietly(var4);
                  var9 = null as CacheRequest;
                  break label39;
               }

               var9 = var12;
            }

            if (var9 == null) {
               return var1;
            } else {
               var var6: BufferedSink = Okio.buffer(var9.body());
               var var13: ResponseBody = var1.body();
               return if (var13 == null)
                  var1
                  else
                  var1.newBuilder()
                     .body(
                        (
                           new RealResponseBody(
                              Response.header$default(var1, "Content-Type", null, 2, null),
                              var13.contentLength(),
                              Okio.buffer(new Source(var13.source(), var9, var6) {
                                 final BufferedSink $cacheBody;
                                 final CacheRequest $cacheRequest;
                                 final BufferedSource $source;
                                 private boolean cacheRequestClosed;

                                 {
                                    this.$source = var1;
                                    this.$cacheRequest = var2;
                                    this.$cacheBody = var3;
                                 }

                                 public void close() throws IOException {
                                    if (!this.cacheRequestClosed && !Util.discard(this, 100, TimeUnit.MILLISECONDS)) {
                                       this.cacheRequestClosed = true;
                                       this.$cacheRequest.abort();
                                    }

                                    this.$source.close();
                                 }

                                 public long read(Buffer var1, long var2) throws IOException {
                                    try {
                                       var2 = this.$source.read(var1, var2);
                                    } catch (IOException var4) {
                                       if (!this.cacheRequestClosed) {
                                          this.cacheRequestClosed = true;
                                          this.$cacheRequest.abort();
                                       }

                                       throw var4;
                                    }

                                    if (var2 == -1L) {
                                       if (!this.cacheRequestClosed) {
                                          this.cacheRequestClosed = true;
                                          this.$cacheBody.close();
                                       }

                                       return -1L;
                                    } else {
                                       var1.copyTo(this.$cacheBody.getBuffer(), var1.size() - var2, var2);
                                       this.$cacheBody.emitCompleteSegments();
                                       return var2;
                                    }
                                 }

                                 public Timeout timeout() {
                                    return this.$source.timeout();
                                 }
                              })
                           )
                        ) as ResponseBody
                     )
                     .build();
            }
         }
      }
   }

   @Throws(java/io/IOException::class)
   internal fun remove(request: Request) {
      this.cache.remove(Companion.key(var1));
   }

   @Throws(java/io/IOException::class)
   public fun size(): Long {
      return this.cache.size();
   }

   internal fun update(cached: Response, network: Response) {
      var var8: ForceCache.Entry = new ForceCache.Entry(var2);
      var var5: ResponseBody = var1.body();
      var var6: Snapshot = (var5 as ForceCache.CacheResponseBody).getSnapshot();

      label32: {
         try {
            var7 = var6.edit();
         } catch (IOException var4) {
            var7 = null;
            break label32;
         }

         if (var7 == null) {
            return;
         }

         try {
            var8.writeTo(var7);
            var7.commit();
            return;
         } catch (IOException var3) {
         }
      }

      this.abortQuietly(var7);
   }

   @Throws(java/io/IOException::class)
   public fun urls(): MutableIterator<String> {
      return new java.util.Iterator<java.lang.String>(this) {
         private boolean canRemove;
         private final java.util.Iterator<Snapshot> delegate;
         private java.lang.String nextUrl;

         {
            this.delegate = var1.getCache().snapshots();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         // $VF: Could not inline inconsistent finally blocks
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         @Override
         public boolean hasNext() {
            if (this.nextUrl != null) {
               return true;
            } else {
               this.canRemove = false;

               while (this.delegate.hasNext()) {
                  var var2: Closeable;
                  try {
                     var2 = this.delegate.next() as Closeable;
                  } catch (IOException var7) {
                     continue;
                  }

                  try {
                     this.nextUrl = Okio.buffer((var2 as Snapshot).getSource(0)).readUtf8LineStrict();
                     return true;
                  } catch (java.lang.Throwable var6) {
                     var var1: java.lang.Throwable = var6;
                     if (var2 != null) {
                        try {
                           var2.close();
                        } catch (java.lang.Throwable var5) {
                           var var18: java.lang.Throwable = var5;

                           label36:
                           try {
                              ExceptionsKt.addSuppressed(var1, var18);
                              break label36;
                           } catch (IOException var4) {
                              continue;
                           }
                        }
                     }

                     try {
                        throw var1;
                     } catch (IOException var3) {
                        continue;
                     }
                  }
               }

               return false;
            }
         }

         public java.lang.String next() {
            if (this.hasNext()) {
               var var1: java.lang.String = this.nextUrl;
               this.nextUrl = null;
               this.canRemove = true;
               return var1;
            } else {
               throw new NoSuchElementException();
            }
         }

         @Override
         public void remove() {
            if (this.canRemove) {
               this.delegate.remove();
            } else {
               throw new IllegalStateException("remove() before next()".toString());
            }
         }
      };
   }

   public fun writeAbortCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.writeAbortCount;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   public fun writeSuccessCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.writeSuccessCount;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   private class CacheResponseBody(snapshot: Snapshot, contentType: String?, contentLength: String?) : ResponseBody {
      private final val bodySource: BufferedSource
      private final val contentLength: String?
      private final val contentType: String?
      public final val snapshot: Snapshot

      init {
         this.snapshot = var1;
         this.contentType = var2;
         this.contentLength = var3;
         this.bodySource = Okio.buffer((new ForwardingSource(var1.getSource(1), this) {
            final ForceCache.CacheResponseBody this$0;

            {
               super(var1);
               this.this$0 = var2;
            }

            public void close() throws IOException {
               this.this$0.getSnapshot().close();
               super.close();
            }
         }) as Source);
      }

      public open fun contentLength(): Long {
         var var1: Long = -1L;
         if (this.contentLength != null) {
            var1 = Util.toLongOrDefault(this.contentLength, -1L);
         }

         return var1;
      }

      public open fun contentType(): MediaType? {
         var var2: MediaType;
         if (this.contentType != null) {
            var2 = MediaType.Companion.parse(this.contentType);
         } else {
            var2 = null;
         }

         return var2;
      }

      public open fun source(): BufferedSource {
         return this.bodySource;
      }
   }

   companion object Companion private constructor() {
      private const val ENTRY_BODY: Int
      private const val ENTRY_METADATA: Int


      private fun Headers.varyFields(): Set<String> {
         var var3: Int = var1.size();
         var var4: java.util.Set = null;

         for (int var2 = 0; var2 < var3; var2++) {
            if (StringsKt.equals("Vary", var1.name(var2), true)) {
               var var6: java.lang.String = var1.value(var2);
               var var5: java.util.Set = var4;
               if (var4 == null) {
                  var5 = new TreeSet(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
               }

               var var8: java.util.Iterator = StringsKt.split$default(var6, new char[]{','}, false, 0, 6, null).iterator();

               while (true) {
                  var4 = var5;
                  if (!var8.hasNext()) {
                     break;
                  }

                  var5.add(StringsKt.trim(var8.next() as java.lang.String).toString());
               }
            }
         }

         var var7: java.util.Set = var4;
         if (var4 == null) {
            var7 = SetsKt.emptySet();
         }

         return var7;
      }

      private fun varyHeaders(requestHeaders: Headers, responseHeaders: Headers): Headers {
         var var7: java.util.Set = this.varyFields(var2);
         if (var7.isEmpty()) {
            return Util.EMPTY_HEADERS;
         } else {
            var var6: Builder = new Builder();
            var var3: Int = 0;

            for (int var4 = var1.size(); var3 < var4; var3++) {
               var var5: java.lang.String = var1.name(var3);
               if (var7.contains(var5)) {
                  var6.add(var5, var1.value(var3));
               }
            }

            return var6.build();
         }
      }

      public fun Response.hasVaryAll(): Boolean {
         return this.varyFields(var1.headers()).contains("*");
      }

      public fun key(request: Request): String {
         var var2: NetTag.CacheKey = var1.tag(NetTag.CacheKey.class) as NetTag.CacheKey;
         var var4: java.lang.String;
         if (var2 != null) {
            var4 = var2.unbox-impl();
         } else {
            var4 = null;
         }

         var var3: java.lang.String = var4;
         if (var4 == null) {
            var var5: StringBuilder = new StringBuilder();
            var5.append(var1.method());
            var5.append(var1.url());
            var3 = var5.toString();
         }

         return ByteString.Companion.encodeUtf8(var3).sha1().hex();
      }

      @Throws(java/io/IOException::class)
      internal fun readInt(source: BufferedSource): Int {
         var var10000: NumberFormatException;
         label43: {
            var var3: Long;
            var var6: java.lang.String;
            try {
               var3 = var1.readDecimalLong();
               var6 = var1.readUtf8LineStrict();
            } catch (NumberFormatException var9) {
               var10000 = var9;
               break label43;
            }

            if (var3 >= 0L && var3 <= 2147483647L) {
               var var2: Boolean;
               label32: {
                  label31: {
                     try {
                        if (var6.length() > 0) {
                           break label31;
                        }
                     } catch (NumberFormatException var8) {
                        var10000 = var8;
                        break label43;
                     }

                     var2 = false;
                     break label32;
                  }

                  var2 = true;
               }

               if (!var2) {
                  return (int)var3;
               }
            }

            try {
               var var11: StringBuilder = new StringBuilder();
               var11.append("expected an int but was \"");
               var11.append(var3);
               var11.append(var6);
               var11.append('"');
               throw new IOException(var11.toString());
            } catch (NumberFormatException var7) {
               var10000 = var7;
            }
         }

         throw new IOException(var10000.getMessage());
      }

      public fun Response.varyHeaders(): Headers {
         var var2: Response = var1.networkResponse();
         return this.varyHeaders(var2.request().headers(), var1.headers());
      }

      public fun varyMatches(cachedResponse: Response, cachedRequest: Headers, newRequest: Request): Boolean {
         var var7: java.lang.Iterable = this.varyFields(var1.headers());
         var var4: Boolean = var7 is java.util.Collection;
         var var5: Boolean = true;
         if (var4 && (var7 as java.util.Collection).isEmpty()) {
            var4 = true;
         } else {
            var var8: java.util.Iterator = var7.iterator();

            while (true) {
               var4 = var5;
               if (!var8.hasNext()) {
                  break;
               }

               var var6: java.lang.String = var8.next() as java.lang.String;
               if (var2.values(var6) == var3.headers(var6) xor true) {
                  var4 = false;
                  break;
               }
            }
         }

         return var4;
      }
   }

   private class Entry {
      @JvmStatic
      public ForceCache.Entry.Companion Companion = new ForceCache.Entry.Companion(null);
      @JvmStatic
      private java.lang.String RECEIVED_MILLIS;
      @JvmStatic
      private java.lang.String SENT_MILLIS;

      private final val code: Int
      private final val handshake: Handshake?
      private final val isHttps: Boolean
         private final get() {
            return StringsKt.startsWith$default(this.url, "https://", false, 2, null);
         }

      private final val message: String
      private final val protocol: Protocol
      private final val receivedResponseMillis: Long
      private final val requestMethod: String
      private final val responseHeaders: Headers
      private final val sentRequestMillis: Long
      private final val url: String
      private final val varyHeaders: Headers

      @JvmStatic
      fun {
         var var0: StringBuilder = new StringBuilder();
         var0.append(Platform.Companion.get().getPrefix());
         var0.append("-Sent-Millis");
         SENT_MILLIS = var0.toString();
         var0 = new StringBuilder();
         var0.append(Platform.Companion.get().getPrefix());
         var0.append("-Received-Millis");
         RECEIVED_MILLIS = var0.toString();
      }

      public constructor(response: Response)  {
         this.url = var1.request().url().toString();
         this.varyHeaders = ForceCache.Companion.varyHeaders(var1);
         this.requestMethod = var1.request().method();
         this.protocol = var1.protocol();
         this.code = var1.code();
         this.message = var1.message();
         this.responseHeaders = var1.headers();
         this.handshake = var1.handshake();
         this.sentRequestMillis = var1.sentRequestAtMillis();
         this.receivedResponseMillis = var1.receivedResponseAtMillis();
      }


      @Throws(java/io/IOException::class)
      private fun readCertificateList(source: BufferedSource): List<Certificate> {
         var var3: Int = ForceCache.Companion.readInt$net_release(var1);
         if (var3 == -1) {
            return CollectionsKt.emptyList();
         } else {
            var var10000: CertificateException;
            label40: {
               var var4: ArrayList;
               var var6: CertificateFactory;
               try {
                  var6 = CertificateFactory.getInstance("X.509");
                  var4 = new ArrayList(var3);
               } catch (CertificateException var10) {
                  var10000 = var10;
                  break label40;
               }

               for (int var2 = 0; var2 < var3; var2++) {
                  try {
                     var var7: java.lang.String = var1.readUtf8LineStrict();
                     var var5: Buffer = new Buffer();
                     var var12: ByteString = ByteString.Companion.decodeBase64(var7);
                     var5.write(var12);
                     var4.add(var6.generateCertificate(var5.inputStream()));
                  } catch (CertificateException var9) {
                     var10000 = var9;
                     break label40;
                  }
               }

               try {
                  return var4;
               } catch (CertificateException var8) {
                  var10000 = var8;
               }
            }

            throw new IOException(var10000.getMessage());
         }
      }

      @Throws(java/io/IOException::class)
      private fun writeCertList(sink: BufferedSink, certificates: List<Certificate>) {
         var var10000: CertificateEncodingException;
         label25: {
            var var3: java.util.Iterator;
            try {
               var1.writeDecimalLong((long)var2.size()).writeByte(10);
               var3 = var2.iterator();
            } catch (CertificateEncodingException var6) {
               var10000 = var6;
               break label25;
            }

            while (true) {
               try {
                  if (!var3.hasNext()) {
                     return;
                  }

                  var var8: ByteArray = (var3.next() as Certificate).getEncoded();
                  var var4: okio.ByteString.Companion = ByteString.Companion;
                  var1.writeUtf8(okio.ByteString.Companion.of$default(var4, var8, 0, 0, 3, null).base64()).writeByte(10);
               } catch (CertificateEncodingException var5) {
                  var10000 = var5;
                  break;
               }
            }
         }

         throw new IOException(var10000.getMessage());
      }

      public fun response(snapshot: Snapshot, requestBody: RequestBody?): Response {
         var var3: java.lang.String = this.responseHeaders.get("Content-Type");
         var var4: java.lang.String = this.responseHeaders.get("Content-Length");
         var var6: okhttp3.Response.Builder = new okhttp3.Response.Builder()
            .request(new okhttp3.Request.Builder().url(this.url).method(this.requestMethod, var2).headers(this.varyHeaders).build())
            .protocol(this.protocol)
            .code(this.code)
            .message(this.message)
            .headers(this.responseHeaders)
            .handshake(this.handshake)
            .sentRequestAtMillis(this.sentRequestMillis)
            .receivedResponseAtMillis(this.receivedResponseMillis);
         return var6.cacheResponse(var6.build()).body(new ForceCache.CacheResponseBody(var1, var3, var4)).build();
      }

      @Throws(java/io/IOException::class)
      public fun writeTo(editor: Editor) {
         var var6: Closeable = Okio.buffer(var1.newSink(0)) as Closeable;
         var var64: java.lang.Throwable = null;

         var var67: Unit;
         label86: {
            var var10000: java.lang.Throwable;
            label90: {
               var var4: Int;
               try {
                  var5 = var6 as BufferedSink;
                  (var6 as BufferedSink).writeUtf8(this.url).writeByte(10);
                  var5.writeUtf8(this.requestMethod).writeByte(10);
                  var5.writeDecimalLong((long)this.varyHeaders.size()).writeByte(10);
                  var4 = this.varyHeaders.size();
               } catch (java.lang.Throwable var14) {
                  var10000 = var14;
                  break label90;
               }

               for (int var2 = 0; var2 < var4; var2++) {
                  try {
                     var5.writeUtf8(this.varyHeaders.name(var2)).writeUtf8(": ").writeUtf8(this.varyHeaders.value(var2)).writeByte(10);
                  } catch (java.lang.Throwable var13) {
                     var10000 = var13;
                     break label90;
                  }
               }

               try {
                  var5.writeUtf8(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);
                  var5.writeDecimalLong((long)(this.responseHeaders.size() + 2)).writeByte(10);
                  var4 = this.responseHeaders.size();
               } catch (java.lang.Throwable var12) {
                  var10000 = var12;
                  break label90;
               }

               for (int var65 = 0; var65 < var4; var65++) {
                  try {
                     var5.writeUtf8(this.responseHeaders.name(var65)).writeUtf8(": ").writeUtf8(this.responseHeaders.value(var65)).writeByte(10);
                  } catch (java.lang.Throwable var11) {
                     var10000 = var11;
                     break label90;
                  }
               }

               try {
                  var5.writeUtf8(SENT_MILLIS).writeUtf8(": ").writeDecimalLong(this.sentRequestMillis).writeByte(10);
                  var5.writeUtf8(RECEIVED_MILLIS).writeUtf8(": ").writeDecimalLong(this.receivedResponseMillis).writeByte(10);
                  if (this.isHttps()) {
                     var5.writeByte(10);
                     var var68: Handshake = this.handshake;
                     var5.writeUtf8(var68.cipherSuite().javaName()).writeByte(10);
                     this.writeCertList(var5, this.handshake.peerCertificates());
                     this.writeCertList(var5, this.handshake.localCertificates());
                     var5.writeUtf8(this.handshake.tlsVersion().javaName()).writeByte(10);
                  }
               } catch (java.lang.Throwable var10) {
                  var10000 = var10;
                  break label90;
               }

               label58:
               try {
                  var67 = Unit.INSTANCE;
                  break label86;
               } catch (java.lang.Throwable var9) {
                  var10000 = var9;
                  break label58;
               }
            }

            var64 = var10000;
            var67 = null;
         }

         if (var6 != null) {
            label50:
            try {
               var6.close();
            } catch (java.lang.Throwable var8) {
               if (var64 == null) {
                  var64 = var8;
               } else {
                  ExceptionsKt.addSuppressed(var64, var8);
               }
               break label50;
            }
         }

         if (var64 == null) {
            ;
         } else {
            throw var64;
         }
      }

      companion object Companion private constructor() {
         private final val RECEIVED_MILLIS: String
         private final val SENT_MILLIS: String

      }
   }

   private inner class RealCacheRequest(editor: Editor) : CacheRequest {
      ForceCache this$0;

      private final val body: Sink
      private final val cacheOut: Sink
      public final var done: Boolean
         internal set
      private final val editor: Editor

      init {
         this.this$0 = var1;
         this.editor = var2;
         var var3: Sink = var2.newSink(1);
         this.cacheOut = var3;
         this.body = (
            new ForwardingSink(var1, this, var3) {
               final ForceCache this$0;
               final ForceCache.RealCacheRequest this$1;

               {
                  super(var3);
                  this.this$0 = var1;
                  this.this$1 = var2;
               }

               // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
               // $VF: Could not inline inconsistent finally blocks
               // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
               public void close() throws IOException {
                  var var2: ForceCache = this.this$0;
                  var var3: ForceCache.RealCacheRequest = this.this$1;
                  synchronized (this.this$0){} // $VF: monitorenter 

                  var var10000: java.lang.Throwable;
                  label28: {
                     var var1: Boolean;
                     try {
                        var1 = var3.getDone();
                     } catch (java.lang.Throwable var5) {
                        var10000 = var5;
                        break label28;
                     }

                     if (var1) {
                        // $VF: monitorexit
                        return;
                     }

                     try {
                        var3.setDone(true);
                        var2.setWriteSuccessCount$net_release(var2.getWriteSuccessCount$net_release() + 1);
                     } catch (java.lang.Throwable var4) {
                        var10000 = var4;
                        break label28;
                     }

                     // $VF: monitorexit
                     super.close();
                     ForceCache.RealCacheRequest.access$getEditor$p(this.this$1).commit();
                     return;
                  }

                  // $VF: monitorexit
                  throw var10000;
               }
            }
         ) as Sink;
      }

      public open fun abort() {
         var var2: ForceCache = this.this$0;
         synchronized (this.this$0){} // $VF: monitorenter 

         var var10000: java.lang.Throwable;
         label35: {
            var var1: Boolean;
            try {
               var1 = this.done;
            } catch (java.lang.Throwable var6) {
               var10000 = var6;
               break label35;
            }

            if (var1) {
               // $VF: monitorexit
               return;
            }

            try {
               this.done = true;
               var2.setWriteAbortCount$net_release(var2.getWriteAbortCount$net_release() + 1);
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label35;
            }

            // $VF: monitorexit
            Util.closeQuietly(this.cacheOut as Closeable);

            try {
               this.editor.abort();
            } catch (IOException var4) {
            }

            return;
         }

         // $VF: monitorexit
         throw var10000;
      }

      public open fun body(): Sink {
         return this.body;
      }
   }
}
