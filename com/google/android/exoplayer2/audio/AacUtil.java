package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.ParsableBitArray;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class AacUtil {
   public static final int AAC_ELD_MAX_RATE_BYTES_PER_SECOND = 8000;
   public static final int AAC_HE_AUDIO_SAMPLE_COUNT = 2048;
   public static final int AAC_HE_V1_MAX_RATE_BYTES_PER_SECOND = 16000;
   public static final int AAC_HE_V2_MAX_RATE_BYTES_PER_SECOND = 7000;
   public static final int AAC_LC_AUDIO_SAMPLE_COUNT = 1024;
   public static final int AAC_LC_MAX_RATE_BYTES_PER_SECOND = 100000;
   public static final int AAC_LD_AUDIO_SAMPLE_COUNT = 512;
   public static final int AAC_XHE_AUDIO_SAMPLE_COUNT = 1024;
   public static final int AAC_XHE_MAX_RATE_BYTES_PER_SECOND = 256000;
   public static final int AUDIO_OBJECT_TYPE_AAC_ELD = 23;
   public static final int AUDIO_OBJECT_TYPE_AAC_ER_BSAC = 22;
   public static final int AUDIO_OBJECT_TYPE_AAC_LC = 2;
   public static final int AUDIO_OBJECT_TYPE_AAC_PS = 29;
   public static final int AUDIO_OBJECT_TYPE_AAC_SBR = 5;
   public static final int AUDIO_OBJECT_TYPE_AAC_XHE = 42;
   private static final int AUDIO_OBJECT_TYPE_ESCAPE = 31;
   private static final int AUDIO_SPECIFIC_CONFIG_CHANNEL_CONFIGURATION_INVALID = -1;
   private static final int[] AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE = new int[]{0, 1, 2, 3, 4, 5, 6, 8, -1, -1, -1, 7, 8, -1, 8, -1};
   private static final int AUDIO_SPECIFIC_CONFIG_FREQUENCY_INDEX_ARBITRARY = 15;
   private static final int[] AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE = new int[]{
      96000, 88200, 64000, 48000, 44100, 32000, 24000, 22050, 16000, 12000, 11025, 8000, 7350
   };
   private static final String CODECS_STRING_PREFIX = "mp4a.40.";
   private static final String TAG = "AacUtil";

   private AacUtil() {
   }

   public static byte[] buildAacLcAudioSpecificConfig(int var0, int var1) {
      byte var5 = 0;
      int var2 = 0;
      int var3 = -1;

      while (true) {
         int[] var6 = AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE;
         if (var2 >= var6.length) {
            int var4 = -1;
            var2 = var5;

            while (true) {
               var6 = AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE;
               if (var2 >= var6.length) {
                  if (var0 != -1 && var4 != -1) {
                     return buildAudioSpecificConfig(2, var3, var4);
                  }

                  StringBuilder var9 = new StringBuilder(67);
                  var9.append("Invalid sample rate or number of channels: ");
                  var9.append(var0);
                  var9.append(", ");
                  var9.append(var1);
                  throw new IllegalArgumentException(var9.toString());
               }

               if (var1 == var6[var2]) {
                  var4 = var2;
               }

               var2++;
            }
         }

         if (var0 == var6[var2]) {
            var3 = var2;
         }

         var2++;
      }
   }

   public static byte[] buildAudioSpecificConfig(int var0, int var1, int var2) {
      return new byte[]{(byte)(var0 << 3 & 248 | var1 >> 1 & 7), (byte)(var1 << 7 & 128 | var2 << 3 & 120)};
   }

   private static int getAudioObjectType(ParsableBitArray var0) {
      int var2 = var0.readBits(5);
      int var1 = var2;
      if (var2 == 31) {
         var1 = var0.readBits(6) + 32;
      }

      return var1;
   }

   private static int getSamplingFrequency(ParsableBitArray var0) throws ParserException {
      int var1 = var0.readBits(4);
      if (var1 == 15) {
         var1 = var0.readBits(24);
      } else {
         if (var1 >= 13) {
            throw ParserException.createForMalformedContainer(null, null);
         }

         var1 = AUDIO_SPECIFIC_CONFIG_SAMPLING_RATE_TABLE[var1];
      }

      return var1;
   }

   public static AacUtil.Config parseAudioSpecificConfig(ParsableBitArray var0, boolean var1) throws ParserException {
      int var2;
      int var3;
      int var4;
      String var14;
      label53: {
         int var6 = getAudioObjectType(var0);
         var2 = getSamplingFrequency(var0);
         int var5 = var0.readBits(4);
         StringBuilder var8 = new StringBuilder(19);
         var8.append("mp4a.40.");
         var8.append(var6);
         var14 = var8.toString();
         if (var6 != 5) {
            var3 = var6;
            var4 = var5;
            if (var6 != 29) {
               break label53;
            }
         }

         int var7 = getSamplingFrequency(var0);
         var6 = getAudioObjectType(var0);
         var3 = var6;
         var2 = var7;
         var4 = var5;
         if (var6 == 22) {
            var4 = var0.readBits(4);
            var2 = var7;
            var3 = var6;
         }
      }

      if (var1) {
         if (var3 != 1 && var3 != 2 && var3 != 3 && var3 != 4 && var3 != 6 && var3 != 7 && var3 != 17) {
            switch (var3) {
               case 19:
               case 20:
               case 21:
               case 22:
               case 23:
                  break;
               default:
                  StringBuilder var9 = new StringBuilder(42);
                  var9.append("Unsupported audio object type: ");
                  var9.append(var3);
                  throw ParserException.createForUnsupportedContainerFeature(var9.toString());
            }
         }

         parseGaSpecificConfig(var0, var3, var4);
         switch (var3) {
            case 17:
            case 19:
            case 20:
            case 21:
            case 22:
            case 23:
               var3 = var0.readBits(2);
               if (var3 == 2 || var3 == 3) {
                  StringBuilder var10 = new StringBuilder(33);
                  var10.append("Unsupported epConfig: ");
                  var10.append(var3);
                  throw ParserException.createForUnsupportedContainerFeature(var10.toString());
               }
            case 18:
         }
      }

      var3 = AUDIO_SPECIFIC_CONFIG_CHANNEL_COUNT_TABLE[var4];
      if (var3 != -1) {
         return new AacUtil.Config(var2, var3, var14);
      } else {
         throw ParserException.createForMalformedContainer(null, null);
      }
   }

   public static AacUtil.Config parseAudioSpecificConfig(byte[] var0) throws ParserException {
      return parseAudioSpecificConfig(new ParsableBitArray(var0), false);
   }

   private static void parseGaSpecificConfig(ParsableBitArray var0, int var1, int var2) {
      if (var0.readBit()) {
         Log.w("AacUtil", "Unexpected frameLengthFlag = 1");
      }

      if (var0.readBit()) {
         var0.skipBits(14);
      }

      boolean var3 = var0.readBit();
      if (var2 == 0) {
         throw new UnsupportedOperationException();
      } else {
         if (var1 == 6 || var1 == 20) {
            var0.skipBits(3);
         }

         if (var3) {
            if (var1 == 22) {
               var0.skipBits(16);
            }

            if (var1 == 17 || var1 == 19 || var1 == 20 || var1 == 23) {
               var0.skipBits(3);
            }

            var0.skipBits(1);
         }
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface AacAudioObjectType {
   }

   public static final class Config {
      public final int channelCount;
      public final String codecs;
      public final int sampleRateHz;

      private Config(int var1, int var2, String var3) {
         this.sampleRateHz = var1;
         this.channelCount = var2;
         this.codecs = var3;
      }
   }
}
