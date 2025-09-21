package com.umeng.commonsdk.statistics.common;

import android.util.Base64;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.security.MessageDigest;
import java.util.Locale;
import java.util.Random;
import javax.crypto.Cipher;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public class DataHelper {
   public static long ENVELOPE_ENTITY_RAW_LENGTH_MAX = 2097152L;
   public static long ENVELOPE_EXTRA_LENGTH = 614400L;
   public static long ENVELOPE_LENGTH_MAX = 204800L;
   private static String UMENG_PLUS = "umeng+0123456789";
   private static final byte[] iv = new byte[]{10, 1, 11, 5, 4, 15, 7, 9, 23, 3, 1, 6, 8, 12, 13, 91};

   public static String assembleStatelessURL(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("https://");
      var1.append(var0);
      return var1.toString();
   }

   public static String assembleURL(String var0) {
      StringBuilder var1 = new StringBuilder();
      var1.append("https://");
      var1.append(var0);
      return var1.toString();
   }

   static String bytes2Hex(byte[] var0) {
      String var2 = "";

      for (int var1 = 0; var1 < var0.length; var1++) {
         String var4 = Integer.toHexString(var0[var1] & 255);
         String var3 = var2;
         if (var4.length() == 1) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var2);
            var6.append("0");
            var3 = var6.toString();
         }

         StringBuilder var5 = new StringBuilder();
         var5.append(var3);
         var5.append(var4);
         var2 = var5.toString();
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static String convertExceptionToString(Throwable var0) {
      Object var2 = null;
      if (var0 == null) {
         return null;
      } else {
         StringWriter var4;
         try {
            var4 = new StringWriter;
         } catch (Exception var15) {
            boolean var10001 = false;
            return (String)var2;
         }

         try {
            var4./* $VF: Unable to resugar constructor */<init>();
         } catch (Exception var14) {
            boolean var18 = false;
            return (String)var2;
         }

         PrintWriter var3;
         try {
            var3 = new PrintWriter;
         } catch (Exception var13) {
            boolean var19 = false;
            return (String)var2;
         }

         try {
            var3./* $VF: Unable to resugar constructor */<init>(var4);
         } catch (Exception var12) {
            boolean var20 = false;
            return (String)var2;
         }

         try {
            var0.printStackTrace(var3);
         } catch (Exception var11) {
            boolean var21 = false;
            return (String)var2;
         }

         try {
            var0 = var0.getCause();
         } catch (Exception var10) {
            boolean var22 = false;
            return (String)var2;
         }

         while (var0 != null) {
            try {
               var0.printStackTrace(var3);
            } catch (Exception var9) {
               boolean var23 = false;
               return (String)var2;
            }

            try {
               var0 = var0.getCause();
            } catch (Exception var8) {
               boolean var24 = false;
               return (String)var2;
            }
         }

         try {
            var17 = var4.toString();
         } catch (Exception var7) {
            boolean var25 = false;
            return (String)var2;
         }

         try {
            var3.close();
         } catch (Exception var6) {
            boolean var26 = false;
            return var17;
         }

         try {
            var4.close();
            return var17;
         } catch (Exception var5) {
            boolean var27 = false;
            return var17;
         }
      }
   }

   public static byte[] decrypt(byte[] var0, byte[] var1) throws Exception {
      Cipher var2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
      var2.init(2, new SecretKeySpec(var1, "AES"), new IvParameterSpec(iv));
      return var2.doFinal(var0);
   }

   public static String decryptEx(String var0) {
      try {
         byte[] var1 = Base64.decode(var0.getBytes(), 0);
         var0 = new String(decrypt(var1, UMENG_PLUS.getBytes()));
      } catch (Exception var2) {
         var0 = null;
      }

      return var0;
   }

   public static byte[] encrypt(byte[] var0, byte[] var1) throws Exception {
      Cipher var2 = Cipher.getInstance("AES/CBC/PKCS7Padding");
      var2.init(1, new SecretKeySpec(var1, "AES"), new IvParameterSpec(iv));
      return var2.doFinal(var0);
   }

   public static String encryptBySHA1(String var0) {
      byte[] var3 = var0.getBytes();

      try {
         MessageDigest var1 = MessageDigest.getInstance("SHA1");
         var1.update(var3);
         return bytes2Hex(var1.digest());
      } catch (Exception var2) {
         return null;
      }
   }

   public static String encryptEx(String var0) {
      try {
         var0 = Base64.encodeToString(encrypt(var0.getBytes(), UMENG_PLUS.getBytes()), 0);
      } catch (Exception var1) {
         var0 = null;
      }

      return var0;
   }

   public static byte[] hash(byte[] var0) {
      try {
         MessageDigest var1 = MessageDigest.getInstance("MD5");
         var1.reset();
         var1.update(var0);
         return var1.digest();
      } catch (Exception var2) {
         return null;
      }
   }

   public static boolean largeThanMaxSize(long var0, long var2) {
      return var0 > var2;
   }

   public static int random(int var0, String var1) {
      if ((double)new Random().nextFloat() < 0.001) {
         byte var2 = 0;
         if (var1 == null) {
            MLog.e("--->", "null signature..");
         }

         try {
            var0 = Integer.parseInt(var1.substring(9, 11), 16);
         } catch (Exception var3) {
            var0 = var2;
         }

         var0 = (var0 | 128) * 1000;
      } else {
         int var6 = new Random().nextInt(var0);
         var0 = var6;
         if (var6 <= 255000) {
            var0 = var6;
            if (var6 >= 128000) {
               var0 = 127000;
            }
         }
      }

      return var0;
   }

   public static byte[] reverseHexString(String var0) {
      if (var0 == null) {
         return null;
      } else {
         int var3 = var0.length();
         if (var3 % 2 != 0) {
            return null;
         } else {
            byte[] var5 = new byte[var3 / 2];
            int var1 = 0;

            while (var1 < var3) {
               int var4 = var1 / 2;
               int var2 = var1 + 2;
               var5[var4] = (byte)Integer.valueOf(var0.substring(var1, var2), 16).intValue();
               var1 = var2;
            }

            return var5;
         }
      }
   }

   public static String toHexString(byte[] var0) {
      if (var0 == null) {
         return null;
      } else {
         StringBuffer var2 = new StringBuffer();

         for (int var1 = 0; var1 < var0.length; var1++) {
            var2.append(String.format("%02X", var0[var1]));
         }

         return var2.toString().toLowerCase(Locale.US);
      }
   }
}
