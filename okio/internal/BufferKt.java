package okio.internal

import java.io.EOFException
import okio.-Platform
import okio.-Util
import okio.Buffer
import okio.ByteString
import okio.Options
import okio.Segment
import okio.SegmentPool
import okio.SegmentedByteString
import okio.Sink
import okio.Source

internal final val HEX_DIGIT_BYTES: ByteArray = -Platform.asUtf8ToByteArray("0123456789abcdef")
internal const val OVERFLOW_DIGIT_START: Long = -7L
internal const val OVERFLOW_ZONE: Long = -922337203685477580L
internal const val SEGMENTING_THRESHOLD: Int = 4096

internal inline fun Buffer.commonClear() {
   var0.skip(var0.size());
}

internal inline fun Buffer.commonCompleteSegmentByteCount(): Long {
   var var3: Long = var0.size();
   if (var3 == 0L) {
      return 0L;
   } else {
      var var5: Segment = var0.head;
      var var6: Segment = var5.prev;
      var var1: Long = var3;
      if (var6.limit < 8192) {
         var1 = var3;
         if (var6.owner) {
            var1 = var3 - (long)(var6.limit - var6.pos);
         }
      }

      return var1;
   }
}

internal inline fun Buffer.commonCopy(): Buffer {
   var var3: Buffer = new Buffer();
   if (var0.size() == 0L) {
      return var3;
   } else {
      var var2: Segment = var0.head;
      var var4: Segment = var2.sharedCopy();
      var3.head = var4;
      var4.prev = var3.head;
      var4.next = var4.prev;

      for (Segment var1 = var2.next; var1 != var2; var1 = var1.next) {
         var var5: Segment = var4.prev;
         var5.push(var1.sharedCopy());
      }

      var3.setSize$okio(var0.size());
      return var3;
   }
}

internal inline fun Buffer.commonCopyTo(out: Buffer, offset: Long, byteCount: Long): Buffer {
   -Util.checkOffsetAndCount(var0.size(), var2, var4);
   if (var4 == 0L) {
      return var0;
   } else {
      var1.setSize$okio(var1.size() + var4);
      var var10: Segment = var0.head;

      while (true) {
         var var11: Segment = var10;
         var var6: Long = var2;
         var var8: Long = var4;
         if (var2 < (long)(var10.limit - var10.pos)) {
            while (var8 > 0L) {
               var10 = var11.sharedCopy();
               var10.pos += (int)var6;
               var10.limit = Math.min(var10.pos + (int)var8, var10.limit);
               if (var1.head == null) {
                  var10.prev = var10;
                  var10.next = var10.prev;
                  var1.head = var10.next;
               } else {
                  var var12: Segment = var1.head;
                  var var14: Segment = var12.prev;
                  var14.push(var10);
               }

               var8 -= (long)(var10.limit - var10.pos);
               var11 = var11.next;
               var6 = 0L;
            }

            return var0;
         }

         var2 -= (long)(var10.limit - var10.pos);
         var10 = var10.next;
      }
   }
}

internal inline fun Buffer.commonEquals(other: Any?): Boolean {
   if (var0 === var1) {
      return true;
   } else if (var1 !is Buffer) {
      return false;
   } else {
      var var5: Long = var0.size();
      var1 = var1;
      if (var5 != var1.size()) {
         return false;
      } else if (var0.size() == 0L) {
         return true;
      } else {
         var var12: Segment = var0.head;
         var var11: Segment = var1.head;
         var var3: Int = var12.pos;
         var var2: Int = var11.pos;
         var5 = 0L;

         while (var5 < var0.size()) {
            var var9: Long = (long)Math.min(var12.limit - var3, var11.limit - var2);
            var var7: Long = 0L;

            var var4: Int;
            for (var4 = var3; var7 < var9; var2++) {
               if (var12.data[var4] != var11.data[var2]) {
                  return false;
               }

               var7++;
               var4++;
            }

            var var14: Segment = var12;
            var3 = var4;
            if (var4 == var12.limit) {
               var14 = var12.next;
               var3 = var14.pos;
            }

            var12 = var11;
            var4 = var2;
            if (var2 == var11.limit) {
               var12 = var11.next;
               var4 = var12.pos;
            }

            var5 += var9;
            var11 = var12;
            var12 = var14;
            var2 = var4;
         }

         return true;
      }
   }
}

internal inline fun Buffer.commonGet(pos: Long): Byte {
   -Util.checkOffsetAndCount(var0.size(), var1, 1L);
   var var7: Segment = var0.head;
   if (var0.head == null) {
      var var8: Segment = null as Segment;
      return var8.data[(int)((long)var8.pos + var1 + 1L)];
   } else if (var0.size() - var1 < var1) {
      var var9: Long;
      for (var9 = var0.size(); var9 > var1; var9 -= (long)(var7.limit - var7.pos)) {
         var7 = var7.prev;
      }

      return var7.data[(int)((long)var7.pos + var1 - var9)];
   } else {
      var var3: Long = 0L;

      while (true) {
         var var5: Long = (long)(var7.limit - var7.pos) + var3;
         if ((long)(var7.limit - var7.pos) + var3 > var1) {
            return var7.data[(int)((long)var7.pos + var1 - var3)];
         }

         var7 = var7.next;
         var3 = var5;
      }
   }
}

internal inline fun Buffer.commonHashCode(): Int {
   var var5: Segment = var0.head;
   if (var0.head == null) {
      return 0;
   } else {
      var var2: Int = 1;

      var var3: Int;
      var var6: Segment;
      do {
         var var1: Int = var5.pos;
         var var4: Int = var5.limit;

         for (var3 = var2; var1 < var4; var1++) {
            var3 = var3 * 31 + var5.data[var1];
         }

         var6 = var5.next;
         var5 = var6;
         var2 = var3;
      } while (var6 != var0.head);

      return var3;
   }
}

internal inline fun Buffer.commonIndexOf(b: Byte, fromIndex: Long, toIndex: Long): Long {
   var var6: Boolean;
   if (0L <= var2 && var4 >= var2) {
      var6 = true;
   } else {
      var6 = false;
   }

   if (var6) {
      var var8: Long = var4;
      if (var4 > var0.size()) {
         var8 = var0.size();
      }

      if (var2 == var8) {
         return -1L;
      } else {
         var var13: Segment = var0.head;
         if (var0.head == null) {
            var var16: Segment = null as Segment;
            return -1L;
         } else {
            var4 = 0L;
            var var24: Segment = var0.head;
            if (var0.size() - var2 < var2) {
               var4 = var0.size();

               for (var15 = var13; var4 > var2; var4 -= (long)(var15.limit - var15.pos)) {
                  var15 = var15.prev;
               }

               if (var15 != null) {
                  var var23: Long = var2;

                  for (long var17 = var4; var17 < var8; var23 = var17) {
                     var var25: ByteArray = var15.data;
                     var var21: Int = (int)Math.min((long)var15.limit, (long)var15.pos + var8 - var17);

                     for (int var26 = (int)((long)var15.pos + var23 - var17); var26 < var21; var26++) {
                        if (var25[var26] == var1) {
                           return (long)(var26 - var15.pos) + var17;
                        }
                     }

                     var17 += (long)(var15.limit - var15.pos);
                     var15 = var15.next;
                  }
               }

               return -1L;
            } else {
               while (true) {
                  var var22: Long = (long)(var24.limit - var24.pos) + var4;
                  if ((long)(var24.limit - var24.pos) + var4 > var2) {
                     if (var24 != null) {
                        while (var4 < var8) {
                           var var14: ByteArray = var24.data;
                           var var7: Int = (int)Math.min((long)var24.limit, (long)var24.pos + var8 - var4);

                           for (int var20 = (int)((long)var24.pos + var2 - var4); var20 < var7; var20++) {
                              if (var14[var20] == var1) {
                                 return (long)(var20 - var24.pos) + var4;
                              }
                           }

                           var4 += (long)(var24.limit - var24.pos);
                           var24 = var24.next;
                           var2 = var4;
                        }
                     }

                     return -1L;
                  }

                  var24 = var24.next;
                  var4 = var22;
               }
            }
         }
      }
   } else {
      var var12: StringBuilder = new StringBuilder();
      var12.append("size=");
      var12.append(var0.size());
      var12.append(" fromIndex=");
      var12.append(var2);
      var12.append(" toIndex=");
      var12.append(var4);
      throw (new IllegalArgumentException(var12.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonIndexOf(bytes: ByteString, fromIndex: Long): Long {
   var var4: Boolean;
   if (var1.size() > 0) {
      var4 = true;
   } else {
      var4 = false;
   }

   if (var4) {
      var var8: Long = 0L;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         var var15: Segment = var0.head;
         if (var0.head == null) {
            var var19: Segment = null as Segment;
            return -1L;
         } else {
            var var14: Segment = var0.head;
            if (var0.size() - var2 < var2) {
               var8 = var0.size();

               for (var14 = var15; var8 > var2; var8 -= (long)(var14.limit - var14.pos)) {
                  var14 = var14.prev;
               }

               if (var14 == null) {
                  return -1L;
               } else {
                  var var31: ByteArray = var1.internalArray$okio();
                  var var25: Byte = var31[0];
                  var var24: Int = var1.size();

                  for (long var28 = var0.size() - (long)var24 + 1L; var8 < var28; var2 = var8) {
                     var var18: ByteArray = var14.data;
                     var var26: Int = (int)Math.min((long)var14.limit, (long)var14.pos + var28 - var8);

                     for (int var34 = (int)((long)var14.pos + var2 - var8); var34 < var26; var34++) {
                        if (var18[var34] == var25 && rangeEquals(var14, var34 + 1, var31, 1, var24)) {
                           return (long)(var34 - var14.pos) + var8;
                        }
                     }

                     var8 += (long)(var14.limit - var14.pos);
                     var14 = var14.next;
                  }

                  return -1L;
               }
            } else {
               while (true) {
                  var var10: Long = (long)(var14.limit - var14.pos) + var8;
                  if ((long)(var14.limit - var14.pos) + var8 > var2) {
                     if (var14 == null) {
                        return -1L;
                     }

                     var var30: ByteArray = var1.internalArray$okio();
                     var var6: Byte = var30[0];
                     var var5: Int = var1.size();

                     for (long var27 = var0.size() - (long)var5 + 1L; var8 < var27; var2 = var8) {
                        var var17: ByteArray = var14.data;
                        var var7: Int = (int)Math.min((long)var14.limit, (long)var14.pos + var27 - var8);

                        for (int var22 = (int)((long)var14.pos + var2 - var8); var22 < var7; var22++) {
                           if (var17[var22] == var6 && rangeEquals(var14, var22 + 1, var30, 1, var5)) {
                              return (long)(var22 - var14.pos) + var8;
                           }
                        }

                        var8 += (long)(var14.limit - var14.pos);
                        var14 = var14.next;
                     }

                     return -1L;
                  }

                  var14 = var14.next;
                  var8 = var10;
               }
            }
         }
      } else {
         var var16: StringBuilder = new StringBuilder();
         var16.append("fromIndex < 0: ");
         var16.append(var2);
         throw (new IllegalArgumentException(var16.toString().toString())) as java.lang.Throwable;
      }
   } else {
      throw (new IllegalArgumentException("bytes is empty".toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonIndexOfElement(targetBytes: ByteString, fromIndex: Long): Long {
   var var10: Long = 0L;
   var var4: Boolean;
   if (var2 >= 0L) {
      var4 = 1;
   } else {
      var4 = 0;
   }

   if (var4) {
      var var15: Segment = var0.head;
      if (var0.head == null) {
         var var17: Segment = null as Segment;
         return -1L;
      } else {
         label197: {
            var var14: Segment = var0.head;
            if (var0.size() - var2 < var2) {
               var10 = var0.size();

               for (var14 = var15; var10 > var2; var10 -= (long)(var14.limit - var14.pos)) {
                  var14 = var14.prev;
               }

               if (var14 == null) {
                  return -1L;
               }

               if (var1.size() == 2) {
                  var var35: Byte = var1.getByte(0);

                  for (byte var29 = var1.getByte(1); var10 < var0.size(); var2 = var10) {
                     var var40: ByteArray = var14.data;
                     var var26: Int = (int)((long)var14.pos + var2 - var10);

                     for (int var32 = var14.limit; var26 < var32; var26++) {
                        var var36: Byte = var40[var26];
                        var2 = var10;
                        var19 = var14;
                        var4 = var26;
                        if (var36 == var35) {
                           break label197;
                        }

                        if (var36 == var29) {
                           var2 = var10;
                           var19 = var14;
                           var4 = var26;
                           break label197;
                        }
                     }

                     var10 += (long)(var14.limit - var14.pos);
                     var14 = var14.next;
                  }

                  return -1L;
               }

               var var20: ByteArray = var1.internalArray$okio();

               label139:
               while (true) {
                  if (var10 >= var0.size()) {
                     return -1L;
                  }

                  var var39: ByteArray = var14.data;
                  var4 = (int)((long)var14.pos + var2 - var10);

                  for (int var28 = var14.limit; var4 < var28; var4++) {
                     var var34: Byte = var39[var4];
                     var var31: Int = var20.length;

                     for (int var24 = 0; var24 < var31; var24++) {
                        if (var34 == var20[var24]) {
                           break label139;
                        }
                     }
                  }

                  var10 += (long)(var14.limit - var14.pos);
                  var14 = var14.next;
                  var2 = var10;
               }
            } else {
               label159:
               while (true) {
                  var var12: Long = (long)(var14.limit - var14.pos) + var10;
                  if ((long)(var14.limit - var14.pos) + var10 > var2) {
                     if (var14 == null) {
                        return -1L;
                     }

                     if (var1.size() == 2) {
                        var var33: Byte = var1.getByte(0);

                        for (byte var27 = var1.getByte(1); var10 < var0.size(); var2 = var10) {
                           var var38: ByteArray = var14.data;
                           var var23: Int = (int)((long)var14.pos + var2 - var10);

                           for (int var30 = var14.limit; var23 < var30; var23++) {
                              var var9: Byte = var38[var23];
                              var2 = var10;
                              var19 = var14;
                              var4 = var23;
                              if (var9 == var33) {
                                 break label197;
                              }

                              if (var9 == var27) {
                                 var2 = var10;
                                 var19 = var14;
                                 var4 = var23;
                                 break label197;
                              }
                           }

                           var10 += (long)(var14.limit - var14.pos);
                           var14 = var14.next;
                        }

                        return -1L;
                     }

                     for (byte[] var18 = var1.internalArray$okio(); var10 < var0.size(); var2 = var10) {
                        var var37: ByteArray = var14.data;
                        var4 = (int)((long)var14.pos + var2 - var10);

                        for (int var6 = var14.limit; var4 < var6; var4++) {
                           var var8: Byte = var37[var4];
                           var var7: Int = var18.length;

                           for (int var5 = 0; var5 < var7; var5++) {
                              if (var8 == var18[var5]) {
                                 break label159;
                              }
                           }
                        }

                        var10 += (long)(var14.limit - var14.pos);
                        var14 = var14.next;
                     }

                     return -1L;
                  }

                  var14 = var14.next;
                  var10 = var12;
               }
            }

            return (long)(var4 - var14.pos) + var10;
         }

         return (long)(var4 - var19.pos) + var2;
      }
   } else {
      var var16: StringBuilder = new StringBuilder();
      var16.append("fromIndex < 0: ");
      var16.append(var2);
      throw (new IllegalArgumentException(var16.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonRangeEquals(offset: Long, bytes: ByteString, bytesOffset: Int, byteCount: Int): Boolean {
   if (var1 >= 0L && var4 >= 0 && var5 >= 0 && var0.size() - var1 >= (long)var5 && var3.size() - var4 >= var5) {
      for (int var6 = 0; var6 < var5; var6++) {
         if (var0.getByte((long)var6 + var1) != var3.getByte(var4 + var6)) {
            return false;
         }
      }

      return true;
   } else {
      return false;
   }
}

internal inline fun Buffer.commonRead(sink: ByteArray): Int {
   return var0.read(var1, 0, var1.length);
}

internal inline fun Buffer.commonRead(sink: ByteArray, offset: Int, byteCount: Int): Int {
   -Util.checkOffsetAndCount((long)var1.length, (long)var2, (long)var3);
   var var4: Segment = var0.head;
   if (var0.head != null) {
      var3 = Math.min(var3, var0.head.limit - var0.head.pos);
      ArraysKt.copyInto(var4.data, var1, var2, var4.pos, var4.pos + var3);
      var4.pos += var3;
      var0.setSize$okio(var0.size() - (long)var3);
      if (var4.pos == var4.limit) {
         var0.head = var4.pop();
         SegmentPool.recycle(var4);
      }

      return var3;
   } else {
      return -1;
   }
}

internal inline fun Buffer.commonRead(sink: Buffer, byteCount: Long): Long {
   var var4: Boolean;
   if (var2 >= 0L) {
      var4 = true;
   } else {
      var4 = false;
   }

   if (var4) {
      if (var0.size() == 0L) {
         return -1L;
      } else {
         var var5: Long = var2;
         if (var2 > var0.size()) {
            var5 = var0.size();
         }

         var1.write(var0, var5);
         return var5;
      }
   } else {
      var var7: StringBuilder = new StringBuilder();
      var7.append("byteCount < 0: ");
      var7.append(var2);
      throw (new IllegalArgumentException(var7.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadAll(sink: Sink): Long {
   var var2: Long = var0.size();
   if (var2 > 0L) {
      var1.write(var0, var2);
   }

   return var2;
}

internal inline fun Buffer.commonReadByte(): Byte {
   if (var0.size() != 0L) {
      var var6: Segment = var0.head;
      var var4: Int = var6.limit;
      var var2: Int = var6.pos + 1;
      var var1: Byte = var6.data[var6.pos];
      var0.setSize$okio(var0.size() - 1L);
      if (var2 == var4) {
         var0.head = var6.pop();
         SegmentPool.recycle(var6);
      } else {
         var6.pos = var2;
      }

      return var1;
   } else {
      throw (new EOFException()) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadByteArray(): ByteArray {
   return var0.readByteArray(var0.size());
}

internal inline fun Buffer.commonReadByteArray(byteCount: Long): ByteArray {
   var var3: Boolean;
   if (var1 >= 0L && var1 <= (long)Integer.MAX_VALUE) {
      var3 = true;
   } else {
      var3 = false;
   }

   if (var3) {
      if (var0.size() >= var1) {
         var var4: ByteArray = new byte[(int)var1];
         var0.readFully(var4);
         return var4;
      } else {
         throw (new EOFException()) as java.lang.Throwable;
      }
   } else {
      var var5: StringBuilder = new StringBuilder();
      var5.append("byteCount: ");
      var5.append(var1);
      throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadByteString(): ByteString {
   return var0.readByteString(var0.size());
}

internal inline fun Buffer.commonReadByteString(byteCount: Long): ByteString {
   var var3: Boolean;
   if (var1 >= 0L && var1 <= (long)Integer.MAX_VALUE) {
      var3 = true;
   } else {
      var3 = false;
   }

   if (var3) {
      if (var0.size() >= var1) {
         if (var1 >= (long)4096) {
            var var4: ByteString = var0.snapshot((int)var1);
            var0.skip(var1);
            return var4;
         } else {
            return new ByteString(var0.readByteArray(var1));
         }
      } else {
         throw (new EOFException()) as java.lang.Throwable;
      }
   } else {
      var var5: StringBuilder = new StringBuilder();
      var5.append("byteCount: ");
      var5.append(var1);
      throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadDecimalLong(): Long {
   var var9: Long = var0.size();
   var var11: Long = 0L;
   if (var9 == 0L) {
      throw (new EOFException()) as java.lang.Throwable;
   } else {
      var var13: Long = -7L;
      var var7: Int = 0;
      var var6: Int = 0;
      var var2: Boolean = false;

      while (true) {
         var var15: Segment = var0.head;
         var var16: ByteArray = var15.data;
         var var4: Int = var15.pos;
         var var8: Int = var15.limit;
         var var5: Boolean = (boolean)var6;
         var var3: Int = var7;
         var9 = var11;
         var11 = var13;

         while (true) {
            label73: {
               if (var4 < var8) {
                  var var1: Byte = var16[var4];
                  var6 = (byte)48;
                  if (var1 >= (byte)48 && var1 <= (byte)57) {
                     var6 = var6 - var1;
                     if (var9 < -922337203685477580L || var9 == -922337203685477580L && (long)(var6 - var1) < var11) {
                        var var24: Buffer = new Buffer().writeDecimalLong(var9).writeByte(var1);
                        if (!var5) {
                           var24.readByte();
                        }

                        var var18: StringBuilder = new StringBuilder();
                        var18.append("Number too large: ");
                        var18.append(var24.readUtf8());
                        throw (new NumberFormatException(var18.toString())) as java.lang.Throwable;
                     }

                     var9 = var9 * 10L + (long)var6;
                     break label73;
                  }

                  if (var1 == (byte)45 && var3 == 0) {
                     var11--;
                     var5 = true;
                     break label73;
                  }

                  if (var3 == 0) {
                     var var17: StringBuilder = new StringBuilder();
                     var17.append("Expected leading [0-9] or '-' character but was 0x");
                     var17.append(-Util.toHexString(var1));
                     throw (new NumberFormatException(var17.toString())) as java.lang.Throwable;
                  }

                  var2 = true;
               }

               if (var4 == var8) {
                  var0.head = var15.pop();
                  SegmentPool.recycle(var15);
               } else {
                  var15.pos = var4;
               }

               if (!var2) {
                  var13 = var11;
                  var11 = var9;
                  var7 = var3;
                  var6 = var5;
                  if (var0.head != null) {
                     break;
                  }
               }

               var0.setSize$okio(var0.size() - (long)var3);
               if (!var5) {
                  var9 = -var9;
               }

               return var9;
            }

            var4++;
            var3++;
         }
      }
   }
}

internal inline fun Buffer.commonReadFully(sink: Buffer, byteCount: Long) {
   if (var0.size() >= var2) {
      var1.write(var0, var2);
   } else {
      var1.write(var0, var0.size());
      throw (new EOFException()) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadFully(sink: ByteArray) {
   var var2: Int = 0;

   while (var2 < var1.length) {
      var var3: Int = var0.read(var1, var2, var1.length - var2);
      if (var3 == -1) {
         throw (new EOFException()) as java.lang.Throwable;
      }

      var2 += var3;
   }
}

internal inline fun Buffer.commonReadHexadecimalUnsignedLong(): Long {
   if (var0.size() == 0L) {
      throw (new EOFException()) as java.lang.Throwable;
   } else {
      var var5: Int = 0;
      var var10: Long = 0L;
      var var2: Boolean = false;

      var var3: Int;
      var var8: Long;
      do {
         var var12: Segment = var0.head;
         var var13: ByteArray = var12.data;
         var var4: Int = var12.pos;
         var var7: Int = var12.limit;
         var8 = var10;
         var3 = var5;

         var var6: Boolean;
         while (true) {
            var6 = var2;
            if (var4 >= var7) {
               break;
            }

            var var1: Byte = var13[var4];
            var var16: Int = (byte)48;
            if (var1 >= (byte)48 && var1 <= (byte)57) {
               var16 = var1 - var16;
            } else {
               var var17: Byte = (byte)97;
               if (var1 < (byte)97 || var1 > (byte)102) {
                  var17 = (byte)65;
                  if (var1 < (byte)65 || var1 > (byte)70) {
                     if (var3 == 0) {
                        var var14: StringBuilder = new StringBuilder();
                        var14.append("Expected leading [0-9a-fA-F] character but was 0x");
                        var14.append(-Util.toHexString(var1));
                        throw (new NumberFormatException(var14.toString())) as java.lang.Throwable;
                     }

                     var6 = true;
                     break;
                  }
               }

               var16 = var1 - var17 + 10;
            }

            if ((-1152921504606846976L and var8) != 0L) {
               var var19: Buffer = new Buffer().writeHexadecimalUnsignedLong(var8).writeByte(var1);
               var var15: StringBuilder = new StringBuilder();
               var15.append("Number too large: ");
               var15.append(var19.readUtf8());
               throw (new NumberFormatException(var15.toString())) as java.lang.Throwable;
            }

            var8 = var8 shl 4 or (long)var16;
            var4++;
            var3++;
         }

         if (var4 == var7) {
            var0.head = var12.pop();
            SegmentPool.recycle(var12);
         } else {
            var12.pos = var4;
         }

         if (var6) {
            break;
         }

         var5 = var3;
         var2 = var6;
         var10 = var8;
      } while (var0.head != null);

      var0.setSize$okio(var0.size() - (long)var3);
      return var8;
   }
}

internal inline fun Buffer.commonReadInt(): Int {
   if (var0.size() >= 4L) {
      var var7: Segment = var0.head;
      var var1: Int = var7.limit;
      if ((long)(var7.limit - var7.pos) < 4L) {
         return var0.readByte() and 255 or (var0.readByte() and 255) shl 24 or (var0.readByte() and 255) shl 16 or (var0.readByte() and 255) shl 8;
      } else {
         var var3: Int = var7.pos + 1;
         var var10: Byte = var7.data[var7.pos];
         var var4: Int = var3 + 1;
         var var12: Byte = var7.data[var3];
         var var5: Int = var4 + 1;
         var var14: Byte = var7.data[var4];
         var var6: Int = var5 + 1;
         var var15: Byte = var7.data[var5];
         var0.setSize$okio(var0.size() - 4L);
         if (var6 == var1) {
            var0.head = var7.pop();
            SegmentPool.recycle(var7);
         } else {
            var7.pos = var6;
         }

         return (var10 and 255) shl 24 or (var12 and 255) shl 16 or (var14 and 255) shl 8 or var15 and 255;
      }
   } else {
      throw (new EOFException()) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadLong(): Long {
   if (var0.size() >= 8L) {
      var var21: Segment = var0.head;
      var var1: Int = var21.limit;
      if ((long)(var21.limit - var21.pos) < 8L) {
         return ((long)var0.readInt() and 4294967295L) shl 32 or 4294967295L and (long)var0.readInt();
      } else {
         var var3: Int = var21.pos + 1;
         var var9: Long = (long)var21.data[var21.pos];
         var var23: Int = var3 + 1;
         var var17: Long = (long)var21.data[var3];
         var3 = var23 + 1;
         var var11: Long = (long)var21.data[var23];
         var23 = var3 + 1;
         var var7: Long = (long)var21.data[var3];
         var3 = var23 + 1;
         var var5: Long = (long)var21.data[var23];
         var var4: Int = var3 + 1;
         var var13: Long = (long)var21.data[var3];
         var23 = var4 + 1;
         var var19: Long = (long)var21.data[var4];
         var3 = var23 + 1;
         var var15: Long = (long)var21.data[var23];
         var0.setSize$okio(var0.size() - 8L);
         if (var3 == var1) {
            var0.head = var21.pop();
            SegmentPool.recycle(var21);
         } else {
            var21.pos = var3;
         }

         return (var7 and 255L) shl 32 or (var9 and 255L) shl 56 or (var17 and 255L) shl 48 or (var11 and 255L) shl 40 or (var5 and 255L) shl 24 or (
            var13 and 255L
         ) shl 16 or (var19 and 255L) shl 8 or var15 and 255L;
      }
   } else {
      throw (new EOFException()) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadShort(): Short {
   if (var0.size() >= 2L) {
      var var6: Segment = var0.head;
      var var1: Int = var6.limit;
      if (var6.limit - var6.pos < 2) {
         return (short)(var0.readByte() and 255 or (var0.readByte() and 255) shl 8);
      } else {
         var var3: Int = var6.pos + 1;
         var var4: Byte = var6.data[var6.pos];
         var var8: Int = var3 + 1;
         var var9: Byte = var6.data[var3];
         var0.setSize$okio(var0.size() - 2L);
         if (var8 == var1) {
            var0.head = var6.pop();
            SegmentPool.recycle(var6);
         } else {
            var6.pos = var8;
         }

         return (short)((var4 and 255) shl 8 or var9 and 255);
      }
   } else {
      throw (new EOFException()) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadUtf8(byteCount: Long): String {
   var var12: Long;
   var var4: Byte = (byte)(if ((var12 = var1 - 0L) == 0L) 0 else (if (var12 < 0L) -1 else 1));
   var var3: Boolean;
   if (var1 >= 0L && var1 <= (long)Integer.MAX_VALUE) {
      var3 = true;
   } else {
      var3 = false;
   }

   if (var3) {
      if (var0.size() >= var1) {
         if (var4 == 0) {
            return "";
         } else {
            var var6: Segment = var0.head;
            if ((long)var6.pos + var1 > (long)var6.limit) {
               return _Utf8Kt.commonToUtf8String$default(var0.readByteArray(var1), 0, 0, 3, null);
            } else {
               var var11: java.lang.String = _Utf8Kt.commonToUtf8String(var6.data, var6.pos, var6.pos + (int)var1);
               var6.pos += (int)var1;
               var0.setSize$okio(var0.size() - var1);
               if (var6.pos == var6.limit) {
                  var0.head = var6.pop();
                  SegmentPool.recycle(var6);
               }

               return var11;
            }
         }
      } else {
         throw (new EOFException()) as java.lang.Throwable;
      }
   } else {
      var var8: StringBuilder = new StringBuilder();
      var8.append("byteCount: ");
      var8.append(var1);
      throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonReadUtf8CodePoint(): Int {
   if (var0.size() == 0L) {
      throw (new EOFException()) as java.lang.Throwable;
   } else {
      var var1: Byte = var0.getByte(0L);
      var var5: Int = 1;
      var var2: Int;
      var var3: Byte;
      var var4: Int;
      if ((var1 and 128) == 0) {
         var2 = var1 and 127;
         var3 = 1;
         var4 = 0;
      } else if ((var1 and 224) == 192) {
         var2 = var1 and 31;
         var3 = 2;
         var4 = 128;
      } else if ((var1 and 240) == 224) {
         var2 = var1 and 15;
         var3 = 3;
         var4 = 2048;
      } else {
         if ((var1 and 248) != 240) {
            var0.skip(1L);
            return 65533;
         }

         var2 = var1 and 7;
         var3 = 4;
         var4 = 65536;
      }

      var var10: Long = var0.size();
      var var8: Long = (long)var3;
      if (var10 < (long)var3) {
         var var12: StringBuilder = new StringBuilder();
         var12.append("size < ");
         var12.append((int)var3);
         var12.append(": ");
         var12.append(var0.size());
         var12.append(" (to read code point prefixed 0x");
         var12.append(-Util.toHexString(var1));
         var12.append(')');
         throw (new EOFException(var12.toString())) as java.lang.Throwable;
      } else {
         while (var5 < var3) {
            var10 = (long)var5;
            var var7: Byte = var0.getByte((long)var5);
            if ((var7 and 192) != 128) {
               var0.skip(var10);
               return 65533;
            }

            var2 = var2 shl 6 or var7 and 63;
            var5++;
         }

         var0.skip(var8);
         if (var2 > 1114111) {
            var2 = 65533;
         } else if (55296 <= var2 && 57343 >= var2) {
            var2 = 65533;
         } else if (var2 < var4) {
            var2 = 65533;
         }

         return var2;
      }
   }
}

internal inline fun Buffer.commonReadUtf8Line(): String? {
   var var1: Long = var0.indexOf((byte)10);
   var var3: java.lang.String;
   if (var1 != -1L) {
      var3 = readUtf8Line(var0, var1);
   } else if (var0.size() != 0L) {
      var3 = var0.readUtf8(var0.size());
   } else {
      var3 = null;
   }

   return var3;
}

internal inline fun Buffer.commonReadUtf8LineStrict(limit: Long): String {
   var var4: Boolean;
   if (var1 >= 0L) {
      var4 = true;
   } else {
      var4 = false;
   }

   if (var4) {
      var var5: Long = java.lang.Long.MAX_VALUE;
      if (var1 != java.lang.Long.MAX_VALUE) {
         var5 = var1 + 1L;
      }

      var var3: Byte = (byte)10;
      var var7: Long = var0.indexOf((byte)10, 0L, var5);
      if (var7 != -1L) {
         return readUtf8Line(var0, var7);
      } else if (var5 < var0.size() && var0.getByte(var5 - 1L) == (byte)13 && var0.getByte(var5) == var3) {
         return readUtf8Line(var0, var5);
      } else {
         var var10: Buffer = new Buffer();
         var0.copyTo(var10, 0L, Math.min((long)32, var0.size()));
         var var9: StringBuilder = new StringBuilder();
         var9.append("\\n not found: limit=");
         var9.append(Math.min(var0.size(), var1));
         var9.append(" content=");
         var9.append(var10.readByteString().hex());
         var9.append('…');
         throw (new EOFException(var9.toString())) as java.lang.Throwable;
      }
   } else {
      var var11: StringBuilder = new StringBuilder();
      var11.append("limit < 0: ");
      var11.append(var1);
      throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonSelect(options: Options): Int {
   var var2: Int = selectPrefix$default(var0, var1, false, 2, null);
   if (var2 == -1) {
      return -1;
   } else {
      var0.skip((long)var1.getByteStrings$okio()[var2].size());
      return var2;
   }
}

internal inline fun Buffer.commonSkip(byteCount: Long) {
   while (var1 > 0L) {
      var var8: Segment = var0.head;
      if (var0.head == null) {
         throw (new EOFException()) as java.lang.Throwable;
      }

      var var3: Int = (int)Math.min(var1, (long)(var0.head.limit - var0.head.pos));
      var var4: Long = var0.size();
      var var6: Long = (long)var3;
      var0.setSize$okio(var4 - (long)var3);
      var4 = var1 - var6;
      var8.pos += var3;
      var1 = var4;
      if (var8.pos == var8.limit) {
         var0.head = var8.pop();
         SegmentPool.recycle(var8);
         var1 = var4;
      }
   }
}

internal inline fun Buffer.commonSnapshot(): ByteString {
   var var1: Boolean;
   if (var0.size() <= (long)Integer.MAX_VALUE) {
      var1 = true;
   } else {
      var1 = false;
   }

   if (var1) {
      return var0.snapshot((int)var0.size());
   } else {
      var var2: StringBuilder = new StringBuilder();
      var2.append("size > Int.MAX_VALUE: ");
      var2.append(var0.size());
      throw (new IllegalStateException(var2.toString().toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonSnapshot(byteCount: Int): ByteString {
   if (var1 == 0) {
      return ByteString.EMPTY;
   } else {
      -Util.checkOffsetAndCount(var0.size(), 0L, (long)var1);
      var var5: Segment = var0.head;
      var var3: Int = 0;

      var var2: Int;
      for (var2 = 0; var3 < var1; var5 = var5.next) {
         if (var5.limit == var5.pos) {
            throw (new AssertionError("s.limit == s.pos")) as java.lang.Throwable;
         }

         var3 += var5.limit - var5.pos;
         var2++;
      }

      var var6: Array<ByteArray> = new byte[var2][];
      var var10: IntArray = new int[var2 * 2];
      var var7: Segment = var0.head;
      var2 = 0;

      for (int var9 = 0; var9 < var1; var7 = var7.next) {
         var6[var2] = var7.data;
         var9 += var7.limit - var7.pos;
         var10[var2] = Math.min(var9, var1);
         var10[(var6 as Object[]).length + var2] = var7.pos;
         var7.shared = true;
         var2++;
      }

      return new SegmentedByteString(var6, var10);
   }
}

internal inline fun Buffer.commonWritableSegment(minimumCapacity: Int): Segment {
   var var2: Boolean = true;
   if (var1 < 1 || var1 > 8192) {
      var2 = false;
   }

   if (var2) {
      if (var0.head == null) {
         var var6: Segment = SegmentPool.take();
         var0.head = var6;
         var6.prev = var6;
         var6.next = var6;
         return var6;
      } else {
         var var4: Segment = var0.head;
         var var3: Segment = var4.prev;
         return if (var3.limit + var1 <= 8192 && var3.owner) var3 else var3.push(SegmentPool.take());
      }
   } else {
      throw (new IllegalArgumentException("unexpected capacity".toString())) as java.lang.Throwable;
   }
}

internal inline fun Buffer.commonWrite(byteString: ByteString, offset: Int, byteCount: Int): Buffer {
   var1.write$okio(var0, var2, var3);
   return var0;
}

internal inline fun Buffer.commonWrite(source: Source, byteCount: Long): Buffer {
   while (var2 > 0L) {
      var var4: Long = var1.read(var0, var2);
      if (var4 == -1L) {
         throw (new EOFException()) as java.lang.Throwable;
      }

      var2 -= var4;
   }

   return var0;
}

internal inline fun Buffer.commonWrite(source: ByteArray): Buffer {
   return var0.write(var1, 0, var1.length);
}

internal inline fun Buffer.commonWrite(source: ByteArray, offset: Int, byteCount: Int): Buffer {
   var var11: Long = (long)var1.length;
   var var9: Long = (long)var2;
   var var7: Long = (long)var3;
   -Util.checkOffsetAndCount(var11, var9, (long)var3);
   var var4: Int = var3 + var2;

   while (var2 < var4) {
      var var13: Segment = var0.writableSegment$okio(1);
      var var6: Int = Math.min(var4 - var2, 8192 - var13.limit);
      var3 = var2 + var6;
      ArraysKt.copyInto(var1, var13.data, var13.limit, var2, var2 + var6);
      var13.limit += var6;
      var2 = var3;
   }

   var0.setSize$okio(var0.size() + var7);
   return var0;
}

internal inline fun Buffer.commonWrite(source: Buffer, byteCount: Long) {
   var var4: Boolean;
   if (var1 != var0) {
      var4 = 1;
   } else {
      var4 = 0;
   }

   if (var4) {
      -Util.checkOffsetAndCount(var1.size(), 0L, var2);

      while (var2 > 0L) {
         var var7: Segment = var1.head;
         var4 = var7.limit;
         var7 = var1.head;
         if (var2 < (long)(var4 - var7.pos)) {
            if (var0.head != null) {
               var7 = var0.head;
               var7 = var7.prev;
            } else {
               var7 = null;
            }

            if (var7 != null && var7.owner) {
               var var5: Long = (long)var7.limit;
               if (var7.shared) {
                  var4 = 0;
               } else {
                  var4 = var7.pos;
               }

               if (var5 + var2 - (long)var4 <= (long)8192) {
                  var var18: Segment = var1.head;
                  var18.writeTo(var7, (int)var2);
                  var1.setSize$okio(var1.size() - var2);
                  var0.setSize$okio(var0.size() + var2);
                  return;
               }
            }

            var7 = var1.head;
            var1.head = var7.split((int)var2);
         }

         var7 = var1.head;
         var var11: Long = (long)(var7.limit - var7.pos);
         var1.head = var7.pop();
         if (var0.head == null) {
            var0.head = var7;
            var7.prev = var7;
            var7.next = var7.prev;
         } else {
            var var8: Segment = var0.head;
            var var17: Segment = var8.prev;
            var17.push(var7).compact();
         }

         var1.setSize$okio(var1.size() - var11);
         var0.setSize$okio(var0.size() + var11);
         var2 -= var11;
      }
   } else {
      throw (new IllegalArgumentException("source == this".toString())) as java.lang.Throwable;
   }
}

@JvmSynthetic
fun `commonWrite$default`(var0: Buffer, var1: ByteString, var2: Int, var3: Int, var4: Int, var5: Any): Buffer {
   if ((var4 and 2) != 0) {
      var2 = 0;
   }

   if ((var4 and 4) != 0) {
      var3 = var1.size();
   }

   var1.write$okio(var0, var2, var3);
   return var0;
}

internal inline fun Buffer.commonWriteAll(source: Source): Long {
   var var2: Long = 0L;

   while (true) {
      var var4: Long = var1.read(var0, (long)8192);
      if (var4 == -1L) {
         return var2;
      }

      var2 += var4;
   }
}

internal inline fun Buffer.commonWriteByte(b: Int): Buffer {
   var var4: Segment = var0.writableSegment$okio(1);
   var4.data[var4.limit++] = (byte)var1;
   var0.setSize$okio(var0.size() + 1L);
   return var0;
}

internal inline fun Buffer.commonWriteDecimalLong(v: Long): Buffer {
   var var14: Long;
   var var5: Int = if ((var14 = var1 - 0L) == 0L) 0 else (if (var14 < 0L) -1 else 1);
   if (var1 == 0L) {
      return var0.writeByte(48);
   } else {
      var var4: Boolean = false;
      var var3: Int = 1;
      var var7: Long = var1;
      if (var5 < 0) {
         var7 = -var1;
         if (-var1 < 0L) {
            return var0.writeUtf8("-9223372036854775808");
         }

         var4 = true;
      }

      if (var7 < 100000000L) {
         if (var7 < 10000L) {
            if (var7 < 100L) {
               if (var7 >= 10L) {
                  var3 = 2;
               }
            } else if (var7 < 1000L) {
               var3 = 3;
            } else {
               var3 = 4;
            }
         } else if (var7 < 1000000L) {
            if (var7 < 100000L) {
               var3 = 5;
            } else {
               var3 = 6;
            }
         } else if (var7 < 10000000L) {
            var3 = 7;
         } else {
            var3 = 8;
         }
      } else if (var7 < 1000000000000L) {
         if (var7 < 10000000000L) {
            if (var7 < 1000000000L) {
               var3 = 9;
            } else {
               var3 = 10;
            }
         } else if (var7 < 100000000000L) {
            var3 = 11;
         } else {
            var3 = 12;
         }
      } else if (var7 < 1000000000000000L) {
         if (var7 < 10000000000000L) {
            var3 = 13;
         } else if (var7 < 100000000000000L) {
            var3 = 14;
         } else {
            var3 = 15;
         }
      } else if (var7 < 100000000000000000L) {
         if (var7 < 10000000000000000L) {
            var3 = 16;
         } else {
            var3 = 17;
         }
      } else if (var7 < 1000000000000000000L) {
         var3 = 18;
      } else {
         var3 = 19;
      }

      var5 = var3;
      if (var4) {
         var5 = var3 + 1;
      }

      var var9: Segment = var0.writableSegment$okio(var5);
      var var10: ByteArray = var9.data;
      var3 = var9.limit + var5;

      while (var7 != 0L) {
         var1 = (long)10;
         var var6: Int = (int)(var7 % (long)10);
         var3--;
         var10[var3] = getHEX_DIGIT_BYTES()[var6];
         var7 /= var1;
      }

      if (var4) {
         var10[var3 - 1] = (byte)45;
      }

      var9.limit += var5;
      var0.setSize$okio(var0.size() + (long)var5);
      return var0;
   }
}

internal inline fun Buffer.commonWriteHexadecimalUnsignedLong(v: Long): Buffer {
   if (var1 == 0L) {
      return var0.writeByte(48);
   } else {
      var var4: Int = (int)(
         (
               (
                     (
                           (
                                 (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) ushr 2 and 3689348814741910323L
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) and 3689348814741910323L
                                    ) ushr 4
                              )
                              + (
                                 (
                                       var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                       ) ushr 8 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8
                                       ) ushr 16 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16
                                       ) ushr 32
                                    )
                                    - (
                                       (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       ) ushr 1 and 6148914691236517205L
                                    ) ushr 2 and 3689348814741910323L
                              )
                              + (
                                 (
                                       var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                       ) ushr 8 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8
                                       ) ushr 16 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16
                                       ) ushr 32
                                    )
                                    - (
                                       (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       ) ushr 1 and 6148914691236517205L
                                    ) and 3689348814741910323L
                              ) and 1085102592571150095L
                        )
                        + (
                           (
                              (
                                    (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) ushr 2 and 3689348814741910323L
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) and 3689348814741910323L
                                       ) ushr 4
                                 )
                                 + (
                                    (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       )
                                       - (
                                          (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          ) ushr 1 and 6148914691236517205L
                                       ) ushr 2 and 3689348814741910323L
                                 )
                                 + (
                                    (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       )
                                       - (
                                          (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          ) ushr 1 and 6148914691236517205L
                                       ) and 3689348814741910323L
                                 ) and 1085102592571150095L
                           ) ushr 8
                        )
                        + (
                           (
                                 (
                                       (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) ushr 2 and 3689348814741910323L
                                          )
                                          + (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) and 3689348814741910323L
                                          ) ushr 4
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) ushr 2 and 3689348814741910323L
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) and 3689348814741910323L
                                    ) and 1085102592571150095L
                              )
                              + (
                                 (
                                    (
                                          (
                                                (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   )
                                                   - (
                                                      (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      ) ushr 1 and 6148914691236517205L
                                                   ) ushr 2 and 3689348814741910323L
                                             )
                                             + (
                                                (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   )
                                                   - (
                                                      (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      ) ushr 1 and 6148914691236517205L
                                                   ) and 3689348814741910323L
                                             ) ushr 4
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) ushr 2 and 3689348814741910323L
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) and 3689348814741910323L
                                       ) and 1085102592571150095L
                                 ) ushr 8
                              ) ushr 16
                        ) and 63L
                  )
                  + (
                     (
                           (
                                 (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) ushr 2 and 3689348814741910323L
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) and 3689348814741910323L
                                    ) ushr 4
                              )
                              + (
                                 (
                                       var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                       ) ushr 8 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8
                                       ) ushr 16 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16
                                       ) ushr 32
                                    )
                                    - (
                                       (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       ) ushr 1 and 6148914691236517205L
                                    ) ushr 2 and 3689348814741910323L
                              )
                              + (
                                 (
                                       var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                       ) ushr 8 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8
                                       ) ushr 16 or (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16
                                       ) ushr 32
                                    )
                                    - (
                                       (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       ) ushr 1 and 6148914691236517205L
                                    ) and 3689348814741910323L
                              ) and 1085102592571150095L
                        )
                        + (
                           (
                              (
                                    (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) ushr 2 and 3689348814741910323L
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) and 3689348814741910323L
                                       ) ushr 4
                                 )
                                 + (
                                    (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       )
                                       - (
                                          (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          ) ushr 1 and 6148914691236517205L
                                       ) ushr 2 and 3689348814741910323L
                                 )
                                 + (
                                    (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       )
                                       - (
                                          (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          ) ushr 1 and 6148914691236517205L
                                       ) and 3689348814741910323L
                                 ) and 1085102592571150095L
                           ) ushr 8
                        )
                        + (
                           (
                                 (
                                       (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) ushr 2 and 3689348814741910323L
                                          )
                                          + (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) and 3689348814741910323L
                                          ) ushr 4
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) ushr 2 and 3689348814741910323L
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) and 3689348814741910323L
                                    ) and 1085102592571150095L
                              )
                              + (
                                 (
                                    (
                                          (
                                                (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   )
                                                   - (
                                                      (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      ) ushr 1 and 6148914691236517205L
                                                   ) ushr 2 and 3689348814741910323L
                                             )
                                             + (
                                                (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   )
                                                   - (
                                                      (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      ) ushr 1 and 6148914691236517205L
                                                   ) and 3689348814741910323L
                                             ) ushr 4
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) ushr 2 and 3689348814741910323L
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) and 3689348814741910323L
                                       ) and 1085102592571150095L
                                 ) ushr 8
                              ) ushr 16
                        ) ushr 32 and 63L
                  )
                  + (long)3
            )
            / (long)4
      );
      var var9: Segment = var0.writableSegment$okio(
         (int)(
            (
                  (
                        (
                              (
                                    (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) ushr 2 and 3689348814741910323L
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) and 3689348814741910323L
                                       ) ushr 4
                                 )
                                 + (
                                    (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       )
                                       - (
                                          (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          ) ushr 1 and 6148914691236517205L
                                       ) ushr 2 and 3689348814741910323L
                                 )
                                 + (
                                    (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       )
                                       - (
                                          (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          ) ushr 1 and 6148914691236517205L
                                       ) and 3689348814741910323L
                                 ) and 1085102592571150095L
                           )
                           + (
                              (
                                 (
                                       (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) ushr 2 and 3689348814741910323L
                                          )
                                          + (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) and 3689348814741910323L
                                          ) ushr 4
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) ushr 2 and 3689348814741910323L
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) and 3689348814741910323L
                                    ) and 1085102592571150095L
                              ) ushr 8
                           )
                           + (
                              (
                                    (
                                          (
                                                (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   )
                                                   - (
                                                      (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      ) ushr 1 and 6148914691236517205L
                                                   ) ushr 2 and 3689348814741910323L
                                             )
                                             + (
                                                (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   )
                                                   - (
                                                      (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      ) ushr 1 and 6148914691236517205L
                                                   ) and 3689348814741910323L
                                             ) ushr 4
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) ushr 2 and 3689348814741910323L
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) and 3689348814741910323L
                                       ) and 1085102592571150095L
                                 )
                                 + (
                                    (
                                       (
                                             (
                                                   (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      )
                                                      - (
                                                         (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                        var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                     ) ushr 4
                                                                  ) ushr 8
                                                               ) ushr 16
                                                            ) ushr 32
                                                         ) ushr 1 and 6148914691236517205L
                                                      ) ushr 2 and 3689348814741910323L
                                                )
                                                + (
                                                   (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      )
                                                      - (
                                                         (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                        var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                     ) ushr 4
                                                                  ) ushr 8
                                                               ) ushr 16
                                                            ) ushr 32
                                                         ) ushr 1 and 6148914691236517205L
                                                      ) and 3689348814741910323L
                                                ) ushr 4
                                          )
                                          + (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) ushr 2 and 3689348814741910323L
                                          )
                                          + (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) and 3689348814741910323L
                                          ) and 1085102592571150095L
                                    ) ushr 8
                                 ) ushr 16
                           ) and 63L
                     )
                     + (
                        (
                              (
                                    (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) ushr 2 and 3689348814741910323L
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) and 3689348814741910323L
                                       ) ushr 4
                                 )
                                 + (
                                    (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       )
                                       - (
                                          (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          ) ushr 1 and 6148914691236517205L
                                       ) ushr 2 and 3689348814741910323L
                                 )
                                 + (
                                    (
                                          var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                          ) ushr 8 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8
                                          ) ushr 16 or (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16
                                          ) ushr 32
                                       )
                                       - (
                                          (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          ) ushr 1 and 6148914691236517205L
                                       ) and 3689348814741910323L
                                 ) and 1085102592571150095L
                           )
                           + (
                              (
                                 (
                                       (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) ushr 2 and 3689348814741910323L
                                          )
                                          + (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) and 3689348814741910323L
                                          ) ushr 4
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) ushr 2 and 3689348814741910323L
                                    )
                                    + (
                                       (
                                             var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                             ) ushr 8 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8
                                             ) ushr 16 or (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16
                                             ) ushr 32
                                          )
                                          - (
                                             (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             ) ushr 1 and 6148914691236517205L
                                          ) and 3689348814741910323L
                                    ) and 1085102592571150095L
                              ) ushr 8
                           )
                           + (
                              (
                                    (
                                          (
                                                (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   )
                                                   - (
                                                      (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      ) ushr 1 and 6148914691236517205L
                                                   ) ushr 2 and 3689348814741910323L
                                             )
                                             + (
                                                (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   )
                                                   - (
                                                      (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      ) ushr 1 and 6148914691236517205L
                                                   ) and 3689348814741910323L
                                             ) ushr 4
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) ushr 2 and 3689348814741910323L
                                       )
                                       + (
                                          (
                                                var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4
                                                ) ushr 8 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8
                                                ) ushr 16 or (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16
                                                ) ushr 32
                                             )
                                             - (
                                                (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                ) ushr 1 and 6148914691236517205L
                                             ) and 3689348814741910323L
                                       ) and 1085102592571150095L
                                 )
                                 + (
                                    (
                                       (
                                             (
                                                   (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      )
                                                      - (
                                                         (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                        var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                     ) ushr 4
                                                                  ) ushr 8
                                                               ) ushr 16
                                                            ) ushr 32
                                                         ) ushr 1 and 6148914691236517205L
                                                      ) ushr 2 and 3689348814741910323L
                                                )
                                                + (
                                                   (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16
                                                         ) ushr 32
                                                      )
                                                      - (
                                                         (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8
                                                            ) ushr 16 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4
                                                               ) ushr 8 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                  ) ushr 4 or (
                                                                     var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                        var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                                     ) ushr 4
                                                                  ) ushr 8
                                                               ) ushr 16
                                                            ) ushr 32
                                                         ) ushr 1 and 6148914691236517205L
                                                      ) and 3689348814741910323L
                                                ) ushr 4
                                          )
                                          + (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) ushr 2 and 3689348814741910323L
                                          )
                                          + (
                                             (
                                                   var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2) ushr 4 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4
                                                   ) ushr 8 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8
                                                   ) ushr 16 or (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16
                                                   ) ushr 32
                                                )
                                                - (
                                                   (
                                                      var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                      ) ushr 4 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4
                                                      ) ushr 8 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8
                                                      ) ushr 16 or (
                                                         var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                         ) ushr 4 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4
                                                         ) ushr 8 or (
                                                            var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                            ) ushr 4 or (
                                                               var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2 or (
                                                                  var1 ushr 1 or var1 or (var1 ushr 1 or var1) ushr 2
                                                               ) ushr 4
                                                            ) ushr 8
                                                         ) ushr 16
                                                      ) ushr 32
                                                   ) ushr 1 and 6148914691236517205L
                                                ) and 3689348814741910323L
                                          ) and 1085102592571150095L
                                    ) ushr 8
                                 ) ushr 16
                           ) ushr 32 and 63L
                     )
                     + (long)3
               )
               / (long)4
         )
      );
      var var8: ByteArray = var9.data;
      var var3: Int = var9.limit + var4 - 1;

      for (int var5 = var9.limit; var3 >= var5; var3--) {
         var8[var3] = getHEX_DIGIT_BYTES()[(int)(15L and var1)];
         var1 >>>= 4;
      }

      var9.limit += var4;
      var0.setSize$okio(var0.size() + (long)var4);
      return var0;
   }
}

internal inline fun Buffer.commonWriteInt(i: Int): Buffer {
   var var5: Segment = var0.writableSegment$okio(4);
   var var3: Int = var5.limit + 1;
   var5.data[var5.limit] = (byte)(var1 ushr 24 and 255);
   var var6: Int = var3 + 1;
   var5.data[var3] = (byte)(var1 ushr 16 and 255);
   var3 = var6 + 1;
   var5.data[var6] = (byte)(var1 ushr 8 and 255);
   var5.data[var3] = (byte)(var1 and 255);
   var5.limit = var3 + 1;
   var0.setSize$okio(var0.size() + 4L);
   return var0;
}

internal inline fun Buffer.commonWriteLong(v: Long): Buffer {
   var var6: Segment = var0.writableSegment$okio(8);
   var var3: Int = var6.limit + 1;
   var6.data[var6.limit] = (byte)((int)(var1 ushr 56 and 255L));
   var var10: Int = var3 + 1;
   var6.data[var3] = (byte)((int)(var1 ushr 48 and 255L));
   var3 = var10 + 1;
   var6.data[var10] = (byte)((int)(var1 ushr 40 and 255L));
   var var5: Int = var3 + 1;
   var6.data[var3] = (byte)((int)(var1 ushr 32 and 255L));
   var10 = var5 + 1;
   var6.data[var5] = (byte)((int)(var1 ushr 24 and 255L));
   var3 = var10 + 1;
   var6.data[var10] = (byte)((int)(var1 ushr 16 and 255L));
   var10 = var3 + 1;
   var6.data[var3] = (byte)((int)(var1 ushr 8 and 255L));
   var6.data[var10] = (byte)((int)(var1 and 255L));
   var6.limit = var10 + 1;
   var0.setSize$okio(var0.size() + 8L);
   return var0;
}

internal inline fun Buffer.commonWriteShort(s: Int): Buffer {
   var var4: Segment = var0.writableSegment$okio(2);
   var var3: Int = var4.limit + 1;
   var4.data[var4.limit] = (byte)(var1 ushr 8 and 255);
   var4.data[var3] = (byte)(var1 and 255);
   var4.limit = var3 + 1;
   var0.setSize$okio(var0.size() + 2L);
   return var0;
}

internal inline fun Buffer.commonWriteUtf8(string: String, beginIndex: Int, endIndex: Int): Buffer {
   var var4: Boolean;
   if (var2 >= 0) {
      var4 = 1;
   } else {
      var4 = 0;
   }

   if (!var4) {
      var var12: StringBuilder = new StringBuilder();
      var12.append("beginIndex < 0: ");
      var12.append(var2);
      throw (new IllegalArgumentException(var12.toString().toString())) as java.lang.Throwable;
   } else {
      if (var3 >= var2) {
         var4 = (boolean)1;
      } else {
         var4 = (boolean)0;
      }

      if (!var4) {
         var var11: StringBuilder = new StringBuilder();
         var11.append("endIndex < beginIndex: ");
         var11.append(var3);
         var11.append(" < ");
         var11.append(var2);
         throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
      } else {
         if (var3 <= var1.length()) {
            var4 = (boolean)1;
         } else {
            var4 = (boolean)0;
         }

         if (!var4) {
            var var10: StringBuilder = new StringBuilder();
            var10.append("endIndex > string.length: ");
            var10.append(var3);
            var10.append(" > ");
            var10.append(var1.length());
            throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
         } else {
            while (var2 < var3) {
               var var6: Char = var1.charAt(var2);
               if (var6 < 128) {
                  var var23: Segment = var0.writableSegment$okio(1);
                  var var9: ByteArray = var23.data;
                  var var7: Int = var23.limit - var2;
                  var var20: Int = Math.min(var3, 8192 - (var23.limit - var2));
                  var4 = var2 + 1;
                  var9[var2 + var7] = (byte)var6;

                  for (var2 = var4; var2 < var20; var2++) {
                     var var18: Char = var1.charAt(var2);
                     if (var18 >= 128) {
                        break;
                     }

                     var9[var2 + var7] = (byte)var18;
                  }

                  var4 = var7 + var2 - var23.limit;
                  var23.limit = var23.limit + (var7 + var2 - var23.limit);
                  var0.setSize$okio(var0.size() + (long)var4);
               } else {
                  if (var6 < 2048) {
                     var var8: Segment = var0.writableSegment$okio(2);
                     var8.data[var8.limit] = (byte)(var6 shr 6 or 192);
                     var8.data[var8.limit + 1] = (byte)(var6 and 63 or 128);
                     var8.limit += 2;
                     var0.setSize$okio(var0.size() + 2L);
                  } else {
                     if (var6 >= '\ud800' && var6 <= '\udfff') {
                        var var5: Int = var2 + 1;
                        var var15: Char;
                        if (var2 + 1 < var3) {
                           var15 = var1.charAt(var5);
                        } else {
                           var15 = 0;
                        }

                        if (var6 <= '\udbff' && 56320 <= var15 && 57343 >= var15) {
                           var15 = ((var6 and 1023) shl 10 or var15 and 1023) + 65536;
                           var var22: Segment = var0.writableSegment$okio(4);
                           var22.data[var22.limit] = (byte)(var15 shr 18 or 240);
                           var22.data[var22.limit + 1] = (byte)(var15 shr 12 and 63 or 128);
                           var22.data[var22.limit + 2] = (byte)(var15 shr 6 and 63 or 128);
                           var22.data[var22.limit + 3] = (byte)(var15 and 63 or 128);
                           var22.limit += 4;
                           var0.setSize$okio(var0.size() + 4L);
                           var2 += 2;
                           continue;
                        }

                        var0.writeByte(63);
                        var2 = var5;
                        continue;
                     }

                     var var21: Segment = var0.writableSegment$okio(3);
                     var21.data[var21.limit] = (byte)(var6 shr 12 or 224);
                     var21.data[var21.limit + 1] = (byte)(63 and var6 shr 6 or 128);
                     var21.data[var21.limit + 2] = (byte)(var6 and 63 or 128);
                     var21.limit += 3;
                     var0.setSize$okio(var0.size() + 3L);
                  }

                  var2++;
               }
            }

            return var0;
         }
      }
   }
}

internal inline fun Buffer.commonWriteUtf8CodePoint(codePoint: Int): Buffer {
   if (var1 < 128) {
      var0.writeByte(var1);
   } else if (var1 < 2048) {
      var var2: Segment = var0.writableSegment$okio(2);
      var2.data[var2.limit] = (byte)(var1 shr 6 or 192);
      var2.data[var2.limit + 1] = (byte)(var1 and 63 or 128);
      var2.limit += 2;
      var0.setSize$okio(var0.size() + 2L);
   } else if (55296 <= var1 && 57343 >= var1) {
      var0.writeByte(63);
   } else if (var1 < 65536) {
      var var4: Segment = var0.writableSegment$okio(3);
      var4.data[var4.limit] = (byte)(var1 shr 12 or 224);
      var4.data[var4.limit + 1] = (byte)(var1 shr 6 and 63 or 128);
      var4.data[var4.limit + 2] = (byte)(var1 and 63 or 128);
      var4.limit += 3;
      var0.setSize$okio(var0.size() + 3L);
   } else {
      if (var1 > 1114111) {
         var var3: StringBuilder = new StringBuilder();
         var3.append("Unexpected code point: 0x");
         var3.append(-Util.toHexString(var1));
         throw (new IllegalArgumentException(var3.toString())) as java.lang.Throwable;
      }

      var var5: Segment = var0.writableSegment$okio(4);
      var5.data[var5.limit] = (byte)(var1 shr 18 or 240);
      var5.data[var5.limit + 1] = (byte)(var1 shr 12 and 63 or 128);
      var5.data[var5.limit + 2] = (byte)(var1 shr 6 and 63 or 128);
      var5.data[var5.limit + 3] = (byte)(var1 and 63 or 128);
      var5.limit += 4;
      var0.setSize$okio(var0.size() + 4L);
   }

   return var0;
}

internal fun rangeEquals(segment: Segment, segmentPos: Int, bytes: ByteArray, bytesOffset: Int, bytesLimit: Int): Boolean {
   var var5: Int = var0.limit;
   var var9: ByteArray = var0.data;
   var var8: Segment = var0;

   while (var3 < var4) {
      var var6: Int = var5;
      var0 = var8;
      var var7: Int = var1;
      if (var1 == var5) {
         var0 = var8.next;
         var7 = var0.pos;
         var6 = var0.limit;
         var9 = var0.data;
      }

      if (var9[var7] != var2[var3]) {
         return false;
      }

      var1 = var7 + 1;
      var3++;
      var5 = var6;
      var8 = var0;
   }

   return true;
}

internal fun Buffer.readUtf8Line(newline: Long): String {
   if (var1 > 0L) {
      var var3: Long = var1 - 1L;
      if (var0.getByte(var1 - 1L) == (byte)13) {
         var var7: java.lang.String = var0.readUtf8(var3);
         var0.skip(2L);
         return var7;
      }
   }

   var var5: java.lang.String = var0.readUtf8(var1);
   var0.skip(1L);
   return var5;
}

internal inline fun <T> Buffer.seek(fromIndex: Long, lambda: (Segment?, Long) -> T): T {
   var var8: Segment = var0.head;
   if (var0.head == null) {
      return (T)var3.invoke(null, -1L);
   } else if (var0.size() - var1 < var1) {
      var var9: Long;
      for (var9 = var0.size(); var9 > var1; var9 -= (long)(var8.limit - var8.pos)) {
         var8 = var8.prev;
      }

      return (T)var3.invoke(var8, var9);
   } else {
      var var4: Long = 0L;

      while (true) {
         var var6: Long = (long)(var8.limit - var8.pos) + var4;
         if ((long)(var8.limit - var8.pos) + var4 > var1) {
            return (T)var3.invoke(var8, var4);
         }

         var8 = var8.next;
         var4 = var6;
      }
   }
}

internal fun Buffer.selectPrefix(options: Options, selectTruncated: Boolean): Int {
   var var12: Segment = var0.head;
   var var3: Int = -2;
   if (var0.head == null) {
      if (!var2) {
         var3 = -1;
      }

      return var3;
   } else {
      var var11: ByteArray = var0.head.data;
      var3 = var0.head.pos;
      var var4: Int = var0.head.limit;
      var var13: IntArray = var1.getTrie$okio();
      var var15: Segment = var12;
      var var5: Int = 0;
      var var6: Int = -1;

      while (true) {
         var var8: Int = var5 + 1;
         var var10: Int = var13[var5];
         var var7: Int = var8 + 1;
         var5 = var13[var8];
         if (var13[var8] != -1) {
            var6 = var5;
         }

         label77:
         if (var15 != null) {
            var var14: Segment;
            if (var10 < 0) {
               var5 = var7;

               while (true) {
                  var8 = var3 + 1;
                  var var19: Int = var11[var3];
                  var var9: Int = var5 + 1;
                  if ((var19 and 255) != var13[var5]) {
                     return var6;
                  }

                  var var25: Boolean;
                  if (var9 == var7 + var10 * -1) {
                     var25 = true;
                  } else {
                     var25 = false;
                  }

                  var var16: ByteArray;
                  if (var8 == var4) {
                     var var34: Segment = var15.next;
                     var4 = var34.pos;
                     var16 = var34.data;
                     var19 = var34.limit;
                     var14 = var34;
                     if (var34 === var12) {
                        if (!var25) {
                           break label77;
                        }

                        var14 = null as Segment;
                     }
                  } else {
                     var19 = var4;
                     var4 = var8;
                     var14 = var15;
                     var16 = var11;
                  }

                  if (var25) {
                     var7 = var13[var9];
                     var11 = var16;
                     var5 = var19;
                     var3 = var4;
                     break;
                  }

                  var4 = var19;
                  var5 = var9;
                  var11 = var16;
                  var3 = var4;
                  var15 = var14;
               }
            } else {
               var8 = var3 + 1;
               var var27: Byte = var11[var3];
               var3 = var7;

               while (true) {
                  if (var3 == var7 + var10) {
                     return var6;
                  }

                  if ((var27 and 255) == var13[var3]) {
                     var var33: Int = var13[var3 + var10];
                     var7 = var13[var3 + var10];
                     var5 = var4;
                     var14 = var15;
                     var3 = var8;
                     if (var8 == var4) {
                        var var17: Segment = var15.next;
                        var3 = var17.pos;
                        var11 = var17.data;
                        var5 = var17.limit;
                        var14 = var17;
                        if (var17 === var12) {
                           var14 = null as Segment;
                        }

                        var7 = var33;
                     }
                     break;
                  }

                  var3++;
               }
            }

            if (var7 >= 0) {
               return var7;
            }

            var7 = -var7;
            var4 = var5;
            var5 = var7;
            var15 = var14;
            continue;
         }

         if (var2) {
            return -2;
         }

         return var6;
      }
   }
}

@JvmSynthetic
fun `selectPrefix$default`(var0: Buffer, var1: Options, var2: Boolean, var3: Int, var4: Any): Int {
   if ((var3 and 2) != 0) {
      var2 = false;
   }

   return selectPrefix(var0, var1, var2);
}

