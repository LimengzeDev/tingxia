package com.google.android.exoplayer2.mediacodec;

import android.graphics.Point;
import android.media.MediaCodecInfo.AudioCapabilities;
import android.media.MediaCodecInfo.CodecCapabilities;
import android.media.MediaCodecInfo.CodecProfileLevel;
import android.media.MediaCodecInfo.VideoCapabilities;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.decoder.DecoderReuseEvaluation;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;

public final class MediaCodecInfo {
   public static final int MAX_SUPPORTED_INSTANCES_UNKNOWN = -1;
   public static final String TAG = "MediaCodecInfo";
   public final boolean adaptive;
   public final CodecCapabilities capabilities;
   public final String codecMimeType;
   public final boolean hardwareAccelerated;
   private final boolean isVideo;
   public final String mimeType;
   public final String name;
   public final boolean secure;
   public final boolean softwareOnly;
   public final boolean tunneling;
   public final boolean vendor;

   MediaCodecInfo(
      String var1, String var2, String var3, CodecCapabilities var4, boolean var5, boolean var6, boolean var7, boolean var8, boolean var9, boolean var10
   ) {
      this.name = (String)Assertions.checkNotNull(var1);
      this.mimeType = var2;
      this.codecMimeType = var3;
      this.capabilities = var4;
      this.hardwareAccelerated = var5;
      this.softwareOnly = var6;
      this.vendor = var7;
      this.adaptive = var8;
      this.tunneling = var9;
      this.secure = var10;
      this.isVideo = MimeTypes.isVideo(var2);
   }

   private static int adjustMaxInputChannelCount(String var0, String var1, int var2) {
      if (var2 <= 1
         && (Util.SDK_INT < 26 || var2 <= 0)
         && !"audio/mpeg".equals(var1)
         && !"audio/3gpp".equals(var1)
         && !"audio/amr-wb".equals(var1)
         && !"audio/mp4a-latm".equals(var1)
         && !"audio/vorbis".equals(var1)
         && !"audio/opus".equals(var1)
         && !"audio/raw".equals(var1)
         && !"audio/flac".equals(var1)
         && !"audio/g711-alaw".equals(var1)
         && !"audio/g711-mlaw".equals(var1)
         && !"audio/gsm".equals(var1)) {
         byte var3;
         if ("audio/ac3".equals(var1)) {
            var3 = 6;
         } else if ("audio/eac3".equals(var1)) {
            var3 = 16;
         } else {
            var3 = 30;
         }

         StringBuilder var4 = new StringBuilder(String.valueOf(var0).length() + 59);
         var4.append("AssumedMaxChannelAdjustment: ");
         var4.append(var0);
         var4.append(", [");
         var4.append(var2);
         var4.append(" to ");
         var4.append((int)var3);
         var4.append("]");
         Log.w("MediaCodecInfo", var4.toString());
         return var3;
      } else {
         return var2;
      }
   }

   private static Point alignVideoSizeV21(VideoCapabilities var0, int var1, int var2) {
      int var3 = var0.getWidthAlignment();
      int var4 = var0.getHeightAlignment();
      return new Point(Util.ceilDivide(var1, var3) * var3, Util.ceilDivide(var2, var4) * var4);
   }

   private static boolean areSizeAndRateSupportedV21(VideoCapabilities var0, int var1, int var2, double var3) {
      Point var5 = alignVideoSizeV21(var0, var1, var2);
      var1 = var5.x;
      var2 = var5.y;
      return var3 != -1.0 && !(var3 < 1.0) ? var0.areSizeAndRateSupported(var1, var2, Math.floor(var3)) : var0.isSizeSupported(var1, var2);
   }

   private static CodecProfileLevel[] estimateLegacyVp9ProfileLevels(CodecCapabilities var0) {
      int var1;
      label44: {
         if (var0 != null) {
            VideoCapabilities var2 = var0.getVideoCapabilities();
            if (var2 != null) {
               var1 = (Integer)var2.getBitrateRange().getUpper();
               break label44;
            }
         }

         var1 = 0;
      }

      short var4;
      if (var1 >= 180000000) {
         var4 = 1024;
      } else if (var1 >= 120000000) {
         var4 = 512;
      } else if (var1 >= 60000000) {
         var4 = 256;
      } else if (var1 >= 30000000) {
         var4 = 128;
      } else if (var1 >= 18000000) {
         var4 = 64;
      } else if (var1 >= 12000000) {
         var4 = 32;
      } else if (var1 >= 7200000) {
         var4 = 16;
      } else if (var1 >= 3600000) {
         var4 = 8;
      } else if (var1 >= 1800000) {
         var4 = 4;
      } else if (var1 >= 800000) {
         var4 = 2;
      } else {
         var4 = 1;
      }

      CodecProfileLevel var3 = new CodecProfileLevel();
      var3.profile = 1;
      var3.level = var4;
      return new CodecProfileLevel[]{var3};
   }

   private static int getMaxSupportedInstancesV23(CodecCapabilities var0) {
      return var0.getMaxSupportedInstances();
   }

   private static boolean isAdaptive(CodecCapabilities var0) {
      boolean var1;
      if (Util.SDK_INT >= 19 && isAdaptiveV19(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isAdaptiveV19(CodecCapabilities var0) {
      return var0.isFeatureSupported("adaptive-playback");
   }

   private boolean isCodecProfileAndLevelSupported(Format var1) {
      if (var1.codecs == null) {
         return true;
      } else {
         Pair var6 = MediaCodecUtil.getCodecProfileAndLevel(var1);
         if (var6 == null) {
            return true;
         } else {
            int var2;
            int var3;
            int var4 = (Integer)var6.first;
            int var5 = (Integer)var6.second;
            var3 = var5;
            var2 = var4;
            label48:
            if ("video/dolby-vision".equals(var1.sampleMimeType)) {
               if ("video/avc".equals(this.mimeType)) {
                  var2 = 8;
               } else {
                  var3 = var5;
                  var2 = var4;
                  if (!"video/hevc".equals(this.mimeType)) {
                     break label48;
                  }

                  var2 = 2;
               }

               var3 = 0;
            }

            if (!this.isVideo && var2 != 42) {
               return true;
            } else {
               CodecProfileLevel[] var7 = this.getProfileLevels();
               CodecProfileLevel[] var11 = var7;
               if (Util.SDK_INT <= 23) {
                  var11 = var7;
                  if ("video/x-vnd.on2.vp9".equals(this.mimeType)) {
                     var11 = var7;
                     if (var7.length == 0) {
                        var11 = estimateLegacyVp9ProfileLevels(this.capabilities);
                     }
                  }
               }

               for (CodecProfileLevel var13 : var11) {
                  if (var13.profile == var2 && var13.level >= var3) {
                     return true;
                  }
               }

               String var14 = var1.codecs;
               String var8 = this.codecMimeType;
               StringBuilder var12 = new StringBuilder(String.valueOf(var14).length() + 22 + String.valueOf(var8).length());
               var12.append("codec.profileLevel, ");
               var12.append(var14);
               var12.append(", ");
               var12.append(var8);
               this.logNoSupport(var12.toString());
               return false;
            }
         }
      }
   }

   private boolean isSampleMimeTypeSupported(Format var1) {
      boolean var2;
      if (!this.mimeType.equals(var1.sampleMimeType) && !this.mimeType.equals(MediaCodecUtil.getAlternativeCodecMimeType(var1))) {
         var2 = false;
      } else {
         var2 = true;
      }

      return var2;
   }

   private static boolean isSecure(CodecCapabilities var0) {
      boolean var1;
      if (Util.SDK_INT >= 21 && isSecureV21(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isSecureV21(CodecCapabilities var0) {
      return var0.isFeatureSupported("secure-playback");
   }

   private static boolean isTunneling(CodecCapabilities var0) {
      boolean var1;
      if (Util.SDK_INT >= 21 && isTunnelingV21(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isTunnelingV21(CodecCapabilities var0) {
      return var0.isFeatureSupported("tunneled-playback");
   }

   private void logAssumedSupport(String var1) {
      String var3 = this.name;
      String var4 = this.mimeType;
      String var2 = Util.DEVICE_DEBUG_INFO;
      StringBuilder var5 = new StringBuilder(
         String.valueOf(var1).length() + 25 + String.valueOf(var3).length() + String.valueOf(var4).length() + String.valueOf(var2).length()
      );
      var5.append("AssumedSupport [");
      var5.append(var1);
      var5.append("] [");
      var5.append(var3);
      var5.append(", ");
      var5.append(var4);
      var5.append("] [");
      var5.append(var2);
      var5.append("]");
      Log.d("MediaCodecInfo", var5.toString());
   }

   private void logNoSupport(String var1) {
      String var2 = this.name;
      String var3 = this.mimeType;
      String var4 = Util.DEVICE_DEBUG_INFO;
      StringBuilder var5 = new StringBuilder(
         String.valueOf(var1).length() + 20 + String.valueOf(var2).length() + String.valueOf(var3).length() + String.valueOf(var4).length()
      );
      var5.append("NoSupport [");
      var5.append(var1);
      var5.append("] [");
      var5.append(var2);
      var5.append(", ");
      var5.append(var3);
      var5.append("] [");
      var5.append(var4);
      var5.append("]");
      Log.d("MediaCodecInfo", var5.toString());
   }

   private static boolean needsAdaptationFlushWorkaround(String var0) {
      return "audio/opus".equals(var0);
   }

   private static boolean needsAdaptationReconfigureWorkaround(String var0) {
      boolean var1;
      if (Util.MODEL.startsWith("SM-T230") && "OMX.MARVELL.VIDEO.HW.CODA7542DECODER".equals(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean needsDisableAdaptationWorkaround(String var0) {
      boolean var1;
      if (Util.SDK_INT > 22
         || !"ODROID-XU3".equals(Util.MODEL) && !"Nexus 10".equals(Util.MODEL)
         || !"OMX.Exynos.AVC.Decoder".equals(var0) && !"OMX.Exynos.AVC.Decoder.secure".equals(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   private static final boolean needsRotatedVerticalResolutionWorkaround(String var0) {
      return !"OMX.MTK.VIDEO.DECODER.HEVC".equals(var0) || !"mcv5a".equals(Util.DEVICE);
   }

   public static MediaCodecInfo newInstance(
      String var0, String var1, String var2, CodecCapabilities var3, boolean var4, boolean var5, boolean var6, boolean var7, boolean var8
   ) {
      if (!var7 && var3 != null && isAdaptive(var3) && !needsDisableAdaptationWorkaround(var0)) {
         var7 = true;
      } else {
         var7 = false;
      }

      boolean var9;
      if (var3 != null && isTunneling(var3)) {
         var9 = true;
      } else {
         var9 = false;
      }

      if (var8 || var3 != null && isSecure(var3)) {
         var8 = true;
      } else {
         var8 = false;
      }

      return new MediaCodecInfo(var0, var1, var2, var3, var4, var5, var6, var7, var9, var8);
   }

   public Point alignVideoSizeV21(int var1, int var2) {
      CodecCapabilities var3 = this.capabilities;
      if (var3 == null) {
         return null;
      } else {
         VideoCapabilities var4 = var3.getVideoCapabilities();
         return var4 == null ? null : alignVideoSizeV21(var4, var1, var2);
      }
   }

   public DecoderReuseEvaluation canReuseCodec(Format var1, Format var2) {
      byte var3;
      if (!Util.areEqual(var1.sampleMimeType, var2.sampleMimeType)) {
         var3 = 8;
      } else {
         var3 = 0;
      }

      int var14;
      if (this.isVideo) {
         var14 = var3;
         if (var1.rotationDegrees != var2.rotationDegrees) {
            var14 = var3 | 1024;
         }

         var3 = var14;
         label77:
         if (!this.adaptive) {
            if (var1.width == var2.width) {
               var3 = var14;
               if (var1.height == var2.height) {
                  break label77;
               }
            }

            var3 = var14 | 512;
         }

         var14 = var3;
         if (!Util.areEqual(var1.colorInfo, var2.colorInfo)) {
            var14 = var3 | 2048;
         }

         var3 = var14;
         if (needsAdaptationReconfigureWorkaround(this.name)) {
            var3 = var14;
            if (!var1.initializationDataEquals(var2)) {
               var3 = var14 | 2;
            }
         }

         var14 = var3;
         if (var3 == 0) {
            String var6 = this.name;
            byte var10;
            if (var1.initializationDataEquals(var2)) {
               var10 = 3;
            } else {
               var10 = 2;
            }

            return new DecoderReuseEvaluation(var6, var1, var2, var10, 0);
         }
      } else {
         int var5 = var3;
         if (var1.channelCount != var2.channelCount) {
            var5 = var3 | 4096;
         }

         var14 = var5;
         if (var1.sampleRate != var2.sampleRate) {
            var14 = var5 | 8192;
         }

         var3 = var14;
         if (var1.pcmEncoding != var2.pcmEncoding) {
            var3 = var14 | 16384;
         }

         if (var3 == 0 && "audio/mp4a-latm".equals(this.mimeType)) {
            Pair var19 = MediaCodecUtil.getCodecProfileAndLevel(var1);
            Pair var7 = MediaCodecUtil.getCodecProfileAndLevel(var2);
            if (var19 != null && var7 != null) {
               var14 = (Integer)var19.first;
               var5 = (Integer)var7.first;
               if (var14 == 42 && var5 == 42) {
                  return new DecoderReuseEvaluation(this.name, var1, var2, 3, 0);
               }
            }
         }

         var14 = var3;
         if (!var1.initializationDataEquals(var2)) {
            var14 = var3 | 32;
         }

         var3 = var14;
         if (needsAdaptationFlushWorkaround(this.mimeType)) {
            var3 = var14 | 2;
         }

         var14 = var3;
         if (var3 == 0) {
            return new DecoderReuseEvaluation(this.name, var1, var2, 1, 0);
         }
      }

      return new DecoderReuseEvaluation(this.name, var1, var2, 0, var14);
   }

   public int getMaxSupportedInstances() {
      if (Util.SDK_INT >= 23) {
         CodecCapabilities var1 = this.capabilities;
         if (var1 != null) {
            return getMaxSupportedInstancesV23(var1);
         }
      }

      return -1;
   }

   public CodecProfileLevel[] getProfileLevels() {
      CodecCapabilities var1 = this.capabilities;
      CodecProfileLevel[] var2;
      if (var1 != null && var1.profileLevels != null) {
         var2 = this.capabilities.profileLevels;
      } else {
         var2 = new CodecProfileLevel[0];
      }

      return var2;
   }

   public boolean isAudioChannelCountSupportedV21(int var1) {
      CodecCapabilities var2 = this.capabilities;
      if (var2 == null) {
         this.logNoSupport("channelCount.caps");
         return false;
      } else {
         AudioCapabilities var3 = var2.getAudioCapabilities();
         if (var3 == null) {
            this.logNoSupport("channelCount.aCaps");
            return false;
         } else if (adjustMaxInputChannelCount(this.name, this.mimeType, var3.getMaxInputChannelCount()) < var1) {
            StringBuilder var4 = new StringBuilder(33);
            var4.append("channelCount.support, ");
            var4.append(var1);
            this.logNoSupport(var4.toString());
            return false;
         } else {
            return true;
         }
      }
   }

   public boolean isAudioSampleRateSupportedV21(int var1) {
      CodecCapabilities var2 = this.capabilities;
      if (var2 == null) {
         this.logNoSupport("sampleRate.caps");
         return false;
      } else {
         AudioCapabilities var3 = var2.getAudioCapabilities();
         if (var3 == null) {
            this.logNoSupport("sampleRate.aCaps");
            return false;
         } else if (!var3.isSampleRateSupported(var1)) {
            StringBuilder var4 = new StringBuilder(31);
            var4.append("sampleRate.support, ");
            var4.append(var1);
            this.logNoSupport(var4.toString());
            return false;
         } else {
            return true;
         }
      }
   }

   public boolean isFormatSupported(Format var1) throws MediaCodecUtil.DecoderQueryException {
      boolean var6 = this.isSampleMimeTypeSupported(var1);
      boolean var5 = false;
      boolean var4 = false;
      if (!var6) {
         return false;
      } else if (!this.isCodecProfileAndLevelSupported(var1)) {
         return false;
      } else if (this.isVideo) {
         if (var1.width <= 0 || var1.height <= 0) {
            return true;
         } else if (Util.SDK_INT >= 21) {
            return this.isVideoSizeAndRateSupportedV21(var1.width, var1.height, (double)var1.frameRate);
         } else {
            if (var1.width * var1.height <= MediaCodecUtil.maxH264DecodableFrameSize()) {
               var4 = true;
            }

            if (!var4) {
               int var3 = var1.width;
               int var2 = var1.height;
               StringBuilder var7 = new StringBuilder(40);
               var7.append("legacyFrameSize, ");
               var7.append(var3);
               var7.append("x");
               var7.append(var2);
               this.logNoSupport(var7.toString());
            }

            return var4;
         }
      } else {
         if (Util.SDK_INT >= 21) {
            if (var1.sampleRate != -1 && !this.isAudioSampleRateSupportedV21(var1.sampleRate)) {
               return var5;
            }

            if (var1.channelCount != -1 && !this.isAudioChannelCountSupportedV21(var1.channelCount)) {
               return var5;
            }
         }

         return true;
      }
   }

   public boolean isHdr10PlusOutOfBandMetadataSupported() {
      if (Util.SDK_INT >= 29 && "video/x-vnd.on2.vp9".equals(this.mimeType)) {
         CodecProfileLevel[] var3 = this.getProfileLevels();
         int var2 = var3.length;

         for (int var1 = 0; var1 < var2; var1++) {
            if (var3[var1].profile == 16384) {
               return true;
            }
         }
      }

      return false;
   }

   public boolean isSeamlessAdaptationSupported(Format var1) {
      if (this.isVideo) {
         return this.adaptive;
      } else {
         Pair var3 = MediaCodecUtil.getCodecProfileAndLevel(var1);
         boolean var2;
         if (var3 != null && (Integer)var3.first == 42) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   @Deprecated
   public boolean isSeamlessAdaptationSupported(Format var1, Format var2, boolean var3) {
      Format var5 = var2;
      if (!var3) {
         var5 = var2;
         if (var1.colorInfo != null) {
            var5 = var2;
            if (var2.colorInfo == null) {
               var5 = var2.buildUpon().setColorInfo(var1.colorInfo).build();
            }
         }
      }

      int var4 = this.canReuseCodec(var1, var5).result;
      if (var4 != 2 && var4 != 3) {
         var3 = false;
      } else {
         var3 = true;
      }

      return var3;
   }

   public boolean isVideoSizeAndRateSupportedV21(int var1, int var2, double var3) {
      CodecCapabilities var5 = this.capabilities;
      if (var5 == null) {
         this.logNoSupport("sizeAndRate.caps");
         return false;
      } else {
         VideoCapabilities var6 = var5.getVideoCapabilities();
         if (var6 == null) {
            this.logNoSupport("sizeAndRate.vCaps");
            return false;
         } else {
            if (!areSizeAndRateSupportedV21(var6, var1, var2, var3)) {
               if (var1 >= var2 || !needsRotatedVerticalResolutionWorkaround(this.name) || !areSizeAndRateSupportedV21(var6, var2, var1, var3)) {
                  StringBuilder var8 = new StringBuilder(69);
                  var8.append("sizeAndRate.support, ");
                  var8.append(var1);
                  var8.append("x");
                  var8.append(var2);
                  var8.append("x");
                  var8.append(var3);
                  this.logNoSupport(var8.toString());
                  return false;
               }

               StringBuilder var7 = new StringBuilder(69);
               var7.append("sizeAndRate.rotated, ");
               var7.append(var1);
               var7.append("x");
               var7.append(var2);
               var7.append("x");
               var7.append(var3);
               this.logAssumedSupport(var7.toString());
            }

            return true;
         }
      }
   }

   @Override
   public String toString() {
      return this.name;
   }
}
