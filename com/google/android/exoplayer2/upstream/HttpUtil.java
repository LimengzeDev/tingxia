package com.google.android.exoplayer2.upstream;

import android.text.TextUtils;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class HttpUtil {
   private static final Pattern CONTENT_RANGE_WITH_SIZE = Pattern.compile("bytes (?:(?:\\d+-\\d+)|\\*)/(\\d+)");
   private static final Pattern CONTENT_RANGE_WITH_START_AND_END = Pattern.compile("bytes (\\d+)-(\\d+)/(?:\\d+|\\*)");
   private static final String TAG = "HttpUtil";

   private HttpUtil() {
   }

   public static String buildRangeRequestHeader(long var0, long var2) {
      if (var0 == 0L && var2 == -1L) {
         return null;
      } else {
         StringBuilder var4 = new StringBuilder();
         var4.append("bytes=");
         var4.append(var0);
         var4.append("-");
         if (var2 != -1L) {
            var4.append(var0 + var2 - 1L);
         }

         return var4.toString();
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static long getContentLength(String var0, String var1) {
      long var4;
      label43: {
         if (!TextUtils.isEmpty(var0)) {
            try {
               var4 = Long.parseLong(var0);
               break label43;
            } catch (NumberFormatException var13) {
               StringBuilder var10 = new StringBuilder(String.valueOf(var0).length() + 28);
               var10.append("Unexpected Content-Length [");
               var10.append(var0);
               var10.append("]");
               Log.e("HttpUtil", var10.toString());
            }
         }

         var4 = -1L;
      }

      long var6 = var4;
      if (!TextUtils.isEmpty(var1)) {
         Matcher var15 = CONTENT_RANGE_WITH_START_AND_END.matcher(var1);
         var6 = var4;
         if (var15.matches()) {
            label46: {
               long var8;
               try {
                  var8 = Long.parseLong(Assertions.checkNotNull(var15.group(2))) - Long.parseLong(Assertions.checkNotNull(var15.group(1))) + 1L;
               } catch (NumberFormatException var12) {
                  boolean var10001 = false;
                  break label46;
               }

               if (var4 < 0L) {
                  return var8;
               }

               if (var4 == var8) {
                  return var4;
               }

               try {
                  int var2 = String.valueOf(var0).length();
                  int var3 = String.valueOf(var1).length();
                  StringBuilder var16 = new StringBuilder(var2 + 26 + var3);
                  var16.append("Inconsistent headers [");
                  var16.append(var0);
                  var16.append("] [");
                  var16.append(var1);
                  var16.append("]");
                  Log.w("HttpUtil", var16.toString());
                  var6 = Math.max(var4, var8);
                  return var6;
               } catch (NumberFormatException var11) {
                  boolean var17 = false;
               }
            }

            StringBuilder var14 = new StringBuilder(String.valueOf(var1).length() + 27);
            var14.append("Unexpected Content-Range [");
            var14.append(var1);
            var14.append("]");
            Log.e("HttpUtil", var14.toString());
            var6 = var4;
         }
      }

      return var6;
   }

   public static long getDocumentSize(String var0) {
      boolean var1 = TextUtils.isEmpty(var0);
      long var2 = -1L;
      if (var1) {
         return -1L;
      } else {
         Matcher var4 = CONTENT_RANGE_WITH_SIZE.matcher(var0);
         if (var4.matches()) {
            var2 = Long.parseLong(Assertions.checkNotNull(var4.group(1)));
         }

         return var2;
      }
   }
}
