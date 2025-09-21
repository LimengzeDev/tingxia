package com.google.common.hash;

import com.google.common.primitives.UnsignedBytes;
import com.google.errorprone.annotations.Immutable;
import java.io.Serializable;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@Immutable
final class Murmur3_128HashFunction extends AbstractHashFunction implements Serializable {
   static final HashFunction GOOD_FAST_HASH_128 = new Murmur3_128HashFunction(Hashing.GOOD_FAST_HASH_SEED);
   static final HashFunction MURMUR3_128 = new Murmur3_128HashFunction(0);
   private static final long serialVersionUID = 0L;
   private final int seed;

   Murmur3_128HashFunction(int var1) {
      this.seed = var1;
   }

   @Override
   public int bits() {
      return 128;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var4 = var1 instanceof Murmur3_128HashFunction;
      boolean var3 = false;
      boolean var2 = var3;
      if (var4) {
         var1 = var1;
         var2 = var3;
         if (this.seed == var1.seed) {
            var2 = true;
         }
      }

      return var2;
   }

   @Override
   public int hashCode() {
      return this.getClass().hashCode() ^ this.seed;
   }

   @Override
   public Hasher newHasher() {
      return new Murmur3_128HashFunction.Murmur3_128Hasher(this.seed);
   }

   @Override
   public String toString() {
      int var1 = this.seed;
      StringBuilder var2 = new StringBuilder(32);
      var2.append("Hashing.murmur3_128(");
      var2.append(var1);
      var2.append(")");
      return var2.toString();
   }

   private static final class Murmur3_128Hasher extends AbstractStreamingHasher {
      private static final long C1 = -8663945395140668459L;
      private static final long C2 = 5545529020109919103L;
      private static final int CHUNK_SIZE = 16;
      private long h1;
      private long h2;
      private int length;

      Murmur3_128Hasher(int var1) {
         super(16);
         long var2 = (long)var1;
         this.h1 = var2;
         this.h2 = var2;
         this.length = 0;
      }

      private void bmix64(long var1, long var3) {
         long var5 = this.h1;
         var1 = mixK1(var1) ^ var5;
         this.h1 = var1;
         var5 = Long.rotateLeft(var1, 27);
         this.h1 = var5;
         var1 = this.h2;
         var5 += var1;
         this.h1 = var5;
         this.h1 = var5 * 5L + 1390208809L;
         var1 = mixK2(var3) ^ var1;
         this.h2 = var1;
         var1 = Long.rotateLeft(var1, 31);
         this.h2 = var1;
         var1 += this.h1;
         this.h2 = var1;
         this.h2 = var1 * 5L + 944331445L;
      }

      private static long fmix64(long var0) {
         var0 = (var0 ^ var0 >>> 33) * -49064778989728563L;
         var0 = (var0 ^ var0 >>> 33) * -4265267296055464877L;
         return var0 ^ var0 >>> 33;
      }

      private static long mixK1(long var0) {
         return Long.rotateLeft(var0 * -8663945395140668459L, 31) * 5545529020109919103L;
      }

      private static long mixK2(long var0) {
         return Long.rotateLeft(var0 * 5545529020109919103L, 33) * -8663945395140668459L;
      }

      @Override
      protected HashCode makeHash() {
         long var2 = this.h1;
         int var1 = this.length;
         long var4 = var2 ^ (long)var1;
         this.h1 = var4;
         var2 = this.h2 ^ (long)var1;
         this.h2 = var2;
         var4 += var2;
         this.h1 = var4;
         this.h2 = var2 + var4;
         this.h1 = fmix64(var4);
         var2 = fmix64(this.h2);
         this.h2 = var2;
         var4 = this.h1 + var2;
         this.h1 = var4;
         this.h2 = var2 + var4;
         return HashCode.fromBytesNoCopy(ByteBuffer.wrap(new byte[16]).order(ByteOrder.LITTLE_ENDIAN).putLong(this.h1).putLong(this.h2).array());
      }

      @Override
      protected void process(ByteBuffer var1) {
         this.bmix64(var1.getLong(), var1.getLong());
         this.length += 16;
      }

      @Override
      protected void processRemaining(ByteBuffer var1) {
         long var14;
         long var21;
         label90: {
            label89: {
               label104: {
                  label105: {
                     label106: {
                        label107: {
                           label108: {
                              label109: {
                                 label110: {
                                    label111: {
                                       label112: {
                                          label70: {
                                             label69: {
                                                this.length = this.length + var1.remaining();
                                                int var2 = var1.remaining();
                                                var21 = 0L;
                                                switch (var2) {
                                                   case 1:
                                                      var14 = 0L;
                                                      break label104;
                                                   case 2:
                                                      var14 = 0L;
                                                      break label106;
                                                   case 3:
                                                      var14 = 0L;
                                                      break label108;
                                                   case 4:
                                                      var14 = 0L;
                                                      break label110;
                                                   case 5:
                                                      var14 = 0L;
                                                      break label112;
                                                   case 6:
                                                      var14 = 0L;
                                                      break label69;
                                                   case 7:
                                                      var14 = (long)UnsignedBytes.toInt(var1.get(6)) << 48 ^ 0L;
                                                      break label69;
                                                   case 8:
                                                      var14 = 0L;
                                                      break label89;
                                                   case 9:
                                                      var14 = 0L;
                                                      break label105;
                                                   case 10:
                                                      var14 = 0L;
                                                      break label107;
                                                   case 11:
                                                      var14 = 0L;
                                                      break label109;
                                                   case 12:
                                                      var14 = 0L;
                                                      break label111;
                                                   case 13:
                                                      var14 = 0L;
                                                      break label70;
                                                   case 14:
                                                      var14 = 0L;
                                                      break;
                                                   case 15:
                                                      var14 = (long)UnsignedBytes.toInt(var1.get(14)) << 48 ^ 0L;
                                                      break;
                                                   default:
                                                      throw new AssertionError("Should never get here.");
                                                }

                                                var14 ^= (long)UnsignedBytes.toInt(var1.get(13)) << 40;
                                                break label70;
                                             }

                                             var14 ^= (long)UnsignedBytes.toInt(var1.get(5)) << 40;
                                             break label112;
                                          }

                                          var14 ^= (long)UnsignedBytes.toInt(var1.get(12)) << 32;
                                          break label111;
                                       }

                                       var14 ^= (long)UnsignedBytes.toInt(var1.get(4)) << 32;
                                       break label110;
                                    }

                                    var14 ^= (long)UnsignedBytes.toInt(var1.get(11)) << 24;
                                    break label109;
                                 }

                                 var14 ^= (long)UnsignedBytes.toInt(var1.get(3)) << 24;
                                 break label108;
                              }

                              var14 ^= (long)UnsignedBytes.toInt(var1.get(10)) << 16;
                              break label107;
                           }

                           var14 ^= (long)UnsignedBytes.toInt(var1.get(2)) << 16;
                           break label106;
                        }

                        var14 ^= (long)UnsignedBytes.toInt(var1.get(9)) << 8;
                        break label105;
                     }

                     var14 ^= (long)UnsignedBytes.toInt(var1.get(1)) << 8;
                     break label104;
                  }

                  var14 ^= (long)UnsignedBytes.toInt(var1.get(8));
                  break label89;
               }

               long var7 = (long)UnsignedBytes.toInt(var1.get(0)) ^ var14;
               var14 = var21;
               var21 = var7;
               break label90;
            }

            var21 = var1.getLong() ^ 0L;
         }

         this.h1 = this.h1 ^ mixK1(var21);
         this.h2 = this.h2 ^ mixK2(var14);
      }
   }
}
