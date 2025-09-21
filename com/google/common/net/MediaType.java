package com.google.common.net;

import com.google.common.base.Ascii;
import com.google.common.base.CharMatcher;
import com.google.common.base.Charsets;
import com.google.common.base.Function;
import com.google.common.base.Joiner;
import com.google.common.base.MoreObjects;
import com.google.common.base.Objects;
import com.google.common.base.Optional;
import com.google.common.base.Preconditions;
import com.google.common.collect.ImmutableListMultimap;
import com.google.common.collect.ImmutableMultiset;
import com.google.common.collect.ImmutableSet;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Maps;
import com.google.common.collect.Multimap;
import com.google.common.collect.Multimaps;
import com.google.common.collect.UnmodifiableIterator;
import com.google.errorprone.annotations.Immutable;
import com.google.errorprone.annotations.concurrent.LazyInit;
import java.nio.charset.Charset;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import javax.annotation.CheckForNull;

@ElementTypesAreNonnullByDefault
@Immutable
public final class MediaType {
   public static final MediaType AAC_AUDIO = createConstant("audio", "aac");
   public static final MediaType ANY_APPLICATION_TYPE = createConstant("application", "*");
   public static final MediaType ANY_AUDIO_TYPE = createConstant("audio", "*");
   public static final MediaType ANY_FONT_TYPE = createConstant("font", "*");
   public static final MediaType ANY_IMAGE_TYPE = createConstant("image", "*");
   public static final MediaType ANY_TEXT_TYPE = createConstant("text", "*");
   public static final MediaType ANY_TYPE = createConstant("*", "*");
   public static final MediaType ANY_VIDEO_TYPE = createConstant("video", "*");
   public static final MediaType APPLE_MOBILE_CONFIG = createConstant("application", "x-apple-aspen-config");
   public static final MediaType APPLE_PASSBOOK = createConstant("application", "vnd.apple.pkpass");
   public static final MediaType APPLICATION_BINARY = createConstant("application", "binary");
   private static final String APPLICATION_TYPE = "application";
   public static final MediaType APPLICATION_XML_UTF_8 = createConstantUtf8("application", "xml");
   public static final MediaType ATOM_UTF_8 = createConstantUtf8("application", "atom+xml");
   private static final String AUDIO_TYPE = "audio";
   public static final MediaType BASIC_AUDIO = createConstant("audio", "basic");
   public static final MediaType BMP = createConstant("image", "bmp");
   public static final MediaType BZIP2 = createConstant("application", "x-bzip2");
   public static final MediaType CACHE_MANIFEST_UTF_8 = createConstantUtf8("text", "cache-manifest");
   private static final String CHARSET_ATTRIBUTE = "charset";
   public static final MediaType CRW = createConstant("image", "x-canon-crw");
   public static final MediaType CSS_UTF_8 = createConstantUtf8("text", "css");
   public static final MediaType CSV_UTF_8 = createConstantUtf8("text", "csv");
   public static final MediaType DART_UTF_8 = createConstantUtf8("application", "dart");
   public static final MediaType EOT = createConstant("application", "vnd.ms-fontobject");
   public static final MediaType EPUB = createConstant("application", "epub+zip");
   public static final MediaType FLV_VIDEO = createConstant("video", "x-flv");
   public static final MediaType FONT_COLLECTION = createConstant("font", "collection");
   public static final MediaType FONT_OTF = createConstant("font", "otf");
   public static final MediaType FONT_SFNT = createConstant("font", "sfnt");
   public static final MediaType FONT_TTF = createConstant("font", "ttf");
   private static final String FONT_TYPE = "font";
   public static final MediaType FONT_WOFF = createConstant("font", "woff");
   public static final MediaType FONT_WOFF2 = createConstant("font", "woff2");
   public static final MediaType FORM_DATA = createConstant("application", "x-www-form-urlencoded");
   public static final MediaType GEO_JSON = createConstant("application", "geo+json");
   public static final MediaType GIF = createConstant("image", "gif");
   public static final MediaType GZIP = createConstant("application", "x-gzip");
   public static final MediaType HAL_JSON = createConstant("application", "hal+json");
   public static final MediaType HEIF = createConstant("image", "heif");
   public static final MediaType HTML_UTF_8 = createConstantUtf8("text", "html");
   public static final MediaType ICO = createConstant("image", "vnd.microsoft.icon");
   private static final String IMAGE_TYPE = "image";
   public static final MediaType I_CALENDAR_UTF_8 = createConstantUtf8("text", "calendar");
   public static final MediaType JAVASCRIPT_UTF_8 = createConstantUtf8("application", "javascript");
   public static final MediaType JOSE = createConstant("application", "jose");
   public static final MediaType JOSE_JSON = createConstant("application", "jose+json");
   public static final MediaType JP2K = createConstant("image", "jp2");
   public static final MediaType JPEG = createConstant("image", "jpeg");
   public static final MediaType JSON_UTF_8 = createConstantUtf8("application", "json");
   public static final MediaType KEY_ARCHIVE = createConstant("application", "pkcs12");
   public static final MediaType KML = createConstant("application", "vnd.google-earth.kml+xml");
   public static final MediaType KMZ = createConstant("application", "vnd.google-earth.kmz");
   private static final Map<MediaType, MediaType> KNOWN_TYPES = Maps.newHashMap();
   public static final MediaType L16_AUDIO = createConstant("audio", "l16");
   public static final MediaType L24_AUDIO = createConstant("audio", "l24");
   private static final CharMatcher LINEAR_WHITE_SPACE = CharMatcher.anyOf(" \t\r\n");
   public static final MediaType MANIFEST_JSON_UTF_8 = createConstantUtf8("application", "manifest+json");
   public static final MediaType MBOX = createConstant("application", "mbox");
   public static final MediaType MEDIA_PRESENTATION_DESCRIPTION = createConstant("application", "dash+xml");
   public static final MediaType MICROSOFT_EXCEL = createConstant("application", "vnd.ms-excel");
   public static final MediaType MICROSOFT_OUTLOOK = createConstant("application", "vnd.ms-outlook");
   public static final MediaType MICROSOFT_POWERPOINT = createConstant("application", "vnd.ms-powerpoint");
   public static final MediaType MICROSOFT_WORD = createConstant("application", "msword");
   public static final MediaType MP4_AUDIO = createConstant("audio", "mp4");
   public static final MediaType MP4_VIDEO = createConstant("video", "mp4");
   public static final MediaType MPEG_AUDIO = createConstant("audio", "mpeg");
   public static final MediaType MPEG_VIDEO = createConstant("video", "mpeg");
   public static final MediaType NACL_APPLICATION = createConstant("application", "x-nacl");
   public static final MediaType NACL_PORTABLE_APPLICATION = createConstant("application", "x-pnacl");
   public static final MediaType OCTET_STREAM = createConstant("application", "octet-stream");
   public static final MediaType OGG_AUDIO = createConstant("audio", "ogg");
   public static final MediaType OGG_CONTAINER = createConstant("application", "ogg");
   public static final MediaType OGG_VIDEO = createConstant("video", "ogg");
   public static final MediaType OOXML_DOCUMENT = createConstant("application", "vnd.openxmlformats-officedocument.wordprocessingml.document");
   public static final MediaType OOXML_PRESENTATION = createConstant("application", "vnd.openxmlformats-officedocument.presentationml.presentation");
   public static final MediaType OOXML_SHEET = createConstant("application", "vnd.openxmlformats-officedocument.spreadsheetml.sheet");
   public static final MediaType OPENDOCUMENT_GRAPHICS = createConstant("application", "vnd.oasis.opendocument.graphics");
   public static final MediaType OPENDOCUMENT_PRESENTATION = createConstant("application", "vnd.oasis.opendocument.presentation");
   public static final MediaType OPENDOCUMENT_SPREADSHEET = createConstant("application", "vnd.oasis.opendocument.spreadsheet");
   public static final MediaType OPENDOCUMENT_TEXT = createConstant("application", "vnd.oasis.opendocument.text");
   public static final MediaType OPENSEARCH_DESCRIPTION_UTF_8 = createConstantUtf8("application", "opensearchdescription+xml");
   private static final Joiner.MapJoiner PARAMETER_JOINER = Joiner.on("; ").withKeyValueSeparator("=");
   public static final MediaType PDF = createConstant("application", "pdf");
   public static final MediaType PLAIN_TEXT_UTF_8 = createConstantUtf8("text", "plain");
   public static final MediaType PNG = createConstant("image", "png");
   public static final MediaType POSTSCRIPT = createConstant("application", "postscript");
   public static final MediaType PROTOBUF = createConstant("application", "protobuf");
   public static final MediaType PSD = createConstant("image", "vnd.adobe.photoshop");
   public static final MediaType QUICKTIME = createConstant("video", "quicktime");
   private static final CharMatcher QUOTED_TEXT_MATCHER = CharMatcher.ascii().and(CharMatcher.noneOf("\"\\\r"));
   public static final MediaType RDF_XML_UTF_8 = createConstantUtf8("application", "rdf+xml");
   public static final MediaType RTF_UTF_8 = createConstantUtf8("application", "rtf");
   public static final MediaType SFNT = createConstant("application", "font-sfnt");
   public static final MediaType SHOCKWAVE_FLASH = createConstant("application", "x-shockwave-flash");
   public static final MediaType SKETCHUP = createConstant("application", "vnd.sketchup.skp");
   public static final MediaType SOAP_XML_UTF_8 = createConstantUtf8("application", "soap+xml");
   public static final MediaType SVG_UTF_8 = createConstantUtf8("image", "svg+xml");
   public static final MediaType TAR = createConstant("application", "x-tar");
   public static final MediaType TEXT_JAVASCRIPT_UTF_8 = createConstantUtf8("text", "javascript");
   private static final String TEXT_TYPE = "text";
   public static final MediaType THREE_GPP2_VIDEO = createConstant("video", "3gpp2");
   public static final MediaType THREE_GPP_VIDEO = createConstant("video", "3gpp");
   public static final MediaType TIFF = createConstant("image", "tiff");
   private static final CharMatcher TOKEN_MATCHER = CharMatcher.ascii()
      .and(CharMatcher.javaIsoControl().negate())
      .and(CharMatcher.isNot(' '))
      .and(CharMatcher.noneOf("()<>@,;:\\\"/[]?="));
   public static final MediaType TSV_UTF_8 = createConstantUtf8("text", "tab-separated-values");
   private static final ImmutableListMultimap<String, String> UTF_8_CONSTANT_PARAMETERS = ImmutableListMultimap.of(
      "charset", Ascii.toLowerCase(Charsets.UTF_8.name())
   );
   public static final MediaType VCARD_UTF_8 = createConstantUtf8("text", "vcard");
   private static final String VIDEO_TYPE = "video";
   public static final MediaType VND_REAL_AUDIO = createConstant("audio", "vnd.rn-realaudio");
   public static final MediaType VND_WAVE_AUDIO = createConstant("audio", "vnd.wave");
   public static final MediaType VORBIS_AUDIO = createConstant("audio", "vorbis");
   public static final MediaType VTT_UTF_8 = createConstantUtf8("text", "vtt");
   public static final MediaType WASM_APPLICATION = createConstant("application", "wasm");
   public static final MediaType WAX_AUDIO = createConstant("audio", "x-ms-wax");
   public static final MediaType WEBM_AUDIO = createConstant("audio", "webm");
   public static final MediaType WEBM_VIDEO = createConstant("video", "webm");
   public static final MediaType WEBP = createConstant("image", "webp");
   private static final String WILDCARD = "*";
   public static final MediaType WMA_AUDIO = createConstant("audio", "x-ms-wma");
   public static final MediaType WML_UTF_8 = createConstantUtf8("text", "vnd.wap.wml");
   public static final MediaType WMV = createConstant("video", "x-ms-wmv");
   public static final MediaType WOFF = createConstant("application", "font-woff");
   public static final MediaType WOFF2 = createConstant("application", "font-woff2");
   public static final MediaType XHTML_UTF_8 = createConstantUtf8("application", "xhtml+xml");
   public static final MediaType XML_UTF_8 = createConstantUtf8("text", "xml");
   public static final MediaType XRD_UTF_8 = createConstantUtf8("application", "xrd+xml");
   public static final MediaType ZIP = createConstant("application", "zip");
   @LazyInit
   private int hashCode;
   private final ImmutableListMultimap<String, String> parameters;
   @LazyInit
   @CheckForNull
   private Optional<Charset> parsedCharset;
   private final String subtype;
   @LazyInit
   @CheckForNull
   private String toString;
   private final String type;

   private MediaType(String var1, String var2, ImmutableListMultimap<String, String> var3) {
      this.type = var1;
      this.subtype = var2;
      this.parameters = var3;
   }

   private static MediaType addKnownType(MediaType var0) {
      KNOWN_TYPES.put(var0, var0);
      return var0;
   }

   private String computeToString() {
      StringBuilder var2 = new StringBuilder();
      var2.append(this.type);
      var2.append('/');
      var2.append(this.subtype);
      if (!this.parameters.isEmpty()) {
         var2.append("; ");
         ListMultimap var1 = Multimaps.transformValues(this.parameters, new Function<String, String>(this) {
            public String apply(String var1) {
               if (!MediaType.TOKEN_MATCHER.matchesAllOf(var1) || var1.isEmpty()) {
                  var1 = MediaType.escapeAndQuote(var1);
               }

               return var1;
            }
         });
         PARAMETER_JOINER.appendTo(var2, var1.entries());
      }

      return var2.toString();
   }

   public static MediaType create(String var0, String var1) {
      MediaType var2 = create(var0, var1, ImmutableListMultimap.of());
      var2.parsedCharset = Optional.absent();
      return var2;
   }

   private static MediaType create(String var0, String var1, Multimap<String, String> var2) {
      Preconditions.checkNotNull(var0);
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      var0 = normalizeToken(var0);
      String var4 = normalizeToken(var1);
      boolean var3;
      if ("*".equals(var0) && !"*".equals(var4)) {
         var3 = false;
      } else {
         var3 = true;
      }

      Preconditions.checkArgument(var3, "A wildcard type cannot be used with a non-wildcard subtype");
      ImmutableListMultimap.Builder var9 = ImmutableListMultimap.builder();

      for (Entry var5 : var2.entries()) {
         String var10 = normalizeToken((String)var5.getKey());
         var9.put(var10, normalizeParameterValue(var10, (String)var5.getValue()));
      }

      MediaType var8 = new MediaType(var0, var4, var9.build());
      return MoreObjects.firstNonNull(KNOWN_TYPES.get(var8), var8);
   }

   static MediaType createApplicationType(String var0) {
      return create("application", var0);
   }

   static MediaType createAudioType(String var0) {
      return create("audio", var0);
   }

   private static MediaType createConstant(String var0, String var1) {
      MediaType var2 = addKnownType(new MediaType(var0, var1, ImmutableListMultimap.of()));
      var2.parsedCharset = Optional.absent();
      return var2;
   }

   private static MediaType createConstantUtf8(String var0, String var1) {
      MediaType var2 = addKnownType(new MediaType(var0, var1, UTF_8_CONSTANT_PARAMETERS));
      var2.parsedCharset = Optional.of(Charsets.UTF_8);
      return var2;
   }

   static MediaType createFontType(String var0) {
      return create("font", var0);
   }

   static MediaType createImageType(String var0) {
      return create("image", var0);
   }

   static MediaType createTextType(String var0) {
      return create("text", var0);
   }

   static MediaType createVideoType(String var0) {
      return create("video", var0);
   }

   private static String escapeAndQuote(String var0) {
      StringBuilder var3 = new StringBuilder(var0.length() + 16);
      var3.append('"');

      for (int var2 = 0; var2 < var0.length(); var2++) {
         char var1 = var0.charAt(var2);
         if (var1 == '\r' || var1 == '\\' || var1 == '"') {
            var3.append('\\');
         }

         var3.append(var1);
      }

      var3.append('"');
      return var3.toString();
   }

   private static String normalizeParameterValue(String var0, String var1) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkArgument(CharMatcher.ascii().matchesAllOf(var1), "parameter values must be ASCII: %s", var1);
      String var2 = var1;
      if ("charset".equals(var0)) {
         var2 = Ascii.toLowerCase(var1);
      }

      return var2;
   }

   private static String normalizeToken(String var0) {
      Preconditions.checkArgument(TOKEN_MATCHER.matchesAllOf(var0));
      Preconditions.checkArgument(var0.isEmpty() ^ true);
      return Ascii.toLowerCase(var0);
   }

   private Map<String, ImmutableMultiset<String>> parametersAsMap() {
      return Maps.transformValues(this.parameters.asMap(), new Function<Collection<String>, ImmutableMultiset<String>>(this) {
         public ImmutableMultiset<String> apply(Collection<String> var1) {
            return ImmutableMultiset.copyOf(var1);
         }
      });
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   public static MediaType parse(String var0) {
      Preconditions.checkNotNull(var0);
      MediaType.Tokenizer var2 = new MediaType.Tokenizer(var0);

      IllegalStateException var10000;
      label84: {
         String var3;
         ImmutableListMultimap.Builder var4;
         String var5;
         try {
            CharMatcher var1 = TOKEN_MATCHER;
            var3 = var2.consumeToken(var1);
            var2.consumeCharacter('/');
            var5 = var2.consumeToken(var1);
            var4 = ImmutableListMultimap.builder();
         } catch (IllegalStateException var12) {
            var10000 = var12;
            boolean var10001 = false;
            break label84;
         }

         while (true) {
            String var6;
            String var18;
            label76: {
               label75: {
                  try {
                     if (!var2.hasMore()) {
                        break;
                     }

                     CharMatcher var15 = LINEAR_WHITE_SPACE;
                     var2.consumeTokenIfPresent(var15);
                     var2.consumeCharacter(';');
                     var2.consumeTokenIfPresent(var15);
                     var16 = TOKEN_MATCHER;
                     var6 = var2.consumeToken(var16);
                     var2.consumeCharacter('=');
                     if ('"' != var2.previewChar()) {
                        break label75;
                     }

                     var2.consumeCharacter('"');
                     var17 = new StringBuilder();
                  } catch (IllegalStateException var14) {
                     var10000 = var14;
                     boolean var21 = false;
                     break label84;
                  }

                  while (true) {
                     while (true) {
                        try {
                           if ('"' == var2.previewChar()) {
                              break;
                           }

                           if ('\\' == var2.previewChar()) {
                              var2.consumeCharacter('\\');
                              var17.append(var2.consumeCharacter(CharMatcher.ascii()));
                              continue;
                           }
                        } catch (IllegalStateException var13) {
                           var10000 = var13;
                           boolean var22 = false;
                           break label84;
                        }

                        try {
                           var17.append(var2.consumeToken(QUOTED_TEXT_MATCHER));
                        } catch (IllegalStateException var11) {
                           var10000 = var11;
                           boolean var23 = false;
                           break label84;
                        }
                     }

                     try {
                        var18 = var17.toString();
                        var2.consumeCharacter('"');
                        break label76;
                     } catch (IllegalStateException var10) {
                        var10000 = var10;
                        boolean var24 = false;
                        break label84;
                     }
                  }
               }

               try {
                  var18 = var2.consumeToken(var16);
               } catch (IllegalStateException var9) {
                  var10000 = var9;
                  boolean var25 = false;
                  break label84;
               }
            }

            try {
               var4.put(var6, var18);
            } catch (IllegalStateException var8) {
               var10000 = var8;
               boolean var26 = false;
               break label84;
            }
         }

         try {
            return create(var3, var5, var4.build());
         } catch (IllegalStateException var7) {
            var10000 = var7;
            boolean var27 = false;
         }
      }

      IllegalStateException var19 = var10000;
      StringBuilder var20 = new StringBuilder(String.valueOf(var0).length() + 18);
      var20.append("Could not parse '");
      var20.append(var0);
      var20.append("'");
      throw new IllegalArgumentException(var20.toString(), var19);
   }

   public Optional<Charset> charset() {
      Optional var2 = this.parsedCharset;
      Optional var1 = var2;
      if (var2 == null) {
         var1 = Optional.absent();
         UnmodifiableIterator var4 = this.parameters.get("charset").iterator();
         String var6 = null;

         while (var4.hasNext()) {
            String var3 = (String)var4.next();
            if (var6 == null) {
               var1 = Optional.of(Charset.forName(var3));
               var6 = var3;
            } else if (!var6.equals(var3)) {
               StringBuilder var5 = new StringBuilder(String.valueOf(var6).length() + 35 + String.valueOf(var3).length());
               var5.append("Multiple charset values defined: ");
               var5.append(var6);
               var5.append(", ");
               var5.append(var3);
               throw new IllegalStateException(var5.toString());
            }
         }

         this.parsedCharset = var1;
      }

      return var1;
   }

   @Override
   public boolean equals(@CheckForNull Object var1) {
      boolean var2 = true;
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof MediaType)) {
         return false;
      } else {
         var1 = var1;
         if (!this.type.equals(var1.type) || !this.subtype.equals(var1.subtype) || !this.parametersAsMap().equals(var1.parametersAsMap())) {
            var2 = false;
         }

         return var2;
      }
   }

   public boolean hasWildcard() {
      boolean var1;
      if (!"*".equals(this.type) && !"*".equals(this.subtype)) {
         var1 = false;
      } else {
         var1 = true;
      }

      return var1;
   }

   @Override
   public int hashCode() {
      int var2 = this.hashCode;
      int var1 = var2;
      if (var2 == 0) {
         var1 = Objects.hashCode(this.type, this.subtype, this.parametersAsMap());
         this.hashCode = var1;
      }

      return var1;
   }

   public boolean is(MediaType var1) {
      boolean var2;
      if ((var1.type.equals("*") || var1.type.equals(this.type))
         && (var1.subtype.equals("*") || var1.subtype.equals(this.subtype))
         && this.parameters.entries().containsAll(var1.parameters.entries())) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public ImmutableListMultimap<String, String> parameters() {
      return this.parameters;
   }

   public String subtype() {
      return this.subtype;
   }

   @Override
   public String toString() {
      String var2 = this.toString;
      String var1 = var2;
      if (var2 == null) {
         var1 = this.computeToString();
         this.toString = var1;
      }

      return var1;
   }

   public String type() {
      return this.type;
   }

   public MediaType withCharset(Charset var1) {
      Preconditions.checkNotNull(var1);
      MediaType var2 = this.withParameter("charset", var1.name());
      var2.parsedCharset = Optional.of(var1);
      return var2;
   }

   public MediaType withParameter(String var1, String var2) {
      return this.withParameters(var1, ImmutableSet.of(var2));
   }

   public MediaType withParameters(Multimap<String, String> var1) {
      return create(this.type, this.subtype, var1);
   }

   public MediaType withParameters(String var1, Iterable<String> var2) {
      Preconditions.checkNotNull(var1);
      Preconditions.checkNotNull(var2);
      var1 = normalizeToken(var1);
      ImmutableListMultimap.Builder var3 = ImmutableListMultimap.builder();

      for (Entry var4 : this.parameters.entries()) {
         String var5 = (String)var4.getKey();
         if (!var1.equals(var5)) {
            var3.put(var5, (String)var4.getValue());
         }
      }

      Iterator var8 = var2.iterator();

      while (var8.hasNext()) {
         var3.put(var1, normalizeParameterValue(var1, (String)var8.next()));
      }

      MediaType var9 = new MediaType(this.type, this.subtype, var3.build());
      if (!var1.equals("charset")) {
         var9.parsedCharset = this.parsedCharset;
      }

      return MoreObjects.firstNonNull(KNOWN_TYPES.get(var9), var9);
   }

   public MediaType withoutParameters() {
      MediaType var1;
      if (this.parameters.isEmpty()) {
         var1 = this;
      } else {
         var1 = create(this.type, this.subtype);
      }

      return var1;
   }

   private static final class Tokenizer {
      final String input;
      int position = 0;

      Tokenizer(String var1) {
         this.input = var1;
      }

      char consumeCharacter(char var1) {
         Preconditions.checkState(this.hasMore());
         boolean var2;
         if (this.previewChar() == var1) {
            var2 = true;
         } else {
            var2 = false;
         }

         Preconditions.checkState(var2);
         this.position++;
         return var1;
      }

      char consumeCharacter(CharMatcher var1) {
         Preconditions.checkState(this.hasMore());
         char var2 = this.previewChar();
         Preconditions.checkState(var1.matches(var2));
         this.position++;
         return var2;
      }

      String consumeToken(CharMatcher var1) {
         int var2 = this.position;
         String var4 = this.consumeTokenIfPresent(var1);
         boolean var3;
         if (this.position != var2) {
            var3 = true;
         } else {
            var3 = false;
         }

         Preconditions.checkState(var3);
         return var4;
      }

      String consumeTokenIfPresent(CharMatcher var1) {
         Preconditions.checkState(this.hasMore());
         int var2 = this.position;
         this.position = var1.negate().indexIn(this.input, var2);
         String var3;
         if (this.hasMore()) {
            var3 = this.input.substring(var2, this.position);
         } else {
            var3 = this.input.substring(var2);
         }

         return var3;
      }

      boolean hasMore() {
         int var1 = this.position;
         boolean var2;
         if (var1 >= 0 && var1 < this.input.length()) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      char previewChar() {
         Preconditions.checkState(this.hasMore());
         return this.input.charAt(this.position);
      }
   }
}
