package com.liulishuo.filedownloader.connection;

import com.liulishuo.filedownloader.util.FileDownloadHelper;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.URL;
import java.net.URLConnection;
import java.util.List;
import java.util.Map;

public class FileDownloadUrlConnection implements FileDownloadConnection {
   protected URLConnection mConnection;

   public FileDownloadUrlConnection(String var1) throws IOException {
      this(var1, null);
   }

   public FileDownloadUrlConnection(String var1, FileDownloadUrlConnection.Configuration var2) throws IOException {
      this(new URL(var1), var2);
   }

   public FileDownloadUrlConnection(URL var1, FileDownloadUrlConnection.Configuration var2) throws IOException {
      if (var2 != null && var2.proxy != null) {
         this.mConnection = var1.openConnection(var2.proxy);
      } else {
         this.mConnection = var1.openConnection();
      }

      if (var2 != null) {
         if (var2.readTimeout != null) {
            this.mConnection.setReadTimeout(var2.readTimeout);
         }

         if (var2.connectTimeout != null) {
            this.mConnection.setConnectTimeout(var2.connectTimeout);
         }
      }
   }

   @Override
   public void addHeader(String var1, String var2) {
      this.mConnection.addRequestProperty(var1, var2);
   }

   @Override
   public boolean dispatchAddResumeOffset(String var1, long var2) {
      return false;
   }

   @Override
   public void ending() {
      try {
         this.mConnection.getInputStream().close();
      } catch (IOException var2) {
      }
   }

   @Override
   public void execute() throws IOException {
      this.mConnection.connect();
   }

   @Override
   public InputStream getInputStream() throws IOException {
      return this.mConnection.getInputStream();
   }

   @Override
   public Map<String, List<String>> getRequestHeaderFields() {
      return this.mConnection.getRequestProperties();
   }

   @Override
   public int getResponseCode() throws IOException {
      URLConnection var1 = this.mConnection;
      return var1 instanceof HttpURLConnection ? ((HttpURLConnection)var1).getResponseCode() : 0;
   }

   @Override
   public String getResponseHeaderField(String var1) {
      return this.mConnection.getHeaderField(var1);
   }

   @Override
   public Map<String, List<String>> getResponseHeaderFields() {
      return this.mConnection.getHeaderFields();
   }

   @Override
   public boolean setRequestMethod(String var1) throws ProtocolException {
      URLConnection var2 = this.mConnection;
      if (var2 instanceof HttpURLConnection) {
         ((HttpURLConnection)var2).setRequestMethod(var1);
         return true;
      } else {
         return false;
      }
   }

   public static class Configuration {
      private Integer connectTimeout;
      private Proxy proxy;
      private Integer readTimeout;

      public FileDownloadUrlConnection.Configuration connectTimeout(int var1) {
         this.connectTimeout = var1;
         return this;
      }

      public FileDownloadUrlConnection.Configuration proxy(Proxy var1) {
         this.proxy = var1;
         return this;
      }

      public FileDownloadUrlConnection.Configuration readTimeout(int var1) {
         this.readTimeout = var1;
         return this;
      }
   }

   public static class Creator implements FileDownloadHelper.ConnectionCreator {
      private final FileDownloadUrlConnection.Configuration mConfiguration;

      public Creator() {
         this(null);
      }

      public Creator(FileDownloadUrlConnection.Configuration var1) {
         this.mConfiguration = var1;
      }

      @Override
      public FileDownloadConnection create(String var1) throws IOException {
         return new FileDownloadUrlConnection(var1, this.mConfiguration);
      }

      FileDownloadConnection create(URL var1) throws IOException {
         return new FileDownloadUrlConnection(var1, this.mConfiguration);
      }
   }
}
