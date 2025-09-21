package com.google.android.exoplayer2.source.smoothstreaming;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.extractor.mp4.FragmentedMp4Extractor;
import com.google.android.exoplayer2.extractor.mp4.Track;
import com.google.android.exoplayer2.extractor.mp4.TrackEncryptionBox;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkHolder;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.FallbackSelection;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.List;

public class DefaultSsChunkSource implements SsChunkSource {
   private final ChunkExtractor[] chunkExtractors;
   private int currentManifestChunkOffset;
   private final DataSource dataSource;
   private IOException fatalError;
   private SsManifest manifest;
   private final LoaderErrorThrower manifestLoaderErrorThrower;
   private final int streamElementIndex;
   private ExoTrackSelection trackSelection;

   public DefaultSsChunkSource(LoaderErrorThrower var1, SsManifest var2, int var3, ExoTrackSelection var4, DataSource var5) {
      this.manifestLoaderErrorThrower = var1;
      this.manifest = var2;
      this.streamElementIndex = var3;
      this.trackSelection = var4;
      this.dataSource = var5;
      SsManifest.StreamElement var8 = var2.streamElements[var3];
      this.chunkExtractors = new ChunkExtractor[var4.length()];

      for (int var11 = 0; var11 < this.chunkExtractors.length; var11++) {
         int var7 = var4.getIndexInTrackGroup(var11);
         Format var12 = var8.formats[var7];
         TrackEncryptionBox[] var9;
         if (var12.drmInitData != null) {
            var9 = ((SsManifest.ProtectionElement)Assertions.checkNotNull(var2.protectionElement)).trackEncryptionBoxes;
         } else {
            var9 = null;
         }

         byte var6;
         if (var8.type == 2) {
            var6 = 4;
         } else {
            var6 = 0;
         }

         FragmentedMp4Extractor var10 = new FragmentedMp4Extractor(
            3, null, new Track(var7, var8.type, var8.timescale, -9223372036854775807L, var2.durationUs, var12, 0, var9, var6, null, null)
         );
         this.chunkExtractors[var11] = new BundledChunkExtractor(var10, var8.type, var12);
      }
   }

   private static MediaChunk newMediaChunk(
      Format var0, DataSource var1, Uri var2, int var3, long var4, long var6, long var8, int var10, Object var11, ChunkExtractor var12
   ) {
      return new ContainerMediaChunk(var1, new DataSpec(var2), var0, var10, var11, var4, var6, var8, -9223372036854775807L, (long)var3, 1, var4, var12);
   }

   private long resolveTimeToLiveEdgeUs(long var1) {
      if (!this.manifest.isLive) {
         return -9223372036854775807L;
      } else {
         SsManifest.StreamElement var4 = this.manifest.streamElements[this.streamElementIndex];
         int var3 = var4.chunkCount - 1;
         return var4.getStartTimeUs(var3) + var4.getChunkDurationUs(var3) - var1;
      }
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      SsManifest.StreamElement var9 = this.manifest.streamElements[this.streamElementIndex];
      int var4 = var9.getChunkIndex(var1);
      long var7 = var9.getStartTimeUs(var4);
      long var5;
      if (var7 < var1 && var4 < var9.chunkCount - 1) {
         var5 = var9.getStartTimeUs(var4 + 1);
      } else {
         var5 = var7;
      }

      return var3.resolveSeekPositionUs(var1, var7, var5);
   }

   @Override
   public final void getNextChunk(long var1, long var3, List<? extends MediaChunk> var5, ChunkHolder var6) {
      if (this.fatalError == null) {
         SsManifest.StreamElement var12 = this.manifest.streamElements[this.streamElementIndex];
         if (var12.chunkCount == 0) {
            var6.endOfStream = this.manifest.isLive ^ true;
         } else {
            int var7;
            if (var5.isEmpty()) {
               var7 = var12.getChunkIndex(var3);
            } else {
               int var8 = (int)(((MediaChunk)var5.get(var5.size() - 1)).getNextChunkIndex() - (long)this.currentManifestChunkOffset);
               var7 = var8;
               if (var8 < 0) {
                  this.fatalError = new BehindLiveWindowException();
                  return;
               }
            }

            if (var7 >= var12.chunkCount) {
               var6.endOfStream = this.manifest.isLive ^ true;
            } else {
               long var10 = this.resolveTimeToLiveEdgeUs(var1);
               int var9 = this.trackSelection.length();
               MediaChunkIterator[] var13 = new MediaChunkIterator[var9];

               for (int var16 = 0; var16 < var9; var16++) {
                  var13[var16] = new DefaultSsChunkSource.StreamElementIterator(var12, this.trackSelection.getIndexInTrackGroup(var16), var7);
               }

               this.trackSelection.updateSelectedTrack(var1, var3 - var1, var10, var5, var13);
               var10 = var12.getStartTimeUs(var7);
               var1 = var12.getChunkDurationUs(var7);
               if (!var5.isEmpty()) {
                  var3 = -9223372036854775807L;
               }

               int var17 = this.currentManifestChunkOffset;
               var9 = this.trackSelection.getSelectedIndex();
               ChunkExtractor var15 = this.chunkExtractors[var9];
               Uri var20 = var12.buildRequestUri(this.trackSelection.getIndexInTrackGroup(var9), var7);
               var6.chunk = newMediaChunk(
                  this.trackSelection.getSelectedFormat(),
                  this.dataSource,
                  var20,
                  var7 + var17,
                  var10,
                  var10 + var1,
                  var3,
                  this.trackSelection.getSelectionReason(),
                  this.trackSelection.getSelectionData(),
                  var15
               );
            }
         }
      }
   }

   @Override
   public int getPreferredQueueSize(long var1, List<? extends MediaChunk> var3) {
      return this.fatalError == null && this.trackSelection.length() >= 2 ? this.trackSelection.evaluateQueueSize(var1, var3) : var3.size();
   }

   @Override
   public void maybeThrowError() throws IOException {
      IOException var1 = this.fatalError;
      if (var1 == null) {
         this.manifestLoaderErrorThrower.maybeThrowError();
      } else {
         throw var1;
      }
   }

   @Override
   public void onChunkLoadCompleted(Chunk var1) {
   }

   @Override
   public boolean onChunkLoadError(Chunk var1, boolean var2, LoadErrorInfo var3, LoadErrorHandlingPolicy var4) {
      FallbackSelection var6 = var4.getFallbackSelectionFor(TrackSelectionUtil.createFallbackOptions(this.trackSelection), var3);
      if (var2 && var6 != null && var6.type == 2) {
         ExoTrackSelection var7 = this.trackSelection;
         if (var7.blacklist(var7.indexOf(var1.trackFormat), var6.exclusionDurationMs)) {
            return true;
         }
      }

      return false;
   }

   @Override
   public void release() {
      ChunkExtractor[] var3 = this.chunkExtractors;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].release();
      }
   }

   @Override
   public boolean shouldCancelLoad(long var1, Chunk var3, List<? extends MediaChunk> var4) {
      return this.fatalError != null ? false : this.trackSelection.shouldCancelChunkLoad(var1, var3, var4);
   }

   @Override
   public void updateManifest(SsManifest var1) {
      SsManifest.StreamElement var11 = this.manifest.streamElements[this.streamElementIndex];
      int var3 = var11.chunkCount;
      SsManifest.StreamElement var10 = var1.streamElements[this.streamElementIndex];
      if (var3 != 0 && var10.chunkCount != 0) {
         int var2 = var3 - 1;
         long var6 = var11.getStartTimeUs(var2);
         long var4 = var11.getChunkDurationUs(var2);
         long var8 = var10.getStartTimeUs(0);
         if (var6 + var4 <= var8) {
            this.currentManifestChunkOffset += var3;
         } else {
            this.currentManifestChunkOffset = this.currentManifestChunkOffset + var11.getChunkIndex(var8);
         }
      } else {
         this.currentManifestChunkOffset += var3;
      }

      this.manifest = var1;
   }

   @Override
   public void updateTrackSelection(ExoTrackSelection var1) {
      this.trackSelection = var1;
   }

   public static final class Factory implements SsChunkSource.Factory {
      private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1) {
         this.dataSourceFactory = var1;
      }

      @Override
      public SsChunkSource createChunkSource(LoaderErrorThrower var1, SsManifest var2, int var3, ExoTrackSelection var4, TransferListener var5) {
         DataSource var6 = this.dataSourceFactory.createDataSource();
         if (var5 != null) {
            var6.addTransferListener(var5);
         }

         return new DefaultSsChunkSource(var1, var2, var3, var4, var6);
      }
   }

   private static final class StreamElementIterator extends BaseMediaChunkIterator {
      private final SsManifest.StreamElement streamElement;
      private final int trackIndex;

      public StreamElementIterator(SsManifest.StreamElement var1, int var2, int var3) {
         super((long)var3, (long)(var1.chunkCount - 1));
         this.streamElement = var1;
         this.trackIndex = var2;
      }

      @Override
      public long getChunkEndTimeUs() {
         return this.getChunkStartTimeUs() + this.streamElement.getChunkDurationUs((int)this.getCurrentIndex());
      }

      @Override
      public long getChunkStartTimeUs() {
         this.checkInBounds();
         return this.streamElement.getStartTimeUs((int)this.getCurrentIndex());
      }

      @Override
      public DataSpec getDataSpec() {
         this.checkInBounds();
         return new DataSpec(this.streamElement.buildRequestUri(this.trackIndex, (int)this.getCurrentIndex()));
      }
   }
}
