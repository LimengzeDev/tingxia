package com.alibaba.fastjson.util;

import java.lang.ref.SoftReference;
import java.nio.charset.CharsetDecoder;

public class ThreadLocalCache {
   static final boolean $assertionsDisabled = false;
   public static final int BYTES_CACH_INIT_SIZE = 1024;
   public static final int BYTES_CACH_INIT_SIZE_EXP = 10;
   public static final int BYTES_CACH_MAX_SIZE = 131072;
   public static final int BYTES_CACH_MAX_SIZE_EXP = 17;
   public static final int CHARS_CACH_INIT_SIZE = 1024;
   public static final int CHARS_CACH_INIT_SIZE_EXP = 10;
   public static final int CHARS_CACH_MAX_SIZE = 131072;
   public static final int CHARS_CACH_MAX_SIZE_EXP = 17;
   private static final ThreadLocal<SoftReference<byte[]>> bytesBufLocal = new ThreadLocal<>();
   private static final ThreadLocal<SoftReference<char[]>> charsBufLocal = new ThreadLocal<>();
   private static final ThreadLocal<CharsetDecoder> decoderLocal = new ThreadLocal<>();

   private static char[] allocate(int var0) {
      if (var0 > 131072) {
         return new char[var0];
      } else {
         char[] var1 = new char[getAllocateLengthExp(10, 17, var0)];
         charsBufLocal.set(new SoftReference<>(var1));
         return var1;
      }
   }

   private static byte[] allocateBytes(int var0) {
      if (var0 > 131072) {
         return new byte[var0];
      } else {
         byte[] var1 = new byte[getAllocateLengthExp(10, 17, var0)];
         bytesBufLocal.set(new SoftReference<>(var1));
         return var1;
      }
   }

   public static void clearBytes() {
      bytesBufLocal.set(null);
   }

   public static void clearChars() {
      charsBufLocal.set(null);
   }

   private static int getAllocateLengthExp(int var0, int var1, int var2) {
      return var2 >>> var0 <= 0 ? 1 << var0 : 1 << 32 - Integer.numberOfLeadingZeros(var2 - 1);
   }

   public static byte[] getBytes(int var0) {
      SoftReference var1 = bytesBufLocal.get();
      if (var1 == null) {
         return allocateBytes(var0);
      } else {
         byte[] var2 = (byte[])var1.get();
         if (var2 == null) {
            return allocateBytes(var0);
         } else {
            byte[] var3 = var2;
            if (var2.length < var0) {
               var3 = allocateBytes(var0);
            }

            return var3;
         }
      }
   }

   public static char[] getChars(int var0) {
      SoftReference var1 = charsBufLocal.get();
      if (var1 == null) {
         return allocate(var0);
      } else {
         char[] var2 = (char[])var1.get();
         if (var2 == null) {
            return allocate(var0);
         } else {
            char[] var3 = var2;
            if (var2.length < var0) {
               var3 = allocate(var0);
            }

            return var3;
         }
      }
   }

   public static CharsetDecoder getUTF8Decoder() {
      ThreadLocal var2 = decoderLocal;
      CharsetDecoder var1 = (CharsetDecoder)var2.get();
      Object var0 = var1;
      if (var1 == null) {
         var0 = new UTF8Decoder();
         var2.set(var0);
      }

      return (CharsetDecoder)var0;
   }
}
