package com.danikula.videocache;

import android.text.TextUtils;
import android.webkit.MimeTypeMap;
import java.io.Closeable;
import java.io.IOException;
import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Arrays;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;

public class ProxyCacheUtils {
   static final int DEFAULT_BUFFER_SIZE = 8192;
   private static final Logger LOG = LoggerFactory.getLogger("ProxyCacheUtils");
   static final int MAX_ARRAY_PREVIEW = 16;

   static void assertBuffer(byte[] var0, long var1, int var3) {
      Preconditions.checkNotNull(var0, "Buffer must be not null!");
      boolean var5 = true;
      boolean var4;
      if (var1 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Data offset must be positive!");
      if (var3 >= 0 && var3 <= var0.length) {
         var4 = var5;
      } else {
         var4 = false;
      }

      Preconditions.checkArgument(var4, "Length must be in range [0..buffer.length]");
   }

   private static String bytesToHexString(byte[] var0) {
      StringBuffer var3 = new StringBuffer();
      int var2 = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3.append(String.format("%02x", var0[var1]));
      }

      return var3.toString();
   }

   static void close(Closeable var0) {
      if (var0 != null) {
         try {
            var0.close();
         } catch (IOException var1) {
            LOG.error("Error closing resource", var1);
         }
      }
   }

   public static String computeMD5(String var0) {
      try {
         return bytesToHexString(MessageDigest.getInstance("MD5").digest(var0.getBytes()));
      } catch (NoSuchAlgorithmException var1) {
         throw new IllegalStateException(var1);
      }
   }

   static String decode(String var0) {
      try {
         return URLDecoder.decode(var0, "utf-8");
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException("Error decoding url", var1);
      }
   }

   static String encode(String var0) {
      try {
         return URLEncoder.encode(var0, "utf-8");
      } catch (UnsupportedEncodingException var1) {
         throw new RuntimeException("Error encoding url", var1);
      }
   }

   static String getSupposablyMime(String var0) {
      MimeTypeMap var1 = MimeTypeMap.getSingleton();
      var0 = MimeTypeMap.getFileExtensionFromUrl(var0);
      if (TextUtils.isEmpty(var0)) {
         var0 = null;
      } else {
         var0 = var1.getMimeTypeFromExtension(var0);
      }

      return var0;
   }

   static String preview(byte[] var0, int var1) {
      int var2 = Math.min(16, Math.max(var1, 0));
      String var3 = Arrays.toString(Arrays.copyOfRange(var0, 0, var2));
      String var4 = var3;
      if (var2 < var1) {
         StringBuilder var5 = new StringBuilder();
         var5.append(var3.substring(0, var3.length() - 1));
         var5.append(", ...]");
         var4 = var5.toString();
      }

      return var4;
   }
}
