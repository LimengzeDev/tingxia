package com.google.android.exoplayer2.source.hls;

import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.text.webvtt.WebvttParserUtil;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.io.IOException;
import java.util.Arrays;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class WebvttExtractor implements Extractor {
   private static final int HEADER_MAX_LENGTH = 9;
   private static final int HEADER_MIN_LENGTH = 6;
   private static final Pattern LOCAL_TIMESTAMP = Pattern.compile("LOCAL:([^,]+)");
   private static final Pattern MEDIA_TIMESTAMP = Pattern.compile("MPEGTS:(-?\\d+)");
   private final String language;
   private ExtractorOutput output;
   private byte[] sampleData;
   private final ParsableByteArray sampleDataWrapper;
   private int sampleSize;
   private final TimestampAdjuster timestampAdjuster;

   public WebvttExtractor(String var1, TimestampAdjuster var2) {
      this.language = var1;
      this.timestampAdjuster = var2;
      this.sampleDataWrapper = new ParsableByteArray();
      this.sampleData = new byte[1024];
   }

   @RequiresNonNull({"output"})
   private TrackOutput buildTrackOutput(long var1) {
      TrackOutput var3 = this.output.track(0, 3);
      var3.format(new Format.Builder().setSampleMimeType("text/vtt").setLanguage(this.language).setSubsampleOffsetUs(var1).build());
      this.output.endTracks();
      return var3;
   }

   @RequiresNonNull({"output"})
   private void processSample() throws ParserException {
      ParsableByteArray var8 = new ParsableByteArray(this.sampleData);
      WebvttParserUtil.validateWebvttHeaderLine(var8);
      String var7 = var8.readLine();
      long var3 = 0L;

      long var1;
      for (var1 = 0L; !TextUtils.isEmpty(var7); var7 = var8.readLine()) {
         if (var7.startsWith("X-TIMESTAMP-MAP")) {
            Matcher var10 = LOCAL_TIMESTAMP.matcher(var7);
            if (!var10.find()) {
               var7 = String.valueOf(var7);
               if (var7.length() != 0) {
                  var7 = "X-TIMESTAMP-MAP doesn't contain local timestamp: ".concat(var7);
               } else {
                  var7 = new String("X-TIMESTAMP-MAP doesn't contain local timestamp: ");
               }

               throw ParserException.createForMalformedContainer(var7, null);
            }

            Matcher var9 = MEDIA_TIMESTAMP.matcher(var7);
            if (!var9.find()) {
               var7 = String.valueOf(var7);
               if (var7.length() != 0) {
                  var7 = "X-TIMESTAMP-MAP doesn't contain media timestamp: ".concat(var7);
               } else {
                  var7 = new String("X-TIMESTAMP-MAP doesn't contain media timestamp: ");
               }

               throw ParserException.createForMalformedContainer(var7, null);
            }

            var1 = WebvttParserUtil.parseTimestampUs((String)Assertions.checkNotNull(var10.group(1)));
            var3 = TimestampAdjuster.ptsToUs(Long.parseLong((String)Assertions.checkNotNull(var9.group(1))));
         }
      }

      Matcher var16 = WebvttParserUtil.findNextCueHeader(var8);
      if (var16 == null) {
         this.buildTrackOutput(0L);
      } else {
         long var5 = WebvttParserUtil.parseTimestampUs((String)Assertions.checkNotNull(var16.group(1)));
         var1 = this.timestampAdjuster.adjustTsTimestamp(TimestampAdjuster.usToWrappedPts(var3 + var5 - var1));
         TrackOutput var17 = this.buildTrackOutput(var1 - var5);
         this.sampleDataWrapper.reset(this.sampleData, this.sampleSize);
         var17.sampleData(this.sampleDataWrapper, this.sampleSize);
         var17.sampleMetadata(var1, 1, this.sampleSize, 0, null);
      }
   }

   @Override
   public void init(ExtractorOutput var1) {
      this.output = var1;
      var1.seekMap(new SeekMap.Unseekable(-9223372036854775807L));
   }

   @Override
   public int read(ExtractorInput var1, PositionHolder var2) throws IOException {
      Assertions.checkNotNull(this.output);
      int var4 = (int)var1.getLength();
      int var3 = this.sampleSize;
      byte[] var5 = this.sampleData;
      if (var3 == var5.length) {
         if (var4 != -1) {
            var3 = var4;
         } else {
            var3 = var5.length;
         }

         this.sampleData = Arrays.copyOf(var5, var3 * 3 / 2);
      }

      byte[] var6 = this.sampleData;
      var3 = this.sampleSize;
      var3 = var1.read(var6, var3, var6.length - var3);
      if (var3 != -1) {
         var3 = this.sampleSize + var3;
         this.sampleSize = var3;
         if (var4 == -1 || var3 != var4) {
            return 0;
         }
      }

      this.processSample();
      return -1;
   }

   @Override
   public void release() {
   }

   @Override
   public void seek(long var1, long var3) {
      throw new IllegalStateException();
   }

   @Override
   public boolean sniff(ExtractorInput var1) throws IOException {
      var1.peekFully(this.sampleData, 0, 6, false);
      this.sampleDataWrapper.reset(this.sampleData, 6);
      if (WebvttParserUtil.isWebvttHeaderLine(this.sampleDataWrapper)) {
         return true;
      } else {
         var1.peekFully(this.sampleData, 6, 3, false);
         this.sampleDataWrapper.reset(this.sampleData, 9);
         return WebvttParserUtil.isWebvttHeaderLine(this.sampleDataWrapper);
      }
   }
}
