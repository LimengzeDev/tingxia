package com.danikula.videocache;

import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import com.danikula.videocache.file.FileCache;
import java.io.File;
import java.io.IOException;
import java.net.Socket;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicInteger;

final class HttpProxyCacheServerClients {
   private final AtomicInteger clientsCount = new AtomicInteger(0);
   private final Config config;
   private final List<CacheListener> listeners;
   private volatile HttpProxyCache proxyCache;
   private final CacheListener uiCacheListener;
   private final String url;

   public HttpProxyCacheServerClients(String var1, Config var2) {
      CopyOnWriteArrayList var3 = new CopyOnWriteArrayList();
      this.listeners = var3;
      this.url = Preconditions.checkNotNull(var1);
      this.config = Preconditions.checkNotNull(var2);
      this.uiCacheListener = new HttpProxyCacheServerClients.UiListenerHandler(var1, var3);
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void finishProcessRequest() {
      synchronized (this){} // $VF: monitorenter 

      try {
         if (this.clientsCount.decrementAndGet() <= 0) {
            this.proxyCache.shutdown();
            this.proxyCache = null;
         }
      } finally {
         // $VF: monitorexit
      }
   }

   private HttpProxyCache newHttpProxyCache() throws ProxyCacheException {
      HttpProxyCache var1 = new HttpProxyCache(
         new HttpUrlSource(this.url, this.config.sourceInfoStorage, this.config.headerInjector),
         new FileCache(this.config.generateCacheFile(this.url), this.config.diskUsage)
      );
      var1.registerCacheListener(this.uiCacheListener);
      return var1;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void startProcessRequest() throws ProxyCacheException {
      synchronized (this){} // $VF: monitorenter 

      label96: {
         Throwable var10000;
         label100: {
            HttpProxyCache var1;
            label93: {
               try {
                  if (this.proxyCache == null) {
                     var1 = this.newHttpProxyCache();
                     break label93;
                  }
               } catch (Throwable var13) {
                  var10000 = var13;
                  boolean var10001 = false;
                  break label100;
               }

               try {
                  var1 = this.proxyCache;
               } catch (Throwable var12) {
                  var10000 = var12;
                  boolean var15 = false;
                  break label100;
               }
            }

            label84:
            try {
               this.proxyCache = var1;
               break label96;
            } catch (Throwable var11) {
               var10000 = var11;
               boolean var16 = false;
               break label84;
            }
         }

         Throwable var14 = var10000;
         // $VF: monitorexit
         throw var14;
      }

      // $VF: monitorexit
   }

   public int getClientsCount() {
      return this.clientsCount.get();
   }

   public void processRequest(GetRequest var1, Socket var2) throws ProxyCacheException, IOException {
      this.startProcessRequest();

      try {
         this.clientsCount.incrementAndGet();
         this.proxyCache.processRequest(var1, var2);
      } finally {
         this.finishProcessRequest();
      }
   }

   public void registerCacheListener(CacheListener var1) {
      this.listeners.add(var1);
   }

   public void shutdown() {
      this.listeners.clear();
      if (this.proxyCache != null) {
         this.proxyCache.registerCacheListener(null);
         this.proxyCache.shutdown();
         this.proxyCache = null;
      }

      this.clientsCount.set(0);
   }

   public void unregisterCacheListener(CacheListener var1) {
      this.listeners.remove(var1);
   }

   private static final class UiListenerHandler extends Handler implements CacheListener {
      private final List<CacheListener> listeners;
      private final String url;

      public UiListenerHandler(String var1, List<CacheListener> var2) {
         super(Looper.getMainLooper());
         this.url = var1;
         this.listeners = var2;
      }

      public void handleMessage(Message var1) {
         Iterator var2 = this.listeners.iterator();

         while (var2.hasNext()) {
            ((CacheListener)var2.next()).onCacheAvailable((File)var1.obj, this.url, var1.arg1);
         }
      }

      @Override
      public void onCacheAvailable(File var1, String var2, int var3) {
         Message var4 = this.obtainMessage();
         var4.arg1 = var3;
         var4.obj = var1;
         this.sendMessage(var4);
      }
   }
}
