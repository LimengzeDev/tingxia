package com.google.android.exoplayer2;

import android.os.Bundle;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.common.base.Joiner;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.UUID;

public final class Format implements Bundleable {
   public static final Bundleable.Creator<Format> CREATOR = Format$$ExternalSyntheticLambda0.INSTANCE;
   private static final Format DEFAULT = new Format.Builder().build();
   private static final int FIELD_ACCESSIBILITY_CHANNEL = 28;
   private static final int FIELD_AVERAGE_BITRATE = 5;
   private static final int FIELD_CHANNEL_COUNT = 23;
   private static final int FIELD_CODECS = 7;
   private static final int FIELD_COLOR_INFO = 22;
   private static final int FIELD_CONTAINER_MIME_TYPE = 9;
   private static final int FIELD_CRYPTO_TYPE = 29;
   private static final int FIELD_DRM_INIT_DATA = 13;
   private static final int FIELD_ENCODER_DELAY = 26;
   private static final int FIELD_ENCODER_PADDING = 27;
   private static final int FIELD_FRAME_RATE = 17;
   private static final int FIELD_HEIGHT = 16;
   private static final int FIELD_ID = 0;
   private static final int FIELD_INITIALIZATION_DATA = 12;
   private static final int FIELD_LABEL = 1;
   private static final int FIELD_LANGUAGE = 2;
   private static final int FIELD_MAX_INPUT_SIZE = 11;
   private static final int FIELD_METADATA = 8;
   private static final int FIELD_PCM_ENCODING = 25;
   private static final int FIELD_PEAK_BITRATE = 6;
   private static final int FIELD_PIXEL_WIDTH_HEIGHT_RATIO = 19;
   private static final int FIELD_PROJECTION_DATA = 20;
   private static final int FIELD_ROLE_FLAGS = 4;
   private static final int FIELD_ROTATION_DEGREES = 18;
   private static final int FIELD_SAMPLE_MIME_TYPE = 10;
   private static final int FIELD_SAMPLE_RATE = 24;
   private static final int FIELD_SELECTION_FLAGS = 3;
   private static final int FIELD_STEREO_MODE = 21;
   private static final int FIELD_SUBSAMPLE_OFFSET_US = 14;
   private static final int FIELD_WIDTH = 15;
   public static final int NO_VALUE = -1;
   public static final long OFFSET_SAMPLE_RELATIVE = Long.MAX_VALUE;
   public final int accessibilityChannel;
   public final int averageBitrate;
   public final int bitrate;
   public final int channelCount;
   public final String codecs;
   public final ColorInfo colorInfo;
   public final String containerMimeType;
   public final int cryptoType;
   public final DrmInitData drmInitData;
   public final int encoderDelay;
   public final int encoderPadding;
   public final float frameRate;
   private int hashCode;
   public final int height;
   public final String id;
   public final List<byte[]> initializationData;
   public final String label;
   public final String language;
   public final int maxInputSize;
   public final Metadata metadata;
   public final int pcmEncoding;
   public final int peakBitrate;
   public final float pixelWidthHeightRatio;
   public final byte[] projectionData;
   public final int roleFlags;
   public final int rotationDegrees;
   public final String sampleMimeType;
   public final int sampleRate;
   public final int selectionFlags;
   public final int stereoMode;
   public final long subsampleOffsetUs;
   public final int width;

   private Format(Format.Builder var1) {
      this.id = var1.id;
      this.label = var1.label;
      this.language = Util.normalizeLanguageCode(var1.language);
      this.selectionFlags = var1.selectionFlags;
      this.roleFlags = var1.roleFlags;
      int var3 = var1.averageBitrate;
      this.averageBitrate = var3;
      int var4 = var1.peakBitrate;
      this.peakBitrate = var4;
      if (var4 != -1) {
         var3 = var4;
      }

      this.bitrate = var3;
      this.codecs = var1.codecs;
      this.metadata = var1.metadata;
      this.containerMimeType = var1.containerMimeType;
      this.sampleMimeType = var1.sampleMimeType;
      this.maxInputSize = var1.maxInputSize;
      List var5;
      if (var1.initializationData == null) {
         var5 = Collections.emptyList();
      } else {
         var5 = var1.initializationData;
      }

      this.initializationData = var5;
      DrmInitData var11 = var1.drmInitData;
      this.drmInitData = var11;
      this.subsampleOffsetUs = var1.subsampleOffsetUs;
      this.width = var1.width;
      this.height = var1.height;
      this.frameRate = var1.frameRate;
      var3 = var1.rotationDegrees;
      byte var10 = 0;
      if (var3 == -1) {
         var3 = 0;
      } else {
         var3 = var1.rotationDegrees;
      }

      this.rotationDegrees = var3;
      float var2;
      if (var1.pixelWidthHeightRatio == -1.0F) {
         var2 = 1.0F;
      } else {
         var2 = var1.pixelWidthHeightRatio;
      }

      this.pixelWidthHeightRatio = var2;
      this.projectionData = var1.projectionData;
      this.stereoMode = var1.stereoMode;
      this.colorInfo = var1.colorInfo;
      this.channelCount = var1.channelCount;
      this.sampleRate = var1.sampleRate;
      this.pcmEncoding = var1.pcmEncoding;
      if (var1.encoderDelay == -1) {
         var3 = 0;
      } else {
         var3 = var1.encoderDelay;
      }

      this.encoderDelay = var3;
      if (var1.encoderPadding == -1) {
         var3 = var10;
      } else {
         var3 = var1.encoderPadding;
      }

      this.encoderPadding = var3;
      this.accessibilityChannel = var1.accessibilityChannel;
      if (var1.cryptoType == 0 && var11 != null) {
         this.cryptoType = 1;
      } else {
         this.cryptoType = var1.cryptoType;
      }
   }

   @Deprecated
   public static Format createAudioSampleFormat(
      String var0, String var1, String var2, int var3, int var4, int var5, int var6, int var7, List<byte[]> var8, DrmInitData var9, int var10, String var11
   ) {
      return new Format.Builder()
         .setId(var0)
         .setLanguage(var11)
         .setSelectionFlags(var10)
         .setAverageBitrate(var3)
         .setPeakBitrate(var3)
         .setCodecs(var2)
         .setSampleMimeType(var1)
         .setMaxInputSize(var4)
         .setInitializationData(var8)
         .setDrmInitData(var9)
         .setChannelCount(var5)
         .setSampleRate(var6)
         .setPcmEncoding(var7)
         .build();
   }

   @Deprecated
   public static Format createAudioSampleFormat(
      String var0, String var1, String var2, int var3, int var4, int var5, int var6, List<byte[]> var7, DrmInitData var8, int var9, String var10
   ) {
      return new Format.Builder()
         .setId(var0)
         .setLanguage(var10)
         .setSelectionFlags(var9)
         .setAverageBitrate(var3)
         .setPeakBitrate(var3)
         .setCodecs(var2)
         .setSampleMimeType(var1)
         .setMaxInputSize(var4)
         .setInitializationData(var7)
         .setDrmInitData(var8)
         .setChannelCount(var5)
         .setSampleRate(var6)
         .build();
   }

   @Deprecated
   public static Format createContainerFormat(String var0, String var1, String var2, String var3, String var4, int var5, int var6, int var7, String var8) {
      return new Format.Builder()
         .setId(var0)
         .setLabel(var1)
         .setLanguage(var8)
         .setSelectionFlags(var6)
         .setRoleFlags(var7)
         .setAverageBitrate(var5)
         .setPeakBitrate(var5)
         .setCodecs(var4)
         .setContainerMimeType(var2)
         .setSampleMimeType(var3)
         .build();
   }

   @Deprecated
   public static Format createSampleFormat(String var0, String var1) {
      return new Format.Builder().setId(var0).setSampleMimeType(var1).build();
   }

   @Deprecated
   public static Format createVideoSampleFormat(
      String var0, String var1, String var2, int var3, int var4, int var5, int var6, float var7, List<byte[]> var8, int var9, float var10, DrmInitData var11
   ) {
      return new Format.Builder()
         .setId(var0)
         .setAverageBitrate(var3)
         .setPeakBitrate(var3)
         .setCodecs(var2)
         .setSampleMimeType(var1)
         .setMaxInputSize(var4)
         .setInitializationData(var8)
         .setDrmInitData(var11)
         .setWidth(var5)
         .setHeight(var6)
         .setFrameRate(var7)
         .setRotationDegrees(var9)
         .setPixelWidthHeightRatio(var10)
         .build();
   }

   @Deprecated
   public static Format createVideoSampleFormat(
      String var0, String var1, String var2, int var3, int var4, int var5, int var6, float var7, List<byte[]> var8, DrmInitData var9
   ) {
      return new Format.Builder()
         .setId(var0)
         .setAverageBitrate(var3)
         .setPeakBitrate(var3)
         .setCodecs(var2)
         .setSampleMimeType(var1)
         .setMaxInputSize(var4)
         .setInitializationData(var8)
         .setDrmInitData(var9)
         .setWidth(var5)
         .setHeight(var6)
         .setFrameRate(var7)
         .build();
   }

   private static <T> T defaultIfNull(T var0, T var1) {
      if (var0 == null) {
         var0 = var1;
      }

      return (T)var0;
   }

   private static Format fromBundle(Bundle var0) {
      Format.Builder var2 = new Format.Builder();
      BundleableUtil.ensureClassLoader(var0);
      int var1 = 0;
      String var4 = var0.getString(keyForField(0));
      Format var3 = DEFAULT;
      var2.setId(defaultIfNull(var4, var3.id))
         .setLabel(defaultIfNull(var0.getString(keyForField(1)), var3.label))
         .setLanguage(defaultIfNull(var0.getString(keyForField(2)), var3.language))
         .setSelectionFlags(var0.getInt(keyForField(3), var3.selectionFlags))
         .setRoleFlags(var0.getInt(keyForField(4), var3.roleFlags))
         .setAverageBitrate(var0.getInt(keyForField(5), var3.averageBitrate))
         .setPeakBitrate(var0.getInt(keyForField(6), var3.peakBitrate))
         .setCodecs(defaultIfNull(var0.getString(keyForField(7)), var3.codecs))
         .setMetadata(defaultIfNull((Metadata)var0.getParcelable(keyForField(8)), var3.metadata))
         .setContainerMimeType(defaultIfNull(var0.getString(keyForField(9)), var3.containerMimeType))
         .setSampleMimeType(defaultIfNull(var0.getString(keyForField(10)), var3.sampleMimeType))
         .setMaxInputSize(var0.getInt(keyForField(11), var3.maxInputSize));
      ArrayList var6 = new ArrayList();

      while (true) {
         byte[] var8 = var0.getByteArray(keyForInitializationData(var1));
         if (var8 == null) {
            Format.Builder var9 = var2.setInitializationData(var6).setDrmInitData((DrmInitData)var0.getParcelable(keyForField(13)));
            String var5 = keyForField(14);
            var3 = DEFAULT;
            var9.setSubsampleOffsetUs(var0.getLong(var5, var3.subsampleOffsetUs))
               .setWidth(var0.getInt(keyForField(15), var3.width))
               .setHeight(var0.getInt(keyForField(16), var3.height))
               .setFrameRate(var0.getFloat(keyForField(17), var3.frameRate))
               .setRotationDegrees(var0.getInt(keyForField(18), var3.rotationDegrees))
               .setPixelWidthHeightRatio(var0.getFloat(keyForField(19), var3.pixelWidthHeightRatio))
               .setProjectionData(var0.getByteArray(keyForField(20)))
               .setStereoMode(var0.getInt(keyForField(21), var3.stereoMode))
               .setColorInfo((ColorInfo)BundleableUtil.fromNullableBundle(ColorInfo.CREATOR, var0.getBundle(keyForField(22))))
               .setChannelCount(var0.getInt(keyForField(23), var3.channelCount))
               .setSampleRate(var0.getInt(keyForField(24), var3.sampleRate))
               .setPcmEncoding(var0.getInt(keyForField(25), var3.pcmEncoding))
               .setEncoderDelay(var0.getInt(keyForField(26), var3.encoderDelay))
               .setEncoderPadding(var0.getInt(keyForField(27), var3.encoderPadding))
               .setAccessibilityChannel(var0.getInt(keyForField(28), var3.accessibilityChannel))
               .setCryptoType(var0.getInt(keyForField(29), var3.cryptoType));
            return var2.build();
         }

         var6.add(var8);
         var1++;
      }
   }

   private static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   private static String keyForInitializationData(int var0) {
      String var3 = keyForField(12);
      String var2 = Integer.toString(var0, 36);
      StringBuilder var1 = new StringBuilder(String.valueOf(var3).length() + 1 + String.valueOf(var2).length());
      var1.append(var3);
      var1.append("_");
      var1.append(var2);
      return var1.toString();
   }

   public static String toLogString(Format var0) {
      if (var0 == null) {
         return "null";
      } else {
         StringBuilder var2 = new StringBuilder();
         var2.append("id=");
         var2.append(var0.id);
         var2.append(", mimeType=");
         var2.append(var0.sampleMimeType);
         if (var0.bitrate != -1) {
            var2.append(", bitrate=");
            var2.append(var0.bitrate);
         }

         if (var0.codecs != null) {
            var2.append(", codecs=");
            var2.append(var0.codecs);
         }

         if (var0.drmInitData != null) {
            LinkedHashSet var3 = new LinkedHashSet();

            for (int var1 = 0; var1 < var0.drmInitData.schemeDataCount; var1++) {
               UUID var4 = var0.drmInitData.get(var1).uuid;
               if (var4.equals(C.COMMON_PSSH_UUID)) {
                  var3.add("cenc");
               } else if (var4.equals(C.CLEARKEY_UUID)) {
                  var3.add("clearkey");
               } else if (var4.equals(C.PLAYREADY_UUID)) {
                  var3.add("playready");
               } else if (var4.equals(C.WIDEVINE_UUID)) {
                  var3.add("widevine");
               } else if (var4.equals(C.UUID_NIL)) {
                  var3.add("universal");
               } else {
                  String var5 = String.valueOf(var4);
                  StringBuilder var8 = new StringBuilder(String.valueOf(var5).length() + 10);
                  var8.append("unknown (");
                  var8.append(var5);
                  var8.append(")");
                  var3.add(var8.toString());
               }
            }

            var2.append(", drm=[");
            Joiner.on(',').appendTo(var2, var3);
            var2.append(']');
         }

         if (var0.width != -1 && var0.height != -1) {
            var2.append(", res=");
            var2.append(var0.width);
            var2.append("x");
            var2.append(var0.height);
         }

         if (var0.frameRate != -1.0F) {
            var2.append(", fps=");
            var2.append(var0.frameRate);
         }

         if (var0.channelCount != -1) {
            var2.append(", channels=");
            var2.append(var0.channelCount);
         }

         if (var0.sampleRate != -1) {
            var2.append(", sample_rate=");
            var2.append(var0.sampleRate);
         }

         if (var0.language != null) {
            var2.append(", language=");
            var2.append(var0.language);
         }

         if (var0.label != null) {
            var2.append(", label=");
            var2.append(var0.label);
         }

         if (var0.selectionFlags != 0) {
            ArrayList var6 = new ArrayList();
            if ((var0.selectionFlags & 4) != 0) {
               var6.add("auto");
            }

            if ((var0.selectionFlags & 1) != 0) {
               var6.add("default");
            }

            if ((var0.selectionFlags & 2) != 0) {
               var6.add("forced");
            }

            var2.append(", selectionFlags=[");
            Joiner.on(',').appendTo(var2, var6);
            var2.append("]");
         }

         if (var0.roleFlags != 0) {
            ArrayList var7 = new ArrayList();
            if ((var0.roleFlags & 1) != 0) {
               var7.add("main");
            }

            if ((var0.roleFlags & 2) != 0) {
               var7.add("alt");
            }

            if ((var0.roleFlags & 4) != 0) {
               var7.add("supplementary");
            }

            if ((var0.roleFlags & 8) != 0) {
               var7.add("commentary");
            }

            if ((var0.roleFlags & 16) != 0) {
               var7.add("dub");
            }

            if ((var0.roleFlags & 32) != 0) {
               var7.add("emergency");
            }

            if ((var0.roleFlags & 64) != 0) {
               var7.add("caption");
            }

            if ((var0.roleFlags & 128) != 0) {
               var7.add("subtitle");
            }

            if ((var0.roleFlags & 256) != 0) {
               var7.add("sign");
            }

            if ((var0.roleFlags & 512) != 0) {
               var7.add("describes-video");
            }

            if ((var0.roleFlags & 1024) != 0) {
               var7.add("describes-music");
            }

            if ((var0.roleFlags & 2048) != 0) {
               var7.add("enhanced-intelligibility");
            }

            if ((var0.roleFlags & 4096) != 0) {
               var7.add("transcribes-dialog");
            }

            if ((var0.roleFlags & 8192) != 0) {
               var7.add("easy-read");
            }

            if ((var0.roleFlags & 16384) != 0) {
               var7.add("trick-play");
            }

            var2.append(", roleFlags=[");
            Joiner.on(',').appendTo(var2, var7);
            var2.append("]");
         }

         return var2.toString();
      }
   }

   public Format.Builder buildUpon() {
      return new Format.Builder(this);
   }

   @Deprecated
   public Format copyWithBitrate(int var1) {
      return this.buildUpon().setAverageBitrate(var1).setPeakBitrate(var1).build();
   }

   public Format copyWithCryptoType(int var1) {
      return this.buildUpon().setCryptoType(var1).build();
   }

   @Deprecated
   public Format copyWithDrmInitData(DrmInitData var1) {
      return this.buildUpon().setDrmInitData(var1).build();
   }

   @Deprecated
   public Format copyWithFrameRate(float var1) {
      return this.buildUpon().setFrameRate(var1).build();
   }

   @Deprecated
   public Format copyWithGaplessInfo(int var1, int var2) {
      return this.buildUpon().setEncoderDelay(var1).setEncoderPadding(var2).build();
   }

   @Deprecated
   public Format copyWithLabel(String var1) {
      return this.buildUpon().setLabel(var1).build();
   }

   @Deprecated
   public Format copyWithManifestFormatInfo(Format var1) {
      return this.withManifestFormatInfo(var1);
   }

   @Deprecated
   public Format copyWithMaxInputSize(int var1) {
      return this.buildUpon().setMaxInputSize(var1).build();
   }

   @Deprecated
   public Format copyWithMetadata(Metadata var1) {
      return this.buildUpon().setMetadata(var1).build();
   }

   @Deprecated
   public Format copyWithSubsampleOffsetUs(long var1) {
      return this.buildUpon().setSubsampleOffsetUs(var1).build();
   }

   @Deprecated
   public Format copyWithVideoSize(int var1, int var2) {
      return this.buildUpon().setWidth(var1).setHeight(var2).build();
   }

   @Override
   public boolean equals(Object var1) {
      boolean var4 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         int var2 = this.hashCode;
         if (var2 != 0) {
            int var3 = var1.hashCode;
            if (var3 != 0 && var2 != var3) {
               return false;
            }
         }

         if (this.selectionFlags != var1.selectionFlags
            || this.roleFlags != var1.roleFlags
            || this.averageBitrate != var1.averageBitrate
            || this.peakBitrate != var1.peakBitrate
            || this.maxInputSize != var1.maxInputSize
            || this.subsampleOffsetUs != var1.subsampleOffsetUs
            || this.width != var1.width
            || this.height != var1.height
            || this.rotationDegrees != var1.rotationDegrees
            || this.stereoMode != var1.stereoMode
            || this.channelCount != var1.channelCount
            || this.sampleRate != var1.sampleRate
            || this.pcmEncoding != var1.pcmEncoding
            || this.encoderDelay != var1.encoderDelay
            || this.encoderPadding != var1.encoderPadding
            || this.accessibilityChannel != var1.accessibilityChannel
            || this.cryptoType != var1.cryptoType
            || Float.compare(this.frameRate, var1.frameRate) != 0
            || Float.compare(this.pixelWidthHeightRatio, var1.pixelWidthHeightRatio) != 0
            || !Util.areEqual(this.id, var1.id)
            || !Util.areEqual(this.label, var1.label)
            || !Util.areEqual(this.codecs, var1.codecs)
            || !Util.areEqual(this.containerMimeType, var1.containerMimeType)
            || !Util.areEqual(this.sampleMimeType, var1.sampleMimeType)
            || !Util.areEqual(this.language, var1.language)
            || !Arrays.equals(this.projectionData, var1.projectionData)
            || !Util.areEqual(this.metadata, var1.metadata)
            || !Util.areEqual(this.colorInfo, var1.colorInfo)
            || !Util.areEqual(this.drmInitData, var1.drmInitData)
            || !this.initializationDataEquals(var1)) {
            var4 = false;
         }

         return var4;
      } else {
         return false;
      }
   }

   public int getPixelCount() {
      int var3 = this.width;
      byte var2 = -1;
      int var1 = var2;
      if (var3 != -1) {
         var1 = this.height;
         if (var1 == -1) {
            var1 = var2;
         } else {
            var1 = var3 * var1;
         }
      }

      return var1;
   }

   @Override
   public int hashCode() {
      if (this.hashCode == 0) {
         String var12 = this.id;
         int var7 = 0;
         int var1;
         if (var12 == null) {
            var1 = 0;
         } else {
            var1 = var12.hashCode();
         }

         var12 = this.label;
         int var2;
         if (var12 != null) {
            var2 = var12.hashCode();
         } else {
            var2 = 0;
         }

         var12 = this.language;
         int var3;
         if (var12 == null) {
            var3 = 0;
         } else {
            var3 = var12.hashCode();
         }

         int var9 = this.selectionFlags;
         int var11 = this.roleFlags;
         int var8 = this.averageBitrate;
         int var10 = this.peakBitrate;
         var12 = this.codecs;
         int var4;
         if (var12 == null) {
            var4 = 0;
         } else {
            var4 = var12.hashCode();
         }

         Metadata var16 = this.metadata;
         int var5;
         if (var16 == null) {
            var5 = 0;
         } else {
            var5 = var16.hashCode();
         }

         var12 = this.containerMimeType;
         int var6;
         if (var12 == null) {
            var6 = 0;
         } else {
            var6 = var12.hashCode();
         }

         var12 = this.sampleMimeType;
         if (var12 != null) {
            var7 = var12.hashCode();
         }

         this.hashCode = (
                  (
                           (
                                    (
                                             (
                                                      (
                                                               (
                                                                        (
                                                                                 (
                                                                                          (
                                                                                                   (
                                                                                                            (
                                                                                                                     (
                                                                                                                              (
                                                                                                                                       (
                                                                                                                                                (
                                                                                                                                                         (
                                                                                                                                                                  (
                                                                                                                                                                           (
                                                                                                                                                                                    (
                                                                                                                                                                                             (
                                                                                                                                                                                                      (
                                                                                                                                                                                                               (
                                                                                                                                                                                                                        (
                                                                                                                                                                                                                                 (
                                                                                                                                                                                                                                          527
                                                                                                                                                                                                                                             + var1
                                                                                                                                                                                                                                       )
                                                                                                                                                                                                                                       * 31
                                                                                                                                                                                                                                    + var2
                                                                                                                                                                                                                              )
                                                                                                                                                                                                                              * 31
                                                                                                                                                                                                                           + var3
                                                                                                                                                                                                                     )
                                                                                                                                                                                                                     * 31
                                                                                                                                                                                                                  + var9
                                                                                                                                                                                                            )
                                                                                                                                                                                                            * 31
                                                                                                                                                                                                         + var11
                                                                                                                                                                                                   )
                                                                                                                                                                                                   * 31
                                                                                                                                                                                                + var8
                                                                                                                                                                                          )
                                                                                                                                                                                          * 31
                                                                                                                                                                                       + var10
                                                                                                                                                                                 )
                                                                                                                                                                                 * 31
                                                                                                                                                                              + var4
                                                                                                                                                                        )
                                                                                                                                                                        * 31
                                                                                                                                                                     + var5
                                                                                                                                                               )
                                                                                                                                                               * 31
                                                                                                                                                            + var6
                                                                                                                                                      )
                                                                                                                                                      * 31
                                                                                                                                                   + var7
                                                                                                                                             )
                                                                                                                                             * 31
                                                                                                                                          + this.maxInputSize
                                                                                                                                    )
                                                                                                                                    * 31
                                                                                                                                 + (int)this.subsampleOffsetUs
                                                                                                                           )
                                                                                                                           * 31
                                                                                                                        + this.width
                                                                                                                  )
                                                                                                                  * 31
                                                                                                               + this.height
                                                                                                         )
                                                                                                         * 31
                                                                                                      + Float.floatToIntBits(this.frameRate)
                                                                                                )
                                                                                                * 31
                                                                                             + this.rotationDegrees
                                                                                       )
                                                                                       * 31
                                                                                    + Float.floatToIntBits(this.pixelWidthHeightRatio)
                                                                              )
                                                                              * 31
                                                                           + this.stereoMode
                                                                     )
                                                                     * 31
                                                                  + this.channelCount
                                                            )
                                                            * 31
                                                         + this.sampleRate
                                                   )
                                                   * 31
                                                + this.pcmEncoding
                                          )
                                          * 31
                                       + this.encoderDelay
                                 )
                                 * 31
                              + this.encoderPadding
                        )
                        * 31
                     + this.accessibilityChannel
               )
               * 31
            + this.cryptoType;
      }

      return this.hashCode;
   }

   public boolean initializationDataEquals(Format var1) {
      if (this.initializationData.size() != var1.initializationData.size()) {
         return false;
      } else {
         for (int var2 = 0; var2 < this.initializationData.size(); var2++) {
            if (!Arrays.equals(this.initializationData.get(var2), var1.initializationData.get(var2))) {
               return false;
            }
         }

         return true;
      }
   }

   @Override
   public Bundle toBundle() {
      Bundle var2 = new Bundle();
      int var1 = 0;
      var2.putString(keyForField(0), this.id);
      var2.putString(keyForField(1), this.label);
      var2.putString(keyForField(2), this.language);
      var2.putInt(keyForField(3), this.selectionFlags);
      var2.putInt(keyForField(4), this.roleFlags);
      var2.putInt(keyForField(5), this.averageBitrate);
      var2.putInt(keyForField(6), this.peakBitrate);
      var2.putString(keyForField(7), this.codecs);
      var2.putParcelable(keyForField(8), this.metadata);
      var2.putString(keyForField(9), this.containerMimeType);
      var2.putString(keyForField(10), this.sampleMimeType);
      var2.putInt(keyForField(11), this.maxInputSize);

      while (var1 < this.initializationData.size()) {
         var2.putByteArray(keyForInitializationData(var1), this.initializationData.get(var1));
         var1++;
      }

      var2.putParcelable(keyForField(13), this.drmInitData);
      var2.putLong(keyForField(14), this.subsampleOffsetUs);
      var2.putInt(keyForField(15), this.width);
      var2.putInt(keyForField(16), this.height);
      var2.putFloat(keyForField(17), this.frameRate);
      var2.putInt(keyForField(18), this.rotationDegrees);
      var2.putFloat(keyForField(19), this.pixelWidthHeightRatio);
      var2.putByteArray(keyForField(20), this.projectionData);
      var2.putInt(keyForField(21), this.stereoMode);
      var2.putBundle(keyForField(22), BundleableUtil.toNullableBundle(this.colorInfo));
      var2.putInt(keyForField(23), this.channelCount);
      var2.putInt(keyForField(24), this.sampleRate);
      var2.putInt(keyForField(25), this.pcmEncoding);
      var2.putInt(keyForField(26), this.encoderDelay);
      var2.putInt(keyForField(27), this.encoderPadding);
      var2.putInt(keyForField(28), this.accessibilityChannel);
      var2.putInt(keyForField(29), this.cryptoType);
      return var2;
   }

   @Override
   public String toString() {
      String var12 = this.id;
      String var13 = this.label;
      String var8 = this.containerMimeType;
      String var10 = this.sampleMimeType;
      String var9 = this.codecs;
      int var6 = this.bitrate;
      String var7 = this.language;
      int var3 = this.width;
      int var5 = this.height;
      float var1 = this.frameRate;
      int var4 = this.channelCount;
      int var2 = this.sampleRate;
      StringBuilder var11 = new StringBuilder(
         String.valueOf(var12).length()
            + 104
            + String.valueOf(var13).length()
            + String.valueOf(var8).length()
            + String.valueOf(var10).length()
            + String.valueOf(var9).length()
            + String.valueOf(var7).length()
      );
      var11.append("Format(");
      var11.append(var12);
      var11.append(", ");
      var11.append(var13);
      var11.append(", ");
      var11.append(var8);
      var11.append(", ");
      var11.append(var10);
      var11.append(", ");
      var11.append(var9);
      var11.append(", ");
      var11.append(var6);
      var11.append(", ");
      var11.append(var7);
      var11.append(", [");
      var11.append(var3);
      var11.append(", ");
      var11.append(var5);
      var11.append(", ");
      var11.append(var1);
      var11.append("], [");
      var11.append(var4);
      var11.append(", ");
      var11.append(var2);
      var11.append("])");
      return var11.toString();
   }

   public Format withManifestFormatInfo(Format var1) {
      if (this == var1) {
         return this;
      } else {
         int var7 = MimeTypes.getTrackType(this.sampleMimeType);
         String var15 = var1.id;
         String var10 = var1.label;
         if (var10 == null) {
            var10 = this.label;
         }

         String var11;
         label44: {
            String var13 = this.language;
            if (var7 != 3) {
               var11 = var13;
               if (var7 != 1) {
                  break label44;
               }
            }

            String var12 = var1.language;
            var11 = var13;
            if (var12 != null) {
               var11 = var12;
            }
         }

         int var5 = this.averageBitrate;
         int var4 = var5;
         if (var5 == -1) {
            var4 = var1.averageBitrate;
         }

         int var6 = this.peakBitrate;
         var5 = var6;
         if (var6 == -1) {
            var5 = var1.peakBitrate;
         }

         String var14 = this.codecs;
         String var20 = var14;
         if (var14 == null) {
            String var21 = Util.getCodecsOfType(var1.codecs, var7);
            var20 = var14;
            if (Util.splitCodecs(var21).length == 1) {
               var20 = var21;
            }
         }

         Metadata var22 = this.metadata;
         if (var22 == null) {
            var22 = var1.metadata;
         } else {
            var22 = var22.copyWithAppendedEntriesFrom(var1.metadata);
         }

         float var3 = this.frameRate;
         float var2 = var3;
         if (var3 == -1.0F) {
            var2 = var3;
            if (var7 == 2) {
               var2 = var1.frameRate;
            }
         }

         var7 = this.selectionFlags;
         int var8 = var1.selectionFlags;
         var6 = this.roleFlags;
         int var9 = var1.roleFlags;
         DrmInitData var16 = DrmInitData.createSessionCreationData(var1.drmInitData, this.drmInitData);
         return this.buildUpon()
            .setId(var15)
            .setLabel(var10)
            .setLanguage(var11)
            .setSelectionFlags(var7 | var8)
            .setRoleFlags(var6 | var9)
            .setAverageBitrate(var4)
            .setPeakBitrate(var5)
            .setCodecs(var20)
            .setMetadata(var22)
            .setDrmInitData(var16)
            .setFrameRate(var2)
            .build();
      }
   }

   public static final class Builder {
      private int accessibilityChannel;
      private int averageBitrate;
      private int channelCount;
      private String codecs;
      private ColorInfo colorInfo;
      private String containerMimeType;
      private int cryptoType;
      private DrmInitData drmInitData;
      private int encoderDelay;
      private int encoderPadding;
      private float frameRate;
      private int height;
      private String id;
      private List<byte[]> initializationData;
      private String label;
      private String language;
      private int maxInputSize;
      private Metadata metadata;
      private int pcmEncoding;
      private int peakBitrate;
      private float pixelWidthHeightRatio;
      private byte[] projectionData;
      private int roleFlags;
      private int rotationDegrees;
      private String sampleMimeType;
      private int sampleRate;
      private int selectionFlags;
      private int stereoMode;
      private long subsampleOffsetUs;
      private int width;

      public Builder() {
         this.averageBitrate = -1;
         this.peakBitrate = -1;
         this.maxInputSize = -1;
         this.subsampleOffsetUs = Long.MAX_VALUE;
         this.width = -1;
         this.height = -1;
         this.frameRate = -1.0F;
         this.pixelWidthHeightRatio = 1.0F;
         this.stereoMode = -1;
         this.channelCount = -1;
         this.sampleRate = -1;
         this.pcmEncoding = -1;
         this.accessibilityChannel = -1;
         this.cryptoType = 0;
      }

      private Builder(Format var1) {
         this.id = var1.id;
         this.label = var1.label;
         this.language = var1.language;
         this.selectionFlags = var1.selectionFlags;
         this.roleFlags = var1.roleFlags;
         this.averageBitrate = var1.averageBitrate;
         this.peakBitrate = var1.peakBitrate;
         this.codecs = var1.codecs;
         this.metadata = var1.metadata;
         this.containerMimeType = var1.containerMimeType;
         this.sampleMimeType = var1.sampleMimeType;
         this.maxInputSize = var1.maxInputSize;
         this.initializationData = var1.initializationData;
         this.drmInitData = var1.drmInitData;
         this.subsampleOffsetUs = var1.subsampleOffsetUs;
         this.width = var1.width;
         this.height = var1.height;
         this.frameRate = var1.frameRate;
         this.rotationDegrees = var1.rotationDegrees;
         this.pixelWidthHeightRatio = var1.pixelWidthHeightRatio;
         this.projectionData = var1.projectionData;
         this.stereoMode = var1.stereoMode;
         this.colorInfo = var1.colorInfo;
         this.channelCount = var1.channelCount;
         this.sampleRate = var1.sampleRate;
         this.pcmEncoding = var1.pcmEncoding;
         this.encoderDelay = var1.encoderDelay;
         this.encoderPadding = var1.encoderPadding;
         this.accessibilityChannel = var1.accessibilityChannel;
         this.cryptoType = var1.cryptoType;
      }

      public Format build() {
         return new Format(this);
      }

      public Format.Builder setAccessibilityChannel(int var1) {
         this.accessibilityChannel = var1;
         return this;
      }

      public Format.Builder setAverageBitrate(int var1) {
         this.averageBitrate = var1;
         return this;
      }

      public Format.Builder setChannelCount(int var1) {
         this.channelCount = var1;
         return this;
      }

      public Format.Builder setCodecs(String var1) {
         this.codecs = var1;
         return this;
      }

      public Format.Builder setColorInfo(ColorInfo var1) {
         this.colorInfo = var1;
         return this;
      }

      public Format.Builder setContainerMimeType(String var1) {
         this.containerMimeType = var1;
         return this;
      }

      public Format.Builder setCryptoType(int var1) {
         this.cryptoType = var1;
         return this;
      }

      public Format.Builder setDrmInitData(DrmInitData var1) {
         this.drmInitData = var1;
         return this;
      }

      public Format.Builder setEncoderDelay(int var1) {
         this.encoderDelay = var1;
         return this;
      }

      public Format.Builder setEncoderPadding(int var1) {
         this.encoderPadding = var1;
         return this;
      }

      public Format.Builder setFrameRate(float var1) {
         this.frameRate = var1;
         return this;
      }

      public Format.Builder setHeight(int var1) {
         this.height = var1;
         return this;
      }

      public Format.Builder setId(int var1) {
         this.id = Integer.toString(var1);
         return this;
      }

      public Format.Builder setId(String var1) {
         this.id = var1;
         return this;
      }

      public Format.Builder setInitializationData(List<byte[]> var1) {
         this.initializationData = var1;
         return this;
      }

      public Format.Builder setLabel(String var1) {
         this.label = var1;
         return this;
      }

      public Format.Builder setLanguage(String var1) {
         this.language = var1;
         return this;
      }

      public Format.Builder setMaxInputSize(int var1) {
         this.maxInputSize = var1;
         return this;
      }

      public Format.Builder setMetadata(Metadata var1) {
         this.metadata = var1;
         return this;
      }

      public Format.Builder setPcmEncoding(int var1) {
         this.pcmEncoding = var1;
         return this;
      }

      public Format.Builder setPeakBitrate(int var1) {
         this.peakBitrate = var1;
         return this;
      }

      public Format.Builder setPixelWidthHeightRatio(float var1) {
         this.pixelWidthHeightRatio = var1;
         return this;
      }

      public Format.Builder setProjectionData(byte[] var1) {
         this.projectionData = var1;
         return this;
      }

      public Format.Builder setRoleFlags(int var1) {
         this.roleFlags = var1;
         return this;
      }

      public Format.Builder setRotationDegrees(int var1) {
         this.rotationDegrees = var1;
         return this;
      }

      public Format.Builder setSampleMimeType(String var1) {
         this.sampleMimeType = var1;
         return this;
      }

      public Format.Builder setSampleRate(int var1) {
         this.sampleRate = var1;
         return this;
      }

      public Format.Builder setSelectionFlags(int var1) {
         this.selectionFlags = var1;
         return this;
      }

      public Format.Builder setStereoMode(int var1) {
         this.stereoMode = var1;
         return this;
      }

      public Format.Builder setSubsampleOffsetUs(long var1) {
         this.subsampleOffsetUs = var1;
         return this;
      }

      public Format.Builder setWidth(int var1) {
         this.width = var1;
         return this;
      }
   }
}
