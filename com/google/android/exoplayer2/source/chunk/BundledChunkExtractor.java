package com.google.android.exoplayer2.source.chunk;

import android.util.SparseArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.Extractor;
import com.google.android.exoplayer2.extractor.ExtractorInput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.PositionHolder;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;

public final class BundledChunkExtractor implements ExtractorOutput, ChunkExtractor {
   public static final ChunkExtractor.Factory FACTORY = BundledChunkExtractor$$ExternalSyntheticLambda0.INSTANCE;
   private static final PositionHolder POSITION_HOLDER = new PositionHolder();
   private final SparseArray<BundledChunkExtractor.BindingTrackOutput> bindingTrackOutputs;
   private long endTimeUs;
   private final Extractor extractor;
   private boolean extractorInitialized;
   private final Format primaryTrackManifestFormat;
   private final int primaryTrackType;
   private Format[] sampleFormats;
   private SeekMap seekMap;
   private ChunkExtractor.TrackOutputProvider trackOutputProvider;

   public BundledChunkExtractor(Extractor var1, int var2, Format var3) {
      this.extractor = var1;
      this.primaryTrackType = var2;
      this.primaryTrackManifestFormat = var3;
      this.bindingTrackOutputs = new SparseArray();
   }

   @Override
   public void endTracks() {
      Format[] var2 = new Format[this.bindingTrackOutputs.size()];

      for (int var1 = 0; var1 < this.bindingTrackOutputs.size(); var1++) {
         var2[var1] = (Format)Assertions.checkStateNotNull(((BundledChunkExtractor.BindingTrackOutput)this.bindingTrackOutputs.valueAt(var1)).sampleFormat);
      }

      this.sampleFormats = var2;
   }

   @Override
   public ChunkIndex getChunkIndex() {
      SeekMap var1 = this.seekMap;
      ChunkIndex var2;
      if (var1 instanceof ChunkIndex) {
         var2 = (ChunkIndex)var1;
      } else {
         var2 = null;
      }

      return var2;
   }

   @Override
   public Format[] getSampleFormats() {
      return this.sampleFormats;
   }

   @Override
   public void init(ChunkExtractor.TrackOutputProvider var1, long var2, long var4) {
      this.trackOutputProvider = var1;
      this.endTimeUs = var4;
      if (!this.extractorInitialized) {
         this.extractor.init(this);
         if (var2 != -9223372036854775807L) {
            this.extractor.seek(0L, var2);
         }

         this.extractorInitialized = true;
      } else {
         Extractor var9 = this.extractor;
         long var7 = var2;
         if (var2 == -9223372036854775807L) {
            var7 = 0L;
         }

         var9.seek(0L, var7);

         for (int var6 = 0; var6 < this.bindingTrackOutputs.size(); var6++) {
            ((BundledChunkExtractor.BindingTrackOutput)this.bindingTrackOutputs.valueAt(var6)).bind(var1, var4);
         }
      }
   }

   @Override
   public boolean read(ExtractorInput var1) throws IOException {
      int var2 = this.extractor.read(var1, POSITION_HOLDER);
      boolean var4 = false;
      boolean var3;
      if (var2 != 1) {
         var3 = true;
      } else {
         var3 = false;
      }

      Assertions.checkState(var3);
      var3 = var4;
      if (var2 == 0) {
         var3 = true;
      }

      return var3;
   }

   @Override
   public void release() {
      this.extractor.release();
   }

   @Override
   public void seekMap(SeekMap var1) {
      this.seekMap = var1;
   }

   @Override
   public TrackOutput track(int var1, int var2) {
      BundledChunkExtractor.BindingTrackOutput var5 = (BundledChunkExtractor.BindingTrackOutput)this.bindingTrackOutputs.get(var1);
      BundledChunkExtractor.BindingTrackOutput var4 = var5;
      if (var5 == null) {
         boolean var3;
         if (this.sampleFormats == null) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkState(var3);
         Format var6;
         if (var2 == this.primaryTrackType) {
            var6 = this.primaryTrackManifestFormat;
         } else {
            var6 = null;
         }

         var4 = new BundledChunkExtractor.BindingTrackOutput(var1, var2, var6);
         var4.bind(this.trackOutputProvider, this.endTimeUs);
         this.bindingTrackOutputs.put(var1, var4);
      }

      return var4;
   }

   private static final class BindingTrackOutput implements TrackOutput {
      private long endTimeUs;
      private final DummyTrackOutput fakeTrackOutput;
      private final int id;
      private final Format manifestFormat;
      public Format sampleFormat;
      private TrackOutput trackOutput;
      private final int type;

      public BindingTrackOutput(int var1, int var2, Format var3) {
         this.id = var1;
         this.type = var2;
         this.manifestFormat = var3;
         this.fakeTrackOutput = new DummyTrackOutput();
      }

      public void bind(ChunkExtractor.TrackOutputProvider var1, long var2) {
         if (var1 == null) {
            this.trackOutput = this.fakeTrackOutput;
         } else {
            this.endTimeUs = var2;
            TrackOutput var4 = var1.track(this.id, this.type);
            this.trackOutput = var4;
            Format var5 = this.sampleFormat;
            if (var5 != null) {
               var4.format(var5);
            }
         }
      }

      @Override
      public void format(Format var1) {
         Format var3 = this.manifestFormat;
         Format var2 = var1;
         if (var3 != null) {
            var2 = var1.withManifestFormatInfo(var3);
         }

         this.sampleFormat = var2;
         ((TrackOutput)Util.castNonNull(this.trackOutput)).format(this.sampleFormat);
      }

      @Override
      public int sampleData(DataReader var1, int var2, boolean var3, int var4) throws IOException {
         return ((TrackOutput)Util.castNonNull(this.trackOutput)).sampleData(var1, var2, var3);
      }

      @Override
      public void sampleData(ParsableByteArray var1, int var2, int var3) {
         ((TrackOutput)Util.castNonNull(this.trackOutput)).sampleData(var1, var2);
      }

      @Override
      public void sampleMetadata(long var1, int var3, int var4, int var5, TrackOutput.CryptoData var6) {
         long var7 = this.endTimeUs;
         if (var7 != -9223372036854775807L && var1 >= var7) {
            this.trackOutput = this.fakeTrackOutput;
         }

         ((TrackOutput)Util.castNonNull(this.trackOutput)).sampleMetadata(var1, var3, var4, var5, var6);
      }
   }
}
