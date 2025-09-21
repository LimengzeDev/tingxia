package com.google.android.gms.common.util;

import com.google.android.gms.common.internal.Objects;
import java.lang.reflect.Array;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;

public final class ArrayUtils {
   private ArrayUtils() {
   }

   public static <T> T[] concat(T[]... var0) {
      if (var0.length == 0) {
         return (T[])((Object[])Array.newInstance(var0.getClass(), 0));
      } else {
         int var2 = 0;

         int var1;
         for (var1 = 0; var2 < var0.length; var2++) {
            var1 += var0[var2].length;
         }

         Object[] var4 = Arrays.copyOf(var0[0], var1);

         for (Object[] var5 : var0[0]) {
            int var3 = var5.length;
            System.arraycopy(var5, 0, var4, var2, var3);
            var2 += var3;
         }

         return (T[])var4;
      }
   }

   public static byte[] concatByteArrays(byte[]... var0) {
      if (var0.length == 0) {
         return new byte[0];
      } else {
         int var1 = 0;

         int var2;
         for (var2 = 0; var1 < var0.length; var1++) {
            var2 += var0[var1].length;
         }

         byte[] var4 = Arrays.copyOf(var0[0], var2);

         for (byte[] var5 : var0[0]) {
            int var3 = var5.length;
            System.arraycopy(var5, 0, var4, var2, var3);
            var2 += var3;
         }

         return var4;
      }
   }

   public static boolean contains(int[] var0, int var1) {
      if (var0 == null) {
         return false;
      } else {
         int var3 = var0.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (var0[var2] == var1) {
               return true;
            }
         }

         return false;
      }
   }

   public static <T> boolean contains(T[] var0, T var1) {
      int var2;
      if (var0 != null) {
         var2 = var0.length;
      } else {
         var2 = 0;
      }

      for (int var3 = 0; var3 < var2; var3++) {
         if (Objects.equal(var0[var3], var1)) {
            if (var3 >= 0) {
               return true;
            }
            break;
         }
      }

      return false;
   }

   public static <T> ArrayList<T> newArrayList() {
      return new ArrayList<>();
   }

   public static <T> T[] removeAll(T[] var0, T... var1) {
      Object var6 = null;
      if (var0 == null) {
         return null;
      } else {
         if (var1 != null) {
            int var2 = var1.length;
            if (var2 != 0) {
               Class var7 = var1.getClass().getComponentType();
               int var5 = var0.length;
               Object[] var15 = (Object[])Array.newInstance(var7, var5);
               int var3 = 0;
               int var4;
               if (var2 == 1) {
                  var3 = 0;
                  var2 = 0;

                  while (true) {
                     var4 = var2;
                     if (var3 >= var5) {
                        break;
                     }

                     Object var8 = var0[var3];
                     var4 = var2;
                     if (!Objects.equal(var1[0], var8)) {
                        var15[var2] = var8;
                        var4 = var2 + 1;
                     }

                     var3++;
                     var2 = var4;
                  }
               } else {
                  var2 = 0;

                  while (var3 < var5) {
                     Object var16 = var0[var3];
                     var4 = var2;
                     if (!contains(var1, var16)) {
                        var15[var2] = var16;
                        var4 = var2 + 1;
                     }

                     var3++;
                     var2 = var4;
                  }

                  var4 = var2;
               }

               if (var15 == null) {
                  var0 = (Object[])var6;
               } else {
                  if (var4 != var15.length) {
                     return (T[])Arrays.copyOf(var15, var4);
                  }

                  var0 = var15;
               }

               return (T[])var0;
            }
         }

         return (T[])Arrays.copyOf(var0, var0.length);
      }
   }

   public static <T> ArrayList<T> toArrayList(T[] var0) {
      int var2 = var0.length;
      ArrayList var3 = new ArrayList(var2);

      for (int var1 = 0; var1 < var2; var1++) {
         var3.add(var0[var1]);
      }

      return var3;
   }

   public static int[] toPrimitiveArray(Collection<Integer> var0) {
      int var1 = 0;
      if (var0 != null && var0.size() != 0) {
         int[] var2 = new int[var0.size()];

         for (Iterator var3 = var0.iterator(); var3.hasNext(); var1++) {
            var2[var1] = (Integer)var3.next();
         }

         return var2;
      } else {
         return new int[0];
      }
   }

   public static Integer[] toWrapperArray(int[] var0) {
      if (var0 == null) {
         return null;
      } else {
         int var2 = var0.length;
         Integer[] var3 = new Integer[var2];

         for (int var1 = 0; var1 < var2; var1++) {
            var3[var1] = var0[var1];
         }

         return var3;
      }
   }

   public static void writeArray(StringBuilder var0, double[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var2 != 0) {
            var0.append(",");
         }

         var0.append(Double.toString(var1[var2]));
      }
   }

   public static void writeArray(StringBuilder var0, float[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var2 != 0) {
            var0.append(",");
         }

         var0.append(Float.toString(var1[var2]));
      }
   }

   public static void writeArray(StringBuilder var0, int[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var2 != 0) {
            var0.append(",");
         }

         var0.append(Integer.toString(var1[var2]));
      }
   }

   public static void writeArray(StringBuilder var0, long[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var2 != 0) {
            var0.append(",");
         }

         var0.append(Long.toString(var1[var2]));
      }
   }

   public static <T> void writeArray(StringBuilder var0, T[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var2 != 0) {
            var0.append(",");
         }

         var0.append(var1[var2]);
      }
   }

   public static void writeArray(StringBuilder var0, boolean[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var2 != 0) {
            var0.append(",");
         }

         var0.append(Boolean.toString(var1[var2]));
      }
   }

   public static void writeStringArray(StringBuilder var0, String[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var2 != 0) {
            var0.append(",");
         }

         var0.append("\"");
         var0.append(var1[var2]);
         var0.append("\"");
      }
   }
}
