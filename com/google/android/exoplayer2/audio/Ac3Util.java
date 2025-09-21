package com.google.android.exoplayer2.audio;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.util.ParsableBitArray;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.nio.ByteBuffer;

public final class Ac3Util {
   public static final int AC3_MAX_RATE_BYTES_PER_SECOND = 80000;
   private static final int AC3_SYNCFRAME_AUDIO_SAMPLE_COUNT = 1536;
   private static final int AUDIO_SAMPLES_PER_AUDIO_BLOCK = 256;
   private static final int[] BITRATE_BY_HALF_FRMSIZECOD = new int[]{32, 40, 48, 56, 64, 80, 96, 112, 128, 160, 192, 224, 256, 320, 384, 448, 512, 576, 640};
   private static final int[] BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD = new int[]{1, 2, 3, 6};
   private static final int[] CHANNEL_COUNT_BY_ACMOD = new int[]{2, 1, 2, 3, 3, 4, 4, 5};
   public static final int E_AC3_MAX_RATE_BYTES_PER_SECOND = 768000;
   private static final int[] SAMPLE_RATE_BY_FSCOD = new int[]{48000, 44100, 32000};
   private static final int[] SAMPLE_RATE_BY_FSCOD2 = new int[]{24000, 22050, 16000};
   private static final int[] SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1 = new int[]{
      69, 87, 104, 121, 139, 174, 208, 243, 278, 348, 417, 487, 557, 696, 835, 975, 1114, 1253, 1393
   };
   public static final int TRUEHD_MAX_RATE_BYTES_PER_SECOND = 3062500;
   public static final int TRUEHD_RECHUNK_SAMPLE_COUNT = 16;
   public static final int TRUEHD_SYNCFRAME_PREFIX_LENGTH = 10;

   private Ac3Util() {
   }

   public static int findTrueHdSyncframeOffset(ByteBuffer var0) {
      int var2 = var0.position();
      int var3 = var0.limit();

      for (int var1 = var2; var1 <= var3 - 10; var1++) {
         if ((Util.getBigEndianInt(var0, var1 + 4) & -2) == -126718022) {
            return var1 - var2;
         }
      }

      return -1;
   }

   private static int getAc3SyncframeSize(int var0, int var1) {
      int var2 = var1 / 2;
      if (var0 >= 0) {
         int[] var4 = SAMPLE_RATE_BY_FSCOD;
         if (var0 < var4.length && var1 >= 0) {
            int[] var3 = SYNCFRAME_SIZE_WORDS_BY_HALF_FRMSIZECOD_44_1;
            if (var2 < var3.length) {
               var0 = var4[var0];
               if (var0 == 44100) {
                  return (var3[var2] + var1 % 2) * 2;
               }

               var1 = BITRATE_BY_HALF_FRMSIZECOD[var2];
               if (var0 == 32000) {
                  return var1 * 6;
               }

               return var1 * 4;
            }
         }
      }

      return -1;
   }

   public static Format parseAc3AnnexFFormat(ParsableByteArray var0, String var1, String var2, DrmInitData var3) {
      int var4 = var0.readUnsignedByte();
      int var6 = SAMPLE_RATE_BY_FSCOD[(var4 & 192) >> 6];
      int var7 = var0.readUnsignedByte();
      int var5 = CHANNEL_COUNT_BY_ACMOD[(var7 & 56) >> 3];
      var4 = var5;
      if ((var7 & 4) != 0) {
         var4 = var5 + 1;
      }

      return new Format.Builder()
         .setId(var1)
         .setSampleMimeType("audio/ac3")
         .setChannelCount(var4)
         .setSampleRate(var6)
         .setDrmInitData(var3)
         .setLanguage(var2)
         .build();
   }

   public static int parseAc3SyncframeAudioSampleCount(ByteBuffer var0) {
      byte var1 = var0.get(var0.position() + 5);
      byte var2 = 3;
      boolean var3;
      if ((var1 & 248) >> 3 > 10) {
         var3 = 1;
      } else {
         var3 = 0;
      }

      if (var3) {
         if ((var0.get(var0.position() + 4) & 192) >> 6 == 3) {
            var3 = var2;
         } else {
            var3 = (var0.get(var0.position() + 4) & 48) >> 4;
         }

         return BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[var3] * 256;
      } else {
         return 1536;
      }
   }

   public static Ac3Util.SyncFrameInfo parseAc3SyncframeInfo(ParsableBitArray var0) {
      int var2 = var0.getPosition();
      var0.skipBits(40);
      boolean var1;
      if (var0.readBits(5) > 10) {
         var1 = 1;
      } else {
         var1 = 0;
      }

      var0.setPosition(var2);
      int var18 = -1;
      String var11;
      int var21;
      int var23;
      int var28;
      if (var1) {
         var0.skipBits(16);
         var1 = var0.readBits(2);
         if (var1 != 0) {
            if (var1 != 1) {
               if (var1 != 2) {
                  var1 = (byte)var18;
               } else {
                  var1 = (byte)2;
               }
            } else {
               var1 = (byte)1;
            }
         } else {
            var1 = (byte)0;
         }

         var0.skipBits(3);
         int var6 = var0.readBits(11);
         int var7 = var0.readBits(2);
         if (var7 == 3) {
            var18 = SAMPLE_RATE_BY_FSCOD2[var0.readBits(2)];
            var23 = 3;
            var21 = 6;
         } else {
            var23 = var0.readBits(2);
            var21 = BLOCKS_PER_SYNCFRAME_BY_NUMBLKSCOD[var23];
            var18 = SAMPLE_RATE_BY_FSCOD[var7];
         }

         int var10 = var0.readBits(3);
         byte var9 = var0.readBit();
         int var8 = CHANNEL_COUNT_BY_ACMOD[var10];
         var0.skipBits(10);
         if (var0.readBit()) {
            var0.skipBits(8);
         }

         if (var10 == 0) {
            var0.skipBits(5);
            if (var0.readBit()) {
               var0.skipBits(8);
            }
         }

         if (var1 == 1 && var0.readBit()) {
            var0.skipBits(16);
         }

         if (var0.readBit()) {
            if (var10 > 2) {
               var0.skipBits(2);
            }

            if ((var10 & 1) != 0 && var10 > 2) {
               var0.skipBits(6);
            }

            if ((var10 & 4) != 0) {
               var0.skipBits(6);
            }

            if (var9 != 0 && var0.readBit()) {
               var0.skipBits(5);
            }

            if (var1 == 0) {
               if (var0.readBit()) {
                  var0.skipBits(6);
               }

               if (var10 == 0 && var0.readBit()) {
                  var0.skipBits(6);
               }

               if (var0.readBit()) {
                  var0.skipBits(6);
               }

               var28 = var0.readBits(2);
               if (var28 == 1) {
                  var0.skipBits(5);
               } else if (var28 == 2) {
                  var0.skipBits(12);
               } else if (var28 == 3) {
                  var28 = var0.readBits(5);
                  if (var0.readBit()) {
                     var0.skipBits(5);
                     if (var0.readBit()) {
                        var0.skipBits(4);
                     }

                     if (var0.readBit()) {
                        var0.skipBits(4);
                     }

                     if (var0.readBit()) {
                        var0.skipBits(4);
                     }

                     if (var0.readBit()) {
                        var0.skipBits(4);
                     }

                     if (var0.readBit()) {
                        var0.skipBits(4);
                     }

                     if (var0.readBit()) {
                        var0.skipBits(4);
                     }

                     if (var0.readBit()) {
                        var0.skipBits(4);
                     }

                     if (var0.readBit()) {
                        if (var0.readBit()) {
                           var0.skipBits(4);
                        }

                        if (var0.readBit()) {
                           var0.skipBits(4);
                        }
                     }
                  }

                  if (var0.readBit()) {
                     var0.skipBits(5);
                     if (var0.readBit()) {
                        var0.skipBits(7);
                        if (var0.readBit()) {
                           var0.skipBits(8);
                        }
                     }
                  }

                  var0.skipBits((var28 + 2) * 8);
                  var0.byteAlign();
               }

               if (var10 < 2) {
                  if (var0.readBit()) {
                     var0.skipBits(14);
                  }

                  if (var10 == 0 && var0.readBit()) {
                     var0.skipBits(14);
                  }
               }

               if (var0.readBit()) {
                  if (var23 == 0) {
                     var0.skipBits(5);
                  } else {
                     for (int var27 = 0; var27 < var21; var27++) {
                        if (var0.readBit()) {
                           var0.skipBits(5);
                        }
                     }
                  }
               }
            }
         }

         if (var0.readBit()) {
            var0.skipBits(5);
            if (var10 == 2) {
               var0.skipBits(4);
            }

            if (var10 >= 6) {
               var0.skipBits(2);
            }

            if (var0.readBit()) {
               var0.skipBits(8);
            }

            if (var10 == 0 && var0.readBit()) {
               var0.skipBits(8);
            }

            if (var7 < 3) {
               var0.skipBit();
            }
         }

         if (var1 == 0 && var23 != 3) {
            var0.skipBit();
         }

         if (var1 == 2 && (var23 == 3 || var0.readBit())) {
            var0.skipBits(6);
         }

         String var13;
         if (var0.readBit() && var0.readBits(6) == 1 && var0.readBits(8) == 1) {
            var13 = "audio/eac3-joc";
         } else {
            var13 = "audio/eac3";
         }

         var28 = var21 * 256;
         var23 = (var6 + 1) * 2;
         var21 = var8 + var9;
         var11 = var13;
      } else {
         var0.skipBits(32);
         var1 = var0.readBits(2);
         if (var1 == 3) {
            var11 = null;
         } else {
            var11 = "audio/ac3";
         }

         var18 = getAc3SyncframeSize(var1, var0.readBits(6));
         var0.skipBits(8);
         var23 = var0.readBits(3);
         if ((var23 & 1) != 0 && var23 != 1) {
            var0.skipBits(2);
         }

         if ((var23 & 4) != 0) {
            var0.skipBits(2);
         }

         if (var23 == 2) {
            var0.skipBits(2);
         }

         int[] var12 = SAMPLE_RATE_BY_FSCOD;
         if (var1 < var12.length) {
            var1 = var12[var1];
         } else {
            var1 = -1;
         }

         byte var22 = var0.readBit();
         var23 = CHANNEL_COUNT_BY_ACMOD[var23];
         var21 = var23 + var22;
         byte var29 = -1;
         var28 = 1536;
         var23 = var18;
         var18 = var1;
         var1 = var29;
      }

      return new Ac3Util.SyncFrameInfo(var11, var1, var21, var18, var23, var28);
   }

   public static int parseAc3SyncframeSize(byte[] var0) {
      if (var0.length < 6) {
         return -1;
      } else {
         boolean var1;
         if ((var0[5] & 248) >> 3 > 10) {
            var1 = 1;
         } else {
            var1 = 0;
         }

         if (var1) {
            var1 = var0[2];
            return ((var0[3] & 0xFF | (var1 & 7) << 8) + 1) * 2;
         } else {
            return getAc3SyncframeSize((var0[4] & 192) >> 6, var0[4] & 63);
         }
      }
   }

   public static Format parseEAc3AnnexFFormat(ParsableByteArray var0, String var1, String var2, DrmInitData var3) {
      var0.skipBytes(2);
      int var4 = var0.readUnsignedByte();
      int var6 = SAMPLE_RATE_BY_FSCOD[(var4 & 192) >> 6];
      int var7 = var0.readUnsignedByte();
      int var5 = CHANNEL_COUNT_BY_ACMOD[(var7 & 14) >> 1];
      var4 = var5;
      if ((var7 & 1) != 0) {
         var4 = var5 + 1;
      }

      var5 = var4;
      if ((var0.readUnsignedByte() & 30) >> 1 > 0) {
         var5 = var4;
         if ((2 & var0.readUnsignedByte()) != 0) {
            var5 = var4 + 2;
         }
      }

      String var8;
      if (var0.bytesLeft() > 0 && (var0.readUnsignedByte() & 1) != 0) {
         var8 = "audio/eac3-joc";
      } else {
         var8 = "audio/eac3";
      }

      return new Format.Builder().setId(var1).setSampleMimeType(var8).setChannelCount(var5).setSampleRate(var6).setDrmInitData(var3).setLanguage(var2).build();
   }

   public static int parseTrueHdSyncframeAudioSampleCount(ByteBuffer var0, int var1) {
      boolean var2;
      if ((var0.get(var0.position() + var1 + 7) & 255) == 187) {
         var2 = 1;
      } else {
         var2 = 0;
      }

      int var3 = var0.position();
      if (var2) {
         var2 = 9;
      } else {
         var2 = 8;
      }

      return 40 << (var0.get(var3 + var1 + var2) >> 4 & 7);
   }

   public static int parseTrueHdSyncframeAudioSampleCount(byte[] var0) {
      byte var2 = var0[4];
      byte var1 = 0;
      if (var2 == -8 && var0[5] == 114 && var0[6] == 111 && (var0[7] & 254) == 186) {
         if ((var0[7] & 255) == 187) {
            var1 = 1;
         }

         if (var1) {
            var1 = 9;
         } else {
            var1 = 8;
         }

         return 40 << (var0[var1] >> 4 & 7);
      } else {
         return 0;
      }
   }

   public static final class SyncFrameInfo {
      public static final int STREAM_TYPE_TYPE0 = 0;
      public static final int STREAM_TYPE_TYPE1 = 1;
      public static final int STREAM_TYPE_TYPE2 = 2;
      public static final int STREAM_TYPE_UNDEFINED = -1;
      public final int channelCount;
      public final int frameSize;
      public final String mimeType;
      public final int sampleCount;
      public final int sampleRate;
      public final int streamType;

      private SyncFrameInfo(String var1, int var2, int var3, int var4, int var5, int var6) {
         this.mimeType = var1;
         this.streamType = var2;
         this.channelCount = var3;
         this.sampleRate = var4;
         this.frameSize = var5;
         this.sampleCount = var6;
      }

      @Documented
      @Retention(RetentionPolicy.SOURCE)
      @Target({ElementType.TYPE_USE})
      public @interface StreamType {
      }
   }
}
