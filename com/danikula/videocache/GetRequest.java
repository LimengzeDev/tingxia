package com.danikula.videocache;

import android.text.TextUtils;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

class GetRequest {
   private static final Pattern RANGE_HEADER_PATTERN = Pattern.compile("[R,r]ange:[ ]?bytes=(\\d*)-");
   private static final Pattern URL_PATTERN = Pattern.compile("GET /(.*) HTTP");
   public final boolean partial;
   public final long rangeOffset;
   public final String uri;

   public GetRequest(String var1) {
      Preconditions.checkNotNull(var1);
      long var3 = this.findRangeOffset(var1);
      this.rangeOffset = Math.max(0L, var3);
      boolean var2;
      if (var3 >= 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      this.partial = var2;
      this.uri = this.findUri(var1);
   }

   private long findRangeOffset(String var1) {
      Matcher var2 = RANGE_HEADER_PATTERN.matcher(var1);
      return var2.find() ? Long.parseLong(var2.group(1)) : -1L;
   }

   private String findUri(String var1) {
      Matcher var2 = URL_PATTERN.matcher(var1);
      if (var2.find()) {
         return var2.group(1);
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append("Invalid request `");
         var3.append(var1);
         var3.append("`: url not found!");
         throw new IllegalArgumentException(var3.toString());
      }
   }

   public static GetRequest read(InputStream var0) throws IOException {
      BufferedReader var2 = new BufferedReader(new InputStreamReader(var0, "UTF-8"));
      StringBuilder var1 = new StringBuilder();

      while (true) {
         String var3 = var2.readLine();
         if (TextUtils.isEmpty(var3)) {
            return new GetRequest(var1.toString());
         }

         var1.append(var3);
         var1.append('\n');
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();
      var1.append("GetRequest{rangeOffset=");
      var1.append(this.rangeOffset);
      var1.append(", partial=");
      var1.append(this.partial);
      var1.append(", uri='");
      var1.append(this.uri);
      var1.append('\'');
      var1.append('}');
      return var1.toString();
   }
}
