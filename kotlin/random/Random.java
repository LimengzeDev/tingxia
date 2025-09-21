package kotlin.random

import java.io.Serializable
import kotlin.internal.PlatformImplementationsKt

abstract class Random {
   @JvmStatic
   public Random.Default Default = new Random.Default(null);
   @JvmStatic
   private Random defaultRandom = PlatformImplementationsKt.IMPLEMENTATIONS.defaultPlatformRandom();

   public abstract fun nextBits(bitCount: Int): Int {
   }

   public open fun nextBoolean(): Boolean {
      var var1: Boolean = true;
      if (this.nextBits(1) == 0) {
         var1 = false;
      }

      return var1;
   }

   public open fun nextBytes(size: Int): ByteArray {
      return this.nextBytes(new byte[var1]);
   }

   public open fun nextBytes(array: ByteArray): ByteArray {
      return this.nextBytes(var1, 0, var1.length);
   }

   public open fun nextBytes(array: ByteArray, fromIndex: Int, toIndex: Int): ByteArray {
      var var12: Boolean;
      if (new IntRange(0, var1.length).contains(var2) && new IntRange(0, var1.length).contains(var3)) {
         var12 = 1;
      } else {
         var12 = 0;
      }

      if (!var12) {
         var var9: StringBuilder = new StringBuilder();
         var9.append("fromIndex (");
         var9.append(var2);
         var9.append(") or toIndex (");
         var9.append(var3);
         var9.append(") are out of range: 0..");
         var9.append(var1.length);
         var9.append('.');
         throw new IllegalArgumentException(var9.toString().toString());
      } else {
         if (var2 <= var3) {
            var12 = (boolean)1;
         } else {
            var12 = (boolean)0;
         }

         if (!var12) {
            var var10: StringBuilder = new StringBuilder();
            var10.append("fromIndex (");
            var10.append(var2);
            var10.append(") must be not greater than toIndex (");
            var10.append(var3);
            var10.append(").");
            throw new IllegalArgumentException(var10.toString().toString());
         } else {
            var var16: Int = (var3 - var2) / 4;

            for (int var14 = 0; var14 < var16; var14++) {
               var var7: Int = this.nextInt();
               var1[var2] = (byte)var7;
               var1[var2 + 1] = (byte)(var7 ushr 8);
               var1[var2 + 2] = (byte)(var7 ushr 16);
               var1[var2 + 3] = (byte)(var7 ushr 24);
               var2 += 4;
            }

            var16 = var3 - var2;
            var12 = this.nextBits((var3 - var2) * 8);

            for (int var11 = 0; var11 < var16; var11++) {
               var1[var2 + var11] = (byte)(var12 ushr var11 * 8);
            }

            return var1;
         }
      }
   }

   public open fun nextDouble(): Double {
      return PlatformRandomKt.doubleFromParts(this.nextBits(26), this.nextBits(27));
   }

   public open fun nextDouble(until: Double): Double {
      return this.nextDouble(0.0, var1);
   }

   public open fun nextDouble(from: Double, until: Double): Double {
      label36: {
         RandomKt.checkRangeBounds(var1, var3);
         var var5: Double = var3 - var1;
         if (java.lang.Double.isInfinite(var3 - var1)) {
            var var9: Boolean;
            if (!java.lang.Double.isInfinite(var1) && !java.lang.Double.isNaN(var1)) {
               var9 = true;
            } else {
               var9 = false;
            }

            if (var9) {
               if (!java.lang.Double.isInfinite(var3) && !java.lang.Double.isNaN(var3)) {
                  var9 = true;
               } else {
                  var9 = false;
               }

               if (var9) {
                  var5 = this.nextDouble();
                  var1 = var1 + var5 * (var3 / (double)2 - var1 / (double)2) + var5 * (var3 / (double)2 - var1 / (double)2);
                  break label36;
               }
            }
         }

         var1 = var1 + this.nextDouble() * var5;
      }

      var var15: Double = var1;
      if (var1 >= var3) {
         var15 = Math.nextAfter(var3, java.lang.Double.NEGATIVE_INFINITY);
      }

      return var15;
   }

   public open fun nextFloat(): Float {
      return (float)this.nextBits(24) / 1.6777216E7F;
   }

   public open fun nextInt(): Int {
      return this.nextBits(32);
   }

   public open fun nextInt(until: Int): Int {
      return this.nextInt(0, var1);
   }

   public open fun nextInt(from: Int, until: Int): Int {
      RandomKt.checkRangeBounds(var1, var2);
      var var3: Int = var2 - var1;
      if (var2 - var1 <= 0 && var2 - var1 != Integer.MIN_VALUE) {
         var var5: Int;
         do {
            var5 = this.nextInt();
            var7 = false;
            if (var1 <= var5) {
               var7 = false;
               if (var5 < var2) {
                  var7 = true;
               }
            }
         } while (!var7);

         return var5;
      } else {
         var var4: Int;
         if ((-var3 and var3) == var3) {
            var2 = this.nextBits(RandomKt.fastLog2(var3));
         } else {
            do {
               var4 = this.nextInt() ushr 1;
               var2 = var4 % var3;
            } while (var4 - var4 % var3 + (var3 - 1) < 0);
         }

         return var1 + var2;
      }
   }

   public open fun nextLong(): Long {
      return ((long)this.nextInt() shl 32) + (long)this.nextInt();
   }

   public open fun nextLong(until: Long): Long {
      return this.nextLong(0L, var1);
   }

   public open fun nextLong(from: Long, until: Long): Long {
      RandomKt.checkRangeBounds(var1, var3);
      var var7: Long = var3 - var1;
      if (var3 - var1 > 0L) {
         var var9: Long;
         if ((-var7 and var7) == var7) {
            var var12: Int = (int)var7;
            var var14: Int = (int)(var7 ushr 32);
            if (var12 != 0) {
               var12 = this.nextBits(RandomKt.fastLog2(var12));
            } else {
               if (var14 != 1) {
                  return var1 + ((long)this.nextBits(RandomKt.fastLog2(var14)) shl 32) + ((long)this.nextInt() and 4294967295L);
               }

               var12 = this.nextInt();
            }

            var3 = (long)var12 and 4294967295L;
         } else {
            do {
               var9 = this.nextLong() ushr 1;
               var3 = var9 % var7;
            } while (var9 - var9 % var7 + (var7 - 1L) < 0L);
         }

         return var1 + var3;
      } else {
         var var5: Boolean;
         do {
            var7 = this.nextLong();
            var5 = false;
            if (var1 <= var7) {
               var5 = false;
               if (var7 < var3) {
                  var5 = true;
               }
            }
         } while (!var5);

         return var7;
      }
   }

   companion object Default private constructor() : Random, Serializable {
      private final val defaultRandom: Random


      private fun writeReplace(): Any {
         return Random.Default.Serialized.INSTANCE;
      }

      public override fun nextBits(bitCount: Int): Int {
         return Random.access$getDefaultRandom$cp().nextBits(var1);
      }

      public override fun nextBoolean(): Boolean {
         return Random.access$getDefaultRandom$cp().nextBoolean();
      }

      public override fun nextBytes(size: Int): ByteArray {
         return Random.access$getDefaultRandom$cp().nextBytes(var1);
      }

      public override fun nextBytes(array: ByteArray): ByteArray {
         return Random.access$getDefaultRandom$cp().nextBytes(var1);
      }

      public override fun nextBytes(array: ByteArray, fromIndex: Int, toIndex: Int): ByteArray {
         return Random.access$getDefaultRandom$cp().nextBytes(var1, var2, var3);
      }

      public override fun nextDouble(): Double {
         return Random.access$getDefaultRandom$cp().nextDouble();
      }

      public override fun nextDouble(until: Double): Double {
         return Random.access$getDefaultRandom$cp().nextDouble(var1);
      }

      public override fun nextDouble(from: Double, until: Double): Double {
         return Random.access$getDefaultRandom$cp().nextDouble(var1, var3);
      }

      public override fun nextFloat(): Float {
         return Random.access$getDefaultRandom$cp().nextFloat();
      }

      public override fun nextInt(): Int {
         return Random.access$getDefaultRandom$cp().nextInt();
      }

      public override fun nextInt(until: Int): Int {
         return Random.access$getDefaultRandom$cp().nextInt(var1);
      }

      public override fun nextInt(from: Int, until: Int): Int {
         return Random.access$getDefaultRandom$cp().nextInt(var1, var2);
      }

      public override fun nextLong(): Long {
         return Random.access$getDefaultRandom$cp().nextLong();
      }

      public override fun nextLong(until: Long): Long {
         return Random.access$getDefaultRandom$cp().nextLong(var1);
      }

      public override fun nextLong(from: Long, until: Long): Long {
         return Random.access$getDefaultRandom$cp().nextLong(var1, var3);
      }

      private object Serialized private constructor() : Serializable {
         @JvmStatic
         public Random.Default.Serialized INSTANCE = new Random.Default.Serialized();

         private const val serialVersionUID: Long = 0L


         private fun readResolve(): Any {
            return Random.Default;
         }
      }
   }
}
