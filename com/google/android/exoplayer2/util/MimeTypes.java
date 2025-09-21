package com.google.android.exoplayer2.util;

import android.text.TextUtils;
import com.google.common.base.Ascii;
import java.util.ArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public final class MimeTypes {
   public static final String APPLICATION_AIT = "application/vnd.dvb.ait";
   public static final String APPLICATION_CAMERA_MOTION = "application/x-camera-motion";
   public static final String APPLICATION_CEA608 = "application/cea-608";
   public static final String APPLICATION_CEA708 = "application/cea-708";
   public static final String APPLICATION_DVBSUBS = "application/dvbsubs";
   public static final String APPLICATION_EMSG = "application/x-emsg";
   public static final String APPLICATION_EXIF = "application/x-exif";
   public static final String APPLICATION_ICY = "application/x-icy";
   public static final String APPLICATION_ID3 = "application/id3";
   public static final String APPLICATION_M3U8 = "application/x-mpegURL";
   public static final String APPLICATION_MATROSKA = "application/x-matroska";
   public static final String APPLICATION_MP4 = "application/mp4";
   public static final String APPLICATION_MP4CEA608 = "application/x-mp4-cea-608";
   public static final String APPLICATION_MP4VTT = "application/x-mp4-vtt";
   public static final String APPLICATION_MPD = "application/dash+xml";
   public static final String APPLICATION_PGS = "application/pgs";
   public static final String APPLICATION_RAWCC = "application/x-rawcc";
   public static final String APPLICATION_RTSP = "application/x-rtsp";
   public static final String APPLICATION_SCTE35 = "application/x-scte35";
   public static final String APPLICATION_SS = "application/vnd.ms-sstr+xml";
   public static final String APPLICATION_SUBRIP = "application/x-subrip";
   public static final String APPLICATION_TTML = "application/ttml+xml";
   public static final String APPLICATION_TX3G = "application/x-quicktime-tx3g";
   public static final String APPLICATION_VOBSUB = "application/vobsub";
   public static final String APPLICATION_WEBM = "application/webm";
   public static final String AUDIO_AAC = "audio/mp4a-latm";
   public static final String AUDIO_AC3 = "audio/ac3";
   public static final String AUDIO_AC4 = "audio/ac4";
   public static final String AUDIO_ALAC = "audio/alac";
   public static final String AUDIO_ALAW = "audio/g711-alaw";
   public static final String AUDIO_AMR = "audio/amr";
   public static final String AUDIO_AMR_NB = "audio/3gpp";
   public static final String AUDIO_AMR_WB = "audio/amr-wb";
   public static final String AUDIO_DTS = "audio/vnd.dts";
   public static final String AUDIO_DTS_EXPRESS = "audio/vnd.dts.hd;profile=lbr";
   public static final String AUDIO_DTS_HD = "audio/vnd.dts.hd";
   public static final String AUDIO_DTS_X = "audio/vnd.dts.uhd;profile=p2";
   public static final String AUDIO_E_AC3 = "audio/eac3";
   public static final String AUDIO_E_AC3_JOC = "audio/eac3-joc";
   public static final String AUDIO_FLAC = "audio/flac";
   public static final String AUDIO_MATROSKA = "audio/x-matroska";
   public static final String AUDIO_MLAW = "audio/g711-mlaw";
   public static final String AUDIO_MP4 = "audio/mp4";
   public static final String AUDIO_MPEG = "audio/mpeg";
   public static final String AUDIO_MPEGH_MHA1 = "audio/mha1";
   public static final String AUDIO_MPEGH_MHM1 = "audio/mhm1";
   public static final String AUDIO_MPEG_L1 = "audio/mpeg-L1";
   public static final String AUDIO_MPEG_L2 = "audio/mpeg-L2";
   public static final String AUDIO_MSGSM = "audio/gsm";
   public static final String AUDIO_OGG = "audio/ogg";
   public static final String AUDIO_OPUS = "audio/opus";
   public static final String AUDIO_RAW = "audio/raw";
   public static final String AUDIO_TRUEHD = "audio/true-hd";
   public static final String AUDIO_UNKNOWN = "audio/x-unknown";
   public static final String AUDIO_VORBIS = "audio/vorbis";
   public static final String AUDIO_WAV = "audio/wav";
   public static final String AUDIO_WEBM = "audio/webm";
   public static final String BASE_TYPE_APPLICATION = "application";
   public static final String BASE_TYPE_AUDIO = "audio";
   public static final String BASE_TYPE_IMAGE = "image";
   public static final String BASE_TYPE_TEXT = "text";
   public static final String BASE_TYPE_VIDEO = "video";
   public static final String CODEC_E_AC3_JOC = "ec+3";
   public static final String IMAGE_JPEG = "image/jpeg";
   private static final Pattern MP4A_RFC_6381_CODEC_PATTERN = Pattern.compile("^mp4a\\.([a-zA-Z0-9]{2})(?:\\.([0-9]{1,2}))?$");
   public static final String TEXT_EXOPLAYER_CUES = "text/x-exoplayer-cues";
   public static final String TEXT_SSA = "text/x-ssa";
   public static final String TEXT_UNKNOWN = "text/x-unknown";
   public static final String TEXT_VTT = "text/vtt";
   public static final String VIDEO_AV1 = "video/av01";
   public static final String VIDEO_DIVX = "video/divx";
   public static final String VIDEO_DOLBY_VISION = "video/dolby-vision";
   public static final String VIDEO_FLV = "video/x-flv";
   public static final String VIDEO_H263 = "video/3gpp";
   public static final String VIDEO_H264 = "video/avc";
   public static final String VIDEO_H265 = "video/hevc";
   public static final String VIDEO_MATROSKA = "video/x-matroska";
   public static final String VIDEO_MP2T = "video/mp2t";
   public static final String VIDEO_MP4 = "video/mp4";
   public static final String VIDEO_MP4V = "video/mp4v-es";
   public static final String VIDEO_MPEG = "video/mpeg";
   public static final String VIDEO_MPEG2 = "video/mpeg2";
   public static final String VIDEO_OGG = "video/ogg";
   public static final String VIDEO_PS = "video/mp2p";
   public static final String VIDEO_UNKNOWN = "video/x-unknown";
   public static final String VIDEO_VC1 = "video/wvc1";
   public static final String VIDEO_VP8 = "video/x-vnd.on2.vp8";
   public static final String VIDEO_VP9 = "video/x-vnd.on2.vp9";
   public static final String VIDEO_WEBM = "video/webm";
   private static final ArrayList<MimeTypes.CustomMimeType> customMimeTypes = new ArrayList<>();

   private MimeTypes() {
   }

   public static boolean allSamplesAreSyncSamples(String var0, String var1) {
      boolean var4 = false;
      if (var0 == null) {
         return false;
      } else {
         var0.hashCode();
         switch (var0) {
            case "audio/eac3-joc":
            case "audio/mpeg-L1":
            case "audio/mpeg-L2":
            case "audio/ac3":
            case "audio/raw":
            case "audio/eac3":
            case "audio/flac":
            case "audio/mpeg":
            case "audio/g711-alaw":
            case "audio/g711-mlaw":
               return true;
            case "audio/mp4a-latm":
               if (var1 == null) {
                  return false;
               } else {
                  MimeTypes.Mp4aObjectType var5 = getObjectTypeFromMp4aRFC6381CodecString(var1);
                  if (var5 == null) {
                     return false;
                  }

                  int var6 = var5.getEncoding();
                  boolean var3 = var4;
                  if (var6 != 0) {
                     var3 = var4;
                     if (var6 != 16) {
                        var3 = true;
                     }
                  }

                  return var3;
               }
            default:
               return false;
         }
      }
   }

   public static boolean containsCodecsCorrespondingToMimeType(String var0, String var1) {
      boolean var2;
      if (getCodecsCorrespondingToMimeType(var0, var1) != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public static String getAudioMediaMimeType(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var4 = Util.splitCodecs(var0);
         int var2 = var4.length;

         for (int var1 = 0; var1 < var2; var1++) {
            String var3 = getMediaMimeType(var4[var1]);
            if (var3 != null && isAudio(var3)) {
               return var3;
            }
         }

         return null;
      }
   }

   public static String getCodecsCorrespondingToMimeType(String var0, String var1) {
      Object var5 = null;
      String var4 = (String)var5;
      if (var0 != null) {
         if (var1 == null) {
            var4 = (String)var5;
         } else {
            String[] var8 = Util.splitCodecs(var0);
            StringBuilder var7 = new StringBuilder();

            for (String var6 : var8) {
               if (var1.equals(getMediaMimeType(var6))) {
                  if (var7.length() > 0) {
                     var7.append(",");
                  }

                  var7.append(var6);
               }
            }

            var4 = (String)var5;
            if (var7.length() > 0) {
               var4 = var7.toString();
            }
         }
      }

      return var4;
   }

   private static String getCustomMimeTypeForCodec(String var0) {
      int var2 = customMimeTypes.size();

      for (int var1 = 0; var1 < var2; var1++) {
         MimeTypes.CustomMimeType var3 = customMimeTypes.get(var1);
         if (var0.startsWith(var3.codecPrefix)) {
            return var3.mimeType;
         }
      }

      return null;
   }

   public static int getEncoding(String var0, String var1) {
      var0.hashCode();
      int var3 = var0.hashCode();
      byte var2 = -1;
      switch (var3) {
         case -2123537834:
            if (var0.equals("audio/eac3-joc")) {
               var2 = 0;
            }
            break;
         case -1095064472:
            if (var0.equals("audio/vnd.dts")) {
               var2 = 1;
            }
            break;
         case -53558318:
            if (var0.equals("audio/mp4a-latm")) {
               var2 = 2;
            }
            break;
         case 187078296:
            if (var0.equals("audio/ac3")) {
               var2 = 3;
            }
            break;
         case 187078297:
            if (var0.equals("audio/ac4")) {
               var2 = 4;
            }
            break;
         case 1504578661:
            if (var0.equals("audio/eac3")) {
               var2 = 5;
            }
            break;
         case 1504831518:
            if (var0.equals("audio/mpeg")) {
               var2 = 6;
            }
            break;
         case 1505942594:
            if (var0.equals("audio/vnd.dts.hd")) {
               var2 = 7;
            }
            break;
         case 1556697186:
            if (var0.equals("audio/true-hd")) {
               var2 = 8;
            }
      }

      switch (var2) {
         case 0:
            return 18;
         case 1:
            return 7;
         case 2:
            if (var1 == null) {
               return 0;
            } else {
               MimeTypes.Mp4aObjectType var4 = getObjectTypeFromMp4aRFC6381CodecString(var1);
               if (var4 == null) {
                  return 0;
               }

               return var4.getEncoding();
            }
         case 3:
            return 5;
         case 4:
            return 17;
         case 5:
            return 6;
         case 6:
            return 9;
         case 7:
            return 8;
         case 8:
            return 14;
         default:
            return 0;
      }
   }

   public static String getMediaMimeType(String var0) {
      String var1 = null;
      if (var0 == null) {
         return null;
      } else {
         String var2 = Ascii.toLowerCase(var0.trim());
         if (var2.startsWith("avc1") || var2.startsWith("avc3")) {
            return "video/avc";
         } else if (var2.startsWith("hev1") || var2.startsWith("hvc1")) {
            return "video/hevc";
         } else if (var2.startsWith("dvav") || var2.startsWith("dva1") || var2.startsWith("dvhe") || var2.startsWith("dvh1")) {
            return "video/dolby-vision";
         } else if (var2.startsWith("av01")) {
            return "video/av01";
         } else if (var2.startsWith("vp9") || var2.startsWith("vp09")) {
            return "video/x-vnd.on2.vp9";
         } else if (var2.startsWith("vp8") || var2.startsWith("vp08")) {
            return "video/x-vnd.on2.vp8";
         } else if (var2.startsWith("mp4a")) {
            var0 = var1;
            if (var2.startsWith("mp4a.")) {
               MimeTypes.Mp4aObjectType var5 = getObjectTypeFromMp4aRFC6381CodecString(var2);
               var0 = var1;
               if (var5 != null) {
                  var0 = getMimeTypeFromMp4ObjectType(var5.objectTypeIndication);
               }
            }

            var1 = var0;
            if (var0 == null) {
               var1 = "audio/mp4a-latm";
            }

            return var1;
         } else if (var2.startsWith("mha1")) {
            return "audio/mha1";
         } else if (var2.startsWith("mhm1")) {
            return "audio/mhm1";
         } else if (var2.startsWith("ac-3") || var2.startsWith("dac3")) {
            return "audio/ac3";
         } else if (var2.startsWith("ec-3") || var2.startsWith("dec3")) {
            return "audio/eac3";
         } else if (var2.startsWith("ec+3")) {
            return "audio/eac3-joc";
         } else if (var2.startsWith("ac-4") || var2.startsWith("dac4")) {
            return "audio/ac4";
         } else if (var2.startsWith("dtsc")) {
            return "audio/vnd.dts";
         } else if (var2.startsWith("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
         } else if (var2.startsWith("dtsh") || var2.startsWith("dtsl")) {
            return "audio/vnd.dts.hd";
         } else if (var2.startsWith("dtsx")) {
            return "audio/vnd.dts.uhd;profile=p2";
         } else if (var2.startsWith("opus")) {
            return "audio/opus";
         } else if (var2.startsWith("vorbis")) {
            return "audio/vorbis";
         } else if (var2.startsWith("flac")) {
            return "audio/flac";
         } else if (var2.startsWith("stpp")) {
            return "application/ttml+xml";
         } else if (var2.startsWith("wvtt")) {
            return "text/vtt";
         } else if (var2.contains("cea708")) {
            return "application/cea-708";
         } else {
            return !var2.contains("eia608") && !var2.contains("cea608") ? getCustomMimeTypeForCodec(var2) : "application/cea-608";
         }
      }
   }

   public static String getMimeTypeFromMp4ObjectType(int var0) {
      if (var0 != 32) {
         if (var0 != 33) {
            if (var0 != 35) {
               if (var0 == 64) {
                  return "audio/mp4a-latm";
               } else if (var0 == 163) {
                  return "video/wvc1";
               } else if (var0 == 177) {
                  return "video/x-vnd.on2.vp9";
               } else if (var0 == 165) {
                  return "audio/ac3";
               } else if (var0 == 166) {
                  return "audio/eac3";
               } else {
                  switch (var0) {
                     case 96:
                     case 97:
                     case 98:
                     case 99:
                     case 100:
                     case 101:
                        return "video/mpeg2";
                     case 102:
                     case 103:
                     case 104:
                        return "audio/mp4a-latm";
                     case 105:
                     case 107:
                        return "audio/mpeg";
                     case 106:
                        return "video/mpeg";
                     default:
                        switch (var0) {
                           case 169:
                           case 172:
                              return "audio/vnd.dts";
                           case 170:
                           case 171:
                              return "audio/vnd.dts.hd";
                           case 173:
                              return "audio/opus";
                           case 174:
                              return "audio/ac4";
                           default:
                              return null;
                        }
                  }
               }
            } else {
               return "video/hevc";
            }
         } else {
            return "video/avc";
         }
      } else {
         return "video/mp4v-es";
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   static MimeTypes.Mp4aObjectType getObjectTypeFromMp4aRFC6381CodecString(String var0) {
      Matcher var3 = MP4A_RFC_6381_CODEC_PATTERN.matcher(var0);
      if (!var3.matches()) {
         return null;
      } else {
         var0 = Assertions.checkNotNull(var3.group(1));
         String var7 = var3.group(2);
         int var1 = 0;

         int var2;
         try {
            var2 = Integer.parseInt(var0, 16);
         } catch (NumberFormatException var5) {
            boolean var10001 = false;
            return null;
         }

         if (var7 == null) {
            return new MimeTypes.Mp4aObjectType(var2, var1);
         } else {
            try {
               var1 = Integer.parseInt(var7);
               return new MimeTypes.Mp4aObjectType(var2, var1);
            } catch (NumberFormatException var4) {
               boolean var8 = false;
               return null;
            }
         }
      }
   }

   public static String getTextMediaMimeType(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var4 = Util.splitCodecs(var0);
         int var2 = var4.length;

         for (int var1 = 0; var1 < var2; var1++) {
            String var3 = getMediaMimeType(var4[var1]);
            if (var3 != null && isText(var3)) {
               return var3;
            }
         }

         return null;
      }
   }

   private static String getTopLevelType(String var0) {
      if (var0 == null) {
         return null;
      } else {
         int var1 = var0.indexOf(47);
         return var1 == -1 ? null : var0.substring(0, var1);
      }
   }

   public static int getTrackType(String var0) {
      if (TextUtils.isEmpty(var0)) {
         return -1;
      } else if (isAudio(var0)) {
         return 1;
      } else if (isVideo(var0)) {
         return 2;
      } else if (isText(var0)) {
         return 3;
      } else if (isImage(var0)) {
         return 4;
      } else if ("application/id3".equals(var0) || "application/x-emsg".equals(var0) || "application/x-scte35".equals(var0)) {
         return 5;
      } else {
         return "application/x-camera-motion".equals(var0) ? 6 : getTrackTypeForCustomMimeType(var0);
      }
   }

   private static int getTrackTypeForCustomMimeType(String var0) {
      int var2 = customMimeTypes.size();

      for (int var1 = 0; var1 < var2; var1++) {
         MimeTypes.CustomMimeType var3 = customMimeTypes.get(var1);
         if (var0.equals(var3.mimeType)) {
            return var3.trackType;
         }
      }

      return -1;
   }

   public static int getTrackTypeOfCodec(String var0) {
      return getTrackType(getMediaMimeType(var0));
   }

   public static String getVideoMediaMimeType(String var0) {
      if (var0 == null) {
         return null;
      } else {
         String[] var4 = Util.splitCodecs(var0);
         int var2 = var4.length;

         for (int var1 = 0; var1 < var2; var1++) {
            String var3 = getMediaMimeType(var4[var1]);
            if (var3 != null && isVideo(var3)) {
               return var3;
            }
         }

         return null;
      }
   }

   public static boolean isAudio(String var0) {
      return "audio".equals(getTopLevelType(var0));
   }

   public static boolean isImage(String var0) {
      return "image".equals(getTopLevelType(var0));
   }

   public static boolean isMatroska(String var0) {
      boolean var1 = false;
      if (var0 == null) {
         return false;
      } else {
         if (var0.startsWith("video/webm")
            || var0.startsWith("audio/webm")
            || var0.startsWith("application/webm")
            || var0.startsWith("video/x-matroska")
            || var0.startsWith("audio/x-matroska")
            || var0.startsWith("application/x-matroska")) {
            var1 = true;
         }

         return var1;
      }
   }

   public static boolean isText(String var0) {
      boolean var1;
      if (!"text".equals(getTopLevelType(var0))
         && !"application/cea-608".equals(var0)
         && !"application/cea-708".equals(var0)
         && !"application/x-mp4-cea-608".equals(var0)
         && !"application/x-subrip".equals(var0)
         && !"application/ttml+xml".equals(var0)
         && !"application/x-quicktime-tx3g".equals(var0)
         && !"application/x-mp4-vtt".equals(var0)
         && !"application/x-rawcc".equals(var0)
         && !"application/vobsub".equals(var0)
         && !"application/pgs".equals(var0)
         && !"application/dvbsubs".equals(var0)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static boolean isVideo(String var0) {
      return "video".equals(getTopLevelType(var0));
   }

   public static String normalizeMimeType(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1007807498:
            if (var0.equals("audio/x-flac")) {
               var1 = 0;
            }
            break;
         case -586683234:
            if (var0.equals("audio/x-wav")) {
               var1 = 1;
            }
            break;
         case 187090231:
            if (var0.equals("audio/mp3")) {
               var1 = 2;
            }
      }

      switch (var1) {
         case 0:
            return "audio/flac";
         case 1:
            return "audio/wav";
         case 2:
            return "audio/mpeg";
         default:
            return var0;
      }
   }

   public static void registerCustomMimeType(String var0, String var1, int var2) {
      MimeTypes.CustomMimeType var5 = new MimeTypes.CustomMimeType(var0, var1, var2);
      int var3 = customMimeTypes.size();

      for (int var6 = 0; var6 < var3; var6++) {
         ArrayList var4 = customMimeTypes;
         if (var0.equals(((MimeTypes.CustomMimeType)var4.get(var6)).mimeType)) {
            var4.remove(var6);
            break;
         }
      }

      customMimeTypes.add(var5);
   }

   private static final class CustomMimeType {
      public final String codecPrefix;
      public final String mimeType;
      public final int trackType;

      public CustomMimeType(String var1, String var2, int var3) {
         this.mimeType = var1;
         this.codecPrefix = var2;
         this.trackType = var3;
      }
   }

   static final class Mp4aObjectType {
      public final int audioObjectTypeIndication;
      public final int objectTypeIndication;

      public Mp4aObjectType(int var1, int var2) {
         this.objectTypeIndication = var1;
         this.audioObjectTypeIndication = var2;
      }

      public int getEncoding() {
         int var1 = this.audioObjectTypeIndication;
         if (var1 != 2) {
            if (var1 != 5) {
               if (var1 != 29) {
                  if (var1 != 42) {
                     if (var1 != 22) {
                        return var1 != 23 ? 0 : 15;
                     } else {
                        return 1073741824;
                     }
                  } else {
                     return 16;
                  }
               } else {
                  return 12;
               }
            } else {
               return 11;
            }
         } else {
            return 10;
         }
      }
   }
}
