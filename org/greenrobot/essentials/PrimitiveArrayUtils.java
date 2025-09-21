package org.greenrobot.essentials;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.nio.ByteOrder;
import java.util.NoSuchElementException;
import sun.misc.Unsafe;

public abstract class PrimitiveArrayUtils {
   private static final PrimitiveArrayUtils instanceSafe = new PrimitiveArrayUtils.SafeImpl();
   private static volatile PrimitiveArrayUtils instanceUnsafe;

   public static PrimitiveArrayUtils getInstance() {
      PrimitiveArrayUtils var1 = instanceUnsafe;
      PrimitiveArrayUtils var0 = var1;
      if (var1 == null) {
         var0 = instanceSafe;
      }

      return var0;
   }

   public static PrimitiveArrayUtils getInstanceSafe() {
      return instanceSafe;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static boolean initUnsafeInstance() {
      label181:
      if (instanceUnsafe == null && PrimitiveArrayUtils.UnsafeImpl.UNSAFE != null) {
         Class<PrimitiveArrayUtils> var0 = PrimitiveArrayUtils.class;
         synchronized (var0){} // $VF: monitorenter 

         Throwable var10000;
         label198: {
            try {
               if (instanceUnsafe != null) {
                  // $VF: monitorexit
                  return true;
               }
            } catch (Throwable var29) {
               var10000 = var29;
               boolean var10001 = false;
               break label198;
            }

            try {
               PrimitiveArrayUtils.UnsafeImpl var30 = new PrimitiveArrayUtils.UnsafeImpl();
               instanceUnsafe = var30;
            } finally {
               label185:
               try {
                  // $VF: monitorexit
                  return false;
               } catch (Throwable var28) {
                  var10000 = var28;
                  boolean var31 = false;
                  break label185;
               }
            }
         }

         while (true) {
            Throwable var1 = var10000;

            try {
               // $VF: monitorexit
               throw var1;
            } catch (Throwable var26) {
               var10000 = var26;
               boolean var32 = false;
               continue;
            }
         }
      } else {
         return false;
      }
   }

   public abstract int getIntBE(byte[] var1, int var2);

   public abstract int getIntLE(byte[] var1, int var2);

   public abstract int getIntLE(char[] var1, int var2);

   public abstract long getLongBE(byte[] var1, int var2);

   public abstract long getLongLE(byte[] var1, int var2);

   private static class SafeImpl extends PrimitiveArrayUtils {
      private SafeImpl() {
      }

      @Override
      public int getIntBE(byte[] var1, int var2) {
         byte var4 = var1[var2 + 3];
         byte var3 = var1[var2 + 2];
         byte var5 = var1[var2 + 1];
         return var1[var2] << 24 | var4 & 0xFF | (var3 & 0xFF) << 8 | (var5 & 0xFF) << 16;
      }

      @Override
      public int getIntLE(byte[] var1, int var2) {
         byte var5 = var1[var2];
         byte var4 = var1[var2 + 1];
         byte var3 = var1[var2 + 2];
         return var1[var2 + 3] << 24 | var5 & 0xFF | (var4 & 0xFF) << 8 | (var3 & 0xFF) << 16;
      }

      @Override
      public int getIntLE(char[] var1, int var2) {
         char var3 = var1[var2];
         return (var1[var2 + 1] & 65535) << 16 | var3 & 65535;
      }

      @Override
      public long getLongBE(byte[] var1, int var2) {
         long var7 = (long)(var1[var2 + 7] & 255 | (var1[var2 + 6] & 255) << 8 | (var1[var2 + 5] & 255) << 16);
         long var3 = (long)var1[var2 + 4];
         long var9 = (long)var1[var2 + 3];
         long var11 = (long)var1[var2 + 2];
         long var5 = (long)var1[var2 + 1];
         return (long)var1[var2] << 56 | var7 | (var3 & 255L) << 24 | (var9 & 255L) << 32 | (var11 & 255L) << 40 | (var5 & 255L) << 48;
      }

      @Override
      public long getLongLE(byte[] var1, int var2) {
         long var11 = (long)(var1[var2] & 255 | (var1[var2 + 1] & 255) << 8 | (var1[var2 + 2] & 255) << 16);
         long var3 = (long)var1[var2 + 3];
         long var5 = (long)var1[var2 + 4];
         long var7 = (long)var1[var2 + 5];
         long var9 = (long)var1[var2 + 6];
         return (long)var1[var2 + 7] << 56 | var11 | (var3 & 255L) << 24 | (var5 & 255L) << 32 | (var7 & 255L) << 40 | (var9 & 255L) << 48;
      }
   }

   private static class UnsafeImpl extends PrimitiveArrayUtils {
      private static final boolean BIG_ENDIAN = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
      private static final long BYTE_ARRAY_OFFSET;
      private static final long CHAR_ARRAY_OFFSET;
      private static final boolean UNALIGNED;
      private static final Unsafe UNSAFE;

      static {
         boolean var0 = initUnaligned();
         UNALIGNED = var0;
         if (var0) {
            Unsafe var1 = initUnsafe();
            UNSAFE = var1;
            if (var1 != null) {
               BYTE_ARRAY_OFFSET = (long)var1.arrayBaseOffset(byte[].class);
               CHAR_ARRAY_OFFSET = (long)var1.arrayBaseOffset(char[].class);
            } else {
               BYTE_ARRAY_OFFSET = 0L;
               CHAR_ARRAY_OFFSET = 0L;
            }
         } else {
            UNSAFE = null;
            BYTE_ARRAY_OFFSET = 0L;
            CHAR_ARRAY_OFFSET = 0L;
         }
      }

      private UnsafeImpl() {
      }

      private static boolean guessUnalignedFromOsArch() {
         String var1 = System.getProperty("os.arch");
         boolean var0;
         if (var1 != null && var1.matches("^(i[3-6]86|x86(_64)?|x64|amd64)$")) {
            var0 = true;
         } else {
            var0 = false;
         }

         return var0;
      }

      private static boolean initUnaligned() {
         String var2 = System.getProperty("java.vendor");
         boolean var0;
         if (var2 != null && var2.contains("Android")) {
            var0 = true;
         } else {
            var0 = false;
         }

         if (var0) {
            return guessUnalignedFromOsArch();
         } else {
            try {
               Method var5 = Class.forName("java.nio.Bits", false, ClassLoader.getSystemClassLoader()).getDeclaredMethod("unaligned");
               var5.setAccessible(true);
               return Boolean.TRUE.equals(var5.invoke(null));
            } finally {
               ;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      // $VF: Could not inline inconsistent finally blocks
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      private static Unsafe initUnsafe() {
         Field var3;
         label339: {
            try {
               try {
                  var3 = Unsafe.class.getDeclaredField("theUnsafe");
                  break label339;
               } catch (NoSuchElementException var66) {
               }
            } catch (Throwable var67) {
               boolean var10001 = false;
               return null;
            }

            try {
               var3 = Unsafe.class.getDeclaredField("THE_ONE");
            } catch (Throwable var63) {
               boolean var69 = false;
               return null;
            }
         }

         int var0;
         try {
            var3.setAccessible(true);
            var68 = (Unsafe)var3.get(null);
            long var1 = (long)var68.arrayBaseOffset(byte[].class);
            var0 = var68.getInt(new byte[]{-54, -2, -70, -66}, var1);
         } catch (Throwable var62) {
            boolean var70 = false;
            return null;
         }

         if (var0 == -889275714) {
            try {
               if (BIG_ENDIAN) {
                  return var68;
               }
            } catch (Throwable var64) {
               boolean var73 = false;
               return null;
            }

            try {
               System.err.println("Big endian confusion");
            } catch (Throwable var60) {
               boolean var74 = false;
               return null;
            }
         } else if (var0 == -1095041334) {
            try {
               if (!BIG_ENDIAN) {
                  return var68;
               }
            } catch (Throwable var65) {
               boolean var71 = false;
               return null;
            }

            try {
               System.err.println("Little endian confusion");
            } catch (Throwable var61) {
               boolean var72 = false;
               return null;
            }
         }

         return null;
      }

      @Override
      public int getIntBE(byte[] var1, int var2) {
         var2 = UNSAFE.getInt(var1, BYTE_ARRAY_OFFSET + (long)var2);
         return BIG_ENDIAN ? var2 : Integer.reverseBytes(var2);
      }

      @Override
      public int getIntLE(byte[] var1, int var2) {
         int var3 = UNSAFE.getInt(var1, BYTE_ARRAY_OFFSET + (long)var2);
         var2 = var3;
         if (BIG_ENDIAN) {
            var2 = Integer.reverseBytes(var3);
         }

         return var2;
      }

      @Override
      public int getIntLE(char[] var1, int var2) {
         int var3 = UNSAFE.getInt(var1, CHAR_ARRAY_OFFSET + (long)(var2 << 2));
         var2 = var3;
         if (BIG_ENDIAN) {
            var2 = Integer.reverseBytes(var3);
         }

         return var2;
      }

      @Override
      public long getLongBE(byte[] var1, int var2) {
         long var3 = UNSAFE.getLong(var1, BYTE_ARRAY_OFFSET + (long)var2);
         return BIG_ENDIAN ? var3 : Long.reverseBytes(var3);
      }

      @Override
      public long getLongLE(byte[] var1, int var2) {
         long var5 = UNSAFE.getLong(var1, BYTE_ARRAY_OFFSET + (long)var2);
         long var3 = var5;
         if (BIG_ENDIAN) {
            var3 = Long.reverseBytes(var5);
         }

         return var3;
      }
   }
}
