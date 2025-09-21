package com.danikula.videocache;

import android.content.Context;
import android.net.Uri;
import com.danikula.videocache.file.DiskUsage;
import com.danikula.videocache.file.FileNameGenerator;
import com.danikula.videocache.file.Md5FileNameGenerator;
import com.danikula.videocache.file.TotalCountLruDiskUsage;
import com.danikula.videocache.file.TotalSizeLruDiskUsage;
import com.danikula.videocache.headers.EmptyHeadersInjector;
import com.danikula.videocache.headers.HeaderInjector;
import com.danikula.videocache.sourcestorage.SourceInfoStorage;
import com.danikula.videocache.sourcestorage.SourceInfoStorageFactory;
import java.io.File;
import java.io.IOException;
import java.net.InetAddress;
import java.net.ServerSocket;
import java.net.Socket;
import java.net.SocketException;
import java.util.Iterator;
import java.util.Locale;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class HttpProxyCacheServer {
   private static final Logger LOG = LoggerFactory.getLogger("HttpProxyCacheServer");
   private static final String PROXY_HOST = "127.0.0.1";
   private final Object clientsLock = new Object();
   private final Map<String, HttpProxyCacheServerClients> clientsMap;
   private final Config config;
   private final Pinger pinger;
   private final int port;
   private final ServerSocket serverSocket;
   private final ExecutorService socketProcessor = Executors.newFixedThreadPool(8);
   private final Thread waitConnectionThread;

   public HttpProxyCacheServer(Context var1) {
      this(new HttpProxyCacheServer.Builder(var1).buildConfig());
   }

   private HttpProxyCacheServer(Config var1) {
      this.clientsMap = new ConcurrentHashMap<>();
      this.config = Preconditions.checkNotNull(var1);

      try {
         InetAddress var8 = InetAddress.getByName("127.0.0.1");
         ServerSocket var3 = new ServerSocket(0, 8, var8);
         this.serverSocket = var3;
         int var2 = var3.getLocalPort();
         this.port = var2;
         IgnoreHostProxySelector.install("127.0.0.1", var2);
         CountDownLatch var9 = new CountDownLatch(1);
         HttpProxyCacheServer.WaitRequestsRunnable var12 = new HttpProxyCacheServer.WaitRequestsRunnable(this, var9);
         Thread var4 = new Thread(var12);
         this.waitConnectionThread = var4;
         var4.start();
         var9.await();
         Pinger var10 = new Pinger("127.0.0.1", var2);
         this.pinger = var10;
         Logger var13 = LOG;
         StringBuilder var11 = new StringBuilder();
         var11.append("Proxy cache server started. Is it alive? ");
         var11.append(this.isAlive());
         var13.info(var11.toString());
         return;
      } catch (IOException var5) {
         var7 = var5;
      } catch (InterruptedException var6) {
         var7 = var6;
      }

      this.socketProcessor.shutdown();
      throw new IllegalStateException("Error starting local proxy server", (Throwable)var7);
   }

   private String appendToProxyUrl(String var1) {
      return String.format(Locale.US, "http://%s:%d/%s", "127.0.0.1", this.port, ProxyCacheUtils.encode(var1));
   }

   private void closeSocket(Socket var1) {
      try {
         if (!var1.isClosed()) {
            var1.close();
         }
      } catch (IOException var2) {
         this.onError(new ProxyCacheException("Error closing socket", var2));
      }
   }

   private void closeSocketInput(Socket var1) {
      try {
         if (!var1.isInputShutdown()) {
            var1.shutdownInput();
         }
      } catch (SocketException var2) {
         LOG.debug("Releasing input stream… Socket is closed by client.");
      } catch (IOException var3) {
         this.onError(new ProxyCacheException("Error closing socket input stream", var3));
      }
   }

   private void closeSocketOutput(Socket var1) {
      try {
         if (!var1.isOutputShutdown()) {
            var1.shutdownOutput();
         }
      } catch (IOException var2) {
         LOG.warn("Failed to close socket on proxy side: {}. It seems client have already closed connection.", var2.getMessage());
      }
   }

   private File getCacheFile(String var1) {
      return new File(this.config.cacheRoot, this.config.fileNameGenerator.generate(var1));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private HttpProxyCacheServerClients getClients(String var1) throws ProxyCacheException {
      Object var4 = this.clientsLock;
      synchronized (var4){} // $VF: monitorenter 

      Throwable var10000;
      label128: {
         HttpProxyCacheServerClients var3;
         try {
            var3 = this.clientsMap.get(var1);
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var10001 = false;
            break label128;
         }

         HttpProxyCacheServerClients var2 = var3;
         if (var3 == null) {
            try {
               var2 = new HttpProxyCacheServerClients(var1, this.config);
               this.clientsMap.put(var1, var2);
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var26 = false;
               break label128;
            }
         }

         label117:
         try {
            // $VF: monitorexit
            return var2;
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var27 = false;
            break label117;
         }
      }

      while (true) {
         Throwable var25 = var10000;

         try {
            // $VF: monitorexit
            throw var25;
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var28 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private int getClientsCount() {
      Object var2 = this.clientsLock;
      synchronized (var2){} // $VF: monitorenter 
      int var1 = 0;

      Throwable var10000;
      label146: {
         Iterator var3;
         try {
            var3 = this.clientsMap.values().iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var3.hasNext()) {
                  var1 += ((HttpProxyCacheServerClients)var3.next()).getClientsCount();
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var25 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return var1;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   private boolean isAlive() {
      return this.pinger.ping(3, 70);
   }

   private void onError(Throwable var1) {
      LOG.error("HttpProxyCacheServer error", var1);
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void processSocket(Socket var1) {
      boolean var9 = false /* VF: Semaphore variable */;

      Logger var20;
      label66: {
         label67: {
            try {
               label53: {
                  try {
                     var9 = true;
                     GetRequest var22 = GetRequest.read(var1.getInputStream());
                     var20 = LOG;
                     StringBuilder var4 = new StringBuilder();
                     var4.append("Request to cache proxy:");
                     var4.append(var22);
                     var20.debug(var4.toString());
                     String var23 = ProxyCacheUtils.decode(var22.uri);
                     if (this.pinger.isPingRequest(var23)) {
                        this.pinger.responseToPing(var1);
                        var9 = false;
                     } else {
                        this.getClients(var23).processRequest(var22, var1);
                        var9 = false;
                     }
                     break label66;
                  } catch (SocketException var10) {
                     var20 = LOG;
                     var20.debug("Closing socket… Socket is closed by client.");
                     var9 = false;
                     break label53;
                  } catch (ProxyCacheException var11) {
                     var2 = var11;
                  } catch (IOException var12) {
                     var2 = var12;
                  }

                  ProxyCacheException var21 = new ProxyCacheException("Error processing request", (Throwable)var2);
                  this.onError(var21);
                  var9 = false;
                  break label67;
               }
            } finally {
               if (var9) {
                  this.releaseSocket(var1);
                  Logger var14 = LOG;
                  StringBuilder var3 = new StringBuilder();
                  var3.append("Opened connections: ");
                  var3.append(this.getClientsCount());
                  var14.debug(var3.toString());
               }
            }

            this.releaseSocket(var1);
            StringBuilder var16 = new StringBuilder();
            var16.append("Opened connections: ");
            var16.append(this.getClientsCount());
            var20.debug(var16.toString());
            return;
         }

         this.releaseSocket(var1);
         var20 = LOG;
         StringBuilder var15 = new StringBuilder();
         var15.append("Opened connections: ");
         var15.append(this.getClientsCount());
         var20.debug(var15.toString());
         return;
      }

      this.releaseSocket(var1);
      StringBuilder var17 = new StringBuilder();
      var17.append("Opened connections: ");
      var17.append(this.getClientsCount());
      var20.debug(var17.toString());
   }

   private void releaseSocket(Socket var1) {
      this.closeSocketInput(var1);
      this.closeSocketOutput(var1);
      this.closeSocket(var1);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void shutdownClients() {
      Object var1 = this.clientsLock;
      synchronized (var1){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         Iterator var2;
         try {
            var2 = this.clientsMap.values().iterator();
         } catch (Throwable var21) {
            var10000 = var21;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var2.hasNext()) {
                  ((HttpProxyCacheServerClients)var2.next()).shutdown();
                  continue;
               }
            } catch (Throwable var22) {
               var10000 = var22;
               boolean var24 = false;
               break;
            }

            try {
               this.clientsMap.clear();
               // $VF: monitorexit
               return;
            } catch (Throwable var20) {
               var10000 = var20;
               boolean var25 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var23 = var10000;

         try {
            // $VF: monitorexit
            throw var23;
         } catch (Throwable var19) {
            var10000 = var19;
            boolean var26 = false;
            continue;
         }
      }
   }

   private void touchFileSafely(File var1) {
      try {
         this.config.diskUsage.touch(var1);
      } catch (IOException var5) {
         Logger var4 = LOG;
         StringBuilder var3 = new StringBuilder();
         var3.append("Error touching file ");
         var3.append(var1);
         var4.error(var3.toString(), var5);
      }
   }

   private void waitForRequest() {
      while (true) {
         try {
            if (!Thread.currentThread().isInterrupted()) {
               Socket var1 = this.serverSocket.accept();
               Logger var3 = LOG;
               StringBuilder var2 = new StringBuilder();
               var2.append("Accept new socket ");
               var2.append(var1);
               var3.debug(var2.toString());
               ExecutorService var5 = this.socketProcessor;
               HttpProxyCacheServer.SocketProcessorRunnable var6 = new HttpProxyCacheServer.SocketProcessorRunnable(this, var1);
               var5.submit(var6);
               continue;
            }
         } catch (IOException var4) {
            this.onError(new ProxyCacheException("Error during waiting connection", var4));
         }

         return;
      }
   }

   public String getProxyUrl(String var1) {
      return this.getProxyUrl(var1, true);
   }

   public String getProxyUrl(String var1, boolean var2) {
      if (var2 && this.isCached(var1)) {
         File var4 = this.getCacheFile(var1);
         this.touchFileSafely(var4);
         return Uri.fromFile(var4).toString();
      } else {
         String var3 = var1;
         if (this.isAlive()) {
            var3 = this.appendToProxyUrl(var1);
         }

         return var3;
      }
   }

   public boolean isCached(String var1) {
      Preconditions.checkNotNull(var1, "Url can't be null!");
      return this.getCacheFile(var1).exists();
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void registerCacheListener(CacheListener var1, String var2) {
      Preconditions.checkAllNotNull(var1, var2);
      Object var3 = this.clientsLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label141: {
         label135: {
            try {
               try {
                  this.getClients(var2).registerCacheListener(var1);
                  break label135;
               } catch (ProxyCacheException var27) {
                  var29 = var27;
               }
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var10001 = false;
               break label141;
            }

            try {
               LOG.warn("Error registering cache listener", var29);
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var31 = false;
               break label141;
            }
         }

         label127:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var32 = false;
            break label127;
         }
      }

      while (true) {
         Throwable var30 = var10000;

         try {
            // $VF: monitorexit
            throw var30;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var33 = false;
            continue;
         }
      }
   }

   public void shutdown() {
      LOG.info("Shutdown proxy server");
      this.shutdownClients();
      this.config.sourceInfoStorage.release();
      this.waitConnectionThread.interrupt();

      try {
         if (!this.serverSocket.isClosed()) {
            this.serverSocket.close();
         }
      } catch (IOException var2) {
         this.onError(new ProxyCacheException("Error shutting down proxy server", var2));
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void unregisterCacheListener(CacheListener var1) {
      Preconditions.checkNotNull(var1);
      Object var2 = this.clientsLock;
      synchronized (var2){} // $VF: monitorenter 

      Throwable var10000;
      label146: {
         Iterator var3;
         try {
            var3 = this.clientsMap.values().iterator();
         } catch (Throwable var22) {
            var10000 = var22;
            boolean var10001 = false;
            break label146;
         }

         while (true) {
            try {
               if (var3.hasNext()) {
                  ((HttpProxyCacheServerClients)var3.next()).unregisterCacheListener(var1);
                  continue;
               }
            } catch (Throwable var23) {
               var10000 = var23;
               boolean var25 = false;
               break;
            }

            try {
               // $VF: monitorexit
               return;
            } catch (Throwable var21) {
               var10000 = var21;
               boolean var26 = false;
               break;
            }
         }
      }

      while (true) {
         Throwable var24 = var10000;

         try {
            // $VF: monitorexit
            throw var24;
         } catch (Throwable var20) {
            var10000 = var20;
            boolean var27 = false;
            continue;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void unregisterCacheListener(CacheListener var1, String var2) {
      Preconditions.checkAllNotNull(var1, var2);
      Object var3 = this.clientsLock;
      synchronized (var3){} // $VF: monitorenter 

      Throwable var10000;
      label141: {
         label135: {
            try {
               try {
                  this.getClients(var2).unregisterCacheListener(var1);
                  break label135;
               } catch (ProxyCacheException var27) {
                  var29 = var27;
               }
            } catch (Throwable var28) {
               var10000 = var28;
               boolean var10001 = false;
               break label141;
            }

            try {
               LOG.warn("Error registering cache listener", var29);
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var31 = false;
               break label141;
            }
         }

         label127:
         try {
            // $VF: monitorexit
            return;
         } catch (Throwable var25) {
            var10000 = var25;
            boolean var32 = false;
            break label127;
         }
      }

      while (true) {
         Throwable var30 = var10000;

         try {
            // $VF: monitorexit
            throw var30;
         } catch (Throwable var24) {
            var10000 = var24;
            boolean var33 = false;
            continue;
         }
      }
   }

   public static final class Builder {
      private static final long DEFAULT_MAX_SIZE = 536870912L;
      private File cacheRoot;
      private DiskUsage diskUsage;
      private FileNameGenerator fileNameGenerator;
      private HeaderInjector headerInjector;
      private SourceInfoStorage sourceInfoStorage;

      public Builder(Context var1) {
         this.sourceInfoStorage = SourceInfoStorageFactory.newSourceInfoStorage(var1);
         this.cacheRoot = StorageUtils.getIndividualCacheDirectory(var1);
         this.diskUsage = new TotalSizeLruDiskUsage(536870912L);
         this.fileNameGenerator = new Md5FileNameGenerator();
         this.headerInjector = new EmptyHeadersInjector();
      }

      private Config buildConfig() {
         return new Config(this.cacheRoot, this.fileNameGenerator, this.diskUsage, this.sourceInfoStorage, this.headerInjector);
      }

      public HttpProxyCacheServer build() {
         return new HttpProxyCacheServer(this.buildConfig());
      }

      public HttpProxyCacheServer.Builder cacheDirectory(File var1) {
         this.cacheRoot = Preconditions.checkNotNull(var1);
         return this;
      }

      public HttpProxyCacheServer.Builder diskUsage(DiskUsage var1) {
         this.diskUsage = Preconditions.checkNotNull(var1);
         return this;
      }

      public HttpProxyCacheServer.Builder fileNameGenerator(FileNameGenerator var1) {
         this.fileNameGenerator = Preconditions.checkNotNull(var1);
         return this;
      }

      public HttpProxyCacheServer.Builder headerInjector(HeaderInjector var1) {
         this.headerInjector = Preconditions.checkNotNull(var1);
         return this;
      }

      public HttpProxyCacheServer.Builder maxCacheFilesCount(int var1) {
         this.diskUsage = new TotalCountLruDiskUsage(var1);
         return this;
      }

      public HttpProxyCacheServer.Builder maxCacheSize(long var1) {
         this.diskUsage = new TotalSizeLruDiskUsage(var1);
         return this;
      }
   }

   private final class SocketProcessorRunnable implements Runnable {
      private final Socket socket;
      final HttpProxyCacheServer this$0;

      public SocketProcessorRunnable(HttpProxyCacheServer var1, Socket var2) {
         this.this$0 = var1;
         this.socket = var2;
      }

      @Override
      public void run() {
         this.this$0.processSocket(this.socket);
      }
   }

   private final class WaitRequestsRunnable implements Runnable {
      private final CountDownLatch startSignal;
      final HttpProxyCacheServer this$0;

      public WaitRequestsRunnable(HttpProxyCacheServer var1, CountDownLatch var2) {
         this.this$0 = var1;
         this.startSignal = var2;
      }

      @Override
      public void run() {
         this.startSignal.countDown();
         this.this$0.waitForRequest();
      }
   }
}
