package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Predicate;
import com.google.common.collect.ForwardingMap;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Sets;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.io.OutputStream;
import java.lang.reflect.Method;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.NoRouteToHostException;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.zip.GZIPInputStream;

public class DefaultHttpDataSource extends BaseDataSource implements HttpDataSource {
   public static final int DEFAULT_CONNECT_TIMEOUT_MILLIS = 8000;
   public static final int DEFAULT_READ_TIMEOUT_MILLIS = 8000;
   private static final int HTTP_STATUS_PERMANENT_REDIRECT = 308;
   private static final int HTTP_STATUS_TEMPORARY_REDIRECT = 307;
   private static final long MAX_BYTES_TO_DRAIN = 2048L;
   private static final int MAX_REDIRECTS = 20;
   private static final String TAG = "DefaultHttpDataSource";
   private final boolean allowCrossProtocolRedirects;
   private long bytesRead;
   private long bytesToRead;
   private final int connectTimeoutMillis;
   private HttpURLConnection connection;
   private Predicate<String> contentTypePredicate;
   private DataSpec dataSpec;
   private final HttpDataSource.RequestProperties defaultRequestProperties;
   private InputStream inputStream;
   private final boolean keepPostFor302Redirects;
   private boolean opened;
   private final int readTimeoutMillis;
   private final HttpDataSource.RequestProperties requestProperties;
   private int responseCode;
   private final String userAgent;

   @Deprecated
   public DefaultHttpDataSource() {
      this(null, 8000, 8000);
   }

   @Deprecated
   public DefaultHttpDataSource(String var1) {
      this(var1, 8000, 8000);
   }

   @Deprecated
   public DefaultHttpDataSource(String var1, int var2, int var3) {
      this(var1, var2, var3, false, null);
   }

   @Deprecated
   public DefaultHttpDataSource(String var1, int var2, int var3, boolean var4, HttpDataSource.RequestProperties var5) {
      this(var1, var2, var3, var4, var5, null, false);
   }

   private DefaultHttpDataSource(String var1, int var2, int var3, boolean var4, HttpDataSource.RequestProperties var5, Predicate<String> var6, boolean var7) {
      super(true);
      this.userAgent = var1;
      this.connectTimeoutMillis = var2;
      this.readTimeoutMillis = var3;
      this.allowCrossProtocolRedirects = var4;
      this.defaultRequestProperties = var5;
      this.contentTypePredicate = var6;
      this.requestProperties = new HttpDataSource.RequestProperties();
      this.keepPostFor302Redirects = var7;
   }

   private void closeConnectionQuietly() {
      HttpURLConnection var1 = this.connection;
      if (var1 != null) {
         try {
            var1.disconnect();
         } catch (Exception var2) {
            Log.e("DefaultHttpDataSource", "Unexpected error while disconnecting", var2);
         }

         this.connection = null;
      }
   }

   private URL handleRedirect(URL var1, String var2, DataSpec var3) throws HttpDataSource.HttpDataSourceException {
      if (var2 != null) {
         URL var4;
         try {
            var4 = new URL(var1, var2);
         } catch (MalformedURLException var5) {
            throw new HttpDataSource.HttpDataSourceException(var5, var3, 2001, 1);
         }

         var2 = var4.getProtocol();
         if (!"https".equals(var2) && !"http".equals(var2)) {
            String var7 = String.valueOf(var2);
            String var8;
            if (var7.length() != 0) {
               var8 = "Unsupported protocol redirect: ".concat(var7);
            } else {
               var8 = new String("Unsupported protocol redirect: ");
            }

            throw new HttpDataSource.HttpDataSourceException(var8, var3, 2001, 1);
         } else if (!this.allowCrossProtocolRedirects && !var2.equals(var1.getProtocol())) {
            String var10 = var1.getProtocol();
            StringBuilder var6 = new StringBuilder(String.valueOf(var10).length() + 41 + String.valueOf(var2).length());
            var6.append("Disallowed cross-protocol redirect (");
            var6.append(var10);
            var6.append(" to ");
            var6.append(var2);
            var6.append(")");
            throw new HttpDataSource.HttpDataSourceException(var6.toString(), var3, 2001, 1);
         } else {
            return var4;
         }
      } else {
         throw new HttpDataSource.HttpDataSourceException("Null location redirect", var3, 2001, 1);
      }
   }

   private static boolean isCompressed(HttpURLConnection var0) {
      return "gzip".equalsIgnoreCase(var0.getHeaderField("Content-Encoding"));
   }

   private HttpURLConnection makeConnection(DataSpec var1) throws IOException {
      URL var11 = new URL(var1.uri.toString());
      int var2 = var1.httpMethod;
      byte[] var10 = var1.httpBody;
      long var7 = var1.position;
      long var5 = var1.length;
      boolean var9 = var1.isFlagSet(1);
      if (!this.allowCrossProtocolRedirects && !this.keepPostFor302Redirects) {
         return this.makeConnection(var11, var2, var10, var7, var5, var9, true, var1.httpRequestHeaders);
      } else {
         int var3 = 0;

         while (true) {
            int var4 = var3 + 1;
            if (var3 > 20) {
               StringBuilder var16 = new StringBuilder(31);
               var16.append("Too many redirects: ");
               var16.append(var4);
               throw new HttpDataSource.HttpDataSourceException(new NoRouteToHostException(var16.toString()), var1, 2001, 1);
            }

            HttpURLConnection var13 = this.makeConnection(var11, var2, var10, var7, var5, var9, false, var1.httpRequestHeaders);
            var3 = var13.getResponseCode();
            String var12 = var13.getHeaderField("Location");
            if (var2 != 1 && var2 != 3 || var3 != 300 && var3 != 301 && var3 != 302 && var3 != 303 && var3 != 307 && var3 != 308) {
               if (var2 != 2 || var3 != 300 && var3 != 301 && var3 != 302 && var3 != 303) {
                  return var13;
               }

               var13.disconnect();
               boolean var15;
               if (this.keepPostFor302Redirects && var3 == 302) {
                  var15 = true;
               } else {
                  var15 = false;
               }

               if (!var15) {
                  var10 = null;
                  var2 = 1;
               }

               var11 = this.handleRedirect(var11, var12, var1);
            } else {
               var13.disconnect();
               var11 = this.handleRedirect(var11, var12, var1);
            }

            var3 = var4;
         }
      }
   }

   private HttpURLConnection makeConnection(URL var1, int var2, byte[] var3, long var4, long var6, boolean var8, boolean var9, Map<String, String> var10) throws IOException {
      HttpURLConnection var11 = this.openConnection(var1);
      var11.setConnectTimeout(this.connectTimeoutMillis);
      var11.setReadTimeout(this.readTimeoutMillis);
      HashMap var12 = new HashMap();
      HttpDataSource.RequestProperties var13 = this.defaultRequestProperties;
      if (var13 != null) {
         var12.putAll(var13.getSnapshot());
      }

      var12.putAll(this.requestProperties.getSnapshot());
      var12.putAll(var10);

      for (Entry var20 : var12.entrySet()) {
         var11.setRequestProperty((String)var20.getKey(), (String)var20.getValue());
      }

      String var15 = HttpUtil.buildRangeRequestHeader(var4, var6);
      if (var15 != null) {
         var11.setRequestProperty("Range", var15);
      }

      String var16 = this.userAgent;
      if (var16 != null) {
         var11.setRequestProperty("User-Agent", var16);
      }

      String var17;
      if (var8) {
         var17 = "gzip";
      } else {
         var17 = "identity";
      }

      var11.setRequestProperty("Accept-Encoding", var17);
      var11.setInstanceFollowRedirects(var9);
      if (var3 != null) {
         var8 = true;
      } else {
         var8 = false;
      }

      var11.setDoOutput(var8);
      var11.setRequestMethod(DataSpec.getStringForHttpMethod(var2));
      if (var3 != null) {
         var11.setFixedLengthStreamingMode(var3.length);
         var11.connect();
         OutputStream var18 = var11.getOutputStream();
         var18.write(var3);
         var18.close();
      } else {
         var11.connect();
      }

      return var11;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static void maybeTerminateInputStream(HttpURLConnection var0, long var1) {
      if (var0 != null && Util.SDK_INT >= 19 && Util.SDK_INT <= 20) {
         try {
            var8 = var0.getInputStream();
         } catch (Exception var7) {
            boolean var10001 = false;
            return;
         }

         if (var1 == -1L) {
            try {
               if (var8.read() == -1) {
                  return;
               }
            } catch (Exception var6) {
               boolean var10 = false;
               return;
            }
         } else if (var1 <= 2048L) {
            return;
         }

         try {
            String var3 = var8.getClass().getName();
            if (!"com.android.okhttp.internal.http.HttpTransport$ChunkedInputStream".equals(var3)
               && !"com.android.okhttp.internal.http.HttpTransport$FixedLengthInputStream".equals(var3)) {
               return;
            }
         } catch (Exception var5) {
            boolean var11 = false;
            return;
         }

         try {
            Method var9 = Assertions.checkNotNull(var8.getClass().getSuperclass()).getDeclaredMethod("unexpectedEndOfInput");
            var9.setAccessible(true);
            var9.invoke(var8);
         } catch (Exception var4) {
            boolean var12 = false;
         }
      }
   }

   private int readInternal(byte[] var1, int var2, int var3) throws IOException {
      if (var3 == 0) {
         return 0;
      } else {
         long var5 = this.bytesToRead;
         int var4 = var3;
         if (var5 != -1L) {
            var5 -= this.bytesRead;
            if (var5 == 0L) {
               return -1;
            }

            var4 = (int)Math.min((long)var3, var5);
         }

         var2 = Util.castNonNull(this.inputStream).read(var1, var2, var4);
         if (var2 == -1) {
            return -1;
         } else {
            this.bytesRead += (long)var2;
            this.bytesTransferred(var2);
            return var2;
         }
      }
   }

   private void skipFully(long var1, DataSpec var3) throws IOException {
      if (var1 != 0L) {
         byte[] var5 = new byte[4096];

         while (var1 > 0L) {
            int var4 = (int)Math.min(var1, (long)4096);
            var4 = Util.castNonNull(this.inputStream).read(var5, 0, var4);
            if (Thread.currentThread().isInterrupted()) {
               throw new HttpDataSource.HttpDataSourceException(new InterruptedIOException(), var3, 2000, 1);
            }

            if (var4 == -1) {
               throw new HttpDataSource.HttpDataSourceException(var3, 2008, 1);
            }

            var1 -= (long)var4;
            this.bytesTransferred(var4);
         }
      }
   }

   @Override
   public void clearAllRequestProperties() {
      this.requestProperties.clear();
   }

   @Override
   public void clearRequestProperty(String var1) {
      Assertions.checkNotNull(var1);
      this.requestProperties.remove(var1);
   }

   @Override
   public void close() throws HttpDataSource.HttpDataSourceException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: getfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.inputStream Ljava/io/InputStream;
      // 04: astore 5
      // 06: aload 5
      // 08: ifnull 55
      // 0b: aload 0
      // 0c: getfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.bytesToRead J
      // 0f: lstore 3
      // 10: ldc2_w -1
      // 13: lstore 1
      // 14: lload 3
      // 15: ldc2_w -1
      // 18: lcmp
      // 19: ifne 1f
      // 1c: goto 26
      // 1f: lload 3
      // 20: aload 0
      // 21: getfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.bytesRead J
      // 24: lsub
      // 25: lstore 1
      // 26: aload 0
      // 27: getfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.connection Ljava/net/HttpURLConnection;
      // 2a: lload 1
      // 2b: invokestatic com/google/android/exoplayer2/upstream/DefaultHttpDataSource.maybeTerminateInputStream (Ljava/net/HttpURLConnection;J)V
      // 2e: aload 5
      // 30: invokevirtual java/io/InputStream.close ()V
      // 33: goto 55
      // 36: astore 5
      // 38: new com/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException
      // 3b: astore 6
      // 3d: aload 6
      // 3f: aload 5
      // 41: aload 0
      // 42: getfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.dataSpec Lcom/google/android/exoplayer2/upstream/DataSpec;
      // 45: invokestatic com/google/android/exoplayer2/util/Util.castNonNull (Ljava/lang/Object;)Ljava/lang/Object;
      // 48: checkcast com/google/android/exoplayer2/upstream/DataSpec
      // 4b: sipush 2000
      // 4e: bipush 3
      // 4f: invokespecial com/google/android/exoplayer2/upstream/HttpDataSource$HttpDataSourceException.<init> (Ljava/io/IOException;Lcom/google/android/exoplayer2/upstream/DataSpec;II)V
      // 52: aload 6
      // 54: athrow
      // 55: aload 0
      // 56: aconst_null
      // 57: putfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.inputStream Ljava/io/InputStream;
      // 5a: aload 0
      // 5b: invokespecial com/google/android/exoplayer2/upstream/DefaultHttpDataSource.closeConnectionQuietly ()V
      // 5e: aload 0
      // 5f: getfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.opened Z
      // 62: ifeq 6e
      // 65: aload 0
      // 66: bipush 0
      // 67: putfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.opened Z
      // 6a: aload 0
      // 6b: invokevirtual com/google/android/exoplayer2/upstream/DefaultHttpDataSource.transferEnded ()V
      // 6e: return
      // 6f: astore 5
      // 71: aload 0
      // 72: aconst_null
      // 73: putfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.inputStream Ljava/io/InputStream;
      // 76: aload 0
      // 77: invokespecial com/google/android/exoplayer2/upstream/DefaultHttpDataSource.closeConnectionQuietly ()V
      // 7a: aload 0
      // 7b: getfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.opened Z
      // 7e: ifeq 8a
      // 81: aload 0
      // 82: bipush 0
      // 83: putfield com/google/android/exoplayer2/upstream/DefaultHttpDataSource.opened Z
      // 86: aload 0
      // 87: invokevirtual com/google/android/exoplayer2/upstream/DefaultHttpDataSource.transferEnded ()V
      // 8a: aload 5
      // 8c: athrow
   }

   @Override
   public int getResponseCode() {
      if (this.connection != null) {
         int var2 = this.responseCode;
         if (var2 > 0) {
            return var2;
         }
      }

      return -1;
   }

   @Override
   public Map<String, List<String>> getResponseHeaders() {
      return (Map<String, List<String>>)(this.connection == null
         ? ImmutableMap.of()
         : new DefaultHttpDataSource.NullFilteringHeadersMap(this.connection.getHeaderFields()));
   }

   public Uri getUri() {
      HttpURLConnection var1 = this.connection;
      Uri var2;
      if (var1 == null) {
         var2 = null;
      } else {
         var2 = Uri.parse(var1.getURL().toString());
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public long open(DataSpec var1) throws HttpDataSource.HttpDataSourceException {
      this.dataSpec = var1;
      long var5 = 0L;
      this.bytesRead = 0L;
      this.bytesToRead = 0L;
      this.transferInitializing(var1);

      HttpURLConnection var12;
      String var15;
      try {
         var12 = this.makeConnection(var1);
         this.connection = var12;
         this.responseCode = var12.getResponseCode();
         var15 = var12.getResponseMessage();
      } catch (IOException var16) {
         this.closeConnectionQuietly();
         throw HttpDataSource.HttpDataSourceException.createForIOException(var16, var1, 1);
      }

      int var2 = this.responseCode;
      long var7 = -1L;
      if (var2 >= 200 && var2 <= 299) {
         String var29 = var12.getContentType();
         Predicate var28 = this.contentTypePredicate;
         if (var28 != null && !var28.apply(var29)) {
            this.closeConnectionQuietly();
            throw new HttpDataSource.InvalidContentTypeException(var29, var1);
         } else {
            long var22 = var5;
            if (this.responseCode == 200) {
               var22 = var5;
               if (var1.position != 0L) {
                  var22 = var1.position;
               }
            }

            boolean var11 = isCompressed(var12);
            if (!var11) {
               if (var1.length != -1L) {
                  this.bytesToRead = var1.length;
               } else {
                  long var9 = HttpUtil.getContentLength(var12.getHeaderField("Content-Length"), var12.getHeaderField("Content-Range"));
                  var5 = var7;
                  if (var9 != -1L) {
                     var5 = var9 - var22;
                  }

                  this.bytesToRead = var5;
               }
            } else {
               this.bytesToRead = var1.length;
            }

            label89: {
               IOException var10000;
               label110: {
                  try {
                     this.inputStream = var12.getInputStream();
                  } catch (IOException var19) {
                     var10000 = var19;
                     boolean var31 = false;
                     break label110;
                  }

                  if (!var11) {
                     break label89;
                  }

                  try {
                     GZIPInputStream var27 = new GZIPInputStream(this.inputStream);
                     this.inputStream = var27;
                     break label89;
                  } catch (IOException var18) {
                     var10000 = var18;
                     boolean var32 = false;
                  }
               }

               IOException var26 = var10000;
               this.closeConnectionQuietly();
               throw new HttpDataSource.HttpDataSourceException(var26, var1, 2000, 1);
            }

            this.opened = true;
            this.transferStarted(var1);

            try {
               this.skipFully(var22, var1);
            } catch (IOException var17) {
               this.closeConnectionQuietly();
               if (var17 instanceof HttpDataSource.HttpDataSourceException) {
                  throw (HttpDataSource.HttpDataSourceException)var17;
               }

               throw new HttpDataSource.HttpDataSourceException(var17, var1, 2000, 1);
            }

            return this.bytesToRead;
         }
      } else {
         Map var14 = var12.getHeaderFields();
         if (this.responseCode == 416) {
            long var3 = HttpUtil.getDocumentSize(var12.getHeaderField("Content-Range"));
            if (var1.position == var3) {
               this.opened = true;
               this.transferStarted(var1);
               if (var1.length != -1L) {
                  var5 = var1.length;
               }

               return var5;
            }
         }

         label102: {
            InputStream var24 = var12.getErrorStream();
            if (var24 != null) {
               try {
                  var25 = Util.toByteArray(var24);
                  break label102;
               } catch (IOException var20) {
                  boolean var10001 = false;
               }
            } else {
               try {
                  var25 = Util.EMPTY_BYTE_ARRAY;
                  break label102;
               } catch (IOException var21) {
                  boolean var30 = false;
               }
            }

            var25 = Util.EMPTY_BYTE_ARRAY;
         }

         this.closeConnectionQuietly();
         DataSourceException var13;
         if (this.responseCode == 416) {
            var13 = new DataSourceException(2008);
         } else {
            var13 = null;
         }

         throw new HttpDataSource.InvalidResponseCodeException(this.responseCode, var15, var13, var14, var1, var25);
      }
   }

   HttpURLConnection openConnection(URL var1) throws IOException {
      return (HttpURLConnection)var1.openConnection();
   }

   @Override
   public int read(byte[] var1, int var2, int var3) throws HttpDataSource.HttpDataSourceException {
      try {
         return this.readInternal(var1, var2, var3);
      } catch (IOException var4) {
         throw HttpDataSource.HttpDataSourceException.createForIOException(var4, Util.castNonNull(this.dataSpec), 2);
      }
   }

   @Deprecated
   public void setContentTypePredicate(Predicate<String> var1) {
      this.contentTypePredicate = var1;
   }

   @Override
   public void setRequestProperty(String var1, String var2) {
      Assertions.checkNotNull(var1);
      Assertions.checkNotNull(var2);
      this.requestProperties.set(var1, var2);
   }

   public static final class Factory implements HttpDataSource.Factory {
      private boolean allowCrossProtocolRedirects;
      private int connectTimeoutMs;
      private Predicate<String> contentTypePredicate;
      private final HttpDataSource.RequestProperties defaultRequestProperties = new HttpDataSource.RequestProperties();
      private boolean keepPostFor302Redirects;
      private int readTimeoutMs;
      private TransferListener transferListener;
      private String userAgent;

      public Factory() {
         this.connectTimeoutMs = 8000;
         this.readTimeoutMs = 8000;
      }

      public DefaultHttpDataSource createDataSource() {
         DefaultHttpDataSource var1 = new DefaultHttpDataSource(
            this.userAgent,
            this.connectTimeoutMs,
            this.readTimeoutMs,
            this.allowCrossProtocolRedirects,
            this.defaultRequestProperties,
            this.contentTypePredicate,
            this.keepPostFor302Redirects
         );
         TransferListener var2 = this.transferListener;
         if (var2 != null) {
            var1.addTransferListener(var2);
         }

         return var1;
      }

      public DefaultHttpDataSource.Factory setAllowCrossProtocolRedirects(boolean var1) {
         this.allowCrossProtocolRedirects = var1;
         return this;
      }

      public DefaultHttpDataSource.Factory setConnectTimeoutMs(int var1) {
         this.connectTimeoutMs = var1;
         return this;
      }

      public DefaultHttpDataSource.Factory setContentTypePredicate(Predicate<String> var1) {
         this.contentTypePredicate = var1;
         return this;
      }

      public final DefaultHttpDataSource.Factory setDefaultRequestProperties(Map<String, String> var1) {
         this.defaultRequestProperties.clearAndSet(var1);
         return this;
      }

      public DefaultHttpDataSource.Factory setKeepPostFor302Redirects(boolean var1) {
         this.keepPostFor302Redirects = var1;
         return this;
      }

      public DefaultHttpDataSource.Factory setReadTimeoutMs(int var1) {
         this.readTimeoutMs = var1;
         return this;
      }

      public DefaultHttpDataSource.Factory setTransferListener(TransferListener var1) {
         this.transferListener = var1;
         return this;
      }

      public DefaultHttpDataSource.Factory setUserAgent(String var1) {
         this.userAgent = var1;
         return this;
      }
   }

   private static class NullFilteringHeadersMap extends ForwardingMap<String, List<String>> {
      private final Map<String, List<String>> headers;

      public NullFilteringHeadersMap(Map<String, List<String>> var1) {
         this.headers = var1;
      }

      @Override
      public boolean containsKey(Object var1) {
         boolean var2;
         if (var1 != null && super.containsKey(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      @Override
      public boolean containsValue(Object var1) {
         return super.standardContainsValue(var1);
      }

      @Override
      protected Map<String, List<String>> delegate() {
         return this.headers;
      }

      @Override
      public Set<Entry<String, List<String>>> entrySet() {
         return Sets.filter(super.entrySet(), DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda1.INSTANCE);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2;
         if (var1 != null && super.standardEquals(var1)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      public List<String> get(Object var1) {
         if (var1 == null) {
            var1 = null;
         } else {
            var1 = (List)super.get(var1);
         }

         return var1;
      }

      @Override
      public int hashCode() {
         return super.standardHashCode();
      }

      @Override
      public boolean isEmpty() {
         boolean var3 = super.isEmpty();
         boolean var2 = true;
         boolean var1 = var2;
         if (!var3) {
            if (super.size() == 1 && super.containsKey(null)) {
               var1 = var2;
            } else {
               var1 = false;
            }
         }

         return var1;
      }

      @Override
      public Set<String> keySet() {
         return Sets.filter(super.keySet(), DefaultHttpDataSource$NullFilteringHeadersMap$$ExternalSyntheticLambda0.INSTANCE);
      }

      @Override
      public int size() {
         return super.size() - super.containsKey(null);
      }
   }
}
