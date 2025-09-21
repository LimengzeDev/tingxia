package com.google.android.exoplayer2.mediacodec;

import android.media.MediaCodecList;
import android.media.MediaCodecInfo.CodecCapabilities;
import android.media.MediaCodecInfo.CodecProfileLevel;
import android.text.TextUtils;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.ColorInfo;
import com.google.common.base.Ascii;
import com.google.common.collect.ImmutableList;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;

public final class MediaCodecUtil {
   private static final String CODEC_ID_AV01 = "av01";
   private static final String CODEC_ID_AVC1 = "avc1";
   private static final String CODEC_ID_AVC2 = "avc2";
   private static final String CODEC_ID_HEV1 = "hev1";
   private static final String CODEC_ID_HVC1 = "hvc1";
   private static final String CODEC_ID_MP4A = "mp4a";
   private static final String CODEC_ID_VP09 = "vp09";
   private static final Pattern PROFILE_PATTERN = Pattern.compile("^\\D?(\\d+)$");
   private static final String TAG = "MediaCodecUtil";
   private static final HashMap<MediaCodecUtil.CodecKey, List<MediaCodecInfo>> decoderInfosCache = new HashMap<>();
   private static int maxH264DecodableFrameSize = -1;

   private MediaCodecUtil() {
   }

   private static void applyWorkarounds(String var0, List<MediaCodecInfo> var1) {
      if ("audio/raw".equals(var0)) {
         if (Util.SDK_INT < 26 && Util.DEVICE.equals("R9") && var1.size() == 1 && ((MediaCodecInfo)var1.get(0)).name.equals("OMX.MTK.AUDIO.DECODER.RAW")) {
            var1.add(MediaCodecInfo.newInstance("OMX.google.raw.decoder", "audio/raw", "audio/raw", null, false, true, false, false, false));
         }

         sortByScore(var1, MediaCodecUtil$$ExternalSyntheticLambda1.INSTANCE);
      }

      if (Util.SDK_INT < 21 && var1.size() > 1) {
         var0 = ((MediaCodecInfo)var1.get(0)).name;
         if ("OMX.SEC.mp3.dec".equals(var0) || "OMX.SEC.MP3.Decoder".equals(var0) || "OMX.brcm.audio.mp3.decoder".equals(var0)) {
            sortByScore(var1, MediaCodecUtil$$ExternalSyntheticLambda2.INSTANCE);
         }
      }

      if (Util.SDK_INT < 32 && var1.size() > 1 && "OMX.qti.audio.decoder.flac".equals(((MediaCodecInfo)var1.get(0)).name)) {
         var1.add((MediaCodecInfo)var1.remove(0));
      }
   }

   private static int av1LevelNumberToConst(int var0) {
      switch (var0) {
         case 0:
            return 1;
         case 1:
            return 2;
         case 2:
            return 4;
         case 3:
            return 8;
         case 4:
            return 16;
         case 5:
            return 32;
         case 6:
            return 64;
         case 7:
            return 128;
         case 8:
            return 256;
         case 9:
            return 512;
         case 10:
            return 1024;
         case 11:
            return 2048;
         case 12:
            return 4096;
         case 13:
            return 8192;
         case 14:
            return 16384;
         case 15:
            return 32768;
         case 16:
            return 65536;
         case 17:
            return 131072;
         case 18:
            return 262144;
         case 19:
            return 524288;
         case 20:
            return 1048576;
         case 21:
            return 2097152;
         case 22:
            return 4194304;
         case 23:
            return 8388608;
         default:
            return -1;
      }
   }

   private static int avcLevelNumberToConst(int var0) {
      switch (var0) {
         case 10:
            return 1;
         case 11:
            return 4;
         case 12:
            return 8;
         case 13:
            return 16;
         default:
            switch (var0) {
               case 20:
                  return 32;
               case 21:
                  return 64;
               case 22:
                  return 128;
               default:
                  switch (var0) {
                     case 30:
                        return 256;
                     case 31:
                        return 512;
                     case 32:
                        return 1024;
                     default:
                        switch (var0) {
                           case 40:
                              return 2048;
                           case 41:
                              return 4096;
                           case 42:
                              return 8192;
                           default:
                              switch (var0) {
                                 case 50:
                                    return 16384;
                                 case 51:
                                    return 32768;
                                 case 52:
                                    return 65536;
                                 default:
                                    return -1;
                              }
                        }
                  }
            }
      }
   }

   private static int avcLevelToMaxFrameSize(int var0) {
      if (var0 != 1 && var0 != 2) {
         switch (var0) {
            case 8:
            case 16:
            case 32:
               return 101376;
            case 64:
               return 202752;
            case 128:
            case 256:
               return 414720;
            case 512:
               return 921600;
            case 1024:
               return 1310720;
            case 2048:
            case 4096:
               return 2097152;
            case 8192:
               return 2228224;
            case 16384:
               return 5652480;
            case 32768:
            case 65536:
               return 9437184;
            case 131072:
            case 262144:
            case 524288:
               return 35651584;
            default:
               return -1;
         }
      } else {
         return 25344;
      }
   }

   private static int avcProfileNumberToConst(int var0) {
      if (var0 != 66) {
         if (var0 != 77) {
            if (var0 != 88) {
               if (var0 != 100) {
                  if (var0 != 110) {
                     if (var0 != 122) {
                        return var0 != 244 ? -1 : 64;
                     } else {
                        return 32;
                     }
                  } else {
                     return 16;
                  }
               } else {
                  return 8;
               }
            } else {
               return 4;
            }
         } else {
            return 2;
         }
      } else {
         return 1;
      }
   }

   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static void clearDecoderInfoCache() {
      Class<MediaCodecUtil> var1 = MediaCodecUtil.class;
      synchronized (var1){} // $VF: monitorenter 

      try {
         decoderInfosCache.clear();
      } finally {
         // $VF: monitorexit
      }
   }

   private static Integer dolbyVisionStringToLevel(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0.hashCode();
         switch (var0) {
            case "01":
               return 1;
            case "02":
               return 2;
            case "03":
               return 4;
            case "04":
               return 8;
            case "05":
               return 16;
            case "06":
               return 32;
            case "07":
               return 64;
            case "08":
               return 128;
            case "09":
               return 256;
            case "10":
               return 512;
            case "11":
               return 1024;
            case "12":
               return 2048;
            case "13":
               return 4096;
            default:
               return null;
         }
      }
   }

   private static Integer dolbyVisionStringToProfile(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0.hashCode();
         switch (var0) {
            case "00":
               return 1;
            case "01":
               return 2;
            case "02":
               return 4;
            case "03":
               return 8;
            case "04":
               return 16;
            case "05":
               return 32;
            case "06":
               return 64;
            case "07":
               return 128;
            case "08":
               return 256;
            case "09":
               return 512;
            default:
               return null;
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static Pair<Integer, Integer> getAacCodecProfileAndLevel(String var0, String[] var1) {
      if (var1.length != 3) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Ignoring malformed MP4A codec string: ".concat(var0);
         } else {
            var0 = new String("Ignoring malformed MP4A codec string: ");
         }

         Log.w("MediaCodecUtil", var0);
         return null;
      } else {
         label45: {
            int var2;
            try {
               if (!"audio/mp4a-latm".equals(MimeTypes.getMimeTypeFromMp4ObjectType(Integer.parseInt(var1[1], 16)))) {
                  return null;
               }

               var2 = mp4aAudioObjectTypeToProfile(Integer.parseInt(var1[2]));
            } catch (NumberFormatException var4) {
               boolean var10001 = false;
               break label45;
            }

            if (var2 == -1) {
               return null;
            }

            try {
               return new Pair(var2, 0);
            } catch (NumberFormatException var3) {
               boolean var9 = false;
            }
         }

         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Ignoring malformed MP4A codec string: ".concat(var0);
         } else {
            var0 = new String("Ignoring malformed MP4A codec string: ");
         }

         Log.w("MediaCodecUtil", var0);
         return null;
      }
   }

   public static String getAlternativeCodecMimeType(Format var0) {
      if ("audio/eac3-joc".equals(var0.sampleMimeType)) {
         return "audio/eac3";
      } else {
         if ("video/dolby-vision".equals(var0.sampleMimeType)) {
            Pair var2 = getCodecProfileAndLevel(var0);
            if (var2 != null) {
               int var1 = (Integer)var2.first;
               if (var1 == 16 || var1 == 256) {
                  return "video/hevc";
               }

               if (var1 == 512) {
                  return "video/avc";
               }
            }
         }

         return null;
      }
   }

   private static Pair<Integer, Integer> getAv1ProfileAndLevel(String var0, String[] var1, ColorInfo var2) {
      if (var1.length < 4) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Ignoring malformed AV1 codec string: ".concat(var0);
         } else {
            var0 = new String("Ignoring malformed AV1 codec string: ");
         }

         Log.w("MediaCodecUtil", var0);
         return null;
      } else {
         short var3 = 1;

         int var4;
         int var5;
         int var6;
         try {
            var6 = Integer.parseInt(var1[1]);
            var4 = Integer.parseInt(var1[2].substring(0, 2));
            var5 = Integer.parseInt(var1[3]);
         } catch (NumberFormatException var7) {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Ignoring malformed AV1 codec string: ".concat(var0);
            } else {
               var0 = new String("Ignoring malformed AV1 codec string: ");
            }

            Log.w("MediaCodecUtil", var0);
            return null;
         }

         if (var6 != 0) {
            StringBuilder var12 = new StringBuilder(32);
            var12.append("Unknown AV1 profile: ");
            var12.append(var6);
            Log.w("MediaCodecUtil", var12.toString());
            return null;
         } else if (var5 != 8 && var5 != 10) {
            StringBuilder var11 = new StringBuilder(34);
            var11.append("Unknown AV1 bit depth: ");
            var11.append(var5);
            Log.w("MediaCodecUtil", var11.toString());
            return null;
         } else {
            if (var5 != 8) {
               if (var2 == null || var2.hdrStaticInfo == null && var2.colorTransfer != 7 && var2.colorTransfer != 6) {
                  var3 = 2;
               } else {
                  var3 = 4096;
               }
            }

            var5 = av1LevelNumberToConst(var4);
            if (var5 == -1) {
               StringBuilder var10 = new StringBuilder(30);
               var10.append("Unknown AV1 level: ");
               var10.append(var4);
               Log.w("MediaCodecUtil", var10.toString());
               return null;
            } else {
               return new Pair(Integer.valueOf(var3), var5);
            }
         }
      }
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static Pair<Integer, Integer> getAvcProfileAndLevel(String var0, String[] var1) {
      if (((Object[])var1).length < 2) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Ignoring malformed AVC codec string: ".concat(var0);
         } else {
            var0 = new String("Ignoring malformed AVC codec string: ");
         }

         Log.w("MediaCodecUtil", var0);
         return null;
      } else {
         label80: {
            int var2;
            int var3;
            label82: {
               try {
                  if (((Object[])var1)[1].length() == 6) {
                     var3 = Integer.parseInt(((Object[])var1)[1].substring(0, 2), 16);
                     var2 = Integer.parseInt(((Object[])var1)[1].substring(4), 16);
                     break label82;
                  }
               } catch (NumberFormatException var9) {
                  boolean var10001 = false;
                  break label80;
               }

               try {
                  if (((Object[])var1).length >= 3) {
                     var3 = Integer.parseInt(((Object[])var1)[1]);
                     var2 = Integer.parseInt(((Object[])var1)[2]);
                     break label82;
                  }
               } catch (NumberFormatException var8) {
                  boolean var19 = false;
                  break label80;
               }

               label60: {
                  try {
                     var1 = String.valueOf(var0);
                     if (var1.length() != 0) {
                        var1 = "Ignoring malformed AVC codec string: ".concat(var1);
                        break label60;
                     }
                  } catch (NumberFormatException var7) {
                     boolean var20 = false;
                     break label80;
                  }

                  try {
                     var1 = new String("Ignoring malformed AVC codec string: ");
                  } catch (NumberFormatException var6) {
                     boolean var21 = false;
                     break label80;
                  }
               }

               try {
                  Log.w("MediaCodecUtil", var1);
                  return null;
               } catch (NumberFormatException var5) {
                  boolean var22 = false;
                  break label80;
               }
            }

            int var4 = avcProfileNumberToConst(var3);
            if (var4 == -1) {
               StringBuilder var13 = new StringBuilder(32);
               var13.append("Unknown AVC profile: ");
               var13.append(var3);
               Log.w("MediaCodecUtil", var13.toString());
               return null;
            }

            var3 = avcLevelNumberToConst(var2);
            if (var3 == -1) {
               StringBuilder var12 = new StringBuilder(30);
               var12.append("Unknown AVC level: ");
               var12.append(var2);
               Log.w("MediaCodecUtil", var12.toString());
               return null;
            }

            return new Pair(var4, var3);
         }

         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Ignoring malformed AVC codec string: ".concat(var0);
         } else {
            var0 = new String("Ignoring malformed AVC codec string: ");
         }

         Log.w("MediaCodecUtil", var0);
         return null;
      }
   }

   private static String getCodecMimeType(android.media.MediaCodecInfo var0, String var1, String var2) {
      for (String var6 : var0.getSupportedTypes()) {
         if (var6.equalsIgnoreCase(var2)) {
            return var6;
         }
      }

      if (var2.equals("video/dolby-vision")) {
         if ("OMX.MS.HEVCDV.Decoder".equals(var1)) {
            return "video/hevcdv";
         }

         if ("OMX.RTK.video.decoder".equals(var1) || "OMX.realtek.video.decoder.tunneled".equals(var1)) {
            return "video/dv_hevc";
         }
      } else {
         if (var2.equals("audio/alac") && "OMX.lge.alac.decoder".equals(var1)) {
            return "audio/x-lg-alac";
         }

         if (var2.equals("audio/flac") && "OMX.lge.flac.decoder".equals(var1)) {
            return "audio/x-lg-flac";
         }
      }

      return null;
   }

   public static Pair<Integer, Integer> getCodecProfileAndLevel(Format var0) {
      if (var0.codecs == null) {
         return null;
      } else {
         String[] var3 = var0.codecs.split("\\.");
         if ("video/dolby-vision".equals(var0.sampleMimeType)) {
            return getDolbyVisionProfileAndLevel(var0.codecs, var3);
         } else {
            byte var1;
            label49: {
               var1 = 0;
               String var2 = var3[0];
               var2.hashCode();
               switch (var2.hashCode()) {
                  case 3004662:
                     if (var2.equals("av01")) {
                        break label49;
                     }
                     break;
                  case 3006243:
                     if (var2.equals("avc1")) {
                        var1 = 1;
                        break label49;
                     }
                     break;
                  case 3006244:
                     if (var2.equals("avc2")) {
                        var1 = 2;
                        break label49;
                     }
                     break;
                  case 3199032:
                     if (var2.equals("hev1")) {
                        var1 = 3;
                        break label49;
                     }
                     break;
                  case 3214780:
                     if (var2.equals("hvc1")) {
                        var1 = 4;
                        break label49;
                     }
                     break;
                  case 3356560:
                     if (var2.equals("mp4a")) {
                        var1 = 5;
                        break label49;
                     }
                     break;
                  case 3624515:
                     if (var2.equals("vp09")) {
                        var1 = 6;
                        break label49;
                     }
               }

               var1 = -1;
            }

            switch (var1) {
               case 0:
                  return getAv1ProfileAndLevel(var0.codecs, var3, var0.colorInfo);
               case 1:
               case 2:
                  return getAvcProfileAndLevel(var0.codecs, var3);
               case 3:
               case 4:
                  return getHevcProfileAndLevel(var0.codecs, var3);
               case 5:
                  return getAacCodecProfileAndLevel(var0.codecs, var3);
               case 6:
                  return getVp9ProfileAndLevel(var0.codecs, var3);
               default:
                  return null;
            }
         }
      }
   }

   public static MediaCodecInfo getDecoderInfo(String var0, boolean var1, boolean var2) throws MediaCodecUtil.DecoderQueryException {
      List var3 = getDecoderInfos(var0, var1, var2);
      MediaCodecInfo var4;
      if (var3.isEmpty()) {
         var4 = null;
      } else {
         var4 = (MediaCodecInfo)var3.get(0);
      }

      return var4;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static List<MediaCodecInfo> getDecoderInfos(String var0, boolean var1, boolean var2) throws MediaCodecUtil.DecoderQueryException {
      Class<MediaCodecUtil> var7 = MediaCodecUtil.class;
      synchronized (var7){} // $VF: monitorenter 

      label598: {
         Throwable var10000;
         label604: {
            List var5;
            MediaCodecUtil.CodecKey var8;
            HashMap var9;
            try {
               var8 = new MediaCodecUtil.CodecKey(var0, var1, var2);
               var9 = decoderInfosCache;
               var5 = (List)var9.get(var8);
            } catch (Throwable var100) {
               var10000 = var100;
               boolean var10001 = false;
               break label604;
            }

            if (var5 != null) {
               // $VF: monitorexit
               return var5;
            }

            label591: {
               try {
                  if (Util.SDK_INT >= 21) {
                     var103 = new MediaCodecUtil.MediaCodecListCompatV21(var1, var2);
                     break label591;
                  }
               } catch (Throwable var99) {
                  var10000 = var99;
                  boolean var108 = false;
                  break label604;
               }

               try {
                  var103 = new MediaCodecUtil.MediaCodecListCompatV16();
               } catch (Throwable var98) {
                  var10000 = var98;
                  boolean var109 = false;
                  break label604;
               }
            }

            ArrayList var6;
            try {
               var6 = getDecoderInfosInternal(var8, (MediaCodecUtil.MediaCodecListCompat)var103);
            } catch (Throwable var97) {
               var10000 = var97;
               boolean var110 = false;
               break label604;
            }

            var5 = var6;
            label578:
            if (var1) {
               var5 = var6;

               try {
                  if (!var6.isEmpty()) {
                     break label578;
                  }
               } catch (Throwable var96) {
                  var10000 = var96;
                  boolean var111 = false;
                  break label604;
               }

               var5 = var6;

               try {
                  if (21 > Util.SDK_INT) {
                     break label578;
                  }
               } catch (Throwable var95) {
                  var10000 = var95;
                  boolean var112 = false;
                  break label604;
               }

               var5 = var6;

               try {
                  if (Util.SDK_INT > 23) {
                     break label578;
                  }

                  MediaCodecUtil.MediaCodecListCompatV16 var105 = new MediaCodecUtil.MediaCodecListCompatV16();
                  var6 = getDecoderInfosInternal(var8, var105);
               } catch (Throwable var94) {
                  var10000 = var94;
                  boolean var113 = false;
                  break label604;
               }

               var5 = var6;

               try {
                  if (var6.isEmpty()) {
                     break label578;
                  }

                  String var106 = ((MediaCodecInfo)var6.get(0)).name;
                  int var3 = String.valueOf(var0).length();
                  int var4 = String.valueOf(var106).length();
                  StringBuilder var10 = new StringBuilder(var3 + 63 + var4);
                  var10.append("MediaCodecList API didn't list secure decoder for: ");
                  var10.append(var0);
                  var10.append(". Assuming: ");
                  var10.append(var106);
                  Log.w("MediaCodecUtil", var10.toString());
               } catch (Throwable var93) {
                  var10000 = var93;
                  boolean var114 = false;
                  break label604;
               }

               var5 = var6;
            }

            label554:
            try {
               applyWorkarounds(var0, var5);
               var102 = ImmutableList.copyOf(var5);
               var9.put(var8, var102);
               break label598;
            } catch (Throwable var92) {
               var10000 = var92;
               boolean var115 = false;
               break label554;
            }
         }

         Throwable var101 = var10000;
         // $VF: monitorexit
         throw var101;
      }

      // $VF: monitorexit
      return var102;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   private static ArrayList<MediaCodecInfo> getDecoderInfosInternal(MediaCodecUtil.CodecKey var0, MediaCodecUtil.MediaCodecListCompat var1) throws MediaCodecUtil.DecoderQueryException {
      Exception var10000;
      label168: {
         int var2;
         boolean var5;
         String var13;
         ArrayList var14;
         try {
            var14 = new ArrayList();
            var13 = var0.mimeType;
            var2 = var1.getCodecCount();
            var5 = var1.secureDecodersExplicit();
         } catch (Exception var32) {
            var10000 = var32;
            boolean var10001 = false;
            break label168;
         }

         int var3 = 0;

         while (true) {
            if (var3 >= var2) {
               return var14;
            }

            label170: {
               android.media.MediaCodecInfo var16;
               try {
                  var16 = var1.getCodecInfoAt(var3);
                  if (isAlias(var16)) {
                     break label170;
                  }
               } catch (Exception var23) {
                  var10000 = var23;
                  boolean var45 = false;
                  break;
               }

               String var12;
               try {
                  var12 = var16.getName();
                  if (!isCodecUsableDecoder(var16, var12, var5, var13)) {
                     break label170;
                  }
               } catch (Exception var22) {
                  var10000 = var22;
                  boolean var46 = false;
                  break;
               }

               String var15;
               try {
                  var15 = getCodecMimeType(var16, var12, var13);
               } catch (Exception var19) {
                  var10000 = var19;
                  boolean var47 = false;
                  break;
               }

               label102:
               if (var15 != null) {
                  Exception var41;
                  label157: {
                     label156: {
                        label171: {
                           boolean var7;
                           label154: {
                              boolean var6;
                              try {
                                 var11 = var16.getCapabilitiesForType(var15);
                                 var7 = var1.isFeatureSupported("tunneled-playback", var15, var11);
                                 var6 = var1.isFeatureRequired("tunneled-playback", var15, var11);
                                 if (var0.tunneling) {
                                    break label154;
                                 }
                              } catch (Exception var31) {
                                 var10000 = var31;
                                 boolean var48 = false;
                                 break label171;
                              }

                              if (var6) {
                                 break label102;
                              }
                           }

                           label148: {
                              try {
                                 if (!var0.tunneling) {
                                    break label148;
                                 }
                              } catch (Exception var30) {
                                 var10000 = var30;
                                 boolean var49 = false;
                                 break label171;
                              }

                              if (!var7) {
                                 break label102;
                              }
                           }

                           boolean var38;
                           label142: {
                              try {
                                 var38 = var1.isFeatureSupported("secure-playback", var15, var11);
                                 var7 = var1.isFeatureRequired("secure-playback", var15, var11);
                                 if (var0.secure) {
                                    break label142;
                                 }
                              } catch (Exception var29) {
                                 var10000 = var29;
                                 boolean var50 = false;
                                 break label171;
                              }

                              if (var7) {
                                 break label102;
                              }
                           }

                           label136: {
                              try {
                                 if (!var0.secure) {
                                    break label136;
                                 }
                              } catch (Exception var28) {
                                 var10000 = var28;
                                 boolean var51 = false;
                                 break label171;
                              }

                              if (!var38) {
                                 break label102;
                              }
                           }

                           boolean var9;
                           boolean var10;
                           try {
                              var10 = isHardwareAccelerated(var16, var13);
                              var7 = isSoftwareOnly(var16, var13);
                              var9 = isVendor(var16);
                           } catch (Exception var27) {
                              var10000 = var27;
                              boolean var52 = false;
                              break label171;
                           }

                           label127: {
                              label172: {
                                 if (var5) {
                                    try {
                                       if (var0.secure == var38) {
                                          break label172;
                                       }
                                    } catch (Exception var26) {
                                       var10000 = var26;
                                       boolean var53 = false;
                                       break label171;
                                    }
                                 }

                                 if (var5) {
                                    break label127;
                                 }

                                 boolean var8;
                                 try {
                                    var8 = var0.secure;
                                 } catch (Exception var25) {
                                    var10000 = var25;
                                    boolean var54 = false;
                                    break label171;
                                 }

                                 if (var8) {
                                    break label127;
                                 }
                              }

                              try {
                                 var14.add(MediaCodecInfo.newInstance(var12, var13, var15, var11, var10, var7, var9, false, false));
                                 break label102;
                              } catch (Exception var24) {
                                 var10000 = var24;
                                 boolean var56 = false;
                                 break label156;
                              }
                           }

                           if (var5 || !var38) {
                              break label102;
                           }

                           try {
                              var14.add(
                                 MediaCodecInfo.newInstance(String.valueOf(var12).concat(".secure"), var13, var15, var11, var10, var7, var9, false, true)
                              );
                              return var14;
                           } catch (Exception var20) {
                              var10000 = var20;
                              boolean var55 = false;
                              break label156;
                           }
                        }

                        var41 = var10000;
                        break label157;
                     }

                     var41 = var10000;
                  }

                  int var4;
                  try {
                     var4 = Util.SDK_INT;
                  } catch (Exception var18) {
                     var10000 = var18;
                     boolean var57 = false;
                     break;
                  }

                  if (var4 <= 23) {
                     try {
                        if (!var14.isEmpty()) {
                           var4 = String.valueOf(var12).length();
                           StringBuilder var42 = new StringBuilder(var4 + 46);
                           var42.append("Skipping codec ");
                           var42.append(var12);
                           var42.append(" (failed to query capabilities)");
                           Log.e("MediaCodecUtil", var42.toString());
                           break label102;
                        }
                     } catch (Exception var21) {
                        var10000 = var21;
                        boolean var58 = false;
                        break;
                     }
                  }

                  try {
                     var2 = String.valueOf(var12).length();
                     var3 = String.valueOf(var15).length();
                     StringBuilder var34 = new StringBuilder(var2 + 25 + var3);
                     var34.append("Failed to query codec ");
                     var34.append(var12);
                     var34.append(" (");
                     var34.append(var15);
                     var34.append(")");
                     Log.e("MediaCodecUtil", var34.toString());
                     throw var41;
                  } catch (Exception var17) {
                     var10000 = var17;
                     boolean var59 = false;
                     break;
                  }
               }
            }

            var3++;
         }
      }

      Exception var33 = var10000;
      throw new MediaCodecUtil.DecoderQueryException(var33);
   }

   public static List<MediaCodecInfo> getDecoderInfosSortedByFormatSupport(List<MediaCodecInfo> var0, Format var1) {
      ArrayList var2 = new ArrayList(var0);
      sortByScore(var2, new MediaCodecUtil$$ExternalSyntheticLambda0(var1));
      return var2;
   }

   public static MediaCodecInfo getDecryptOnlyDecoderInfo() throws MediaCodecUtil.DecoderQueryException {
      return getDecoderInfo("audio/raw", false, false);
   }

   private static Pair<Integer, Integer> getDolbyVisionProfileAndLevel(String var0, String[] var1) {
      if (var1.length < 3) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Ignoring malformed Dolby Vision codec string: ".concat(var0);
         } else {
            var0 = new String("Ignoring malformed Dolby Vision codec string: ");
         }

         Log.w("MediaCodecUtil", var0);
         return null;
      } else {
         Matcher var2 = PROFILE_PATTERN.matcher(var1[1]);
         if (!var2.matches()) {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Ignoring malformed Dolby Vision codec string: ".concat(var0);
            } else {
               var0 = new String("Ignoring malformed Dolby Vision codec string: ");
            }

            Log.w("MediaCodecUtil", var0);
            return null;
         } else {
            String var13 = var2.group(1);
            Integer var3 = dolbyVisionStringToProfile(var13);
            if (var3 == null) {
               var0 = String.valueOf(var13);
               if (var0.length() != 0) {
                  var0 = "Unknown Dolby Vision profile string: ".concat(var0);
               } else {
                  var0 = new String("Unknown Dolby Vision profile string: ");
               }

               Log.w("MediaCodecUtil", var0);
               return null;
            } else {
               String var14 = var1[2];
               Integer var12 = dolbyVisionStringToLevel(var14);
               if (var12 == null) {
                  var0 = String.valueOf(var14);
                  if (var0.length() != 0) {
                     var0 = "Unknown Dolby Vision level string: ".concat(var0);
                  } else {
                     var0 = new String("Unknown Dolby Vision level string: ");
                  }

                  Log.w("MediaCodecUtil", var0);
                  return null;
               } else {
                  return new Pair(var3, var12);
               }
            }
         }
      }
   }

   private static Pair<Integer, Integer> getHevcProfileAndLevel(String var0, String[] var1) {
      if (var1.length < 4) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Ignoring malformed HEVC codec string: ".concat(var0);
         } else {
            var0 = new String("Ignoring malformed HEVC codec string: ");
         }

         Log.w("MediaCodecUtil", var0);
         return null;
      } else {
         Pattern var3 = PROFILE_PATTERN;
         byte var2 = 1;
         Matcher var15 = var3.matcher(var1[1]);
         if (!var15.matches()) {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Ignoring malformed HEVC codec string: ".concat(var0);
            } else {
               var0 = new String("Ignoring malformed HEVC codec string: ");
            }

            Log.w("MediaCodecUtil", var0);
            return null;
         } else {
            var0 = var15.group(1);
            if (!"1".equals(var0)) {
               if (!"2".equals(var0)) {
                  var0 = String.valueOf(var0);
                  if (var0.length() != 0) {
                     var0 = "Unknown HEVC profile string: ".concat(var0);
                  } else {
                     var0 = new String("Unknown HEVC profile string: ");
                  }

                  Log.w("MediaCodecUtil", var0);
                  return null;
               }

               var2 = 2;
            }

            var0 = var1[3];
            Integer var14 = hevcCodecStringToProfileLevel(var0);
            if (var14 == null) {
               var0 = String.valueOf(var0);
               if (var0.length() != 0) {
                  var0 = "Unknown HEVC level string: ".concat(var0);
               } else {
                  var0 = new String("Unknown HEVC level string: ");
               }

               Log.w("MediaCodecUtil", var0);
               return null;
            } else {
               return new Pair(Integer.valueOf(var2), var14);
            }
         }
      }
   }

   private static Pair<Integer, Integer> getVp9ProfileAndLevel(String var0, String[] var1) {
      if (var1.length < 3) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Ignoring malformed VP9 codec string: ".concat(var0);
         } else {
            var0 = new String("Ignoring malformed VP9 codec string: ");
         }

         Log.w("MediaCodecUtil", var0);
         return null;
      } else {
         int var3;
         int var4;
         try {
            var4 = Integer.parseInt(var1[1]);
            var3 = Integer.parseInt(var1[2]);
         } catch (NumberFormatException var5) {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Ignoring malformed VP9 codec string: ".concat(var0);
            } else {
               var0 = new String("Ignoring malformed VP9 codec string: ");
            }

            Log.w("MediaCodecUtil", var0);
            return null;
         }

         int var2 = vp9ProfileNumberToConst(var4);
         if (var2 == -1) {
            StringBuilder var9 = new StringBuilder(32);
            var9.append("Unknown VP9 profile: ");
            var9.append(var4);
            Log.w("MediaCodecUtil", var9.toString());
            return null;
         } else {
            var4 = vp9LevelNumberToConst(var3);
            if (var4 == -1) {
               StringBuilder var8 = new StringBuilder(30);
               var8.append("Unknown VP9 level: ");
               var8.append(var3);
               Log.w("MediaCodecUtil", var8.toString());
               return null;
            } else {
               return new Pair(var2, var4);
            }
         }
      }
   }

   private static Integer hevcCodecStringToProfileLevel(String var0) {
      if (var0 == null) {
         return null;
      } else {
         var0.hashCode();
         switch (var0) {
            case "H30":
               return 2;
            case "H60":
               return 8;
            case "H63":
               return 32;
            case "H90":
               return 128;
            case "H93":
               return 512;
            case "L30":
               return 1;
            case "L60":
               return 4;
            case "L63":
               return 16;
            case "L90":
               return 64;
            case "L93":
               return 256;
            case "H120":
               return 2048;
            case "H123":
               return 8192;
            case "H150":
               return 32768;
            case "H153":
               return 131072;
            case "H156":
               return 524288;
            case "H180":
               return 2097152;
            case "H183":
               return 8388608;
            case "H186":
               return 33554432;
            case "L120":
               return 1024;
            case "L123":
               return 4096;
            case "L150":
               return 16384;
            case "L153":
               return 65536;
            case "L156":
               return 262144;
            case "L180":
               return 1048576;
            case "L183":
               return 4194304;
            case "L186":
               return 16777216;
            default:
               return null;
         }
      }
   }

   private static boolean isAlias(android.media.MediaCodecInfo var0) {
      boolean var1;
      if (Util.SDK_INT >= 29 && isAliasV29(var0)) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static boolean isAliasV29(android.media.MediaCodecInfo var0) {
      return var0.isAlias();
   }

   private static boolean isCodecUsableDecoder(android.media.MediaCodecInfo var0, String var1, boolean var2, String var3) {
      if (!var0.isEncoder() && (var2 || !var1.endsWith(".secure"))) {
         if (Util.SDK_INT >= 21
            || !"CIPAACDecoder".equals(var1)
               && !"CIPMP3Decoder".equals(var1)
               && !"CIPVorbisDecoder".equals(var1)
               && !"CIPAMRNBDecoder".equals(var1)
               && !"AACDecoder".equals(var1)
               && !"MP3Decoder".equals(var1)) {
            if (Util.SDK_INT >= 18
               || !"OMX.MTK.AUDIO.DECODER.AAC".equals(var1)
               || !"a70".equals(Util.DEVICE) && (!"Xiaomi".equals(Util.MANUFACTURER) || !Util.DEVICE.startsWith("HM"))) {
               if (Util.SDK_INT != 16
                  || !"OMX.qcom.audio.decoder.mp3".equals(var1)
                  || !"dlxu".equals(Util.DEVICE)
                     && !"protou".equals(Util.DEVICE)
                     && !"ville".equals(Util.DEVICE)
                     && !"villeplus".equals(Util.DEVICE)
                     && !"villec2".equals(Util.DEVICE)
                     && !Util.DEVICE.startsWith("gee")
                     && !"C6602".equals(Util.DEVICE)
                     && !"C6603".equals(Util.DEVICE)
                     && !"C6606".equals(Util.DEVICE)
                     && !"C6616".equals(Util.DEVICE)
                     && !"L36h".equals(Util.DEVICE)
                     && !"SO-02E".equals(Util.DEVICE)) {
                  if (Util.SDK_INT != 16
                     || !"OMX.qcom.audio.decoder.aac".equals(var1)
                     || !"C1504".equals(Util.DEVICE) && !"C1505".equals(Util.DEVICE) && !"C1604".equals(Util.DEVICE) && !"C1605".equals(Util.DEVICE)) {
                     if (Util.SDK_INT >= 24
                        || !"OMX.SEC.aac.dec".equals(var1) && !"OMX.Exynos.AAC.Decoder".equals(var1)
                        || !"samsung".equals(Util.MANUFACTURER)
                        || !Util.DEVICE.startsWith("zeroflte")
                           && !Util.DEVICE.startsWith("zerolte")
                           && !Util.DEVICE.startsWith("zenlte")
                           && !"SC-05G".equals(Util.DEVICE)
                           && !"marinelteatt".equals(Util.DEVICE)
                           && !"404SC".equals(Util.DEVICE)
                           && !"SC-04G".equals(Util.DEVICE)
                           && !"SCV31".equals(Util.DEVICE)) {
                        if (Util.SDK_INT > 19
                           || !"OMX.SEC.vp8.dec".equals(var1)
                           || !"samsung".equals(Util.MANUFACTURER)
                           || !Util.DEVICE.startsWith("d2")
                              && !Util.DEVICE.startsWith("serrano")
                              && !Util.DEVICE.startsWith("jflte")
                              && !Util.DEVICE.startsWith("santos")
                              && !Util.DEVICE.startsWith("t0")) {
                           return Util.SDK_INT <= 19 && Util.DEVICE.startsWith("jflte") && "OMX.qcom.video.decoder.vp8".equals(var1)
                              ? false
                              : Util.SDK_INT > 23 || !"audio/eac3-joc".equals(var3) || !"OMX.MTK.AUDIO.DECODER.DSPAC3".equals(var1);
                        } else {
                           return false;
                        }
                     } else {
                        return false;
                     }
                  } else {
                     return false;
                  }
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   private static boolean isHardwareAccelerated(android.media.MediaCodecInfo var0, String var1) {
      return Util.SDK_INT >= 29 ? isHardwareAcceleratedV29(var0) : isSoftwareOnly(var0, var1) ^ true;
   }

   private static boolean isHardwareAcceleratedV29(android.media.MediaCodecInfo var0) {
      return var0.isHardwareAccelerated();
   }

   private static boolean isSoftwareOnly(android.media.MediaCodecInfo var0, String var1) {
      if (Util.SDK_INT >= 29) {
         return isSoftwareOnlyV29(var0);
      } else {
         boolean var2 = MimeTypes.isAudio(var1);
         boolean var3 = true;
         if (var2) {
            return true;
         } else {
            String var4 = Ascii.toLowerCase(var0.getName());
            if (var4.startsWith("arc.")) {
               return false;
            } else {
               var2 = var3;
               if (!var4.startsWith("omx.google.")) {
                  var2 = var3;
                  if (!var4.startsWith("omx.ffmpeg.")) {
                     if (var4.startsWith("omx.sec.") && var4.contains(".sw.")) {
                        return var3;
                     }

                     var2 = var3;
                     if (!var4.equals("omx.qcom.video.decoder.hevcswvdec")) {
                        var2 = var3;
                        if (!var4.startsWith("c2.android.")) {
                           var2 = var3;
                           if (!var4.startsWith("c2.google.")) {
                              if (!var4.startsWith("omx.") && !var4.startsWith("c2.")) {
                                 var2 = var3;
                              } else {
                                 var2 = false;
                              }
                           }
                        }
                     }
                  }
               }

               return var2;
            }
         }
      }
   }

   private static boolean isSoftwareOnlyV29(android.media.MediaCodecInfo var0) {
      return var0.isSoftwareOnly();
   }

   private static boolean isVendor(android.media.MediaCodecInfo var0) {
      if (Util.SDK_INT >= 29) {
         return isVendorV29(var0);
      } else {
         String var2 = Ascii.toLowerCase(var0.getName());
         boolean var1;
         if (!var2.startsWith("omx.google.") && !var2.startsWith("c2.android.") && !var2.startsWith("c2.google.")) {
            var1 = true;
         } else {
            var1 = false;
         }

         return var1;
      }
   }

   private static boolean isVendorV29(android.media.MediaCodecInfo var0) {
      return var0.isVendor();
   }

   public static int maxH264DecodableFrameSize() throws MediaCodecUtil.DecoderQueryException {
      if (maxH264DecodableFrameSize == -1) {
         int var0 = 0;
         int var1 = 0;
         MediaCodecInfo var3 = getDecoderInfo("video/avc", false, false);
         if (var3 != null) {
            CodecProfileLevel[] var6 = var3.getProfileLevels();
            int var2 = var6.length;

            for (var0 = 0; var1 < var2; var1++) {
               var0 = Math.max(avcLevelToMaxFrameSize(var6[var1].level), var0);
            }

            if (Util.SDK_INT >= 21) {
               var1 = 345600;
            } else {
               var1 = 172800;
            }

            var0 = Math.max(var0, var1);
         }

         maxH264DecodableFrameSize = var0;
      }

      return maxH264DecodableFrameSize;
   }

   private static int mp4aAudioObjectTypeToProfile(int var0) {
      byte var1 = 17;
      if (var0 != 17) {
         var1 = 20;
         if (var0 != 20) {
            var1 = 23;
            if (var0 != 23) {
               var1 = 29;
               if (var0 != 29) {
                  var1 = 39;
                  if (var0 != 39) {
                     var1 = 42;
                     if (var0 != 42) {
                        switch (var0) {
                           case 1:
                              return 1;
                           case 2:
                              return 2;
                           case 3:
                              return 3;
                           case 4:
                              return 4;
                           case 5:
                              return 5;
                           case 6:
                              return 6;
                           default:
                              return -1;
                        }
                     }
                  }
               }
            }
         }
      }

      return var1;
   }

   private static <T> void sortByScore(List<T> var0, MediaCodecUtil.ScoreProvider<T> var1) {
      Collections.sort(var0, new MediaCodecUtil$$ExternalSyntheticLambda3(var1));
   }

   private static int vp9LevelNumberToConst(int var0) {
      if (var0 != 10) {
         if (var0 != 11) {
            if (var0 != 20) {
               if (var0 != 21) {
                  if (var0 != 30) {
                     if (var0 != 31) {
                        if (var0 != 40) {
                           if (var0 != 41) {
                              if (var0 != 50) {
                                 if (var0 != 51) {
                                    switch (var0) {
                                       case 60:
                                          return 2048;
                                       case 61:
                                          return 4096;
                                       case 62:
                                          return 8192;
                                       default:
                                          return -1;
                                    }
                                 } else {
                                    return 512;
                                 }
                              } else {
                                 return 256;
                              }
                           } else {
                              return 128;
                           }
                        } else {
                           return 64;
                        }
                     } else {
                        return 32;
                     }
                  } else {
                     return 16;
                  }
               } else {
                  return 8;
               }
            } else {
               return 4;
            }
         } else {
            return 2;
         }
      } else {
         return 1;
      }
   }

   private static int vp9ProfileNumberToConst(int var0) {
      if (var0 != 0) {
         if (var0 != 1) {
            if (var0 != 2) {
               return var0 != 3 ? -1 : 8;
            } else {
               return 4;
            }
         } else {
            return 2;
         }
      } else {
         return 1;
      }
   }

   public static void warmDecoderInfoCache(String var0, boolean var1, boolean var2) {
      try {
         getDecoderInfos(var0, var1, var2);
      } catch (MediaCodecUtil.DecoderQueryException var3) {
         Log.e("MediaCodecUtil", "Codec warming failed", var3);
      }
   }

   private static final class CodecKey {
      public final String mimeType;
      public final boolean secure;
      public final boolean tunneling;

      public CodecKey(String var1, boolean var2, boolean var3) {
         this.mimeType = var1;
         this.secure = var2;
         this.tunneling = var3;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && var1.getClass() == MediaCodecUtil.CodecKey.class) {
            var1 = var1;
            if (!TextUtils.equals(this.mimeType, var1.mimeType) || this.secure != var1.secure || this.tunneling != var1.tunneling) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         int var3 = this.mimeType.hashCode();
         boolean var4 = this.secure;
         short var2 = 1231;
         short var1;
         if (var4) {
            var1 = 1231;
         } else {
            var1 = 1237;
         }

         if (!this.tunneling) {
            var2 = 1237;
         }

         return ((var3 + 31) * 31 + var1) * 31 + var2;
      }
   }

   public static class DecoderQueryException extends Exception {
      private DecoderQueryException(Throwable var1) {
         super("Failed to query underlying media codecs", var1);
      }
   }

   private interface MediaCodecListCompat {
      int getCodecCount();

      android.media.MediaCodecInfo getCodecInfoAt(int var1);

      boolean isFeatureRequired(String var1, String var2, CodecCapabilities var3);

      boolean isFeatureSupported(String var1, String var2, CodecCapabilities var3);

      boolean secureDecodersExplicit();
   }

   private static final class MediaCodecListCompatV16 implements MediaCodecUtil.MediaCodecListCompat {
      private MediaCodecListCompatV16() {
      }

      @Override
      public int getCodecCount() {
         return MediaCodecList.getCodecCount();
      }

      @Override
      public android.media.MediaCodecInfo getCodecInfoAt(int var1) {
         return MediaCodecList.getCodecInfoAt(var1);
      }

      @Override
      public boolean isFeatureRequired(String var1, String var2, CodecCapabilities var3) {
         return false;
      }

      @Override
      public boolean isFeatureSupported(String var1, String var2, CodecCapabilities var3) {
         boolean var4;
         if ("secure-playback".equals(var1) && "video/avc".equals(var2)) {
            var4 = true;
         } else {
            var4 = false;
         }

         return var4;
      }

      @Override
      public boolean secureDecodersExplicit() {
         return false;
      }
   }

   private static final class MediaCodecListCompatV21 implements MediaCodecUtil.MediaCodecListCompat {
      private final int codecKind;
      private android.media.MediaCodecInfo[] mediaCodecInfos;

      public MediaCodecListCompatV21(boolean var1, boolean var2) {
         byte var3;
         if (!var1 && !var2) {
            var3 = 0;
         } else {
            var3 = 1;
         }

         this.codecKind = var3;
      }

      @EnsuresNonNull({"mediaCodecInfos"})
      private void ensureMediaCodecInfosInitialized() {
         if (this.mediaCodecInfos == null) {
            this.mediaCodecInfos = new MediaCodecList(this.codecKind).getCodecInfos();
         }
      }

      @Override
      public int getCodecCount() {
         this.ensureMediaCodecInfosInitialized();
         return this.mediaCodecInfos.length;
      }

      @Override
      public android.media.MediaCodecInfo getCodecInfoAt(int var1) {
         this.ensureMediaCodecInfosInitialized();
         return this.mediaCodecInfos[var1];
      }

      @Override
      public boolean isFeatureRequired(String var1, String var2, CodecCapabilities var3) {
         return var3.isFeatureRequired(var1);
      }

      @Override
      public boolean isFeatureSupported(String var1, String var2, CodecCapabilities var3) {
         return var3.isFeatureSupported(var1);
      }

      @Override
      public boolean secureDecodersExplicit() {
         return true;
      }
   }

   private interface ScoreProvider<T> {
      int getScore(T var1);
   }
}
