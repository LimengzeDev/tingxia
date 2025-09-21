package com.google.common.primitives;

import com.google.common.base.Preconditions;
import java.lang.reflect.Field;
import java.nio.ByteOrder;
import java.security.AccessController;
import java.security.PrivilegedActionException;
import java.security.PrivilegedExceptionAction;
import java.util.Arrays;
import java.util.Comparator;
import sun.misc.Unsafe;

@ElementTypesAreNonnullByDefault
public final class UnsignedBytes {
   public static final byte MAX_POWER_OF_TWO = -128;
   public static final byte MAX_VALUE = -1;
   private static final int UNSIGNED_MASK = 255;

   private UnsignedBytes() {
   }

   public static byte checkedCast(long var0) {
      boolean var2;
      if (var0 >> 8 == 0L) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "out of range: %s", var0);
      return (byte)((int)var0);
   }

   public static int compare(byte var0, byte var1) {
      return toInt(var0) - toInt(var1);
   }

   private static byte flip(byte var0) {
      return (byte)(var0 ^ 128);
   }

   public static String join(String var0, byte... var1) {
      Preconditions.checkNotNull(var0);
      if (var1.length == 0) {
         return "";
      } else {
         StringBuilder var3 = new StringBuilder(var1.length * (var0.length() + 3));
         var3.append(toInt(var1[0]));

         for (int var2 = 1; var2 < var1.length; var2++) {
            var3.append(var0);
            var3.append(toString(var1[var2]));
         }

         return var3.toString();
      }
   }

   public static Comparator<byte[]> lexicographicalComparator() {
      return UnsignedBytes.LexicographicalComparatorHolder.BEST_COMPARATOR;
   }

   static Comparator<byte[]> lexicographicalComparatorJavaImpl() {
      return UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator.INSTANCE;
   }

   public static byte max(byte... var0) {
      int var2 = var0.length;
      int var1 = 1;
      boolean var5;
      if (var2 > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);
      var2 = toInt(var0[0]);

      while (var1 < var0.length) {
         int var4 = toInt(var0[var1]);
         int var3 = var2;
         if (var4 > var2) {
            var3 = var4;
         }

         var1++;
         var2 = var3;
      }

      return (byte)var2;
   }

   public static byte min(byte... var0) {
      int var2 = var0.length;
      int var1 = 1;
      boolean var5;
      if (var2 > 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      Preconditions.checkArgument(var5);
      int var3 = toInt(var0[0]);

      while (var1 < var0.length) {
         int var4 = toInt(var0[var1]);
         var2 = var3;
         if (var4 < var3) {
            var2 = var4;
         }

         var1++;
         var3 = var2;
      }

      return (byte)var3;
   }

   public static byte parseUnsignedByte(String var0) {
      return parseUnsignedByte(var0, 10);
   }

   public static byte parseUnsignedByte(String var0, int var1) {
      var1 = Integer.parseInt(Preconditions.checkNotNull(var0), var1);
      if (var1 >> 8 == 0) {
         return (byte)var1;
      } else {
         StringBuilder var2 = new StringBuilder(25);
         var2.append("out of range: ");
         var2.append(var1);
         throw new NumberFormatException(var2.toString());
      }
   }

   public static byte saturatedCast(long var0) {
      if (var0 > (long)toInt((byte)-1)) {
         return -1;
      } else {
         return var0 < 0L ? 0 : (byte)((int)var0);
      }
   }

   public static void sort(byte[] var0) {
      Preconditions.checkNotNull(var0);
      sort(var0, 0, var0.length);
   }

   public static void sort(byte[] var0, int var1, int var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkPositionIndexes(var1, var2, var0.length);

      for (int var3 = var1; var3 < var2; var3++) {
         var0[var3] = flip(var0[var3]);
      }

      Arrays.sort(var0, var1, var2);

      while (var1 < var2) {
         var0[var1] = flip(var0[var1]);
         var1++;
      }
   }

   public static void sortDescending(byte[] var0) {
      Preconditions.checkNotNull(var0);
      sortDescending(var0, 0, var0.length);
   }

   public static void sortDescending(byte[] var0, int var1, int var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkPositionIndexes(var1, var2, var0.length);

      for (int var3 = var1; var3 < var2; var3++) {
         var0[var3] = (byte)(var0[var3] ^ 127);
      }

      Arrays.sort(var0, var1, var2);

      while (var1 < var2) {
         var0[var1] = (byte)(var0[var1] ^ 127);
         var1++;
      }
   }

   public static int toInt(byte var0) {
      return var0 & 0xFF;
   }

   public static String toString(byte var0) {
      return toString(var0, 10);
   }

   public static String toString(byte var0, int var1) {
      boolean var2;
      if (var1 >= 2 && var1 <= 36) {
         var2 = true;
      } else {
         var2 = false;
      }

      Preconditions.checkArgument(var2, "radix (%s) must be between Character.MIN_RADIX and Character.MAX_RADIX", var1);
      return Integer.toString(toInt(var0), var1);
   }

   static class LexicographicalComparatorHolder {
      static final Comparator<byte[]> BEST_COMPARATOR = getBestComparator();
      static final String UNSAFE_COMPARATOR_NAME = String.valueOf(UnsignedBytes.LexicographicalComparatorHolder.class.getName()).concat("$UnsafeComparator");

      static Comparator<byte[]> getBestComparator() {
         // $VF: Couldn't be decompiled
         // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
         // java.lang.NullPointerException: Cannot invoke "org.jetbrains.java.decompiler.struct.gen.VarType.isGeneric()" because "newRet" is null
         //   at org.jetbrains.java.decompiler.modules.decompiler.exps.InvocationExprent.getInferredExprType(InvocationExprent.java:634)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.getCastedExprent(ExprProcessor.java:966)
         //   at org.jetbrains.java.decompiler.modules.decompiler.exps.AssignmentExprent.toJava(AssignmentExprent.java:154)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.listToJava(ExprProcessor.java:895)
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.BasicBlockStatement.toJava(BasicBlockStatement.java:90)
         //   at org.jetbrains.java.decompiler.modules.decompiler.ExprProcessor.jmpWrapper(ExprProcessor.java:833)
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.CatchAllStatement.toJava(CatchAllStatement.java:123)
         //   at org.jetbrains.java.decompiler.modules.decompiler.stats.RootStatement.toJava(RootStatement.java:36)
         //   at org.jetbrains.java.decompiler.main.ClassWriter.writeMethod(ClassWriter.java:1283)
         //
         // Bytecode:
         // 00: getstatic com/google/common/primitives/UnsignedBytes$LexicographicalComparatorHolder.UNSAFE_COMPARATOR_NAME Ljava/lang/String;
         // 03: invokestatic java/lang/Class.forName (Ljava/lang/String;)Ljava/lang/Class;
         // 06: invokevirtual java/lang/Class.getEnumConstants ()[Ljava/lang/Object;
         // 09: astore 0
         // 0a: aload 0
         // 0b: invokestatic java/util/Objects.requireNonNull (Ljava/lang/Object;)Ljava/lang/Object;
         // 0e: pop
         // 0f: aload 0
         // 10: checkcast [Ljava/lang/Object;
         // 13: bipush 0
         // 14: aaload
         // 15: checkcast java/util/Comparator
         // 18: astore 0
         // 19: aload 0
         // 1a: areturn
         // 1b: astore 0
         // 1c: invokestatic com/google/common/primitives/UnsignedBytes.lexicographicalComparatorJavaImpl ()Ljava/util/Comparator;
         // 1f: areturn
      }

      static enum PureJavaComparator implements Comparator<byte[]> {
         INSTANCE;
         private static final UnsignedBytes.LexicographicalComparatorHolder.PureJavaComparator[] $VALUES = $values();

         public int compare(byte[] var1, byte[] var2) {
            int var4 = Math.min(var1.length, var2.length);

            for (int var3 = 0; var3 < var4; var3++) {
               int var5 = UnsignedBytes.compare(var1[var3], var2[var3]);
               if (var5 != 0) {
                  return var5;
               }
            }

            return var1.length - var2.length;
         }

         @Override
         public String toString() {
            return "UnsignedBytes.lexicographicalComparator() (pure Java version)";
         }
      }

      static enum UnsafeComparator implements Comparator<byte[]> {
         INSTANCE;

         private static final UnsignedBytes.LexicographicalComparatorHolder.UnsafeComparator[] $VALUES = $values();
         static final boolean BIG_ENDIAN = ByteOrder.nativeOrder().equals(ByteOrder.BIG_ENDIAN);
         static final int BYTE_ARRAY_BASE_OFFSET;
         static final Unsafe theUnsafe;

         static {
            Class<byte[]> var1 = byte[].class;
            Unsafe var2 = getUnsafe();
            theUnsafe = var2;
            int var0 = var2.arrayBaseOffset(var1);
            BYTE_ARRAY_BASE_OFFSET = var0;
            if (!"64".equals(System.getProperty("sun.arch.data.model")) || var0 % 8 != 0 || var2.arrayIndexScale(var1) != 1) {
               throw new Error();
            }
         }

         private static Unsafe getUnsafe() {
            try {
               return Unsafe.getUnsafe();
            } catch (SecurityException var2) {
               try {
                  PrivilegedExceptionAction var0 = new PrivilegedExceptionAction<Unsafe>() {
                     public Unsafe run() throws Exception {
                        Class<Unsafe> var4 = Unsafe.class;

                        for (Field var5 : var4.getDeclaredFields()) {
                           var5.setAccessible(true);
                           Object var6 = var5.get(null);
                           if (var4.isInstance(var6)) {
                              return var4.cast(var6);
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

         public int compare(byte[] var1, byte[] var2) {
            int var5 = Math.min(var1.length, var2.length);
            int var3 = 0;

            while (true) {
               int var4 = var3;
               if (var3 >= (var5 & -8)) {
                  while (var4 < var5) {
                     var3 = UnsignedBytes.compare(var1[var4], var2[var4]);
                     if (var3 != 0) {
                        return var3;
                     }

                     var4++;
                  }

                  return var1.length - var2.length;
               }

               Unsafe var10 = theUnsafe;
               var4 = BYTE_ARRAY_BASE_OFFSET;
               long var8 = (long)var4;
               long var6 = (long)var3;
               var8 = var10.getLong(var1, var8 + var6);
               var6 = var10.getLong(var2, (long)var4 + var6);
               if (var8 != var6) {
                  if (BIG_ENDIAN) {
                     return UnsignedLongs.compare(var8, var6);
                  }

                  var3 = Long.numberOfTrailingZeros(var8 ^ var6) & -8;
                  return (int)(var8 >>> var3 & 255L) - (int)(var6 >>> var3 & 255L);
               }

               var3 += 8;
            }
         }

         @Override
         public String toString() {
            return "UnsignedBytes.lexicographicalComparator() (sun.misc.Unsafe version)";
         }
      }
   }
}
