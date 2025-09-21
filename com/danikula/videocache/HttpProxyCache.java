package com.danikula.videocache;

import android.text.TextUtils;
import com.danikula.videocache.file.FileCache;
import java.io.BufferedOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Locale;

class HttpProxyCache extends ProxyCache {
   private static final float NO_CACHE_BARRIER = 0.2F;
   private final FileCache cache;
   private CacheListener listener;
   private final HttpUrlSource source;

   public HttpProxyCache(HttpUrlSource var1, FileCache var2) {
      super(var1, var2);
      this.cache = var2;
      this.source = var1;
   }

   private String format(String var1, Object... var2) {
      return String.format(Locale.US, var1, var2);
   }

   private boolean isUseCache(GetRequest var1) throws ProxyCacheException {
      long var5 = this.source.length();
      boolean var4 = true;
      boolean var2;
      if (var5 > 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      long var7 = this.cache.available();
      boolean var3 = var4;
      if (var2) {
         var3 = var4;
         if (var1.partial) {
            if ((float)var1.rangeOffset <= (float)var7 + (float)var5 * 0.2F) {
               var3 = var4;
            } else {
               var3 = false;
            }
         }
      }

      return var3;
   }

   private String newResponseHeaders(GetRequest var1) throws IOException, ProxyCacheException {
      String var12 = this.source.getMime();
      boolean var8 = TextUtils.isEmpty(var12);
      long var4;
      if (this.cache.isCompleted()) {
         var4 = this.cache.available();
      } else {
         var4 = this.source.length();
      }

      boolean var2;
      if (var4 >= 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      long var6;
      if (var1.partial) {
         var6 = var4 - var1.rangeOffset;
      } else {
         var6 = var4;
      }

      boolean var3;
      if (var2 && var1.partial) {
         var3 = true;
      } else {
         var3 = false;
      }

      StringBuilder var11 = new StringBuilder();
      String var9;
      if (var1.partial) {
         var9 = "HTTP/1.1 206 PARTIAL CONTENT\n";
      } else {
         var9 = "HTTP/1.1 200 OK\n";
      }

      var11.append(var9);
      var11.append("Accept-Ranges: bytes\n");
      String var10 = "";
      if (var2) {
         var9 = this.format("Content-Length: %d\n", var6);
      } else {
         var9 = "";
      }

      var11.append(var9);
      String var13;
      if (var3) {
         var13 = this.format("Content-Range: bytes %d-%d/%d\n", var1.rangeOffset, var4 - 1L, var4);
      } else {
         var13 = "";
      }

      var11.append(var13);
      String var14 = var10;
      if (var8 ^ true) {
         var14 = this.format("Content-Type: %s\n", var12);
      }

      var11.append(var14);
      var11.append("\n");
      return var11.toString();
   }

   private void responseWithCache(OutputStream var1, long var2) throws ProxyCacheException, IOException {
      byte[] var5 = new byte[8192];

      while (true) {
         int var4 = this.read(var5, var2, 8192);
         if (var4 == -1) {
            var1.flush();
            return;
         }

         var1.write(var5, 0, var4);
         var2 += (long)var4;
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private void responseWithoutCache(OutputStream var1, long var2) throws ProxyCacheException, IOException {
      HttpUrlSource var5 = new HttpUrlSource(this.source);
      var2 = (long)((int)var2);

      label119: {
         Throwable var10000;
         label118: {
            byte[] var6;
            try {
               var5.open(var2);
               var6 = new byte[8192];
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var10001 = false;
               break label118;
            }

            while (true) {
               int var4;
               try {
                  var4 = var5.read(var6);
               } catch (Throwable var24) {
                  var10000 = var24;
                  boolean var29 = false;
                  break;
               }

               if (var4 == -1) {
                  try {
                     var1.flush();
                     break label119;
                  } catch (Throwable var23) {
                     var10000 = var23;
                     boolean var31 = false;
                     break;
                  }
               }

               try {
                  var1.write(var6, 0, var4);
               } catch (Throwable var25) {
                  var10000 = var25;
                  boolean var30 = false;
                  break;
               }
            }
         }

         Throwable var27 = var10000;
         var5.close();
         throw var27;
      }

      var5.close();
   }

   @Override
   protected void onCachePercentsAvailableChanged(int var1) {
      CacheListener var2 = this.listener;
      if (var2 != null) {
         var2.onCacheAvailable(this.cache.file, this.source.getUrl(), var1);
      }
   }

   public void processRequest(GetRequest var1, Socket var2) throws IOException, ProxyCacheException {
      BufferedOutputStream var5 = new BufferedOutputStream(var2.getOutputStream());
      var5.write(this.newResponseHeaders(var1).getBytes("UTF-8"));
      long var3 = var1.rangeOffset;
      if (this.isUseCache(var1)) {
         this.responseWithCache(var5, var3);
      } else {
         this.responseWithoutCache(var5, var3);
      }
   }

   public void registerCacheListener(CacheListener var1) {
      this.listener = var1;
   }
}
