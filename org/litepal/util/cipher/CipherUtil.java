package org.litepal.util.cipher;

import android.text.TextUtils;
import java.nio.charset.Charset;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class CipherUtil {
   private static final char[] DIGITS_UPPER = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
   public static String aesKey = "LitePalKey";

   public static String aesDecrypt(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return var0;
      } else {
         try {
            return AESCrypt.decrypt(aesKey, var0);
         } catch (Exception var1) {
            var1.printStackTrace();
            return null;
         }
      }
   }

   public static String aesEncrypt(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return var0;
      } else {
         try {
            return AESCrypt.encrypt(aesKey, var0);
         } catch (Exception var1) {
            var1.printStackTrace();
            return null;
         }
      }
   }

   public static String md5Encrypt(String var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance("MD5");
         var1.update(var0.getBytes(Charset.defaultCharset()));
         return new String(toHex(var1.digest()));
      } catch (NoSuchAlgorithmException var2) {
         var2.printStackTrace();
         return "";
      }
   }

   private static char[] toHex(byte[] var0) {
      char[] var6 = DIGITS_UPPER;
      int var3 = var0.length;
      char[] var5 = new char[var3 << 1];
      int var2 = 0;

      for (int var1 = 0; var2 < var3; var2++) {
         int var4 = var1 + 1;
         var5[var1] = var6[(var0[var2] & 240) >>> 4];
         var1 = var4 + 1;
         var5[var4] = var6[var0[var2] & 15];
      }

      return var5;
   }
}
