package com.google.android.exoplayer2.source.mediaparser;

import android.media.MediaFormat;
import android.media.MediaParser;
import android.media.metrics.LogSessionId;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;

public final class MediaParserUtil {
   public static final String PARAMETER_EAGERLY_EXPOSE_TRACK_TYPE = "android.media.mediaparser.eagerlyExposeTrackType";
   public static final String PARAMETER_EXPOSE_CAPTION_FORMATS = "android.media.mediaParser.exposeCaptionFormats";
   public static final String PARAMETER_EXPOSE_CHUNK_INDEX_AS_MEDIA_FORMAT = "android.media.mediaParser.exposeChunkIndexAsMediaFormat";
   public static final String PARAMETER_EXPOSE_DUMMY_SEEK_MAP = "android.media.mediaparser.exposeDummySeekMap";
   public static final String PARAMETER_IGNORE_TIMESTAMP_OFFSET = "android.media.mediaparser.ignoreTimestampOffset";
   public static final String PARAMETER_INCLUDE_SUPPLEMENTAL_DATA = "android.media.mediaparser.includeSupplementalData";
   public static final String PARAMETER_IN_BAND_CRYPTO_INFO = "android.media.mediaparser.inBandCryptoInfo";
   public static final String PARAMETER_OVERRIDE_IN_BAND_CAPTION_DECLARATIONS = "android.media.mediaParser.overrideInBandCaptionDeclarations";

   private MediaParserUtil() {
   }

   public static void setLogSessionIdOnMediaParser(MediaParser var0, PlayerId var1) {
      MediaParserUtil.Api31.setLogSessionIdOnMediaParser(var0, var1);
   }

   public static MediaFormat toCaptionsMediaFormat(Format var0) {
      MediaFormat var1 = new MediaFormat();
      var1.setString("mime", var0.sampleMimeType);
      if (var0.accessibilityChannel != -1) {
         var1.setInteger("caption-service-number", var0.accessibilityChannel);
      }

      return var1;
   }

   private static final class Api31 {
      public static void setLogSessionIdOnMediaParser(MediaParser var0, PlayerId var1) {
         LogSessionId var2 = var1.getLogSessionId();
         if (!var2.equals(LogSessionId.LOG_SESSION_ID_NONE)) {
            var0.setLogSessionId(var2);
         }
      }
   }
}
