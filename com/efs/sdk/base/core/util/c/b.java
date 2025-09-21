package com.efs.sdk.base.core.util.c;

import android.util.Base64;
import com.efs.sdk.base.core.util.Log;
import java.io.UnsupportedEncodingException;
import java.math.BigInteger;
import java.net.URLEncoder;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Locale;

public final class b {
   public static String a(String var0) {
      String var2 = "";
      String var1 = var2;
      if (var0 != null) {
         if (var0.length() <= 0) {
            var1 = var2;
         } else {
            try {
               byte[] var5 = MessageDigest.getInstance("MD5").digest(var0.getBytes());
               BigInteger var4 = new BigInteger(1, var5);
               var1 = String.format(Locale.CHINA, "%032x", var4);
            } catch (NoSuchAlgorithmException var3) {
               Log.e("efs.base", "md5 error", var3);
               var1 = var2;
            }
         }
      }

      return var1;
   }

   public static String a(byte[] var0) {
      return new String(Base64.encode(var0, 11));
   }

   public static String b(String var0) {
      try {
         return URLEncoder.encode(var0, "UTF-8");
      } catch (UnsupportedEncodingException var1) {
         Log.e("efs.base", "urlEncode error", var1);
         return "";
      }
   }

   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static String b(byte[] var0) {
      try {
         return new String(Base64.decode(var0, 11));
      } catch (Throwable var2) {
         Log.e("efs.base", "decode error", var2);
         return "";
      }
   }
}
