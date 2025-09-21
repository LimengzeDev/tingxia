package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Assertions;
import java.nio.ShortBuffer;
import java.util.Arrays;

final class Sonic {
   private static final int AMDF_FREQUENCY = 4000;
   private static final int BYTES_PER_SAMPLE = 2;
   private static final int MAXIMUM_PITCH = 400;
   private static final int MINIMUM_PITCH = 65;
   private final int channelCount;
   private final short[] downSampleBuffer;
   private short[] inputBuffer;
   private int inputFrameCount;
   private final int inputSampleRateHz;
   private int maxDiff;
   private final int maxPeriod;
   private final int maxRequiredFrameCount;
   private int minDiff;
   private final int minPeriod;
   private int newRatePosition;
   private int oldRatePosition;
   private short[] outputBuffer;
   private int outputFrameCount;
   private final float pitch;
   private short[] pitchBuffer;
   private int pitchFrameCount;
   private int prevMinDiff;
   private int prevPeriod;
   private final float rate;
   private int remainingInputToCopyFrameCount;
   private final float speed;

   public Sonic(int var1, int var2, float var3, float var4, int var5) {
      this.inputSampleRateHz = var1;
      this.channelCount = var2;
      this.speed = var3;
      this.pitch = var4;
      this.rate = (float)var1 / (float)var5;
      this.minPeriod = var1 / 400;
      var1 /= 65;
      this.maxPeriod = var1;
      var1 *= 2;
      this.maxRequiredFrameCount = var1;
      this.downSampleBuffer = new short[var1];
      this.inputBuffer = new short[var1 * var2];
      this.outputBuffer = new short[var1 * var2];
      this.pitchBuffer = new short[var1 * var2];
   }

   private void adjustRate(float var1, int var2) {
      if (this.outputFrameCount != var2) {
         int var3 = this.inputSampleRateHz;

         int var4;
         for (var4 = (int)((float)var3 / var1); var4 > 16384 || var3 > 16384; var3 /= 2) {
            var4 /= 2;
         }

         this.moveNewSamplesToPitchBuffer(var2);
         var2 = 0;

         while (true) {
            int var5 = this.pitchFrameCount;
            boolean var7 = true;
            if (var2 >= var5 - 1) {
               this.removePitchFrames(var5 - 1);
               return;
            }

            while (true) {
               int var6 = this.oldRatePosition;
               var5 = this.newRatePosition;
               if ((var6 + 1) * var4 <= var5 * var3) {
                  this.oldRatePosition = ++var6;
                  if (var6 == var3) {
                     this.oldRatePosition = 0;
                     if (var5 != var4) {
                        var7 = false;
                     }

                     Assertions.checkState(var7);
                     this.newRatePosition = 0;
                  }

                  var2++;
                  break;
               }

               this.outputBuffer = this.ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, 1);
               var5 = 0;

               while (true) {
                  var6 = this.channelCount;
                  if (var5 >= var6) {
                     this.newRatePosition++;
                     this.outputFrameCount++;
                     break;
                  }

                  this.outputBuffer[this.outputFrameCount * var6 + var5] = this.interpolate(this.pitchBuffer, var6 * var2 + var5, var3, var4);
                  var5++;
               }
            }
         }
      }
   }

   private void changeSpeed(float var1) {
      int var4 = this.inputFrameCount;
      if (var4 >= this.maxRequiredFrameCount) {
         int var3 = 0;

         int var6;
         do {
            if (this.remainingInputToCopyFrameCount > 0) {
               var6 = this.copyInputToOutput(var3);
            } else {
               var6 = this.findPitchPeriod(this.inputBuffer, var3);
               if ((double)var1 > 1.0) {
                  var6 += this.skipPitchPeriod(this.inputBuffer, var3, var1, var6);
               } else {
                  var6 = this.insertPitchPeriod(this.inputBuffer, var3, var1, var6);
               }
            }

            var6 = var3 + var6;
            var3 = var6;
         } while (this.maxRequiredFrameCount + var6 <= var4);

         this.removeProcessedInputFrames(var6);
      }
   }

   private int copyInputToOutput(int var1) {
      int var2 = Math.min(this.maxRequiredFrameCount, this.remainingInputToCopyFrameCount);
      this.copyToOutput(this.inputBuffer, var1, var2);
      this.remainingInputToCopyFrameCount -= var2;
      return var2;
   }

   private void copyToOutput(short[] var1, int var2, int var3) {
      short[] var5 = this.ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, var3);
      this.outputBuffer = var5;
      int var4 = this.channelCount;
      System.arraycopy(var1, var2 * var4, var5, this.outputFrameCount * var4, var4 * var3);
      this.outputFrameCount += var3;
   }

   private void downSampleInput(short[] var1, int var2, int var3) {
      int var7 = this.maxRequiredFrameCount / var3;
      int var6 = this.channelCount;
      int var8 = var3 * var6;

      for (int var9 = 0; var9 < var7; var9++) {
         int var5 = 0;

         short var4;
         for (var4 = 0; var5 < var8; var5++) {
            var4 += var1[var9 * var8 + var2 * var6 + var5];
         }

         var4 /= var8;
         this.downSampleBuffer[var9] = (short)var4;
      }
   }

   private short[] ensureSpaceForAdditionalFrames(short[] var1, int var2, int var3) {
      int var5 = var1.length;
      int var4 = this.channelCount;
      var5 /= var4;
      return var2 + var3 <= var5 ? var1 : Arrays.copyOf(var1, (var5 * 3 / 2 + var3) * var4);
   }

   private int findPitchPeriod(short[] var1, int var2) {
      int var3 = this.inputSampleRateHz;
      if (var3 > 4000) {
         var3 /= 4000;
      } else {
         var3 = 1;
      }

      if (this.channelCount == 1 && var3 == 1) {
         var2 = this.findPitchPeriodInRange(var1, var2, this.minPeriod, this.maxPeriod);
      } else {
         this.downSampleInput(var1, var2, var3);
         int var4 = this.findPitchPeriodInRange(this.downSampleBuffer, 0, this.minPeriod / var3, this.maxPeriod / var3);
         if (var3 != 1) {
            int var5 = var4 * var3;
            var3 *= 4;
            var4 = var5 - var3;
            var5 += var3;
            int var6 = this.minPeriod;
            var3 = var4;
            if (var4 < var6) {
               var3 = var6;
            }

            var6 = this.maxPeriod;
            var4 = var5;
            if (var5 > var6) {
               var4 = var6;
            }

            if (this.channelCount == 1) {
               var2 = this.findPitchPeriodInRange(var1, var2, var3, var4);
            } else {
               this.downSampleInput(var1, var2, 1);
               var2 = this.findPitchPeriodInRange(this.downSampleBuffer, 0, var3, var4);
            }
         } else {
            var2 = var4;
         }
      }

      if (this.previousPeriodBetter(this.minDiff, this.maxDiff)) {
         var3 = this.prevPeriod;
      } else {
         var3 = var2;
      }

      this.prevMinDiff = this.minDiff;
      this.prevPeriod = var2;
      return var3;
   }

   private int findPitchPeriodInRange(short[] var1, int var2, int var3, int var4) {
      int var12 = var2 * this.channelCount;
      int var8 = 1;
      int var6 = 255;
      int var7 = 0;
      int var5 = 0;

      while (var3 <= var4) {
         int var9 = 0;

         for (var2 = 0; var9 < var3; var9++) {
            var2 += Math.abs(var1[var12 + var9] - var1[var12 + var3 + var9]);
         }

         int var10 = var8;
         var9 = var7;
         if (var2 * var7 < var8 * var3) {
            var9 = var3;
            var10 = var2;
         }

         var7 = var6;
         int var11 = var5;
         if (var2 * var6 > var5 * var3) {
            var7 = var3;
            var11 = var2;
         }

         var3++;
         var8 = var10;
         var6 = var7;
         var7 = var9;
         var5 = var11;
      }

      this.minDiff = var8 / var7;
      this.maxDiff = var5 / var6;
      return var7;
   }

   private int insertPitchPeriod(short[] var1, int var2, float var3, int var4) {
      int var5;
      if (var3 < 0.5F) {
         var5 = (int)((float)var4 * var3 / (1.0F - var3));
      } else {
         this.remainingInputToCopyFrameCount = (int)((float)var4 * (2.0F * var3 - 1.0F) / (1.0F - var3));
         var5 = var4;
      }

      short[] var8 = this.outputBuffer;
      int var7 = this.outputFrameCount;
      int var6 = var4 + var5;
      var8 = this.ensureSpaceForAdditionalFrames(var8, var7, var6);
      this.outputBuffer = var8;
      var7 = this.channelCount;
      System.arraycopy(var1, var2 * var7, var8, this.outputFrameCount * var7, var7 * var4);
      overlapAdd(var5, this.channelCount, this.outputBuffer, this.outputFrameCount + var4, var1, var2 + var4, var1, var2);
      this.outputFrameCount += var6;
      return var5;
   }

   private short interpolate(short[] var1, int var2, int var3, int var4) {
      short var5 = var1[var2];
      short var9 = var1[var2 + this.channelCount];
      int var8 = this.newRatePosition;
      int var6 = this.oldRatePosition;
      int var7 = (var6 + 1) * var4;
      var3 = var7 - var8 * var3;
      var4 = var7 - var6 * var4;
      return (short)((var5 * var3 + (var4 - var3) * var9) / var4);
   }

   private void moveNewSamplesToPitchBuffer(int var1) {
      int var3 = this.outputFrameCount - var1;
      short[] var5 = this.ensureSpaceForAdditionalFrames(this.pitchBuffer, this.pitchFrameCount, var3);
      this.pitchBuffer = var5;
      short[] var4 = this.outputBuffer;
      int var2 = this.channelCount;
      System.arraycopy(var4, var1 * var2, var5, this.pitchFrameCount * var2, var2 * var3);
      this.outputFrameCount = var1;
      this.pitchFrameCount += var3;
   }

   private static void overlapAdd(int var0, int var1, short[] var2, int var3, short[] var4, int var5, short[] var6, int var7) {
      for (int var8 = 0; var8 < var1; var8++) {
         int var12 = var3 * var1 + var8;
         int var10 = var7 * var1 + var8;
         int var11 = var5 * var1 + var8;

         for (int var9 = 0; var9 < var0; var9++) {
            var2[var12] = (short)((var4[var11] * (var0 - var9) + var6[var10] * var9) / var0);
            var12 += var1;
            var11 += var1;
            var10 += var1;
         }
      }
   }

   private boolean previousPeriodBetter(int var1, int var2) {
      if (var1 == 0 || this.prevPeriod == 0) {
         return false;
      } else {
         return var2 > var1 * 3 ? false : var1 * 2 > this.prevMinDiff * 3;
      }
   }

   private void processStreamInput() {
      int var5 = this.outputFrameCount;
      float var3 = this.speed;
      float var4 = this.pitch;
      var3 /= var4;
      var4 = this.rate * var4;
      double var1 = (double)var3;
      if (!(var1 > 1.00001) && !(var1 < 0.99999)) {
         this.copyToOutput(this.inputBuffer, 0, this.inputFrameCount);
         this.inputFrameCount = 0;
      } else {
         this.changeSpeed(var3);
      }

      if (var4 != 1.0F) {
         this.adjustRate(var4, var5);
      }
   }

   private void removePitchFrames(int var1) {
      if (var1 != 0) {
         short[] var3 = this.pitchBuffer;
         int var2 = this.channelCount;
         System.arraycopy(var3, var1 * var2, var3, 0, (this.pitchFrameCount - var1) * var2);
         this.pitchFrameCount -= var1;
      }
   }

   private void removeProcessedInputFrames(int var1) {
      int var3 = this.inputFrameCount - var1;
      short[] var4 = this.inputBuffer;
      int var2 = this.channelCount;
      System.arraycopy(var4, var1 * var2, var4, 0, var2 * var3);
      this.inputFrameCount = var3;
   }

   private int skipPitchPeriod(short[] var1, int var2, float var3, int var4) {
      int var5;
      if (var3 >= 2.0F) {
         var5 = (int)((float)var4 / (var3 - 1.0F));
      } else {
         this.remainingInputToCopyFrameCount = (int)((float)var4 * (2.0F - var3) / (var3 - 1.0F));
         var5 = var4;
      }

      short[] var6 = this.ensureSpaceForAdditionalFrames(this.outputBuffer, this.outputFrameCount, var5);
      this.outputBuffer = var6;
      overlapAdd(var5, this.channelCount, var6, this.outputFrameCount, var1, var2, var1, var2 + var4);
      this.outputFrameCount += var5;
      return var5;
   }

   public void flush() {
      this.inputFrameCount = 0;
      this.outputFrameCount = 0;
      this.pitchFrameCount = 0;
      this.oldRatePosition = 0;
      this.newRatePosition = 0;
      this.remainingInputToCopyFrameCount = 0;
      this.prevPeriod = 0;
      this.prevMinDiff = 0;
      this.minDiff = 0;
      this.maxDiff = 0;
   }

   public void getOutput(ShortBuffer var1) {
      int var4 = Math.min(var1.remaining() / this.channelCount, this.outputFrameCount);
      var1.put(this.outputBuffer, 0, this.channelCount * var4);
      int var3 = this.outputFrameCount - var4;
      this.outputFrameCount = var3;
      short[] var5 = this.outputBuffer;
      int var2 = this.channelCount;
      System.arraycopy(var5, var4 * var2, var5, 0, var3 * var2);
   }

   public int getOutputSize() {
      return this.outputFrameCount * this.channelCount * 2;
   }

   public int getPendingInputBytes() {
      return this.inputFrameCount * this.channelCount * 2;
   }

   public void queueEndOfStream() {
      int var6 = this.inputFrameCount;
      float var2 = this.speed;
      float var1 = this.pitch;
      var2 /= var1;
      float var3 = this.rate;
      int var5 = this.outputFrameCount + (int)(((float)var6 / var2 + (float)this.pitchFrameCount) / (var3 * var1) + 0.5F);
      this.inputBuffer = this.ensureSpaceForAdditionalFrames(this.inputBuffer, var6, this.maxRequiredFrameCount * 2 + var6);
      int var4 = 0;

      while (true) {
         int var7 = this.maxRequiredFrameCount;
         int var8 = this.channelCount;
         if (var4 >= var7 * 2 * var8) {
            this.inputFrameCount += var7 * 2;
            this.processStreamInput();
            if (this.outputFrameCount > var5) {
               this.outputFrameCount = var5;
            }

            this.inputFrameCount = 0;
            this.remainingInputToCopyFrameCount = 0;
            this.pitchFrameCount = 0;
            return;
         }

         this.inputBuffer[var8 * var6 + var4] = 0;
         var4++;
      }
   }

   public void queueInput(ShortBuffer var1) {
      int var3 = var1.remaining();
      int var2 = this.channelCount;
      var3 /= var2;
      short[] var4 = this.ensureSpaceForAdditionalFrames(this.inputBuffer, this.inputFrameCount, var3);
      this.inputBuffer = var4;
      var1.get(var4, this.inputFrameCount * this.channelCount, var2 * var3 * 2 / 2);
      this.inputFrameCount += var3;
      this.processStreamInput();
   }
}
