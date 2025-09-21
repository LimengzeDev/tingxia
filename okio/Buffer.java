package okio

import java.io.Closeable
import java.io.EOFException
import java.io.InputStream
import java.io.OutputStream
import java.nio.ByteBuffer
import java.nio.channels.ByteChannel
import java.nio.charset.Charset
import java.security.InvalidKeyException
import java.security.MessageDigest
import java.util.Arrays
import java.util.Objects
import javax.crypto.Mac
import javax.crypto.spec.SecretKeySpec
import kotlin.jvm.internal.StringCompanionObject
import okio.internal.BufferKt

class Buffer : BufferedSource, BufferedSink, Cloneable, ByteChannel {
   public open val buffer: Buffer
      public open get() {
         return this;
      }

   internal final var head: Segment?
      private set
   public final var size: Long
      public final get() {
         return this.size;
      }

      public final set(<set-?>) {
         this.size = var1;
      }



   private fun digest(algorithm: String): ByteString {
      var var2: MessageDigest = MessageDigest.getInstance(var1);
      var var3: Segment = this.head;
      if (this.head != null) {
         var2.update(this.head.data, this.head.pos, this.head.limit - this.head.pos);
         var var4: Segment = var3.next;

         while (var4 != var3) {
            var2.update(var4.data, var4.pos, var4.limit - var4.pos);
            var4 = var4.next;
         }
      }

      var var5: ByteArray = var2.digest();
      return new ByteString(var5);
   }

   private fun hmac(algorithm: String, key: ByteString): ByteString {
      var var10000: InvalidKeyException;
      label38: {
         var var3: Mac;
         try {
            var3 = Mac.getInstance(var1);
            var3.init(new SecretKeySpec(var2.internalArray$okio(), var1));
            var12 = this.head;
         } catch (InvalidKeyException var8) {
            var10000 = var8;
            break label38;
         }

         if (var12 != null) {
            try {
               var3.update(var12.data, var12.pos, var12.limit - var12.pos);
               var9 = var12.next;
            } catch (InvalidKeyException var7) {
               var10000 = var7;
               break label38;
            }

            while (var9 != var12) {
               try {
                  var3.update(var9.data, var9.pos, var9.limit - var9.pos);
                  var9 = var9.next;
               } catch (InvalidKeyException var6) {
                  var10000 = var6;
                  break label38;
               }
            }
         }

         try {
            var var11: ByteArray = var3.doFinal();
            return new ByteString(var11);
         } catch (InvalidKeyException var5) {
            var10000 = var5;
         }
      }

      throw (new IllegalArgumentException(var10000)) as java.lang.Throwable;
   }

   @Throws(java/io/IOException::class)
   private fun readFrom(input: InputStream, byteCount: Long, forever: Boolean) {
      while (var2 > 0L || var4) {
         var var10: Segment = this.writableSegment$okio(1);
         var var11: Int = var1.read(var10.data, var10.limit, (int)Math.min(var2, (long)(8192 - var10.limit)));
         if (var11 == -1) {
            if (var10.pos == var10.limit) {
               this.head = var10.pop();
               SegmentPool.recycle(var10);
            }

            if (var4) {
               return;
            }

            throw (new EOFException()) as java.lang.Throwable;
         }

         var10.limit += var11;
         this.size += (long)var11;
         var2 -= (long)var11;
      }
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to operator function", replaceWith = @ReplaceWith(expression = "this[index]", imports = []))
   public fun getByte(index: Long): Byte {
      return this.getByte(var1);
   }

   @Deprecated(level = DeprecationLevel.ERROR, message = "moved to val", replaceWith = @ReplaceWith(expression = "size", imports = []))
   public fun size(): Long {
      return this.size;
   }

   public override fun buffer(): Buffer {
      return this;
   }

   public fun clear() {
      this.skip(this.size());
   }

   public open fun clone(): Buffer {
      return this.copy();
   }

   public override fun close() {
   }

   public fun completeSegmentByteCount(): Long {
      var var3: Long = this.size();
      var var1: Long = 0L;
      if (var3 != 0L) {
         var var5: Segment = this.head;
         var var6: Segment = var5.prev;
         var1 = var3;
         if (var6.limit < 8192) {
            var1 = var3;
            if (var6.owner) {
               var1 = var3 - (long)(var6.limit - var6.pos);
            }
         }
      }

      return var1;
   }

   public fun copy(): Buffer {
      var var3: Buffer = new Buffer();
      if (this.size() != 0L) {
         var var4: Segment = this.head;
         var var2: Segment = var4.sharedCopy();
         var3.head = var2;
         var2.prev = var2;
         var2.next = var2.prev;

         for (Segment var1 = var4.next; var1 != var4; var1 = var1.next) {
            var var5: Segment = var2.prev;
            var5.push(var1.sharedCopy());
         }

         var3.setSize$okio(this.size());
      }

      return var3;
   }

   @Throws(java/io/IOException::class)
   fun copyTo(var1: OutputStream): Buffer {
      return copyTo$default(this, var1, 0L, 0L, 6, null);
   }

   @Throws(java/io/IOException::class)
   fun copyTo(var1: OutputStream, var2: Long): Buffer {
      return copyTo$default(this, var1, var2, 0L, 4, null);
   }

   @Throws(java/io/IOException::class)
   public fun copyTo(out: OutputStream, offset: Long, byteCount: Long): Buffer {
      -Util.checkOffsetAndCount(this.size, var2, var4);
      if (var4 == 0L) {
         return this;
      } else {
         var var12: Segment = this.head;

         while (true) {
            var var13: Segment = var12;
            var var8: Long = var2;
            var var10: Long = var4;
            if (var2 < (long)(var12.limit - var12.pos)) {
               while (var10 > 0L) {
                  var var7: Int = (int)((long)var13.pos + var8);
                  var var6: Int = (int)Math.min((long)(var13.limit - (int)((long)var13.pos + var8)), var10);
                  var1.write(var13.data, var7, var6);
                  var10 -= (long)var6;
                  var13 = var13.next;
                  var8 = 0L;
               }

               return this;
            }

            var2 -= (long)(var12.limit - var12.pos);
            var12 = var12.next;
         }
      }
   }

   public fun copyTo(out: Buffer, offset: Long): Buffer {
      return this.copyTo(var1, var2, this.size - var2);
   }

   public fun copyTo(out: Buffer, offset: Long, byteCount: Long): Buffer {
      -Util.checkOffsetAndCount(this.size(), var2, var4);
      if (var4 != 0L) {
         var1.setSize$okio(var1.size() + var4);
         var var10: Segment = this.head;

         while (true) {
            var var11: Segment = var10;
            var var6: Long = var2;
            var var8: Long = var4;
            if (var2 < (long)(var10.limit - var10.pos)) {
               while (var8 > 0L) {
                  var10 = var11.sharedCopy();
                  var10.pos += (int)var6;
                  var10.limit = Math.min(var10.pos + (int)var8, var10.limit);
                  var var12: Segment = var1.head;
                  if (var1.head == null) {
                     var10.prev = var10;
                     var10.next = var10.prev;
                     var1.head = var10.next;
                  } else {
                     var var14: Segment = var12.prev;
                     var14.push(var10);
                  }

                  var8 -= (long)(var10.limit - var10.pos);
                  var11 = var11.next;
                  var6 = 0L;
               }
               break;
            }

            var2 -= (long)(var10.limit - var10.pos);
            var10 = var10.next;
         }
      }

      return this;
   }

   public open fun emit(): Buffer {
      return this;
   }

   public open fun emitCompleteSegments(): Buffer {
      return this;
   }

   public override operator fun equals(other: Any?): Boolean {
      if (this != var1) {
         if (var1 !is Buffer) {
            return false;
         }

         var var5: Long = this.size();
         var1 = var1;
         if (var5 != var1.size()) {
            return false;
         }

         if (this.size() != 0L) {
            var var13: Segment = this.head;
            var var12: Segment = var1.head;
            var var3: Int = var13.pos;
            var var2: Int = var12.pos;
            var5 = 0L;

            while (var5 < this.size()) {
               var var9: Long = (long)Math.min(var13.limit - var3, var12.limit - var2);
               var var7: Long = 0L;

               var var4: Int;
               for (var4 = var3; var7 < var9; var2++) {
                  if (var13.data[var4] != var12.data[var2]) {
                     return false;
                  }

                  var7++;
                  var4++;
               }

               var var15: Segment = var13;
               var3 = var4;
               if (var4 == var13.limit) {
                  var15 = var13.next;
                  var3 = var15.pos;
               }

               var13 = var12;
               var4 = var2;
               if (var2 == var12.limit) {
                  var13 = var12.next;
                  var4 = var13.pos;
               }

               var5 += var9;
               var12 = var13;
               var13 = var15;
               var2 = var4;
            }
         }
      }

      return true;
   }

   public override fun exhausted(): Boolean {
      var var1: Boolean;
      if (this.size == 0L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public override fun flush() {
   }

   public operator fun get(pos: Long): Byte {
      -Util.checkOffsetAndCount(this.size(), var1, 1L);
      var var8: Segment = this.head;
      var var3: Byte;
      if (this.head != null) {
         if (this.size() - var1 < var1) {
            var var4: Long;
            for (var4 = this.size(); var4 > var1; var4 -= (long)(var8.limit - var8.pos)) {
               var8 = var8.prev;
            }

            var3 = var8.data[(int)((long)var8.pos + var1 - var4)];
         } else {
            var var9: Long = 0L;

            while (true) {
               var var6: Long = (long)(var8.limit - var8.pos) + var9;
               if ((long)(var8.limit - var8.pos) + var9 > var1) {
                  var3 = var8.data[(int)((long)var8.pos + var1 - var9)];
                  break;
               }

               var8 = var8.next;
               var9 = var6;
            }
         }
      } else {
         var8 = null as Segment;
         var3 = var8.data[(int)((long)var8.pos + var1 + 1L)];
      }

      return var3;
   }

   public override fun hashCode(): Int {
      var var5: Segment = this.head;
      var var1: Int;
      if (this.head != null) {
         var var3: Int = 1;

         var var6: Segment;
         do {
            var var2: Int = var5.pos;
            var var4: Int = var5.limit;

            for (var1 = var3; var2 < var4; var2++) {
               var1 = var1 * 31 + var5.data[var2];
            }

            var6 = var5.next;
            var5 = var6;
            var3 = var1;
         } while (var6 != this.head);
      } else {
         var1 = 0;
      }

      return var1;
   }

   public fun hmacSha1(key: ByteString): ByteString {
      return this.hmac("HmacSHA1", var1);
   }

   public fun hmacSha256(key: ByteString): ByteString {
      return this.hmac("HmacSHA256", var1);
   }

   public fun hmacSha512(key: ByteString): ByteString {
      return this.hmac("HmacSHA512", var1);
   }

   public override fun indexOf(b: Byte): Long {
      return this.indexOf(var1, 0L, java.lang.Long.MAX_VALUE);
   }

   public override fun indexOf(b: Byte, fromIndex: Long): Long {
      return this.indexOf(var1, var2, java.lang.Long.MAX_VALUE);
   }

   public override fun indexOf(b: Byte, fromIndex: Long, toIndex: Long): Long {
      var var6: Boolean;
      if (0L <= var2 && var4 >= var2) {
         var6 = 1;
      } else {
         var6 = 0;
      }

      if (var6) {
         var var8: Long = var4;
         if (var4 > this.size()) {
            var8 = this.size();
         }

         var var23: Long;
         if (var2 == var8) {
            var23 = -1L;
         } else {
            var var17: Segment = this.head;
            if (this.head != null) {
               var4 = 0L;
               var var25: Segment = this.head;
               if (this.size() - var2 < var2) {
                  var4 = this.size();

                  for (var25 = var17; var4 > var2; var4 -= (long)(var25.limit - var25.pos)) {
                     var25 = var25.prev;
                  }

                  if (var25 == null) {
                     return -1L;
                  }

                  var var12: Long = var2;
                  var2 = var4;

                  label71:
                  while (true) {
                     if (var2 >= var8) {
                        return -1L;
                     }

                     var var28: ByteArray = var25.data;
                     var var22: Int = (int)Math.min((long)var25.limit, (long)var25.pos + var8 - var2);

                     for (var6 = (int)((long)var25.pos + var12 - var2); var6 < var22; var6++) {
                        if (var28[var6] == var1) {
                           break label71;
                        }
                     }

                     var2 += (long)(var25.limit - var25.pos);
                     var25 = var25.next;
                     var12 = var2;
                  }
               } else {
                  label84:
                  while (true) {
                     var23 = (long)(var25.limit - var25.pos) + var4;
                     if ((long)(var25.limit - var25.pos) + var4 > var2) {
                        if (var25 == null) {
                           return -1L;
                        }

                        while (true) {
                           if (var4 >= var8) {
                              return -1L;
                           }

                           var var27: ByteArray = var25.data;
                           var var7: Int = (int)Math.min((long)var25.limit, (long)var25.pos + var8 - var4);

                           for (var6 = (int)((long)var25.pos + var2 - var4); var6 < var7; var6++) {
                              if (var27[var6] == var1) {
                                 var2 = var4;
                                 break label84;
                              }
                           }

                           var4 += (long)(var25.limit - var25.pos);
                           var25 = var25.next;
                           var2 = var4;
                        }
                     }

                     var25 = var25.next;
                     var4 = var23;
                  }
               }

               var23 = (long)(var6 - var25.pos) + var2;
            } else {
               var var26: Segment = null as Segment;
               var23 = -1L;
            }
         }

         return var23;
      } else {
         var var16: StringBuilder = new StringBuilder();
         var16.append("size=");
         var16.append(this.size());
         var16.append(" fromIndex=");
         var16.append(var2);
         var16.append(" toIndex=");
         var16.append(var4);
         throw (new IllegalArgumentException(var16.toString().toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public override fun indexOf(bytes: ByteString): Long {
      return this.indexOf(var1, 0L);
   }

   @Throws(java/io/IOException::class)
   public override fun indexOf(bytes: ByteString, fromIndex: Long): Long {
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

         if (!var4) {
            var var19: StringBuilder = new StringBuilder();
            var19.append("fromIndex < 0: ");
            var19.append(var2);
            throw (new IllegalArgumentException(var19.toString().toString())) as java.lang.Throwable;
         } else {
            var var15: Segment = this.head;
            if (this.head != null) {
               var var14: Segment = this.head;
               if (this.size() - var2 < var2) {
                  var8 = this.size();

                  for (var14 = var15; var8 > var2; var8 -= (long)(var14.limit - var14.pos)) {
                     var14 = var14.prev;
                  }

                  if (var14 != null) {
                     var var35: ByteArray = var1.internalArray$okio();
                     var var27: Byte = var35[0];
                     var var26: Int = var1.size();

                     for (long var31 = this.size() - (long)var26 + 1L; var8 < var31; var2 = var8) {
                        var var17: ByteArray = var14.data;
                        var var28: Int = (int)Math.min((long)var14.limit, (long)var14.pos + var31 - var8);

                        for (int var25 = (int)((long)var14.pos + var2 - var8); var25 < var28; var25++) {
                           if (var17[var25] == var27 && BufferKt.rangeEquals(var14, var25 + 1, var35, 1, var26)) {
                              return (long)(var25 - var14.pos) + var8;
                           }
                        }

                        var8 += (long)(var14.limit - var14.pos);
                        var14 = var14.next;
                     }
                  }
               } else {
                  while (true) {
                     var var10: Long = (long)(var14.limit - var14.pos) + var8;
                     if ((long)(var14.limit - var14.pos) + var8 > var2) {
                        if (var14 != null) {
                           var var34: ByteArray = var1.internalArray$okio();
                           var var5: Byte = var34[0];
                           var var6: Int = var1.size();

                           for (long var30 = this.size() - (long)var6 + 1L; var8 < var30; var2 = var8) {
                              var var16: ByteArray = var14.data;
                              var var7: Int = (int)Math.min((long)var14.limit, (long)var14.pos + var30 - var8);

                              for (int var23 = (int)((long)var14.pos + var2 - var8); var23 < var7; var23++) {
                                 if (var16[var23] == var5 && BufferKt.rangeEquals(var14, var23 + 1, var34, 1, var6)) {
                                    return (long)(var23 - var14.pos) + var8;
                                 }
                              }

                              var8 += (long)(var14.limit - var14.pos);
                              var14 = var14.next;
                           }
                        }
                        break;
                     }

                     var14 = var14.next;
                     var8 = var10;
                  }
               }
            } else {
               var var18: Segment = null as Segment;
            }

            return -1L;
         }
      } else {
         throw (new IllegalArgumentException("bytes is empty".toString())) as java.lang.Throwable;
      }
   }

   public override fun indexOfElement(targetBytes: ByteString): Long {
      return this.indexOfElement(var1, 0L);
   }

   public override fun indexOfElement(targetBytes: ByteString, fromIndex: Long): Long {
      var var10: Long = 0L;
      var var4: Boolean;
      if (var2 >= 0L) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      if (!var4) {
         var var22: StringBuilder = new StringBuilder();
         var22.append("fromIndex < 0: ");
         var22.append(var2);
         throw (new IllegalArgumentException(var22.toString().toString())) as java.lang.Throwable;
      } else {
         var var17: Segment = this.head;
         var var39: Long;
         if (this.head != null) {
            var var27: Int;
            label160: {
               label179: {
                  var var16: Segment = this.head;
                  if (this.size() - var2 < var2) {
                     var10 = this.size();

                     for (var16 = var17; var10 > var2; var10 -= (long)(var16.limit - var16.pos)) {
                        var16 = var16.prev;
                     }

                     if (var16 == null) {
                        return -1L;
                     }

                     if (var1.size() == 2) {
                        var var31: Byte = var1.getByte(0);
                        var var34: Byte = var1.getByte(1);

                        while (true) {
                           if (var10 >= this.size()) {
                              return -1L;
                           }

                           var var43: ByteArray = var16.data;
                           var27 = (int)((long)var16.pos + var2 - var10);

                           for (int var37 = var16.limit; var27 < var37; var27++) {
                              var var38: Byte = var43[var27];
                              var2 = var10;
                              var19 = var16;
                              var4 = var27;
                              if (var38 == var31) {
                                 break label179;
                              }

                              if (var38 == var34) {
                                 var2 = var10;
                                 var19 = var16;
                                 var4 = var27;
                                 break label179;
                              }
                           }

                           var10 += (long)(var16.limit - var16.pos);
                           var16 = var16.next;
                           var2 = var10;
                        }
                     }

                     var var20: ByteArray = var1.internalArray$okio();

                     label137:
                     while (true) {
                        if (var10 >= this.size()) {
                           return -1L;
                        }

                        var var42: ByteArray = var16.data;
                        var4 = (int)((long)var16.pos + var2 - var10);

                        for (int var30 = var16.limit; var4 < var30; var4++) {
                           var var33: Byte = var42[var4];
                           var var36: Int = var20.length;

                           for (int var26 = 0; var26 < var36; var26++) {
                              if (var33 == var20[var26]) {
                                 break label137;
                              }
                           }
                        }

                        var10 += (long)(var16.limit - var16.pos);
                        var16 = var16.next;
                        var2 = var10;
                     }
                  } else {
                     label157:
                     while (true) {
                        var39 = (long)(var16.limit - var16.pos) + var10;
                        if ((long)(var16.limit - var16.pos) + var10 > var2) {
                           if (var16 == null) {
                              return -1L;
                           }

                           if (var1.size() == 2) {
                              var var29: Byte = var1.getByte(0);
                              var var35: Byte = var1.getByte(1);

                              while (true) {
                                 if (var10 >= this.size()) {
                                    return -1L;
                                 }

                                 var var41: ByteArray = var16.data;
                                 var27 = (int)((long)var16.pos + var2 - var10);

                                 for (int var32 = var16.limit; var27 < var32; var27++) {
                                    var var9: Byte = var41[var27];
                                    var2 = var10;
                                    var19 = var16;
                                    var4 = var27;
                                    if (var9 == var29) {
                                       break label179;
                                    }

                                    if (var9 == var35) {
                                       var2 = var10;
                                       var19 = var16;
                                       var4 = var27;
                                       break label179;
                                    }
                                 }

                                 var10 += (long)(var16.limit - var16.pos);
                                 var16 = var16.next;
                                 var2 = var10;
                              }
                           }

                           var var18: ByteArray = var1.internalArray$okio();

                           while (true) {
                              if (var10 >= this.size()) {
                                 return -1L;
                              }

                              var var40: ByteArray = var16.data;
                              var4 = (int)((long)var16.pos + var2 - var10);

                              for (int var6 = var16.limit; var4 < var6; var4++) {
                                 var var8: Byte = var40[var4];
                                 var var7: Int = var18.length;

                                 for (int var5 = 0; var5 < var7; var5++) {
                                    if (var8 == var18[var5]) {
                                       break label157;
                                    }
                                 }
                              }

                              var10 += (long)(var16.limit - var16.pos);
                              var16 = var16.next;
                              var2 = var10;
                           }
                        }

                        var16 = var16.next;
                        var10 = var39;
                     }
                  }

                  var27 = var16.pos;
                  var2 = var10;
                  break label160;
               }

               var27 = var19.pos;
            }

            var39 = (long)(var4 - var27) + var2;
         } else {
            var var21: Segment = null as Segment;
            var39 = -1L;
         }

         return var39;
      }
   }

   public override fun inputStream(): InputStream {
      return new InputStream(this) {
         final Buffer this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public int available() {
            return (int)Math.min(this.this$0.size(), (long)Integer.MAX_VALUE);
         }

         @Override
         public void close() {
         }

         @Override
         public int read() {
            var var1: Int;
            if (this.this$0.size() > 0L) {
               var1 = this.this$0.readByte() and 255;
            } else {
               var1 = -1;
            }

            return var1;
         }

         @Override
         public int read(byte[] var1, int var2, int var3) {
            return this.this$0.read(var1, var2, var3);
         }

         @Override
         public java.lang.String toString() {
            var var1: StringBuilder = new StringBuilder();
            var1.append(this.this$0);
            var1.append(".inputStream()");
            return var1.toString();
         }
      };
   }

   public override fun isOpen(): Boolean {
      return true;
   }

   public fun md5(): ByteString {
      return this.digest("MD5");
   }

   public override fun outputStream(): OutputStream {
      return new OutputStream(this) {
         final Buffer this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void close() {
         }

         @Override
         public void flush() {
         }

         @Override
         public java.lang.String toString() {
            var var1: StringBuilder = new StringBuilder();
            var1.append(this.this$0);
            var1.append(".outputStream()");
            return var1.toString();
         }

         @Override
         public void write(int var1) {
            this.this$0.writeByte(var1);
         }

         @Override
         public void write(byte[] var1, int var2, int var3) {
            this.this$0.write(var1, var2, var3);
         }
      };
   }

   public override fun peek(): BufferedSource {
      return Okio.buffer(new PeekSource(this));
   }

   public override fun rangeEquals(offset: Long, bytes: ByteString): Boolean {
      return this.rangeEquals(var1, var3, 0, var3.size());
   }

   public override fun rangeEquals(offset: Long, bytes: ByteString, bytesOffset: Int, byteCount: Int): Boolean {
      var var7: Boolean = false;
      if (var1 >= 0L) {
         var7 = false;
         if (var4 >= 0) {
            var7 = false;
            if (var5 >= 0) {
               var7 = false;
               if (this.size() - var1 >= (long)var5) {
                  if (var3.size() - var4 < var5) {
                     var7 = false;
                  } else {
                     var var6: Int = 0;

                     while (true) {
                        if (var6 >= var5) {
                           var7 = true;
                           break;
                        }

                        if (this.getByte((long)var6 + var1) != var3.getByte(var4 + var6)) {
                           var7 = false;
                           break;
                        }

                        var6++;
                     }
                  }
               }
            }
         }
      }

      return var7;
   }

   @Throws(java/io/IOException::class)
   public override fun read(sink: ByteBuffer): Int {
      var var3: Segment = this.head;
      if (this.head != null) {
         var var2: Int = Math.min(var1.remaining(), var3.limit - var3.pos);
         var1.put(var3.data, var3.pos, var2);
         var3.pos += var2;
         this.size -= (long)var2;
         if (var3.pos == var3.limit) {
            this.head = var3.pop();
            SegmentPool.recycle(var3);
         }

         return var2;
      } else {
         return -1;
      }
   }

   public override fun read(sink: ByteArray): Int {
      return this.read(var1, 0, var1.length);
   }

   public override fun read(sink: ByteArray, offset: Int, byteCount: Int): Int {
      -Util.checkOffsetAndCount((long)var1.length, (long)var2, (long)var3);
      var var4: Segment = this.head;
      if (this.head != null) {
         var3 = Math.min(var3, this.head.limit - this.head.pos);
         ArraysKt.copyInto(var4.data, var1, var2, var4.pos, var4.pos + var3);
         var4.pos += var3;
         this.setSize$okio(this.size() - (long)var3);
         var2 = var3;
         if (var4.pos == var4.limit) {
            this.head = var4.pop();
            SegmentPool.recycle(var4);
            var2 = var3;
         }
      } else {
         var2 = -1;
      }

      return var2;
   }

   public override fun read(sink: Buffer, byteCount: Long): Long {
      var var4: Boolean;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         var var5: Long;
         if (this.size() == 0L) {
            var5 = -1L;
         } else {
            var5 = var2;
            if (var2 > this.size()) {
               var5 = this.size();
            }

            var1.write(this, var5);
         }

         return var5;
      } else {
         var var7: StringBuilder = new StringBuilder();
         var7.append("byteCount < 0: ");
         var7.append(var2);
         throw (new IllegalArgumentException(var7.toString().toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/IOException::class)
   public override fun readAll(sink: Sink): Long {
      var var2: Long = this.size();
      if (var2 > 0L) {
         var1.write(this, var2);
      }

      return var2;
   }

   fun readAndWriteUnsafe(): Buffer.UnsafeCursor {
      return readAndWriteUnsafe$default(this, null, 1, null);
   }

   public fun readAndWriteUnsafe(unsafeCursor: okio.Buffer.UnsafeCursor): okio.Buffer.UnsafeCursor {
      var var2: Boolean;
      if (var1.buffer == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var1.buffer = this;
         var1.readWrite = true;
         return var1;
      } else {
         throw (new IllegalStateException("already attached to a buffer".toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readByte(): Byte {
      if (this.size() != 0L) {
         var var5: Segment = this.head;
         var var2: Int = var5.limit;
         var var3: Int = var5.pos + 1;
         var var1: Byte = var5.data[var5.pos];
         this.setSize$okio(this.size() - 1L);
         if (var3 == var2) {
            this.head = var5.pop();
            SegmentPool.recycle(var5);
         } else {
            var5.pos = var3;
         }

         return var1;
      } else {
         throw (new EOFException()) as java.lang.Throwable;
      }
   }

   public override fun readByteArray(): ByteArray {
      return this.readByteArray(this.size());
   }

   @Throws(java/io/EOFException::class)
   public override fun readByteArray(byteCount: Long): ByteArray {
      var var3: Boolean;
      if (var1 >= 0L && var1 <= (long)Integer.MAX_VALUE) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (this.size() >= var1) {
            var var5: ByteArray = new byte[(int)var1];
            this.readFully(var5);
            return var5;
         } else {
            throw (new EOFException()) as java.lang.Throwable;
         }
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("byteCount: ");
         var4.append(var1);
         throw (new IllegalArgumentException(var4.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun readByteString(): ByteString {
      return this.readByteString(this.size());
   }

   @Throws(java/io/EOFException::class)
   public override fun readByteString(byteCount: Long): ByteString {
      var var3: Boolean;
      if (var1 >= 0L && var1 <= (long)Integer.MAX_VALUE) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         if (this.size() >= var1) {
            var var5: ByteString;
            if (var1 >= (long)4096) {
               var5 = this.snapshot((int)var1);
               this.skip(var1);
            } else {
               var5 = new ByteString(this.readByteArray(var1));
            }

            return var5;
         } else {
            throw (new EOFException()) as java.lang.Throwable;
         }
      } else {
         var var4: StringBuilder = new StringBuilder();
         var4.append("byteCount: ");
         var4.append(var1);
         throw (new IllegalArgumentException(var4.toString().toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readDecimalLong(): Long {
      var var9: Long = this.size();
      var var11: Long = 0L;
      if (var9 == 0L) {
         throw (new EOFException()) as java.lang.Throwable;
      } else {
         var var13: Long = -7L;
         var var7: Int = 0;
         var var6: Byte = 0;
         var var2: Boolean = false;

         while (true) {
            var var15: Segment = this.head;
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
                        var7 = var6 - var1;
                        if (var9 < -922337203685477580L || var9 == -922337203685477580L && (long)(var6 - var1) < var11) {
                           var var23: Buffer = new Buffer().writeDecimalLong(var9).writeByte(var1);
                           if (!var5) {
                              var23.readByte();
                           }

                           var var24: StringBuilder = new StringBuilder();
                           var24.append("Number too large: ");
                           var24.append(var23.readUtf8());
                           throw (new NumberFormatException(var24.toString())) as java.lang.Throwable;
                        }

                        var9 = var9 * 10L + (long)var7;
                        break label73;
                     }

                     if (var1 == (byte)45 && var3 == 0) {
                        var11--;
                        var5 = true;
                        break label73;
                     }

                     if (var3 == 0) {
                        var var22: StringBuilder = new StringBuilder();
                        var22.append("Expected leading [0-9] or '-' character but was 0x");
                        var22.append(-Util.toHexString(var1));
                        throw (new NumberFormatException(var22.toString())) as java.lang.Throwable;
                     }

                     var2 = true;
                  }

                  if (var4 == var8) {
                     this.head = var15.pop();
                     SegmentPool.recycle(var15);
                  } else {
                     var15.pos = var4;
                  }

                  if (!var2) {
                     var13 = var11;
                     var11 = var9;
                     var7 = var3;
                     var6 = var5;
                     if (this.head != null) {
                        break;
                     }
                  }

                  this.setSize$okio(this.size() - (long)var3);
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

   @Throws(java/io/IOException::class)
   public fun readFrom(input: InputStream): Buffer {
      this.readFrom(var1, java.lang.Long.MAX_VALUE, true);
      return this;
   }

   @Throws(java/io/IOException::class)
   public fun readFrom(input: InputStream, byteCount: Long): Buffer {
      var var4: Boolean;
      if (var2 >= 0L) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         this.readFrom(var1, var2, false);
         return this;
      } else {
         var var5: StringBuilder = new StringBuilder();
         var5.append("byteCount < 0: ");
         var5.append(var2);
         throw (new IllegalArgumentException(var5.toString().toString())) as java.lang.Throwable;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readFully(sink: Buffer, byteCount: Long) {
      if (this.size() >= var2) {
         var1.write(this, var2);
      } else {
         var1.write(this, this.size());
         throw (new EOFException()) as java.lang.Throwable;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readFully(sink: ByteArray) {
      var var2: Int = 0;

      while (var2 < var1.length) {
         var var3: Int = this.read(var1, var2, var1.length - var2);
         if (var3 == -1) {
            throw (new EOFException()) as java.lang.Throwable;
         }

         var2 += var3;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readHexadecimalUnsignedLong(): Long {
      if (this.size() == 0L) {
         throw (new EOFException()) as java.lang.Throwable;
      } else {
         var var5: Int = 0;
         var var8: Long = 0L;
         var var2: Boolean = false;

         var var3: Int;
         var var10: Long;
         do {
            var var13: Segment = this.head;
            var var12: ByteArray = var13.data;
            var var4: Int = var13.pos;
            var var7: Int = var13.limit;
            var10 = var8;
            var3 = var5;

            var var6: Boolean;
            while (true) {
               var6 = var2;
               if (var4 >= var7) {
                  break;
               }

               var var1: Byte = var12[var4];
               var var14: Int = (byte)48;
               if (var1 >= (byte)48 && var1 <= (byte)57) {
                  var14 = var1 - var14;
               } else {
                  var var15: Byte = (byte)97;
                  if (var1 < (byte)97 || var1 > (byte)102) {
                     var15 = (byte)65;
                     if (var1 < (byte)65 || var1 > (byte)70) {
                        if (var3 == 0) {
                           var var17: StringBuilder = new StringBuilder();
                           var17.append("Expected leading [0-9a-fA-F] character but was 0x");
                           var17.append(-Util.toHexString(var1));
                           throw (new NumberFormatException(var17.toString())) as java.lang.Throwable;
                        }

                        var6 = true;
                        break;
                     }
                  }

                  var14 = var1 - var15 + 10;
               }

               if ((-1152921504606846976L and var10) != 0L) {
                  var var19: Buffer = new Buffer().writeHexadecimalUnsignedLong(var10).writeByte(var1);
                  var var18: StringBuilder = new StringBuilder();
                  var18.append("Number too large: ");
                  var18.append(var19.readUtf8());
                  throw (new NumberFormatException(var18.toString())) as java.lang.Throwable;
               }

               var10 = var10 shl 4 or (long)var14;
               var4++;
               var3++;
            }

            if (var4 == var7) {
               this.head = var13.pop();
               SegmentPool.recycle(var13);
            } else {
               var13.pos = var4;
            }

            if (var6) {
               break;
            }

            var5 = var3;
            var2 = var6;
            var8 = var10;
         } while (this.head != null);

         this.setSize$okio(this.size() - (long)var3);
         return var10;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readInt(): Int {
      if (this.size() >= 4L) {
         var var8: Segment = this.head;
         var var1: Int = var8.limit;
         if ((long)(var8.limit - var8.pos) < 4L) {
            var1 = (this.readByte() and 255) shl 24 or (this.readByte() and 255) shl 16 or (this.readByte() and 255) shl 8 or this.readByte() and 255;
         } else {
            var var3: Int = var8.pos + 1;
            var var10: Byte = var8.data[var8.pos];
            var var4: Int = var3 + 1;
            var var11: Byte = var8.data[var3];
            var var6: Int = var4 + 1;
            var var12: Byte = var8.data[var4];
            var var5: Int = var6 + 1;
            var var13: Byte = var8.data[var6];
            this.setSize$okio(this.size() - 4L);
            if (var5 == var1) {
               this.head = var8.pop();
               SegmentPool.recycle(var8);
            } else {
               var8.pos = var5;
            }

            var1 = (var10 and 255) shl 24 or (var11 and 255) shl 16 or (var12 and 255) shl 8 or var13 and 255;
         }

         return var1;
      } else {
         throw (new EOFException()) as java.lang.Throwable;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readIntLe(): Int {
      return -Util.reverseBytes(this.readInt());
   }

   @Throws(java/io/EOFException::class)
   public override fun readLong(): Long {
      if (this.size() >= 8L) {
         var var22: Segment = this.head;
         var var1: Int = var22.limit;
         var var5: Long;
         if ((long)(var22.limit - var22.pos) < 8L) {
            var5 = ((long)this.readInt() and 4294967295L) shl 32 or 4294967295L and (long)this.readInt();
         } else {
            var var2: Int = var22.pos + 1;
            var5 = (long)var22.data[var22.pos];
            var var26: Int = var2 + 1;
            var var9: Long = (long)var22.data[var2];
            var2 = var26 + 1;
            var var11: Long = (long)var22.data[var26];
            var26 = var2 + 1;
            var var17: Long = (long)var22.data[var2];
            var var4: Int = var26 + 1;
            var var7: Long = (long)var22.data[var26];
            var2 = var4 + 1;
            var var19: Long = (long)var22.data[var4];
            var26 = var2 + 1;
            var var15: Long = (long)var22.data[var2];
            var2 = var26 + 1;
            var var13: Long = (long)var22.data[var26];
            this.setSize$okio(this.size() - 8L);
            if (var2 == var1) {
               this.head = var22.pop();
               SegmentPool.recycle(var22);
            } else {
               var22.pos = var2;
            }

            var5 = (var17 and 255L) shl 32 or (var5 and 255L) shl 56 or (var9 and 255L) shl 48 or (var11 and 255L) shl 40 or (var7 and 255L) shl 24 or (
               var19 and 255L
            ) shl 16 or (var15 and 255L) shl 8 or var13 and 255L;
         }

         return var5;
      } else {
         throw (new EOFException()) as java.lang.Throwable;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readLongLe(): Long {
      return -Util.reverseBytes(this.readLong());
   }

   @Throws(java/io/EOFException::class)
   public override fun readShort(): Short {
      if (this.size() >= 2L) {
         var var7: Segment = this.head;
         var var2: Int = var7.limit;
         var var1: Short;
         if (var7.limit - var7.pos < 2) {
            var1 = (short)((this.readByte() and 255) shl 8 or this.readByte() and 255);
         } else {
            var var3: Int = var7.pos + 1;
            var var9: Byte = var7.data[var7.pos];
            var var5: Int = var3 + 1;
            var var8: Byte = var7.data[var3];
            this.setSize$okio(this.size() - 2L);
            if (var5 == var2) {
               this.head = var7.pop();
               SegmentPool.recycle(var7);
            } else {
               var7.pos = var5;
            }

            var1 = (short)((var9 and 255) shl 8 or var8 and 255);
         }

         return var1;
      } else {
         throw (new EOFException()) as java.lang.Throwable;
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readShortLe(): Short {
      return -Util.reverseBytes(this.readShort());
   }

   @Throws(java/io/EOFException::class)
   public override fun readString(byteCount: Long, charset: Charset): String {
      var var12: Long;
      var var5: Byte = (byte)(if ((var12 = var1 - 0L) == 0L) 0 else (if (var12 < 0L) -1 else 1));
      var var4: Boolean;
      if (var1 >= 0L && var1 <= (long)Integer.MAX_VALUE) {
         var4 = true;
      } else {
         var4 = false;
      }

      if (var4) {
         if (this.size >= var1) {
            if (var5 == 0) {
               return "";
            } else {
               var var6: Segment = this.head;
               if ((long)var6.pos + var1 > (long)var6.limit) {
                  return new java.lang.String(this.readByteArray(var1), var3);
               } else {
                  var var9: java.lang.String = new java.lang.String(var6.data, var6.pos, (int)var1, var3);
                  var6.pos += (int)var1;
                  this.size -= var1;
                  if (var6.pos == var6.limit) {
                     this.head = var6.pop();
                     SegmentPool.recycle(var6);
                  }

                  return var9;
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

   public override fun readString(charset: Charset): String {
      return this.readString(this.size, var1);
   }

   fun readUnsafe(): Buffer.UnsafeCursor {
      return readUnsafe$default(this, null, 1, null);
   }

   public fun readUnsafe(unsafeCursor: okio.Buffer.UnsafeCursor): okio.Buffer.UnsafeCursor {
      var var2: Boolean;
      if (var1.buffer == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      if (var2) {
         var1.buffer = this;
         var1.readWrite = false;
         return var1;
      } else {
         throw (new IllegalStateException("already attached to a buffer".toString())) as java.lang.Throwable;
      }
   }

   public override fun readUtf8(): String {
      return this.readString(this.size, Charsets.UTF_8);
   }

   @Throws(java/io/EOFException::class)
   public override fun readUtf8(byteCount: Long): String {
      return this.readString(var1, Charsets.UTF_8);
   }

   @Throws(java/io/EOFException::class)
   public override fun readUtf8CodePoint(): Int {
      if (this.size() == 0L) {
         throw (new EOFException()) as java.lang.Throwable;
      } else {
         var var1: Byte = this.getByte(0L);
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
               this.skip(1L);
               return 65533;
            }

            var2 = var1 and 7;
            var3 = 4;
            var4 = 65536;
         }

         var var10: Long = this.size();
         var var8: Long = (long)var3;
         if (var10 < (long)var3) {
            var var12: StringBuilder = new StringBuilder();
            var12.append("size < ");
            var12.append((int)var3);
            var12.append(": ");
            var12.append(this.size());
            var12.append(" (to read code point prefixed 0x");
            var12.append(-Util.toHexString(var1));
            var12.append(')');
            throw (new EOFException(var12.toString())) as java.lang.Throwable;
         } else {
            while (true) {
               if (var5 >= var3) {
                  this.skip(var8);
                  if (var2 > 1114111) {
                     var2 = 65533;
                  } else if (55296 <= var2 && 57343 >= var2) {
                     var2 = 65533;
                  } else if (var2 < var4) {
                     var2 = 65533;
                  }
                  break;
               }

               var10 = (long)var5;
               var var7: Byte = this.getByte((long)var5);
               if ((var7 and 192) != 128) {
                  this.skip(var10);
                  var2 = 65533;
                  break;
               }

               var2 = var2 shl 6 or var7 and 63;
               var5++;
            }

            return var2;
         }
      }
   }

   @Throws(java/io/EOFException::class)
   public override fun readUtf8Line(): String? {
      var var1: Long = this.indexOf((byte)10);
      var var3: java.lang.String;
      if (var1 != -1L) {
         var3 = BufferKt.readUtf8Line(this, var1);
      } else if (this.size() != 0L) {
         var3 = this.readUtf8(this.size());
      } else {
         var3 = null;
      }

      return var3;
   }

   @Throws(java/io/EOFException::class)
   public override fun readUtf8LineStrict(): String {
      return this.readUtf8LineStrict(java.lang.Long.MAX_VALUE);
   }

   @Throws(java/io/EOFException::class)
   public override fun readUtf8LineStrict(limit: Long): String {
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
         var var7: Long = this.indexOf((byte)10, 0L, var5);
         var var12: java.lang.String;
         if (var7 != -1L) {
            var12 = BufferKt.readUtf8Line(this, var7);
         } else {
            if (var5 >= this.size() || this.getByte(var5 - 1L) != (byte)13 || this.getByte(var5) != var3) {
               var var13: Buffer = new Buffer();
               this.copyTo(var13, 0L, Math.min((long)32, this.size()));
               var var10: StringBuilder = new StringBuilder();
               var10.append("\\n not found: limit=");
               var10.append(Math.min(this.size(), var1));
               var10.append(" content=");
               var10.append(var13.readByteString().hex());
               var10.append('…');
               throw (new EOFException(var10.toString())) as java.lang.Throwable;
            }

            var12 = BufferKt.readUtf8Line(this, var5);
         }

         return var12;
      } else {
         var var9: StringBuilder = new StringBuilder();
         var9.append("limit < 0: ");
         var9.append(var1);
         throw (new IllegalArgumentException(var9.toString().toString())) as java.lang.Throwable;
      }
   }

   public override fun request(byteCount: Long): Boolean {
      var var3: Boolean;
      if (this.size >= var1) {
         var3 = true;
      } else {
         var3 = false;
      }

      return var3;
   }

   @Throws(java/io/EOFException::class)
   public override fun require(byteCount: Long) {
      if (this.size < var1) {
         throw (new EOFException()) as java.lang.Throwable;
      }
   }

   public override fun select(options: Options): Int {
      var var2: Int = BufferKt.selectPrefix$default(this, var1, false, 2, null);
      if (var2 == -1) {
         var2 = -1;
      } else {
         this.skip((long)var1.getByteStrings$okio()[var2].size());
      }

      return var2;
   }

   public fun sha1(): ByteString {
      return this.digest("SHA-1");
   }

   public fun sha256(): ByteString {
      return this.digest("SHA-256");
   }

   public fun sha512(): ByteString {
      return this.digest("SHA-512");
   }

   @Throws(java/io/EOFException::class)
   public override fun skip(byteCount: Long) {
      while (var1 > 0L) {
         var var8: Segment = this.head;
         if (this.head == null) {
            throw (new EOFException()) as java.lang.Throwable;
         }

         var var3: Int = (int)Math.min(var1, (long)(this.head.limit - this.head.pos));
         var var4: Long = this.size();
         var var6: Long = (long)var3;
         this.setSize$okio(var4 - (long)var3);
         var4 = var1 - var6;
         var8.pos += var3;
         var1 = var4;
         if (var8.pos == var8.limit) {
            this.head = var8.pop();
            SegmentPool.recycle(var8);
            var1 = var4;
         }
      }
   }

   public fun snapshot(): ByteString {
      var var1: Boolean;
      if (this.size() <= (long)Integer.MAX_VALUE) {
         var1 = true;
      } else {
         var1 = false;
      }

      if (var1) {
         return this.snapshot((int)this.size());
      } else {
         var var2: StringBuilder = new StringBuilder();
         var2.append("size > Int.MAX_VALUE: ");
         var2.append(this.size());
         throw (new IllegalStateException(var2.toString().toString())) as java.lang.Throwable;
      }
   }

   public fun snapshot(byteCount: Int): ByteString {
      var var5: ByteString;
      if (var1 == 0) {
         var5 = ByteString.EMPTY;
      } else {
         -Util.checkOffsetAndCount(this.size(), 0L, (long)var1);
         var var10: Segment = this.head;
         var var3: Int = 0;

         var var2: Int;
         for (var2 = 0; var3 < var1; var10 = var10.next) {
            if (var10.limit == var10.pos) {
               throw (new AssertionError("s.limit == s.pos")) as java.lang.Throwable;
            }

            var3 += var10.limit - var10.pos;
            var2++;
         }

         var var7: Array<ByteArray> = new byte[var2][];
         var var6: IntArray = new int[var2 * 2];
         var var11: Segment = this.head;
         var2 = 0;

         for (int var9 = 0; var9 < var1; var11 = var11.next) {
            var7[var2] = var11.data;
            var9 += var11.limit - var11.pos;
            var6[var2] = Math.min(var9, var1);
            var6[(var7 as Object[]).length + var2] = var11.pos;
            var11.shared = true;
            var2++;
         }

         var5 = new SegmentedByteString(var7, var6);
      }

      return var5;
   }

   public override fun timeout(): Timeout {
      return Timeout.NONE;
   }

   public override fun toString(): String {
      return this.snapshot().toString();
   }

   internal fun writableSegment(minimumCapacity: Int): Segment {
      var var2: Boolean = true;
      if (var1 < 1 || var1 > 8192) {
         var2 = false;
      }

      if (!var2) {
         throw (new IllegalArgumentException("unexpected capacity".toString())) as java.lang.Throwable;
      } else {
         var var3: Segment = this.head;
         if (this.head == null) {
            var3 = SegmentPool.take();
            this.head = var3;
            var3.prev = var3;
            var3.next = var3;
         } else {
            var3 = var3.prev;
            if (var3.limit + var1 > 8192 || !var3.owner) {
               var3 = var3.push(SegmentPool.take());
            }
         }

         return var3;
      }
   }

   @Throws(java/io/IOException::class)
   public override fun write(source: ByteBuffer): Int {
      var var3: Int = var1.remaining();
      var var2: Int = var3;

      while (var2 > 0) {
         var var5: Segment = this.writableSegment$okio(1);
         var var4: Int = Math.min(var2, 8192 - var5.limit);
         var1.get(var5.data, var5.limit, var4);
         var2 -= var4;
         var5.limit += var4;
      }

      this.size += (long)var3;
      return var3;
   }

   public open fun write(byteString: ByteString): Buffer {
      var1.write$okio(this, 0, var1.size());
      return this;
   }

   public open fun write(byteString: ByteString, offset: Int, byteCount: Int): Buffer {
      var1.write$okio(this, var2, var3);
      return this;
   }

   @Throws(java/io/IOException::class)
   public open fun write(source: Source, byteCount: Long): Buffer {
      while (var2 > 0L) {
         var var4: Long = var1.read(this, var2);
         if (var4 == -1L) {
            throw (new EOFException()) as java.lang.Throwable;
         }

         var2 -= var4;
      }

      return this;
   }

   public open fun write(source: ByteArray): Buffer {
      return this.write(var1, 0, var1.length);
   }

   public open fun write(source: ByteArray, offset: Int, byteCount: Int): Buffer {
      var var11: Long = (long)var1.length;
      var var9: Long = (long)var2;
      var var7: Long = (long)var3;
      -Util.checkOffsetAndCount(var11, var9, (long)var3);
      var var4: Int = var3 + var2;

      while (var2 < var4) {
         var var14: Segment = this.writableSegment$okio(1);
         var var6: Int = Math.min(var4 - var2, 8192 - var14.limit);
         var3 = var2 + var6;
         ArraysKt.copyInto(var1, var14.data, var14.limit, var2, var2 + var6);
         var14.limit += var6;
         var2 = var3;
      }

      this.setSize$okio(this.size() + var7);
      return this;
   }

   public override fun write(source: Buffer, byteCount: Long) {
      var var4: Boolean;
      if (var1 != this) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      if (!var4) {
         throw (new IllegalArgumentException("source == this".toString())) as java.lang.Throwable;
      } else {
         -Util.checkOffsetAndCount(var1.size(), 0L, var2);

         while (var2 > 0L) {
            var var7: Segment = var1.head;
            var4 = var7.limit;
            var7 = var1.head;
            if (var2 < (long)(var4 - var7.pos)) {
               var7 = this.head;
               if (this.head != null) {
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
                     this.setSize$okio(this.size() + var2);
                     break;
                  }
               }

               var7 = var1.head;
               var1.head = var7.split((int)var2);
            }

            var7 = var1.head;
            var var11: Long = (long)(var7.limit - var7.pos);
            var1.head = var7.pop();
            var var8: Segment = this.head;
            if (this.head == null) {
               this.head = var7;
               var7.prev = var7;
               var7.next = var7.prev;
            } else {
               var var17: Segment = var8.prev;
               var17.push(var7).compact();
            }

            var1.setSize$okio(var1.size() - var11);
            this.setSize$okio(this.size() + var11);
            var2 -= var11;
         }
      }
   }

   @Throws(java/io/IOException::class)
   public override fun writeAll(source: Source): Long {
      var var2: Long = 0L;

      while (true) {
         var var4: Long = var1.read(this, (long)8192);
         if (var4 == -1L) {
            return var2;
         }

         var2 += var4;
      }
   }

   public open fun writeByte(b: Int): Buffer {
      var var4: Segment = this.writableSegment$okio(1);
      var4.data[var4.limit++] = (byte)var1;
      this.setSize$okio(this.size() + 1L);
      return this;
   }

   public open fun writeDecimalLong(v: Long): Buffer {
      var var16: Long;
      var var5: Int = if ((var16 = var1 - 0L) == 0L) 0 else (if (var16 < 0L) -1 else 1);
      var var9: Buffer;
      if (var1 == 0L) {
         var9 = this.writeByte(48);
      } else {
         var var4: Boolean = false;
         var var3: Int = 1;
         var var7: Long = var1;
         if (var5 < 0) {
            var7 = -var1;
            if (-var1 < 0L) {
               return this.writeUtf8("-9223372036854775808");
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

         var var14: Segment = this.writableSegment$okio(var5);
         var var10: ByteArray = var14.data;
         var3 = var14.limit + var5;

         while (var7 != 0L) {
            var1 = (long)10;
            var var6: Int = (int)(var7 % (long)10);
            var3--;
            var10[var3] = BufferKt.getHEX_DIGIT_BYTES()[var6];
            var7 /= var1;
         }

         if (var4) {
            var10[var3 - 1] = (byte)45;
         }

         var14.limit += var5;
         this.setSize$okio(this.size() + (long)var5);
         var9 = this;
      }

      return var9;
   }

   public open fun writeHexadecimalUnsignedLong(v: Long): Buffer {
      var var8: Buffer;
      if (var1 == 0L) {
         var8 = this.writeByte(48);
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
         );
         var var9: Segment = this.writableSegment$okio(
            (int)(
               (
                     (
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
         var var20: ByteArray = var9.data;
         var var3: Int = var9.limit + var4 - 1;

         for (int var5 = var9.limit; var3 >= var5; var3--) {
            var20[var3] = BufferKt.getHEX_DIGIT_BYTES()[(int)(15L and var1)];
            var1 >>>= 4;
         }

         var9.limit += var4;
         this.setSize$okio(this.size() + (long)var4);
         var8 = this;
      }

      return var8;
   }

   public open fun writeInt(i: Int): Buffer {
      var var5: Segment = this.writableSegment$okio(4);
      var var3: Int = var5.limit + 1;
      var5.data[var5.limit] = (byte)(var1 ushr 24 and 255);
      var var6: Int = var3 + 1;
      var5.data[var3] = (byte)(var1 ushr 16 and 255);
      var3 = var6 + 1;
      var5.data[var6] = (byte)(var1 ushr 8 and 255);
      var5.data[var3] = (byte)(var1 and 255);
      var5.limit = var3 + 1;
      this.setSize$okio(this.size() + 4L);
      return this;
   }

   public open fun writeIntLe(i: Int): Buffer {
      return this.writeInt(-Util.reverseBytes(var1));
   }

   public open fun writeLong(v: Long): Buffer {
      var var5: Segment = this.writableSegment$okio(8);
      var var4: Int = var5.limit + 1;
      var5.data[var5.limit] = (byte)((int)(var1 ushr 56 and 255L));
      var var7: Int = var4 + 1;
      var5.data[var4] = (byte)((int)(var1 ushr 48 and 255L));
      var4 = var7 + 1;
      var5.data[var7] = (byte)((int)(var1 ushr 40 and 255L));
      var7 = var4 + 1;
      var5.data[var4] = (byte)((int)(var1 ushr 32 and 255L));
      var4 = var7 + 1;
      var5.data[var7] = (byte)((int)(var1 ushr 24 and 255L));
      var7 = var4 + 1;
      var5.data[var4] = (byte)((int)(var1 ushr 16 and 255L));
      var4 = var7 + 1;
      var5.data[var7] = (byte)((int)(var1 ushr 8 and 255L));
      var5.data[var4] = (byte)((int)(var1 and 255L));
      var5.limit = var4 + 1;
      this.setSize$okio(this.size() + 8L);
      return this;
   }

   public open fun writeLongLe(v: Long): Buffer {
      return this.writeLong(-Util.reverseBytes(var1));
   }

   public open fun writeShort(s: Int): Buffer {
      var var5: Segment = this.writableSegment$okio(2);
      var var2: Int = var5.limit + 1;
      var5.data[var5.limit] = (byte)(var1 ushr 8 and 255);
      var5.data[var2] = (byte)(var1 and 255);
      var5.limit = var2 + 1;
      this.setSize$okio(this.size() + 2L);
      return this;
   }

   public open fun writeShortLe(s: Int): Buffer {
      return this.writeShort(-Util.reverseBytes((short)var1));
   }

   public open fun writeString(string: String, beginIndex: Int, endIndex: Int, charset: Charset): Buffer {
      var var5: Boolean;
      if (var2 >= 0) {
         var5 = true;
      } else {
         var5 = false;
      }

      if (var5) {
         if (var3 >= var2) {
            var5 = true;
         } else {
            var5 = false;
         }

         if (var5) {
            if (var3 <= var1.length()) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var5) {
               if (var4 == Charsets.UTF_8) {
                  return this.writeUtf8(var1, var2, var3);
               } else {
                  var1 = var1.substring(var2, var3);
                  Objects.requireNonNull(var1, "null cannot be cast to non-null type java.lang.String");
                  var var10: ByteArray = var1.getBytes(var4);
                  return this.write(var10, 0, var10.length);
               }
            } else {
               var var11: StringBuilder = new StringBuilder();
               var11.append("endIndex > string.length: ");
               var11.append(var3);
               var11.append(" > ");
               var11.append(var1.length());
               throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
            }
         } else {
            var var8: StringBuilder = new StringBuilder();
            var8.append("endIndex < beginIndex: ");
            var8.append(var3);
            var8.append(" < ");
            var8.append(var2);
            throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
         }
      } else {
         var var7: StringBuilder = new StringBuilder();
         var7.append("beginIndex < 0: ");
         var7.append(var2);
         throw (new IllegalArgumentException(var7.toString().toString())) as java.lang.Throwable;
      }
   }

   public open fun writeString(string: String, charset: Charset): Buffer {
      return this.writeString(var1, 0, var1.length(), var2);
   }

   @Throws(java/io/IOException::class)
   fun writeTo(var1: OutputStream): Buffer {
      return writeTo$default(this, var1, 0L, 2, null);
   }

   @Throws(java/io/IOException::class)
   public fun writeTo(out: OutputStream, byteCount: Long): Buffer {
      -Util.checkOffsetAndCount(this.size, 0L, var2);
      var var9: Segment = this.head;

      while (var2 > 0L) {
         var var4: Int = (int)Math.min(var2, (long)(var9.limit - var9.pos));
         var1.write(var9.data, var9.pos, var4);
         var9.pos += var4;
         var var5: Long = (long)var4;
         this.size -= (long)var4;
         var var11: Long = var2 - (long)var4;
         var2 -= var5;
         if (var9.pos == var9.limit) {
            var var10: Segment = var9.pop();
            this.head = var10;
            SegmentPool.recycle(var9);
            var9 = var10;
            var2 = var11;
         }
      }

      return this;
   }

   public open fun writeUtf8(string: String): Buffer {
      return this.writeUtf8(var1, 0, var1.length());
   }

   public open fun writeUtf8(string: String, beginIndex: Int, endIndex: Int): Buffer {
      var var4: Boolean;
      if (var2 >= 0) {
         var4 = 1;
      } else {
         var4 = 0;
      }

      if (!var4) {
         var var11: StringBuilder = new StringBuilder();
         var11.append("beginIndex < 0: ");
         var11.append(var2);
         throw (new IllegalArgumentException(var11.toString().toString())) as java.lang.Throwable;
      } else {
         if (var3 >= var2) {
            var4 = (boolean)1;
         } else {
            var4 = (boolean)0;
         }

         if (!var4) {
            var var10: StringBuilder = new StringBuilder();
            var10.append("endIndex < beginIndex: ");
            var10.append(var3);
            var10.append(" < ");
            var10.append(var2);
            throw (new IllegalArgumentException(var10.toString().toString())) as java.lang.Throwable;
         } else {
            if (var3 <= var1.length()) {
               var4 = (boolean)1;
            } else {
               var4 = (boolean)0;
            }

            if (!var4) {
               var var23: StringBuilder = new StringBuilder();
               var23.append("endIndex > string.length: ");
               var23.append(var3);
               var23.append(" > ");
               var23.append(var1.length());
               throw (new IllegalArgumentException(var23.toString().toString())) as java.lang.Throwable;
            } else {
               while (var2 < var3) {
                  var var6: Char = var1.charAt(var2);
                  if (var6 < 128) {
                     var var9: Segment = this.writableSegment$okio(1);
                     var var22: ByteArray = var9.data;
                     var var7: Int = var9.limit - var2;
                     var var19: Int = Math.min(var3, 8192 - (var9.limit - var2));
                     var4 = var2 + 1;
                     var22[var2 + var7] = (byte)var6;

                     for (var2 = var4; var2 < var19; var2++) {
                        var var17: Char = var1.charAt(var2);
                        if (var17 >= 128) {
                           break;
                        }

                        var22[var2 + var7] = (byte)var17;
                     }

                     var4 = var7 + var2 - var9.limit;
                     var9.limit = var9.limit + (var7 + var2 - var9.limit);
                     this.setSize$okio(this.size() + (long)var4);
                  } else {
                     if (var6 < 2048) {
                        var var8: Segment = this.writableSegment$okio(2);
                        var8.data[var8.limit] = (byte)(var6 shr 6 or 192);
                        var8.data[var8.limit + 1] = (byte)(var6 and 63 or 128);
                        var8.limit += 2;
                        this.setSize$okio(this.size() + 2L);
                     } else {
                        if (var6 >= '\ud800' && var6 <= '\udfff') {
                           var var5: Int = var2 + 1;
                           var var14: Char;
                           if (var2 + 1 < var3) {
                              var14 = var1.charAt(var5);
                           } else {
                              var14 = 0;
                           }

                           if (var6 <= '\udbff' && 56320 <= var14 && 57343 >= var14) {
                              var14 = ((var6 and 1023) shl 10 or var14 and 1023) + 65536;
                              var var21: Segment = this.writableSegment$okio(4);
                              var21.data[var21.limit] = (byte)(var14 shr 18 or 240);
                              var21.data[var21.limit + 1] = (byte)(var14 shr 12 and 63 or 128);
                              var21.data[var21.limit + 2] = (byte)(var14 shr 6 and 63 or 128);
                              var21.data[var21.limit + 3] = (byte)(var14 and 63 or 128);
                              var21.limit += 4;
                              this.setSize$okio(this.size() + 4L);
                              var2 += 2;
                              continue;
                           }

                           this.writeByte(63);
                           var2 = var5;
                           continue;
                        }

                        var var20: Segment = this.writableSegment$okio(3);
                        var20.data[var20.limit] = (byte)(var6 shr 12 or 224);
                        var20.data[var20.limit + 1] = (byte)(63 and var6 shr 6 or 128);
                        var20.data[var20.limit + 2] = (byte)(var6 and 63 or 128);
                        var20.limit += 3;
                        this.setSize$okio(this.size() + 3L);
                     }

                     var2++;
                  }
               }

               return this;
            }
         }
      }
   }

   public open fun writeUtf8CodePoint(codePoint: Int): Buffer {
      if (var1 < 128) {
         this.writeByte(var1);
      } else if (var1 < 2048) {
         var var2: Segment = this.writableSegment$okio(2);
         var2.data[var2.limit] = (byte)(var1 shr 6 or 192);
         var2.data[var2.limit + 1] = (byte)(var1 and 63 or 128);
         var2.limit += 2;
         this.setSize$okio(this.size() + 2L);
      } else if (55296 <= var1 && 57343 >= var1) {
         this.writeByte(63);
      } else if (var1 < 65536) {
         var var3: Segment = this.writableSegment$okio(3);
         var3.data[var3.limit] = (byte)(var1 shr 12 or 224);
         var3.data[var3.limit + 1] = (byte)(var1 shr 6 and 63 or 128);
         var3.data[var3.limit + 2] = (byte)(var1 and 63 or 128);
         var3.limit += 3;
         this.setSize$okio(this.size() + 3L);
      } else {
         if (var1 > 1114111) {
            var var5: StringBuilder = new StringBuilder();
            var5.append("Unexpected code point: 0x");
            var5.append(-Util.toHexString(var1));
            throw (new IllegalArgumentException(var5.toString())) as java.lang.Throwable;
         }

         var var4: Segment = this.writableSegment$okio(4);
         var4.data[var4.limit] = (byte)(var1 shr 18 or 240);
         var4.data[var4.limit + 1] = (byte)(var1 shr 12 and 63 or 128);
         var4.data[var4.limit + 2] = (byte)(var1 shr 6 and 63 or 128);
         var4.data[var4.limit + 3] = (byte)(var1 and 63 or 128);
         var4.limit += 4;
         this.setSize$okio(this.size() + 4L);
      }

      return this;
   }

   class UnsafeCursor : Closeable {
      public final var buffer: Buffer?
         private set
      public final var data: ByteArray?
         private set
      public final var end: Int
         private set
      public final var offset: Long = -1L
         private set
      public final var readWrite: Boolean
         private set
      private final var segment: Segment?
      public final var start: Int = -1
         private set


      public override fun close() {
         var var1: Boolean;
         if (this.buffer != null) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            this.buffer = null as Buffer;
            this.segment = null as Segment;
            this.offset = -1L;
            this.data = null as byte[];
            this.start = -1;
            this.end = -1;
         } else {
            throw (new IllegalStateException("not attached to a buffer".toString())) as java.lang.Throwable;
         }
      }

      public fun expandBuffer(minByteCount: Int): Long {
         var var2: Boolean;
         if (var1 > 0) {
            var2 = true;
         } else {
            var2 = false;
         }

         if (var2) {
            if (var1 <= 8192) {
               var2 = true;
            } else {
               var2 = false;
            }

            if (var2) {
               var var13: Buffer = this.buffer;
               if (this.buffer != null) {
                  if (this.readWrite) {
                     var var6: Long = this.buffer.size();
                     var var9: Segment = var13.writableSegment$okio(var1);
                     var1 = 8192 - var9.limit;
                     var9.limit = 8192;
                     var var4: Long = (long)var1;
                     var13.setSize$okio(var6 + (long)var1);
                     this.segment = var9;
                     this.offset = var6;
                     this.data = var9.data;
                     this.start = 8192 - var1;
                     this.end = 8192;
                     return var4;
                  } else {
                     throw (new IllegalStateException("expandBuffer() only permitted for read/write buffers".toString())) as java.lang.Throwable;
                  }
               } else {
                  throw (new IllegalStateException("not attached to a buffer".toString())) as java.lang.Throwable;
               }
            } else {
               var var12: StringBuilder = new StringBuilder();
               var12.append("minByteCount > Segment.SIZE: ");
               var12.append(var1);
               throw (new IllegalArgumentException(var12.toString().toString())) as java.lang.Throwable;
            }
         } else {
            var var8: StringBuilder = new StringBuilder();
            var8.append("minByteCount <= 0: ");
            var8.append(var1);
            throw (new IllegalArgumentException(var8.toString().toString())) as java.lang.Throwable;
         }
      }

      public fun next(): Int {
         var var2: Long = this.offset;
         var var4: Buffer = this.buffer;
         var var1: Boolean;
         if (var2 != var4.size()) {
            var1 = true;
         } else {
            var1 = false;
         }

         if (var1) {
            if (this.offset == -1L) {
               var2 = 0L;
            } else {
               var2 = this.offset + (long)(this.end - this.start);
            }

            return this.seek(var2);
         } else {
            throw (new IllegalStateException("no more bytes".toString())) as java.lang.Throwable;
         }
      }

      public fun resizeBuffer(newSize: Long): Long {
         var var12: Buffer = this.buffer;
         if (this.buffer != null) {
            if (!this.readWrite) {
               throw (new IllegalStateException("resizeBuffer() only permitted for read/write buffers".toString())) as java.lang.Throwable;
            } else {
               var var8: Long = this.buffer.size();
               var var20: Long;
               var var3: Byte = (byte)(if ((var20 = var1 - var8) == 0L) 0 else (if (var20 < 0L) -1 else 1));
               if (var1 <= var8) {
                  var var14: Boolean;
                  if (var1 >= 0L) {
                     var14 = true;
                  } else {
                     var14 = false;
                  }

                  if (!var14) {
                     var var17: StringBuilder = new StringBuilder();
                     var17.append("newSize < 0: ");
                     var17.append(var1);
                     throw (new IllegalArgumentException(var17.toString().toString())) as java.lang.Throwable;
                  }

                  var var6: Long = var8 - var1;

                  while (var6 > 0L) {
                     var var13: Segment = var12.head;
                     var var18: Segment = var13.prev;
                     var var10: Long = (long)(var18.limit - var18.pos);
                     if ((long)(var18.limit - var18.pos) > var6) {
                        var18.limit -= (int)var6;
                        break;
                     }

                     var12.head = var18.pop();
                     SegmentPool.recycle(var18);
                     var6 -= var10;
                  }

                  this.segment = null as Segment;
                  this.offset = var1;
                  this.data = null as byte[];
                  this.start = -1;
                  this.end = -1;
               } else if (var3 > 0) {
                  var var16: Long = var1 - var8;
                  var var15: Boolean = true;

                  while (var16 > 0L) {
                     var var19: Segment = var12.writableSegment$okio(1);
                     var var5: Int = (int)Math.min(var16, (long)(8192 - var19.limit));
                     var19.limit += var5;
                     var16 -= (long)var5;
                     var var4: Boolean = var15;
                     if (var15) {
                        this.segment = var19;
                        this.offset = var8;
                        this.data = var19.data;
                        this.start = var19.limit - var5;
                        this.end = var19.limit;
                        var4 = false;
                     }

                     var15 = var4;
                  }
               }

               var12.setSize$okio(var1);
               return var8;
            }
         } else {
            throw (new IllegalStateException("not attached to a buffer".toString())) as java.lang.Throwable;
         }
      }

      public fun seek(offset: Long): Int {
         var var16: Buffer = this.buffer;
         if (this.buffer == null) {
            throw (new IllegalStateException("not attached to a buffer".toString())) as java.lang.Throwable;
         } else if (var1 < (long)-1 || var1 > this.buffer.size()) {
            var var24: StringCompanionObject = StringCompanionObject.INSTANCE;
            var var25: java.lang.String = java.lang.String.format("offset=%s > size=%s", Arrays.copyOf(new Object[]{var1, var16.size()}, 2));
            throw (new ArrayIndexOutOfBoundsException(var25)) as java.lang.Throwable;
         } else if (var1 != -1L && var1 != var16.size()) {
            var var10: Long = var16.size();
            var var15: Segment = var16.head;
            var var14: Segment = var16.head;
            var var17: Segment = this.segment;
            var var4: Long = 0L;
            var var6: Long = var10;
            var var12: Segment = var16.head;
            var var13: Segment = var16.head;
            if (this.segment != null) {
               var4 = this.offset;
               var var3: Int = this.start;
               var4 = var4 - (long)(var3 - var17.pos);
               if (var4 - (long)(var3 - var17.pos) > var1) {
                  var13 = this.segment;
                  var6 = var4;
                  var4 = 0L;
                  var12 = var15;
               } else {
                  var12 = this.segment;
                  var13 = var14;
                  var6 = var10;
               }
            }

            var var21: Long = var6;
            if (var6 - var1 > var1 - var4) {
               var13 = var12;

               while (true) {
                  var6 = var4;
                  var12 = var13;
                  if (var1 < (long)(var13.limit - var13.pos) + var4) {
                     break;
                  }

                  var4 += (long)(var13.limit - var13.pos);
                  var13 = var13.next;
               }
            } else {
               while (var21 > var1) {
                  var13 = var13.prev;
                  var21 -= (long)(var13.limit - var13.pos);
               }

               var6 = var21;
               var12 = var13;
            }

            var13 = var12;
            if (this.readWrite) {
               var13 = var12;
               if (var12.shared) {
                  var13 = var12.unsharedCopy();
                  if (var16.head === var12) {
                     var16.head = var13;
                  }

                  var13 = var12.push(var13);
                  var12 = var13.prev;
                  var12.pop();
               }
            }

            this.segment = var13;
            this.offset = var1;
            this.data = var13.data;
            this.start = var13.pos + (int)(var1 - var6);
            var var18: Int = var13.limit;
            this.end = var13.limit;
            return var18 - this.start;
         } else {
            this.segment = null as Segment;
            this.offset = var1;
            this.data = null as byte[];
            this.start = -1;
            this.end = -1;
            return -1;
         }
      }
   }
}
