package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Strings;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class SessionDescriptionParser {
   private static final Pattern ATTRIBUTE_PATTERN = Pattern.compile("([\\x21\\x23-\\x27\\x2a\\x2b\\x2d\\x2e\\x30-\\x39\\x41-\\x5a\\x5e-\\x7e]+)(?::(.*))?");
   private static final String ATTRIBUTE_TYPE = "a";
   private static final String BANDWIDTH_TYPE = "b";
   private static final String CONNECTION_TYPE = "c";
   private static final String EMAIL_TYPE = "e";
   private static final String INFORMATION_TYPE = "i";
   private static final String KEY_TYPE = "k";
   private static final Pattern MEDIA_DESCRIPTION_PATTERN = Pattern.compile("(\\S+)\\s(\\S+)\\s(\\S+)\\s(\\S+)");
   private static final String MEDIA_TYPE = "m";
   private static final String ORIGIN_TYPE = "o";
   private static final String PHONE_NUMBER_TYPE = "p";
   private static final String REPEAT_TYPE = "r";
   private static final Pattern SDP_LINE_PATTERN = Pattern.compile("([a-z])=\\s?(.+)");
   private static final String SESSION_TYPE = "s";
   private static final String TIMING_TYPE = "t";
   private static final String URI_TYPE = "u";
   private static final String VERSION_TYPE = "v";
   private static final String ZONE_TYPE = "z";

   private SessionDescriptionParser() {
   }

   private static void addMediaDescriptionToSession(SessionDescription.Builder var0, MediaDescription.Builder var1) throws ParserException {
      try {
         var0.addMediaDescription(var1.build());
         return;
      } catch (IllegalArgumentException var2) {
         var4 = var2;
      } catch (IllegalStateException var3) {
         var4 = var3;
      }

      throw ParserException.createForMalformedManifest(null, (Throwable)var4);
   }

   public static SessionDescription parse(String var0) throws ParserException {
      SessionDescription.Builder var5 = new SessionDescription.Builder();
      String[] var6 = RtspMessageUtil.splitRtspMessageBody(var0);
      int var3 = var6.length;
      MediaDescription.Builder var12 = null;

      for (int var2 = 0; var2 < var3; var2++) {
         String var7 = var6[var2];
         if (!"".equals(var7)) {
            Matcher var9 = SDP_LINE_PATTERN.matcher(var7);
            if (!var9.matches()) {
               var0 = String.valueOf(var7);
               if (var0.length() != 0) {
                  var0 = "Malformed SDP line: ".concat(var0);
               } else {
                  var0 = new String("Malformed SDP line: ");
               }

               throw ParserException.createForMalformedManifest(var0, null);
            }

            String var8 = (String)Assertions.checkNotNull(var9.group(1));
            String var23 = (String)Assertions.checkNotNull(var9.group(2));
            switch (var8) {
               case "v":
                  if (!"0".equals(var23)) {
                     throw ParserException.createForMalformedManifest(String.format("SDP version %s is not supported.", var23), null);
                  }
                  break;
               case "o":
                  var5.setOrigin(var23);
                  break;
               case "s":
                  var5.setSessionName(var23);
                  break;
               case "i":
                  if (var12 == null) {
                     var5.setSessionInfo(var23);
                  } else {
                     var12.setMediaTitle(var23);
                  }
                  break;
               case "u":
                  var5.setUri(Uri.parse(var23));
                  break;
               case "e":
                  var5.setEmailAddress(var23);
                  break;
               case "p":
                  var5.setPhoneNumber(var23);
                  break;
               case "c":
                  if (var12 == null) {
                     var5.setConnection(var23);
                  } else {
                     var12.setConnection(var23);
                  }
                  break;
               case "b":
                  String[] var20 = Util.split(var23, ":\\s?");
                  boolean var4;
                  if (var20.length == 2) {
                     var4 = true;
                  } else {
                     var4 = false;
                  }

                  Assertions.checkArgument(var4);
                  int var18 = Integer.parseInt(var20[1]);
                  if (var12 == null) {
                     var5.setBitrate(var18 * 1000);
                  } else {
                     var12.setBitrate(var18 * 1000);
                  }
                  break;
               case "t":
                  var5.setTiming(var23);
                  break;
               case "k":
                  if (var12 == null) {
                     var5.setKey(var23);
                  } else {
                     var12.setKey(var23);
                  }
                  break;
               case "a":
                  Matcher var21 = ATTRIBUTE_PATTERN.matcher(var23);
                  if (!var21.matches()) {
                     var0 = String.valueOf(var7);
                     if (var0.length() != 0) {
                        var0 = "Malformed Attribute line: ".concat(var0);
                     } else {
                        var0 = new String("Malformed Attribute line: ");
                     }

                     throw ParserException.createForMalformedManifest(var0, null);
                  }

                  var7 = (String)Assertions.checkNotNull(var21.group(1));
                  var8 = Strings.nullToEmpty(var21.group(2));
                  if (var12 == null) {
                     var5.addAttribute(var7, var8);
                  } else {
                     var12.addAttribute(var7, var8);
                  }
                  break;
               case "m":
                  if (var12 != null) {
                     addMediaDescriptionToSession(var5, var12);
                  }

                  var12 = parseMediaDescriptionLine(var23);
            }
         }
      }

      if (var12 != null) {
         addMediaDescriptionToSession(var5, var12);
      }

      try {
         return var5.build();
      } catch (IllegalArgumentException var10) {
         var17 = var10;
      } catch (IllegalStateException var11) {
         var17 = var11;
      }

      throw ParserException.createForMalformedManifest(null, (Throwable)var17);
   }

   private static MediaDescription.Builder parseMediaDescriptionLine(String var0) throws ParserException {
      Matcher var4 = MEDIA_DESCRIPTION_PATTERN.matcher(var0);
      if (!var4.matches()) {
         var0 = String.valueOf(var0);
         if (var0.length() != 0) {
            var0 = "Malformed SDP media description line: ".concat(var0);
         } else {
            var0 = new String("Malformed SDP media description line: ");
         }

         throw ParserException.createForMalformedManifest(var0, null);
      } else {
         String var2 = (String)Assertions.checkNotNull(var4.group(1));
         String var1 = (String)Assertions.checkNotNull(var4.group(2));
         String var3 = (String)Assertions.checkNotNull(var4.group(3));
         String var10 = (String)Assertions.checkNotNull(var4.group(4));

         try {
            return new MediaDescription.Builder(var2, Integer.parseInt(var1), var3, Integer.parseInt(var10));
         } catch (NumberFormatException var5) {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Malformed SDP media description line: ".concat(var0);
            } else {
               var0 = new String("Malformed SDP media description line: ");
            }

            throw ParserException.createForMalformedManifest(var0, var5);
         }
      }
   }
}
