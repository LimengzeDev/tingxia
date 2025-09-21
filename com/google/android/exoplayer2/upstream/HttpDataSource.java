package com.google.android.exoplayer2.upstream;

import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.base.Predicate;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.net.SocketTimeoutException;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public interface HttpDataSource extends DataSource {
   Predicate<String> REJECT_PAYWALL_TYPES = HttpDataSource$$ExternalSyntheticLambda0.INSTANCE;

   void clearAllRequestProperties();

   void clearRequestProperty(String var1);

   void close() throws HttpDataSource.HttpDataSourceException;

   int getResponseCode();

   Map<String, List<String>> getResponseHeaders();

   long open(DataSpec var1) throws HttpDataSource.HttpDataSourceException;

   int read(byte[] var1, int var2, int var3) throws HttpDataSource.HttpDataSourceException;

   void setRequestProperty(String var1, String var2);

   public abstract static class BaseFactory implements HttpDataSource.Factory {
      private final HttpDataSource.RequestProperties defaultRequestProperties = new HttpDataSource.RequestProperties();

      @Override
      public final HttpDataSource createDataSource() {
         return this.createDataSourceInternal(this.defaultRequestProperties);
      }

      protected abstract HttpDataSource createDataSourceInternal(HttpDataSource.RequestProperties var1);

      @Override
      public final HttpDataSource.Factory setDefaultRequestProperties(Map<String, String> var1) {
         this.defaultRequestProperties.clearAndSet(var1);
         return this;
      }
   }

   public static final class CleartextNotPermittedException extends HttpDataSource.HttpDataSourceException {
      public CleartextNotPermittedException(IOException var1, DataSpec var2) {
         super("Cleartext HTTP traffic not permitted. See https://exoplayer.dev/issues/cleartext-not-permitted", var1, var2, 2007, 1);
      }
   }

   public interface Factory extends DataSource$Factory {
      HttpDataSource createDataSource();

      HttpDataSource.Factory setDefaultRequestProperties(Map<String, String> var1);
   }

   public static class HttpDataSourceException extends DataSourceException {
      public static final int TYPE_CLOSE = 3;
      public static final int TYPE_OPEN = 1;
      public static final int TYPE_READ = 2;
      public final DataSpec dataSpec;
      public final int type;

      @Deprecated
      public HttpDataSourceException(DataSpec var1, int var2) {
         this(var1, 2000, var2);
      }

      public HttpDataSourceException(DataSpec var1, int var2, int var3) {
         super(assignErrorCode(var2, var3));
         this.dataSpec = var1;
         this.type = var3;
      }

      @Deprecated
      public HttpDataSourceException(IOException var1, DataSpec var2, int var3) {
         this(var1, var2, 2000, var3);
      }

      public HttpDataSourceException(IOException var1, DataSpec var2, int var3, int var4) {
         super(var1, assignErrorCode(var3, var4));
         this.dataSpec = var2;
         this.type = var4;
      }

      @Deprecated
      public HttpDataSourceException(String var1, DataSpec var2, int var3) {
         this(var1, var2, 2000, var3);
      }

      public HttpDataSourceException(String var1, DataSpec var2, int var3, int var4) {
         super(var1, assignErrorCode(var3, var4));
         this.dataSpec = var2;
         this.type = var4;
      }

      @Deprecated
      public HttpDataSourceException(String var1, IOException var2, DataSpec var3, int var4) {
         this(var1, var2, var3, 2000, var4);
      }

      public HttpDataSourceException(String var1, IOException var2, DataSpec var3, int var4, int var5) {
         super(var1, var2, assignErrorCode(var4, var5));
         this.dataSpec = var3;
         this.type = var5;
      }

      private static int assignErrorCode(int var0, int var1) {
         int var2 = var0;
         if (var0 == 2000) {
            var2 = var0;
            if (var1 == 1) {
               var2 = 2001;
            }
         }

         return var2;
      }

      public static HttpDataSource.HttpDataSourceException createForIOException(IOException var0, DataSpec var1, int var2) {
         String var4 = var0.getMessage();
         short var3;
         if (var0 instanceof SocketTimeoutException) {
            var3 = 2002;
         } else if (var0 instanceof InterruptedIOException) {
            var3 = 1004;
         } else if (var4 != null && Ascii.toLowerCase(var4).matches("cleartext.*not permitted.*")) {
            var3 = 2007;
         } else {
            var3 = 2001;
         }

         if (var3 == 2007) {
            var0 = new HttpDataSource.CleartextNotPermittedException(var0, var1);
         } else {
            var0 = new HttpDataSource.HttpDataSourceException(var0, var1, var3, var2);
         }

         return var0;
      }

      @Documented
      @Retention(RetentionPolicy.SOURCE)
      @Target({ElementType.TYPE_USE})
      public @interface Type {
      }
   }

   public static final class InvalidContentTypeException extends HttpDataSource.HttpDataSourceException {
      public final String contentType;

      public InvalidContentTypeException(String var1, DataSpec var2) {
         String var3 = String.valueOf(var1);
         if (var3.length() != 0) {
            var3 = "Invalid content type: ".concat(var3);
         } else {
            var3 = new String("Invalid content type: ");
         }

         super(var3, var2, 2003, 1);
         this.contentType = var1;
      }
   }

   public static final class InvalidResponseCodeException extends HttpDataSource.HttpDataSourceException {
      public final Map<String, List<String>> headerFields;
      public final byte[] responseBody;
      public final int responseCode;
      public final String responseMessage;

      public InvalidResponseCodeException(int var1, String var2, IOException var3, Map<String, List<String>> var4, DataSpec var5, byte[] var6) {
         StringBuilder var7 = new StringBuilder(26);
         var7.append("Response code: ");
         var7.append(var1);
         super(var7.toString(), var3, var5, 2004, 1);
         this.responseCode = var1;
         this.responseMessage = var2;
         this.headerFields = var4;
         this.responseBody = var6;
      }

      @Deprecated
      public InvalidResponseCodeException(int var1, String var2, Map<String, List<String>> var3, DataSpec var4) {
         this(var1, var2, null, var3, var4, Util.EMPTY_BYTE_ARRAY);
      }

      @Deprecated
      public InvalidResponseCodeException(int var1, Map<String, List<String>> var2, DataSpec var3) {
         this(var1, null, null, var2, var3, Util.EMPTY_BYTE_ARRAY);
      }
   }

   public static final class RequestProperties {
      private final Map<String, String> requestProperties = new HashMap<>();
      private Map<String, String> requestPropertiesSnapshot;

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void clear() {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.requestPropertiesSnapshot = null;
            this.requestProperties.clear();
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void clearAndSet(Map<String, String> var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.requestPropertiesSnapshot = null;
            this.requestProperties.clear();
            this.requestProperties.putAll(var1);
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public Map<String, String> getSnapshot() {
         synchronized (this){} // $VF: monitorenter 

         Map var4;
         try {
            if (this.requestPropertiesSnapshot == null) {
               HashMap var1 = new HashMap<>(this.requestProperties);
               this.requestPropertiesSnapshot = Collections.unmodifiableMap(var1);
            }

            var4 = this.requestPropertiesSnapshot;
         } finally {
            // $VF: monitorexit
         }

         return var4;
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void remove(String var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.requestPropertiesSnapshot = null;
            this.requestProperties.remove(var1);
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void set(String var1, String var2) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.requestPropertiesSnapshot = null;
            this.requestProperties.put(var1, var2);
         } finally {
            // $VF: monitorexit
         }
      }

      // $VF: Could not create synchronized statement, marking monitor enters and exits
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      public void set(Map<String, String> var1) {
         synchronized (this){} // $VF: monitorenter 

         try {
            this.requestPropertiesSnapshot = null;
            this.requestProperties.putAll(var1);
         } finally {
            // $VF: monitorexit
         }
      }
   }
}
