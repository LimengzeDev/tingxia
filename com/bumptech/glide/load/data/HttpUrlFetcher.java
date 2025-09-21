package com.bumptech.glide.load.data;

import android.text.TextUtils;
import android.util.Log;
import com.bumptech.glide.Priority;
import com.bumptech.glide.load.DataSource;
import com.bumptech.glide.load.HttpException;
import com.bumptech.glide.load.model.GlideUrl;
import com.bumptech.glide.util.ContentLengthInputStream;
import com.bumptech.glide.util.LogTime;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.MalformedURLException;
import java.net.URISyntaxException;
import java.net.URL;
import java.util.Map;
import java.util.Map.Entry;

public class HttpUrlFetcher implements DataFetcher<InputStream> {
   static final HttpUrlFetcher.HttpUrlConnectionFactory DEFAULT_CONNECTION_FACTORY = new HttpUrlFetcher.DefaultHttpUrlConnectionFactory();
   static final int INVALID_STATUS_CODE = -1;
   private static final int MAXIMUM_REDIRECTS = 5;
   static final String REDIRECT_HEADER_FIELD = "Location";
   private static final String TAG = "HttpUrlFetcher";
   private final HttpUrlFetcher.HttpUrlConnectionFactory connectionFactory;
   private final GlideUrl glideUrl;
   private volatile boolean isCancelled;
   private InputStream stream;
   private final int timeout;
   private HttpURLConnection urlConnection;

   public HttpUrlFetcher(GlideUrl var1, int var2) {
      this(var1, var2, DEFAULT_CONNECTION_FACTORY);
   }

   HttpUrlFetcher(GlideUrl var1, int var2, HttpUrlFetcher.HttpUrlConnectionFactory var3) {
      this.glideUrl = var1;
      this.timeout = var2;
      this.connectionFactory = var3;
   }

   private HttpURLConnection buildAndConfigureConnection(URL var1, Map<String, String> var2) throws HttpException {
      try {
         var5 = this.connectionFactory.build(var1);
      } catch (IOException var4) {
         throw new HttpException("URL.openConnection threw", 0, var4);
      }

      for (Entry var3 : var2.entrySet()) {
         var5.addRequestProperty((String)var3.getKey(), (String)var3.getValue());
      }

      var5.setConnectTimeout(this.timeout);
      var5.setReadTimeout(this.timeout);
      var5.setUseCaches(false);
      var5.setDoInput(true);
      var5.setInstanceFollowRedirects(false);
      return var5;
   }

   private static int getHttpStatusCodeOrInvalid(HttpURLConnection var0) {
      try {
         return var0.getResponseCode();
      } catch (IOException var2) {
         if (Log.isLoggable("HttpUrlFetcher", 3)) {
            Log.d("HttpUrlFetcher", "Failed to get a response code", var2);
         }

         return -1;
      }
   }

   private InputStream getStreamForSuccessfulRequest(HttpURLConnection var1) throws HttpException {
      try {
         if (TextUtils.isEmpty(var1.getContentEncoding())) {
            int var2 = var1.getContentLength();
            this.stream = ContentLengthInputStream.obtain(var1.getInputStream(), (long)var2);
         } else {
            if (Log.isLoggable("HttpUrlFetcher", 3)) {
               StringBuilder var3 = new StringBuilder();
               var3.append("Got non empty content encoding: ");
               var3.append(var1.getContentEncoding());
               Log.d("HttpUrlFetcher", var3.toString());
            }

            this.stream = var1.getInputStream();
         }
      } catch (IOException var4) {
         throw new HttpException("Failed to obtain InputStream", getHttpStatusCodeOrInvalid(var1), var4);
      }

      return this.stream;
   }

   private static boolean isHttpOk(int var0) {
      boolean var1;
      if (var0 / 100 == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isHttpRedirect(int var0) {
      boolean var1;
      if (var0 / 100 == 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private InputStream loadDataWithRedirects(URL var1, int var2, URL var3, Map<String, String> var4) throws HttpException {
      if (var2 < 5) {
         if (var3 != null) {
            try {
               if (var1.toURI().equals(var3.toURI())) {
                  HttpException var15 = new HttpException("In re-direct loop", -1);
                  throw var15;
               }
            } catch (URISyntaxException var10) {
            }
         }

         HttpURLConnection var13 = this.buildAndConfigureConnection(var1, var4);
         this.urlConnection = var13;

         try {
            var13.connect();
            this.stream = this.urlConnection.getInputStream();
         } catch (IOException var9) {
            throw new HttpException("Failed to connect or obtain data", getHttpStatusCodeOrInvalid(this.urlConnection), var9);
         }

         if (this.isCancelled) {
            return null;
         } else {
            int var5 = getHttpStatusCodeOrInvalid(this.urlConnection);
            if (isHttpOk(var5)) {
               return this.getStreamForSuccessfulRequest(this.urlConnection);
            } else if (isHttpRedirect(var5)) {
               String var14 = this.urlConnection.getHeaderField("Location");
               if (!TextUtils.isEmpty(var14)) {
                  URL var6;
                  try {
                     var6 = new URL(var1, var14);
                  } catch (MalformedURLException var7) {
                     StringBuilder var12 = new StringBuilder();
                     var12.append("Bad redirect url: ");
                     var12.append(var14);
                     throw new HttpException(var12.toString(), var5, var7);
                  }

                  this.cleanup();
                  return this.loadDataWithRedirects(var6, var2 + 1, var1, var4);
               } else {
                  throw new HttpException("Received empty or null redirect url", var5);
               }
            } else if (var5 == -1) {
               throw new HttpException(var5);
            } else {
               try {
                  HttpException var11 = new HttpException(this.urlConnection.getResponseMessage(), var5);
                  throw var11;
               } catch (IOException var8) {
                  throw new HttpException("Failed to get a response message", var5, var8);
               }
            }
         }
      } else {
         throw new HttpException("Too many (> 5) redirects!", -1);
      }
   }

   @Override
   public void cancel() {
      this.isCancelled = true;
   }

   @Override
   public void cleanup() {
      InputStream var1 = this.stream;
      if (var1 != null) {
         try {
            var1.close();
         } catch (IOException var2) {
         }
      }

      HttpURLConnection var3 = this.urlConnection;
      if (var3 != null) {
         var3.disconnect();
      }

      this.urlConnection = null;
   }

   @Override
   public Class<InputStream> getDataClass() {
      return InputStream.class;
   }

   @Override
   public DataSource getDataSource() {
      return DataSource.REMOTE;
   }

   // $VF: Could not verify finally blocks. A semaphore variable has been added to preserve control flow.
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void loadData(Priority var1, DataFetcher.DataCallback<? super InputStream> var2) {
      long var3 = LogTime.getLogTime();
      boolean var7 = false /* VF: Semaphore variable */;

      label81: {
         label82: {
            try {
               var7 = true;
               var2.onDataReady(this.loadDataWithRedirects(this.glideUrl.toURL(), 0, null, this.glideUrl.getHeaders()));
               var7 = false;
               break label82;
            } catch (IOException var8) {
               if (Log.isLoggable("HttpUrlFetcher", 3)) {
                  Log.d("HttpUrlFetcher", "Failed to load data for url", var8);
               }

               var2.onLoadFailed(var8);
               var7 = false;
            } finally {
               if (var7) {
                  if (Log.isLoggable("HttpUrlFetcher", 2)) {
                     StringBuilder var10 = new StringBuilder();
                     var10.append("Finished http url fetcher fetch in ");
                     var10.append(LogTime.getElapsedMillis(var3));
                     Log.v("HttpUrlFetcher", var10.toString());
                  }
               }
            }

            if (!Log.isLoggable("HttpUrlFetcher", 2)) {
               return;
            }

            var11 = new StringBuilder();
            break label81;
         }

         if (!Log.isLoggable("HttpUrlFetcher", 2)) {
            return;
         }

         var11 = new StringBuilder();
      }

      var11.append("Finished http url fetcher fetch in ");
      var11.append(LogTime.getElapsedMillis(var3));
      Log.v("HttpUrlFetcher", var11.toString());
   }

   private static class DefaultHttpUrlConnectionFactory implements HttpUrlFetcher.HttpUrlConnectionFactory {
      DefaultHttpUrlConnectionFactory() {
      }

      @Override
      public HttpURLConnection build(URL var1) throws IOException {
         return (HttpURLConnection)var1.openConnection();
      }
   }

   interface HttpUrlConnectionFactory {
      HttpURLConnection build(URL var1) throws IOException;
   }
}
