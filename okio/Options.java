package okio

import java.util.ArrayList
import java.util.Arrays
import java.util.Objects
import java.util.RandomAccess

class Options private constructor(vararg byteStrings: Any, trie: IntArray) : AbstractList<ByteString>, RandomAccess {
   @JvmStatic
   public Options.Companion Companion = new Options.Companion(null);
   private ByteString[] byteStrings;

   internal final val byteStrings: Array<out ByteString>
   public open val size: Int
      public open get() {
         return this.byteStrings.length;
      }

   internal final val trie: IntArray

   init {
      this.byteStrings = var1;
      this.trie = var2;
   }

   @JvmStatic
   fun of(vararg var0: ByteString): Options {
      return Companion.of(var0);
   }

   public open operator fun get(index: Int): ByteString {
      return this.byteStrings[var1];
   }

   companion object Companion private constructor() {
      private final val intCount: Long
         private final get() {
            return var1.size() / (long)4;
         }



      private fun buildTrieRecursive(
         nodeOffset: Long,
         node: Buffer,
         byteStringOffset: Int,
         byteStrings: List<ByteString>,
         fromIndex: Int,
         toIndex: Int,
         indexes: List<Int>
      ) {
         var var9: Int = var4;
         var var17: Boolean;
         if (var6 < var7) {
            var17 = 1;
         } else {
            var17 = 0;
         }

         if (!var17) {
            throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
         } else {
            for (int var18 = var6; var18 < var7; var18++) {
               var var10: Boolean;
               if ((var5.get(var18) as ByteString).size() >= var9) {
                  var10 = true;
               } else {
                  var10 = false;
               }

               if (!var10) {
                  throw (new IllegalArgumentException("Failed requirement.".toString())) as java.lang.Throwable;
               }
            }

            var var13: ByteString = var5.get(var6) as ByteString;
            var var14: ByteString = var5.get(var7 - 1) as ByteString;
            if (var9 == var13.size()) {
               var var26: Int = (var8.get(var6) as java.lang.Number).intValue();
               var17 = var6 + 1;
               var13 = var5.get(var6 + 1) as ByteString;
               var6 = var26;
            } else {
               var17 = var6;
               var6 = -1;
            }

            if (var13.getByte(var9) != var14.getByte(var9)) {
               var var11: Int = var17 + 1;
               var var12: Int = 1;

               while (var11 < var7) {
                  var var27: Int = var12;
                  if ((var5.get(var11 - 1) as ByteString).getByte(var9) != (var5.get(var11) as ByteString).getByte(var9)) {
                     var27 = var12 + 1;
                  }

                  var11++;
                  var12 = var27;
               }

               var var36: Options.Companion = this;
               var1 = var1 + this.getIntCount(var3) + (long)2 + (long)(var12 * 2);
               var3.writeInt(var12);
               var3.writeInt(var6);

               for (int var22 = var17; var22 < var7; var22++) {
                  var var28: Byte = (var5.get(var22) as ByteString).getByte(var9);
                  if (var22 == var17 || var28 != (var5.get(var22 - 1) as ByteString).getByte(var9)) {
                     var3.writeInt(var28 and 255);
                  }
               }

               var var34: Buffer = new Buffer();
               var6 = var17;

               while (var6 < var7) {
                  var var31: Byte = (var5.get(var6) as ByteString).getByte(var9);
                  var var29: Int = var6 + 1;
                  var17 = var6 + 1;

                  while (true) {
                     if (var17 >= var7) {
                        var17 = var7;
                        break;
                     }

                     if (var31 != (var5.get(var17) as ByteString).getByte(var9)) {
                        break;
                     }

                     var17++;
                  }

                  if (var29 == var17 && var9 + 1 == (var5.get(var6) as ByteString).size()) {
                     var3.writeInt((var8.get(var6) as java.lang.Number).intValue());
                  } else {
                     var3.writeInt((int)(var1 + var36.getIntCount(var34)) * -1);
                     var36.buildTrieRecursive(var1, var34, var9 + 1, var5, var6, var17, var8);
                  }

                  var6 = var17;
               }

               var3.writeAll(var34);
            } else {
               var var33: Int = Math.min(var13.size(), var14.size());
               var var30: Int = var9;

               var var32: Int;
               for (var32 = 0; var30 < var33 && var13.getByte(var30) == var14.getByte(var30); var30++) {
                  var32++;
               }

               var var37: Options.Companion = this;
               var1 = 1L + var1 + this.getIntCount(var3) + (long)2 + (long)var32;
               var3.writeInt(-var32);
               var3.writeInt(var6);

               for (var6 = var9 + var32; var9 < var6; var9++) {
                  var3.writeInt(var13.getByte(var9) and 255);
               }

               if (var17 + 1 == var7) {
                  var var25: Boolean;
                  if (var6 == (var5.get(var17) as ByteString).size()) {
                     var25 = true;
                  } else {
                     var25 = false;
                  }

                  if (!var25) {
                     throw (new IllegalStateException("Check failed.".toString())) as java.lang.Throwable;
                  }

                  var3.writeInt((var8.get(var17) as java.lang.Number).intValue());
               } else {
                  var var35: Buffer = new Buffer();
                  var3.writeInt((int)(var37.getIntCount(var35) + var1) * -1);
                  var37.buildTrieRecursive(var1, var35, var6, var5, var17, var7, var8);
                  var3.writeAll(var35);
               }
            }
         }
      }

      public fun of(vararg byteStrings: ByteString): Options {
         var var13: Boolean;
         if (var1.length == 0) {
            var13 = 1;
         } else {
            var13 = 0;
         }

         if (var13) {
            return new Options(new ByteString[0], new int[]{0, -1}, null);
         } else {
            var var7: java.util.List = ArraysKt.toMutableList(var1);
            CollectionsKt.sort(var7);
            var var8: java.util.Collection = new ArrayList(var1.length);
            var var3: Int = var1.length;

            for (int var14 = 0; var14 < var3; var14++) {
               var var9: ByteString = var1[var14];
               var8.add(-1);
            }

            var var23: Array<Any> = (var8 as java.util.List).toArray(new Integer[0]);
            Objects.requireNonNull(var23, "null cannot be cast to non-null type kotlin.Array<T>");
            var var25: java.util.List = CollectionsKt.mutableListOf(Arrays.copyOf(var23 as Integer[], (var23 as Integer[]).length) as Integer[]);
            var var4: Int = var1.length;
            var3 = 0;

            for (int var15 = 0; var3 < var4; var15++) {
               var25.set(CollectionsKt.binarySearch$default(var7, var1[var3], 0, 0, 6, null), var15);
               var3++;
            }

            if ((var7.get(0) as ByteString).size() > 0) {
               var13 = (boolean)1;
            } else {
               var13 = (boolean)0;
            }

            if (!var13) {
               throw (new IllegalArgumentException("the empty byte string is not a supported option".toString())) as java.lang.Throwable;
            } else {
               var3 = 0;

               while (var3 < var7.size()) {
                  var var10: ByteString = var7.get(var3) as ByteString;
                  var13 = var3 + 1;
                  var4 = var3 + 1;

                  while (var4 < var7.size()) {
                     var var26: ByteString = var7.get(var4) as ByteString;
                     if (!var26.startsWith(var10)) {
                        break;
                     }

                     var var5: Boolean;
                     if (var26.size() != var10.size()) {
                        var5 = true;
                     } else {
                        var5 = false;
                     }

                     if (!var5) {
                        var var11: StringBuilder = new StringBuilder();
                        var11.append("duplicate option: ");
                        var11.append(var26);
                        throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
                     }

                     if ((var25.get(var4) as java.lang.Number).intValue() > (var25.get(var3) as java.lang.Number).intValue()) {
                        var7.remove(var4);
                        var25.remove(var4);
                     } else {
                        var4++;
                     }
                  }

                  var3 = var13;
               }

               var var27: Buffer = new Buffer();
               var var28: Options.Companion = this;
               buildTrieRecursive$default(this, 0L, var27, 0, var7, 0, 0, var25, 53, null);
               var var22: IntArray = new int[(int)var28.getIntCount(var27)];

               for (int var18 = 0; !var27.exhausted(); var18++) {
                  var22[var18] = var27.readInt();
               }

               var var12: Array<Any> = Arrays.copyOf(var1, var1.length);
               return new Options(var12 as ByteString[], var22, null);
            }
         }
      }
   }
}
