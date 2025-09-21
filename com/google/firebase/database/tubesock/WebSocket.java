package com.google.firebase.database.tubesock;

import android.net.SSLCertificateSocketFactory;
import android.net.SSLSessionCache;
import com.google.firebase.database.connection.ConnectionContext;
import com.google.firebase.database.logging.LogWrapper;
import com.google.firebase.database.logging.Logger;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.net.URI;
import java.net.UnknownHostException;
import java.nio.charset.Charset;
import java.util.Map;
import java.util.concurrent.Executors;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;
import javax.net.ssl.HttpsURLConnection;
import javax.net.ssl.SSLSocket;

public class WebSocket {
   static final byte OPCODE_BINARY = 2;
   static final byte OPCODE_CLOSE = 8;
   static final byte OPCODE_NONE = 0;
   static final byte OPCODE_PING = 9;
   static final byte OPCODE_PONG = 10;
   static final byte OPCODE_TEXT = 1;
   private static final int SSL_HANDSHAKE_TIMEOUT_MS = 60000;
   private static final String THREAD_BASE_NAME = "TubeSock";
   private static final Charset UTF8 = Charset.forName("UTF-8");
   private static final AtomicInteger clientCount = new AtomicInteger(0);
   private static ThreadInitializer intializer = new ThreadInitializer() {
      @Override
      public void setName(Thread var1, String var2) {
         var1.setName(var2);
      }
   };
   private static ThreadFactory threadFactory = Executors.defaultThreadFactory();
   private final int clientId;
   private WebSocketEventHandler eventHandler;
   private final WebSocketHandshake handshake;
   private final Thread innerThread;
   private final LogWrapper logger;
   private final WebSocketReceiver receiver;
   private volatile Socket socket;
   private final String sslCacheDirectory;
   private volatile WebSocket.State state = WebSocket.State.NONE;
   private final URI url;
   private final WebSocketWriter writer;

   public WebSocket(ConnectionContext var1, URI var2) {
      this(var1, var2, null);
   }

   public WebSocket(ConnectionContext var1, URI var2, String var3) {
      this(var1, var2, var3, null);
   }

   public WebSocket(ConnectionContext var1, URI var2, String var3, Map<String, String> var4) {
      this.socket = null;
      this.eventHandler = null;
      int var5 = clientCount.incrementAndGet();
      this.clientId = var5;
      this.innerThread = getThreadFactory().newThread(new Runnable(this) {
         final WebSocket this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void run() {
            this.this$0.runReader();
         }
      });
      this.url = var2;
      this.sslCacheDirectory = var1.getSslCacheDirectory();
      Logger var7 = var1.getLogger();
      StringBuilder var6 = new StringBuilder();
      var6.append("sk_");
      var6.append(var5);
      this.logger = new LogWrapper(var7, "WebSocket", var6.toString());
      this.handshake = new WebSocketHandshake(var2, var3, var4);
      this.receiver = new WebSocketReceiver(this);
      this.writer = new WebSocketWriter(this, "TubeSock", var5);
   }

   private void closeSocket() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 00: aload 0
      // 01: monitorenter
      // 02: aload 0
      // 03: getfield com/google/firebase/database/tubesock/WebSocket.state Lcom/google/firebase/database/tubesock/WebSocket$State;
      // 06: astore 1
      // 07: getstatic com/google/firebase/database/tubesock/WebSocket$State.DISCONNECTED Lcom/google/firebase/database/tubesock/WebSocket$State;
      // 0a: astore 2
      // 0b: aload 1
      // 0c: aload 2
      // 0d: if_acmpne 13
      // 10: aload 0
      // 11: monitorexit
      // 12: return
      // 13: aload 0
      // 14: getfield com/google/firebase/database/tubesock/WebSocket.receiver Lcom/google/firebase/database/tubesock/WebSocketReceiver;
      // 17: invokevirtual com/google/firebase/database/tubesock/WebSocketReceiver.stopit ()V
      // 1a: aload 0
      // 1b: getfield com/google/firebase/database/tubesock/WebSocket.writer Lcom/google/firebase/database/tubesock/WebSocketWriter;
      // 1e: invokevirtual com/google/firebase/database/tubesock/WebSocketWriter.stopIt ()V
      // 21: aload 0
      // 22: getfield com/google/firebase/database/tubesock/WebSocket.socket Ljava/net/Socket;
      // 25: astore 1
      // 26: aload 1
      // 27: ifnull 4c
      // 2a: aload 0
      // 2b: getfield com/google/firebase/database/tubesock/WebSocket.socket Ljava/net/Socket;
      // 2e: invokevirtual java/net/Socket.close ()V
      // 31: goto 4c
      // 34: astore 1
      // 35: aload 0
      // 36: getfield com/google/firebase/database/tubesock/WebSocket.eventHandler Lcom/google/firebase/database/tubesock/WebSocketEventHandler;
      // 39: astore 2
      // 3a: new com/google/firebase/database/tubesock/WebSocketException
      // 3d: astore 3
      // 3e: aload 3
      // 3f: ldc "Failed to close"
      // 41: aload 1
      // 42: invokespecial com/google/firebase/database/tubesock/WebSocketException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 45: aload 2
      // 46: aload 3
      // 47: invokeinterface com/google/firebase/database/tubesock/WebSocketEventHandler.onError (Lcom/google/firebase/database/tubesock/WebSocketException;)V 2
      // 4c: aload 0
      // 4d: getstatic com/google/firebase/database/tubesock/WebSocket$State.DISCONNECTED Lcom/google/firebase/database/tubesock/WebSocket$State;
      // 50: putfield com/google/firebase/database/tubesock/WebSocket.state Lcom/google/firebase/database/tubesock/WebSocket$State;
      // 53: aload 0
      // 54: getfield com/google/firebase/database/tubesock/WebSocket.eventHandler Lcom/google/firebase/database/tubesock/WebSocketEventHandler;
      // 57: invokeinterface com/google/firebase/database/tubesock/WebSocketEventHandler.onClose ()V 1
      // 5c: aload 0
      // 5d: monitorexit
      // 5e: return
      // 5f: astore 1
      // 60: aload 0
      // 61: monitorexit
      // 62: aload 1
      // 63: athrow
   }

   private Socket createSocket() {
      String var3 = this.url.getScheme();
      String var5 = this.url.getHost();
      int var1 = this.url.getPort();
      Object var15;
      if (var3 != null && var3.equals("ws")) {
         int var12 = var1;
         if (var1 == -1) {
            var12 = 80;
         }

         try {
            var15 = new Socket(var5, var12);
         } catch (UnknownHostException var7) {
            StringBuilder var17 = new StringBuilder();
            var17.append("unknown host: ");
            var17.append(var5);
            throw new WebSocketException(var17.toString(), var7);
         } catch (IOException var8) {
            StringBuilder var21 = new StringBuilder();
            var21.append("error while creating socket to ");
            var21.append(this.url);
            throw new WebSocketException(var21.toString(), var8);
         }
      } else {
         if (var3 == null || !var3.equals("wss")) {
            StringBuilder var20 = new StringBuilder();
            var20.append("unsupported protocol: ");
            var20.append(var3);
            throw new WebSocketException(var20.toString());
         }

         int var2 = var1;
         if (var1 == -1) {
            var2 = 443;
         }

         StringBuilder var4 = null;
         SSLSessionCache var13 = var4;

         try {
            if (this.sslCacheDirectory != null) {
               File var6 = new File(this.sslCacheDirectory);
               var13 = new SSLSessionCache(var6);
            }
         } catch (IOException var11) {
            this.logger.debug("Failed to initialize SSL session cache", var11);
            var13 = var4;
         }

         try {
            var15 = (SSLSocket)SSLCertificateSocketFactory.getDefault(60000, var13).createSocket(var5, var2);
            if (!HttpsURLConnection.getDefaultHostnameVerifier().verify(var5, var15.getSession())) {
               StringBuilder var16 = new StringBuilder();
               var16.append("Error while verifying secure socket to ");
               var16.append(this.url);
               var4 = new WebSocketException(var16.toString());
               throw var4;
            }
         } catch (UnknownHostException var9) {
            StringBuilder var14 = new StringBuilder();
            var14.append("unknown host: ");
            var14.append(var5);
            throw new WebSocketException(var14.toString(), var9);
         } catch (IOException var10) {
            var4 = new StringBuilder();
            var4.append("error while creating secure socket to ");
            var4.append(this.url);
            throw new WebSocketException(var4.toString(), var10);
         }
      }

      return (Socket)var15;
   }

   static ThreadInitializer getIntializer() {
      return intializer;
   }

   static ThreadFactory getThreadFactory() {
      return threadFactory;
   }

   private void runReader() {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      // java.lang.RuntimeException: parsing failure!
      //   at org.jetbrains.java.decompiler.modules.decompiler.decompose.DomHelper.parseGraph(DomHelper.java:211)
      //   at org.jetbrains.java.decompiler.main.rels.MethodProcessor.codeToJava(MethodProcessor.java:166)
      //
      // Bytecode:
      // 000: aload 0
      // 001: invokespecial com/google/firebase/database/tubesock/WebSocket.createSocket ()Ljava/net/Socket;
      // 004: astore 4
      // 006: aload 0
      // 007: monitorenter
      // 008: aload 0
      // 009: aload 4
      // 00b: putfield com/google/firebase/database/tubesock/WebSocket.socket Ljava/net/Socket;
      // 00e: aload 0
      // 00f: getfield com/google/firebase/database/tubesock/WebSocket.state Lcom/google/firebase/database/tubesock/WebSocket$State;
      // 012: astore 6
      // 014: getstatic com/google/firebase/database/tubesock/WebSocket$State.DISCONNECTED Lcom/google/firebase/database/tubesock/WebSocket$State;
      // 017: astore 5
      // 019: aload 6
      // 01b: aload 5
      // 01d: if_acmpne 044
      // 020: aload 0
      // 021: getfield com/google/firebase/database/tubesock/WebSocket.socket Ljava/net/Socket;
      // 024: invokevirtual java/net/Socket.close ()V
      // 027: aload 0
      // 028: aconst_null
      // 029: putfield com/google/firebase/database/tubesock/WebSocket.socket Ljava/net/Socket;
      // 02c: aload 0
      // 02d: monitorexit
      // 02e: aload 0
      // 02f: invokevirtual com/google/firebase/database/tubesock/WebSocket.close ()V
      // 032: return
      // 033: astore 4
      // 035: new java/lang/RuntimeException
      // 038: astore 5
      // 03a: aload 5
      // 03c: aload 4
      // 03e: invokespecial java/lang/RuntimeException.<init> (Ljava/lang/Throwable;)V
      // 041: aload 5
      // 043: athrow
      // 044: aload 0
      // 045: monitorexit
      // 046: new java/io/DataInputStream
      // 049: astore 5
      // 04b: aload 5
      // 04d: aload 4
      // 04f: invokevirtual java/net/Socket.getInputStream ()Ljava/io/InputStream;
      // 052: invokespecial java/io/DataInputStream.<init> (Ljava/io/InputStream;)V
      // 055: aload 4
      // 057: invokevirtual java/net/Socket.getOutputStream ()Ljava/io/OutputStream;
      // 05a: astore 6
      // 05c: aload 6
      // 05e: aload 0
      // 05f: getfield com/google/firebase/database/tubesock/WebSocket.handshake Lcom/google/firebase/database/tubesock/WebSocketHandshake;
      // 062: invokevirtual com/google/firebase/database/tubesock/WebSocketHandshake.getHandshake ()[B
      // 065: invokevirtual java/io/OutputStream.write ([B)V
      // 068: sipush 1000
      // 06b: newarray 8
      // 06d: astore 4
      // 06f: new java/util/ArrayList
      // 072: astore 7
      // 074: aload 7
      // 076: invokespecial java/util/ArrayList.<init> ()V
      // 079: bipush 0
      // 07a: istore 1
      // 07b: bipush 0
      // 07c: istore 2
      // 07d: iload 1
      // 07e: ifne 138
      // 081: aload 5
      // 083: invokevirtual java/io/DataInputStream.read ()I
      // 086: istore 3
      // 087: iload 3
      // 088: bipush -1
      // 089: if_icmpeq 128
      // 08c: aload 4
      // 08e: iload 2
      // 08f: iload 3
      // 090: i2b
      // 091: bastore
      // 092: iinc 2 1
      // 095: aload 4
      // 097: iload 2
      // 098: bipush 1
      // 099: isub
      // 09a: baload
      // 09b: bipush 10
      // 09d: if_icmpne 0e2
      // 0a0: aload 4
      // 0a2: iload 2
      // 0a3: bipush 2
      // 0a4: isub
      // 0a5: baload
      // 0a6: bipush 13
      // 0a8: if_icmpne 0e2
      // 0ab: new java/lang/String
      // 0ae: astore 8
      // 0b0: aload 8
      // 0b2: aload 4
      // 0b4: getstatic com/google/firebase/database/tubesock/WebSocket.UTF8 Ljava/nio/charset/Charset;
      // 0b7: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 0ba: aload 8
      // 0bc: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 0bf: ldc_w ""
      // 0c2: invokevirtual java/lang/String.equals (Ljava/lang/Object;)Z
      // 0c5: ifeq 0cd
      // 0c8: bipush 1
      // 0c9: istore 1
      // 0ca: goto 0d8
      // 0cd: aload 7
      // 0cf: aload 8
      // 0d1: invokevirtual java/lang/String.trim ()Ljava/lang/String;
      // 0d4: invokevirtual java/util/ArrayList.add (Ljava/lang/Object;)Z
      // 0d7: pop
      // 0d8: sipush 1000
      // 0db: newarray 8
      // 0dd: astore 4
      // 0df: goto 07b
      // 0e2: iload 2
      // 0e3: sipush 1000
      // 0e6: if_icmpeq 0ec
      // 0e9: goto 07d
      // 0ec: new java/lang/String
      // 0ef: astore 5
      // 0f1: aload 5
      // 0f3: aload 4
      // 0f5: getstatic com/google/firebase/database/tubesock/WebSocket.UTF8 Ljava/nio/charset/Charset;
      // 0f8: invokespecial java/lang/String.<init> ([BLjava/nio/charset/Charset;)V
      // 0fb: new com/google/firebase/database/tubesock/WebSocketException
      // 0fe: astore 6
      // 100: new java/lang/StringBuilder
      // 103: astore 4
      // 105: aload 4
      // 107: invokespecial java/lang/StringBuilder.<init> ()V
      // 10a: aload 4
      // 10c: ldc_w "Unexpected long line in handshake: "
      // 10f: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 112: pop
      // 113: aload 4
      // 115: aload 5
      // 117: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 11a: pop
      // 11b: aload 6
      // 11d: aload 4
      // 11f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 122: invokespecial com/google/firebase/database/tubesock/WebSocketException.<init> (Ljava/lang/String;)V
      // 125: aload 6
      // 127: athrow
      // 128: new com/google/firebase/database/tubesock/WebSocketException
      // 12b: astore 4
      // 12d: aload 4
      // 12f: ldc_w "Connection closed before handshake was complete"
      // 132: invokespecial com/google/firebase/database/tubesock/WebSocketException.<init> (Ljava/lang/String;)V
      // 135: aload 4
      // 137: athrow
      // 138: aload 0
      // 139: getfield com/google/firebase/database/tubesock/WebSocket.handshake Lcom/google/firebase/database/tubesock/WebSocketHandshake;
      // 13c: aload 7
      // 13e: bipush 0
      // 13f: invokevirtual java/util/ArrayList.get (I)Ljava/lang/Object;
      // 142: checkcast java/lang/String
      // 145: invokevirtual com/google/firebase/database/tubesock/WebSocketHandshake.verifyServerStatusLine (Ljava/lang/String;)V
      // 148: aload 7
      // 14a: bipush 0
      // 14b: invokevirtual java/util/ArrayList.remove (I)Ljava/lang/Object;
      // 14e: pop
      // 14f: new java/util/HashMap
      // 152: astore 4
      // 154: aload 4
      // 156: invokespecial java/util/HashMap.<init> ()V
      // 159: aload 7
      // 15b: invokevirtual java/util/ArrayList.iterator ()Ljava/util/Iterator;
      // 15e: astore 7
      // 160: aload 7
      // 162: invokeinterface java/util/Iterator.hasNext ()Z 1
      // 167: ifeq 19a
      // 16a: aload 7
      // 16c: invokeinterface java/util/Iterator.next ()Ljava/lang/Object; 1
      // 171: checkcast java/lang/String
      // 174: ldc_w ": "
      // 177: bipush 2
      // 178: invokevirtual java/lang/String.split (Ljava/lang/String;I)[Ljava/lang/String;
      // 17b: astore 8
      // 17d: aload 4
      // 17f: aload 8
      // 181: bipush 0
      // 182: aaload
      // 183: getstatic java/util/Locale.US Ljava/util/Locale;
      // 186: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 189: aload 8
      // 18b: bipush 1
      // 18c: aaload
      // 18d: getstatic java/util/Locale.US Ljava/util/Locale;
      // 190: invokevirtual java/lang/String.toLowerCase (Ljava/util/Locale;)Ljava/lang/String;
      // 193: invokevirtual java/util/HashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 196: pop
      // 197: goto 160
      // 19a: aload 0
      // 19b: getfield com/google/firebase/database/tubesock/WebSocket.handshake Lcom/google/firebase/database/tubesock/WebSocketHandshake;
      // 19e: aload 4
      // 1a0: invokevirtual com/google/firebase/database/tubesock/WebSocketHandshake.verifyServerHandshakeHeaders (Ljava/util/HashMap;)V
      // 1a3: aload 0
      // 1a4: getfield com/google/firebase/database/tubesock/WebSocket.writer Lcom/google/firebase/database/tubesock/WebSocketWriter;
      // 1a7: aload 6
      // 1a9: invokevirtual com/google/firebase/database/tubesock/WebSocketWriter.setOutput (Ljava/io/OutputStream;)V
      // 1ac: aload 0
      // 1ad: getfield com/google/firebase/database/tubesock/WebSocket.receiver Lcom/google/firebase/database/tubesock/WebSocketReceiver;
      // 1b0: aload 5
      // 1b2: invokevirtual com/google/firebase/database/tubesock/WebSocketReceiver.setInput (Ljava/io/DataInputStream;)V
      // 1b5: aload 0
      // 1b6: getstatic com/google/firebase/database/tubesock/WebSocket$State.CONNECTED Lcom/google/firebase/database/tubesock/WebSocket$State;
      // 1b9: putfield com/google/firebase/database/tubesock/WebSocket.state Lcom/google/firebase/database/tubesock/WebSocket$State;
      // 1bc: aload 0
      // 1bd: getfield com/google/firebase/database/tubesock/WebSocket.writer Lcom/google/firebase/database/tubesock/WebSocketWriter;
      // 1c0: invokevirtual com/google/firebase/database/tubesock/WebSocketWriter.getInnerThread ()Ljava/lang/Thread;
      // 1c3: invokevirtual java/lang/Thread.start ()V
      // 1c6: aload 0
      // 1c7: getfield com/google/firebase/database/tubesock/WebSocket.eventHandler Lcom/google/firebase/database/tubesock/WebSocketEventHandler;
      // 1ca: invokeinterface com/google/firebase/database/tubesock/WebSocketEventHandler.onOpen ()V 1
      // 1cf: aload 0
      // 1d0: getfield com/google/firebase/database/tubesock/WebSocket.receiver Lcom/google/firebase/database/tubesock/WebSocketReceiver;
      // 1d3: invokevirtual com/google/firebase/database/tubesock/WebSocketReceiver.run ()V
      // 1d6: goto 230
      // 1d9: astore 4
      // 1db: aload 0
      // 1dc: monitorexit
      // 1dd: aload 4
      // 1df: athrow
      // 1e0: astore 7
      // 1e2: aload 0
      // 1e3: getfield com/google/firebase/database/tubesock/WebSocket.eventHandler Lcom/google/firebase/database/tubesock/WebSocketEventHandler;
      // 1e6: astore 4
      // 1e8: new com/google/firebase/database/tubesock/WebSocketException
      // 1eb: astore 5
      // 1ed: new java/lang/StringBuilder
      // 1f0: astore 6
      // 1f2: aload 6
      // 1f4: invokespecial java/lang/StringBuilder.<init> ()V
      // 1f7: aload 6
      // 1f9: ldc_w "error while connecting: "
      // 1fc: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 1ff: pop
      // 200: aload 6
      // 202: aload 7
      // 204: invokevirtual java/lang/Throwable.getMessage ()Ljava/lang/String;
      // 207: invokevirtual java/lang/StringBuilder.append (Ljava/lang/String;)Ljava/lang/StringBuilder;
      // 20a: pop
      // 20b: aload 5
      // 20d: aload 6
      // 20f: invokevirtual java/lang/StringBuilder.toString ()Ljava/lang/String;
      // 212: aload 7
      // 214: invokespecial com/google/firebase/database/tubesock/WebSocketException.<init> (Ljava/lang/String;Ljava/lang/Throwable;)V
      // 217: aload 4
      // 219: aload 5
      // 21b: invokeinterface com/google/firebase/database/tubesock/WebSocketEventHandler.onError (Lcom/google/firebase/database/tubesock/WebSocketException;)V 2
      // 220: goto 230
      // 223: astore 4
      // 225: aload 0
      // 226: getfield com/google/firebase/database/tubesock/WebSocket.eventHandler Lcom/google/firebase/database/tubesock/WebSocketEventHandler;
      // 229: aload 4
      // 22b: invokeinterface com/google/firebase/database/tubesock/WebSocketEventHandler.onError (Lcom/google/firebase/database/tubesock/WebSocketException;)V 2
      // 230: aload 0
      // 231: invokevirtual com/google/firebase/database/tubesock/WebSocket.close ()V
      // 234: return
      // 235: astore 4
      // 237: aload 0
      // 238: invokevirtual com/google/firebase/database/tubesock/WebSocket.close ()V
      // 23b: aload 4
      // 23d: athrow
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void send(byte var1, byte[] var2) {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.state != WebSocket.State.CONNECTED) {
            WebSocketEventHandler var9 = this.eventHandler;
            WebSocketException var3 = new WebSocketException("error while sending data: not connected");
            var9.onError(var3);
         } else {
            try {
               this.writer.send(var1, true, var2);
            } catch (IOException var7) {
               WebSocketEventHandler var10 = this.eventHandler;
               WebSocketException var4 = new WebSocketException("Failed to send frame", var7);
               var10.onError(var4);
               this.close();
            }
         }
      } finally {
         // $VF: monitorexit
      }
   }

   private void sendCloseHandshake() {
      try {
         this.state = WebSocket.State.DISCONNECTING;
         this.writer.stopIt();
         this.writer.send((byte)8, true, new byte[0]);
      } catch (IOException var2) {
         this.eventHandler.onError(new WebSocketException("Failed to send close frame", var2));
      }
   }

   public static void setThreadFactory(ThreadFactory var0, ThreadInitializer var1) {
      threadFactory = var0;
      intializer = var1;
   }

   public void blockClose() throws InterruptedException {
      if (this.writer.getInnerThread().getState() != Thread.State.NEW) {
         this.writer.getInnerThread().join();
      }

      this.getInnerThread().join();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void close() {
      synchronized (this){} // $VF: monitorenter 

      Throwable var10000;
      label162: {
         int var1;
         try {
            var1 = <unrepresentable>.$SwitchMap$com$google$firebase$database$tubesock$WebSocket$State[this.state.ordinal()];
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label162;
         }

         if (var1 != 1) {
            label155:
            if (var1 != 2) {
               if (var1 != 3) {
                  if (var1 != 4) {
                     if (var1 != 5) {
                        // $VF: monitorexit
                        return;
                     }

                     // $VF: monitorexit
                     return;
                  }

                  // $VF: monitorexit
                  return;
               }

               try {
                  this.sendCloseHandshake();
               } catch (Throwable var19) {
                  var10000 = var19;
                  boolean var23 = false;
                  break label155;
               }

               // $VF: monitorexit
               return;
            } else {
               label154: {
                  try {
                     this.closeSocket();
                  } catch (Throwable var20) {
                     var10000 = var20;
                     boolean var24 = false;
                     break label154;
                  }

                  // $VF: monitorexit
                  return;
               }
            }
         } else {
            label158: {
               try {
                  this.state = WebSocket.State.DISCONNECTED;
               } catch (Throwable var21) {
                  var10000 = var21;
                  boolean var25 = false;
                  break label158;
               }

               // $VF: monitorexit
               return;
            }
         }
      }

      Throwable var2 = var10000;
      // $VF: monitorexit
      throw var2;
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void connect() {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.state == WebSocket.State.NONE) {
            ThreadInitializer var7 = getIntializer();
            Thread var3 = this.getInnerThread();
            StringBuilder var6 = new StringBuilder();
            var6.append("TubeSockReader-");
            var6.append(this.clientId);
            var7.setName(var3, var6.toString());
            this.state = WebSocket.State.CONNECTING;
            this.getInnerThread().start();
            return;
         }

         WebSocketEventHandler var1 = this.eventHandler;
         WebSocketException var2 = new WebSocketException("connect() already called");
         var1.onError(var2);
         this.close();
      } finally {
         // $VF: monitorexit
      }
   }

   WebSocketEventHandler getEventHandler() {
      return this.eventHandler;
   }

   Thread getInnerThread() {
      return this.innerThread;
   }

   void handleReceiverError(WebSocketException var1) {
      this.eventHandler.onError(var1);
      if (this.state == WebSocket.State.CONNECTED) {
         this.close();
      }

      this.closeSocket();
   }

   void onCloseOpReceived() {
      this.closeSocket();
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   void pong(byte[] var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.send((byte)10, var1);
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void send(String var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.send((byte)1, var1.getBytes(UTF8));
      } finally {
         // $VF: monitorexit
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void send(byte[] var1) {
      synchronized (this){} // $VF: monitorenter 

      try {
         this.send((byte)2, var1);
      } finally {
         // $VF: monitorexit
      }
   }

   public void setEventHandler(WebSocketEventHandler var1) {
      this.eventHandler = var1;
   }

   private static enum State {
      CONNECTED,
      CONNECTING,
      DISCONNECTED,
      DISCONNECTING,
      NONE;
      private static final WebSocket.State[] $VALUES;

      // $VF: Failed to inline enum fields
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      static {
         WebSocket.State var0 = new WebSocket.State();
         NONE = var0;
         WebSocket.State var2 = new WebSocket.State();
         CONNECTING = var2;
         WebSocket.State var3 = new WebSocket.State();
         CONNECTED = var3;
         WebSocket.State var4 = new WebSocket.State();
         DISCONNECTING = var4;
         WebSocket.State var1 = new WebSocket.State();
         DISCONNECTED = var1;
         $VALUES = new WebSocket.State[]{var0, var2, var3, var4, var1};
      }
   }
}
