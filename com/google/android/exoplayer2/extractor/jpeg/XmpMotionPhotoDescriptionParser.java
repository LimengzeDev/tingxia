package com.google.android.exoplayer2.extractor.jpeg;

import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.XmlPullParserUtil;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableList.Builder;
import java.io.IOException;
import java.io.StringReader;
import org.xmlpull.v1.XmlPullParser;
import org.xmlpull.v1.XmlPullParserException;
import org.xmlpull.v1.XmlPullParserFactory;

final class XmpMotionPhotoDescriptionParser {
   private static final String[] DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES = new String[]{"Camera:MicroVideoOffset", "GCamera:MicroVideoOffset"};
   private static final String[] DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES = new String[]{
      "Camera:MotionPhotoPresentationTimestampUs",
      "GCamera:MotionPhotoPresentationTimestampUs",
      "Camera:MicroVideoPresentationTimestampUs",
      "GCamera:MicroVideoPresentationTimestampUs"
   };
   private static final String[] MOTION_PHOTO_ATTRIBUTE_NAMES = new String[]{
      "Camera:MotionPhoto", "GCamera:MotionPhoto", "Camera:MicroVideo", "GCamera:MicroVideo"
   };
   private static final String TAG = "MotionPhotoXmpParser";

   private XmpMotionPhotoDescriptionParser() {
   }

   public static MotionPhotoDescription parse(String var0) throws IOException {
      try {
         return parseInternal(var0);
      } catch (ParserException | NumberFormatException | XmlPullParserException var1) {
         Log.w("MotionPhotoXmpParser", "Ignoring unexpected XMP metadata");
         return null;
      }
   }

   private static MotionPhotoDescription parseInternal(String var0) throws XmlPullParserException, IOException {
      XmlPullParser var6 = XmlPullParserFactory.newInstance().newPullParser();
      var6.setInput(new StringReader(var0));
      var6.next();
      if (XmlPullParserUtil.isStartTag(var6, "x:xmpmeta")) {
         long var3 = -9223372036854775807L;
         ImmutableList var5 = ImmutableList.of();

         long var1;
         do {
            var6.next();
            if (XmlPullParserUtil.isStartTag(var6, "rdf:Description")) {
               if (!parseMotionPhotoFlagFromDescription(var6)) {
                  return null;
               }

               var1 = parseMotionPhotoPresentationTimestampUsFromDescription(var6);
               var7 = parseMicroVideoOffsetFromDescription(var6);
            } else if (XmlPullParserUtil.isStartTag(var6, "Container:Directory")) {
               var7 = parseMotionPhotoV1Directory(var6, "Container", "Item");
               var1 = var3;
            } else {
               var7 = var5;
               var1 = var3;
               if (XmlPullParserUtil.isStartTag(var6, "GContainer:Directory")) {
                  var7 = parseMotionPhotoV1Directory(var6, "GContainer", "GContainerItem");
                  var1 = var3;
               }
            }

            var5 = var7;
            var3 = var1;
         } while (!XmlPullParserUtil.isEndTag(var6, "x:xmpmeta"));

         return var7.isEmpty() ? null : new MotionPhotoDescription(var1, var7);
      } else {
         throw ParserException.createForMalformedContainer("Couldn't find xmp metadata", null);
      }
   }

   private static ImmutableList<MotionPhotoDescription.ContainerItem> parseMicroVideoOffsetFromDescription(XmlPullParser var0) {
      String[] var5 = DESCRIPTION_MICRO_VIDEO_OFFSET_ATTRIBUTE_NAMES;
      int var2 = var5.length;

      for (int var1 = 0; var1 < var2; var1++) {
         String var6 = XmlPullParserUtil.getAttributeValue(var0, var5[var1]);
         if (var6 != null) {
            long var3 = Long.parseLong(var6);
            return ImmutableList.of(
               new MotionPhotoDescription.ContainerItem("image/jpeg", "Primary", 0L, 0L),
               new MotionPhotoDescription.ContainerItem("video/mp4", "MotionPhoto", var3, 0L)
            );
         }
      }

      return ImmutableList.of();
   }

   private static boolean parseMotionPhotoFlagFromDescription(XmlPullParser var0) {
      String[] var4 = MOTION_PHOTO_ATTRIBUTE_NAMES;
      int var2 = var4.length;
      boolean var3 = false;

      for (int var1 = 0; var1 < var2; var1++) {
         String var5 = XmlPullParserUtil.getAttributeValue(var0, var4[var1]);
         if (var5 != null) {
            if (Integer.parseInt(var5) == 1) {
               var3 = true;
            }

            return var3;
         }
      }

      return false;
   }

   private static long parseMotionPhotoPresentationTimestampUsFromDescription(XmlPullParser var0) {
      String[] var8 = DESCRIPTION_MOTION_PHOTO_PRESENTATION_TIMESTAMP_ATTRIBUTE_NAMES;
      int var2 = var8.length;
      int var1 = 0;

      while (true) {
         long var5 = -9223372036854775807L;
         if (var1 >= var2) {
            return -9223372036854775807L;
         }

         String var7 = XmlPullParserUtil.getAttributeValue(var0, var8[var1]);
         if (var7 != null) {
            long var3 = Long.parseLong(var7);
            if (var3 == -1L) {
               var3 = var5;
            }

            return var3;
         }

         var1++;
      }
   }

   private static ImmutableList<MotionPhotoDescription.ContainerItem> parseMotionPhotoV1Directory(XmlPullParser var0, String var1, String var2) throws XmlPullParserException, IOException {
      Builder var8 = ImmutableList.builder();
      String var7 = String.valueOf(var1).concat(":Item");
      var1 = String.valueOf(var1).concat(":Directory");

      do {
         var0.next();
         if (XmlPullParserUtil.isStartTag(var0, var7)) {
            String var9 = String.valueOf(var2).concat(":Mime");
            String var12 = String.valueOf(var2).concat(":Semantic");
            String var11 = String.valueOf(var2).concat(":Length");
            String var10 = String.valueOf(var2).concat(":Padding");
            var9 = XmlPullParserUtil.getAttributeValue(var0, var9);
            var12 = XmlPullParserUtil.getAttributeValue(var0, var12);
            var11 = XmlPullParserUtil.getAttributeValue(var0, var11);
            var10 = XmlPullParserUtil.getAttributeValue(var0, var10);
            if (var9 == null || var12 == null) {
               return ImmutableList.of();
            }

            long var3;
            if (var11 != null) {
               var3 = Long.parseLong(var11);
            } else {
               var3 = 0L;
            }

            long var5;
            if (var10 != null) {
               var5 = Long.parseLong(var10);
            } else {
               var5 = 0L;
            }

            var8.add(new MotionPhotoDescription.ContainerItem(var9, var12, var3, var5));
         }
      } while (!XmlPullParserUtil.isEndTag(var0, var1));

      return var8.build();
   }
}
