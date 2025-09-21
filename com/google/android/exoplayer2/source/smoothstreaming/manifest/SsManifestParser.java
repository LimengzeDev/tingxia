package com.google.android.exoplayer2.source.smoothstreaming.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.audio.AacUtil;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.CodecSpecificDataUtil;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

public class SsManifestParser implements ParsingLoadable$Parser<SsManifest> {
   private final XmlPullParserFactory xmlParserFactory;

   public SsManifestParser() {
      try {
         this.xmlParserFactory = XmlPullParserFactory.newInstance();
      } catch (XmlPullParserException var2) {
         throw new RuntimeException("Couldn't create XmlPullParserFactory instance", var2);
      }
   }

   public SsManifest parse(Uri var1, InputStream var2) throws IOException {
      try {
         XmlPullParser var3 = this.xmlParserFactory.newPullParser();
         var3.setInput(var2, null);
         SsManifestParser.SmoothStreamingMediaParser var5 = new SsManifestParser.SmoothStreamingMediaParser(null, var1.toString());
         return (SsManifest)var5.parse(var3);
      } catch (XmlPullParserException var4) {
         throw ParserException.createForMalformedManifest(null, var4);
      }
   }

   private abstract static class ElementParser {
      private final String baseUri;
      private final List<Pair<String, Object>> normalizedAttributes;
      private final SsManifestParser.ElementParser parent;
      private final String tag;

      public ElementParser(SsManifestParser.ElementParser var1, String var2, String var3) {
         this.parent = var1;
         this.baseUri = var2;
         this.tag = var3;
         this.normalizedAttributes = new LinkedList<>();
      }

      private SsManifestParser.ElementParser newChildParser(SsManifestParser.ElementParser var1, String var2, String var3) {
         if ("QualityLevel".equals(var2)) {
            return new SsManifestParser.QualityLevelParser(var1, var3);
         } else if ("Protection".equals(var2)) {
            return new SsManifestParser.ProtectionParser(var1, var3);
         } else {
            return "StreamIndex".equals(var2) ? new SsManifestParser.StreamIndexParser(var1, var3) : null;
         }
      }

      protected void addChild(Object var1) {
      }

      protected abstract Object build();

      protected final Object getNormalizedAttribute(String var1) {
         for (int var2 = 0; var2 < this.normalizedAttributes.size(); var2++) {
            Pair var3 = this.normalizedAttributes.get(var2);
            if (((String)var3.first).equals(var1)) {
               return var3.second;
            }
         }

         SsManifestParser.ElementParser var5 = this.parent;
         Object var4;
         if (var5 == null) {
            var4 = null;
         } else {
            var4 = var5.getNormalizedAttribute(var1);
         }

         return var4;
      }

      protected boolean handleChildInline(String var1) {
         return false;
      }

      public final Object parse(XmlPullParser var1) throws XmlPullParserException, IOException {
         boolean var3 = false;
         int var4 = 0;

         while (true) {
            int var2 = var1.getEventType();
            if (var2 == 1) {
               return null;
            }

            boolean var5;
            if (var2 != 2) {
               if (var2 != 3) {
                  if (var2 != 4) {
                     var5 = var3;
                     var2 = var4;
                  } else {
                     var5 = var3;
                     var2 = var4;
                     if (var3) {
                        var5 = var3;
                        var2 = var4;
                        if (var4 == 0) {
                           this.parseText(var1);
                           var5 = var3;
                           var2 = var4;
                        }
                     }
                  }
               } else {
                  var5 = var3;
                  var2 = var4;
                  if (var3) {
                     if (var4 > 0) {
                        var2 = var4 - 1;
                        var5 = var3;
                     } else {
                        String var6 = var1.getName();
                        this.parseEndTag(var1);
                        var5 = var3;
                        var2 = var4;
                        if (!this.handleChildInline(var6)) {
                           return this.build();
                        }
                     }
                  }
               }
            } else {
               String var8 = var1.getName();
               if (this.tag.equals(var8)) {
                  this.parseStartTag(var1);
                  var5 = true;
                  var2 = var4;
               } else {
                  var5 = var3;
                  var2 = var4;
                  if (var3) {
                     if (var4 > 0) {
                        var2 = var4 + 1;
                        var5 = var3;
                     } else if (this.handleChildInline(var8)) {
                        this.parseStartTag(var1);
                        var5 = var3;
                        var2 = var4;
                     } else {
                        SsManifestParser.ElementParser var9 = this.newChildParser(this, var8, this.baseUri);
                        if (var9 == null) {
                           var2 = 1;
                           var5 = var3;
                        } else {
                           this.addChild(var9.parse(var1));
                           var2 = var4;
                           var5 = var3;
                        }
                     }
                  }
               }
            }

            var1.next();
            var3 = var5;
            var4 = var2;
         }
      }

      protected final boolean parseBoolean(XmlPullParser var1, String var2, boolean var3) {
         String var4 = var1.getAttributeValue(null, var2);
         return var4 != null ? Boolean.parseBoolean(var4) : var3;
      }

      protected void parseEndTag(XmlPullParser var1) {
      }

      protected final int parseInt(XmlPullParser var1, String var2, int var3) throws ParserException {
         String var5 = var1.getAttributeValue(null, var2);
         if (var5 != null) {
            try {
               return Integer.parseInt(var5);
            } catch (NumberFormatException var4) {
               throw ParserException.createForMalformedManifest(null, var4);
            }
         } else {
            return var3;
         }
      }

      protected final long parseLong(XmlPullParser var1, String var2, long var3) throws ParserException {
         String var6 = var1.getAttributeValue(null, var2);
         if (var6 != null) {
            try {
               return Long.parseLong(var6);
            } catch (NumberFormatException var5) {
               throw ParserException.createForMalformedManifest(null, var5);
            }
         } else {
            return var3;
         }
      }

      protected final int parseRequiredInt(XmlPullParser var1, String var2) throws ParserException {
         String var5 = var1.getAttributeValue(null, var2);
         if (var5 != null) {
            try {
               return Integer.parseInt(var5);
            } catch (NumberFormatException var4) {
               throw ParserException.createForMalformedManifest(null, var4);
            }
         } else {
            throw new SsManifestParser.MissingFieldException(var2);
         }
      }

      protected final long parseRequiredLong(XmlPullParser var1, String var2) throws ParserException {
         String var6 = var1.getAttributeValue(null, var2);
         if (var6 != null) {
            try {
               return Long.parseLong(var6);
            } catch (NumberFormatException var5) {
               throw ParserException.createForMalformedManifest(null, var5);
            }
         } else {
            throw new SsManifestParser.MissingFieldException(var2);
         }
      }

      protected final String parseRequiredString(XmlPullParser var1, String var2) throws SsManifestParser.MissingFieldException {
         String var3 = var1.getAttributeValue(null, var2);
         if (var3 != null) {
            return var3;
         } else {
            throw new SsManifestParser.MissingFieldException(var2);
         }
      }

      protected void parseStartTag(XmlPullParser var1) throws ParserException {
      }

      protected void parseText(XmlPullParser var1) {
      }

      protected final void putNormalizedAttribute(String var1, Object var2) {
         this.normalizedAttributes.add(Pair.create(var1, var2));
      }
   }

   public static class MissingFieldException extends ParserException {
      public MissingFieldException(String var1) {
         var1 = String.valueOf(var1);
         if (var1.length() != 0) {
            var1 = "Missing required field: ".concat(var1);
         } else {
            var1 = new String("Missing required field: ");
         }

         super(var1, null, true, 4);
      }
   }

   private static class ProtectionParser extends SsManifestParser.ElementParser {
      private static final int INITIALIZATION_VECTOR_SIZE = 8;
      public static final String KEY_SYSTEM_ID = "SystemID";
      public static final String TAG = "Protection";
      public static final String TAG_PROTECTION_HEADER = "ProtectionHeader";
      private boolean inProtectionHeader;
      private byte[] initData;
      private UUID uuid;

      public ProtectionParser(SsManifestParser.ElementParser var1, String var2) {
         super(var1, var2, "Protection");
      }

      private static TrackEncryptionBox[] buildTrackEncryptionBoxes(byte[] var0) {
         return new TrackEncryptionBox[]{new TrackEncryptionBox(true, null, 8, getProtectionElementKeyId(var0), 0, 0, null)};
      }

      private static byte[] getProtectionElementKeyId(byte[] var0) {
         StringBuilder var2 = new StringBuilder();

         for (byte var1 = 0; var1 < var0.length; var1 += 2) {
            var2.append((char)var0[var1]);
         }

         String var3 = var2.toString();
         var0 = Base64.decode(var3.substring(var3.indexOf("<KID>") + 5, var3.indexOf("</KID>")), 0);
         swap(var0, 0, 3);
         swap(var0, 1, 2);
         swap(var0, 4, 5);
         swap(var0, 6, 7);
         return var0;
      }

      private static String stripCurlyBraces(String var0) {
         String var1 = var0;
         if (var0.charAt(0) == '{') {
            var1 = var0;
            if (var0.charAt(var0.length() - 1) == '}') {
               var1 = var0.substring(1, var0.length() - 1);
            }
         }

         return var1;
      }

      private static void swap(byte[] var0, int var1, int var2) {
         byte var3 = var0[var1];
         var0[var1] = var0[var2];
         var0[var2] = var3;
      }

      @Override
      public Object build() {
         UUID var1 = this.uuid;
         return new SsManifest.ProtectionElement(var1, PsshAtomUtil.buildPsshAtom(var1, this.initData), buildTrackEncryptionBoxes(this.initData));
      }

      @Override
      public boolean handleChildInline(String var1) {
         return "ProtectionHeader".equals(var1);
      }

      @Override
      public void parseEndTag(XmlPullParser var1) {
         if ("ProtectionHeader".equals(var1.getName())) {
            this.inProtectionHeader = false;
         }
      }

      @Override
      public void parseStartTag(XmlPullParser var1) {
         if ("ProtectionHeader".equals(var1.getName())) {
            this.inProtectionHeader = true;
            this.uuid = UUID.fromString(stripCurlyBraces(var1.getAttributeValue(null, "SystemID")));
         }
      }

      @Override
      public void parseText(XmlPullParser var1) {
         if (this.inProtectionHeader) {
            this.initData = Base64.decode(var1.getText(), 0);
         }
      }
   }

   private static class QualityLevelParser extends SsManifestParser.ElementParser {
      private static final String KEY_BITRATE = "Bitrate";
      private static final String KEY_CHANNELS = "Channels";
      private static final String KEY_CODEC_PRIVATE_DATA = "CodecPrivateData";
      private static final String KEY_FOUR_CC = "FourCC";
      private static final String KEY_INDEX = "Index";
      private static final String KEY_LANGUAGE = "Language";
      private static final String KEY_MAX_HEIGHT = "MaxHeight";
      private static final String KEY_MAX_WIDTH = "MaxWidth";
      private static final String KEY_NAME = "Name";
      private static final String KEY_SAMPLING_RATE = "SamplingRate";
      private static final String KEY_SUB_TYPE = "Subtype";
      private static final String KEY_TYPE = "Type";
      public static final String TAG = "QualityLevel";
      private Format format;

      public QualityLevelParser(SsManifestParser.ElementParser var1, String var2) {
         super(var1, var2, "QualityLevel");
      }

      private static List<byte[]> buildCodecSpecificData(String var0) {
         ArrayList var1 = new ArrayList();
         if (!TextUtils.isEmpty(var0)) {
            byte[] var2 = Util.getBytesFromHexString(var0);
            byte[][] var3 = CodecSpecificDataUtil.splitNalUnits(var2);
            if (var3 == null) {
               var1.add(var2);
            } else {
               Collections.addAll(var1, var3);
            }
         }

         return var1;
      }

      private static String fourCCToMimeType(String var0) {
         if (var0.equalsIgnoreCase("H264") || var0.equalsIgnoreCase("X264") || var0.equalsIgnoreCase("AVC1") || var0.equalsIgnoreCase("DAVC")) {
            return "video/avc";
         } else if (var0.equalsIgnoreCase("AAC") || var0.equalsIgnoreCase("AACL") || var0.equalsIgnoreCase("AACH") || var0.equalsIgnoreCase("AACP")) {
            return "audio/mp4a-latm";
         } else if (var0.equalsIgnoreCase("TTML") || var0.equalsIgnoreCase("DFXP")) {
            return "application/ttml+xml";
         } else if (var0.equalsIgnoreCase("ac-3") || var0.equalsIgnoreCase("dac3")) {
            return "audio/ac3";
         } else if (var0.equalsIgnoreCase("ec-3") || var0.equalsIgnoreCase("dec3")) {
            return "audio/eac3";
         } else if (var0.equalsIgnoreCase("dtsc")) {
            return "audio/vnd.dts";
         } else if (var0.equalsIgnoreCase("dtsh") || var0.equalsIgnoreCase("dtsl")) {
            return "audio/vnd.dts.hd";
         } else if (var0.equalsIgnoreCase("dtse")) {
            return "audio/vnd.dts.hd;profile=lbr";
         } else {
            return var0.equalsIgnoreCase("opus") ? "audio/opus" : null;
         }
      }

      @Override
      public Object build() {
         return this.format;
      }

      @Override
      public void parseStartTag(XmlPullParser var1) throws ParserException {
         Format.Builder var7 = new Format.Builder();
         String var5 = fourCCToMimeType(this.parseRequiredString(var1, "FourCC"));
         int var2 = (Integer)this.getNormalizedAttribute("Type");
         String var11;
         if (var2 == 2) {
            List var4 = buildCodecSpecificData(var1.getAttributeValue(null, "CodecPrivateData"));
            var7.setContainerMimeType("video/mp4")
               .setWidth(this.parseRequiredInt(var1, "MaxWidth"))
               .setHeight(this.parseRequiredInt(var1, "MaxHeight"))
               .setInitializationData(var4);
            var11 = var5;
         } else if (var2 == 1) {
            var11 = var5;
            if (var5 == null) {
               var11 = "audio/mp4a-latm";
            }

            var2 = this.parseRequiredInt(var1, "Channels");
            int var3 = this.parseRequiredInt(var1, "SamplingRate");
            List var6 = buildCodecSpecificData(var1.getAttributeValue(null, "CodecPrivateData"));
            List var13 = var6;
            if (var6.isEmpty()) {
               var13 = var6;
               if ("audio/mp4a-latm".equals(var11)) {
                  var13 = Collections.singletonList(AacUtil.buildAacLcAudioSpecificConfig(var3, var2));
               }
            }

            var7.setContainerMimeType("audio/mp4").setChannelCount(var2).setSampleRate(var3).setInitializationData(var13);
         } else if (var2 == 3) {
            byte var10 = 0;
            var11 = (String)this.getNormalizedAttribute("Subtype");
            short var9 = var10;
            if (var11 != null) {
               var11.hashCode();
               if (!var11.equals("CAPT")) {
                  if (!var11.equals("DESC")) {
                     var9 = var10;
                  } else {
                     var9 = 1024;
                  }
               } else {
                  var9 = 64;
               }
            }

            var7.setContainerMimeType("application/mp4").setRoleFlags(var9);
            var11 = var5;
         } else {
            var7.setContainerMimeType("application/mp4");
            var11 = var5;
         }

         this.format = var7.setId(var1.getAttributeValue(null, "Index"))
            .setLabel((String)this.getNormalizedAttribute("Name"))
            .setSampleMimeType(var11)
            .setAverageBitrate(this.parseRequiredInt(var1, "Bitrate"))
            .setLanguage((String)this.getNormalizedAttribute("Language"))
            .build();
      }
   }

   private static class SmoothStreamingMediaParser extends SsManifestParser.ElementParser {
      private static final String KEY_DURATION = "Duration";
      private static final String KEY_DVR_WINDOW_LENGTH = "DVRWindowLength";
      private static final String KEY_IS_LIVE = "IsLive";
      private static final String KEY_LOOKAHEAD_COUNT = "LookaheadCount";
      private static final String KEY_MAJOR_VERSION = "MajorVersion";
      private static final String KEY_MINOR_VERSION = "MinorVersion";
      private static final String KEY_TIME_SCALE = "TimeScale";
      public static final String TAG = "SmoothStreamingMedia";
      private long duration;
      private long dvrWindowLength;
      private boolean isLive;
      private int lookAheadCount = -1;
      private int majorVersion;
      private int minorVersion;
      private SsManifest.ProtectionElement protectionElement = null;
      private final List<SsManifest.StreamElement> streamElements = new LinkedList<>();
      private long timescale;

      public SmoothStreamingMediaParser(SsManifestParser.ElementParser var1, String var2) {
         super(var1, var2, "SmoothStreamingMedia");
      }

      @Override
      public void addChild(Object var1) {
         if (var1 instanceof SsManifest.StreamElement) {
            this.streamElements.add((SsManifest.StreamElement)var1);
         } else if (var1 instanceof SsManifest.ProtectionElement) {
            boolean var2;
            if (this.protectionElement == null) {
               var2 = true;
            } else {
               var2 = false;
            }

            Assertions.checkState(var2);
            this.protectionElement = (SsManifest.ProtectionElement)var1;
         }
      }

      @Override
      public Object build() {
         int var3 = this.streamElements.size();
         SsManifest.StreamElement[] var5 = new SsManifest.StreamElement[var3];
         this.streamElements.toArray(var5);
         if (this.protectionElement != null) {
            DrmInitData var4 = new DrmInitData(new DrmInitData.SchemeData(this.protectionElement.uuid, "video/mp4", this.protectionElement.data));

            for (int var1 = 0; var1 < var3; var1++) {
               SsManifest.StreamElement var6 = var5[var1];
               int var2 = var6.type;
               if (var2 == 2 || var2 == 1) {
                  Format[] var8 = var6.formats;

                  for (int var7 = 0; var7 < var8.length; var7++) {
                     var8[var7] = var8[var7].buildUpon().setDrmInitData(var4).build();
                  }
               }
            }
         }

         return new SsManifest(
            this.majorVersion,
            this.minorVersion,
            this.timescale,
            this.duration,
            this.dvrWindowLength,
            this.lookAheadCount,
            this.isLive,
            this.protectionElement,
            var5
         );
      }

      @Override
      public void parseStartTag(XmlPullParser var1) throws ParserException {
         this.majorVersion = this.parseRequiredInt(var1, "MajorVersion");
         this.minorVersion = this.parseRequiredInt(var1, "MinorVersion");
         this.timescale = this.parseLong(var1, "TimeScale", 10000000L);
         this.duration = this.parseRequiredLong(var1, "Duration");
         this.dvrWindowLength = this.parseLong(var1, "DVRWindowLength", 0L);
         this.lookAheadCount = this.parseInt(var1, "LookaheadCount", -1);
         this.isLive = this.parseBoolean(var1, "IsLive", false);
         this.putNormalizedAttribute("TimeScale", Long.valueOf(this.timescale));
      }
   }

   private static class StreamIndexParser extends SsManifestParser.ElementParser {
      private static final String KEY_DISPLAY_HEIGHT = "DisplayHeight";
      private static final String KEY_DISPLAY_WIDTH = "DisplayWidth";
      private static final String KEY_FRAGMENT_DURATION = "d";
      private static final String KEY_FRAGMENT_REPEAT_COUNT = "r";
      private static final String KEY_FRAGMENT_START_TIME = "t";
      private static final String KEY_LANGUAGE = "Language";
      private static final String KEY_MAX_HEIGHT = "MaxHeight";
      private static final String KEY_MAX_WIDTH = "MaxWidth";
      private static final String KEY_NAME = "Name";
      private static final String KEY_SUB_TYPE = "Subtype";
      private static final String KEY_TIME_SCALE = "TimeScale";
      private static final String KEY_TYPE = "Type";
      private static final String KEY_TYPE_AUDIO = "audio";
      private static final String KEY_TYPE_TEXT = "text";
      private static final String KEY_TYPE_VIDEO = "video";
      private static final String KEY_URL = "Url";
      public static final String TAG = "StreamIndex";
      private static final String TAG_STREAM_FRAGMENT = "c";
      private final String baseUri;
      private int displayHeight;
      private int displayWidth;
      private final List<Format> formats;
      private String language;
      private long lastChunkDuration;
      private int maxHeight;
      private int maxWidth;
      private String name;
      private ArrayList<Long> startTimes;
      private String subType;
      private long timescale;
      private int type;
      private String url;

      public StreamIndexParser(SsManifestParser.ElementParser var1, String var2) {
         super(var1, var2, "StreamIndex");
         this.baseUri = var2;
         this.formats = new LinkedList<>();
      }

      private void parseStreamElementStartTag(XmlPullParser var1) throws ParserException {
         int var2 = this.parseType(var1);
         this.type = var2;
         this.putNormalizedAttribute("Type", Integer.valueOf(var2));
         if (this.type == 3) {
            this.subType = this.parseRequiredString(var1, "Subtype");
         } else {
            this.subType = var1.getAttributeValue(null, "Subtype");
         }

         this.putNormalizedAttribute("Subtype", this.subType);
         String var5 = var1.getAttributeValue(null, "Name");
         this.name = var5;
         this.putNormalizedAttribute("Name", var5);
         this.url = this.parseRequiredString(var1, "Url");
         this.maxWidth = this.parseInt(var1, "MaxWidth", -1);
         this.maxHeight = this.parseInt(var1, "MaxHeight", -1);
         this.displayWidth = this.parseInt(var1, "DisplayWidth", -1);
         this.displayHeight = this.parseInt(var1, "DisplayHeight", -1);
         var5 = var1.getAttributeValue(null, "Language");
         this.language = var5;
         this.putNormalizedAttribute("Language", var5);
         long var3 = (long)this.parseInt(var1, "TimeScale", -1);
         this.timescale = var3;
         if (var3 == -1L) {
            this.timescale = (Long)this.getNormalizedAttribute("TimeScale");
         }

         this.startTimes = new ArrayList<>();
      }

      private void parseStreamFragmentStartTag(XmlPullParser var1) throws ParserException {
         int var2 = this.startTimes.size();
         long var6 = this.parseLong(var1, "t", -9223372036854775807L);
         byte var3 = 1;
         long var4 = var6;
         if (var6 == -9223372036854775807L) {
            if (var2 == 0) {
               var4 = 0L;
            } else {
               if (this.lastChunkDuration == -1L) {
                  throw ParserException.createForMalformedManifest("Unable to infer start time", null);
               }

               var4 = this.startTimes.get(var2 - 1) + this.lastChunkDuration;
            }
         }

         this.startTimes.add(var4);
         this.lastChunkDuration = this.parseLong(var1, "d", -9223372036854775807L);
         long var8 = this.parseLong(var1, "r", 1L);
         var2 = var3;
         if (var8 > 1L) {
            if (this.lastChunkDuration == -9223372036854775807L) {
               throw ParserException.createForMalformedManifest("Repeated chunk with unspecified duration", null);
            }

            var2 = var3;
         }

         while (true) {
            var6 = (long)var2;
            if (var6 >= var8) {
               return;
            }

            this.startTimes.add(this.lastChunkDuration * var6 + var4);
            var2++;
         }
      }

      private int parseType(XmlPullParser var1) throws ParserException {
         String var3 = var1.getAttributeValue(null, "Type");
         if (var3 != null) {
            if ("audio".equalsIgnoreCase(var3)) {
               return 1;
            } else if ("video".equalsIgnoreCase(var3)) {
               return 2;
            } else if ("text".equalsIgnoreCase(var3)) {
               return 3;
            } else {
               StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 19);
               var2.append("Invalid key value[");
               var2.append(var3);
               var2.append("]");
               throw ParserException.createForMalformedManifest(var2.toString(), null);
            }
         } else {
            throw new SsManifestParser.MissingFieldException("Type");
         }
      }

      @Override
      public void addChild(Object var1) {
         if (var1 instanceof Format) {
            this.formats.add((Format)var1);
         }
      }

      @Override
      public Object build() {
         Format[] var1 = new Format[this.formats.size()];
         this.formats.toArray(var1);
         return new SsManifest.StreamElement(
            this.baseUri,
            this.url,
            this.type,
            this.subType,
            this.timescale,
            this.name,
            this.maxWidth,
            this.maxHeight,
            this.displayWidth,
            this.displayHeight,
            this.language,
            var1,
            this.startTimes,
            this.lastChunkDuration
         );
      }

      @Override
      public boolean handleChildInline(String var1) {
         return "c".equals(var1);
      }

      @Override
      public void parseStartTag(XmlPullParser var1) throws ParserException {
         if ("c".equals(var1.getName())) {
            this.parseStreamFragmentStartTag(var1);
         } else {
            this.parseStreamElementStartTag(var1);
         }
      }
   }
}
