package okhttp3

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
import java.util.Objects
import java.util.TreeSet
import kotlin.jvm.internal.StringCompanionObject
import okhttp3.internal.Util
import okhttp3.internal.cache.CacheRequest
import okhttp3.internal.cache.CacheStrategy
import okhttp3.internal.cache.DiskLruCache
import okhttp3.internal.cache.DiskLruCache.Editor
import okhttp3.internal.cache.DiskLruCache.Snapshot
import okhttp3.internal.concurrent.TaskRunner
import okhttp3.internal.http.HttpMethod
import okhttp3.internal.http.StatusLine
import okhttp3.internal.io.FileSystem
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

class Cache internal constructor(directory: File, maxSize: Long, fileSystem: FileSystem) : Closeable, Flushable {
   @JvmStatic
   public Cache.Companion Companion = new Cache.Companion(null);
   @JvmStatic
   private int ENTRY_BODY = 1;
   @JvmStatic
   private int ENTRY_COUNT = 2;
   @JvmStatic
   private int ENTRY_METADATA = 0;
   @JvmStatic
   private int VERSION = 201105;

   internal final val cache: DiskLruCache
   public final val directory: File
      public final get() {
         return this.cache.getDirectory();
      }

   private final var hitCount: Int
   public final val isClosed: Boolean
      public final get() {
         return this.cache.isClosed();
      }

   private final var networkCount: Int
   private final var requestCount: Int
   internal final var writeAbortCount: Int
   internal final var writeSuccessCount: Int

   public constructor(directory: File, maxSize: Long) : this(var1, var2, FileSystem.SYSTEM)
   init {
      this.cache = new DiskLruCache(var4, var1, 201105, 2, var2, TaskRunner.INSTANCE);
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
   fun key(var0: HttpUrl): java.lang.String {
      return Companion.key(var0);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "directory", imports = []))
   public fun directory(): File {
      return this.cache.getDirectory();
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
      var var2: java.lang.String = Companion.key(var1.url());

      var var3: DiskLruCache.Snapshot;
      try {
         var3 = this.cache.get(var2);
      } catch (IOException var5) {
         return null;
      }

      if (var3 != null) {
         try {
            var7 = new Cache.Entry(var3.getSource(0));
         } catch (IOException var4) {
            Util.closeQuietly(var3);
            return null;
         }

         var var8: Response = var7.response(var3);
         if (!var7.matches(var1, var8)) {
            var var6: ResponseBody = var8.body();
            if (var6 != null) {
               Util.closeQuietly(var6);
            }

            return null;
         } else {
            return var8;
         }
      } else {
         return null;
      }
   }

   public fun hitCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.hitCount;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun initialize() {
      this.cache.initialize();
   }

   public fun maxSize(): Long {
      return this.cache.getMaxSize();
   }

   public fun networkCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.networkCount;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun put(response: Response): CacheRequest? {
      var var2: java.lang.String = var1.request().method();
      if (HttpMethod.INSTANCE.invalidatesCache(var1.request().method())) {
         try {
            this.remove$okhttp(var1.request());
         } catch (IOException var5) {
         }

         return null;
      } else if (var2 == "GET" xor true) {
         return null;
      } else {
         var var4: Cache.Companion = Companion;
         if (Companion.hasVaryAll(var1)) {
            return null;
         } else {
            var var3: Cache.Entry = new Cache.Entry(var1);
            var var12: DiskLruCache.Editor = null as DiskLruCache.Editor;

            label70: {
               try {
                  var11 = DiskLruCache.edit$default(this.cache, var4.key(var1.request().url()), 0L, 2, null);
               } catch (IOException var10) {
                  break label70;
               }

               if (var11 == null) {
                  return null;
               }

               var12 = var11;

               try {
                  var3.writeTo(var11);
               } catch (IOException var9) {
                  break label70;
               }

               var12 = var11;

               try {
                  var13 = new Cache.RealCacheRequest;
               } catch (IOException var8) {
                  break label70;
               }

               var12 = var11;

               try {
                  var13./* $VF: Unable to resugar constructor */<init>(this, var11);
               } catch (IOException var7) {
                  break label70;
               }

               var12 = var11;

               try {
                  return var13;
               } catch (IOException var6) {
               }
            }

            this.abortQuietly(var12);
            return null;
         }
      }
   }

   @Throws(java/io/IOException::class)
   internal fun remove(request: Request) {
      this.cache.remove(Companion.key(var1.url()));
   }

   public fun requestCount(): Int {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            var var1: Int = this.requestCount;
         } catch (java.lang.Throwable var3) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   @Throws(java/io/IOException::class)
   public fun size(): Long {
      return this.cache.size();
   }

   internal fun trackConditionalCacheHit() {
      label13: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.hitCount++;
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun trackResponse(cacheStrategy: CacheStrategy) {
      label20: {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.requestCount++;
            if (var1.getNetworkRequest() != null) {
               this.networkCount++;
            } else if (var1.getCacheResponse() != null) {
               this.hitCount++;
            }
         } catch (java.lang.Throwable var2) {
            // $VF: monitorexit
         }

         // $VF: monitorexit
      }
   }

   internal fun update(cached: Response, network: Response) {
      var var3: Cache.Entry = new Cache.Entry(var2);
      var var7: ResponseBody = var1.body();
      Objects.requireNonNull(var7, "null cannot be cast to non-null type okhttp3.Cache.CacheResponseBody");
      var var9: DiskLruCache.Snapshot = (var7 as Cache.CacheResponseBody).getSnapshot();
      var var8: DiskLruCache.Editor = null as DiskLruCache.Editor;

      label42: {
         try {
            var10 = var9.edit();
         } catch (IOException var6) {
            break label42;
         }

         if (var10 == null) {
            return;
         }

         var8 = var10;

         try {
            var3.writeTo(var10);
         } catch (IOException var5) {
            break label42;
         }

         var8 = var10;

         try {
            var10.commit();
            return;
         } catch (IOException var4) {
         }
      }

      this.abortQuietly(var8);
   }

   @Throws(java/io/IOException::class)
   public fun urls(): MutableIterator<String> {
      return new java.util.Iterator<java.lang.String>(this) {
         private boolean canRemove;
         private final java.util.Iterator<DiskLruCache.Snapshot> delegate;
         private java.lang.String nextUrl;
         final Cache this$0;

         {
            this.this$0 = var1;
            this.delegate = var1.getCache$okhttp().snapshots();
         }

         // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
         @Override
         public boolean hasNext() {
            if (this.nextUrl != null) {
               return true;
            } else {
               label112: {
                  this.canRemove = false;

                  while (this.delegate.hasNext()) {
                     var var1: Closeable;
                     var var2: java.lang.Throwable;
                     try {
                        var1 = this.delegate.next();
                        var2 = null as java.lang.Throwable;
                     } catch (IOException var8) {
                        continue;
                     }

                     try {
                        this.nextUrl = Okio.buffer((var1 as DiskLruCache.Snapshot).getSource(0)).readUtf8LineStrict();
                     } catch (java.lang.Throwable var7) {
                        var var3: java.lang.Throwable = var7;

                        try {
                           throw var3;
                        } catch (java.lang.Throwable var5) {
                           try {
                              CloseableKt.closeFinally(var1, var3);
                           } catch (IOException var4) {
                              continue;
                           }
                        }
                     }

                     try {
                        CloseableKt.closeFinally(var1, var2);
                        return true;
                     } catch (IOException var6) {
                     }
                  }

                  return false;
               }
            }
         }

         public java.lang.String next() {
            if (this.hasNext()) {
               var var1: java.lang.String = this.nextUrl;
               this.nextUrl = null as java.lang.String;
               this.canRemove = true;
               return var1;
            } else {
               throw (new NoSuchElementException()) as java.lang.Throwable;
            }
         }

         @Override
         public void remove() {
            if (this.canRemove) {
               this.delegate.remove();
            } else {
               throw (new IllegalStateException("remove() before next()".toString())) as java.lang.Throwable;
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
         var var4: Source = var1.getSource(1);
         this.bodySource = Okio.buffer(new ForwardingSource(this, var4, var4) {
            final Source $source;
            final Cache.CacheResponseBody this$0;

            {
               super(var3);
               this.this$0 = var1;
               this.$source = var2;
            }

            @Override
            public void close() throws IOException {
               this.this$0.getSnapshot().close();
               super.close();
            }
         });
      }

      public override fun contentLength(): Long {
         var var1: Long = -1L;
         if (this.contentLength != null) {
            var1 = Util.toLongOrDefault(this.contentLength, -1L);
         }

         return var1;
      }

      public override fun contentType(): MediaType? {
         var var2: MediaType;
         if (this.contentType != null) {
            var2 = MediaType.Companion.parse(this.contentType);
         } else {
            var2 = null;
         }

         return var2;
      }

      public override fun source(): BufferedSource {
         return this.bodySource;
      }
   }

   companion object Companion private constructor() {
      private const val ENTRY_BODY: Int
      private const val ENTRY_COUNT: Int
      private const val ENTRY_METADATA: Int
      private const val VERSION: Int


      private fun Headers.varyFields(): Set<String> {
         var var4: java.util.Set = null as java.util.Set;
         var var3: Int = var1.size();

         for (int var2 = 0; var2 < var3; var2++) {
            if (StringsKt.equals("Vary", var1.name(var2), true)) {
               var var6: java.lang.String = var1.value(var2);
               var var5: java.util.Set = var4;
               if (var4 == null) {
                  var5 = new TreeSet<>(StringsKt.getCASE_INSENSITIVE_ORDER(StringCompanionObject.INSTANCE));
               }

               var var8: java.util.Iterator = StringsKt.split$default(var6, new char[]{','}, false, 0, 6, null).iterator();

               while (true) {
                  var4 = var5;
                  if (!var8.hasNext()) {
                     break;
                  }

                  var var7: java.lang.String = var8.next() as java.lang.String;
                  Objects.requireNonNull(var7, "null cannot be cast to non-null type kotlin.CharSequence");
                  var5.add(StringsKt.trim(var7).toString());
               }
            }
         }

         if (var4 == null) {
            var4 = SetsKt.emptySet();
         }

         return var4;
      }

      private fun varyHeaders(requestHeaders: Headers, responseHeaders: Headers): Headers {
         var var7: java.util.Set = this.varyFields(var2);
         if (var7.isEmpty()) {
            return Util.EMPTY_HEADERS;
         } else {
            var var5: Headers.Builder = new Headers.Builder();
            var var3: Int = 0;

            for (int var4 = var1.size(); var3 < var4; var3++) {
               var var6: java.lang.String = var1.name(var3);
               if (var7.contains(var6)) {
                  var5.add(var6, var1.value(var3));
               }
            }

            return var5.build();
         }
      }

      public fun Response.hasVaryAll(): Boolean {
         return this.varyFields(var1.headers()).contains("*");
      }

      public fun key(url: HttpUrl): String {
         return ByteString.Companion.encodeUtf8(var1.toString()).md5().hex();
      }

      @Throws(java/io/IOException::class)
      internal fun readInt(source: BufferedSource): Int {
         var var10000: NumberFormatException;
         label43: {
            var var3: Long;
            var var5: java.lang.String;
            try {
               var3 = var1.readDecimalLong();
               var5 = var1.readUtf8LineStrict();
            } catch (NumberFormatException var9) {
               var10000 = var9;
               break label43;
            }

            if (var3 >= 0L && var3 <= (long)Integer.MAX_VALUE) {
               var var2: Boolean;
               label32: {
                  label31: {
                     try {
                        if (var5.length() > 0) {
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
               var11.append(var5);
               var11.append('"');
               throw (new IOException(var11.toString())) as java.lang.Throwable;
            } catch (NumberFormatException var7) {
               var10000 = var7;
            }
         }

         throw (new IOException(var10000.getMessage())) as java.lang.Throwable;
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
      public Cache.Entry.Companion Companion = new Cache.Entry.Companion(null);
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
         this.varyHeaders = Cache.Companion.varyHeaders(var1);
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
         var var3: Int = Cache.Companion.readInt$okhttp(var1);
         if (var3 == -1) {
            return CollectionsKt.emptyList();
         } else {
            var var10000: CertificateException;
            label40: {
               var var4: CertificateFactory;
               var var5: ArrayList;
               try {
                  var4 = CertificateFactory.getInstance("X.509");
                  var5 = new ArrayList(var3);
               } catch (CertificateException var10) {
                  var10000 = var10;
                  break label40;
               }

               for (int var2 = 0; var2 < var3; var2++) {
                  try {
                     var var7: java.lang.String = var1.readUtf8LineStrict();
                     var var6: Buffer = new Buffer();
                     var var12: ByteString = ByteString.Companion.decodeBase64(var7);
                     var6.write(var12);
                     var5.add(var4.generateCertificate(var6.inputStream()));
                  } catch (CertificateException var9) {
                     var10000 = var9;
                     break label40;
                  }
               }

               try {
                  return var5;
               } catch (CertificateException var8) {
                  var10000 = var8;
               }
            }

            throw (new IOException(var10000.getMessage())) as java.lang.Throwable;
         }
      }

      @Throws(java/io/IOException::class)
      private fun writeCertList(sink: BufferedSink, certificates: List<Certificate>) {
         var var10000: CertificateEncodingException;
         label35: {
            try {
               var1.writeDecimalLong((long)var2.size()).writeByte(10);
            } catch (CertificateEncodingException var9) {
               var10000 = var9;
               break label35;
            }

            var var3: Int = 0;

            var var4: Int;
            try {
               var4 = var2.size();
            } catch (CertificateEncodingException var8) {
               var10000 = var8;
               break label35;
            }

            while (true) {
               if (var3 >= var4) {
                  return;
               }

               try {
                  var var6: ByteArray = (var2.get(var3) as Certificate).getEncoded();
                  var var5: ByteString.Companion = ByteString.Companion;
                  var1.writeUtf8(ByteString.Companion.of$default(var5, var6, 0, 0, 3, null).base64()).writeByte(10);
               } catch (CertificateEncodingException var7) {
                  var10000 = var7;
                  break;
               }

               var3++;
            }
         }

         throw (new IOException(var10000.getMessage())) as java.lang.Throwable;
      }

      public fun matches(request: Request, response: Response): Boolean {
         var var3: Boolean;
         if (this.url == var1.url().toString() && this.requestMethod == var1.method() && Cache.Companion.varyMatches(var2, this.varyHeaders, var1)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      public fun response(snapshot: Snapshot): Response {
         return new Response.Builder()
            .request(new Request.Builder().url(this.url).method(this.requestMethod, null).headers(this.varyHeaders).build())
            .protocol(this.protocol)
            .code(this.code)
            .message(this.message)
            .headers(this.responseHeaders)
            .body(new Cache.CacheResponseBody(var1, this.responseHeaders.get("Content-Type"), this.responseHeaders.get("Content-Length")))
            .handshake(this.handshake)
            .sentRequestAtMillis(this.sentRequestMillis)
            .receivedResponseAtMillis(this.receivedResponseMillis)
            .build();
      }

      @Throws(java/io/IOException::class)
      public fun writeTo(editor: Editor) {
         label74: {
            var var64: Closeable = Okio.buffer(var1.newSink(0));

            label75: {
               var var10000: java.lang.Throwable;
               label76: {
                  var var4: Int;
                  var var6: BufferedSink;
                  try {
                     var6 = var64 as BufferedSink;
                     (var64 as BufferedSink).writeUtf8(this.url).writeByte(10);
                     var6.writeUtf8(this.requestMethod).writeByte(10);
                     var6.writeDecimalLong((long)this.varyHeaders.size()).writeByte(10);
                     var4 = this.varyHeaders.size();
                  } catch (java.lang.Throwable var14) {
                     var10000 = var14;
                     break label76;
                  }

                  for (int var2 = 0; var2 < var4; var2++) {
                     try {
                        var6.writeUtf8(this.varyHeaders.name(var2)).writeUtf8(": ").writeUtf8(this.varyHeaders.value(var2)).writeByte(10);
                     } catch (java.lang.Throwable var13) {
                        var10000 = var13;
                        break label76;
                     }
                  }

                  try {
                     var6.writeUtf8(new StatusLine(this.protocol, this.code, this.message).toString()).writeByte(10);
                     var6.writeDecimalLong((long)(this.responseHeaders.size() + 2)).writeByte(10);
                     var4 = this.responseHeaders.size();
                  } catch (java.lang.Throwable var12) {
                     var10000 = var12;
                     break label76;
                  }

                  for (int var65 = 0; var65 < var4; var65++) {
                     try {
                        var6.writeUtf8(this.responseHeaders.name(var65)).writeUtf8(": ").writeUtf8(this.responseHeaders.value(var65)).writeByte(10);
                     } catch (java.lang.Throwable var11) {
                        var10000 = var11;
                        break label76;
                     }
                  }

                  try {
                     var6.writeUtf8(SENT_MILLIS).writeUtf8(": ").writeDecimalLong(this.sentRequestMillis).writeByte(10);
                     var6.writeUtf8(RECEIVED_MILLIS).writeUtf8(": ").writeDecimalLong(this.receivedResponseMillis).writeByte(10);
                     if (this.isHttps()) {
                        var6.writeByte(10);
                        var var69: Handshake = this.handshake;
                        var6.writeUtf8(var69.cipherSuite().javaName()).writeByte(10);
                        this.writeCertList(var6, this.handshake.peerCertificates());
                        this.writeCertList(var6, this.handshake.localCertificates());
                        var6.writeUtf8(this.handshake.tlsVersion().javaName()).writeByte(10);
                     }
                  } catch (java.lang.Throwable var10) {
                     var10000 = var10;
                     break label76;
                  }

                  label43:
                  try {
                     break label75;
                  } catch (java.lang.Throwable var9) {
                     var10000 = var9;
                     break label43;
                  }
               }

               var var67: java.lang.Throwable = var10000;

               try {
                  throw var67;
               } catch (java.lang.Throwable var8) {
                  CloseableKt.closeFinally(var64, var10000);
               }
            }

            CloseableKt.closeFinally(var64, null as java.lang.Throwable);
         }
      }

      companion object Companion private constructor() {
         private final val RECEIVED_MILLIS: String
         private final val SENT_MILLIS: String

      }
   }

   private inner class RealCacheRequest(editor: Editor) : CacheRequest {
      Cache this$0;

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
         this.body = new ForwardingSink(this, var3) {
            final Cache.RealCacheRequest this$0;

            {
               super(var2);
               this.this$0 = var1;
            }

            // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
            // $VF: Could not inline inconsistent finally blocks
            // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
            @Override
            public void close() throws IOException {
               var var2: Cache = this.this$0.this$0;
               synchronized (this.this$0.this$0){} // $VF: monitorenter 

               var var10000: java.lang.Throwable;
               label28: {
                  var var1: Boolean;
                  try {
                     var1 = this.this$0.getDone();
                  } catch (java.lang.Throwable var5) {
                     var10000 = var5;
                     break label28;
                  }

                  if (var1) {
                     // $VF: monitorexit
                     return;
                  }

                  try {
                     this.this$0.setDone(true);
                     this.this$0.this$0.setWriteSuccessCount$okhttp(this.this$0.this$0.getWriteSuccessCount$okhttp() + 1);
                  } catch (java.lang.Throwable var4) {
                     var10000 = var4;
                     break label28;
                  }

                  // $VF: monitorexit
                  super.close();
                  Cache.RealCacheRequest.access$getEditor$p(this.this$0).commit();
                  return;
               }

               // $VF: monitorexit
               throw var10000;
            }
         };
      }

      public override fun abort() {
         var var2: Cache = this.this$0;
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
               this.this$0.setWriteAbortCount$okhttp(this.this$0.getWriteAbortCount$okhttp() + 1);
            } catch (java.lang.Throwable var5) {
               var10000 = var5;
               break label35;
            }

            // $VF: monitorexit
            Util.closeQuietly(this.cacheOut);

            try {
               this.editor.abort();
            } catch (IOException var4) {
            }

            return;
         }

         // $VF: monitorexit
         throw var10000;
      }

      public override fun body(): Sink {
         return this.body;
      }
   }
}
