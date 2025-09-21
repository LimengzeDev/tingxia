package com.google.android.exoplayer2.source.smoothstreaming;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.smoothstreaming.manifest.SsManifest;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

final class SsMediaPeriod implements MediaPeriod, SequenceableLoader.Callback<ChunkSampleStream<SsChunkSource>> {
   private final Allocator allocator;
   private MediaPeriod.Callback callback;
   private final SsChunkSource.Factory chunkSourceFactory;
   private SequenceableLoader compositeSequenceableLoader;
   private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
   private final DrmSessionManager drmSessionManager;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private SsManifest manifest;
   private final LoaderErrorThrower manifestLoaderErrorThrower;
   private final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
   private ChunkSampleStream<SsChunkSource>[] sampleStreams;
   private final TrackGroupArray trackGroups;
   private final TransferListener transferListener;

   public SsMediaPeriod(
      SsManifest var1,
      SsChunkSource.Factory var2,
      TransferListener var3,
      CompositeSequenceableLoaderFactory var4,
      DrmSessionManager var5,
      DrmSessionEventListener.EventDispatcher var6,
      LoadErrorHandlingPolicy var7,
      MediaSourceEventListener.EventDispatcher var8,
      LoaderErrorThrower var9,
      Allocator var10
   ) {
      this.manifest = var1;
      this.chunkSourceFactory = var2;
      this.transferListener = var3;
      this.manifestLoaderErrorThrower = var9;
      this.drmSessionManager = var5;
      this.drmEventDispatcher = var6;
      this.loadErrorHandlingPolicy = var7;
      this.mediaSourceEventDispatcher = var8;
      this.allocator = var10;
      this.compositeSequenceableLoaderFactory = var4;
      this.trackGroups = buildTrackGroups(var1, var5);
      ChunkSampleStream[] var11 = newSampleStreamArray(0);
      this.sampleStreams = var11;
      this.compositeSequenceableLoader = var4.createCompositeSequenceableLoader(var11);
   }

   private ChunkSampleStream<SsChunkSource> buildSampleStream(ExoTrackSelection var1, long var2) {
      int var4 = this.trackGroups.indexOf(var1.getTrackGroup());
      SsChunkSource var5 = this.chunkSourceFactory.createChunkSource(this.manifestLoaderErrorThrower, this.manifest, var4, var1, this.transferListener);
      return new ChunkSampleStream<>(
         this.manifest.streamElements[var4].type,
         null,
         null,
         var5,
         this,
         this.allocator,
         var2,
         this.drmSessionManager,
         this.drmEventDispatcher,
         this.loadErrorHandlingPolicy,
         this.mediaSourceEventDispatcher
      );
   }

   private static TrackGroupArray buildTrackGroups(SsManifest var0, DrmSessionManager var1) {
      TrackGroup[] var5 = new TrackGroup[var0.streamElements.length];

      for (int var2 = 0; var2 < var0.streamElements.length; var2++) {
         Format[] var7 = var0.streamElements[var2].formats;
         Format[] var4 = new Format[var7.length];

         for (int var3 = 0; var3 < var7.length; var3++) {
            Format var6 = var7[var3];
            var4[var3] = var6.copyWithCryptoType(var1.getCryptoType(var6));
         }

         var5[var2] = new TrackGroup(Integer.toString(var2), var4);
      }

      return new TrackGroupArray(var5);
   }

   private static ChunkSampleStream<SsChunkSource>[] newSampleStreamArray(int var0) {
      return new ChunkSampleStream[var0];
   }

   @Override
   public boolean continueLoading(long var1) {
      return this.compositeSequenceableLoader.continueLoading(var1);
   }

   @Override
   public void discardBuffer(long var1, boolean var3) {
      ChunkSampleStream[] var6 = this.sampleStreams;
      int var5 = var6.length;

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4].discardBuffer(var1, var3);
      }
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      for (ChunkSampleStream var7 : this.sampleStreams) {
         if (var7.primaryTrackType == 2) {
            return var7.getAdjustedSeekPositionUs(var1, var3);
         }
      }

      return var1;
   }

   @Override
   public long getBufferedPositionUs() {
      return this.compositeSequenceableLoader.getBufferedPositionUs();
   }

   @Override
   public long getNextLoadPositionUs() {
      return this.compositeSequenceableLoader.getNextLoadPositionUs();
   }

   @Override
   public List<StreamKey> getStreamKeys(List<ExoTrackSelection> var1) {
      ArrayList var5 = new ArrayList();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         ExoTrackSelection var6 = (ExoTrackSelection)var1.get(var2);
         int var4 = this.trackGroups.indexOf(var6.getTrackGroup());

         for (int var3 = 0; var3 < var6.length(); var3++) {
            var5.add(new StreamKey(var4, var6.getIndexInTrackGroup(var3)));
         }
      }

      return var5;
   }

   @Override
   public TrackGroupArray getTrackGroups() {
      return this.trackGroups;
   }

   @Override
   public boolean isLoading() {
      return this.compositeSequenceableLoader.isLoading();
   }

   @Override
   public void maybeThrowPrepareError() throws IOException {
      this.manifestLoaderErrorThrower.maybeThrowError();
   }

   public void onContinueLoadingRequested(ChunkSampleStream<SsChunkSource> var1) {
      this.callback.onContinueLoadingRequested(this);
   }

   @Override
   public void prepare(MediaPeriod.Callback var1, long var2) {
      this.callback = var1;
      var1.onPrepared(this);
   }

   @Override
   public long readDiscontinuity() {
      return -9223372036854775807L;
   }

   @Override
   public void reevaluateBuffer(long var1) {
      this.compositeSequenceableLoader.reevaluateBuffer(var1);
   }

   public void release() {
      ChunkSampleStream[] var3 = this.sampleStreams;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].release();
      }

      this.callback = null;
   }

   @Override
   public long seekToUs(long var1) {
      ChunkSampleStream[] var5 = this.sampleStreams;
      int var4 = var5.length;

      for (int var3 = 0; var3 < var4; var3++) {
         var5[var3].seekToUs(var1);
      }

      return var1;
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      ArrayList var8 = new ArrayList();

      for (int var7 = 0; var7 < var1.length; var7++) {
         if (var3[var7] != null) {
            ChunkSampleStream var9 = (ChunkSampleStream)var3[var7];
            if (var1[var7] != null && var2[var7]) {
               ((SsChunkSource)var9.getChunkSource()).updateTrackSelection(var1[var7]);
               var8.add(var9);
            } else {
               var9.release();
               var3[var7] = null;
            }
         }

         if (var3[var7] == null && var1[var7] != null) {
            ChunkSampleStream var11 = this.buildSampleStream(var1[var7], var5);
            var8.add(var11);
            var3[var7] = var11;
            var4[var7] = true;
         }
      }

      ChunkSampleStream[] var10 = newSampleStreamArray(var8.size());
      this.sampleStreams = var10;
      var8.toArray(var10);
      this.compositeSequenceableLoader = this.compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(this.sampleStreams);
      return var5;
   }

   public void updateManifest(SsManifest var1) {
      this.manifest = var1;
      ChunkSampleStream[] var4 = this.sampleStreams;
      int var3 = var4.length;

      for (int var2 = 0; var2 < var3; var2++) {
         ((SsChunkSource)var4[var2].getChunkSource()).updateManifest(var1);
      }

      this.callback.onContinueLoadingRequested(this);
   }
}
