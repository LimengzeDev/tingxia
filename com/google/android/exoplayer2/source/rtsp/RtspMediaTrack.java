package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import android.util.Base64;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.NalUnitUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.NalUnitUtil.SpsData;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;

final class RtspMediaTrack {
   private static final String AAC_CODECS_PREFIX = "mp4a.40.";
   private static final String GENERIC_CONTROL_ATTR = "*";
   private static final String H264_CODECS_PREFIX = "avc1.";
   private static final String PARAMETER_PROFILE_LEVEL_ID = "profile-level-id";
   private static final String PARAMETER_SPROP_PARAMS = "sprop-parameter-sets";
   public final RtpPayloadFormat payloadFormat;
   public final Uri uri;

   public RtspMediaTrack(MediaDescription var1, Uri var2) {
      Assertions.checkArgument(var1.attributes.containsKey("control"));
      this.payloadFormat = generatePayloadFormat(var1);
      this.uri = extractTrackUri(var2, (String)Util.castNonNull((String)var1.attributes.get("control")));
   }

   private static Uri extractTrackUri(Uri var0, String var1) {
      Uri var2 = Uri.parse(var1);
      if (var2.isAbsolute()) {
         return var2;
      } else {
         return var1.equals("*") ? var0 : var0.buildUpon().appendEncodedPath(var1).build();
      }
   }

   static RtpPayloadFormat generatePayloadFormat(MediaDescription var0) {
      Format.Builder var7 = new Format.Builder();
      if (var0.bitrate > 0) {
         var7.setAverageBitrate(var0.bitrate);
      }

      int var3 = var0.rtpMapAttribute.payloadType;
      String var8 = RtpPayloadFormat.getMimeTypeFromRtpMediaType(var0.rtpMapAttribute.mediaEncoding);
      var7.setSampleMimeType(var8);
      int var4 = var0.rtpMapAttribute.clockRate;
      int var2;
      if ("audio".equals(var0.mediaType)) {
         var2 = inferChannelCount(var0.rtpMapAttribute.encodingParameters, var8);
         var7.setSampleRate(var4).setChannelCount(var2);
      } else {
         var2 = -1;
      }

      boolean var6;
      int var10;
      label46: {
         var9 = var0.getFmtpParametersAsMap();
         var10 = var8.hashCode();
         var6 = false;
         if (var10 != -53558318) {
            if (var10 != 187078296) {
               if (var10 == 1331836730 && var8.equals("video/avc")) {
                  var10 = 1;
                  break label46;
               }
            } else if (var8.equals("audio/ac3")) {
               var10 = 2;
               break label46;
            }
         } else if (var8.equals("audio/mp4a-latm")) {
            var10 = 0;
            break label46;
         }

         var10 = -1;
      }

      if (var10 != 0) {
         if (var10 == 1) {
            Assertions.checkArgument(var9.isEmpty() ^ true);
            processH264FmtpAttribute(var7, var9);
         }
      } else {
         boolean var5;
         if (var2 != -1) {
            var5 = true;
         } else {
            var5 = false;
         }

         Assertions.checkArgument(var5);
         Assertions.checkArgument(var9.isEmpty() ^ true);
         processAacFmtpAttribute(var7, var9, var2, var4);
      }

      boolean var11 = var6;
      if (var4 > 0) {
         var11 = true;
      }

      Assertions.checkArgument(var11);
      return new RtpPayloadFormat(var7.build(), var3, var4, var9);
   }

   private static byte[] getH264InitializationDataFromParameterSet(String var0) {
      byte[] var1 = Base64.decode(var0, 0);
      byte[] var2 = new byte[var1.length + NalUnitUtil.NAL_START_CODE.length];
      System.arraycopy(NalUnitUtil.NAL_START_CODE, 0, var2, 0, NalUnitUtil.NAL_START_CODE.length);
      System.arraycopy(var1, 0, var2, NalUnitUtil.NAL_START_CODE.length, var1.length);
      return var2;
   }

   private static int inferChannelCount(int var0, String var1) {
      if (var0 != -1) {
         return var0;
      } else {
         return var1.equals("audio/ac3") ? 6 : 1;
      }
   }

   private static void processAacFmtpAttribute(Format.Builder var0, ImmutableMap<String, String> var1, int var2, int var3) {
      Assertions.checkArgument(var1.containsKey("profile-level-id"));
      String var4 = String.valueOf((String)Assertions.checkNotNull((String)var1.get("profile-level-id")));
      String var5;
      if (var4.length() != 0) {
         var5 = "mp4a.40.".concat(var4);
      } else {
         var5 = new String("mp4a.40.");
      }

      var0.setCodecs(var5);
      var0.setInitializationData(ImmutableList.of(AacUtil.buildAacLcAudioSpecificConfig(var3, var2)));
   }

   private static void processH264FmtpAttribute(Format.Builder var0, ImmutableMap<String, String> var1) {
      Assertions.checkArgument(var1.containsKey("sprop-parameter-sets"));
      String[] var3 = Util.split((String)Assertions.checkNotNull((String)var1.get("sprop-parameter-sets")), ",");
      boolean var2;
      if (var3.length == 2) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      ImmutableList var7 = ImmutableList.of(getH264InitializationDataFromParameterSet(var3[0]), getH264InitializationDataFromParameterSet(var3[1]));
      var0.setInitializationData(var7);
      byte[] var8 = (byte[])var7.get(0);
      SpsData var9 = NalUnitUtil.parseSpsNalUnit(var8, NalUnitUtil.NAL_START_CODE.length, var8.length);
      var0.setPixelWidthHeightRatio(var9.pixelWidthHeightRatio);
      var0.setHeight(var9.height);
      var0.setWidth(var9.width);
      String var4 = (String)var1.get("profile-level-id");
      if (var4 != null) {
         String var5 = String.valueOf(var4);
         String var6;
         if (var5.length() != 0) {
            var6 = "avc1.".concat(var5);
         } else {
            var6 = new String("avc1.");
         }

         var0.setCodecs(var6);
      } else {
         var0.setCodecs(CodecSpecificDataUtil.buildAvcCodecString(var9.profileIdc, var9.constraintsFlagsAndReservedZero2Bits, var9.levelIdc));
      }
   }

   @Override
   public boolean equals(Object var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         var1 = var1;
         if (!this.payloadFormat.equals(var1.payloadFormat) || !this.uri.equals(var1.uri)) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return (217 + this.payloadFormat.hashCode()) * 31 + this.uri.hashCode();
   }
}
