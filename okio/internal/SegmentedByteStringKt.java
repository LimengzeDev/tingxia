package okio.internal

import kotlin.jvm.functions.Function3
import okio.-Util
import okio.Buffer
import okio.ByteString
import okio.Segment
import okio.SegmentedByteString

@JvmSynthetic
fun `access$forEachSegment`(var0: SegmentedByteString, var1: Int, var2: Int, var3: Function3) {
   forEachSegment(var0, var1, var2, var3);
}

internal fun IntArray.binarySearch(value: Int, fromIndex: Int, toIndex: Int): Int {
   var3--;

   while (var2 <= var3) {
      var var4: Int = var2 + var3 ushr 1;
      var var5: Int = var0[var2 + var3 ushr 1];
      if (var0[var2 + var3 ushr 1] < var1) {
         var2 = var4 + 1;
      } else {
         if (var5 <= var1) {
            return var4;
         }

         var3 = var4 - 1;
      }
   }

   return -var2 - 1;
}

internal inline fun SegmentedByteString.commonEquals(other: Any?): Boolean {
   var var2: Boolean = true;
   if (var1 != var0) {
      if (var1 is ByteString && (var1 as ByteString).size() == var0.size() && var0.rangeEquals(0, var1 as ByteString, 0, var0.size())) {
         return true;
      }

      var2 = false;
   }

   return var2;
}

internal inline fun SegmentedByteString.commonGetSize(): Int {
   return var0.getDirectory$okio()[(var0.getSegments$okio() as Object[]).length - 1];
}

internal inline fun SegmentedByteString.commonHashCode(): Int {
   var var1: Int = var0.getHashCode$okio();
   if (var1 != 0) {
      return var1;
   } else {
      var var7: Int = (var0.getSegments$okio() as Object[]).length;
      var var3: Int = 0;
      var var2: Int = 0;
      var var4: Int = 1;

      while (var3 < var7) {
         var var6: Int = var0.getDirectory$okio()[var7 + var3];
         var var5: Int = var0.getDirectory$okio()[var3];
         var var8: ByteArray = var0.getSegments$okio()[var3];

         for (int var9 = var6; var9 < var5 - var2 + var6; var9++) {
            var4 = var4 * 31 + var8[var9];
         }

         var3++;
         var2 = var5;
      }

      var0.setHashCode$okio(var4);
      return var4;
   }
}

internal inline fun SegmentedByteString.commonInternalGet(pos: Int): Byte {
   -Util.checkOffsetAndCount((long)var0.getDirectory$okio()[(var0.getSegments$okio() as Object[]).length - 1], (long)var1, 1L);
   var var3: Int = segment(var0, var1);
   var var2: Int;
   if (var3 == 0) {
      var2 = 0;
   } else {
      var2 = var0.getDirectory$okio()[var3 - 1];
   }

   return var0.getSegments$okio()[var3][var1 - var2 + var0.getDirectory$okio()[(var0.getSegments$okio() as Object[]).length + var3]];
}

internal inline fun SegmentedByteString.commonRangeEquals(offset: Int, other: ByteString, otherOffset: Int, byteCount: Int): Boolean {
   if (var1 >= 0 && var1 <= var0.size() - var4) {
      var var6: Int = var4 + var1;

      for (int var9 = segment(var0, var1); var1 < var6; var9++) {
         var var5: Int;
         if (var9 == 0) {
            var5 = 0;
         } else {
            var5 = var0.getDirectory$okio()[var9 - 1];
         }

         var var8: Int = var0.getDirectory$okio()[var9];
         var var7: Int = var0.getDirectory$okio()[(var0.getSegments$okio() as Object[]).length + var9];
         var8 = Math.min(var6, var8 - var5 + var5) - var1;
         if (!var2.rangeEquals(var3, var0.getSegments$okio()[var9], var7 + (var1 - var5), var8)) {
            return false;
         }

         var3 += var8;
         var1 += var8;
      }

      return true;
   } else {
      return false;
   }
}

internal inline fun SegmentedByteString.commonRangeEquals(offset: Int, other: ByteArray, otherOffset: Int, byteCount: Int): Boolean {
   if (var1 >= 0 && var1 <= var0.size() - var4 && var3 >= 0 && var3 <= var2.length - var4) {
      var var6: Int = var4 + var1;

      for (int var9 = segment(var0, var1); var1 < var6; var9++) {
         var var5: Int;
         if (var9 == 0) {
            var5 = 0;
         } else {
            var5 = var0.getDirectory$okio()[var9 - 1];
         }

         var var8: Int = var0.getDirectory$okio()[var9];
         var var7: Int = var0.getDirectory$okio()[(var0.getSegments$okio() as Object[]).length + var9];
         var8 = Math.min(var6, var8 - var5 + var5) - var1;
         if (!-Util.arrayRangeEquals(var0.getSegments$okio()[var9], var7 + (var1 - var5), var2, var3, var8)) {
            return false;
         }

         var3 += var8;
         var1 += var8;
      }

      return true;
   } else {
      return false;
   }
}

internal inline fun SegmentedByteString.commonSubstring(beginIndex: Int, endIndex: Int): ByteString {
   var var3: Boolean;
   if (var1 >= 0) {
      var3 = 1;
   } else {
      var3 = 0;
   }

   if (var3) {
      if (var2 <= var0.size()) {
         var3 = (boolean)1;
      } else {
         var3 = (boolean)0;
      }

      if (var3) {
         var var6: Int = var2 - var1;
         if (var2 - var1 >= 0) {
            var3 = (boolean)1;
         } else {
            var3 = (boolean)0;
         }

         if (!var3) {
            var var12: StringBuilder = new StringBuilder();
            var12.append("endIndex=");
            var12.append(var2);
            var12.append(" < beginIndex=");
            var12.append(var1);
            throw (new IllegalArgumentException(var12.toString().toString())) as java.lang.Throwable;
         } else if (var1 == 0 && var2 == var0.size()) {
            return var0;
         } else if (var1 == var2) {
            return ByteString.EMPTY;
         } else {
            var var5: Int = segment(var0, var1);
            var var7: Int = segment(var0, var2 - 1);
            var var9: Array<ByteArray> = ArraysKt.copyOfRange((byte[][])(var0.getSegments$okio() as Object[]), var5, var7 + 1);
            var var19: Array<Any> = var9 as Object[];
            var var10: IntArray = new int[(var9 as Object[]).length * 2];
            if (var5 <= var7) {
               var3 = var5;
               var2 = 0;

               while (true) {
                  var10[var2] = Math.min(var0.getDirectory$okio()[var3] - var1, var6);
                  var10[var2 + var19.length] = var0.getDirectory$okio()[(var0.getSegments$okio() as Object[]).length + var3];
                  if (var3 == var7) {
                     break;
                  }

                  var3++;
                  var2++;
               }
            }

            if (var5 == 0) {
               var2 = 0;
            } else {
               var2 = var0.getDirectory$okio()[var5 - 1];
            }

            var10[var19.length] = var10[var19.length] + (var1 - var2);
            return new SegmentedByteString(var9, var10);
         }
      } else {
         var var8: StringBuilder = new StringBuilder();
         var8.append("endIndex=");
         var8.append(var2);
         var8.append(" > length(");
         var8.append(var0.size());
         var8.append(')');
         throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
      }
   } else {
      var var11: StringBuilder = new StringBuilder();
      var11.append("beginIndex=");
      var11.append(var1);
      var11.append(" < 0");
      throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun SegmentedByteString.commonToByteArray(): ByteArray {
   var var8: ByteArray = new byte[var0.size()];
   var var5: Int = (var0.getSegments$okio() as Object[]).length;
   var var2: Int = 0;
   var var3: Int = 0;
   var var1: Int = 0;

   while (var2 < var5) {
      var var6: Int = var0.getDirectory$okio()[var5 + var2];
      var var4: Int = var0.getDirectory$okio()[var2];
      var var7: ByteArray = var0.getSegments$okio()[var2];
      var var9: Int = var4 - var3;
      ArraysKt.copyInto(var7, var8, var1, var6, var6 + (var4 - var3));
      var1 += var9;
      var2++;
      var3 = var4;
   }

   return var8;
}

internal inline fun SegmentedByteString.commonWrite(buffer: Buffer, offset: Int, byteCount: Int) {
   var var5: Int = var3 + var2;

   for (int var10 = segment(var0, var2); var2 < var5; var10++) {
      var var4: Int;
      if (var10 == 0) {
         var4 = 0;
      } else {
         var4 = var0.getDirectory$okio()[var10 - 1];
      }

      var var7: Int = var0.getDirectory$okio()[var10];
      var var6: Int = var0.getDirectory$okio()[(var0.getSegments$okio() as Object[]).length + var10];
      var7 = Math.min(var5, var7 - var4 + var4) - var2;
      var var8: Segment = new Segment(var0.getSegments$okio()[var10], var6 + (var2 - var4), var6 + (var2 - var4) + var7, true, false);
      if (var1.head == null) {
         var8.prev = var8;
         var8.next = var8.prev;
         var1.head = var8.next;
      } else {
         var var9: Segment = var1.head;
         var var13: Segment = var9.prev;
         var13.push(var8);
      }

      var2 += var7;
   }

   var1.setSize$okio(var1.size() + (long)var0.size());
}

private inline fun SegmentedByteString.forEachSegment(beginIndex: Int, endIndex: Int, action: (ByteArray, Int, Int) -> Unit) {
   var var5: Int = segment(var0, var1);
   var var4: Int = var1;

   for (int var8 = var5; var4 < var2; var8++) {
      if (var8 == 0) {
         var5 = 0;
      } else {
         var5 = var0.getDirectory$okio()[var8 - 1];
      }

      var var7: Int = var0.getDirectory$okio()[var8];
      var var6: Int = var0.getDirectory$okio()[(var0.getSegments$okio() as Object[]).length + var8];
      var7 = Math.min(var2, var7 - var5 + var5) - var4;
      var3.invoke(var0.getSegments$okio()[var8], var6 + (var4 - var5), var7);
      var4 += var7;
   }
}

internal inline fun SegmentedByteString.forEachSegment(action: (ByteArray, Int, Int) -> Unit) {
   var var5: Int = (var0.getSegments$okio() as Object[]).length;
   var var2: Int = 0;
   var var3: Int = 0;

   while (var2 < var5) {
      var var6: Int = var0.getDirectory$okio()[var5 + var2];
      var var4: Int = var0.getDirectory$okio()[var2];
      var1.invoke(var0.getSegments$okio()[var2], var6, var4 - var3);
      var2++;
      var3 = var4;
   }
}

internal fun SegmentedByteString.segment(pos: Int): Int {
   var1 = binarySearch(var0.getDirectory$okio(), var1 + 1, 0, (var0.getSegments$okio() as Object[]).length);
   if (var1 < 0) {
      var1 = var1.inv();
   }

   return var1;
}

