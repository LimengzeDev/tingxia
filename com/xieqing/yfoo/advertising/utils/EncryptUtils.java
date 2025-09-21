package com.xieqing.yfoo.advertising.utils;

import com.nmmedit.protect.NativeUtil;
import java.io.File;

public final class EncryptUtils {
   private static final char[] HEX_DIGITS = new char[]{'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'A', 'B', 'C', 'D', 'E', 'F'};

   static {
      NativeUtil.classes2Init0(636);
   }

   private EncryptUtils() {
      throw new UnsupportedOperationException("u can't instantiate me...");
   }

   private static native String CutString(String var0, int var1);

   private static native String CutString(String var0, int var1, int var2);

   public static native String DecodeRC4(String var0, String var1);

   public static native String EncodeRC4(String var0, String var1);

   private static native byte[] GetKey(byte[] var0, int var1);

   private static native byte[] HexString2Bytes(String var0);

   private static native String MD52(String var0);

   private static native byte[] RC4(byte[] var0, String var1);

   private static native byte[] RC4Base(byte[] var0, String var1);

   private static native String RandomString(int var0);

   private static native String asString(byte[] var0);

   private static native byte[] base64Decode(byte[] var0);

   private static native byte[] base64Encode(byte[] var0);

   private static native String bytes2HexString(byte[] var0);

   public static native String decry_RC4(String var0, String var1);

   public static native String decry_RC4(byte[] var0, String var1);

   public static native byte[] decrypt3DES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptAES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptBase64AES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptBase64DES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptBase64RSA(byte[] var0, byte[] var1, boolean var2, String var3);

   public static native byte[] decryptBase64_3DES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptDES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptHexString3DES(String var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptHexStringAES(String var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptHexStringDES(String var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] decryptHexStringRSA(String var0, byte[] var1, boolean var2, String var3);

   public static native byte[] decryptRSA(byte[] var0, byte[] var1, boolean var2, String var3);

   public static native byte[] encry_RC4_byte(String var0, String var1);

   public static native String encry_RC4_string(String var0, String var1);

   public static native byte[] encrypt3DES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] encrypt3DES2Base64(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native String encrypt3DES2HexString(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] encryptAES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] encryptAES2Base64(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native String encryptAES2HexString(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] encryptDES(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] encryptDES2Base64(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native String encryptDES2HexString(byte[] var0, byte[] var1, String var2, byte[] var3);

   public static native byte[] encryptHmacMD5(byte[] var0, byte[] var1);

   public static native String encryptHmacMD5ToString(String var0, String var1);

   public static native String encryptHmacMD5ToString(byte[] var0, byte[] var1);

   public static native byte[] encryptHmacSHA1(byte[] var0, byte[] var1);

   public static native String encryptHmacSHA1ToString(String var0, String var1);

   public static native String encryptHmacSHA1ToString(byte[] var0, byte[] var1);

   public static native byte[] encryptHmacSHA224(byte[] var0, byte[] var1);

   public static native String encryptHmacSHA224ToString(String var0, String var1);

   public static native String encryptHmacSHA224ToString(byte[] var0, byte[] var1);

   public static native byte[] encryptHmacSHA256(byte[] var0, byte[] var1);

   public static native String encryptHmacSHA256ToString(String var0, String var1);

   public static native String encryptHmacSHA256ToString(byte[] var0, byte[] var1);

   public static native byte[] encryptHmacSHA384(byte[] var0, byte[] var1);

   public static native String encryptHmacSHA384ToString(String var0, String var1);

   public static native String encryptHmacSHA384ToString(byte[] var0, byte[] var1);

   public static native byte[] encryptHmacSHA512(byte[] var0, byte[] var1);

   public static native String encryptHmacSHA512ToString(String var0, String var1);

   public static native String encryptHmacSHA512ToString(byte[] var0, byte[] var1);

   public static native byte[] encryptMD2(byte[] var0);

   public static native String encryptMD2ToString(String var0);

   public static native String encryptMD2ToString(byte[] var0);

   public static native byte[] encryptMD5(byte[] var0);

   public static native byte[] encryptMD5File(File var0);

   public static native byte[] encryptMD5File(String var0);

   public static native String encryptMD5File2String(File var0);

   public static native String encryptMD5File2String(String var0);

   public static native String encryptMD5ToString(String var0);

   public static native String encryptMD5ToString(String var0, String var1);

   public static native String encryptMD5ToString(byte[] var0);

   public static native String encryptMD5ToString(byte[] var0, byte[] var1);

   public static native byte[] encryptRSA(byte[] var0, byte[] var1, boolean var2, String var3);

   public static native byte[] encryptRSA2Base64(byte[] var0, byte[] var1, boolean var2, String var3);

   public static native String encryptRSA2HexString(byte[] var0, byte[] var1, boolean var2, String var3);

   public static native byte[] encryptSHA1(byte[] var0);

   public static native String encryptSHA1ToString(String var0);

   public static native String encryptSHA1ToString(byte[] var0);

   public static native byte[] encryptSHA224(byte[] var0);

   public static native String encryptSHA224ToString(String var0);

   public static native String encryptSHA224ToString(byte[] var0);

   public static native byte[] encryptSHA256(byte[] var0);

   public static native String encryptSHA256ToString(String var0);

   public static native String encryptSHA256ToString(byte[] var0);

   public static native byte[] encryptSHA384(byte[] var0);

   public static native String encryptSHA384ToString(String var0);

   public static native String encryptSHA384ToString(byte[] var0);

   public static native byte[] encryptSHA512(byte[] var0);

   public static native String encryptSHA512ToString(String var0);

   public static native String encryptSHA512ToString(byte[] var0);

   private static native byte[] hashTemplate(byte[] var0, String var1);

   private static native int hex2Dec(char var0);

   private static native byte[] hexString2Bytes(String var0);

   private static native byte[] hmacTemplate(byte[] var0, byte[] var1, String var2);

   private static native byte[] initKey(String var0);

   private static native boolean isSpace(String var0);

   private static native byte[] joins(byte[] var0, byte[] var1);

   private static native byte[] rsaTemplate(byte[] var0, byte[] var1, boolean var2, String var3, boolean var4);

   private static native byte[] symmetricTemplate(byte[] var0, byte[] var1, String var2, String var3, byte[] var4, boolean var5);

   private static native String toHexString(String var0);

   private static native int toInt(byte var0);

   private static native byte uniteBytes(byte var0, byte var1);
}
