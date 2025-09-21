package com.google.android.exoplayer2.upstream;

import android.net.Uri;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.util.Assertions;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public final class DataSpec {
   public static final int FLAG_ALLOW_CACHE_FRAGMENTATION = 4;
   public static final int FLAG_ALLOW_GZIP = 1;
   public static final int FLAG_DONT_CACHE_IF_LENGTH_UNKNOWN = 2;
   public static final int FLAG_MIGHT_NOT_USE_FULL_NETWORK_SPEED = 8;
   public static final int HTTP_METHOD_GET = 1;
   public static final int HTTP_METHOD_HEAD = 3;
   public static final int HTTP_METHOD_POST = 2;
   @Deprecated
   public final long absoluteStreamPosition;
   public final Object customData;
   public final int flags;
   public final byte[] httpBody;
   public final int httpMethod;
   public final Map<String, String> httpRequestHeaders;
   public final String key;
   public final long length;
   public final long position;
   public final Uri uri;
   public final long uriPositionOffset;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.datasource");
   }

   public DataSpec(Uri var1) {
      this(var1, 0L, -1L);
   }

   @Deprecated
   public DataSpec(Uri var1, int var2) {
      this(var1, 0L, -1L, null, var2);
   }

   @Deprecated
   public DataSpec(Uri var1, int var2, byte[] var3, long var4, long var6, long var8, String var10, int var11) {
      this(var1, var2, var3, var4, var6, var8, var10, var11, Collections.emptyMap());
   }

   @Deprecated
   public DataSpec(Uri var1, int var2, byte[] var3, long var4, long var6, long var8, String var10, int var11, Map<String, String> var12) {
      this(var1, var4 - var6, var2, var3, var12, var6, var8, var10, var11, null);
   }

   private DataSpec(Uri var1, long var2, int var4, byte[] var5, Map<String, String> var6, long var7, long var9, String var11, int var12, Object var13) {
      long var16 = var2 + var7;
      boolean var15 = true;
      boolean var14;
      if (var16 >= 0L) {
         var14 = true;
      } else {
         var14 = false;
      }

      Assertions.checkArgument(var14);
      if (var7 >= 0L) {
         var14 = true;
      } else {
         var14 = false;
      }

      Assertions.checkArgument(var14);
      var14 = var15;
      if (var9 <= 0L) {
         if (var9 == -1L) {
            var14 = var15;
         } else {
            var14 = false;
         }
      }

      Assertions.checkArgument(var14);
      this.uri = var1;
      this.uriPositionOffset = var2;
      this.httpMethod = var4;
      if (var5 == null || var5.length == 0) {
         var5 = null;
      }

      this.httpBody = var5;
      this.httpRequestHeaders = Collections.unmodifiableMap(new HashMap<>(var6));
      this.position = var7;
      this.absoluteStreamPosition = var16;
      this.length = var9;
      this.key = var11;
      this.flags = var12;
      this.customData = var13;
   }

   public DataSpec(Uri var1, long var2, long var4) {
      this(var1, 0L, 1, null, Collections.emptyMap(), var2, var4, null, 0, null);
   }

   @Deprecated
   public DataSpec(Uri var1, long var2, long var4, long var6, String var8, int var9) {
      this(var1, null, var2, var4, var6, var8, var9);
   }

   @Deprecated
   public DataSpec(Uri var1, long var2, long var4, String var6) {
      this(var1, var2, var2, var4, var6, 0);
   }

   @Deprecated
   public DataSpec(Uri var1, long var2, long var4, String var6, int var7) {
      this(var1, var2, var2, var4, var6, var7);
   }

   @Deprecated
   public DataSpec(Uri var1, long var2, long var4, String var6, int var7, Map<String, String> var8) {
      this(var1, 1, null, var2, var2, var4, var6, var7, var8);
   }

   @Deprecated
   public DataSpec(Uri var1, byte[] var2, long var3, long var5, long var7, String var9, int var10) {
      byte var11;
      if (var2 != null) {
         var11 = 2;
      } else {
         var11 = 1;
      }

      this(var1, var11, var2, var3, var5, var7, var9, var10);
   }

   public static String getStringForHttpMethod(int var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            if (var0 == 3) {
               return "HEAD";
            } else {
               throw new IllegalStateException();
            }
         } else {
            return "POST";
         }
      } else {
         return "GET";
      }
   }

   public DataSpec.Builder buildUpon() {
      return new DataSpec.Builder(this);
   }

   public final String getHttpMethodString() {
      return getStringForHttpMethod(this.httpMethod);
   }

   public boolean isFlagSet(int var1) {
      boolean var2;
      if ((this.flags & var1) == var1) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public DataSpec subrange(long var1) {
      long var5 = this.length;
      long var3 = -1L;
      if (var5 != -1L) {
         var3 = var5 - var1;
      }

      return this.subrange(var1, var3);
   }

   public DataSpec subrange(long var1, long var3) {
      return var1 == 0L && this.length == var3
         ? this
         : new DataSpec(
            this.uri,
            this.uriPositionOffset,
            this.httpMethod,
            this.httpBody,
            this.httpRequestHeaders,
            this.position + var1,
            var3,
            this.key,
            this.flags,
            this.customData
         );
   }

   @Override
   public String toString() {
      String var8 = this.getHttpMethodString();
      String var9 = String.valueOf(this.uri);
      long var4 = this.position;
      long var2 = this.length;
      String var6 = this.key;
      int var1 = this.flags;
      StringBuilder var7 = new StringBuilder(String.valueOf(var8).length() + 70 + String.valueOf(var9).length() + String.valueOf(var6).length());
      var7.append("DataSpec[");
      var7.append(var8);
      var7.append(" ");
      var7.append(var9);
      var7.append(", ");
      var7.append(var4);
      var7.append(", ");
      var7.append(var2);
      var7.append(", ");
      var7.append(var6);
      var7.append(", ");
      var7.append(var1);
      var7.append("]");
      return var7.toString();
   }

   public DataSpec withAdditionalHeaders(Map<String, String> var1) {
      HashMap var2 = new HashMap<>(this.httpRequestHeaders);
      var2.putAll(var1);
      return new DataSpec(
         this.uri, this.uriPositionOffset, this.httpMethod, this.httpBody, var2, this.position, this.length, this.key, this.flags, this.customData
      );
   }

   public DataSpec withRequestHeaders(Map<String, String> var1) {
      return new DataSpec(
         this.uri, this.uriPositionOffset, this.httpMethod, this.httpBody, var1, this.position, this.length, this.key, this.flags, this.customData
      );
   }

   public DataSpec withUri(Uri var1) {
      return new DataSpec(
         var1,
         this.uriPositionOffset,
         this.httpMethod,
         this.httpBody,
         this.httpRequestHeaders,
         this.position,
         this.length,
         this.key,
         this.flags,
         this.customData
      );
   }

   public static final class Builder {
      private Object customData;
      private int flags;
      private byte[] httpBody;
      private int httpMethod;
      private Map<String, String> httpRequestHeaders;
      private String key;
      private long length;
      private long position;
      private Uri uri;
      private long uriPositionOffset;

      public Builder() {
         this.httpMethod = 1;
         this.httpRequestHeaders = Collections.emptyMap();
         this.length = -1L;
      }

      private Builder(DataSpec var1) {
         this.uri = var1.uri;
         this.uriPositionOffset = var1.uriPositionOffset;
         this.httpMethod = var1.httpMethod;
         this.httpBody = var1.httpBody;
         this.httpRequestHeaders = var1.httpRequestHeaders;
         this.position = var1.position;
         this.length = var1.length;
         this.key = var1.key;
         this.flags = var1.flags;
         this.customData = var1.customData;
      }

      public DataSpec build() {
         Assertions.checkStateNotNull(this.uri, "The uri must be set.");
         return new DataSpec(
            this.uri,
            this.uriPositionOffset,
            this.httpMethod,
            this.httpBody,
            this.httpRequestHeaders,
            this.position,
            this.length,
            this.key,
            this.flags,
            this.customData
         );
      }

      public DataSpec.Builder setCustomData(Object var1) {
         this.customData = var1;
         return this;
      }

      public DataSpec.Builder setFlags(int var1) {
         this.flags = var1;
         return this;
      }

      public DataSpec.Builder setHttpBody(byte[] var1) {
         this.httpBody = var1;
         return this;
      }

      public DataSpec.Builder setHttpMethod(int var1) {
         this.httpMethod = var1;
         return this;
      }

      public DataSpec.Builder setHttpRequestHeaders(Map<String, String> var1) {
         this.httpRequestHeaders = var1;
         return this;
      }

      public DataSpec.Builder setKey(String var1) {
         this.key = var1;
         return this;
      }

      public DataSpec.Builder setLength(long var1) {
         this.length = var1;
         return this;
      }

      public DataSpec.Builder setPosition(long var1) {
         this.position = var1;
         return this;
      }

      public DataSpec.Builder setUri(Uri var1) {
         this.uri = var1;
         return this;
      }

      public DataSpec.Builder setUri(String var1) {
         this.uri = Uri.parse(var1);
         return this;
      }

      public DataSpec.Builder setUriPositionOffset(long var1) {
         this.uriPositionOffset = var1;
         return this;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface HttpMethod {
   }
}
