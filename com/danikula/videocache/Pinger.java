package com.danikula.videocache;

import java.io.IOException;
import java.io.OutputStream;
import java.net.Proxy;
import java.net.ProxySelector;
import java.net.Socket;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.concurrent.Callable;
import java.util.concurrent.ExecutionException;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.TimeoutException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

class Pinger {
   private static final Logger LOG = LoggerFactory.getLogger("Pinger");
   private static final String PING_REQUEST = "ping";
   private static final String PING_RESPONSE = "ping ok";
   private final String host;
   private final ExecutorService pingExecutor = Executors.newSingleThreadExecutor();
   private final int port;

   Pinger(String var1, int var2) {
      this.host = Preconditions.checkNotNull(var1);
      this.port = var2;
   }

   private List<Proxy> getDefaultProxies() {
      try {
         ProxySelector var1 = ProxySelector.getDefault();
         URI var2 = new URI(this.getPingUrl());
         return var1.select(var2);
      } catch (URISyntaxException var3) {
         throw new IllegalStateException(var3);
      }
   }

   private String getPingUrl() {
      return String.format(Locale.US, "http://%s:%d/%s", this.host, this.port, "ping");
   }

   private boolean pingServer() throws ProxyCacheException {
      HttpUrlSource var2 = new HttpUrlSource(this.getPingUrl());

      try {
         byte[] var4 = "ping ok".getBytes();
         var2.open(0L);
         byte[] var3 = new byte[var4.length];
         var2.read(var3);
         boolean var1 = Arrays.equals(var4, var3);
         Logger var6 = LOG;
         StringBuilder var5 = new StringBuilder();
         var5.append("Ping response: `");
         String var11 = new String(var3);
         var5.append(var11);
         var5.append("`, pinged? ");
         var5.append(var1);
         var6.info(var5.toString());
         return var1;
      } catch (ProxyCacheException var9) {
         LOG.error("Error reading ping response", var9);
      } finally {
         var2.close();
      }

      return false;
   }

   boolean isPingRequest(String var1) {
      return "ping".equals(var1);
   }

   boolean ping(int var1, int var2) {
      boolean var4;
      if (var1 >= 1) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4);
      if (var2 > 0) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4);

      int var3;
      for (var3 = 0; var3 < var1; var2 *= 2) {
         label36: {
            label35: {
               Logger var5;
               try {
                  ExecutorService var15 = this.pingExecutor;
                  var5 = new Pinger.PingCallable(this);
                  var4 = var15.<Boolean>submit((Callable<Boolean>)var5).get((long)var2, TimeUnit.MILLISECONDS);
                  break label35;
               } catch (TimeoutException var7) {
                  var5 = LOG;
                  StringBuilder var6 = new StringBuilder();
                  var6.append("Error pinging server (attempt: ");
                  var6.append(var3);
                  var6.append(", timeout: ");
                  var6.append(var2);
                  var6.append("). ");
                  var5.warn(var6.toString());
                  break label36;
               } catch (InterruptedException var8) {
                  var5 = var8;
               } catch (ExecutionException var9) {
                  var5 = var9;
               }

               LOG.error("Error pinging server due to unexpected error", var5);
               break label36;
            }

            if (var4) {
               return true;
            }
         }

         var3++;
      }

      String var14 = String.format(
         Locale.US,
         "Error pinging server (attempts: %d, max timeout: %d). If you see this message, please, report at https://github.com/danikula/AndroidVideoCache/issues/134. Default proxies are: %s",
         var3,
         var2 / 2,
         this.getDefaultProxies()
      );
      LOG.error(var14, new ProxyCacheException(var14));
      return false;
   }

   void responseToPing(Socket var1) throws IOException {
      OutputStream var2 = var1.getOutputStream();
      var2.write("HTTP/1.1 200 OK\n\n".getBytes());
      var2.write("ping ok".getBytes());
   }

   private class PingCallable implements Callable<Boolean> {
      final Pinger this$0;

      private PingCallable(Pinger var1) {
         this.this$0 = var1;
      }

      public Boolean call() throws Exception {
         return this.this$0.pingServer();
      }
   }
}
