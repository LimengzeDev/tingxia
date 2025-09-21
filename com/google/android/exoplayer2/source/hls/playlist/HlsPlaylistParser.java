package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.source.hls.HlsTrackMetadataEntry;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.Iterables;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.math.BigDecimal;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Queue;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.EnsuresNonNullIf;

public final class HlsPlaylistParser implements ParsingLoadable$Parser<HlsPlaylist> {
   private static final String ATTR_CLOSED_CAPTIONS_NONE = "CLOSED-CAPTIONS=NONE";
   private static final String BOOLEAN_FALSE = "NO";
   private static final String BOOLEAN_TRUE = "YES";
   private static final String KEYFORMAT_IDENTITY = "identity";
   private static final String KEYFORMAT_PLAYREADY = "com.microsoft.playready";
   private static final String KEYFORMAT_WIDEVINE_PSSH_BINARY = "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed";
   private static final String KEYFORMAT_WIDEVINE_PSSH_JSON = "com.widevine";
   private static final String LOG_TAG = "HlsPlaylistParser";
   private static final String METHOD_AES_128 = "AES-128";
   private static final String METHOD_NONE = "NONE";
   private static final String METHOD_SAMPLE_AES = "SAMPLE-AES";
   private static final String METHOD_SAMPLE_AES_CENC = "SAMPLE-AES-CENC";
   private static final String METHOD_SAMPLE_AES_CTR = "SAMPLE-AES-CTR";
   private static final String PLAYLIST_HEADER = "#EXTM3U";
   private static final Pattern REGEX_ATTR_BYTERANGE = Pattern.compile("BYTERANGE=\"(\\d+(?:@\\d+)?)\\b\"");
   private static final Pattern REGEX_ATTR_DURATION = Pattern.compile("DURATION=([\\d\\.]+)\\b");
   private static final Pattern REGEX_AUDIO = Pattern.compile("AUDIO=\"(.+?)\"");
   private static final Pattern REGEX_AUTOSELECT = compileBooleanAttrPattern("AUTOSELECT");
   private static final Pattern REGEX_AVERAGE_BANDWIDTH = Pattern.compile("AVERAGE-BANDWIDTH=(\\d+)\\b");
   private static final Pattern REGEX_BANDWIDTH = Pattern.compile("[^-]BANDWIDTH=(\\d+)\\b");
   private static final Pattern REGEX_BYTERANGE = Pattern.compile("#EXT-X-BYTERANGE:(\\d+(?:@\\d+)?)\\b");
   private static final Pattern REGEX_BYTERANGE_LENGTH = Pattern.compile("BYTERANGE-LENGTH=(\\d+)\\b");
   private static final Pattern REGEX_BYTERANGE_START = Pattern.compile("BYTERANGE-START=(\\d+)\\b");
   private static final Pattern REGEX_CAN_BLOCK_RELOAD = compileBooleanAttrPattern("CAN-BLOCK-RELOAD");
   private static final Pattern REGEX_CAN_SKIP_DATE_RANGES = compileBooleanAttrPattern("CAN-SKIP-DATERANGES");
   private static final Pattern REGEX_CAN_SKIP_UNTIL = Pattern.compile("CAN-SKIP-UNTIL=([\\d\\.]+)\\b");
   private static final Pattern REGEX_CHANNELS = Pattern.compile("CHANNELS=\"(.+?)\"");
   private static final Pattern REGEX_CHARACTERISTICS = Pattern.compile("CHARACTERISTICS=\"(.+?)\"");
   private static final Pattern REGEX_CLOSED_CAPTIONS = Pattern.compile("CLOSED-CAPTIONS=\"(.+?)\"");
   private static final Pattern REGEX_CODECS = Pattern.compile("CODECS=\"(.+?)\"");
   private static final Pattern REGEX_DEFAULT = compileBooleanAttrPattern("DEFAULT");
   private static final Pattern REGEX_FORCED = compileBooleanAttrPattern("FORCED");
   private static final Pattern REGEX_FRAME_RATE = Pattern.compile("FRAME-RATE=([\\d\\.]+)\\b");
   private static final Pattern REGEX_GAP = compileBooleanAttrPattern("GAP");
   private static final Pattern REGEX_GROUP_ID = Pattern.compile("GROUP-ID=\"(.+?)\"");
   private static final Pattern REGEX_HOLD_BACK = Pattern.compile("[:|,]HOLD-BACK=([\\d\\.]+)\\b");
   private static final Pattern REGEX_IMPORT = Pattern.compile("IMPORT=\"(.+?)\"");
   private static final Pattern REGEX_INDEPENDENT = compileBooleanAttrPattern("INDEPENDENT");
   private static final Pattern REGEX_INSTREAM_ID = Pattern.compile("INSTREAM-ID=\"((?:CC|SERVICE)\\d+)\"");
   private static final Pattern REGEX_IV = Pattern.compile("IV=([^,.*]+)");
   private static final Pattern REGEX_KEYFORMAT = Pattern.compile("KEYFORMAT=\"(.+?)\"");
   private static final Pattern REGEX_KEYFORMATVERSIONS = Pattern.compile("KEYFORMATVERSIONS=\"(.+?)\"");
   private static final Pattern REGEX_LANGUAGE = Pattern.compile("LANGUAGE=\"(.+?)\"");
   private static final Pattern REGEX_LAST_MSN = Pattern.compile("LAST-MSN=(\\d+)\\b");
   private static final Pattern REGEX_LAST_PART = Pattern.compile("LAST-PART=(\\d+)\\b");
   private static final Pattern REGEX_MEDIA_DURATION = Pattern.compile("#EXTINF:([\\d\\.]+)\\b");
   private static final Pattern REGEX_MEDIA_SEQUENCE = Pattern.compile("#EXT-X-MEDIA-SEQUENCE:(\\d+)\\b");
   private static final Pattern REGEX_MEDIA_TITLE = Pattern.compile("#EXTINF:[\\d\\.]+\\b,(.+)");
   private static final Pattern REGEX_METHOD = Pattern.compile("METHOD=(NONE|AES-128|SAMPLE-AES|SAMPLE-AES-CENC|SAMPLE-AES-CTR)\\s*(?:,|$)");
   private static final Pattern REGEX_NAME = Pattern.compile("NAME=\"(.+?)\"");
   private static final Pattern REGEX_PART_HOLD_BACK = Pattern.compile("PART-HOLD-BACK=([\\d\\.]+)\\b");
   private static final Pattern REGEX_PART_TARGET_DURATION = Pattern.compile("PART-TARGET=([\\d\\.]+)\\b");
   private static final Pattern REGEX_PLAYLIST_TYPE = Pattern.compile("#EXT-X-PLAYLIST-TYPE:(.+)\\b");
   private static final Pattern REGEX_PRECISE = compileBooleanAttrPattern("PRECISE");
   private static final Pattern REGEX_PRELOAD_HINT_TYPE = Pattern.compile("TYPE=(PART|MAP)");
   private static final Pattern REGEX_RESOLUTION = Pattern.compile("RESOLUTION=(\\d+x\\d+)");
   private static final Pattern REGEX_SKIPPED_SEGMENTS = Pattern.compile("SKIPPED-SEGMENTS=(\\d+)\\b");
   private static final Pattern REGEX_SUBTITLES = Pattern.compile("SUBTITLES=\"(.+?)\"");
   private static final Pattern REGEX_TARGET_DURATION = Pattern.compile("#EXT-X-TARGETDURATION:(\\d+)\\b");
   private static final Pattern REGEX_TIME_OFFSET = Pattern.compile("TIME-OFFSET=(-?[\\d\\.]+)\\b");
   private static final Pattern REGEX_TYPE = Pattern.compile("TYPE=(AUDIO|VIDEO|SUBTITLES|CLOSED-CAPTIONS)");
   private static final Pattern REGEX_URI = Pattern.compile("URI=\"(.+?)\"");
   private static final Pattern REGEX_VALUE = Pattern.compile("VALUE=\"(.+?)\"");
   private static final Pattern REGEX_VARIABLE_REFERENCE = Pattern.compile("\\{\\$([a-zA-Z0-9\\-_]+)\\}");
   private static final Pattern REGEX_VERSION = Pattern.compile("#EXT-X-VERSION:(\\d+)\\b");
   private static final Pattern REGEX_VIDEO = Pattern.compile("VIDEO=\"(.+?)\"");
   private static final String TAG_BYTERANGE = "#EXT-X-BYTERANGE";
   private static final String TAG_DEFINE = "#EXT-X-DEFINE";
   private static final String TAG_DISCONTINUITY = "#EXT-X-DISCONTINUITY";
   private static final String TAG_DISCONTINUITY_SEQUENCE = "#EXT-X-DISCONTINUITY-SEQUENCE";
   private static final String TAG_ENDLIST = "#EXT-X-ENDLIST";
   private static final String TAG_GAP = "#EXT-X-GAP";
   private static final String TAG_IFRAME = "#EXT-X-I-FRAMES-ONLY";
   private static final String TAG_INDEPENDENT_SEGMENTS = "#EXT-X-INDEPENDENT-SEGMENTS";
   private static final String TAG_INIT_SEGMENT = "#EXT-X-MAP";
   private static final String TAG_I_FRAME_STREAM_INF = "#EXT-X-I-FRAME-STREAM-INF";
   private static final String TAG_KEY = "#EXT-X-KEY";
   private static final String TAG_MEDIA = "#EXT-X-MEDIA";
   private static final String TAG_MEDIA_DURATION = "#EXTINF";
   private static final String TAG_MEDIA_SEQUENCE = "#EXT-X-MEDIA-SEQUENCE";
   private static final String TAG_PART = "#EXT-X-PART";
   private static final String TAG_PART_INF = "#EXT-X-PART-INF";
   private static final String TAG_PLAYLIST_TYPE = "#EXT-X-PLAYLIST-TYPE";
   private static final String TAG_PREFIX = "#EXT";
   private static final String TAG_PRELOAD_HINT = "#EXT-X-PRELOAD-HINT";
   private static final String TAG_PROGRAM_DATE_TIME = "#EXT-X-PROGRAM-DATE-TIME";
   private static final String TAG_RENDITION_REPORT = "#EXT-X-RENDITION-REPORT";
   private static final String TAG_SERVER_CONTROL = "#EXT-X-SERVER-CONTROL";
   private static final String TAG_SESSION_KEY = "#EXT-X-SESSION-KEY";
   private static final String TAG_SKIP = "#EXT-X-SKIP";
   private static final String TAG_START = "#EXT-X-START";
   private static final String TAG_STREAM_INF = "#EXT-X-STREAM-INF";
   private static final String TAG_TARGET_DURATION = "#EXT-X-TARGETDURATION";
   private static final String TAG_VERSION = "#EXT-X-VERSION";
   private static final String TYPE_AUDIO = "AUDIO";
   private static final String TYPE_CLOSED_CAPTIONS = "CLOSED-CAPTIONS";
   private static final String TYPE_MAP = "MAP";
   private static final String TYPE_PART = "PART";
   private static final String TYPE_SUBTITLES = "SUBTITLES";
   private static final String TYPE_VIDEO = "VIDEO";
   private final HlsMultivariantPlaylist multivariantPlaylist;
   private final HlsMediaPlaylist previousMediaPlaylist;

   public HlsPlaylistParser() {
      this(HlsMultivariantPlaylist.EMPTY, null);
   }

   public HlsPlaylistParser(HlsMultivariantPlaylist var1, HlsMediaPlaylist var2) {
      this.multivariantPlaylist = var1;
      this.previousMediaPlaylist = var2;
   }

   private static boolean checkPlaylistHeader(BufferedReader var0) throws IOException {
      int var2 = var0.read();
      int var1 = var2;
      if (var2 == 239) {
         if (var0.read() != 187 || var0.read() != 191) {
            return false;
         }

         var1 = var0.read();
      }

      var2 = skipIgnorableWhitespace(var0, true, var1);

      for (int var3 = 0; var3 < 7; var3++) {
         if (var2 != "#EXTM3U".charAt(var3)) {
            return false;
         }

         var2 = var0.read();
      }

      return Util.isLinebreak(skipIgnorableWhitespace(var0, false, var2));
   }

   private static Pattern compileBooleanAttrPattern(String var0) {
      StringBuilder var1 = new StringBuilder(String.valueOf(var0).length() + 9);
      var1.append(var0);
      var1.append("=(");
      var1.append("NO");
      var1.append("|");
      var1.append("YES");
      var1.append(")");
      return Pattern.compile(var1.toString());
   }

   private static DrmInitData getPlaylistProtectionSchemes(String var0, DrmInitData.SchemeData[] var1) {
      DrmInitData.SchemeData[] var3 = new DrmInitData.SchemeData[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var3[var2] = var1[var2].copyWithData(null);
      }

      return new DrmInitData(var0, var3);
   }

   private static String getSegmentEncryptionIV(long var0, String var2, String var3) {
      if (var2 == null) {
         return null;
      } else {
         return var3 != null ? var3 : Long.toHexString(var0);
      }
   }

   private static HlsMultivariantPlaylist.Variant getVariantWithAudioGroup(ArrayList<HlsMultivariantPlaylist.Variant> var0, String var1) {
      for (int var2 = 0; var2 < var0.size(); var2++) {
         HlsMultivariantPlaylist.Variant var3 = (HlsMultivariantPlaylist.Variant)var0.get(var2);
         if (var1.equals(var3.audioGroupId)) {
            return var3;
         }
      }

      return null;
   }

   private static HlsMultivariantPlaylist.Variant getVariantWithSubtitleGroup(ArrayList<HlsMultivariantPlaylist.Variant> var0, String var1) {
      for (int var2 = 0; var2 < var0.size(); var2++) {
         HlsMultivariantPlaylist.Variant var3 = (HlsMultivariantPlaylist.Variant)var0.get(var2);
         if (var1.equals(var3.subtitleGroupId)) {
            return var3;
         }
      }

      return null;
   }

   private static HlsMultivariantPlaylist.Variant getVariantWithVideoGroup(ArrayList<HlsMultivariantPlaylist.Variant> var0, String var1) {
      for (int var2 = 0; var2 < var0.size(); var2++) {
         HlsMultivariantPlaylist.Variant var3 = (HlsMultivariantPlaylist.Variant)var0.get(var2);
         if (var1.equals(var3.videoGroupId)) {
            return var3;
         }
      }

      return null;
   }

   private static double parseDoubleAttr(String var0, Pattern var1) throws ParserException {
      return Double.parseDouble(parseStringAttr(var0, var1, Collections.emptyMap()));
   }

   private static DrmInitData.SchemeData parseDrmSchemeData(String var0, String var1, Map<String, String> var2) throws ParserException {
      String var3 = parseOptionalStringAttr(var0, REGEX_KEYFORMATVERSIONS, "1", var2);
      if ("urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed".equals(var1)) {
         var0 = parseStringAttr(var0, REGEX_URI, var2);
         return new DrmInitData.SchemeData(C.WIDEVINE_UUID, "video/mp4", Base64.decode(var0.substring(var0.indexOf(44)), 0));
      } else if ("com.widevine".equals(var1)) {
         return new DrmInitData.SchemeData(C.WIDEVINE_UUID, "hls", Util.getUtf8Bytes(var0));
      } else if ("com.microsoft.playready".equals(var1) && "1".equals(var3)) {
         var0 = parseStringAttr(var0, REGEX_URI, var2);
         byte[] var5 = Base64.decode(var0.substring(var0.indexOf(44)), 0);
         byte[] var6 = PsshAtomUtil.buildPsshAtom(C.PLAYREADY_UUID, var5);
         return new DrmInitData.SchemeData(C.PLAYREADY_UUID, "video/mp4", var6);
      } else {
         return null;
      }
   }

   private static String parseEncryptionScheme(String var0) {
      if (!"SAMPLE-AES-CENC".equals(var0) && !"SAMPLE-AES-CTR".equals(var0)) {
         var0 = "cbcs";
      } else {
         var0 = "cenc";
      }

      return var0;
   }

   private static int parseIntAttr(String var0, Pattern var1) throws ParserException {
      return Integer.parseInt(parseStringAttr(var0, var1, Collections.emptyMap()));
   }

   private static long parseLongAttr(String var0, Pattern var1) throws ParserException {
      return Long.parseLong(parseStringAttr(var0, var1, Collections.emptyMap()));
   }

   private static HlsMediaPlaylist parseMediaPlaylist(HlsMultivariantPlaylist var0, HlsMediaPlaylist var1, HlsPlaylistParser.LineIterator var2, String var3) throws IOException {
      HlsMultivariantPlaylist var56 = var0;
      HlsMediaPlaylist var54 = var1;
      boolean var12 = var0.hasIndependentSegments;
      HashMap var65 = new HashMap();
      HashMap var68 = new HashMap();
      ArrayList var49 = new ArrayList();
      ArrayList var64 = new ArrayList();
      ArrayList var63 = new ArrayList();
      ArrayList var62 = new ArrayList();
      HlsMediaPlaylist.ServerControl var66 = new HlsMediaPlaylist.ServerControl(
         -9223372036854775807L, false, -9223372036854775807L, -9223372036854775807L, false
      );
      TreeMap var69 = new TreeMap();
      String var50 = "";
      String var59 = "";
      long var32 = 0L;
      long var36 = 0L;
      long var18 = var36;
      long var24 = var36;
      long var28 = var36;
      long var20 = var36;
      long var26 = var36;
      long var34 = var36;
      byte var4 = 0;
      long var42 = -9223372036854775807L;
      boolean var15 = false;
      boolean var14 = false;
      int var7 = 0;
      int var6 = 1;
      long var30 = -9223372036854775807L;
      long var40 = -9223372036854775807L;
      boolean var13 = false;
      DrmInitData var60 = null;
      DrmInitData var53 = null;
      boolean var11 = false;
      String var55 = null;
      long var22 = -1L;
      HlsMediaPlaylist.Segment var51 = null;
      String var52 = null;
      int var5 = 0;
      boolean var9 = false;
      HlsMediaPlaylist.Segment var58 = null;
      HlsMediaPlaylist.Part var61 = null;

      while (var2.hasNext()) {
         String var67 = var2.next();
         if (var67.startsWith("#EXT")) {
            var62.add(var67);
         }

         if (var67.startsWith("#EXT-X-PLAYLIST-TYPE")) {
            String var48 = parseStringAttr(var67, REGEX_PLAYLIST_TYPE, var65);
            if ("VOD".equals(var48)) {
               var4 = 1;
            } else if ("EVENT".equals(var48)) {
               var4 = 2;
            }
         } else if (var67.equals("#EXT-X-I-FRAMES-ONLY")) {
            var9 = true;
         } else if (!var67.startsWith("#EXT-X-START")) {
            ArrayList var99 = var49;
            if (var67.startsWith("#EXT-X-SERVER-CONTROL")) {
               var66 = parseServerControl(var67);
            } else if (var67.startsWith("#EXT-X-PART-INF")) {
               var40 = (long)(parseDoubleAttr(var67, REGEX_PART_TARGET_DURATION) * 1000000.0);
            } else if (!var67.startsWith("#EXT-X-MAP")) {
               label368: {
                  label367: {
                     label366: {
                        String var132;
                        label365: {
                           var132 = var55;
                           if (var67.startsWith("#EXT-X-TARGETDURATION")) {
                              var30 = 1000000L * (long)parseIntAttr(var67, REGEX_TARGET_DURATION);
                           } else {
                              if (var67.startsWith("#EXT-X-MEDIA-SEQUENCE")) {
                                 var20 = parseLongAttr(var67, REGEX_MEDIA_SEQUENCE);
                                 var55 = var55;
                                 var36 = var20;
                                 break label368;
                              }

                              if (var67.startsWith("#EXT-X-VERSION")) {
                                 var6 = parseIntAttr(var67, REGEX_VERSION);
                              } else {
                                 if (var67.startsWith("#EXT-X-DEFINE")) {
                                    String var122 = parseOptionalStringAttr(var67, REGEX_IMPORT, var65);
                                    if (var122 != null) {
                                       var55 = var56.variableDefinitions.get(var122);
                                       if (var55 != null) {
                                          var65.put(var122, var55);
                                       }
                                    } else {
                                       var65.put(parseStringAttr(var67, REGEX_NAME, var65), parseStringAttr(var67, REGEX_VALUE, var65));
                                    }
                                    break label366;
                                 }

                                 if (!var67.startsWith("#EXTINF")) {
                                    if (!var67.startsWith("#EXT-X-SKIP")) {
                                       if (var67.startsWith("#EXT-X-KEY")) {
                                          String var109 = parseStringAttr(var67, REGEX_METHOD, var65);
                                          var55 = parseOptionalStringAttr(var67, REGEX_KEYFORMAT, "identity", var65);
                                          String var110;
                                          if ("NONE".equals(var109)) {
                                             var69.clear();
                                             var110 = null;
                                             var53 = null;
                                             var51 = var53;
                                          } else {
                                             label290: {
                                                var51 = parseOptionalStringAttr(var67, REGEX_IV, var65);
                                                String var120;
                                                if ("identity".equals(var55)) {
                                                   var120 = var52;
                                                   if ("AES-128".equals(var109)) {
                                                      var110 = parseStringAttr(var67, REGEX_URI, var65);
                                                      break label290;
                                                   }
                                                } else {
                                                   String var111;
                                                   if (var52 == null) {
                                                      var111 = parseEncryptionScheme(var109);
                                                   } else {
                                                      var111 = var52;
                                                   }

                                                   DrmInitData.SchemeData var113 = parseDrmSchemeData(var67, var55, var65);
                                                   var120 = var111;
                                                   if (var113 != null) {
                                                      var69.put(var55, var113);
                                                      var54 = null;
                                                      var53 = null;
                                                      var52 = var111;
                                                      var110 = var54;
                                                      break label290;
                                                   }
                                                }

                                                var110 = null;
                                                var52 = var120;
                                             }
                                          }

                                          var54 = var1;
                                          var55 = var110;
                                          var56 = var0;
                                          var49 = var49;
                                          continue;
                                       }

                                       int var76;
                                       long var90;
                                       if (var67.startsWith("#EXT-X-BYTERANGE")) {
                                          String[] var108 = Util.split(parseStringAttr(var67, REGEX_BYTERANGE, var65), "@");
                                          long var98 = Long.parseLong(var108[0]);
                                          var90 = var32;
                                          var22 = var98;
                                          var76 = var5;
                                          if (var108.length > 1) {
                                             var18 = Long.parseLong(var108[1]);
                                             var76 = var5;
                                             var22 = var98;
                                             var90 = var32;
                                          }
                                       } else {
                                          if (var67.startsWith("#EXT-X-DISCONTINUITY-SEQUENCE")) {
                                             var7 = Integer.parseInt(var67.substring(var67.indexOf(58) + 1));
                                             var14 = true;
                                             break label367;
                                          }

                                          if (var67.equals("#EXT-X-DISCONTINUITY")) {
                                             var76 = var5 + 1;
                                             var90 = var32;
                                          } else {
                                             label336:
                                             if (var67.startsWith("#EXT-X-PROGRAM-DATE-TIME")) {
                                                if (var32 == 0L) {
                                                   var90 = Util.msToUs(Util.parseXsDateTime(var67.substring(var67.indexOf(58) + 1))) - var28;
                                                   var76 = var5;
                                                   break label336;
                                                }
                                             } else {
                                                if (var67.equals("#EXT-X-GAP")) {
                                                   var11 = true;
                                                   break label367;
                                                }

                                                if (var67.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
                                                   var12 = true;
                                                   break label367;
                                                }

                                                if (var67.equals("#EXT-X-ENDLIST")) {
                                                   var13 = true;
                                                   break label367;
                                                }

                                                if (var67.startsWith("#EXT-X-RENDITION-REPORT")) {
                                                   var90 = parseOptionalLongAttr(var67, REGEX_LAST_MSN, -1L);
                                                   var76 = parseOptionalIntAttr(var67, REGEX_LAST_PART, -1);
                                                   var63.add(
                                                      new HlsMediaPlaylist.RenditionReport(
                                                         Uri.parse(UriUtil.resolve(var3, parseStringAttr(var67, REGEX_URI, var65))), var90, var76
                                                      )
                                                   );
                                                } else if (!var67.startsWith("#EXT-X-PRELOAD-HINT")) {
                                                   if (var67.startsWith("#EXT-X-PART")) {
                                                      String var130 = getSegmentEncryptionIV(var20, var55, var51);
                                                      String var119 = parseStringAttr(var67, REGEX_URI, var65);
                                                      long var46 = (long)(parseDoubleAttr(var67, REGEX_ATTR_DURATION) * 1000000.0);
                                                      boolean var86 = parseOptionalBooleanAttribute(var67, REGEX_INDEPENDENT, false);
                                                      boolean var80;
                                                      if (var12 && var64.isEmpty()) {
                                                         var80 = true;
                                                      } else {
                                                         var80 = false;
                                                      }

                                                      boolean var17 = parseOptionalBooleanAttribute(var67, REGEX_GAP, false);
                                                      String var105 = parseOptionalStringAttr(var67, REGEX_ATTR_BYTERANGE, var65);
                                                      long var97;
                                                      if (var105 != null) {
                                                         String[] var106 = Util.split(var105, "@");
                                                         var90 = Long.parseLong(var106[0]);
                                                         int var83 = var106.length;
                                                         var97 = var90;
                                                         if (var83 > 1) {
                                                            var34 = Long.parseLong(var106[1]);
                                                            var97 = var90;
                                                         }
                                                      } else {
                                                         var97 = -1L;
                                                      }

                                                      long var137;
                                                      int var84 = (var137 = var97 - -1L) == 0L ? 0 : (var137 < 0L ? -1 : 1);
                                                      var90 = var34;
                                                      if (!var84) {
                                                         var90 = 0L;
                                                      }

                                                      DrmInitData var135 = var60;
                                                      DrmInitData var125 = var53;
                                                      if (var53 == null) {
                                                         var135 = var60;
                                                         var125 = var53;
                                                         if (!var69.isEmpty()) {
                                                            DrmInitData.SchemeData[] var116 = var69.values().toArray(new DrmInitData.SchemeData[0]);
                                                            var125 = new DrmInitData(var52, var116);
                                                            DrmInitData var107 = var60;
                                                            if (var60 == null) {
                                                               var107 = getPlaylistProtectionSchemes(var52, var116);
                                                            }

                                                            var135 = var107;
                                                         }
                                                      }

                                                      var64.add(
                                                         new HlsMediaPlaylist.Part(
                                                            var119, var58, var46, var5, var24, var125, var55, var130, var90, var97, var17, var86 | var80, false
                                                         )
                                                      );
                                                      var24 += var46;
                                                      var34 = var90;
                                                      if (var84) {
                                                         var34 = var90 + var97;
                                                      }

                                                      var56 = var0;
                                                      var54 = var1;
                                                      var49 = var49;
                                                      var60 = var135;
                                                      var53 = var125;
                                                      var55 = var55;
                                                      continue;
                                                   }

                                                   if (!var67.startsWith("#")) {
                                                      String var129 = getSegmentEncryptionIV(var20, var55, var51);
                                                      var90 = var20 + 1L;
                                                      var67 = replaceVariableReferences(var67, var65);
                                                      HlsMediaPlaylist.Segment var103 = (HlsMediaPlaylist.Segment)var68.get(var67);
                                                      long var138;
                                                      var76 = (var138 = var22 - -1L) == 0L ? 0 : (var138 < 0L ? -1 : 1);
                                                      HlsMediaPlaylist.Segment var118;
                                                      if (!var76) {
                                                         var18 = 0L;
                                                         var118 = var103;
                                                      } else {
                                                         var118 = var103;
                                                         if (var9) {
                                                            var118 = var103;
                                                            if (var58 == null) {
                                                               var118 = var103;
                                                               if (var103 == null) {
                                                                  var118 = new HlsMediaPlaylist.Segment(var67, 0L, var18, null, null);
                                                                  var68.put(var67, var118);
                                                               }
                                                            }
                                                         }
                                                      }

                                                      DrmInitData var104;
                                                      if (var53 == null && !var69.isEmpty()) {
                                                         DrmInitData.SchemeData[] var70 = var69.values().toArray(new DrmInitData.SchemeData[0]);
                                                         DrmInitData var124 = new DrmInitData(var52, var70);
                                                         var104 = var124;
                                                         var53 = var60;
                                                         if (var60 == null) {
                                                            var53 = getPlaylistProtectionSchemes(var52, var70);
                                                            var104 = var124;
                                                         }
                                                      } else {
                                                         var104 = var53;
                                                         var53 = var60;
                                                      }

                                                      if (var58 != null) {
                                                         var118 = var58;
                                                      }

                                                      var49.add(
                                                         new HlsMediaPlaylist.Segment(
                                                            var67, var118, var59, var26, var5, var28, var104, var55, var129, var18, var22, var11, var64
                                                         )
                                                      );
                                                      var24 = var28 + var26;
                                                      var64 = new ArrayList();
                                                      var20 = var18;
                                                      if (var76) {
                                                         var20 = var18 + var22;
                                                      }

                                                      var18 = var20;
                                                      var56 = var0;
                                                      var54 = var1;
                                                      var55 = var55;
                                                      var26 = 0L;
                                                      var28 = var24;
                                                      var59 = var50;
                                                      var11 = false;
                                                      var22 = -1L;
                                                      var20 = var90;
                                                      var50 = var50;
                                                      var49 = var49;
                                                      var60 = var53;
                                                      var53 = var104;
                                                      continue;
                                                   }
                                                } else if (var61 == null && "PART".equals(parseStringAttr(var67, REGEX_PRELOAD_HINT_TYPE, var65))) {
                                                   String var117 = parseStringAttr(var67, REGEX_URI, var65);
                                                   var90 = parseOptionalLongAttr(var67, REGEX_BYTERANGE_START, -1L);
                                                   long var96 = parseOptionalLongAttr(var67, REGEX_BYTERANGE_LENGTH, -1L);
                                                   var55 = getSegmentEncryptionIV(var20, var55, var51);
                                                   if (var53 == null && !var69.isEmpty()) {
                                                      DrmInitData.SchemeData[] var128 = var69.values().toArray(new DrmInitData.SchemeData[0]);
                                                      var53 = new DrmInitData(var52, var128);
                                                      DrmInitData var102 = var60;
                                                      if (var60 == null) {
                                                         var102 = getPlaylistProtectionSchemes(var52, var128);
                                                      }

                                                      var60 = var102;
                                                   }

                                                   long var139;
                                                   var76 = (var139 = var90 - -1L) == 0L ? 0 : (var139 < 0L ? -1 : 1);
                                                   if (!var76 || var96 != -1L) {
                                                      if (!var76) {
                                                         var90 = 0L;
                                                      }

                                                      var61 = new HlsMediaPlaylist.Part(
                                                         var117, var58, 0L, var5, var24, var53, var55, var55, var90, var96, false, false, true
                                                      );
                                                   }

                                                   var56 = var0;
                                                   var54 = var1;
                                                   var55 = var55;
                                                   var49 = var49;
                                                   continue;
                                                }
                                             }
                                             break label366;
                                          }
                                       }

                                       var32 = var90;
                                       var5 = var76;
                                       break label367;
                                    }

                                    int var10 = parseIntAttr(var67, REGEX_SKIPPED_SEGMENTS);
                                    boolean var16;
                                    if (var54 != null && var49.isEmpty()) {
                                       var16 = true;
                                    } else {
                                       var16 = false;
                                    }

                                    Assertions.checkState(var16);
                                    int var75 = (int)(var36 - ((HlsMediaPlaylist)Util.castNonNull(var1)).mediaSequence);
                                    var10 += var75;
                                    if (var75 < 0 || var10 > var54.segments.size()) {
                                       throw new HlsPlaylistParser.DeltaUpdateException();
                                    }

                                    for (var101 = var51; var75 < var10; var28 = var24) {
                                       HlsMediaPlaylist.Segment var114 = var54.segments.get(var75);
                                       var51 = var114;
                                       if (var36 != var54.mediaSequence) {
                                          var51 = var114.copyWith(var28, var54.discontinuitySequence - var7 + var114.relativeDiscontinuitySequence);
                                       }

                                       var99.add(var51);
                                       var24 = var28 + var51.durationUs;
                                       if (var51.byteRangeLength != -1L) {
                                          var18 = var51.byteRangeOffset + var51.byteRangeLength;
                                       }

                                       var5 = var51.relativeDiscontinuitySequence;
                                       var58 = var51.initializationSegment;
                                       var53 = var51.drmInitData;
                                       var132 = var51.fullSegmentEncryptionKeyUri;
                                       if (var51.encryptionIV == null || !var51.encryptionIV.equals(Long.toHexString(var20))) {
                                          var101 = var51.encryptionIV;
                                       }

                                       var20++;
                                       var75++;
                                       var54 = var1;
                                    }

                                    var56 = var0;
                                    var54 = var1;
                                    break label365;
                                 }

                                 var26 = parseTimeSecondsToUs(var67, REGEX_MEDIA_DURATION);
                                 var59 = parseOptionalStringAttr(var67, REGEX_MEDIA_TITLE, var50, var65);
                              }
                           }

                           var101 = var51;
                        }

                        var55 = var132;
                        var51 = (HlsMediaPlaylist.Segment)var101;
                        break label368;
                     }

                     var55 = var55;
                     var56 = var0;
                     var54 = var1;
                     continue;
                  }

                  var54 = var1;
                  var56 = var0;
                  var49 = var49;
                  continue;
               }

               var49 = var99;
            } else {
               String var100 = parseStringAttr(var67, REGEX_URI, var65);
               String var57 = parseOptionalStringAttr(var67, REGEX_ATTR_BYTERANGE, var65);
               long var38 = var18;
               if (var57 != null) {
                  String[] var131 = Util.split(var57, "@");
                  long var44 = Long.parseLong(var131[0]);
                  var38 = var18;
                  var22 = var44;
                  if (var131.length > 1) {
                     var38 = Long.parseLong(var131[1]);
                     var22 = var44;
                  }
               }

               long var136;
               int var8 = (var136 = var22 - -1L) == 0L ? 0 : (var136 < 0L ? -1 : 1);
               if (!var8) {
                  var38 = 0L;
               }

               if (var55 != null && var51 == null) {
                  throw ParserException.createForMalformedManifest(
                     "The encryption IV attribute must be present when an initialization segment is encrypted with METHOD=AES-128.", null
                  );
               }

               var58 = new HlsMediaPlaylist.Segment(var100, var38, var22, var55, var51);
               var18 = var38;
               if (var8) {
                  var18 = var38 + var22;
               }

               var22 = -1L;
               var49 = var49;
            }
         } else {
            var42 = (long)(parseDoubleAttr(var67, REGEX_TIME_OFFSET) * 1000000.0);
            var15 = parseOptionalBooleanAttribute(var67, REGEX_PRECISE, false);
         }
      }

      HashMap var72 = new HashMap();

      for (int var74 = 0; var74 < var63.size(); var74++) {
         HlsMediaPlaylist.RenditionReport var73 = (HlsMediaPlaylist.RenditionReport)var63.get(var74);
         var20 = var73.lastMediaSequence;
         var18 = var20;
         if (var20 == -1L) {
            var18 = var36 + (long)var49.size() - (long)var64.isEmpty();
         }

         int var81 = var73.lastPartIndex;
         if (var81 == -1 && var40 != -9223372036854775807L) {
            Object var71;
            if (var64.isEmpty()) {
               var71 = ((HlsMediaPlaylist.Segment)Iterables.getLast(var49)).parts;
            } else {
               var71 = var64;
            }

            var81 = var71.size() - 1;
         }

         var72.put(var73.playlistUri, new HlsMediaPlaylist.RenditionReport(var73.playlistUri, var18, var81));
      }

      if (var61 != null) {
         var64.add(var61);
      }

      if (var32 != 0L) {
         var11 = true;
      } else {
         var11 = false;
      }

      return new HlsMediaPlaylist(
         var4, var3, var62, var42, var15, var32, var14, var7, var36, var6, var30, var40, var12, var13, var11, var60, var49, var64, var66, var72
      );
   }

   private static HlsMultivariantPlaylist parseMultivariantPlaylist(HlsPlaylistParser.LineIterator var0, String var1) throws IOException {
      HashMap var18 = new HashMap();
      HashMap var23 = new HashMap();
      ArrayList var24 = new ArrayList();
      ArrayList var13 = new ArrayList();
      ArrayList var12 = new ArrayList();
      ArrayList var11 = new ArrayList();
      ArrayList var16 = new ArrayList();
      ArrayList var14 = new ArrayList();
      ArrayList var17 = new ArrayList();
      ArrayList var15 = new ArrayList();
      boolean var9 = false;
      int var4 = 0;

      while (true) {
         boolean var10 = var0.hasNext();
         String var19 = "application/x-mpegURL";
         if (!var10) {
            ArrayList var78 = new ArrayList();
            HashSet var61 = new HashSet();

            for (int var37 = 0; var37 < var24.size(); var37++) {
               HlsMultivariantPlaylist.Variant var70 = (HlsMultivariantPlaylist.Variant)var24.get(var37);
               if (var61.add(var70.url)) {
                  if (var70.format.metadata == null) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  Assertions.checkState(var10);
                  Metadata var45 = new Metadata(
                     new HlsTrackMetadataEntry(null, null, (List<HlsTrackMetadataEntry.VariantInfo>)Assertions.checkNotNull((ArrayList)var18.get(var70.url)))
                  );
                  var78.add(var70.copyWithFormat(var70.format.buildUpon().setMetadata(var45).build()));
               }
            }

            var61 = null;
            Object var71 = null;
            int var41 = 0;
            ArrayList var46 = var14;
            var14 = var12;
            ArrayList var56 = var11;
            Format var33 = (Format)var71;

            for (var11 = var61; var41 < var46.size(); var46 = var46) {
               var71 = (String)var46.get(var41);
               String var80 = parseStringAttr((String)var71, REGEX_GROUP_ID, var23);
               String var28 = parseStringAttr((String)var71, REGEX_NAME, var23);
               Format.Builder var76 = new Format.Builder();
               StringBuilder var63 = new StringBuilder(String.valueOf(var80).length() + 1 + String.valueOf(var28).length());
               var63.append(var80);
               var63.append(":");
               var63.append(var28);
               Format.Builder var79 = var76.setId(var63.toString())
                  .setLabel(var28)
                  .setContainerMimeType(var19)
                  .setSelectionFlags(parseSelectionFlags((String)var71))
                  .setRoleFlags(parseRoleFlags((String)var71, var23))
                  .setLanguage(parseOptionalStringAttr((String)var71, REGEX_LANGUAGE, var23));
               String var64 = parseOptionalStringAttr((String)var71, REGEX_URI, var23);
               Uri var65;
               if (var64 == null) {
                  var65 = null;
               } else {
                  var65 = UriUtil.resolveToUri(var1, var64);
               }

               Metadata var29;
               byte var38;
               label162: {
                  var29 = new Metadata(new HlsTrackMetadataEntry(var80, var28, Collections.emptyList()));
                  String var47 = parseStringAttr((String)var71, REGEX_TYPE, var23);
                  var47.hashCode();
                  switch (var47.hashCode()) {
                     case -959297733:
                        if (var47.equals("SUBTITLES")) {
                           var38 = 0;
                           break label162;
                        }
                        break;
                     case -333210994:
                        if (var47.equals("CLOSED-CAPTIONS")) {
                           var38 = 1;
                           break label162;
                        }
                        break;
                     case 62628790:
                        if (var47.equals("AUDIO")) {
                           var38 = 2;
                           break label162;
                        }
                        break;
                     case 81665115:
                        if (var47.equals("VIDEO")) {
                           var38 = 3;
                           break label162;
                        }
                  }

                  var38 = -1;
               }

               label153: {
                  Object var52;
                  switch (var38) {
                     case 0:
                        HlsMultivariantPlaylist.Variant var34 = getVariantWithSubtitleGroup(var24, var80);
                        String var36;
                        if (var34 != null) {
                           String var35 = Util.getCodecsOfType(var34.format.codecs, 3);
                           var79.setCodecs(var35);
                           var36 = MimeTypes.getMediaMimeType(var35);
                        } else {
                           var36 = null;
                        }

                        var71 = var36;
                        if (var36 == null) {
                           var71 = "text/vtt";
                        }

                        var79.setSampleMimeType((String)var71).setMetadata(var29);
                        if (var65 != null) {
                           var56.add(new HlsMultivariantPlaylist.Rendition(var65, var79.build(), var80, var28));
                           var33 = var33;
                        } else {
                           Log.w("HlsPlaylistParser", "EXT-X-MEDIA tag with missing mandatory URI attribute: skipping");
                           var33 = var33;
                        }
                        break label153;
                     case 1:
                        String var53 = parseStringAttr((String)var71, REGEX_INSTREAM_ID, var23);
                        String var66;
                        if (var53.startsWith("CC")) {
                           var38 = Integer.parseInt(var53.substring(2));
                           var66 = "application/cea-608";
                        } else {
                           var38 = Integer.parseInt(var53.substring(7));
                           var66 = "application/cea-708";
                        }

                        var52 = var11;
                        if (var11 == null) {
                           var52 = new ArrayList();
                        }

                        var79.setSampleMimeType(var66).setAccessibilityChannel(var38);
                        var52.add(var79.build());
                        break;
                     case 2:
                        HlsMultivariantPlaylist.Variant var30 = getVariantWithAudioGroup(var24, var80);
                        String var51;
                        if (var30 != null) {
                           var51 = Util.getCodecsOfType(var30.format.codecs, 1);
                           var79.setCodecs(var51);
                           var51 = MimeTypes.getMediaMimeType(var51);
                        } else {
                           var51 = null;
                        }

                        String var31 = parseOptionalStringAttr((String)var71, REGEX_CHANNELS, var23);
                        if (var31 != null) {
                           var79.setChannelCount(Integer.parseInt(Util.splitAtFirst(var31, "/")[0]));
                           var71 = var51;
                           if ("audio/eac3".equals(var51)) {
                              var71 = var51;
                              if (var31.endsWith("/JOC")) {
                                 var79.setCodecs("ec+3");
                                 var71 = "audio/eac3-joc";
                              }
                           }
                        } else {
                           var71 = var51;
                        }

                        var79.setSampleMimeType((String)var71);
                        if (var65 != null) {
                           var79.setMetadata(var29);
                           var14.add(new HlsMultivariantPlaylist.Rendition(var65, var79.build(), var80, var28));
                           var52 = var11;
                        } else {
                           var52 = var11;
                           if (var30 != null) {
                              var33 = var79.build();
                              var52 = var11;
                           }
                        }
                        break;
                     case 3:
                        HlsMultivariantPlaylist.Variant var48 = getVariantWithVideoGroup(var24, var80);
                        if (var48 != null) {
                           var71 = var48.format;
                           String var49 = Util.getCodecsOfType(((Format)var71).codecs, 2);
                           var79.setCodecs(var49)
                              .setSampleMimeType(MimeTypes.getMediaMimeType(var49))
                              .setWidth(((Format)var71).width)
                              .setHeight(((Format)var71).height)
                              .setFrameRate(((Format)var71).frameRate);
                        }

                        if (var65 != null) {
                           var79.setMetadata(var29);
                           var13.add(new HlsMultivariantPlaylist.Rendition(var65, var79.build(), var80, var28));
                        }
                     default:
                        break label153;
                  }

                  var11 = (ArrayList)var52;
               }

               var41++;
            }

            if (var4) {
               var11 = Collections.emptyList();
            }

            return new HlsMultivariantPlaylist(var1, var15, var78, var13, var14, var56, var16, var33, var11, var9, var23, var17);
         }

         var19 = var0.next();
         if (var19.startsWith("#EXT")) {
            var15.add(var19);
         }

         var10 = var19.startsWith("#EXT-X-I-FRAME-STREAM-INF");
         if (var19.startsWith("#EXT-X-DEFINE")) {
            var23.put(parseStringAttr(var19, REGEX_NAME, var23), parseStringAttr(var19, REGEX_VALUE, var23));
         } else if (var19.equals("#EXT-X-INDEPENDENT-SEGMENTS")) {
            var9 = true;
         } else if (var19.startsWith("#EXT-X-MEDIA")) {
            var14.add(var19);
         } else if (var19.startsWith("#EXT-X-SESSION-KEY")) {
            DrmInitData.SchemeData var60 = parseDrmSchemeData(var19, parseOptionalStringAttr(var19, REGEX_KEYFORMAT, "identity", var23), var23);
            if (var60 != null) {
               var17.add(new DrmInitData(parseEncryptionScheme(parseStringAttr(var19, REGEX_METHOD, var23)), var60));
            }
         } else if (var19.startsWith("#EXT-X-STREAM-INF") || var10) {
            boolean var6 = (boolean)(var4 | var19.contains("CLOSED-CAPTIONS=NONE"));
            short var5;
            if (var10) {
               var5 = 16384;
            } else {
               var5 = 0;
            }

            int var7 = parseIntAttr(var19, REGEX_BANDWIDTH);
            int var8 = parseOptionalIntAttr(var19, REGEX_AVERAGE_BANDWIDTH, -1);
            String var20 = parseOptionalStringAttr(var19, REGEX_CODECS, var23);
            String var21 = parseOptionalStringAttr(var19, REGEX_RESOLUTION, var23);
            int var3;
            if (var21 != null) {
               String[] var67 = Util.split(var21, "x");
               var3 = Integer.parseInt(var67[0]);
               var4 = Integer.parseInt(var67[1]);
               if (var3 <= 0 || var4 <= 0) {
                  var4 = -1;
                  var3 = -1;
               }
            } else {
               var3 = -1;
               var4 = -1;
            }

            var21 = parseOptionalStringAttr(var19, REGEX_FRAME_RATE, var23);
            float var2;
            if (var21 != null) {
               var2 = Float.parseFloat(var21);
            } else {
               var2 = -1.0F;
            }

            String var22 = parseOptionalStringAttr(var19, REGEX_VIDEO, var23);
            String var25 = parseOptionalStringAttr(var19, REGEX_AUDIO, var23);
            String var26 = parseOptionalStringAttr(var19, REGEX_SUBTITLES, var23);
            String var27 = parseOptionalStringAttr(var19, REGEX_CLOSED_CAPTIONS, var23);
            Uri var58;
            if (var10) {
               var58 = UriUtil.resolveToUri(var1, parseStringAttr(var19, REGEX_URI, var23));
            } else {
               if (!var0.hasNext()) {
                  throw ParserException.createForMalformedManifest("#EXT-X-STREAM-INF must be followed by another line", null);
               }

               var58 = UriUtil.resolveToUri(var1, replaceVariableReferences(var0.next(), var23));
            }

            var24.add(
               new HlsMultivariantPlaylist.Variant(
                  var58,
                  new Format.Builder()
                     .setId(var24.size())
                     .setContainerMimeType("application/x-mpegURL")
                     .setCodecs(var20)
                     .setAverageBitrate(var8)
                     .setPeakBitrate(var7)
                     .setWidth(var3)
                     .setHeight(var4)
                     .setFrameRate(var2)
                     .setRoleFlags(var5)
                     .build(),
                  var22,
                  var25,
                  var26,
                  var27
               )
            );
            ArrayList var69 = (ArrayList)var18.get(var58);
            ArrayList var59 = var69;
            if (var69 == null) {
               var59 = new ArrayList();
               var18.put(var58, var59);
            }

            var59.add(new HlsTrackMetadataEntry.VariantInfo(var8, var7, var22, var25, var26, var27));
            var4 = var6;
         }
      }
   }

   private static boolean parseOptionalBooleanAttribute(String var0, Pattern var1, boolean var2) {
      Matcher var3 = var1.matcher(var0);
      return var3.find() ? "YES".equals(var3.group(1)) : var2;
   }

   private static double parseOptionalDoubleAttr(String var0, Pattern var1, double var2) {
      Matcher var4 = var1.matcher(var0);
      return var4.find() ? Double.parseDouble((String)Assertions.checkNotNull(var4.group(1))) : var2;
   }

   private static int parseOptionalIntAttr(String var0, Pattern var1, int var2) {
      Matcher var3 = var1.matcher(var0);
      return var3.find() ? Integer.parseInt((String)Assertions.checkNotNull(var3.group(1))) : var2;
   }

   private static long parseOptionalLongAttr(String var0, Pattern var1, long var2) {
      Matcher var4 = var1.matcher(var0);
      return var4.find() ? Long.parseLong((String)Assertions.checkNotNull(var4.group(1))) : var2;
   }

   private static String parseOptionalStringAttr(String var0, Pattern var1, String var2, Map<String, String> var3) {
      Matcher var4 = var1.matcher(var0);
      if (var4.find()) {
         var2 = (String)Assertions.checkNotNull(var4.group(1));
      }

      var0 = var2;
      if (!var3.isEmpty()) {
         if (var2 == null) {
            var0 = var2;
         } else {
            var0 = replaceVariableReferences(var2, var3);
         }
      }

      return var0;
   }

   private static String parseOptionalStringAttr(String var0, Pattern var1, Map<String, String> var2) {
      return parseOptionalStringAttr(var0, var1, null, var2);
   }

   private static int parseRoleFlags(String var0, Map<String, String> var1) {
      var0 = parseOptionalStringAttr(var0, REGEX_CHARACTERISTICS, var1);
      boolean var4 = TextUtils.isEmpty(var0);
      int var3 = 0;
      if (var4) {
         return 0;
      } else {
         String[] var6 = Util.split(var0, ",");
         if (Util.contains(var6, "public.accessibility.describes-video")) {
            var3 = 512;
         }

         int var2 = var3;
         if (Util.contains(var6, "public.accessibility.transcribes-spoken-dialog")) {
            var2 = var3 | 4096;
         }

         var3 = var2;
         if (Util.contains(var6, "public.accessibility.describes-music-and-sound")) {
            var3 = var2 | 1024;
         }

         var2 = var3;
         if (Util.contains(var6, "public.easy-to-read")) {
            var2 = var3 | 8192;
         }

         return var2;
      }
   }

   private static int parseSelectionFlags(String var0) {
      int var2 = parseOptionalBooleanAttribute(var0, REGEX_DEFAULT, false);
      int var1 = var2;
      if (parseOptionalBooleanAttribute(var0, REGEX_FORCED, false)) {
         var1 = var2 | 2;
      }

      var2 = var1;
      if (parseOptionalBooleanAttribute(var0, REGEX_AUTOSELECT, false)) {
         var2 = var1 | 4;
      }

      return var2;
   }

   private static HlsMediaPlaylist.ServerControl parseServerControl(String var0) {
      double var1 = parseOptionalDoubleAttr(var0, REGEX_CAN_SKIP_UNTIL, -9.223372E18F);
      long var7 = -9223372036854775807L;
      long var3;
      if (var1 == -9.223372E18F) {
         var3 = -9223372036854775807L;
      } else {
         var3 = (long)(var1 * 1000000.0);
      }

      boolean var9 = parseOptionalBooleanAttribute(var0, REGEX_CAN_SKIP_DATE_RANGES, false);
      var1 = parseOptionalDoubleAttr(var0, REGEX_HOLD_BACK, -9.223372E18F);
      long var5;
      if (var1 == -9.223372E18F) {
         var5 = -9223372036854775807L;
      } else {
         var5 = (long)(var1 * 1000000.0);
      }

      var1 = parseOptionalDoubleAttr(var0, REGEX_PART_HOLD_BACK, -9.223372E18F);
      if (var1 != -9.223372E18F) {
         var7 = (long)(var1 * 1000000.0);
      }

      return new HlsMediaPlaylist.ServerControl(var3, var9, var5, var7, parseOptionalBooleanAttribute(var0, REGEX_CAN_BLOCK_RELOAD, false));
   }

   private static String parseStringAttr(String var0, Pattern var1, Map<String, String> var2) throws ParserException {
      String var4 = parseOptionalStringAttr(var0, var1, var2);
      if (var4 != null) {
         return var4;
      } else {
         String var5 = var1.pattern();
         StringBuilder var3 = new StringBuilder(String.valueOf(var5).length() + 19 + String.valueOf(var0).length());
         var3.append("Couldn't match ");
         var3.append(var5);
         var3.append(" in ");
         var3.append(var0);
         throw ParserException.createForMalformedManifest(var3.toString(), null);
      }
   }

   private static long parseTimeSecondsToUs(String var0, Pattern var1) throws ParserException {
      return new BigDecimal(parseStringAttr(var0, var1, Collections.emptyMap())).multiply(new BigDecimal(1000000L)).longValue();
   }

   private static String replaceVariableReferences(String var0, Map<String, String> var1) {
      Matcher var2 = REGEX_VARIABLE_REFERENCE.matcher(var0);
      StringBuffer var4 = new StringBuffer();

      while (var2.find()) {
         String var3 = var2.group(1);
         if (var1.containsKey(var3)) {
            var2.appendReplacement(var4, Matcher.quoteReplacement((String)var1.get(var3)));
         }
      }

      var2.appendTail(var4);
      return var4.toString();
   }

   private static int skipIgnorableWhitespace(BufferedReader var0, boolean var1, int var2) throws IOException {
      while (var2 != -1 && Character.isWhitespace(var2) && (var1 || !Util.isLinebreak(var2))) {
         var2 = var0.read();
      }

      return var2;
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public HlsPlaylist parse(Uri var1, InputStream var2) throws IOException {
      BufferedReader var82 = new BufferedReader(new InputStreamReader(var2));
      ArrayDeque var3 = new ArrayDeque();

      label601: {
         Throwable var10000;
         label600: {
            label605: {
               try {
                  if (!checkPlaylistHeader(var82)) {
                     break label605;
                  }
               } catch (Throwable var78) {
                  var10000 = var78;
                  boolean var10001 = false;
                  break label600;
               }

               String var83;
               while (true) {
                  while (true) {
                     try {
                        var83 = var82.readLine();
                     } catch (Throwable var74) {
                        var10000 = var74;
                        boolean var86 = false;
                        break label600;
                     }

                     if (var83 == null) {
                        Util.closeQuietly(var82);
                        throw ParserException.createForMalformedManifest("Failed to parse the playlist, could not identify any tags.", null);
                     }

                     try {
                        var83 = var83.trim();
                        if (!var83.isEmpty()) {
                           break;
                        }
                     } catch (Throwable var76) {
                        var10000 = var76;
                        boolean var87 = false;
                        break label600;
                     }
                  }

                  try {
                     if (var83.startsWith("#EXT-X-STREAM-INF")) {
                        var3.add(var83);
                        HlsPlaylistParser.LineIterator var85 = new HlsPlaylistParser.LineIterator(var3, var82);
                        var80 = parseMultivariantPlaylist(var85, var1.toString());
                        break label601;
                     }
                  } catch (Throwable var73) {
                     var10000 = var73;
                     boolean var88 = false;
                     break label600;
                  }

                  try {
                     if (var83.startsWith("#EXT-X-TARGETDURATION")
                        || var83.startsWith("#EXT-X-MEDIA-SEQUENCE")
                        || var83.startsWith("#EXTINF")
                        || var83.startsWith("#EXT-X-KEY")
                        || var83.startsWith("#EXT-X-BYTERANGE")
                        || var83.equals("#EXT-X-DISCONTINUITY")
                        || var83.equals("#EXT-X-DISCONTINUITY-SEQUENCE")
                        || var83.equals("#EXT-X-ENDLIST")) {
                        break;
                     }
                  } catch (Throwable var77) {
                     var10000 = var77;
                     boolean var89 = false;
                     break label600;
                  }

                  try {
                     var3.add(var83);
                  } catch (Throwable var75) {
                     var10000 = var75;
                     boolean var90 = false;
                     break label600;
                  }
               }

               try {
                  var3.add(var83);
                  HlsMultivariantPlaylist var84 = this.multivariantPlaylist;
                  HlsMediaPlaylist var5 = this.previousMediaPlaylist;
                  HlsPlaylistParser.LineIterator var6 = new HlsPlaylistParser.LineIterator(var3, var82);
                  var79 = parseMediaPlaylist(var84, var5, var6, var1.toString());
               } catch (Throwable var71) {
                  var10000 = var71;
                  boolean var91 = false;
                  break label600;
               }

               Util.closeQuietly(var82);
               return var79;
            }

            label556:
            try {
               throw ParserException.createForMalformedManifest("Input does not start with the #EXTM3U header.", null);
            } catch (Throwable var72) {
               var10000 = var72;
               boolean var92 = false;
               break label556;
            }
         }

         Throwable var81 = var10000;
         Util.closeQuietly(var82);
         throw var81;
      }

      Util.closeQuietly(var82);
      return var80;
   }

   public static final class DeltaUpdateException extends IOException {
   }

   private static class LineIterator {
      private final Queue<String> extraLines;
      private String next;
      private final BufferedReader reader;

      public LineIterator(Queue<String> var1, BufferedReader var2) {
         this.extraLines = var1;
         this.reader = var2;
      }

      @EnsuresNonNullIf(
         expression = {"next"},
         result = true
      )
      public boolean hasNext() throws IOException {
         if (this.next != null) {
            return true;
         } else if (!this.extraLines.isEmpty()) {
            this.next = (String)Assertions.checkNotNull(this.extraLines.poll());
            return true;
         } else {
            String var2;
            do {
               var2 = this.reader.readLine();
               this.next = var2;
               if (var2 == null) {
                  return false;
               }

               var2 = var2.trim();
               this.next = var2;
            } while (var2.isEmpty());

            return true;
         }
      }

      public String next() throws IOException {
         if (this.hasNext()) {
            String var1 = this.next;
            this.next = null;
            return var1;
         } else {
            throw new NoSuchElementException();
         }
      }
   }
}
