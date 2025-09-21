package kotlin.collections

import java.util.ArrayList
import java.util.Arrays
import kotlin.collections.unsigned.UArraysKt

// $VF: Class flags could not be determined
internal class ArraysKt__ArraysKt : ArraysKt__ArraysJVMKt {
   open fun ArraysKt__ArraysKt() {
   }

   @JvmStatic
   internal fun <T> Array<out T>?.contentDeepEqualsImpl(other: Array<out T>?): Boolean {
      if (var0 === var1) {
         return true;
      } else if (var0 != null && var1 != null && var0.length == var1.length) {
         var var3: Int = var0.length;

         for (int var2 = 0; var2 < var3; var2++) {
            var var4: Any = var0[var2];
            var var5: Any = var1[var2];
            if (var4 != var1[var2]) {
               if (var4 == null || var5 == null) {
                  return false;
               }

               if (var4 is Object[] && var5 is Object[]) {
                  if (!ArraysKt.contentDeepEquals(var4 as Object[], var5 as Object[])) {
                     return false;
                  }
               } else if (var4 is byte[] && var5 is byte[]) {
                  if (!Arrays.equals(var4 as byte[], var5 as byte[])) {
                     return false;
                  }
               } else if (var4 is short[] && var5 is short[]) {
                  if (!Arrays.equals(var4 as short[], var5 as short[])) {
                     return false;
                  }
               } else if (var4 is int[] && var5 is int[]) {
                  if (!Arrays.equals(var4 as int[], var5 as int[])) {
                     return false;
                  }
               } else if (var4 is long[] && var5 is long[]) {
                  if (!Arrays.equals(var4 as long[], var5 as long[])) {
                     return false;
                  }
               } else if (var4 is float[] && var5 is float[]) {
                  if (!Arrays.equals(var4 as float[], var5 as float[])) {
                     return false;
                  }
               } else if (var4 is double[] && var5 is double[]) {
                  if (!Arrays.equals(var4 as double[], var5 as double[])) {
                     return false;
                  }
               } else if (var4 is char[] && var5 is char[]) {
                  if (!Arrays.equals(var4 as char[], var5 as char[])) {
                     return false;
                  }
               } else if (var4 is boolean[] && var5 is boolean[]) {
                  if (!Arrays.equals(var4 as boolean[], var5 as boolean[])) {
                     return false;
                  }
               } else if (var4 is UByteArray && var5 is UByteArray) {
                  if (!UArraysKt.contentEquals-kV0jMPg((var4 as UByteArray).unbox-impl(), (var5 as UByteArray).unbox-impl())) {
                     return false;
                  }
               } else if (var4 is UShortArray && var5 is UShortArray) {
                  if (!UArraysKt.contentEquals-FGO6Aew((var4 as UShortArray).unbox-impl(), (var5 as UShortArray).unbox-impl())) {
                     return false;
                  }
               } else if (var4 is UIntArray && var5 is UIntArray) {
                  if (!UArraysKt.contentEquals-KJPZfPQ((var4 as UIntArray).unbox-impl(), (var5 as UIntArray).unbox-impl())) {
                     return false;
                  }
               } else if (var4 is ULongArray && var5 is ULongArray) {
                  if (!UArraysKt.contentEquals-lec5QzE((var4 as ULongArray).unbox-impl(), (var5 as ULongArray).unbox-impl())) {
                     return false;
                  }
               } else if (!(var4 == var5)) {
                  return false;
               }
            }
         }

         return true;
      } else {
         return false;
      }
   }

   @JvmStatic
   internal fun <T> Array<out T>?.contentDeepToStringImpl(): String {
      if (var0 == null) {
         return "null";
      } else {
         var var1: StringBuilder = new StringBuilder(RangesKt.coerceAtMost(var0.length, 429496729) * 5 + 2);
         contentDeepToStringInternal$ArraysKt__ArraysKt(var0, var1, new ArrayList<>());
         var var2: java.lang.String = var1.toString();
         return var2;
      }
   }

   @JvmStatic
   private fun <T> Array<out T>.contentDeepToStringInternal(result: StringBuilder, processed: MutableList<Array<*>>) {
      if (var2.contains(var0)) {
         var1.append("[...]");
      } else {
         var2.add(var0);
         var1.append('[');
         var var3: Int = 0;

         for (int var4 = var0.length; var3 < var4; var3++) {
            if (var3 != 0) {
               var1.append(", ");
            }

            var var10: Any = var0[var3];
            if (var0[var3] == null) {
               var1.append("null");
            } else if (var10 is Object[]) {
               contentDeepToStringInternal$ArraysKt__ArraysKt(var10 as Object[], var1, var2);
            } else if (var10 is byte[]) {
               var var6: java.lang.String = Arrays.toString(var10 as byte[]);
               var1.append(var6);
            } else if (var10 is short[]) {
               var var11: java.lang.String = Arrays.toString(var10 as short[]);
               var1.append(var11);
            } else if (var10 is int[]) {
               var var12: java.lang.String = Arrays.toString(var10 as int[]);
               var1.append(var12);
            } else if (var10 is long[]) {
               var var13: java.lang.String = Arrays.toString(var10 as long[]);
               var1.append(var13);
            } else if (var10 is float[]) {
               var var14: java.lang.String = Arrays.toString(var10 as float[]);
               var1.append(var14);
            } else if (var10 is double[]) {
               var var15: java.lang.String = Arrays.toString(var10 as double[]);
               var1.append(var15);
            } else if (var10 is char[]) {
               var var16: java.lang.String = Arrays.toString(var10 as char[]);
               var1.append(var16);
            } else if (var10 is boolean[]) {
               var var17: java.lang.String = Arrays.toString(var10 as boolean[]);
               var1.append(var17);
            } else {
               var var5: Boolean = var10 is UByteArray;
               var var18: ByteArray = null;
               if (var5) {
                  var var22: UByteArray = var10 as UByteArray;
                  if (var10 as UByteArray != null) {
                     var18 = var22.unbox-impl();
                  }

                  var1.append(UArraysKt.contentToString-2csIQuQ(var18));
               } else if (var10 is UShortArray) {
                  var var23: UShortArray = var10 as UShortArray;
                  var var19: ShortArray = null;
                  if (var23 != null) {
                     var19 = var23.unbox-impl();
                  }

                  var1.append(UArraysKt.contentToString-d-6D3K8(var19));
               } else if (var10 is UIntArray) {
                  var var25: UIntArray = var10 as UIntArray;
                  var var20: IntArray = null;
                  if (var25 != null) {
                     var20 = var25.unbox-impl();
                  }

                  var1.append(UArraysKt.contentToString-XUkPCBk(var20));
               } else if (var10 is ULongArray) {
                  var var24: ULongArray = var10 as ULongArray;
                  var var21: LongArray = null;
                  if (var24 != null) {
                     var21 = var24.unbox-impl();
                  }

                  var1.append(UArraysKt.contentToString-uLth9ew(var21));
               } else {
                  var1.append(var10.toString());
               }
            }
         }

         var1.append(']');
         var2.remove(CollectionsKt.getLastIndex(var2));
      }
   }

   @JvmStatic
   public fun <T> Array<out Array<out T>>.flatten(): List<T> {
      var var6: Array<Any> = var0 as Object[];
      var var4: Int = (var0 as Object[]).length;
      var var1: Int = 0;

      var var2: Int;
      for (var2 = 0; var1 < var4; var1++) {
         var2 += (var6[var1] as Object[]).length;
      }

      var var5: ArrayList = new ArrayList(var2);
      var2 = var6.length;

      for (int var7 = 0; var7 < var2; var7++) {
         CollectionsKt.addAll(var5, var0[var7]);
      }

      return var5;
   }

   @JvmStatic
   public inline fun <C, R> C.ifEmpty(defaultValue: () -> R): R where C : Array<*>, C : R {
      var var2: Boolean;
      if (((Object[])var0).length == 0) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var0 = var1.invoke();
      }

      return (R)var0;
   }

   @JvmStatic
   public inline fun Array<*>?.isNullOrEmpty(): Boolean {
      contract {
         returns(false) implies (this != null)
      }

      if (var0 != null) {
         var var1: Boolean;
         if (var0.length == 0) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (!var1) {
            return false;
         }
      }

      return true;
   }

   @JvmStatic
   public fun <T, R> Array<out Pair<T, R>>.unzip(): Pair<List<T>, List<R>> {
      var var3: ArrayList = new ArrayList(var0.length);
      var var4: ArrayList = new ArrayList(var0.length);
      var var2: Int = var0.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var var5: Pair = var0[var1];
         var3.add(var0[var1].getFirst());
         var4.add(var5.getSecond());
      }

      return TuplesKt.to(var3, var4);
   }
}
