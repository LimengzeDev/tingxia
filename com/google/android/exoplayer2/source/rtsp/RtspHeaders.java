package com.google.android.exoplayer2.source.rtsp;

import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.Iterables;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;

final class RtspHeaders {
   public static final String ACCEPT = "Accept";
   public static final String ALLOW = "Allow";
   public static final String AUTHORIZATION = "Authorization";
   public static final String BANDWIDTH = "Bandwidth";
   public static final String BLOCKSIZE = "Blocksize";
   public static final String CACHE_CONTROL = "Cache-Control";
   public static final String CONNECTION = "Connection";
   public static final String CONTENT_BASE = "Content-Base";
   public static final String CONTENT_ENCODING = "Content-Encoding";
   public static final String CONTENT_LANGUAGE = "Content-Language";
   public static final String CONTENT_LENGTH = "Content-Length";
   public static final String CONTENT_LOCATION = "Content-Location";
   public static final String CONTENT_TYPE = "Content-Type";
   public static final String CSEQ = "CSeq";
   public static final String DATE = "Date";
   public static final RtspHeaders EMPTY = new RtspHeaders.Builder().build();
   public static final String EXPIRES = "Expires";
   public static final String LOCATION = "Location";
   public static final String PROXY_AUTHENTICATE = "Proxy-Authenticate";
   public static final String PROXY_REQUIRE = "Proxy-Require";
   public static final String PUBLIC = "Public";
   public static final String RANGE = "Range";
   public static final String RTCP_INTERVAL = "RTCP-Interval";
   public static final String RTP_INFO = "RTP-Info";
   public static final String SCALE = "Scale";
   public static final String SESSION = "Session";
   public static final String SPEED = "Speed";
   public static final String SUPPORTED = "Supported";
   public static final String TIMESTAMP = "Timestamp";
   public static final String TRANSPORT = "Transport";
   public static final String USER_AGENT = "User-Agent";
   public static final String VIA = "Via";
   public static final String WWW_AUTHENTICATE = "WWW-Authenticate";
   private final ImmutableListMultimap<String, String> namesAndValues;

   private RtspHeaders(RtspHeaders.Builder var1) {
      this.namesAndValues = var1.namesAndValuesBuilder.build();
   }

   private static String convertToStandardHeaderName(String var0) {
      if (Ascii.equalsIgnoreCase(var0, "Accept")) {
         return "Accept";
      } else if (Ascii.equalsIgnoreCase(var0, "Allow")) {
         return "Allow";
      } else if (Ascii.equalsIgnoreCase(var0, "Authorization")) {
         return "Authorization";
      } else if (Ascii.equalsIgnoreCase(var0, "Bandwidth")) {
         return "Bandwidth";
      } else if (Ascii.equalsIgnoreCase(var0, "Blocksize")) {
         return "Blocksize";
      } else if (Ascii.equalsIgnoreCase(var0, "Cache-Control")) {
         return "Cache-Control";
      } else if (Ascii.equalsIgnoreCase(var0, "Connection")) {
         return "Connection";
      } else if (Ascii.equalsIgnoreCase(var0, "Content-Base")) {
         return "Content-Base";
      } else if (Ascii.equalsIgnoreCase(var0, "Content-Encoding")) {
         return "Content-Encoding";
      } else if (Ascii.equalsIgnoreCase(var0, "Content-Language")) {
         return "Content-Language";
      } else if (Ascii.equalsIgnoreCase(var0, "Content-Length")) {
         return "Content-Length";
      } else if (Ascii.equalsIgnoreCase(var0, "Content-Location")) {
         return "Content-Location";
      } else if (Ascii.equalsIgnoreCase(var0, "Content-Type")) {
         return "Content-Type";
      } else if (Ascii.equalsIgnoreCase(var0, "CSeq")) {
         return "CSeq";
      } else if (Ascii.equalsIgnoreCase(var0, "Date")) {
         return "Date";
      } else if (Ascii.equalsIgnoreCase(var0, "Expires")) {
         return "Expires";
      } else if (Ascii.equalsIgnoreCase(var0, "Location")) {
         return "Location";
      } else if (Ascii.equalsIgnoreCase(var0, "Proxy-Authenticate")) {
         return "Proxy-Authenticate";
      } else if (Ascii.equalsIgnoreCase(var0, "Proxy-Require")) {
         return "Proxy-Require";
      } else if (Ascii.equalsIgnoreCase(var0, "Public")) {
         return "Public";
      } else if (Ascii.equalsIgnoreCase(var0, "Range")) {
         return "Range";
      } else if (Ascii.equalsIgnoreCase(var0, "RTP-Info")) {
         return "RTP-Info";
      } else if (Ascii.equalsIgnoreCase(var0, "RTCP-Interval")) {
         return "RTCP-Interval";
      } else if (Ascii.equalsIgnoreCase(var0, "Scale")) {
         return "Scale";
      } else if (Ascii.equalsIgnoreCase(var0, "Session")) {
         return "Session";
      } else if (Ascii.equalsIgnoreCase(var0, "Speed")) {
         return "Speed";
      } else if (Ascii.equalsIgnoreCase(var0, "Supported")) {
         return "Supported";
      } else if (Ascii.equalsIgnoreCase(var0, "Timestamp")) {
         return "Timestamp";
      } else if (Ascii.equalsIgnoreCase(var0, "Transport")) {
         return "Transport";
      } else if (Ascii.equalsIgnoreCase(var0, "User-Agent")) {
         return "User-Agent";
      } else if (Ascii.equalsIgnoreCase(var0, "Via")) {
         return "Via";
      } else {
         String var1 = var0;
         if (Ascii.equalsIgnoreCase(var0, "WWW-Authenticate")) {
            var1 = "WWW-Authenticate";
         }

         return var1;
      }
   }

   public ImmutableListMultimap<String, String> asMultiMap() {
      return this.namesAndValues;
   }

   public RtspHeaders.Builder buildUpon() {
      com.google.common.collect.ImmutableListMultimap.Builder var1 = new com.google.common.collect.ImmutableListMultimap.Builder();
      var1.putAll(this.namesAndValues);
      return new RtspHeaders.Builder(var1);
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof RtspHeaders)) {
         return false;
      } else {
         var1 = var1;
         return this.namesAndValues.equals(var1.namesAndValues);
      }
   }

   public String get(String var1) {
      ImmutableList var2 = this.values(var1);
      return var2.isEmpty() ? null : (String)Iterables.getLast(var2);
   }

   @Override
   public int hashCode() {
      return this.namesAndValues.hashCode();
   }

   public ImmutableList<String> values(String var1) {
      return this.namesAndValues.get(convertToStandardHeaderName(var1));
   }

   public static final class Builder {
      private final com.google.common.collect.ImmutableListMultimap.Builder<String, String> namesAndValuesBuilder;

      public Builder() {
         this.namesAndValuesBuilder = new com.google.common.collect.ImmutableListMultimap.Builder();
      }

      private Builder(com.google.common.collect.ImmutableListMultimap.Builder<String, String> var1) {
         this.namesAndValuesBuilder = var1;
      }

      public Builder(String var1, String var2, int var3) {
         this();
         this.add("User-Agent", var1);
         this.add("CSeq", String.valueOf(var3));
         if (var2 != null) {
            this.add("Session", var2);
         }
      }

      public RtspHeaders.Builder add(String var1, String var2) {
         this.namesAndValuesBuilder.put(RtspHeaders.convertToStandardHeaderName(var1.trim()), var2.trim());
         return this;
      }

      public RtspHeaders.Builder addAll(List<String> var1) {
         for (int var2 = 0; var2 < var1.size(); var2++) {
            String[] var3 = Util.splitAtFirst((String)var1.get(var2), ":\\s?");
            if (var3.length == 2) {
               this.add(var3[0], var3[1]);
            }
         }

         return this;
      }

      public RtspHeaders.Builder addAll(Map<String, String> var1) {
         for (Entry var2 : var1.entrySet()) {
            this.add((String)var2.getKey(), (String)var2.getValue());
         }

         return this;
      }

      public RtspHeaders build() {
         return new RtspHeaders(this);
      }
   }
}
