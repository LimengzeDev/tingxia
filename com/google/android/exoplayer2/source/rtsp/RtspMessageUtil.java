package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.common.base.Joiner;
import com.google.common.base.Strings;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.UnmodifiableIterator;
import com.google.common.collect.ImmutableList.Builder;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class RtspMessageUtil {
   private static final Pattern CONTENT_LENGTH_HEADER_PATTERN = Pattern.compile("Content-Length:\\s?(\\d+)", 2);
   private static final String CRLF = new String(new byte[]{13, 10});
   public static final long DEFAULT_RTSP_TIMEOUT_MS = 60000L;
   private static final String LF = new String(new byte[]{10});
   private static final Pattern REQUEST_LINE_PATTERN = Pattern.compile("([A-Z_]+) (.*) RTSP/1\\.0");
   private static final String RTSP_VERSION = "RTSP/1.0";
   private static final Pattern SESSION_HEADER_PATTERN = Pattern.compile("([\\w$\\-_.+]+)(?:;\\s?timeout=(\\d+))?");
   private static final Pattern STATUS_LINE_PATTERN = Pattern.compile("RTSP/1\\.0 (\\d+) (.+)");
   private static final Pattern WWW_AUTHENTICATION_HEADER_BASIC_PATTERN = Pattern.compile("Basic realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"");
   private static final Pattern WWW_AUTHENTICATION_HEADER_DIGEST_PATTERN = Pattern.compile(
      "Digest realm=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\",\\s?(?:domain=\"(.+)\",\\s?)?nonce=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\"(?:,\\s?opaque=\"([^\"\\x00-\\x08\\x0A-\\x1f\\x7f]+)\")?"
   );

   private RtspMessageUtil() {
   }

   public static byte[] convertMessageToByteArray(List<String> var0) {
      return Joiner.on(CRLF).join(var0).getBytes(RtspMessageChannel.CHARSET);
   }

   private static String getRtspStatusReasonPhrase(int var0) {
      if (var0 != 200) {
         if (var0 != 461) {
            if (var0 != 500) {
               if (var0 != 505) {
                  if (var0 != 301) {
                     if (var0 != 302) {
                        if (var0 != 400) {
                           if (var0 != 401) {
                              if (var0 != 404) {
                                 if (var0 != 405) {
                                    switch (var0) {
                                       case 454:
                                          return "Session Not Found";
                                       case 455:
                                          return "Method Not Valid In This State";
                                       case 456:
                                          return "Header Field Not Valid";
                                       case 457:
                                          return "Invalid Range";
                                       default:
                                          throw new IllegalArgumentException();
                                    }
                                 } else {
                                    return "Method Not Allowed";
                                 }
                              } else {
                                 return "Not Found";
                              }
                           } else {
                              return "Unauthorized";
                           }
                        } else {
                           return "Bad Request";
                        }
                     } else {
                        return "Move Temporarily";
                     }
                  } else {
                     return "Move Permanently";
                  }
               } else {
                  return "RTSP Version Not Supported";
               }
            } else {
               return "Internal Server Error";
            }
         } else {
            return "Unsupported Transport";
         }
      } else {
         return "OK";
      }
   }

   public static byte[] getStringBytes(String var0) {
      return var0.getBytes(RtspMessageChannel.CHARSET);
   }

   public static boolean isRtspResponse(List<String> var0) {
      return STATUS_LINE_PATTERN.matcher((CharSequence)var0.get(0)).matches();
   }

   public static boolean isRtspStartLine(String var0) {
      boolean var1;
      if (!REQUEST_LINE_PATTERN.matcher(var0).matches() && !STATUS_LINE_PATTERN.matcher(var0).matches()) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   public static long parseContentLengthHeader(String var0) throws ParserException {
      try {
         Matcher var3 = CONTENT_LENGTH_HEADER_PATTERN.matcher(var0);
         return var3.find() ? Long.parseLong((String)Assertions.checkNotNull(var3.group(1))) : -1L;
      } catch (NumberFormatException var4) {
         throw ParserException.createForMalformedManifest(var0, var4);
      }
   }

   public static int parseInt(String var0) throws ParserException {
      try {
         return Integer.parseInt(var0);
      } catch (NumberFormatException var3) {
         throw ParserException.createForMalformedManifest(var0, var3);
      }
   }

   private static int parseMethodString(String var0) {
      var0.hashCode();
      int var2 = var0.hashCode();
      byte var1 = -1;
      switch (var2) {
         case -1881579439:
            if (var0.equals("RECORD")) {
               var1 = 0;
            }
            break;
         case -880847356:
            if (var0.equals("TEARDOWN")) {
               var1 = 1;
            }
            break;
         case -702888512:
            if (var0.equals("GET_PARAMETER")) {
               var1 = 2;
            }
            break;
         case -531492226:
            if (var0.equals("OPTIONS")) {
               var1 = 3;
            }
            break;
         case -84360524:
            if (var0.equals("PLAY_NOTIFY")) {
               var1 = 4;
            }
            break;
         case 2458420:
            if (var0.equals("PLAY")) {
               var1 = 5;
            }
            break;
         case 6481884:
            if (var0.equals("REDIRECT")) {
               var1 = 6;
            }
            break;
         case 71242700:
            if (var0.equals("SET_PARAMETER")) {
               var1 = 7;
            }
            break;
         case 75902422:
            if (var0.equals("PAUSE")) {
               var1 = 8;
            }
            break;
         case 78791261:
            if (var0.equals("SETUP")) {
               var1 = 9;
            }
            break;
         case 133006441:
            if (var0.equals("ANNOUNCE")) {
               var1 = 10;
            }
            break;
         case 1800840907:
            if (var0.equals("DESCRIBE")) {
               var1 = 11;
            }
      }

      switch (var1) {
         case 0:
            return 8;
         case 1:
            return 12;
         case 2:
            return 3;
         case 3:
            return 4;
         case 4:
            return 7;
         case 5:
            return 6;
         case 6:
            return 9;
         case 7:
            return 11;
         case 8:
            return 5;
         case 9:
            return 10;
         case 10:
            return 1;
         case 11:
            return 2;
         default:
            throw new IllegalArgumentException();
      }
   }

   public static ImmutableList<Integer> parsePublicHeader(String var0) {
      if (var0 == null) {
         return ImmutableList.of();
      } else {
         Builder var3 = new Builder();
         String[] var4 = Util.split(var0, ",\\s?");
         int var2 = var4.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3.add(parseMethodString(var4[var1]));
         }

         return var3.build();
      }
   }

   public static RtspRequest parseRequest(List<String> var0) {
      Pattern var4 = REQUEST_LINE_PATTERN;
      boolean var3 = false;
      Matcher var6 = var4.matcher((CharSequence)var0.get(0));
      Assertions.checkArgument(var6.matches());
      int var1 = parseMethodString((String)Assertions.checkNotNull(var6.group(1)));
      Uri var5 = Uri.parse((String)Assertions.checkNotNull(var6.group(2)));
      int var2 = var0.indexOf("");
      if (var2 > 0) {
         var3 = true;
      }

      Assertions.checkArgument(var3);
      List var7 = var0.subList(1, var2);
      return new RtspRequest(var5, var1, new RtspHeaders.Builder().addAll(var7).build(), Joiner.on(CRLF).join(var0.subList(var2 + 1, var0.size())));
   }

   public static RtspResponse parseResponse(List<String> var0) {
      Pattern var4 = STATUS_LINE_PATTERN;
      boolean var3 = false;
      Matcher var5 = var4.matcher((CharSequence)var0.get(0));
      Assertions.checkArgument(var5.matches());
      int var2 = Integer.parseInt((String)Assertions.checkNotNull(var5.group(1)));
      int var1 = var0.indexOf("");
      if (var1 > 0) {
         var3 = true;
      }

      Assertions.checkArgument(var3);
      List var6 = var0.subList(1, var1);
      return new RtspResponse(var2, new RtspHeaders.Builder().addAll(var6).build(), Joiner.on(CRLF).join(var0.subList(var1 + 1, var0.size())));
   }

   public static RtspMessageUtil.RtspSessionHeader parseSessionHeader(String var0) throws ParserException {
      Matcher var5 = SESSION_HEADER_PATTERN.matcher(var0);
      if (var5.matches()) {
         String var4 = (String)Assertions.checkNotNull(var5.group(1));
         long var2 = 60000L;
         String var7 = var5.group(2);
         if (var7 != null) {
            int var1;
            try {
               var1 = Integer.parseInt(var7);
            } catch (NumberFormatException var6) {
               throw ParserException.createForMalformedManifest(var0, var6);
            }

            var2 = (long)var1 * 1000L;
         }

         return new RtspMessageUtil.RtspSessionHeader(var4, var2);
      } else {
         throw ParserException.createForMalformedManifest(var0, null);
      }
   }

   public static RtspMessageUtil.RtspAuthUserInfo parseUserInfo(Uri var0) {
      String var1 = var0.getUserInfo();
      RtspMessageUtil.RtspAuthUserInfo var2 = null;
      if (var1 == null) {
         return null;
      } else {
         if (var1.contains(":")) {
            String[] var3 = Util.splitAtFirst(var1, ":");
            var2 = new RtspMessageUtil.RtspAuthUserInfo(var3[0], var3[1]);
         }

         return var2;
      }
   }

   public static RtspAuthenticationInfo parseWwwAuthenticateHeader(String var0) throws ParserException {
      Matcher var1 = WWW_AUTHENTICATION_HEADER_DIGEST_PATTERN.matcher(var0);
      if (var1.find()) {
         return new RtspAuthenticationInfo(
            2, (String)Assertions.checkNotNull(var1.group(1)), (String)Assertions.checkNotNull(var1.group(3)), Strings.nullToEmpty(var1.group(4))
         );
      } else {
         var1 = WWW_AUTHENTICATION_HEADER_BASIC_PATTERN.matcher(var0);
         if (var1.matches()) {
            return new RtspAuthenticationInfo(1, (String)Assertions.checkNotNull(var1.group(1)), "", "");
         } else {
            var0 = String.valueOf(var0);
            if (var0.length() != 0) {
               var0 = "Invalid WWW-Authenticate header ".concat(var0);
            } else {
               var0 = new String("Invalid WWW-Authenticate header ");
            }

            throw ParserException.createForMalformedManifest(var0, null);
         }
      }
   }

   public static Uri removeUserInfo(Uri var0) {
      if (var0.getUserInfo() == null) {
         return var0;
      } else {
         String var1 = (String)Assertions.checkNotNull(var0.getAuthority());
         Assertions.checkArgument(var1.contains("@"));
         var1 = Util.split(var1, "@")[1];
         return var0.buildUpon().encodedAuthority(var1).build();
      }
   }

   public static ImmutableList<String> serializeRequest(RtspRequest var0) {
      boolean var2;
      if (var0.headers.get("CSeq") != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      Builder var7 = new Builder();
      var7.add(Util.formatInvariant("%s %s %s", new Object[]{toMethodString(var0.method), var0.uri, "RTSP/1.0"}));
      ImmutableListMultimap var3 = var0.headers.asMultiMap();
      UnmodifiableIterator var4 = var3.keySet().iterator();

      while (var4.hasNext()) {
         String var5 = (String)var4.next();
         ImmutableList var6 = var3.get(var5);

         for (int var1 = 0; var1 < var6.size(); var1++) {
            var7.add(Util.formatInvariant("%s: %s", new Object[]{var5, var6.get(var1)}));
         }
      }

      var7.add("");
      var7.add(var0.messageBody);
      return var7.build();
   }

   public static ImmutableList<String> serializeResponse(RtspResponse var0) {
      boolean var2;
      if (var0.headers.get("CSeq") != null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkArgument(var2);
      Builder var7 = new Builder();
      var7.add(Util.formatInvariant("%s %s %s", new Object[]{"RTSP/1.0", var0.status, getRtspStatusReasonPhrase(var0.status)}));
      ImmutableListMultimap var4 = var0.headers.asMultiMap();
      UnmodifiableIterator var5 = var4.keySet().iterator();

      while (var5.hasNext()) {
         String var6 = (String)var5.next();
         ImmutableList var3 = var4.get(var6);

         for (int var1 = 0; var1 < var3.size(); var1++) {
            var7.add(Util.formatInvariant("%s: %s", new Object[]{var6, var3.get(var1)}));
         }
      }

      var7.add("");
      var7.add(var0.messageBody);
      return var7.build();
   }

   public static String[] splitRtspMessageBody(String var0) {
      String var1 = CRLF;
      if (!var0.contains(var1)) {
         var1 = LF;
      }

      return Util.split(var0, var1);
   }

   public static String toMethodString(int var0) {
      switch (var0) {
         case 1:
            return "ANNOUNCE";
         case 2:
            return "DESCRIBE";
         case 3:
            return "GET_PARAMETER";
         case 4:
            return "OPTIONS";
         case 5:
            return "PAUSE";
         case 6:
            return "PLAY";
         case 7:
            return "PLAY_NOTIFY";
         case 8:
            return "RECORD";
         case 9:
            return "REDIRECT";
         case 10:
            return "SETUP";
         case 11:
            return "SET_PARAMETER";
         case 12:
            return "TEARDOWN";
         default:
            throw new IllegalStateException();
      }
   }

   public static final class RtspAuthUserInfo {
      public final String password;
      public final String username;

      public RtspAuthUserInfo(String var1, String var2) {
         this.username = var1;
         this.password = var2;
      }
   }

   public static final class RtspSessionHeader {
      public final String sessionId;
      public final long timeoutMs;

      public RtspSessionHeader(String var1, long var2) {
         this.sessionId = var1;
         this.timeoutMs = var2;
      }
   }
}
