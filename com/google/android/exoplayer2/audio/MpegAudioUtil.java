package com.google.android.exoplayer2.audio;

public final class MpegAudioUtil {
   private static final int[] BITRATE_V1_L1 = new int[]{
      32000, 64000, 96000, 128000, 160000, 192000, 224000, 256000, 288000, 320000, 352000, 384000, 416000, 448000
   };
   private static final int[] BITRATE_V1_L2 = new int[]{
      32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000, 384000
   };
   private static final int[] BITRATE_V1_L3 = new int[]{
      32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 160000, 192000, 224000, 256000, 320000
   };
   private static final int[] BITRATE_V2 = new int[]{8000, 16000, 24000, 32000, 40000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000};
   private static final int[] BITRATE_V2_L1 = new int[]{
      32000, 48000, 56000, 64000, 80000, 96000, 112000, 128000, 144000, 160000, 176000, 192000, 224000, 256000
   };
   public static final int MAX_FRAME_SIZE_BYTES = 4096;
   public static final int MAX_RATE_BYTES_PER_SECOND = 40000;
   private static final String[] MIME_TYPE_BY_LAYER = new String[]{"audio/mpeg-L1", "audio/mpeg-L2", "audio/mpeg"};
   private static final int SAMPLES_PER_FRAME_L1 = 384;
   private static final int SAMPLES_PER_FRAME_L2 = 1152;
   private static final int SAMPLES_PER_FRAME_L3_V1 = 1152;
   private static final int SAMPLES_PER_FRAME_L3_V2 = 576;
   private static final int[] SAMPLING_RATE_V1 = new int[]{44100, 48000, 32000};

   private MpegAudioUtil() {
   }

   public static int getFrameSize(int var0) {
      if (!isMagicPresent(var0)) {
         return -1;
      } else {
         int var4 = var0 >>> 19 & 3;
         if (var4 == 1) {
            return -1;
         } else {
            int var3 = var0 >>> 17 & 3;
            if (var3 == 0) {
               return -1;
            } else {
               int var6 = var0 >>> 12 & 15;
               if (var6 != 0 && var6 != 15) {
                  int var1 = var0 >>> 10 & 3;
                  if (var1 == 3) {
                     return -1;
                  } else {
                     int var2 = SAMPLING_RATE_V1[var1];
                     if (var4 == 2) {
                        var1 = var2 / 2;
                     } else {
                        var1 = var2;
                        if (var4 == 0) {
                           var1 = var2 / 4;
                        }
                     }

                     int var5 = var0 >>> 9 & 1;
                     if (var3 == 3) {
                        if (var4 == 3) {
                           var0 = BITRATE_V1_L1[var6 - 1];
                        } else {
                           var0 = BITRATE_V2_L1[var6 - 1];
                        }

                        return (var0 * 12 / var1 + var5) * 4;
                     } else {
                        if (var4 == 3) {
                           if (var3 == 2) {
                              var0 = BITRATE_V1_L2[var6 - 1];
                           } else {
                              var0 = BITRATE_V1_L3[var6 - 1];
                           }
                        } else {
                           var0 = BITRATE_V2[var6 - 1];
                        }

                        short var10 = 144;
                        if (var4 == 3) {
                           return var0 * 144 / var1 + var5;
                        } else {
                           if (var3 == 1) {
                              var10 = 72;
                           }

                           return var10 * var0 / var1 + var5;
                        }
                     }
                  }
               } else {
                  return -1;
               }
            }
         }
      }
   }

   private static int getFrameSizeInSamples(int var0, int var1) {
      short var2 = 1152;
      if (var1 != 1) {
         if (var1 != 2) {
            if (var1 == 3) {
               return 384;
            } else {
               throw new IllegalArgumentException();
            }
         } else {
            return 1152;
         }
      } else {
         short var3;
         if (var0 == 3) {
            var3 = var2;
         } else {
            var3 = 576;
         }

         return var3;
      }
   }

   private static boolean isMagicPresent(int var0) {
      boolean var1;
      if ((var0 & -2097152) == -2097152) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public static int parseMpegAudioFrameSampleCount(int var0) {
      if (!isMagicPresent(var0)) {
         return -1;
      } else {
         int var3 = var0 >>> 19 & 3;
         if (var3 == 1) {
            return -1;
         } else {
            int var1 = var0 >>> 17 & 3;
            if (var1 == 0) {
               return -1;
            } else {
               int var2 = var0 >>> 12 & 15;
               return var2 != 0 && var2 != 15 && (var0 >>> 10 & 3) != 3 ? getFrameSizeInSamples(var3, var1) : -1;
            }
         }
      }
   }

   public static final class Header {
      public int bitrate;
      public int channels;
      public int frameSize;
      public String mimeType;
      public int sampleRate;
      public int samplesPerFrame;
      public int version;

      public boolean setForHeaderData(int var1) {
         if (!MpegAudioUtil.isMagicPresent(var1)) {
            return false;
         } else {
            int var6 = var1 >>> 19 & 3;
            if (var6 == 1) {
               return false;
            } else {
               int var5 = var1 >>> 17 & 3;
               if (var5 == 0) {
                  return false;
               } else {
                  int var7 = var1 >>> 12 & 15;
                  if (var7 != 0 && var7 != 15) {
                     int var2 = var1 >>> 10 & 3;
                     if (var2 == 3) {
                        return false;
                     } else {
                        this.version = var6;
                        this.mimeType = MpegAudioUtil.MIME_TYPE_BY_LAYER[3 - var5];
                        var2 = MpegAudioUtil.SAMPLING_RATE_V1[var2];
                        this.sampleRate = var2;
                        byte var3 = 2;
                        if (var6 == 2) {
                           this.sampleRate = var2 / 2;
                        } else if (var6 == 0) {
                           this.sampleRate = var2 / 4;
                        }

                        int var4 = var1 >>> 9 & 1;
                        this.samplesPerFrame = MpegAudioUtil.getFrameSizeInSamples(var6, var5);
                        if (var5 == 3) {
                           if (var6 == 3) {
                              var2 = MpegAudioUtil.BITRATE_V1_L1[var7 - 1];
                           } else {
                              var2 = MpegAudioUtil.BITRATE_V2_L1[var7 - 1];
                           }

                           this.bitrate = var2;
                           this.frameSize = (var2 * 12 / this.sampleRate + var4) * 4;
                        } else {
                           int var10 = 144;
                           if (var6 == 3) {
                              if (var5 == 2) {
                                 var10 = MpegAudioUtil.BITRATE_V1_L2[var7 - 1];
                              } else {
                                 var10 = MpegAudioUtil.BITRATE_V1_L3[var7 - 1];
                              }

                              this.bitrate = var10;
                              this.frameSize = var10 * 144 / this.sampleRate + var4;
                           } else {
                              var6 = MpegAudioUtil.BITRATE_V2[var7 - 1];
                              this.bitrate = var6;
                              if (var5 == 1) {
                                 var10 = 72;
                              }

                              this.frameSize = var10 * var6 / this.sampleRate + var4;
                           }
                        }

                        byte var12 = var3;
                        if ((var1 >> 6 & 3) == 3) {
                           var12 = 1;
                        }

                        this.channels = var12;
                        return true;
                     }
                  } else {
                     return false;
                  }
               }
            }
         }
      }
   }
}
