package com.google.common.hash;

import com.google.common.primitives.Longs;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import sun.misc.Unsafe;

@ElementTypesAreNonnullByDefault
final class LittleEndianByteArray {
   static final boolean $assertionsDisabled = false;
   private static final LittleEndianByteArray.LittleEndianBytes byteArray;

   static {
      LittleEndianByteArray.JavaLittleEndianBytes var1 = LittleEndianByteArray.JavaLittleEndianBytes.INSTANCE;
      Object var0 = var1;

      try {
         if ("amd64".equals(System.getProperty("os.arch"))) {
            if (ByteOrder.nativeOrder().equals(ByteOrder.LITTLE_ENDIAN)) {
               var0 = LittleEndianByteArray.UnsafeByteArray.UNSAFE_LITTLE_ENDIAN;
            } else {
               var0 = LittleEndianByteArray.UnsafeByteArray.UNSAFE_BIG_ENDIAN;
            }
         }
      } finally {
         ;
      }

      byteArray = (LittleEndianByteArray.LittleEndianBytes)var0;
   }

   private LittleEndianByteArray() {
   }

   static int load32(byte[] var0, int var1) {
      byte var4 = var0[var1];
      byte var3 = var0[var1 + 1];
      byte var2 = var0[var1 + 2];
      return (var0[var1 + 3] & 0xFF) << 24 | var4 & 0xFF | (var3 & 0xFF) << 8 | (var2 & 0xFF) << 16;
   }

   static long load64(byte[] var0, int var1) {
      return byteArray.getLongLittleEndian(var0, var1);
   }

   static long load64Safely(byte[] var0, int var1, int var2) {
      int var3 = Math.min(var2, 8);
      long var4 = 0L;

      for (int var6 = 0; var6 < var3; var6++) {
         var4 |= ((long)var0[var1 + var6] & 255L) << var6 * 8;
      }

      return var4;
   }

   static void store64(byte[] var0, int var1, long var2) {
      byteArray.putLongLittleEndian(var0, var1, var2);
   }

   static boolean usingUnsafe() {
      return byteArray instanceof LittleEndianByteArray.UnsafeByteArray;
   }

   private static enum JavaLittleEndianBytes implements LittleEndianByteArray.LittleEndianBytes {
      INSTANCE {
         @Override
         public long getLongLittleEndian(byte[] var1, int var2) {
            return Longs.fromBytes(var1[var2 + 7], var1[var2 + 6], var1[var2 + 5], var1[var2 + 4], var1[var2 + 3], var1[var2 + 2], var1[var2 + 1], var1[var2]);
         }

         @Override
         public void putLongLittleEndian(byte[] var1, int var2, long var3) {
            long var6 = 255L;

            for (int var5 = 0; var5 < 8; var5++) {
               var1[var2 + var5] = (byte)((int)((var3 & var6) >> var5 * 8));
               var6 <<= 8;
            }
         }
      };
      private static final LittleEndianByteArray.JavaLittleEndianBytes[] $VALUES = $values();

      private JavaLittleEndianBytes() {
      }
   }

   private interface LittleEndianBytes {
      long getLongLittleEndian(byte[] var1, int var2);

      void putLongLittleEndian(byte[] var1, int var2, long var3);
   }

   private static enum UnsafeByteArray implements LittleEndianByteArray.LittleEndianBytes {
      UNSAFE_BIG_ENDIAN {
         @Override
         public long getLongLittleEndian(byte[] var1, int var2) {
            return Long.reverseBytes(
               LittleEndianByteArray.UnsafeByteArray.theUnsafe.getLong(var1, (long)var2 + (long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET)
            );
         }

         @Override
         public void putLongLittleEndian(byte[] var1, int var2, long var3) {
            var3 = Long.reverseBytes(var3);
            LittleEndianByteArray.UnsafeByteArray.theUnsafe
               .putLong(var1, (long)var2 + (long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, var3);
         }
      },
      UNSAFE_LITTLE_ENDIAN {
         @Override
         public long getLongLittleEndian(byte[] var1, int var2) {
            return LittleEndianByteArray.UnsafeByteArray.theUnsafe
               .getLong(var1, (long)var2 + (long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET);
         }

         @Override
         public void putLongLittleEndian(byte[] var1, int var2, long var3) {
            LittleEndianByteArray.UnsafeByteArray.theUnsafe
               .putLong(var1, (long)var2 + (long)LittleEndianByteArray.UnsafeByteArray.BYTE_ARRAY_BASE_OFFSET, var3);
         }
      };

      private static final LittleEndianByteArray.UnsafeByteArray[] $VALUES = $values();
      private static final int BYTE_ARRAY_BASE_OFFSET;
      private static final Unsafe theUnsafe;

      static {
         Class<byte[]> var0 = byte[].class;
         Unsafe var1 = getUnsafe();
         theUnsafe = var1;
         BYTE_ARRAY_BASE_OFFSET = var1.arrayBaseOffset(var0);
         if (var1.arrayIndexScale(var0) != 1) {
            throw new AssertionError();
         }
      }

      private UnsafeByteArray() {
      }

      private static Unsafe getUnsafe() {
         try {
            return Unsafe.getUnsafe();
         } catch (SecurityException var2) {
            try {
               PrivilegedExceptionAction var0 = new PrivilegedExceptionAction<Unsafe>() {
                  public Unsafe run() throws Exception {
                     Class<Unsafe> var3 = Unsafe.class;

                     for (Field var5 : var3.getDeclaredFields()) {
                        var5.setAccessible(true);
                        Object var6 = var5.get(null);
                        if (var3.isInstance(var6)) {
                           return var3.cast(var6);
                        }
                     }

                     throw new NoSuchFieldError("the Unsafe");
                  }
               };
               return AccessController.doPrivileged(var0);
            } catch (PrivilegedActionException var1) {
               throw new RuntimeException("Could not initialize intrinsics", var1.getCause());
            }
         }
      }
   }
}
