package com.google.android.exoplayer2.extractor.ts;

import android.util.SparseArray;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.TimestampAdjuster;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Collections;
import java.util.List;

public interface TsPayloadReader {
   int FLAG_DATA_ALIGNMENT_INDICATOR = 4;
   int FLAG_PAYLOAD_UNIT_START_INDICATOR = 1;
   int FLAG_RANDOM_ACCESS_INDICATOR = 2;

   void consume(ParsableByteArray var1, int var2) throws ParserException;

   void init(TimestampAdjuster var1, ExtractorOutput var2, TsPayloadReader.TrackIdGenerator var3);

   void seek();

   public static final class DvbSubtitleInfo {
      public final byte[] initializationData;
      public final String language;
      public final int type;

      public DvbSubtitleInfo(String var1, int var2, byte[] var3) {
         this.language = var1;
         this.type = var2;
         this.initializationData = var3;
      }
   }

   public static final class EsInfo {
      public final byte[] descriptorBytes;
      public final List<TsPayloadReader.DvbSubtitleInfo> dvbSubtitleInfos;
      public final String language;
      public final int streamType;

      public EsInfo(int var1, String var2, List<TsPayloadReader.DvbSubtitleInfo> var3, byte[] var4) {
         this.streamType = var1;
         this.language = var2;
         List var5;
         if (var3 == null) {
            var5 = Collections.emptyList();
         } else {
            var5 = Collections.unmodifiableList(var3);
         }

         this.dvbSubtitleInfos = var5;
         this.descriptorBytes = var4;
      }
   }

   public interface Factory {
      SparseArray<TsPayloadReader> createInitialPayloadReaders();

      TsPayloadReader createPayloadReader(int var1, TsPayloadReader.EsInfo var2);
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Flags {
   }

   public static final class TrackIdGenerator {
      private static final int ID_UNSET = Integer.MIN_VALUE;
      private final int firstTrackId;
      private String formatId;
      private final String formatIdPrefix;
      private int trackId;
      private final int trackIdIncrement;

      public TrackIdGenerator(int var1, int var2) {
         this(Integer.MIN_VALUE, var1, var2);
      }

      public TrackIdGenerator(int var1, int var2, int var3) {
         String var5;
         if (var1 != Integer.MIN_VALUE) {
            StringBuilder var4 = new StringBuilder(12);
            var4.append(var1);
            var4.append("/");
            var5 = var4.toString();
         } else {
            var5 = "";
         }

         this.formatIdPrefix = var5;
         this.firstTrackId = var2;
         this.trackIdIncrement = var3;
         this.trackId = Integer.MIN_VALUE;
         this.formatId = "";
      }

      private void maybeThrowUninitializedError() {
         if (this.trackId == Integer.MIN_VALUE) {
            throw new IllegalStateException("generateNewId() must be called before retrieving ids.");
         }
      }

      public void generateNewId() {
         int var1 = this.trackId;
         if (var1 == Integer.MIN_VALUE) {
            var1 = this.firstTrackId;
         } else {
            var1 += this.trackIdIncrement;
         }

         this.trackId = var1;
         String var3 = this.formatIdPrefix;
         StringBuilder var2 = new StringBuilder(String.valueOf(var3).length() + 11);
         var2.append(var3);
         var2.append(var1);
         this.formatId = var2.toString();
      }

      public String getFormatId() {
         this.maybeThrowUninitializedError();
         return this.formatId;
      }

      public int getTrackId() {
         this.maybeThrowUninitializedError();
         return this.trackId;
      }
   }
}
