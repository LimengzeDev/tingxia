package okhttp3.internal.connection

import java.io.IOException
import okhttp3.Address
import okhttp3.EventListener
import okhttp3.HttpUrl
import okhttp3.OkHttpClient
import okhttp3.Route
import okhttp3.internal.Util
import okhttp3.internal.connection.RouteSelector.Selection
import okhttp3.internal.http.ExchangeCodec
import okhttp3.internal.http.RealInterceptorChain
import okhttp3.internal.http2.ConnectionShutdownException
import okhttp3.internal.http2.ErrorCode
import okhttp3.internal.http2.StreamResetException

class ExchangeFinder(connectionPool: RealConnectionPool, address: Address, call: RealCall, eventListener: EventListener) {
   internal final val address: Address
   private final val call: RealCall
   private final val connectionPool: RealConnectionPool
   private final var connectionShutdownCount: Int
   private final val eventListener: EventListener
   private final var nextRouteToTry: Route?
   private final var otherFailureCount: Int
   private final var refusedStreamCount: Int
   private final var routeSelection: Selection?
   private final var routeSelector: RouteSelector?

   init {
      this.connectionPool = var1;
      this.address = var2;
      this.call = var3;
      this.eventListener = var4;
   }

   @Throws(java/io/IOException::class)
   private fun findConnection(connectTimeout: Int, readTimeout: Int, writeTimeout: Int, pingIntervalMillis: Int, connectionRetryEnabled: Boolean): RealConnection {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 0
      // 001: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 004: invokevirtual okhttp3/internal/connection/RealCall.isCanceled ()Z
      // 007: ifne 2c0
      // 00a: aload 0
      // 00b: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 00e: invokevirtual okhttp3/internal/connection/RealCall.getConnection ()Lokhttp3/internal/connection/RealConnection;
      // 011: astore 8
      // 013: bipush 1
      // 014: istore 6
      // 016: aload 8
      // 018: ifnull 0a5
      // 01b: aconst_null
      // 01c: checkcast java/net/Socket
      // 01f: astore 7
      // 021: aload 8
      // 023: monitorenter
      // 024: aload 8
      // 026: invokevirtual okhttp3/internal/connection/RealConnection.getNoNewExchanges ()Z
      // 029: ifne 03e
      // 02c: aload 0
      // 02d: aload 8
      // 02f: invokevirtual okhttp3/internal/connection/RealConnection.route ()Lokhttp3/Route;
      // 032: invokevirtual okhttp3/Route.address ()Lokhttp3/Address;
      // 035: invokevirtual okhttp3/Address.url ()Lokhttp3/HttpUrl;
      // 038: invokevirtual okhttp3/internal/connection/ExchangeFinder.sameHostAndPort (Lokhttp3/HttpUrl;)Z
      // 03b: ifne 047
      // 03e: aload 0
      // 03f: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 042: invokevirtual okhttp3/internal/connection/RealCall.releaseConnectionNoEvents$okhttp ()Ljava/net/Socket;
      // 045: astore 7
      // 047: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 04a: astore 9
      // 04c: aload 8
      // 04e: monitorexit
      // 04f: aload 0
      // 050: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 053: invokevirtual okhttp3/internal/connection/RealCall.getConnection ()Lokhttp3/internal/connection/RealConnection;
      // 056: ifnull 07d
      // 059: aload 7
      // 05b: ifnonnull 064
      // 05e: iload 6
      // 060: istore 1
      // 061: goto 066
      // 064: bipush 0
      // 065: istore 1
      // 066: iload 1
      // 067: ifeq 06d
      // 06a: aload 8
      // 06c: areturn
      // 06d: new java/lang/IllegalStateException
      // 070: dup
      // 071: ldc "Check failed."
      // 073: invokevirtual java/lang/Object.toString ()Ljava/lang/String;
      // 076: invokespecial java/lang/IllegalStateException.<init> (Ljava/lang/String;)V
      // 079: checkcast java/lang/Throwable
      // 07c: athrow
      // 07d: aload 7
      // 07f: ifnull 087
      // 082: aload 7
      // 084: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/net/Socket;)V
      // 087: aload 0
      // 088: getfield okhttp3/internal/connection/ExchangeFinder.eventListener Lokhttp3/EventListener;
      // 08b: aload 0
      // 08c: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 08f: checkcast okhttp3/Call
      // 092: aload 8
      // 094: checkcast okhttp3/Connection
      // 097: invokevirtual okhttp3/EventListener.connectionReleased (Lokhttp3/Call;Lokhttp3/Connection;)V
      // 09a: goto 0a5
      // 09d: astore 7
      // 09f: aload 8
      // 0a1: monitorexit
      // 0a2: aload 7
      // 0a4: athrow
      // 0a5: aload 0
      // 0a6: bipush 0
      // 0a7: putfield okhttp3/internal/connection/ExchangeFinder.refusedStreamCount I
      // 0aa: aload 0
      // 0ab: bipush 0
      // 0ac: putfield okhttp3/internal/connection/ExchangeFinder.connectionShutdownCount I
      // 0af: aload 0
      // 0b0: bipush 0
      // 0b1: putfield okhttp3/internal/connection/ExchangeFinder.otherFailureCount I
      // 0b4: aload 0
      // 0b5: getfield okhttp3/internal/connection/ExchangeFinder.connectionPool Lokhttp3/internal/connection/RealConnectionPool;
      // 0b8: aload 0
      // 0b9: getfield okhttp3/internal/connection/ExchangeFinder.address Lokhttp3/Address;
      // 0bc: aload 0
      // 0bd: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 0c0: aconst_null
      // 0c1: bipush 0
      // 0c2: invokevirtual okhttp3/internal/connection/RealConnectionPool.callAcquirePooledConnection (Lokhttp3/Address;Lokhttp3/internal/connection/RealCall;Ljava/util/List;Z)Z
      // 0c5: ifeq 0ec
      // 0c8: aload 0
      // 0c9: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 0cc: invokevirtual okhttp3/internal/connection/RealCall.getConnection ()Lokhttp3/internal/connection/RealConnection;
      // 0cf: astore 7
      // 0d1: aload 7
      // 0d3: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 0d6: aload 0
      // 0d7: getfield okhttp3/internal/connection/ExchangeFinder.eventListener Lokhttp3/EventListener;
      // 0da: aload 0
      // 0db: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 0de: checkcast okhttp3/Call
      // 0e1: aload 7
      // 0e3: checkcast okhttp3/Connection
      // 0e6: invokevirtual okhttp3/EventListener.connectionAcquired (Lokhttp3/Call;Lokhttp3/Connection;)V
      // 0e9: aload 7
      // 0eb: areturn
      // 0ec: aload 0
      // 0ed: getfield okhttp3/internal/connection/ExchangeFinder.nextRouteToTry Lokhttp3/Route;
      // 0f0: astore 7
      // 0f2: aload 7
      // 0f4: ifnull 10d
      // 0f7: aconst_null
      // 0f8: checkcast java/util/List
      // 0fb: astore 8
      // 0fd: aload 7
      // 0ff: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 102: aload 0
      // 103: aconst_null
      // 104: checkcast okhttp3/Route
      // 107: putfield okhttp3/internal/connection/ExchangeFinder.nextRouteToTry Lokhttp3/Route;
      // 10a: goto 1d5
      // 10d: aload 0
      // 10e: getfield okhttp3/internal/connection/ExchangeFinder.routeSelection Lokhttp3/internal/connection/RouteSelector$Selection;
      // 111: astore 7
      // 113: aload 7
      // 115: ifnull 140
      // 118: aload 7
      // 11a: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 11d: aload 7
      // 11f: invokevirtual okhttp3/internal/connection/RouteSelector$Selection.hasNext ()Z
      // 122: ifeq 140
      // 125: aconst_null
      // 126: checkcast java/util/List
      // 129: astore 8
      // 12b: aload 0
      // 12c: getfield okhttp3/internal/connection/ExchangeFinder.routeSelection Lokhttp3/internal/connection/RouteSelector$Selection;
      // 12f: astore 7
      // 131: aload 7
      // 133: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 136: aload 7
      // 138: invokevirtual okhttp3/internal/connection/RouteSelector$Selection.next ()Lokhttp3/Route;
      // 13b: astore 7
      // 13d: goto 1d5
      // 140: aload 0
      // 141: getfield okhttp3/internal/connection/ExchangeFinder.routeSelector Lokhttp3/internal/connection/RouteSelector;
      // 144: astore 8
      // 146: aload 8
      // 148: astore 7
      // 14a: aload 8
      // 14c: ifnonnull 177
      // 14f: new okhttp3/internal/connection/RouteSelector
      // 152: dup
      // 153: aload 0
      // 154: getfield okhttp3/internal/connection/ExchangeFinder.address Lokhttp3/Address;
      // 157: aload 0
      // 158: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 15b: invokevirtual okhttp3/internal/connection/RealCall.getClient ()Lokhttp3/OkHttpClient;
      // 15e: invokevirtual okhttp3/OkHttpClient.getRouteDatabase ()Lokhttp3/internal/connection/RouteDatabase;
      // 161: aload 0
      // 162: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 165: checkcast okhttp3/Call
      // 168: aload 0
      // 169: getfield okhttp3/internal/connection/ExchangeFinder.eventListener Lokhttp3/EventListener;
      // 16c: invokespecial okhttp3/internal/connection/RouteSelector.<init> (Lokhttp3/Address;Lokhttp3/internal/connection/RouteDatabase;Lokhttp3/Call;Lokhttp3/EventListener;)V
      // 16f: astore 7
      // 171: aload 0
      // 172: aload 7
      // 174: putfield okhttp3/internal/connection/ExchangeFinder.routeSelector Lokhttp3/internal/connection/RouteSelector;
      // 177: aload 7
      // 179: invokevirtual okhttp3/internal/connection/RouteSelector.next ()Lokhttp3/internal/connection/RouteSelector$Selection;
      // 17c: astore 7
      // 17e: aload 0
      // 17f: aload 7
      // 181: putfield okhttp3/internal/connection/ExchangeFinder.routeSelection Lokhttp3/internal/connection/RouteSelector$Selection;
      // 184: aload 7
      // 186: invokevirtual okhttp3/internal/connection/RouteSelector$Selection.getRoutes ()Ljava/util/List;
      // 189: astore 8
      // 18b: aload 0
      // 18c: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 18f: invokevirtual okhttp3/internal/connection/RealCall.isCanceled ()Z
      // 192: ifne 2b3
      // 195: aload 0
      // 196: getfield okhttp3/internal/connection/ExchangeFinder.connectionPool Lokhttp3/internal/connection/RealConnectionPool;
      // 199: aload 0
      // 19a: getfield okhttp3/internal/connection/ExchangeFinder.address Lokhttp3/Address;
      // 19d: aload 0
      // 19e: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 1a1: aload 8
      // 1a3: bipush 0
      // 1a4: invokevirtual okhttp3/internal/connection/RealConnectionPool.callAcquirePooledConnection (Lokhttp3/Address;Lokhttp3/internal/connection/RealCall;Ljava/util/List;Z)Z
      // 1a7: ifeq 1ce
      // 1aa: aload 0
      // 1ab: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 1ae: invokevirtual okhttp3/internal/connection/RealCall.getConnection ()Lokhttp3/internal/connection/RealConnection;
      // 1b1: astore 7
      // 1b3: aload 7
      // 1b5: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 1b8: aload 0
      // 1b9: getfield okhttp3/internal/connection/ExchangeFinder.eventListener Lokhttp3/EventListener;
      // 1bc: aload 0
      // 1bd: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 1c0: checkcast okhttp3/Call
      // 1c3: aload 7
      // 1c5: checkcast okhttp3/Connection
      // 1c8: invokevirtual okhttp3/EventListener.connectionAcquired (Lokhttp3/Call;Lokhttp3/Connection;)V
      // 1cb: aload 7
      // 1cd: areturn
      // 1ce: aload 7
      // 1d0: invokevirtual okhttp3/internal/connection/RouteSelector$Selection.next ()Lokhttp3/Route;
      // 1d3: astore 7
      // 1d5: new okhttp3/internal/connection/RealConnection
      // 1d8: dup
      // 1d9: aload 0
      // 1da: getfield okhttp3/internal/connection/ExchangeFinder.connectionPool Lokhttp3/internal/connection/RealConnectionPool;
      // 1dd: aload 7
      // 1df: invokespecial okhttp3/internal/connection/RealConnection.<init> (Lokhttp3/internal/connection/RealConnectionPool;Lokhttp3/Route;)V
      // 1e2: astore 9
      // 1e4: aload 0
      // 1e5: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 1e8: aload 9
      // 1ea: invokevirtual okhttp3/internal/connection/RealCall.setConnectionToCancel (Lokhttp3/internal/connection/RealConnection;)V
      // 1ed: aload 9
      // 1ef: iload 1
      // 1f0: iload 2
      // 1f1: iload 3
      // 1f2: iload 4
      // 1f4: iload 5
      // 1f6: aload 0
      // 1f7: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 1fa: checkcast okhttp3/Call
      // 1fd: aload 0
      // 1fe: getfield okhttp3/internal/connection/ExchangeFinder.eventListener Lokhttp3/EventListener;
      // 201: invokevirtual okhttp3/internal/connection/RealConnection.connect (IIIIZLokhttp3/Call;Lokhttp3/EventListener;)V
      // 204: aload 0
      // 205: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 208: aconst_null
      // 209: checkcast okhttp3/internal/connection/RealConnection
      // 20c: invokevirtual okhttp3/internal/connection/RealCall.setConnectionToCancel (Lokhttp3/internal/connection/RealConnection;)V
      // 20f: aload 0
      // 210: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 213: invokevirtual okhttp3/internal/connection/RealCall.getClient ()Lokhttp3/OkHttpClient;
      // 216: invokevirtual okhttp3/OkHttpClient.getRouteDatabase ()Lokhttp3/internal/connection/RouteDatabase;
      // 219: aload 9
      // 21b: invokevirtual okhttp3/internal/connection/RealConnection.route ()Lokhttp3/Route;
      // 21e: invokevirtual okhttp3/internal/connection/RouteDatabase.connected (Lokhttp3/Route;)V
      // 221: aload 0
      // 222: getfield okhttp3/internal/connection/ExchangeFinder.connectionPool Lokhttp3/internal/connection/RealConnectionPool;
      // 225: aload 0
      // 226: getfield okhttp3/internal/connection/ExchangeFinder.address Lokhttp3/Address;
      // 229: aload 0
      // 22a: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 22d: aload 8
      // 22f: bipush 1
      // 230: invokevirtual okhttp3/internal/connection/RealConnectionPool.callAcquirePooledConnection (Lokhttp3/Address;Lokhttp3/internal/connection/RealCall;Ljava/util/List;Z)Z
      // 233: ifeq 268
      // 236: aload 0
      // 237: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 23a: invokevirtual okhttp3/internal/connection/RealCall.getConnection ()Lokhttp3/internal/connection/RealConnection;
      // 23d: astore 8
      // 23f: aload 8
      // 241: invokestatic kotlin/jvm/internal/Intrinsics.checkNotNull (Ljava/lang/Object;)V
      // 244: aload 0
      // 245: aload 7
      // 247: putfield okhttp3/internal/connection/ExchangeFinder.nextRouteToTry Lokhttp3/Route;
      // 24a: aload 9
      // 24c: invokevirtual okhttp3/internal/connection/RealConnection.socket ()Ljava/net/Socket;
      // 24f: invokestatic okhttp3/internal/Util.closeQuietly (Ljava/net/Socket;)V
      // 252: aload 0
      // 253: getfield okhttp3/internal/connection/ExchangeFinder.eventListener Lokhttp3/EventListener;
      // 256: aload 0
      // 257: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 25a: checkcast okhttp3/Call
      // 25d: aload 8
      // 25f: checkcast okhttp3/Connection
      // 262: invokevirtual okhttp3/EventListener.connectionAcquired (Lokhttp3/Call;Lokhttp3/Connection;)V
      // 265: aload 8
      // 267: areturn
      // 268: aload 9
      // 26a: monitorenter
      // 26b: aload 0
      // 26c: getfield okhttp3/internal/connection/ExchangeFinder.connectionPool Lokhttp3/internal/connection/RealConnectionPool;
      // 26f: aload 9
      // 271: invokevirtual okhttp3/internal/connection/RealConnectionPool.put (Lokhttp3/internal/connection/RealConnection;)V
      // 274: aload 0
      // 275: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 278: aload 9
      // 27a: invokevirtual okhttp3/internal/connection/RealCall.acquireConnectionNoEvents (Lokhttp3/internal/connection/RealConnection;)V
      // 27d: getstatic kotlin/Unit.INSTANCE Lkotlin/Unit;
      // 280: astore 7
      // 282: aload 9
      // 284: monitorexit
      // 285: aload 0
      // 286: getfield okhttp3/internal/connection/ExchangeFinder.eventListener Lokhttp3/EventListener;
      // 289: aload 0
      // 28a: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 28d: checkcast okhttp3/Call
      // 290: aload 9
      // 292: checkcast okhttp3/Connection
      // 295: invokevirtual okhttp3/EventListener.connectionAcquired (Lokhttp3/Call;Lokhttp3/Connection;)V
      // 298: aload 9
      // 29a: areturn
      // 29b: astore 7
      // 29d: aload 9
      // 29f: monitorexit
      // 2a0: aload 7
      // 2a2: athrow
      // 2a3: astore 7
      // 2a5: aload 0
      // 2a6: getfield okhttp3/internal/connection/ExchangeFinder.call Lokhttp3/internal/connection/RealCall;
      // 2a9: aconst_null
      // 2aa: checkcast okhttp3/internal/connection/RealConnection
      // 2ad: invokevirtual okhttp3/internal/connection/RealCall.setConnectionToCancel (Lokhttp3/internal/connection/RealConnection;)V
      // 2b0: aload 7
      // 2b2: athrow
      // 2b3: new java/io/IOException
      // 2b6: dup
      // 2b7: ldc "Canceled"
      // 2b9: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 2bc: checkcast java/lang/Throwable
      // 2bf: athrow
      // 2c0: new java/io/IOException
      // 2c3: dup
      // 2c4: ldc "Canceled"
      // 2c6: invokespecial java/io/IOException.<init> (Ljava/lang/String;)V
      // 2c9: checkcast java/lang/Throwable
      // 2cc: athrow
   }

   @Throws(java/io/IOException::class)
   private fun findHealthyConnection(
      connectTimeout: Int,
      readTimeout: Int,
      writeTimeout: Int,
      pingIntervalMillis: Int,
      connectionRetryEnabled: Boolean,
      doExtensiveHealthChecks: Boolean
   ): RealConnection {
      while (true) {
         var var9: RealConnection = this.findConnection(var1, var2, var3, var4, var5);
         if (var9.isHealthy(var6)) {
            return var9;
         }

         var9.noNewExchanges$okhttp();
         if (this.nextRouteToTry == null) {
            var var7: Boolean;
            if (this.routeSelection != null) {
               var7 = this.routeSelection.hasNext();
            } else {
               var7 = true;
            }

            if (!var7) {
               var7 = true;
               if (this.routeSelector != null) {
                  var7 = this.routeSelector.hasNext();
               }

               if (!var7) {
                  throw (new IOException("exhausted all routes")) as java.lang.Throwable;
               }
            }
         }
      }
   }

   private fun retryRoute(): Route? {
      if (this.refusedStreamCount <= 1 && this.connectionShutdownCount <= 1 && this.otherFailureCount <= 0) {
         var var3: RealConnection = this.call.getConnection();
         if (var3 != null) {
            synchronized (var3){} // $VF: monitorenter 

            var var10000: java.lang.Throwable;
            label49: {
               var var1: Int;
               try {
                  var1 = var3.getRouteFailureCount$okhttp();
               } catch (java.lang.Throwable var7) {
                  var10000 = var7;
                  break label49;
               }

               if (var1 != 0) {
                  // $VF: monitorexit
                  return null;
               }

               var var2: Boolean;
               try {
                  var2 = Util.canReuseConnectionFor(var3.route().address().url(), this.address.url());
               } catch (java.lang.Throwable var6) {
                  var10000 = var6;
                  break label49;
               }

               if (!var2) {
                  // $VF: monitorexit
                  return null;
               }

               var var17: Route;
               try {
                  var17 = var3.route();
               } catch (java.lang.Throwable var5) {
                  var10000 = var5;
                  break label49;
               }

               // $VF: monitorexit
               return var17;
            }

            // $VF: monitorexit
            throw var10000;
         }
      }

      return null;
   }

   public fun find(client: OkHttpClient, chain: RealInterceptorChain): ExchangeCodec {
      try {
         return this.findHealthyConnection(
               var2.getConnectTimeoutMillis$okhttp(),
               var2.getReadTimeoutMillis$okhttp(),
               var2.getWriteTimeoutMillis$okhttp(),
               var1.pingIntervalMillis(),
               var1.retryOnConnectionFailure(),
               var2.getRequest$okhttp().method() == "GET" xor true
            )
            .newCodec$okhttp(var1, var2);
      } catch (RouteException var3) {
         this.trackFailure(var3.getLastConnectException());
         throw var3 as java.lang.Throwable;
      } catch (IOException var4) {
         this.trackFailure(var4);
         throw (new RouteException(var4)) as java.lang.Throwable;
      }
   }

   public fun retryAfterFailure(): Boolean {
      if (this.refusedStreamCount == 0 && this.connectionShutdownCount == 0 && this.otherFailureCount == 0) {
         return false;
      } else if (this.nextRouteToTry != null) {
         return true;
      } else {
         var var1: Route = this.retryRoute();
         if (var1 != null) {
            this.nextRouteToTry = var1;
            return true;
         } else if (this.routeSelection != null && this.routeSelection.hasNext()) {
            return true;
         } else {
            return this.routeSelector == null || this.routeSelector.hasNext();
         }
      }
   }

   public fun sameHostAndPort(url: HttpUrl): Boolean {
      var var3: HttpUrl = this.address.url();
      var var2: Boolean;
      if (var1.port() == var3.port() && var1.host() == var3.host()) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public fun trackFailure(e: IOException) {
      this.nextRouteToTry = null as Route;
      if (var1 is StreamResetException && (var1 as StreamResetException).errorCode === ErrorCode.REFUSED_STREAM) {
         this.refusedStreamCount++;
      } else if (var1 is ConnectionShutdownException) {
         this.connectionShutdownCount++;
      } else {
         this.otherFailureCount++;
      }
   }
}
