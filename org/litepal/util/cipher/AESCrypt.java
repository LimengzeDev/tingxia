package org.litepal.util.cipher;

import android.util.Base64;
import android.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.GeneralSecurityException;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class AESCrypt {
   private static final String AES_MODE = "AES/CBC/PKCS7Padding";
   private static final String CHARSET = "UTF-8";
   public static boolean DEBUG_LOG_ENABLED = false;
   private static final String HASH_ALGORITHM = "SHA-256";
   private static final String TAG = "AESCrypt";
   private static final byte[] ivBytes = new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0};

   private AESCrypt() {
   }

   private static String bytesToHex(byte[] var0) {
      char[] var5 = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};
      char[] var4 = new char[var0.length * 2];

      for (int var1 = 0; var1 < var0.length; var1++) {
         int var3 = var0[var1] & 255;
         int var2 = var1 * 2;
         var4[var2] = var5[var3 >>> 4];
         var4[var2 + 1] = var5[var3 & 15];
      }

      return new String(var4);
   }

   public static String decrypt(String var0, String var1) throws GeneralSecurityException {
      try {
         SecretKeySpec var3 = generateKey(var0);
         log("base64EncodedCipherText", var1);
         byte[] var5 = Base64.decode(var1, 2);
         log("decodedCipherText", var5);
         byte[] var6 = decrypt(var3, ivBytes, var5);
         log("decryptedBytes", var6);
         var0 = new String(var6, "UTF-8");
         log("message", var0);
         return var0;
      } catch (UnsupportedEncodingException var2) {
         if (DEBUG_LOG_ENABLED) {
            Log.e("AESCrypt", "UnsupportedEncodingException ", var2);
         }

         throw new GeneralSecurityException(var2);
      }
   }

   public static byte[] decrypt(SecretKeySpec var0, byte[] var1, byte[] var2) throws GeneralSecurityException {
      Cipher var3 = Cipher.getInstance("AES/CBC/PKCS7Padding");
      var3.init(2, var0, new IvParameterSpec(var1));
      byte[] var4 = var3.doFinal(var2);
      log("decryptedBytes", var4);
      return var4;
   }

   public static String encrypt(String var0, String var1) throws GeneralSecurityException {
      try {
         SecretKeySpec var3 = generateKey(var0);
         log("message", var1);
         var0 = Base64.encodeToString(encrypt(var3, ivBytes, var1.getBytes("UTF-8")), 2);
         log("Base64.NO_WRAP", var0);
         return var0;
      } catch (UnsupportedEncodingException var2) {
         if (DEBUG_LOG_ENABLED) {
            Log.e("AESCrypt", "UnsupportedEncodingException ", var2);
         }

         throw new GeneralSecurityException(var2);
      }
   }

   public static byte[] encrypt(SecretKeySpec var0, byte[] var1, byte[] var2) throws GeneralSecurityException {
      Cipher var3 = Cipher.getInstance("AES/CBC/PKCS7Padding");
      var3.init(1, var0, new IvParameterSpec(var1));
      byte[] var4 = var3.doFinal(var2);
      log("cipherText", var4);
      return var4;
   }

   private static SecretKeySpec generateKey(String var0) throws NoSuchAlgorithmException, UnsupportedEncodingException {
      MessageDigest var1 = MessageDigest.getInstance("SHA-256");
      byte[] var2 = var0.getBytes("UTF-8");
      var1.update(var2, 0, var2.length);
      byte[] var3 = var1.digest();
      log("SHA-256 key ", var3);
      return new SecretKeySpec(var3, "AES");
   }

   private static void log(String var0, String var1) {
      if (DEBUG_LOG_ENABLED) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0);
         var2.append("[");
         var2.append(var1.length());
         var2.append("] [");
         var2.append(var1);
         var2.append("]");
         Log.d("AESCrypt", var2.toString());
      }
   }

   private static void log(String var0, byte[] var1) {
      if (DEBUG_LOG_ENABLED) {
         StringBuilder var2 = new StringBuilder();
         var2.append(var0);
         var2.append("[");
         var2.append(var1.length);
         var2.append("] [");
         var2.append(bytesToHex(var1));
         var2.append("]");
         Log.d("AESCrypt", var2.toString());
      }
   }
}
