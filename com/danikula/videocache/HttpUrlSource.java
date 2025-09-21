package com.danikula.videocache;

import android.text.TextUtils;
import com.danikula.videocache.headers.EmptyHeadersInjector;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import com.danikula.videocache.sourcestorage.SourceInfoStorageFactory;
import java.io.BufferedInputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InterruptedIOException;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.Map.Entry;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpUrlSource implements Source {
   private static final Logger LOG = LoggerFactory.getLogger("HttpUrlSource");
   private static final int MAX_REDIRECTS = 5;
   private HttpURLConnection connection;
   private final HeaderInjector headerInjector;
   private InputStream inputStream;
   private SourceInfo sourceInfo;
   private final SourceInfoStorage sourceInfoStorage;

   public HttpUrlSource(HttpUrlSource var1) {
      this.sourceInfo = var1.sourceInfo;
      this.sourceInfoStorage = var1.sourceInfoStorage;
      this.headerInjector = var1.headerInjector;
   }

   public HttpUrlSource(String var1) {
      this(var1, SourceInfoStorageFactory.newEmptySourceInfoStorage());
   }

   public HttpUrlSource(String var1, SourceInfoStorage var2) {
      this(var1, var2, new EmptyHeadersInjector());
   }

   public HttpUrlSource(String var1, SourceInfoStorage var2, HeaderInjector var3) {
      this.sourceInfoStorage = Preconditions.checkNotNull(var2);
      this.headerInjector = Preconditions.checkNotNull(var3);
      SourceInfo var5 = var2.get(var1);
      SourceInfo var4;
      if (var5 != null) {
         var4 = var5;
      } else {
         var4 = new SourceInfo(var1, -2147483648L, ProxyCacheUtils.getSupposablyMime(var1));
      }

      this.sourceInfo = var4;
   }

   private void fetchContentInfo() throws ProxyCacheException {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: getstatic com/danikula/videocache/HttpUrlSource.LOG Lorg/slf4j/Logger;
      // 003: astore 9
      // 005: new java/lang/StringBuilder
      // 008: dup
      // 009: invokespecial java/lang/StringBuilder.<init> ()V
      // 00c: astore 3
      // 00d: aload 3
      // 00e: ldc "Read content info from "
      // 010: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 013: pop
      // 014: aload 3
      // 015: aload 0
      // 016: getfield com/danikula/videocache/HttpUrlSource.sourceInfo Lcom/danikula/videocache/SourceInfo;
      // 019: getfield com/danikula/videocache/SourceInfo.url Ljava/lang/String;
      // 01c: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 01f: pop
      // 020: aload 9
      // 022: aload 3
      // 023: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 026: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;)V 2
      // 02b: aconst_null
      // 02c: astore 7
      // 02e: aconst_null
      // 02f: astore 6
      // 031: aconst_null
      // 032: astore 3
      // 033: aconst_null
      // 034: astore 8
      // 036: aload 0
      // 037: lconst_0
      // 038: sipush 10000
      // 03b: invokespecial com/danikula/videocache/HttpUrlSource.openConnection (JI)Ljava/net/HttpURLConnection;
      // 03e: astore 4
      // 040: aload 4
      // 042: astore 5
      // 044: aload 8
      // 046: astore 3
      // 047: aload 7
      // 049: astore 6
      // 04b: aload 0
      // 04c: aload 4
      // 04e: invokespecial com/danikula/videocache/HttpUrlSource.getContentLength (Ljava/net/HttpURLConnection;)J
      // 051: lstore 1
      // 052: aload 4
      // 054: astore 5
      // 056: aload 8
      // 058: astore 3
      // 059: aload 7
      // 05b: astore 6
      // 05d: aload 4
      // 05f: invokevirtual java/net/HttpURLConnection.getContentType ()Ljava/lang/String;
      // 062: astore 10
      // 064: aload 4
      // 066: astore 5
      // 068: aload 8
      // 06a: astore 3
      // 06b: aload 7
      // 06d: astore 6
      // 06f: aload 4
      // 071: invokevirtual java/net/HttpURLConnection.getInputStream ()Ljava/io/InputStream;
      // 074: astore 7
      // 076: aload 4
      // 078: astore 5
      // 07a: aload 7
      // 07c: astore 3
      // 07d: aload 7
      // 07f: astore 6
      // 081: new com/danikula/videocache/SourceInfo
      // 084: astore 8
      // 086: aload 4
      // 088: astore 5
      // 08a: aload 7
      // 08c: astore 3
      // 08d: aload 7
      // 08f: astore 6
      // 091: aload 8
      // 093: aload 0
      // 094: getfield com/danikula/videocache/HttpUrlSource.sourceInfo Lcom/danikula/videocache/SourceInfo;
      // 097: getfield com/danikula/videocache/SourceInfo.url Ljava/lang/String;
      // 09a: lload 1
      // 09b: aload 10
      // 09d: invokespecial com/danikula/videocache/SourceInfo.<init> (Ljava/lang/String;JLjava/lang/String;)V
      // 0a0: aload 4
      // 0a2: astore 5
      // 0a4: aload 7
      // 0a6: astore 3
      // 0a7: aload 7
      // 0a9: astore 6
      // 0ab: aload 0
      // 0ac: aload 8
      // 0ae: putfield com/danikula/videocache/HttpUrlSource.sourceInfo Lcom/danikula/videocache/SourceInfo;
      // 0b1: aload 4
      // 0b3: astore 5
      // 0b5: aload 7
      // 0b7: astore 3
      // 0b8: aload 7
      // 0ba: astore 6
      // 0bc: aload 0
      // 0bd: getfield com/danikula/videocache/HttpUrlSource.sourceInfoStorage Lcom/danikula/videocache/sourcestorage/SourceInfoStorage;
      // 0c0: aload 8
      // 0c2: getfield com/danikula/videocache/SourceInfo.url Ljava/lang/String;
      // 0c5: aload 0
      // 0c6: getfield com/danikula/videocache/HttpUrlSource.sourceInfo Lcom/danikula/videocache/SourceInfo;
      // 0c9: invokeinterface com/danikula/videocache/sourcestorage/SourceInfoStorage.put (Ljava/lang/String;Lcom/danikula/videocache/SourceInfo;)V 3
      // 0ce: aload 4
      // 0d0: astore 5
      // 0d2: aload 7
      // 0d4: astore 3
      // 0d5: aload 7
      // 0d7: astore 6
      // 0d9: new java/lang/StringBuilder
      // 0dc: astore 8
      // 0de: aload 4
      // 0e0: astore 5
      // 0e2: aload 7
      // 0e4: astore 3
      // 0e5: aload 7
      // 0e7: astore 6
      // 0e9: aload 8
      // 0eb: invokespecial java/lang/StringBuilder.<init> ()V
      // 0ee: aload 4
      // 0f0: astore 5
      // 0f2: aload 7
      // 0f4: astore 3
      // 0f5: aload 7
      // 0f7: astore 6
      // 0f9: aload 8
      // 0fb: ldc "Source info fetched: "
      // 0fd: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 100: pop
      // 101: aload 4
      // 103: astore 5
      // 105: aload 7
      // 107: astore 3
      // 108: aload 7
      // 10a: astore 6
      // 10c: aload 8
      // 10e: aload 0
      // 10f: getfield com/danikula/videocache/HttpUrlSource.sourceInfo Lcom/danikula/videocache/SourceInfo;
      // 112: invokevirtual java/lang/StringBuilder.append (Ljava/lang/Object;)Ljava/lang/StringBuilder;
      // 115: pop
      // 116: aload 4
      // 118: astore 5
      // 11a: aload 7
      // 11c: astore 3
      // 11d: aload 7
      // 11f: astore 6
      // 121: aload 9
      // 123: aload 8
      // 125: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 128: invokeinterface org/slf4j/Logger.debug (Ljava/lang/String;)V 2
      // 12d: aload 7
      // 12f: invokestatic com/danikula/videocache/ProxyCacheUtils.close (Ljava/io/Closeable;)V
      // 132: aload 4
      // 134: ifnull 1bc
      // 137: goto 1b7
      // 13a: astore 4
      // 13c: goto 1bd
      // 13f: astore 7
      // 141: goto 151
      // 144: astore 4
      // 146: aconst_null
      // 147: astore 5
      // 149: goto 1bd
      // 14c: astore 7
      // 14e: aconst_null
      // 14f: astore 4
      // 151: aload 4
      // 153: astore 5
      // 155: aload 6
      // 157: astore 3
      // 158: getstatic com/danikula/videocache/HttpUrlSource.LOG Lorg/slf4j/Logger;
      // 15b: astore 8
      // 15d: aload 4
      // 15f: astore 5
      // 161: aload 6
      // 163: astore 3
      // 164: new java/lang/StringBuilder
      // 167: astore 9
      // 169: aload 4
      // 16b: astore 5
      // 16d: aload 6
      // 16f: astore 3
      // 170: aload 9
      // 172: invokespecial java/lang/StringBuilder.<init> ()V
      // 175: aload 4
      // 177: astore 5
      // 179: aload 6
      // 17b: astore 3
      // 17c: aload 9
      // 17e: ldc "Error fetching info from "
      // 180: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 183: pop
      // 184: aload 4
      // 186: astore 5
      // 188: aload 6
      // 18a: astore 3
      // 18b: aload 9
      // 18d: aload 0
      // 18e: getfield com/danikula/videocache/HttpUrlSource.sourceInfo Lcom/danikula/videocache/SourceInfo;
      // 191: getfield com/danikula/videocache/SourceInfo.url Ljava/lang/String;
      // 194: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 197: pop
      // 198: aload 4
      // 19a: astore 5
      // 19c: aload 6
      // 19e: astore 3
      // 19f: aload 8
      // 1a1: aload 9
      // 1a3: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 1a6: aload 7
      // 1a8: invokeinterface org/slf4j/Logger.error (Ljava/lang/String;Ljava/lang/Throwable;)V 3
      // 1ad: aload 6
      // 1af: invokestatic com/danikula/videocache/ProxyCacheUtils.close (Ljava/io/Closeable;)V
      // 1b2: aload 4
      // 1b4: ifnull 1bc
      // 1b7: aload 4
      // 1b9: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 1bc: return
      // 1bd: aload 3
      // 1be: invokestatic com/danikula/videocache/ProxyCacheUtils.close (Ljava/io/Closeable;)V
      // 1c1: aload 5
      // 1c3: ifnull 1cb
      // 1c6: aload 5
      // 1c8: invokevirtual java/net/HttpURLConnection.disconnect ()V
      // 1cb: aload 4
      // 1cd: athrow
   }

   private long getContentLength(HttpURLConnection var1) {
      String var4 = var1.getHeaderField("Content-Length");
      long var2;
      if (var4 == null) {
         var2 = -1L;
      } else {
         var2 = Long.parseLong(var4);
      }

      return var2;
   }

   private void injectCustomHeaders(HttpURLConnection var1, String var2) {
      for (Entry var4 : this.headerInjector.addHeaders(var2).entrySet()) {
         var1.setRequestProperty((String)var4.getKey(), (String)var4.getValue());
      }
   }

   private HttpURLConnection openConnection(long var1, int var3) throws IOException, ProxyCacheException {
      String var7 = this.sourceInfo.url;
      int var4 = 0;

      int var12;
      HttpURLConnection var15;
      do {
         Logger var10 = LOG;
         StringBuilder var9 = new StringBuilder();
         var9.append("Open connection ");
         long var17;
         var12 = (var17 = var1 - 0L) == 0L ? 0 : (var17 < 0L ? -1 : 1);
         String var14;
         if (var12 > 0) {
            StringBuilder var8 = new StringBuilder();
            var8.append(" with offset ");
            var8.append(var1);
            var14 = var8.toString();
         } else {
            var14 = "";
         }

         var9.append(var14);
         var9.append(" to ");
         var9.append(var7);
         var10.debug(var9.toString());
         var15 = (HttpURLConnection)new URL(var7).openConnection();
         this.injectCustomHeaders(var15, var7);
         if (var12 > 0) {
            var9 = new StringBuilder();
            var9.append("bytes=");
            var9.append(var1);
            var9.append("-");
            var15.setRequestProperty("Range", var9.toString());
         }

         if (var3 > 0) {
            var15.setConnectTimeout(var3);
            var15.setReadTimeout(var3);
         }

         var12 = var15.getResponseCode();
         if (var12 != 301 && var12 != 302 && var12 != 303) {
            var12 = 0;
         } else {
            var12 = 1;
         }

         int var6 = var4;
         if (var12) {
            var7 = var15.getHeaderField("Location");
            var6 = var4 + 1;
            var15.disconnect();
         }

         if (var6 > 5) {
            StringBuilder var13 = new StringBuilder();
            var13.append("Too many redirects: ");
            var13.append(var6);
            throw new ProxyCacheException(var13.toString());
         }

         var4 = var6;
      } while (var12);

      return var15;
   }

   private long readSourceAvailableBytes(HttpURLConnection var1, long var2, int var4) throws IOException {
      long var5 = this.getContentLength(var1);
      if (var4 == 200) {
         var2 = var5;
      } else if (var4 == 206) {
         var2 = var5 + var2;
      } else {
         var2 = this.sourceInfo.length;
      }

      return var2;
   }

   @Override
   public void close() throws ProxyCacheException {
      HttpURLConnection var1 = this.connection;
      if (var1 != null) {
         try {
            var1.disconnect();
            return;
         } catch (NullPointerException var2) {
            var5 = var2;
         } catch (IllegalArgumentException var3) {
            var5 = var3;
         } catch (ArrayIndexOutOfBoundsException var4) {
            LOG.error(
               "Error closing connection correctly. Should happen only on Android L. If anybody know how to fix it, please visit https://github.com/danikula/AndroidVideoCache/issues/88. Until good solution is not know, just ignore this issue :(",
               var4
            );
            return;
         }

         throw new RuntimeException(
            "Wait... but why? WTF!? Really shouldn't happen any more after fixing https://github.com/danikula/AndroidVideoCache/issues/43. If you read it on your device log, please, notify me danikula@gmail.com or create issue here https://github.com/danikula/AndroidVideoCache/issues.",
            (Throwable)var5
         );
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public String getMime() throws ProxyCacheException {
      synchronized (this){} // $VF: monitorenter 

      String var1;
      try {
         if (TextUtils.isEmpty(this.sourceInfo.mime)) {
            this.fetchContentInfo();
         }

         var1 = this.sourceInfo.mime;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   public String getUrl() {
      return this.sourceInfo.url;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public long length() throws ProxyCacheException {
      synchronized (this){} // $VF: monitorenter 

      long var1;
      try {
         if (this.sourceInfo.length == -2147483648L) {
            this.fetchContentInfo();
         }

         var1 = this.sourceInfo.length;
      } finally {
         // $VF: monitorexit
      }

      return var1;
   }

   @Override
   public void open(long var1) throws ProxyCacheException {
      try {
         HttpURLConnection var5 = this.openConnection(var1, -1);
         this.connection = var5;
         String var8 = var5.getContentType();
         BufferedInputStream var9 = new BufferedInputStream(this.connection.getInputStream(), 8192);
         this.inputStream = var9;
         HttpURLConnection var10 = this.connection;
         long var3 = this.readSourceAvailableBytes(var10, var1, var10.getResponseCode());
         SourceInfo var11 = new SourceInfo(this.sourceInfo.url, var3, var8);
         this.sourceInfo = var11;
         this.sourceInfoStorage.put(var11.url, this.sourceInfo);
      } catch (IOException var7) {
         StringBuilder var6 = new StringBuilder();
         var6.append("Error opening connection for ");
         var6.append(this.sourceInfo.url);
         var6.append(" with offset ");
         var6.append(var1);
         throw new ProxyCacheException(var6.toString(), var7);
      }
   }

   @Override
   public int read(byte[] var1) throws ProxyCacheException {
      InputStream var3 = this.inputStream;
      if (var3 != null) {
         try {
            return var3.read(var1, 0, var1.length);
         } catch (InterruptedIOException var4) {
            StringBuilder var8 = new StringBuilder();
            var8.append("Reading source ");
            var8.append(this.sourceInfo.url);
            var8.append(" is interrupted");
            throw new InterruptedProxyCacheException(var8.toString(), var4);
         } catch (IOException var5) {
            StringBuilder var7 = new StringBuilder();
            var7.append("Error reading data from ");
            var7.append(this.sourceInfo.url);
            throw new ProxyCacheException(var7.toString(), var5);
         }
      } else {
         StringBuilder var6 = new StringBuilder();
         var6.append("Error reading data from ");
         var6.append(this.sourceInfo.url);
         var6.append(": connection is absent!");
         throw new ProxyCacheException(var6.toString());
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("HttpUrlSource{sourceInfo='");
      var1.append(this.sourceInfo);
      var1.append("}");
      return var1.toString();
   }
}
