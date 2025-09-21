package com.google.android.exoplayer2.util;

import android.net.Uri;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.List;
import java.util.Map;

public final class FileTypes {
   public static final int AC3 = 0;
   public static final int AC4 = 1;
   public static final int ADTS = 2;
   public static final int AMR = 3;
   private static final String EXTENSION_AAC = ".aac";
   private static final String EXTENSION_AC3 = ".ac3";
   private static final String EXTENSION_AC4 = ".ac4";
   private static final String EXTENSION_ADTS = ".adts";
   private static final String EXTENSION_AMR = ".amr";
   private static final String EXTENSION_EC3 = ".ec3";
   private static final String EXTENSION_FLAC = ".flac";
   private static final String EXTENSION_FLV = ".flv";
   private static final String EXTENSION_JPEG = ".jpeg";
   private static final String EXTENSION_JPG = ".jpg";
   private static final String EXTENSION_M2P = ".m2p";
   private static final String EXTENSION_MP3 = ".mp3";
   private static final String EXTENSION_MP4 = ".mp4";
   private static final String EXTENSION_MPEG = ".mpeg";
   private static final String EXTENSION_MPG = ".mpg";
   private static final String EXTENSION_OPUS = ".opus";
   private static final String EXTENSION_PREFIX_CMF = ".cmf";
   private static final String EXTENSION_PREFIX_M4 = ".m4";
   private static final String EXTENSION_PREFIX_MK = ".mk";
   private static final String EXTENSION_PREFIX_MP4 = ".mp4";
   private static final String EXTENSION_PREFIX_OG = ".og";
   private static final String EXTENSION_PREFIX_TS = ".ts";
   private static final String EXTENSION_PS = ".ps";
   private static final String EXTENSION_TS = ".ts";
   private static final String EXTENSION_VTT = ".vtt";
   private static final String EXTENSION_WAV = ".wav";
   private static final String EXTENSION_WAVE = ".wave";
   private static final String EXTENSION_WEBM = ".webm";
   private static final String EXTENSION_WEBVTT = ".webvtt";
   public static final int FLAC = 4;
   public static final int FLV = 5;
   static final String HEADER_CONTENT_TYPE = "Content-Type";
   public static final int JPEG = 14;
   public static final int MATROSKA = 6;
   public static final int MP3 = 7;
   public static final int MP4 = 8;
   public static final int OGG = 9;
   public static final int PS = 10;
   public static final int TS = 11;
   public static final int UNKNOWN = -1;
   public static final int WAV = 12;
   public static final int WEBVTT = 13;

   private FileTypes() {
   }

   public static int inferFileTypeFromMimeType(String var0) {
      if (var0 == null) {
         return -1;
      } else {
         byte var1;
         label125: {
            var0 = MimeTypes.normalizeMimeType(var0);
            var0.hashCode();
            switch (var0.hashCode()) {
               case -2123537834:
                  if (var0.equals("audio/eac3-joc")) {
                     var1 = 0;
                     break label125;
                  }
                  break;
               case -1662384011:
                  if (var0.equals("video/mp2p")) {
                     var1 = 1;
                     break label125;
                  }
                  break;
               case -1662384007:
                  if (var0.equals("video/mp2t")) {
                     var1 = 2;
                     break label125;
                  }
                  break;
               case -1662095187:
                  if (var0.equals("video/webm")) {
                     var1 = 3;
                     break label125;
                  }
                  break;
               case -1606874997:
                  if (var0.equals("audio/amr-wb")) {
                     var1 = 4;
                     break label125;
                  }
                  break;
               case -1487394660:
                  if (var0.equals("image/jpeg")) {
                     var1 = 5;
                     break label125;
                  }
                  break;
               case -1248337486:
                  if (var0.equals("application/mp4")) {
                     var1 = 6;
                     break label125;
                  }
                  break;
               case -1004728940:
                  if (var0.equals("text/vtt")) {
                     var1 = 7;
                     break label125;
                  }
                  break;
               case -387023398:
                  if (var0.equals("audio/x-matroska")) {
                     var1 = 8;
                     break label125;
                  }
                  break;
               case -43467528:
                  if (var0.equals("application/webm")) {
                     var1 = 9;
                     break label125;
                  }
                  break;
               case 13915911:
                  if (var0.equals("video/x-flv")) {
                     var1 = 10;
                     break label125;
                  }
                  break;
               case 187078296:
                  if (var0.equals("audio/ac3")) {
                     var1 = 11;
                     break label125;
                  }
                  break;
               case 187078297:
                  if (var0.equals("audio/ac4")) {
                     var1 = 12;
                     break label125;
                  }
                  break;
               case 187078669:
                  if (var0.equals("audio/amr")) {
                     var1 = 13;
                     break label125;
                  }
                  break;
               case 187090232:
                  if (var0.equals("audio/mp4")) {
                     var1 = 14;
                     break label125;
                  }
                  break;
               case 187091926:
                  if (var0.equals("audio/ogg")) {
                     var1 = 15;
                     break label125;
                  }
                  break;
               case 187099443:
                  if (var0.equals("audio/wav")) {
                     var1 = 16;
                     break label125;
                  }
                  break;
               case 1331848029:
                  if (var0.equals("video/mp4")) {
                     var1 = 17;
                     break label125;
                  }
                  break;
               case 1503095341:
                  if (var0.equals("audio/3gpp")) {
                     var1 = 18;
                     break label125;
                  }
                  break;
               case 1504578661:
                  if (var0.equals("audio/eac3")) {
                     var1 = 19;
                     break label125;
                  }
                  break;
               case 1504619009:
                  if (var0.equals("audio/flac")) {
                     var1 = 20;
                     break label125;
                  }
                  break;
               case 1504831518:
                  if (var0.equals("audio/mpeg")) {
                     var1 = 21;
                     break label125;
                  }
                  break;
               case 1505118770:
                  if (var0.equals("audio/webm")) {
                     var1 = 22;
                     break label125;
                  }
                  break;
               case 2039520277:
                  if (var0.equals("video/x-matroska")) {
                     var1 = 23;
                     break label125;
                  }
            }

            var1 = -1;
         }

         switch (var1) {
            case 0:
            case 11:
            case 19:
               return 0;
            case 1:
               return 10;
            case 2:
               return 11;
            case 3:
            case 8:
            case 9:
            case 22:
            case 23:
               return 6;
            case 4:
            case 13:
            case 18:
               return 3;
            case 5:
               return 14;
            case 6:
            case 14:
            case 17:
               return 8;
            case 7:
               return 13;
            case 10:
               return 5;
            case 12:
               return 1;
            case 15:
               return 9;
            case 16:
               return 12;
            case 20:
               return 4;
            case 21:
               return 7;
            default:
               return -1;
         }
      }
   }

   public static int inferFileTypeFromResponseHeaders(Map<String, List<String>> var0) {
      List var1 = (List)var0.get("Content-Type");
      String var2;
      if (var1 != null && !var1.isEmpty()) {
         var2 = (String)var1.get(0);
      } else {
         var2 = null;
      }

      return inferFileTypeFromMimeType(var2);
   }

   public static int inferFileTypeFromUri(Uri var0) {
      String var1 = var0.getLastPathSegment();
      if (var1 == null) {
         return -1;
      } else if (var1.endsWith(".ac3") || var1.endsWith(".ec3")) {
         return 0;
      } else if (var1.endsWith(".ac4")) {
         return 1;
      } else if (var1.endsWith(".adts") || var1.endsWith(".aac")) {
         return 2;
      } else if (var1.endsWith(".amr")) {
         return 3;
      } else if (var1.endsWith(".flac")) {
         return 4;
      } else if (var1.endsWith(".flv")) {
         return 5;
      } else if (var1.startsWith(".mk", var1.length() - 4) || var1.endsWith(".webm")) {
         return 6;
      } else if (var1.endsWith(".mp3")) {
         return 7;
      } else if (var1.endsWith(".mp4")
         || var1.startsWith(".m4", var1.length() - 4)
         || var1.startsWith(".mp4", var1.length() - 5)
         || var1.startsWith(".cmf", var1.length() - 5)) {
         return 8;
      } else if (var1.startsWith(".og", var1.length() - 4) || var1.endsWith(".opus")) {
         return 9;
      } else if (var1.endsWith(".ps") || var1.endsWith(".mpeg") || var1.endsWith(".mpg") || var1.endsWith(".m2p")) {
         return 10;
      } else if (var1.endsWith(".ts") || var1.startsWith(".ts", var1.length() - 4)) {
         return 11;
      } else if (var1.endsWith(".wav") || var1.endsWith(".wave")) {
         return 12;
      } else if (var1.endsWith(".vtt") || var1.endsWith(".webvtt")) {
         return 13;
      } else {
         return !var1.endsWith(".jpg") && !var1.endsWith(".jpeg") ? -1 : 14;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Type {
   }
}
