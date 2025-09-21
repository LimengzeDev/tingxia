package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;

public class DefaultAudioTrackBufferSizeProvider implements DefaultAudioSink.AudioTrackBufferSizeProvider {
   private static final int AC3_BUFFER_MULTIPLICATION_FACTOR = 2;
   private static final int MAX_PCM_BUFFER_DURATION_US = 750000;
   private static final int MIN_PCM_BUFFER_DURATION_US = 250000;
   private static final int OFFLOAD_BUFFER_DURATION_US = 50000000;
   private static final int PASSTHROUGH_BUFFER_DURATION_US = 250000;
   private static final int PCM_BUFFER_MULTIPLICATION_FACTOR = 4;
   public final int ac3BufferMultiplicationFactor;
   protected final int maxPcmBufferDurationUs;
   protected final int minPcmBufferDurationUs;
   protected final int offloadBufferDurationUs;
   protected final int passthroughBufferDurationUs;
   protected final int pcmBufferMultiplicationFactor;

   protected DefaultAudioTrackBufferSizeProvider(DefaultAudioTrackBufferSizeProvider.Builder var1) {
      this.minPcmBufferDurationUs = var1.minPcmBufferDurationUs;
      this.maxPcmBufferDurationUs = var1.maxPcmBufferDurationUs;
      this.pcmBufferMultiplicationFactor = var1.pcmBufferMultiplicationFactor;
      this.passthroughBufferDurationUs = var1.passthroughBufferDurationUs;
      this.offloadBufferDurationUs = var1.offloadBufferDurationUs;
      this.ac3BufferMultiplicationFactor = var1.ac3BufferMultiplicationFactor;
   }

   protected static int durationUsToBytes(int var0, int var1, int var2) {
      return Ints.checkedCast((long)var0 * (long)var1 * (long)var2 / 1000000L);
   }

   protected static int getMaximumEncodedRateBytesPerSecond(int var0) {
      switch (var0) {
         case 5:
            return 80000;
         case 6:
         case 18:
            return 768000;
         case 7:
            return 192000;
         case 8:
            return 2250000;
         case 9:
            return 40000;
         case 10:
            return 100000;
         case 11:
            return 16000;
         case 12:
            return 7000;
         case 13:
         default:
            throw new IllegalArgumentException();
         case 14:
            return 3062500;
         case 15:
            return 8000;
         case 16:
            return 256000;
         case 17:
            return 336000;
      }
   }

   protected int get1xBufferSizeInBytes(int var1, int var2, int var3, int var4, int var5) {
      if (var3 != 0) {
         if (var3 != 1) {
            if (var3 == 2) {
               return this.getPassthroughBufferSizeInBytes(var2);
            } else {
               throw new IllegalArgumentException();
            }
         } else {
            return this.getOffloadBufferSizeInBytes(var2);
         }
      } else {
         return this.getPcmBufferSizeInBytes(var1, var5, var4);
      }
   }

   @Override
   public int getBufferSizeInBytes(int var1, int var2, int var3, int var4, int var5, double var6) {
      return (Math.max(var1, (int)((double)this.get1xBufferSizeInBytes(var1, var2, var3, var4, var5) * var6)) + var4 - 1) / var4 * var4;
   }

   protected int getOffloadBufferSizeInBytes(int var1) {
      var1 = getMaximumEncodedRateBytesPerSecond(var1);
      return Ints.checkedCast((long)this.offloadBufferDurationUs * (long)var1 / 1000000L);
   }

   protected int getPassthroughBufferSizeInBytes(int var1) {
      int var3 = this.passthroughBufferDurationUs;
      int var2 = var3;
      if (var1 == 5) {
         var2 = var3 * this.ac3BufferMultiplicationFactor;
      }

      var1 = getMaximumEncodedRateBytesPerSecond(var1);
      return Ints.checkedCast((long)var2 * (long)var1 / 1000000L);
   }

   protected int getPcmBufferSizeInBytes(int var1, int var2, int var3) {
      return Util.constrainValue(
         var1 * this.pcmBufferMultiplicationFactor,
         durationUsToBytes(this.minPcmBufferDurationUs, var2, var3),
         durationUsToBytes(this.maxPcmBufferDurationUs, var2, var3)
      );
   }

   public static class Builder {
      private int ac3BufferMultiplicationFactor;
      private int maxPcmBufferDurationUs;
      private int minPcmBufferDurationUs = 250000;
      private int offloadBufferDurationUs;
      private int passthroughBufferDurationUs;
      private int pcmBufferMultiplicationFactor;

      public Builder() {
         this.maxPcmBufferDurationUs = 750000;
         this.pcmBufferMultiplicationFactor = 4;
         this.passthroughBufferDurationUs = 250000;
         this.offloadBufferDurationUs = 50000000;
         this.ac3BufferMultiplicationFactor = 2;
      }

      public DefaultAudioTrackBufferSizeProvider build() {
         return new DefaultAudioTrackBufferSizeProvider(this);
      }

      public DefaultAudioTrackBufferSizeProvider.Builder setAc3BufferMultiplicationFactor(int var1) {
         this.ac3BufferMultiplicationFactor = var1;
         return this;
      }

      public DefaultAudioTrackBufferSizeProvider.Builder setMaxPcmBufferDurationUs(int var1) {
         this.maxPcmBufferDurationUs = var1;
         return this;
      }

      public DefaultAudioTrackBufferSizeProvider.Builder setMinPcmBufferDurationUs(int var1) {
         this.minPcmBufferDurationUs = var1;
         return this;
      }

      public DefaultAudioTrackBufferSizeProvider.Builder setOffloadBufferDurationUs(int var1) {
         this.offloadBufferDurationUs = var1;
         return this;
      }

      public DefaultAudioTrackBufferSizeProvider.Builder setPassthroughBufferDurationUs(int var1) {
         this.passthroughBufferDurationUs = var1;
         return this;
      }

      public DefaultAudioTrackBufferSizeProvider.Builder setPcmBufferMultiplicationFactor(int var1) {
         this.pcmBufferMultiplicationFactor = var1;
         return this;
      }
   }
}
