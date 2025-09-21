package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import android.text.TextUtils;
import android.util.Base64;
import android.util.Pair;
import android.util.Xml;
import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.extractor.mp4.PsshAtomUtil;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.upstream.ParsingLoadable$Parser;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.base.Ascii;
import com.google.common.base.Charsets;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Lists;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.xml.sax.helpers.DefaultHandler;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;
import org.xmlpull.v1.XmlSerializer;

public class DashManifestParser extends DefaultHandler implements ParsingLoadable$Parser<DashManifest> {
   private static final Pattern CEA_608_ACCESSIBILITY_PATTERN = Pattern.compile("CC([1-4])=.*");
   private static final Pattern CEA_708_ACCESSIBILITY_PATTERN = Pattern.compile("([1-9]|[1-5][0-9]|6[0-3])=.*");
   private static final Pattern FRAME_RATE_PATTERN = Pattern.compile("(\\d+)(?:/(\\d+))?");
   private static final int[] MPEG_CHANNEL_CONFIGURATION_MAPPING = new int[]{-1, 1, 2, 3, 4, 5, 6, 8, 2, 3, 4, 7, 8, 24, 8, 12, 10, 12, 14, 12, 14};
   private static final String TAG = "MpdParser";
   private final XmlPullParserFactory xmlParserFactory;

   public DashManifestParser() {
      try {
         this.xmlParserFactory = XmlPullParserFactory.newInstance();
      } catch (XmlPullParserException var2) {
         throw new RuntimeException("Couldn't create XmlPullParserFactory instance", var2);
      }
   }

   private long addSegmentTimelineElementsToList(List<SegmentBase.SegmentTimelineElement> var1, long var2, long var4, int var6, long var7) {
      if (var6 >= 0) {
         var6++;
      } else {
         var6 = (int)Util.ceilDivide(var7 - var2, var4);
      }

      for (int var9 = 0; var9 < var6; var9++) {
         var1.add(this.buildSegmentTimelineElement(var2, var4));
         var2 += var4;
      }

      return var2;
   }

   private static int checkContentTypeConsistency(int var0, int var1) {
      if (var0 == -1) {
         return var1;
      } else if (var1 == -1) {
         return var0;
      } else {
         boolean var2;
         if (var0 == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         Assertions.checkState(var2);
         return var0;
      }
   }

   private static String checkLanguageConsistency(String var0, String var1) {
      if (var0 == null) {
         return var1;
      } else if (var1 == null) {
         return var0;
      } else {
         Assertions.checkState(var0.equals(var1));
         return var0;
      }
   }

   private static void filterRedundantIncompleteSchemeDatas(ArrayList<DrmInitData.SchemeData> var0) {
      for (int var1 = var0.size() - 1; var1 >= 0; var1--) {
         DrmInitData.SchemeData var3 = (DrmInitData.SchemeData)var0.get(var1);
         if (!var3.hasData()) {
            for (int var2 = 0; var2 < var0.size(); var2++) {
               if (((DrmInitData.SchemeData)var0.get(var2)).canReplace(var3)) {
                  var0.remove(var1);
                  break;
               }
            }
         }
      }
   }

   private static long getFinalAvailabilityTimeOffset(long var0, long var2) {
      long var4 = -9223372036854775807L;
      if (var2 != -9223372036854775807L) {
         var0 = var2;
      }

      if (var0 == Long.MAX_VALUE) {
         var0 = var4;
      }

      return var0;
   }

   private static String getSampleMimeType(String var0, String var1) {
      if (MimeTypes.isAudio(var0)) {
         return MimeTypes.getAudioMediaMimeType(var1);
      } else if (MimeTypes.isVideo(var0)) {
         return MimeTypes.getVideoMediaMimeType(var1);
      } else if (MimeTypes.isText(var0)) {
         String var2 = var0;
         if ("application/x-rawcc".equals(var0)) {
            var2 = MimeTypes.getTextMediaMimeType(var1);
         }

         return var2;
      } else if (MimeTypes.isImage(var0)) {
         return var0;
      } else if ("application/mp4".equals(var0)) {
         var1 = MimeTypes.getMediaMimeType(var1);
         var0 = var1;
         if ("text/vtt".equals(var1)) {
            var0 = "application/x-mp4-vtt";
         }

         return var0;
      } else {
         return null;
      }
   }

   private boolean isDvbProfileDeclared(String[] var1) {
      int var3 = var1.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (var1[var2].startsWith("urn:dvb:dash:profile:dvb-dash:")) {
            return true;
         }
      }

      return false;
   }

   public static void maybeSkipTag(XmlPullParser var0) throws IOException, XmlPullParserException {
      if (XmlPullParserUtil.isStartTag(var0)) {
         int var1 = 1;

         while (var1 != 0) {
            var0.next();
            if (XmlPullParserUtil.isStartTag(var0)) {
               var1++;
            } else if (XmlPullParserUtil.isEndTag(var0)) {
               var1--;
            }
         }
      }
   }

   protected static int parseCea608AccessibilityChannel(List<Descriptor> var0) {
      for (int var1 = 0; var1 < var0.size(); var1++) {
         Descriptor var3 = (Descriptor)var0.get(var1);
         if ("urn:scte:dash:cc:cea-608:2015".equals(var3.schemeIdUri) && var3.value != null) {
            Matcher var2 = CEA_608_ACCESSIBILITY_PATTERN.matcher(var3.value);
            if (var2.matches()) {
               return Integer.parseInt(var2.group(1));
            }

            String var4 = String.valueOf(var3.value);
            String var5;
            if (var4.length() != 0) {
               var5 = "Unable to parse CEA-608 channel number from: ".concat(var4);
            } else {
               var5 = new String("Unable to parse CEA-608 channel number from: ");
            }

            Log.w("MpdParser", var5);
         }
      }

      return -1;
   }

   protected static int parseCea708AccessibilityChannel(List<Descriptor> var0) {
      for (int var1 = 0; var1 < var0.size(); var1++) {
         Descriptor var2 = (Descriptor)var0.get(var1);
         if ("urn:scte:dash:cc:cea-708:2015".equals(var2.schemeIdUri) && var2.value != null) {
            Matcher var3 = CEA_708_ACCESSIBILITY_PATTERN.matcher(var2.value);
            if (var3.matches()) {
               return Integer.parseInt(var3.group(1));
            }

            String var4 = String.valueOf(var2.value);
            String var5;
            if (var4.length() != 0) {
               var5 = "Unable to parse CEA-708 service block number from: ".concat(var4);
            } else {
               var5 = new String("Unable to parse CEA-708 service block number from: ");
            }

            Log.w("MpdParser", var5);
         }
      }

      return -1;
   }

   protected static long parseDateTime(XmlPullParser var0, String var1, long var2) throws ParserException {
      String var4 = var0.getAttributeValue(null, var1);
      return var4 == null ? var2 : Util.parseXsDateTime(var4);
   }

   protected static Descriptor parseDescriptor(XmlPullParser var0, String var1) throws XmlPullParserException, IOException {
      String var2 = parseString(var0, "schemeIdUri", "");
      String var3 = parseString(var0, "value", null);
      String var4 = parseString(var0, "id", null);

      do {
         var0.next();
      } while (!XmlPullParserUtil.isEndTag(var0, var1));

      return new Descriptor(var2, var3, var4);
   }

   protected static int parseDolbyChannelConfiguration(XmlPullParser var0) {
      String var2 = var0.getAttributeValue(null, "value");
      if (var2 == null) {
         return -1;
      } else {
         byte var1;
         label35: {
            String var3 = Ascii.toLowerCase(var2);
            var3.hashCode();
            switch (var3.hashCode()) {
               case 1596796:
                  if (var3.equals("4000")) {
                     var1 = 0;
                     break label35;
                  }
                  break;
               case 2937391:
                  if (var3.equals("a000")) {
                     var1 = 1;
                     break label35;
                  }
                  break;
               case 3094035:
                  if (var3.equals("f801")) {
                     var1 = 2;
                     break label35;
                  }
                  break;
               case 3133436:
                  if (var3.equals("fa01")) {
                     var1 = 3;
                     break label35;
                  }
            }

            var1 = -1;
         }

         switch (var1) {
            case 0:
               return 1;
            case 1:
               return 2;
            case 2:
               return 6;
            case 3:
               return 8;
            default:
               return -1;
         }
      }
   }

   protected static long parseDuration(XmlPullParser var0, String var1, long var2) {
      String var4 = var0.getAttributeValue(null, var1);
      return var4 == null ? var2 : Util.parseXsDuration(var4);
   }

   protected static String parseEac3SupplementalProperties(List<Descriptor> var0) {
      for (int var1 = 0; var1 < var0.size(); var1++) {
         Descriptor var2 = (Descriptor)var0.get(var1);
         String var3 = var2.schemeIdUri;
         if ("tag:dolby.com,2018:dash:EC3_ExtensionType:2018".equals(var3) && "JOC".equals(var2.value)
            || "tag:dolby.com,2014:dash:DolbyDigitalPlusExtensionType:2014".equals(var3) && "ec+3".equals(var2.value)) {
            return "audio/eac3-joc";
         }
      }

      return "audio/eac3";
   }

   protected static float parseFloat(XmlPullParser var0, String var1, float var2) {
      String var3 = var0.getAttributeValue(null, var1);
      if (var3 != null) {
         var2 = Float.parseFloat(var3);
      }

      return var2;
   }

   protected static float parseFrameRate(XmlPullParser var0, float var1) {
      String var4 = var0.getAttributeValue(null, "frameRate");
      float var2 = var1;
      if (var4 != null) {
         Matcher var5 = FRAME_RATE_PATTERN.matcher(var4);
         var2 = var1;
         if (var5.matches()) {
            int var3 = Integer.parseInt(var5.group(1));
            String var6 = var5.group(2);
            if (!TextUtils.isEmpty(var6)) {
               var2 = (float)var3 / (float)Integer.parseInt(var6);
            } else {
               var2 = (float)var3;
            }
         }
      }

      return var2;
   }

   protected static int parseInt(XmlPullParser var0, String var1, int var2) {
      String var3 = var0.getAttributeValue(null, var1);
      if (var3 != null) {
         var2 = Integer.parseInt(var3);
      }

      return var2;
   }

   protected static long parseLastSegmentNumberSupplementalProperty(List<Descriptor> var0) {
      for (int var1 = 0; var1 < var0.size(); var1++) {
         Descriptor var2 = (Descriptor)var0.get(var1);
         if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/last-segment-number", var2.schemeIdUri)) {
            return Long.parseLong(var2.value);
         }
      }

      return -1L;
   }

   protected static long parseLong(XmlPullParser var0, String var1, long var2) {
      String var4 = var0.getAttributeValue(null, var1);
      if (var4 != null) {
         var2 = Long.parseLong(var4);
      }

      return var2;
   }

   protected static int parseMpegChannelConfiguration(XmlPullParser var0) {
      byte var2 = -1;
      int var3 = parseInt(var0, "value", -1);
      int var1 = var2;
      if (var3 >= 0) {
         int[] var4 = MPEG_CHANNEL_CONFIGURATION_MAPPING;
         var1 = var2;
         if (var3 < var4.length) {
            var1 = var4[var3];
         }
      }

      return var1;
   }

   protected static String parseString(XmlPullParser var0, String var1, String var2) {
      String var3 = var0.getAttributeValue(null, var1);
      if (var3 != null) {
         var2 = var3;
      }

      return var2;
   }

   protected static String parseText(XmlPullParser var0, String var1) throws XmlPullParserException, IOException {
      String var3 = "";

      String var2;
      do {
         var0.next();
         if (var0.getEventType() == 4) {
            var2 = var0.getText();
         } else {
            maybeSkipTag(var0);
            var2 = var3;
         }

         var3 = var2;
      } while (!XmlPullParserUtil.isEndTag(var0, var1));

      return var2;
   }

   protected AdaptationSet buildAdaptationSet(
      int var1, int var2, List<Representation> var3, List<Descriptor> var4, List<Descriptor> var5, List<Descriptor> var6
   ) {
      return new AdaptationSet(var1, var2, var3, var4, var5, var6);
   }

   protected EventMessage buildEvent(String var1, String var2, long var3, long var5, byte[] var7) {
      return new EventMessage(var1, var2, var5, var3, var7);
   }

   protected EventStream buildEventStream(String var1, String var2, long var3, long[] var5, EventMessage[] var6) {
      return new EventStream(var1, var2, var3, var5, var6);
   }

   protected Format buildFormat(
      String var1,
      String var2,
      int var3,
      int var4,
      float var5,
      int var6,
      int var7,
      int var8,
      String var9,
      List<Descriptor> var10,
      List<Descriptor> var11,
      String var12,
      List<Descriptor> var13,
      List<Descriptor> var14
   ) {
      String var22 = getSampleMimeType(var2, var12);
      String var21 = var12;
      var12 = var22;
      if ("audio/eac3".equals(var22)) {
         var22 = parseEac3SupplementalProperties(var14);
         var21 = var12;
         var12 = var22;
         if ("audio/eac3-joc".equals(var22)) {
            var21 = "ec+3";
            var12 = var22;
         }
      }

      int var18 = this.parseSelectionFlagsFromRoleDescriptors(var10);
      int var16 = this.parseRoleFlagsFromRoleDescriptors(var10);
      int var15 = this.parseRoleFlagsFromAccessibilityDescriptors(var11);
      int var17 = this.parseRoleFlagsFromProperties(var13);
      int var19 = this.parseRoleFlagsFromProperties(var14);
      Format.Builder var23 = new Format.Builder()
         .setId(var1)
         .setContainerMimeType(var2)
         .setSampleMimeType(var12)
         .setCodecs(var21)
         .setPeakBitrate(var8)
         .setSelectionFlags(var18)
         .setRoleFlags(var16 | var15 | var17 | var19)
         .setLanguage(var9);
      if (MimeTypes.isVideo(var12)) {
         var23.setWidth(var3).setHeight(var4).setFrameRate(var5);
      } else if (MimeTypes.isAudio(var12)) {
         var23.setChannelCount(var6).setSampleRate(var7);
      } else if (MimeTypes.isText(var12)) {
         var3 = -1;
         if ("application/cea-608".equals(var12)) {
            var3 = parseCea608AccessibilityChannel(var11);
         } else if ("application/cea-708".equals(var12)) {
            var3 = parseCea708AccessibilityChannel(var11);
         }

         var23.setAccessibilityChannel(var3);
      } else if (MimeTypes.isImage(var12)) {
         var23.setWidth(var3).setHeight(var4);
      }

      return var23.build();
   }

   protected DashManifest buildMediaPresentationDescription(
      long var1,
      long var3,
      long var5,
      boolean var7,
      long var8,
      long var10,
      long var12,
      long var14,
      ProgramInformation var16,
      UtcTimingElement var17,
      ServiceDescriptionElement var18,
      Uri var19,
      List<Period> var20
   ) {
      return new DashManifest(var1, var3, var5, var7, var8, var10, var12, var14, var16, var17, var18, var19, var20);
   }

   protected Period buildPeriod(String var1, long var2, List<AdaptationSet> var4, List<EventStream> var5, Descriptor var6) {
      return new Period(var1, var2, var4, var5, var6);
   }

   protected RangedUri buildRangedUri(String var1, long var2, long var4) {
      return new RangedUri(var1, var2, var4);
   }

   protected Representation buildRepresentation(
      DashManifestParser.RepresentationInfo var1, String var2, String var3, ArrayList<DrmInitData.SchemeData> var4, ArrayList<Descriptor> var5
   ) {
      Format.Builder var6 = var1.format.buildUpon();
      if (var2 != null) {
         var6.setLabel(var2);
      }

      var2 = var1.drmSchemeType;
      if (var2 != null) {
         var3 = var2;
      }

      ArrayList var8 = var1.drmSchemeDatas;
      var8.addAll(var4);
      if (!var8.isEmpty()) {
         filterRedundantIncompleteSchemeDatas(var8);
         var6.setDrmInitData(new DrmInitData(var3, var8));
      }

      ArrayList var9 = var1.inbandEventStreams;
      var9.addAll(var5);
      return Representation.newInstance(
         var1.revisionId, var6.build(), var1.baseUrls, var1.segmentBase, var9, var1.essentialProperties, var1.supplementalProperties, null
      );
   }

   protected SegmentBase.SegmentList buildSegmentList(
      RangedUri var1,
      long var2,
      long var4,
      long var6,
      long var8,
      List<SegmentBase.SegmentTimelineElement> var10,
      long var11,
      List<RangedUri> var13,
      long var14,
      long var16
   ) {
      return new SegmentBase.SegmentList(var1, var2, var4, var6, var8, var10, var11, var13, Util.msToUs(var14), Util.msToUs(var16));
   }

   protected SegmentBase.SegmentTemplate buildSegmentTemplate(
      RangedUri var1,
      long var2,
      long var4,
      long var6,
      long var8,
      long var10,
      List<SegmentBase.SegmentTimelineElement> var12,
      long var13,
      UrlTemplate var15,
      UrlTemplate var16,
      long var17,
      long var19
   ) {
      return new SegmentBase.SegmentTemplate(var1, var2, var4, var6, var8, var10, var12, var13, var15, var16, Util.msToUs(var17), Util.msToUs(var19));
   }

   protected SegmentBase.SegmentTimelineElement buildSegmentTimelineElement(long var1, long var3) {
      return new SegmentBase.SegmentTimelineElement(var1, var3);
   }

   protected SegmentBase.SingleSegmentBase buildSingleSegmentBase(RangedUri var1, long var2, long var4, long var6, long var8) {
      return new SegmentBase.SingleSegmentBase(var1, var2, var4, var6, var8);
   }

   protected UtcTimingElement buildUtcTimingElement(String var1, String var2) {
      return new UtcTimingElement(var1, var2);
   }

   public DashManifest parse(Uri var1, InputStream var2) throws IOException {
      try {
         XmlPullParser var3 = this.xmlParserFactory.newPullParser();
         var3.setInput(var2, null);
         if (var3.next() == 2 && "MPD".equals(var3.getName())) {
            return this.parseMediaPresentationDescription(var3, var1);
         } else {
            throw ParserException.createForMalformedManifest("inputStream does not contain a valid media presentation description", null);
         }
      } catch (XmlPullParserException var4) {
         throw ParserException.createForMalformedManifest(null, var4);
      }
   }

   protected AdaptationSet parseAdaptationSet(
      XmlPullParser var1, List<BaseUrl> var2, SegmentBase var3, long var4, long var6, long var8, long var10, long var12, boolean var14
   ) throws XmlPullParserException, IOException {
      XmlPullParser var31 = var1;
      int var22 = parseInt(var1, "id", -1);
      int var16 = this.parseContentType(var1);
      String var48 = var1.getAttributeValue(null, "mimeType");
      String var49 = var1.getAttributeValue(null, "codecs");
      int var24 = parseInt(var1, "width", -1);
      int var25 = parseInt(var1, "height", -1);
      float var15 = parseFrameRate(var1, -1.0F);
      int var23 = parseInt(var1, "audioSamplingRate", -1);
      String var36 = "lang";
      String var30 = var1.getAttributeValue(null, "lang");
      String var42 = var1.getAttributeValue(null, "label");
      ArrayList var37 = new ArrayList();
      ArrayList var34 = new ArrayList();
      ArrayList var38 = new ArrayList();
      ArrayList var39 = new ArrayList();
      ArrayList var40 = new ArrayList();
      ArrayList var41 = new ArrayList();
      ArrayList var43 = new ArrayList();
      ArrayList var33 = new ArrayList();
      String var32 = null;
      int var18 = -1;
      boolean var17 = false;
      long var52 = var8;
      Object var44 = var3;
      ArrayList var51 = var34;
      var8 = var6;

      while (true) {
         boolean var19;
         int var20;
         String var45;
         String var46;
         label95: {
            var1.next();
            long var55;
            if (XmlPullParserUtil.isStartTag(var31, "BaseURL")) {
               var55 = var8;
               var19 = var17;
               if (!var17) {
                  var55 = this.parseAvailabilityTimeOffsetUs(var31, var8);
                  var19 = true;
               }

               var33.addAll(this.parseBaseUrl(var31, var2, var14));
            } else {
               if (!XmlPullParserUtil.isStartTag(var31, "ContentProtection")) {
                  String var67;
                  if (XmlPullParserUtil.isStartTag(var31, "ContentComponent")) {
                     var67 = checkLanguageConsistency(var30, var31.getAttributeValue(null, var36));
                     var16 = checkContentTypeConsistency(var16, this.parseContentType(var1));
                     var57 = var31;
                  } else {
                     label105: {
                        if (XmlPullParserUtil.isStartTag(var31, "Role")) {
                           var39.add(parseDescriptor(var31, "Role"));
                        } else if (XmlPullParserUtil.isStartTag(var31, "AudioChannelConfiguration")) {
                           var18 = this.parseAudioChannelConfiguration(var1);
                        } else if (XmlPullParserUtil.isStartTag(var31, "Accessibility")) {
                           var38.add(parseDescriptor(var31, "Accessibility"));
                        } else if (XmlPullParserUtil.isStartTag(var31, "EssentialProperty")) {
                           var40.add(parseDescriptor(var31, "EssentialProperty"));
                        } else {
                           if (!XmlPullParserUtil.isStartTag(var31, "SupplementalProperty")) {
                              if (!XmlPullParserUtil.isStartTag(var31, "Representation")) {
                                 var55 = var8;
                                 if (XmlPullParserUtil.isStartTag(var1, "SegmentBase")) {
                                    var34 = this.parseSegmentBase(var1, (SegmentBase.SingleSegmentBase)var44);
                                    var57 = var1;
                                    var20 = var18;
                                    var45 = var42;
                                    var19 = var17;
                                    var46 = var32;
                                    var8 = var8;
                                    var59 = var30;
                                    break label95;
                                 }

                                 if (XmlPullParserUtil.isStartTag(var1, "SegmentList")) {
                                    var52 = this.parseAvailabilityTimeOffsetUs(var1, var52);
                                    var34 = this.parseSegmentList(var1, (SegmentBase.SegmentList)var44, var10, var4, var8, var52, var12);
                                 } else {
                                    long var28 = var52;
                                    int var21 = var16;
                                    if (!XmlPullParserUtil.isStartTag(var1, "SegmentTemplate")) {
                                       if (XmlPullParserUtil.isStartTag(var1, "InbandEventStream")) {
                                          Descriptor var61 = parseDescriptor(var1, "InbandEventStream");
                                          var51.add(var61);
                                          var52 = var52;
                                          var57 = var1;
                                          var34 = (ArrayList)var44;
                                          var20 = var18;
                                          var45 = var42;
                                          var19 = var17;
                                          var46 = var32;
                                          var8 = var8;
                                          var16 = var16;
                                          var59 = var30;
                                       } else if (XmlPullParserUtil.isStartTag(var1, "Label")) {
                                          var45 = this.parseLabel(var1);
                                          var52 = var52;
                                          var57 = var1;
                                          var34 = (ArrayList)var44;
                                          var20 = var18;
                                          var19 = var17;
                                          var46 = var32;
                                          var8 = var8;
                                          var16 = var16;
                                          var59 = var30;
                                       } else {
                                          var52 = var52;
                                          var57 = var1;
                                          var34 = (ArrayList)var44;
                                          var20 = var18;
                                          var45 = var42;
                                          var19 = var17;
                                          var46 = var32;
                                          var8 = var8;
                                          var16 = var16;
                                          var59 = var30;
                                          if (XmlPullParserUtil.isStartTag(var1)) {
                                             this.parseAdaptationSetChild(var1);
                                             var59 = var30;
                                             var16 = var21;
                                             var8 = var55;
                                             var46 = var32;
                                             var19 = var17;
                                             var45 = var42;
                                             var20 = var18;
                                             var34 = (ArrayList)var44;
                                             var57 = var1;
                                             var52 = var28;
                                          }
                                       }
                                       break label95;
                                    }

                                    var52 = this.parseAvailabilityTimeOffsetUs(var1, var52);
                                    var34 = this.parseSegmentTemplate(var1, (SegmentBase.SegmentTemplate)var44, var41, var10, var4, var8, var52, var12);
                                 }

                                 var57 = var1;
                                 var20 = var18;
                                 var45 = var42;
                                 var19 = var17;
                                 var46 = var32;
                                 var8 = var8;
                                 var59 = var30;
                                 break label95;
                              }

                              if (!var33.isEmpty()) {
                                 var31 = var33;
                              } else {
                                 var31 = var2;
                              }

                              var67 = var30;
                              DashManifestParser.RepresentationInfo var58 = this.parseRepresentation(
                                 var1,
                                 var31,
                                 var48,
                                 var49,
                                 var24,
                                 var25,
                                 var15,
                                 var18,
                                 var23,
                                 var30,
                                 var39,
                                 var38,
                                 var40,
                                 var41,
                                 (SegmentBase)var44,
                                 var10,
                                 var4,
                                 var8,
                                 var52,
                                 var12,
                                 var14
                              );
                              var16 = checkContentTypeConsistency(var16, MimeTypes.getTrackType(var58.format.sampleMimeType));
                              var43.add(var58);
                              var57 = var1;
                              break label105;
                           }

                           var41.add(parseDescriptor(var31, "SupplementalProperty"));
                        }

                        var57 = var31;
                        var34 = (ArrayList)var44;
                        var20 = var18;
                        var45 = var42;
                        var19 = var17;
                        var46 = var32;
                        var59 = var30;
                        break label95;
                     }
                  }

                  var34 = (ArrayList)var44;
                  var20 = var18;
                  var45 = var42;
                  var19 = var17;
                  var46 = var32;
                  var59 = var67;
                  break label95;
               }

               Pair var35 = this.parseContentProtection(var1);
               String var63 = var32;
               if (var35.first != null) {
                  var63 = (String)var35.first;
               }

               var55 = var8;
               var19 = var17;
               var32 = var63;
               if (var35.second != null) {
                  var37.add((DrmInitData.SchemeData)var35.second);
                  var55 = var8;
                  var19 = var17;
                  var32 = var63;
               }
            }

            var8 = var55;
            var57 = var31;
            var34 = (ArrayList)var44;
            var20 = var18;
            var45 = var42;
            var46 = var32;
            var59 = var30;
         }

         if (XmlPullParserUtil.isEndTag(var57, "AdaptationSet")) {
            ArrayList var50 = new ArrayList(var43.size());

            for (int var54 = 0; var54 < var43.size(); var54++) {
               var50.add(this.buildRepresentation((DashManifestParser.RepresentationInfo)var43.get(var54), var45, var46, var37, var51));
            }

            return this.buildAdaptationSet(var22, var16, var50, var38, var40, var41);
         }

         var31 = var57;
         var44 = var34;
         var18 = var20;
         var30 = var59;
         var42 = var45;
         var17 = var19;
         var32 = var46;
      }
   }

   protected void parseAdaptationSetChild(XmlPullParser var1) throws XmlPullParserException, IOException {
      maybeSkipTag(var1);
   }

   protected int parseAudioChannelConfiguration(XmlPullParser var1) throws XmlPullParserException, IOException {
      byte var3;
      int var5;
      label38: {
         String var4 = parseString(var1, "schemeIdUri", null);
         var4.hashCode();
         var5 = var4.hashCode();
         var3 = -1;
         switch (var5) {
            case -1352850286:
               if (var4.equals("urn:mpeg:dash:23003:3:audio_channel_configuration:2011")) {
                  var5 = 0;
                  break label38;
               }
               break;
            case -1138141449:
               if (var4.equals("tag:dolby.com,2014:dash:audio_channel_configuration:2011")) {
                  var5 = 1;
                  break label38;
               }
               break;
            case -986633423:
               if (var4.equals("urn:mpeg:mpegB:cicp:ChannelConfiguration")) {
                  var5 = 2;
                  break label38;
               }
               break;
            case 2036691300:
               if (var4.equals("urn:dolby:dash:audio_channel_configuration:2011")) {
                  var5 = 3;
                  break label38;
               }
         }

         var5 = -1;
      }

      switch (var5) {
         case 0:
            var5 = parseInt(var1, "value", -1);
            break;
         case 1:
         case 3:
            var5 = parseDolbyChannelConfiguration(var1);
            break;
         case 2:
            var5 = parseMpegChannelConfiguration(var1);
            break;
         default:
            var5 = var3;
      }

      do {
         var1.next();
      } while (!XmlPullParserUtil.isEndTag(var1, "AudioChannelConfiguration"));

      return var5;
   }

   protected long parseAvailabilityTimeOffsetUs(XmlPullParser var1, long var2) {
      String var4 = var1.getAttributeValue(null, "availabilityTimeOffset");
      if (var4 == null) {
         return var2;
      } else {
         return "INF".equals(var4) ? Long.MAX_VALUE : (long)(Float.parseFloat(var4) * 1000000.0F);
      }
   }

   protected List<BaseUrl> parseBaseUrl(XmlPullParser var1, List<BaseUrl> var2, boolean var3) throws XmlPullParserException, IOException {
      String var8 = var1.getAttributeValue(null, "dvb:priority");
      int var4;
      if (var8 != null) {
         var4 = Integer.parseInt(var8);
      } else if (var3) {
         var4 = 1;
      } else {
         var4 = Integer.MIN_VALUE;
      }

      var8 = var1.getAttributeValue(null, "dvb:weight");
      int var5;
      if (var8 != null) {
         var5 = Integer.parseInt(var8);
      } else {
         var5 = 1;
      }

      var8 = var1.getAttributeValue(null, "serviceLocation");
      String var9 = parseText(var1, "BaseURL");
      boolean var7 = UriUtil.isAbsolute(var9);
      int var6 = 0;
      if (var7) {
         String var14 = var8;
         if (var8 == null) {
            var14 = var9;
         }

         return Lists.newArrayList(new BaseUrl[]{new BaseUrl(var9, var14, var4, var5)});
      } else {
         ArrayList var11;
         for (var11 = new ArrayList(); var6 < var2.size(); var6++) {
            BaseUrl var12 = (BaseUrl)var2.get(var6);
            String var10 = UriUtil.resolve(var12.url, var9);
            String var13;
            if (var8 == null) {
               var13 = var10;
            } else {
               var13 = var8;
            }

            if (var3) {
               var4 = var12.priority;
               var5 = var12.weight;
               var13 = var12.serviceLocation;
            }

            var11.add(new BaseUrl(var10, var13, var4, var5));
         }

         return var11;
      }
   }

   protected Pair<String, DrmInitData.SchemeData> parseContentProtection(XmlPullParser var1) throws XmlPullParserException, IOException {
      byte[] var4;
      UUID var5;
      String var7;
      Object var10;
      String var15;
      label87: {
         label86: {
            label85: {
               var10 = null;
               var15 = var1.getAttributeValue(null, "schemeIdUri");
               if (var15 != null) {
                  var15 = Ascii.toLowerCase((String)var15);
                  var15.hashCode();
                  switch (var15) {
                     case "urn:uuid:9a04f079-9840-4286-ab92-e65be0885f95":
                        var5 = C.PLAYREADY_UUID;
                        break label86;
                     case "urn:uuid:edef8ba9-79d6-4ace-a3c8-27dcd51d21ed":
                        var5 = C.WIDEVINE_UUID;
                        break label86;
                     case "urn:mpeg:dash:mp4protection:2011":
                        var7 = var1.getAttributeValue(null, "value");
                        var15 = XmlPullParserUtil.getAttributeValueIgnorePrefix(var1, "default_KID");
                        if (!TextUtils.isEmpty(var15) && !"00000000-0000-0000-0000-000000000000".equals(var15)) {
                           String[] var16 = var15.split("\\s+");
                           UUID[] var17 = new UUID[var16.length];

                           for (int var12 = 0; var12 < var16.length; var12++) {
                              var17[var12] = UUID.fromString(var16[var12]);
                           }

                           var4 = PsshAtomUtil.buildPsshAtom(C.COMMON_PSSH_UUID, var17, null);
                           var5 = C.COMMON_PSSH_UUID;
                           var15 = null;
                           break label87;
                        }
                        break label85;
                  }
               }

               var7 = null;
            }

            var4 = null;
            var5 = null;
            var15 = null;
            break label87;
         }

         var7 = null;
         var4 = null;
         var15 = var4;
      }

      byte[] var6;
      UUID var8;
      Object var9;
      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "ms:laurl")) {
            var9 = var1.getAttributeValue(null, "licenseUrl");
            var6 = var4;
            var8 = var5;
         } else if (var4 == null && XmlPullParserUtil.isStartTagIgnorePrefix(var1, "pssh") && var1.next() == 4) {
            var6 = Base64.decode(var1.getText(), 0);
            UUID var18 = PsshAtomUtil.parseUuid(var6);
            var8 = var18;
            var9 = var15;
            if (var18 == null) {
               Log.w("MpdParser", "Skipping malformed cenc:pssh data");
               var6 = null;
               var8 = var18;
               var9 = var15;
            }
         } else if (var4 == null && C.PLAYREADY_UUID.equals(var5) && XmlPullParserUtil.isStartTag(var1, "mspr:pro") && var1.next() == 4) {
            var6 = PsshAtomUtil.buildPsshAtom(C.PLAYREADY_UUID, Base64.decode(var1.getText(), 0));
            var8 = var5;
            var9 = var15;
         } else {
            maybeSkipTag(var1);
            var9 = var15;
            var8 = var5;
            var6 = var4;
         }

         var4 = var6;
         var5 = var8;
         var15 = (String)var9;
      } while (!XmlPullParserUtil.isEndTag(var1, "ContentProtection"));

      DrmInitData.SchemeData var11 = (DrmInitData.SchemeData)var10;
      if (var8 != null) {
         var11 = new DrmInitData.SchemeData(var8, (String)var9, "video/mp4", var6);
      }

      return Pair.create(var7, var11);
   }

   protected int parseContentType(XmlPullParser var1) {
      String var4 = var1.getAttributeValue(null, "contentType");
      boolean var3 = TextUtils.isEmpty(var4);
      byte var2 = -1;
      if (!var3) {
         if ("audio".equals(var4)) {
            var2 = 1;
         } else if ("video".equals(var4)) {
            var2 = 2;
         } else if ("text".equals(var4)) {
            var2 = 3;
         }
      }

      return var2;
   }

   protected Pair<Long, EventMessage> parseEvent(XmlPullParser var1, String var2, String var3, long var4, ByteArrayOutputStream var6) throws IOException, XmlPullParserException {
      long var7 = parseLong(var1, "id", 0L);
      long var11 = parseLong(var1, "duration", -9223372036854775807L);
      long var9 = parseLong(var1, "presentationTime", 0L);
      var11 = Util.scaleLargeTimestamp(var11, 1000L, var4);
      var4 = Util.scaleLargeTimestamp(var9, 1000000L, var4);
      String var13 = parseString(var1, "messageData", null);
      byte[] var14 = this.parseEventObject(var1, var6);
      if (var13 != null) {
         var14 = Util.getUtf8Bytes(var13);
      }

      return Pair.create(var4, this.buildEvent(var2, var3, var7, var11, var14));
   }

   protected byte[] parseEventObject(XmlPullParser var1, ByteArrayOutputStream var2) throws XmlPullParserException, IOException {
      var2.reset();
      XmlSerializer var5 = Xml.newSerializer();
      var5.setOutput(var2, Charsets.UTF_8.name());
      var1.nextToken();

      for (; !XmlPullParserUtil.isEndTag(var1, "Event"); var1.nextToken()) {
         int var4 = var1.getEventType();
         int var3 = 0;
         switch (var4) {
            case 0:
               var5.startDocument(null, false);
               break;
            case 1:
               var5.endDocument();
               break;
            case 2:
               var5.startTag(var1.getNamespace(), var1.getName());

               while (var3 < var1.getAttributeCount()) {
                  var5.attribute(var1.getAttributeNamespace(var3), var1.getAttributeName(var3), var1.getAttributeValue(var3));
                  var3++;
               }
               break;
            case 3:
               var5.endTag(var1.getNamespace(), var1.getName());
               break;
            case 4:
               var5.text(var1.getText());
               break;
            case 5:
               var5.cdsect(var1.getText());
               break;
            case 6:
               var5.entityRef(var1.getText());
               break;
            case 7:
               var5.ignorableWhitespace(var1.getText());
               break;
            case 8:
               var5.processingInstruction(var1.getText());
               break;
            case 9:
               var5.comment(var1.getText());
               break;
            case 10:
               var5.docdecl(var1.getText());
         }
      }

      var5.flush();
      return var2.toByteArray();
   }

   protected EventStream parseEventStream(XmlPullParser var1) throws XmlPullParserException, IOException {
      String var7 = parseString(var1, "schemeIdUri", "");
      String var5 = parseString(var1, "value", "");
      long var3 = parseLong(var1, "timescale", 1L);
      ArrayList var6 = new ArrayList();
      ByteArrayOutputStream var8 = new ByteArrayOutputStream(512);

      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "Event")) {
            var6.add(this.parseEvent(var1, var7, var5, var3, var8));
         } else {
            maybeSkipTag(var1);
         }
      } while (!XmlPullParserUtil.isEndTag(var1, "EventStream"));

      long[] var9 = new long[var6.size()];
      EventMessage[] var10 = new EventMessage[var6.size()];

      for (int var2 = 0; var2 < var6.size(); var2++) {
         Pair var11 = (Pair)var6.get(var2);
         var9[var2] = (Long)var11.first;
         var10[var2] = (EventMessage)var11.second;
      }

      return this.buildEventStream(var7, var5, var3, var9, var10);
   }

   protected RangedUri parseInitialization(XmlPullParser var1) {
      return this.parseRangedUrl(var1, "sourceURL", "range");
   }

   protected String parseLabel(XmlPullParser var1) throws XmlPullParserException, IOException {
      return parseText(var1, "Label");
   }

   protected DashManifest parseMediaPresentationDescription(XmlPullParser var1, Uri var2) throws XmlPullParserException, IOException {
      boolean var28 = this.isDvbProfileDeclared(this.parseProfiles(var1, "profiles", new String[0]));
      long var10 = -9223372036854775807L;
      long var22 = parseDateTime(var1, "availabilityStartTime", -9223372036854775807L);
      long var20 = parseDuration(var1, "mediaPresentationDuration", -9223372036854775807L);
      long var24 = parseDuration(var1, "minBufferTime", -9223372036854775807L);
      Object var36 = null;
      boolean var29 = "dynamic".equals(var1.getAttributeValue(null, "type"));
      long var14;
      if (var29) {
         var14 = parseDuration(var1, "minimumUpdatePeriod", -9223372036854775807L);
      } else {
         var14 = -9223372036854775807L;
      }

      long var16;
      if (var29) {
         var16 = parseDuration(var1, "timeShiftBufferDepth", -9223372036854775807L);
      } else {
         var16 = -9223372036854775807L;
      }

      long var18;
      if (var29) {
         var18 = parseDuration(var1, "suggestedPresentationDelay", -9223372036854775807L);
      } else {
         var18 = -9223372036854775807L;
      }

      long var26 = parseDateTime(var1, "publishTime", -9223372036854775807L);
      long var6;
      if (var29) {
         var6 = 0L;
      } else {
         var6 = -9223372036854775807L;
      }

      String var31 = var2.toString();
      String var30 = var2.toString();
      int var3;
      if (var28) {
         var3 = 1;
      } else {
         var3 = Integer.MIN_VALUE;
      }

      ArrayList var45 = Lists.newArrayList(new BaseUrl[]{new BaseUrl(var31, var30, var3, 1)});
      ArrayList var37 = new ArrayList();
      ArrayList var46 = new ArrayList();
      long var8;
      if (var29) {
         var8 = -9223372036854775807L;
      } else {
         var8 = 0L;
      }

      ProgramInformation var35 = null;
      UtcTimingElement var34 = null;
      Object var32 = var34;
      Object var33 = var34;
      int var41 = 0;
      boolean var4 = false;

      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "BaseURL")) {
            long var12 = var6;
            boolean var5 = (boolean)var41;
            if (!var41) {
               var12 = this.parseAvailabilityTimeOffsetUs(var1, var6);
               var5 = true;
            }

            var46.addAll(this.parseBaseUrl(var1, var45, var28));
            var6 = var12;
            var41 = var5;
         } else if (XmlPullParserUtil.isStartTag(var1, "ProgramInformation")) {
            var35 = this.parseProgramInformation(var1);
         } else if (XmlPullParserUtil.isStartTag(var1, "UTCTiming")) {
            var34 = this.parseUtcTiming(var1);
         } else if (XmlPullParserUtil.isStartTag(var1, "Location")) {
            var32 = UriUtil.resolveToUri(var2.toString(), var1.nextText());
         } else if (XmlPullParserUtil.isStartTag(var1, "ServiceDescription")) {
            var33 = this.parseServiceDescription(var1);
         } else if (XmlPullParserUtil.isStartTag(var1, "Period") && !var4) {
            ArrayList var38;
            if (!var46.isEmpty()) {
               var38 = var46;
            } else {
               var38 = var45;
            }

            Pair var39 = this.parsePeriod(var1, var38, var8, var6, var22, var16, var28);
            Period var47 = (Period)var39.first;
            if (var47.startMs == var10) {
               if (!var29) {
                  var41 = var37.size();
                  StringBuilder var40 = new StringBuilder(47);
                  var40.append("Unable to determine start of period ");
                  var40.append(var41);
                  throw ParserException.createForMalformedManifest(var40.toString(), (Throwable)var36);
               }

               var4 = true;
            } else {
               var8 = (Long)var39.second;
               if (var8 == var10) {
                  var8 = var10;
               } else {
                  var8 = var47.startMs + var8;
               }

               var37.add(var47);
            }
         } else {
            maybeSkipTag(var1);
         }
      } while (!XmlPullParserUtil.isEndTag(var1, "MPD"));

      label90: {
         if (var20 == var10) {
            if (var8 != var10) {
               var6 = var8;
               break label90;
            }

            if (!var29) {
               throw ParserException.createForMalformedManifest("Unable to determine duration of static manifest.", (Throwable)var36);
            }
         }

         var6 = var20;
      }

      if (!var37.isEmpty()) {
         return this.buildMediaPresentationDescription(
            var22, var6, var24, var29, var14, var16, var18, var26, var35, var34, (ServiceDescriptionElement)var33, (Uri)var32, var37
         );
      } else {
         throw ParserException.createForMalformedManifest("No periods found.", (Throwable)var36);
      }
   }

   protected Pair<Period, Long> parsePeriod(XmlPullParser var1, List<BaseUrl> var2, long var3, long var5, long var7, long var9, boolean var11) throws XmlPullParserException, IOException {
      XmlPullParser var27 = var1;
      boolean var24 = false;
      String var32 = var1.getAttributeValue(null, "id");
      long var20 = parseDuration(var1, "start", var3);
      long var18 = -9223372036854775807L;
      long var14;
      if (var7 != -9223372036854775807L) {
         var14 = var7 + var20;
      } else {
         var14 = -9223372036854775807L;
      }

      long var22 = parseDuration(var1, "duration", -9223372036854775807L);
      ArrayList var30 = new ArrayList();
      ArrayList var29 = new ArrayList();
      ArrayList var25 = new ArrayList();
      var3 = var5;
      long var16 = -9223372036854775807L;
      Object var28 = null;
      Descriptor var26 = null;
      boolean var12 = false;

      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var27, "BaseURL")) {
            var7 = var3;
            boolean var13 = var12;
            if (!var12) {
               var7 = this.parseAvailabilityTimeOffsetUs(var27, var3);
               var13 = true;
            }

            var25.addAll(this.parseBaseUrl(var27, var2, var11));
            var3 = var7;
            var12 = var13;
         } else {
            label53: {
               if (XmlPullParserUtil.isStartTag(var27, "AdaptationSet")) {
                  if (!var25.isEmpty()) {
                     var27 = var25;
                  } else {
                     var27 = var2;
                  }

                  var30.add(this.parseAdaptationSet(var1, var27, (SegmentBase)var28, var22, var3, var16, var14, var9, var11));
               } else if (XmlPullParserUtil.isStartTag(var1, "EventStream")) {
                  var29.add(this.parseEventStream(var1));
               } else {
                  if (XmlPullParserUtil.isStartTag(var1, "SegmentBase")) {
                     var28 = this.parseSegmentBase(var1, null);
                     var24 = false;
                     var5 = -9223372036854775807L;
                     var27 = var1;
                     continue;
                  }

                  if (XmlPullParserUtil.isStartTag(var1, "SegmentList")) {
                     var5 = this.parseAvailabilityTimeOffsetUs(var1, -9223372036854775807L);
                     var27 = this.parseSegmentList(var1, null, var14, var22, var3, var5, var9);
                     break label53;
                  }

                  if (XmlPullParserUtil.isStartTag(var1, "SegmentTemplate")) {
                     var5 = this.parseAvailabilityTimeOffsetUs(var1, -9223372036854775807L);
                     var27 = this.parseSegmentTemplate(var1, null, ImmutableList.of(), var14, var22, var3, var5, var9);
                     break label53;
                  }

                  if (XmlPullParserUtil.isStartTag(var1, "AssetIdentifier")) {
                     var26 = parseDescriptor(var1, "AssetIdentifier");
                  } else {
                     maybeSkipTag(var1);
                  }
               }

               var5 = -9223372036854775807L;
               var24 = false;
               var27 = var1;
               continue;
            }

            var7 = -9223372036854775807L;
            var24 = false;
            var28 = var27;
            var27 = var1;
            var16 = var5;
         }
      } while (!XmlPullParserUtil.isEndTag(var27, "Period"));

      return Pair.create(this.buildPeriod(var32, var20, var30, var29, var26), var22);
   }

   protected String[] parseProfiles(XmlPullParser var1, String var2, String[] var3) {
      String var4 = var1.getAttributeValue(null, var2);
      return var4 == null ? var3 : var4.split(",");
   }

   protected ProgramInformation parseProgramInformation(XmlPullParser var1) throws IOException, XmlPullParserException {
      String var3 = null;
      String var5 = parseString(var1, "moreInformationURL", null);
      String var6 = parseString(var1, "lang", null);
      String var4 = null;
      String var2 = null;

      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "Title")) {
            var3 = var1.nextText();
         } else if (XmlPullParserUtil.isStartTag(var1, "Source")) {
            var4 = var1.nextText();
         } else if (XmlPullParserUtil.isStartTag(var1, "Copyright")) {
            var2 = var1.nextText();
         } else {
            maybeSkipTag(var1);
         }
      } while (!XmlPullParserUtil.isEndTag(var1, "ProgramInformation"));

      return new ProgramInformation(var3, var4, var2, var5, var6);
   }

   protected RangedUri parseRangedUrl(XmlPullParser var1, String var2, String var3) {
      var2 = var1.getAttributeValue(null, var2);
      String var10 = var1.getAttributeValue(null, var3);
      long var4;
      if (var10 != null) {
         String[] var11 = var10.split("-");
         long var6 = Long.parseLong(var11[0]);
         var4 = var6;
         if (var11.length == 2) {
            long var8 = Long.parseLong(var11[1]) - var6 + 1L;
            return this.buildRangedUri(var2, var6, var8);
         }
      } else {
         var4 = 0L;
      }

      long var13 = -1L;
      return this.buildRangedUri(var2, var4, var13);
   }

   protected DashManifestParser.RepresentationInfo parseRepresentation(
      XmlPullParser var1,
      List<BaseUrl> var2,
      String var3,
      String var4,
      int var5,
      int var6,
      float var7,
      int var8,
      int var9,
      String var10,
      List<Descriptor> var11,
      List<Descriptor> var12,
      List<Descriptor> var13,
      List<Descriptor> var14,
      SegmentBase var15,
      long var16,
      long var18,
      long var20,
      long var22,
      long var24,
      boolean var26
   ) throws XmlPullParserException, IOException {
      String var36 = var1.getAttributeValue(null, "id");
      int var27 = parseInt(var1, "bandwidth", -1);
      String var37 = parseString(var1, "mimeType", var3);
      String var38 = parseString(var1, "codecs", var4);
      int var28 = parseInt(var1, "width", var5);
      int var29 = parseInt(var1, "height", var6);
      var7 = parseFrameRate(var1, var7);
      var9 = parseInt(var1, "audioSamplingRate", var9);
      ArrayList var34 = new ArrayList();
      ArrayList var41 = new ArrayList();
      ArrayList var35 = new ArrayList(var13);
      ArrayList var40 = new ArrayList(var14);
      ArrayList var33 = new ArrayList();
      var6 = var8;
      String var32 = null;
      boolean var42 = false;
      Object var47 = var15;
      ArrayList var48 = var35;

      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "BaseURL")) {
            long var30 = var20;
            boolean var45 = var42;
            if (!var42) {
               var30 = this.parseAvailabilityTimeOffsetUs(var1, var20);
               var45 = true;
            }

            var33.addAll(this.parseBaseUrl(var1, (List<BaseUrl>)var2, var26));
            var42 = var45;
            var20 = var30;
         } else if (XmlPullParserUtil.isStartTag(var1, "AudioChannelConfiguration")) {
            var6 = this.parseAudioChannelConfiguration(var1);
         } else if (XmlPullParserUtil.isStartTag(var1, "SegmentBase")) {
            var47 = this.parseSegmentBase(var1, (SegmentBase.SingleSegmentBase)var47);
         } else if (XmlPullParserUtil.isStartTag(var1, "SegmentList")) {
            var22 = this.parseAvailabilityTimeOffsetUs(var1, var22);
            var47 = this.parseSegmentList(var1, (SegmentBase.SegmentList)var47, var16, var18, var20, var22, var24);
         } else if (XmlPullParserUtil.isStartTag(var1, "SegmentTemplate")) {
            var22 = this.parseAvailabilityTimeOffsetUs(var1, var22);
            var47 = this.parseSegmentTemplate(var1, (SegmentBase.SegmentTemplate)var47, var14, var16, var18, var20, var22, var24);
         } else if (XmlPullParserUtil.isStartTag(var1, "ContentProtection")) {
            Pair var49 = this.parseContentProtection(var1);
            if (var49.first != null) {
               var32 = (String)var49.first;
            }

            if (var49.second != null) {
               var34.add((DrmInitData.SchemeData)var49.second);
            }
         } else if (XmlPullParserUtil.isStartTag(var1, "InbandEventStream")) {
            var41.add(parseDescriptor(var1, "InbandEventStream"));
         } else if (XmlPullParserUtil.isStartTag(var1, "EssentialProperty")) {
            var48.add(parseDescriptor(var1, "EssentialProperty"));
         } else if (XmlPullParserUtil.isStartTag(var1, "SupplementalProperty")) {
            var40.add(parseDescriptor(var1, "SupplementalProperty"));
         } else {
            maybeSkipTag(var1);
         }
      } while (!XmlPullParserUtil.isEndTag(var1, "Representation"));

      Format var39 = this.buildFormat(var36, var37, var28, var29, var7, var6, var9, var27, var10, var11, var12, var38, var48, var40);
      if (var47 == null) {
         var47 = new SegmentBase.SingleSegmentBase();
      }

      if (!var33.isEmpty()) {
         var2 = var33;
      }

      return new DashManifestParser.RepresentationInfo(var39, (List<BaseUrl>)var2, (SegmentBase)var47, var32, var34, var41, var48, var40, -1L);
   }

   protected int parseRoleFlagsFromAccessibilityDescriptors(List<Descriptor> var1) {
      int var2 = 0;
      int var3 = 0;

      while (var2 < var1.size()) {
         int var6;
         label19: {
            Descriptor var5 = (Descriptor)var1.get(var2);
            if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", var5.schemeIdUri)) {
               var6 = this.parseRoleFlagsFromDashRoleScheme(var5.value);
            } else {
               var6 = var3;
               if (!Ascii.equalsIgnoreCase("urn:tva:metadata:cs:AudioPurposeCS:2007", var5.schemeIdUri)) {
                  break label19;
               }

               var6 = this.parseTvaAudioPurposeCsValue(var5.value);
            }

            var6 = var3 | var6;
         }

         var2++;
         var3 = var6;
      }

      return var3;
   }

   protected int parseRoleFlagsFromDashRoleScheme(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         var1.hashCode();
         switch (var1) {
            case "subtitle":
            case "forced_subtitle":
            case "forced-subtitle":
               return 128;
            case "description":
               return 512;
            case "enhanced-audio-intelligibility":
               return 2048;
            case "alternate":
               return 2;
            case "dub":
               return 16;
            case "main":
               return 1;
            case "sign":
               return 256;
            case "caption":
               return 64;
            case "commentary":
               return 8;
            case "emergency":
               return 32;
            case "supplementary":
               return 4;
            default:
               return 0;
         }
      }
   }

   protected int parseRoleFlagsFromProperties(List<Descriptor> var1) {
      int var4 = 0;
      int var3 = 0;

      while (var4 < var1.size()) {
         int var2 = var3;
         if (Ascii.equalsIgnoreCase("http://dashif.org/guidelines/trickmode", ((Descriptor)var1.get(var4)).schemeIdUri)) {
            var2 = var3 | 16384;
         }

         var4++;
         var3 = var2;
      }

      return var3;
   }

   protected int parseRoleFlagsFromRoleDescriptors(List<Descriptor> var1) {
      int var4 = 0;
      int var3 = 0;

      while (var4 < var1.size()) {
         Descriptor var5 = (Descriptor)var1.get(var4);
         int var2 = var3;
         if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", var5.schemeIdUri)) {
            var2 = var3 | this.parseRoleFlagsFromDashRoleScheme(var5.value);
         }

         var4++;
         var3 = var2;
      }

      return var3;
   }

   protected SegmentBase.SingleSegmentBase parseSegmentBase(XmlPullParser var1, SegmentBase.SingleSegmentBase var2) throws XmlPullParserException, IOException {
      long var3;
      if (var2 != null) {
         var3 = var2.timescale;
      } else {
         var3 = 1L;
      }

      long var7 = parseLong(var1, "timescale", var3);
      long var5 = 0L;
      if (var2 != null) {
         var3 = var2.presentationTimeOffset;
      } else {
         var3 = 0L;
      }

      long var9 = parseLong(var1, "presentationTimeOffset", var3);
      if (var2 != null) {
         var3 = var2.indexStart;
      } else {
         var3 = 0L;
      }

      if (var2 != null) {
         var5 = var2.indexLength;
      }

      RangedUri var11 = null;
      String var12 = var1.getAttributeValue(null, "indexRange");
      if (var12 != null) {
         String[] var16 = var12.split("-");
         var3 = Long.parseLong(var16[0]);
         var5 = Long.parseLong(var16[1]) - var3 + 1L;
      }

      if (var2 != null) {
         var11 = var2.initialization;
      }

      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "Initialization")) {
            var13 = this.parseInitialization(var1);
         } else {
            maybeSkipTag(var1);
            var13 = var11;
         }

         var11 = var13;
      } while (!XmlPullParserUtil.isEndTag(var1, "SegmentBase"));

      return this.buildSingleSegmentBase(var13, var7, var9, var3, var5);
   }

   protected SegmentBase.SegmentList parseSegmentList(XmlPullParser var1, SegmentBase.SegmentList var2, long var3, long var5, long var7, long var9, long var11) throws XmlPullParserException, IOException {
      long var15 = 1L;
      long var13;
      if (var2 != null) {
         var13 = var2.timescale;
      } else {
         var13 = 1L;
      }

      long var17 = parseLong(var1, "timescale", var13);
      if (var2 != null) {
         var13 = var2.presentationTimeOffset;
      } else {
         var13 = 0L;
      }

      long var19 = parseLong(var1, "presentationTimeOffset", var13);
      if (var2 != null) {
         var13 = var2.duration;
      } else {
         var13 = -9223372036854775807L;
      }

      long var21 = parseLong(var1, "duration", var13);
      var13 = var15;
      if (var2 != null) {
         var13 = var2.startNumber;
      }

      var13 = parseLong(var1, "startNumber", var13);
      var7 = getFinalAvailabilityTimeOffset(var7, var9);
      List var28 = null;
      ArrayList var26 = null;
      RangedUri var27 = null;

      List var23;
      RangedUri var24;
      ArrayList var25;
      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "Initialization")) {
            var24 = this.parseInitialization(var1);
            var23 = var28;
            var25 = var26;
         } else if (XmlPullParserUtil.isStartTag(var1, "SegmentTimeline")) {
            var23 = this.parseSegmentTimeline(var1, var17, var5);
            var25 = var26;
            var24 = var27;
         } else if (XmlPullParserUtil.isStartTag(var1, "SegmentURL")) {
            var25 = var26;
            if (var26 == null) {
               var25 = new ArrayList();
            }

            var25.add(this.parseSegmentUrl(var1));
            var23 = var28;
            var24 = var27;
         } else {
            maybeSkipTag(var1);
            var24 = var27;
            var25 = var26;
            var23 = var28;
         }

         var28 = var23;
         var26 = var25;
         var27 = var24;
      } while (!XmlPullParserUtil.isEndTag(var1, "SegmentList"));

      List var36 = var23;
      Object var29 = var25;
      RangedUri var35 = var24;
      if (var2 != null) {
         if (var24 == null) {
            var24 = var2.initialization;
         }

         if (var23 == null) {
            var23 = var2.segmentTimeline;
         }

         if (var25 != null) {
            var36 = var23;
            var29 = var25;
            var35 = var24;
         } else {
            var29 = var2.mediaSegments;
            var35 = var24;
            var36 = var23;
         }
      }

      return this.buildSegmentList(var35, var17, var19, var13, var21, var36, var7, (List<RangedUri>)var29, var11, var3);
   }

   protected SegmentBase.SegmentTemplate parseSegmentTemplate(
      XmlPullParser var1, SegmentBase.SegmentTemplate var2, List<Descriptor> var3, long var4, long var6, long var8, long var10, long var12
   ) throws XmlPullParserException, IOException {
      long var16 = 1L;
      long var14;
      if (var2 != null) {
         var14 = var2.timescale;
      } else {
         var14 = 1L;
      }

      long var18 = parseLong(var1, "timescale", var14);
      if (var2 != null) {
         var14 = var2.presentationTimeOffset;
      } else {
         var14 = 0L;
      }

      long var20 = parseLong(var1, "presentationTimeOffset", var14);
      if (var2 != null) {
         var14 = var2.duration;
      } else {
         var14 = -9223372036854775807L;
      }

      long var22 = parseLong(var1, "duration", var14);
      var14 = var16;
      if (var2 != null) {
         var14 = var2.startNumber;
      }

      var16 = parseLong(var1, "startNumber", var14);
      var14 = parseLastSegmentNumberSupplementalProperty(var3);
      var8 = getFinalAvailabilityTimeOffset(var8, var10);
      List var24 = null;
      UrlTemplate var29;
      if (var2 != null) {
         var29 = var2.mediaTemplate;
      } else {
         var29 = null;
      }

      UrlTemplate var26 = this.parseUrlTemplate(var1, "media", var29);
      UrlTemplate var30;
      if (var2 != null) {
         var30 = var2.initializationTemplate;
      } else {
         var30 = null;
      }

      UrlTemplate var27 = this.parseUrlTemplate(var1, "initialization", var30);
      RangedUri var31 = null;

      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "Initialization")) {
            var31 = this.parseInitialization(var1);
         } else if (XmlPullParserUtil.isStartTag(var1, "SegmentTimeline")) {
            var24 = this.parseSegmentTimeline(var1, var18, var6);
         } else {
            maybeSkipTag(var1);
         }
      } while (!XmlPullParserUtil.isEndTag(var1, "SegmentTemplate"));

      List var28 = var24;
      RangedUri var25 = var31;
      if (var2 != null) {
         if (var31 == null) {
            var31 = var2.initialization;
         }

         if (var24 != null) {
            var28 = var24;
            var25 = var31;
         } else {
            var28 = var2.segmentTimeline;
            var25 = var31;
         }
      }

      return this.buildSegmentTemplate(var25, var18, var20, var16, var14, var22, var28, var8, var27, var26, var12, var4);
   }

   protected List<SegmentBase.SegmentTimelineElement> parseSegmentTimeline(XmlPullParser var1, long var2, long var4) throws XmlPullParserException, IOException {
      ArrayList var18 = new ArrayList();
      long var10 = 0L;
      long var14 = -9223372036854775807L;
      boolean var8 = false;
      int var6 = 0;

      boolean var7;
      int var9;
      long var20;
      long var22;
      do {
         var1.next();
         if (XmlPullParserUtil.isStartTag(var1, "S")) {
            var22 = parseLong(var1, "t", -9223372036854775807L);
            var20 = var10;
            if (var8) {
               var20 = this.addSegmentTimelineElementsToList(var18, var10, var14, var6, var22);
            }

            if (var22 != -9223372036854775807L) {
               var10 = var22;
            } else {
               var10 = var20;
            }

            var14 = parseLong(var1, "d", -9223372036854775807L);
            var9 = parseInt(var1, "r", 0);
            var7 = true;
            var20 = var10;
            var22 = var14;
         } else {
            maybeSkipTag(var1);
            var9 = var6;
            var22 = var14;
            var20 = var10;
            var7 = var8;
         }

         var8 = var7;
         var10 = var20;
         var14 = var22;
         var6 = var9;
      } while (!XmlPullParserUtil.isEndTag(var1, "SegmentTimeline"));

      if (var7) {
         this.addSegmentTimelineElementsToList(var18, var20, var22, var9, Util.scaleLargeTimestamp(var4, var2, 1000L));
      }

      return var18;
   }

   protected RangedUri parseSegmentUrl(XmlPullParser var1) {
      return this.parseRangedUrl(var1, "media", "mediaRange");
   }

   protected int parseSelectionFlagsFromDashRoleScheme(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         var1.hashCode();
         return !var1.equals("forced_subtitle") && !var1.equals("forced-subtitle") ? 0 : 2;
      }
   }

   protected int parseSelectionFlagsFromRoleDescriptors(List<Descriptor> var1) {
      int var2 = 0;
      int var3 = 0;

      while (var2 < var1.size()) {
         Descriptor var5 = (Descriptor)var1.get(var2);
         int var4 = var3;
         if (Ascii.equalsIgnoreCase("urn:mpeg:dash:role:2011", var5.schemeIdUri)) {
            var4 = var3 | this.parseSelectionFlagsFromDashRoleScheme(var5.value);
         }

         var2++;
         var3 = var4;
      }

      return var3;
   }

   protected ServiceDescriptionElement parseServiceDescription(XmlPullParser var1) throws XmlPullParserException, IOException {
      long var6 = -9223372036854775807L;
      long var8 = -9223372036854775807L;
      long var12 = var8;
      float var3 = -Float.MAX_VALUE;
      float var2 = -Float.MAX_VALUE;

      while (true) {
         var1.next();
         long var4;
         long var10;
         long var14;
         if (XmlPullParserUtil.isStartTag(var1, "Latency")) {
            var4 = parseLong(var1, "target", -9223372036854775807L);
            var10 = parseLong(var1, "min", -9223372036854775807L);
            var14 = parseLong(var1, "max", -9223372036854775807L);
         } else {
            var4 = var6;
            var10 = var8;
            var14 = var12;
            if (XmlPullParserUtil.isStartTag(var1, "PlaybackRate")) {
               var3 = parseFloat(var1, "min", -Float.MAX_VALUE);
               var2 = parseFloat(var1, "max", -Float.MAX_VALUE);
               var14 = var12;
               var10 = var8;
               var4 = var6;
            }
         }

         if (XmlPullParserUtil.isEndTag(var1, "ServiceDescription")) {
            return new ServiceDescriptionElement(var4, var10, var14, var3, var2);
         }

         var8 = var10;
         var12 = var14;
         var6 = var4;
      }
   }

   protected int parseTvaAudioPurposeCsValue(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         var1.hashCode();
         switch (var1) {
            case "1":
               return 512;
            case "2":
               return 2048;
            case "3":
               return 4;
            case "4":
               return 8;
            case "6":
               return 1;
            default:
               return 0;
         }
      }
   }

   protected UrlTemplate parseUrlTemplate(XmlPullParser var1, String var2, UrlTemplate var3) {
      String var4 = var1.getAttributeValue(null, var2);
      return var4 != null ? UrlTemplate.compile(var4) : var3;
   }

   protected UtcTimingElement parseUtcTiming(XmlPullParser var1) {
      return this.buildUtcTimingElement(var1.getAttributeValue(null, "schemeIdUri"), var1.getAttributeValue(null, "value"));
   }

   protected static final class RepresentationInfo {
      public final ImmutableList<BaseUrl> baseUrls;
      public final ArrayList<DrmInitData.SchemeData> drmSchemeDatas;
      public final String drmSchemeType;
      public final List<Descriptor> essentialProperties;
      public final Format format;
      public final ArrayList<Descriptor> inbandEventStreams;
      public final long revisionId;
      public final SegmentBase segmentBase;
      public final List<Descriptor> supplementalProperties;

      public RepresentationInfo(
         Format var1,
         List<BaseUrl> var2,
         SegmentBase var3,
         String var4,
         ArrayList<DrmInitData.SchemeData> var5,
         ArrayList<Descriptor> var6,
         List<Descriptor> var7,
         List<Descriptor> var8,
         long var9
      ) {
         this.format = var1;
         this.baseUrls = ImmutableList.copyOf(var2);
         this.segmentBase = var3;
         this.drmSchemeType = var4;
         this.drmSchemeDatas = var5;
         this.inbandEventStreams = var6;
         this.essentialProperties = var7;
         this.supplementalProperties = var8;
         this.revisionId = var9;
      }
   }
}
