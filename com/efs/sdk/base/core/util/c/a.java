package com.efs.sdk.base.core.util.c;

import com.efs.sdk.base.core.util.Log;
import java.io.UnsupportedEncodingException;
import java.security.InvalidAlgorithmParameterException;
import java.security.InvalidKeyException;
import java.security.NoSuchAlgorithmException;
import javax.crypto.BadPaddingException;
import javax.crypto.Cipher;
import javax.crypto.IllegalBlockSizeException;
import javax.crypto.NoSuchPaddingException;
import javax.crypto.spec.IvParameterSpec;
import javax.crypto.spec.SecretKeySpec;

public final class a {
   private static final IvParameterSpec a = new IvParameterSpec(new byte[]{0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0, 0});

   private static SecretKeySpec a(String var0) {
      return new SecretKeySpec(var0.getBytes(), "AES");
   }

   public static byte[] a(String var0, String var1) {
      try {
         return b(var0.getBytes("UTF-8"), var1);
      } catch (UnsupportedEncodingException var2) {
         Log.e("efs.base", "getBytes error", var2);
         return null;
      }
   }

   public static byte[] a(byte[] var0, String var1) {
      try {
         SecretKeySpec var10 = a(var1);
         Cipher var2 = Cipher.getInstance("AES/CBC/PKCS5Padding");
         var2.init(2, var10, a);
         return var2.doFinal(var0);
      } catch (NoSuchAlgorithmException var3) {
         var9 = var3;
      } catch (NoSuchPaddingException var4) {
         var9 = var4;
      } catch (InvalidKeyException var5) {
         var9 = var5;
      } catch (IllegalBlockSizeException var6) {
         var9 = var6;
      } catch (BadPaddingException var7) {
         var9 = var7;
      } catch (InvalidAlgorithmParameterException var8) {
         var9 = var8;
      }

      Log.e("efs.base", "aes decrypt error", (Throwable)var9);
      return null;
   }

   public static byte[] b(byte[] var0, String var1) {
      try {
         SecretKeySpec var2 = a(var1);
         Cipher var10 = Cipher.getInstance("AES/CBC/PKCS5Padding");
         var10.init(1, var2, a);
         return var10.doFinal(var0);
      } catch (NoSuchAlgorithmException var3) {
         var9 = var3;
      } catch (NoSuchPaddingException var4) {
         var9 = var4;
      } catch (InvalidKeyException var5) {
         var9 = var5;
      } catch (IllegalBlockSizeException var6) {
         var9 = var6;
      } catch (BadPaddingException var7) {
         var9 = var7;
      } catch (InvalidAlgorithmParameterException var8) {
         var9 = var8;
      }

      Log.e("efs.base", "aes encrypt error", (Throwable)var9);
      return null;
   }
}
