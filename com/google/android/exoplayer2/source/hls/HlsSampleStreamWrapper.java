package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.Handler;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.ParserException;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.DummyTrackOutput;
import com.google.android.exoplayer2.extractor.ExtractorOutput;
import com.google.android.exoplayer2.extractor.SeekMap;
import com.google.android.exoplayer2.extractor.TrackOutput;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.metadata.emsg.EventMessage;
import com.google.android.exoplayer2.metadata.emsg.EventMessageDecoder;
import com.google.android.exoplayer2.metadata.id3.PrivFrame;
import com.google.android.exoplayer2.source.LoadEventInfo;
import com.google.android.exoplayer2.source.MediaLoadData;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleQueue;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectionUtil;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataReader;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.Loader;
import com.google.android.exoplayer2.upstream.Loader$Callback;
import com.google.android.exoplayer2.upstream.Loader$ReleaseCallback;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.FallbackSelection;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.upstream.Loader.LoadErrorAction;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Log;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.ParsableByteArray;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.collect.ImmutableList.Builder;
import java.io.EOFException;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

final class HlsSampleStreamWrapper
   implements Loader$Callback<Chunk>,
   Loader$ReleaseCallback,
   SequenceableLoader,
   ExtractorOutput,
   SampleQueue.UpstreamFormatChangedListener {
   private static final Set<Integer> MAPPABLE_TYPES = Collections.unmodifiableSet(new HashSet<>(Arrays.asList(1, 2, 5)));
   public static final int SAMPLE_QUEUE_INDEX_NO_MAPPING_FATAL = -2;
   public static final int SAMPLE_QUEUE_INDEX_NO_MAPPING_NON_FATAL = -3;
   public static final int SAMPLE_QUEUE_INDEX_PENDING = -1;
   private static final String TAG = "HlsSampleStreamWrapper";
   private final Allocator allocator;
   private final HlsSampleStreamWrapper.Callback callback;
   private final HlsChunkSource chunkSource;
   private Format downstreamTrackFormat;
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
   private DrmInitData drmInitData;
   private final DrmSessionManager drmSessionManager;
   private TrackOutput emsgUnwrappingTrackOutput;
   private int enabledTrackGroupCount;
   private final Handler handler;
   private boolean haveAudioVideoSampleQueues;
   private final ArrayList<HlsSampleStream> hlsSampleStreams;
   private long lastSeekPositionUs;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private final Loader loader;
   private Chunk loadingChunk;
   private boolean loadingFinished;
   private final Runnable maybeFinishPrepareRunnable;
   private final ArrayList<HlsMediaChunk> mediaChunks;
   private final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
   private final int metadataType;
   private final Format muxedAudioFormat;
   private final HlsChunkSource.HlsChunkHolder nextChunkHolder;
   private final Runnable onTracksEndedRunnable;
   private Set<TrackGroup> optionalTrackGroups;
   private final Map<String, DrmInitData> overridingDrmInitData;
   private long pendingResetPositionUs;
   private boolean pendingResetUpstreamFormats;
   private boolean prepared;
   private int primarySampleQueueIndex;
   private int primarySampleQueueType;
   private int primaryTrackGroupIndex;
   private final List<HlsMediaChunk> readOnlyMediaChunks;
   private boolean released;
   private long sampleOffsetUs;
   private SparseIntArray sampleQueueIndicesByType;
   private boolean[] sampleQueueIsAudioVideoFlags;
   private Set<Integer> sampleQueueMappingDoneByType;
   private int[] sampleQueueTrackIds;
   private HlsSampleStreamWrapper.HlsSampleQueue[] sampleQueues;
   private boolean sampleQueuesBuilt;
   private boolean[] sampleQueuesEnabledStates;
   private boolean seenFirstTrackSelection;
   private HlsMediaChunk sourceChunk;
   private int[] trackGroupToSampleQueueIndex;
   private TrackGroupArray trackGroups;
   private final int trackType;
   private boolean tracksEnded;
   private final String uid;
   private Format upstreamTrackFormat;

   public HlsSampleStreamWrapper(
      String var1,
      int var2,
      HlsSampleStreamWrapper.Callback var3,
      HlsChunkSource var4,
      Map<String, DrmInitData> var5,
      Allocator var6,
      long var7,
      Format var9,
      DrmSessionManager var10,
      DrmSessionEventListener.EventDispatcher var11,
      LoadErrorHandlingPolicy var12,
      MediaSourceEventListener.EventDispatcher var13,
      int var14
   ) {
      this.uid = var1;
      this.trackType = var2;
      this.callback = var3;
      this.chunkSource = var4;
      this.overridingDrmInitData = var5;
      this.allocator = var6;
      this.muxedAudioFormat = var9;
      this.drmSessionManager = var10;
      this.drmEventDispatcher = var11;
      this.loadErrorHandlingPolicy = var12;
      this.mediaSourceEventDispatcher = var13;
      this.metadataType = var14;
      this.loader = new Loader("Loader:HlsSampleStreamWrapper");
      this.nextChunkHolder = new HlsChunkSource.HlsChunkHolder();
      this.sampleQueueTrackIds = new int[0];
      Set var15 = MAPPABLE_TYPES;
      this.sampleQueueMappingDoneByType = new HashSet<>(var15.size());
      this.sampleQueueIndicesByType = new SparseIntArray(var15.size());
      this.sampleQueues = new HlsSampleStreamWrapper.HlsSampleQueue[0];
      this.sampleQueueIsAudioVideoFlags = new boolean[0];
      this.sampleQueuesEnabledStates = new boolean[0];
      ArrayList var16 = new ArrayList();
      this.mediaChunks = var16;
      this.readOnlyMediaChunks = Collections.unmodifiableList(var16);
      this.hlsSampleStreams = new ArrayList<>();
      this.maybeFinishPrepareRunnable = new HlsSampleStreamWrapper$$ExternalSyntheticLambda2(this);
      this.onTracksEndedRunnable = new HlsSampleStreamWrapper$$ExternalSyntheticLambda1(this);
      this.handler = Util.createHandlerForCurrentLooper();
      this.lastSeekPositionUs = var7;
      this.pendingResetPositionUs = var7;
   }

   @EnsuresNonNull({"trackGroups", "optionalTrackGroups"})
   private void assertIsPrepared() {
      Assertions.checkState(this.prepared);
      Assertions.checkNotNull(this.trackGroups);
      Assertions.checkNotNull(this.optionalTrackGroups);
   }

   @EnsuresNonNull({"trackGroups", "optionalTrackGroups", "trackGroupToSampleQueueIndex"})
   private void buildTracksFromSampleStreams() {
      int var7 = this.sampleQueues.length;
      boolean var8 = false;
      int var2 = 0;
      byte var4 = -2;
      int var5 = -1;

      while (true) {
         int var1 = 2;
         if (var2 >= var7) {
            TrackGroup var11 = this.chunkSource.getTrackGroup();
            int var20 = var11.length;
            this.primaryTrackGroupIndex = -1;
            this.trackGroupToSampleQueueIndex = new int[var7];
            var1 = 0;

            while (var1 < var7) {
               this.trackGroupToSampleQueueIndex[var1] = var1++;
            }

            TrackGroup[] var13 = new TrackGroup[var7];

            for (int var17 = 0; var17 < var7; var17++) {
               Format var12 = (Format)Assertions.checkStateNotNull(this.sampleQueues[var17].getUpstreamFormat());
               if (var17 == var5) {
                  Format[] var25 = new Format[var20];

                  for (int var19 = 0; var19 < var20; var19++) {
                     Format var24 = var11.getFormat(var19);
                     Format var22 = var24;
                     if (var4 == 1) {
                        Format var15 = this.muxedAudioFormat;
                        var22 = var24;
                        if (var15 != null) {
                           var22 = var24.withManifestFormatInfo(var15);
                        }
                     }

                     if (var20 == 1) {
                        var22 = var12.withManifestFormatInfo(var22);
                     } else {
                        var22 = deriveFormat(var22, var12, true);
                     }

                     var25[var19] = var22;
                  }

                  var13[var17] = new TrackGroup(this.uid, var25);
                  this.primaryTrackGroupIndex = var17;
               } else {
                  Format var21;
                  if (var4 == 2 && MimeTypes.isAudio(var12.sampleMimeType)) {
                     var21 = this.muxedAudioFormat;
                  } else {
                     var21 = null;
                  }

                  String var10 = this.uid;
                  if (var17 < var5) {
                     var2 = var17;
                  } else {
                     var2 = var17 - 1;
                  }

                  StringBuilder var14 = new StringBuilder(String.valueOf(var10).length() + 18);
                  var14.append(var10);
                  var14.append(":muxed:");
                  var14.append(var2);
                  var13[var17] = new TrackGroup(var14.toString(), deriveFormat(var21, var12, false));
               }
            }

            this.trackGroups = this.createTrackGroupArrayWithDrmInfo(var13);
            if (this.optionalTrackGroups == null) {
               var8 = true;
            }

            Assertions.checkState(var8);
            this.optionalTrackGroups = Collections.emptySet();
            return;
         }

         String var9 = ((Format)Assertions.checkStateNotNull(this.sampleQueues[var2].getUpstreamFormat())).sampleMimeType;
         if (!MimeTypes.isVideo(var9)) {
            if (MimeTypes.isAudio(var9)) {
               var1 = 1;
            } else if (MimeTypes.isText(var9)) {
               var1 = 3;
            } else {
               var1 = -2;
            }
         }

         int var3;
         byte var6;
         if (getTrackTypeScore(var1) > getTrackTypeScore(var4)) {
            var3 = var2;
            var6 = (byte)var1;
         } else {
            var6 = var4;
            var3 = var5;
            if (var1 == var4) {
               var6 = var4;
               var3 = var5;
               if (var5 != -1) {
                  var3 = -1;
                  var6 = var4;
               }
            }
         }

         var2++;
         var4 = var6;
         var5 = var3;
      }
   }

   private boolean canDiscardUpstreamMediaChunksFromIndex(int var1) {
      for (int var2 = var1; var2 < this.mediaChunks.size(); var2++) {
         if (this.mediaChunks.get(var2).shouldSpliceIn) {
            return false;
         }
      }

      HlsMediaChunk var3 = this.mediaChunks.get(var1);

      for (int var4 = 0; var4 < this.sampleQueues.length; var4++) {
         int var5 = var3.getFirstSampleIndex(var4);
         if (this.sampleQueues[var4].getReadIndex() > var5) {
            return false;
         }
      }

      return true;
   }

   private static DummyTrackOutput createFakeTrackOutput(int var0, int var1) {
      StringBuilder var2 = new StringBuilder(54);
      var2.append("Unmapped track with id ");
      var2.append(var0);
      var2.append(" of type ");
      var2.append(var1);
      Log.w("HlsSampleStreamWrapper", var2.toString());
      return new DummyTrackOutput();
   }

   private SampleQueue createSampleQueue(int var1, int var2) {
      int var4 = this.sampleQueues.length;
      boolean var6 = true;
      boolean var5 = var6;
      if (var2 != 1) {
         if (var2 == 2) {
            var5 = var6;
         } else {
            var5 = false;
         }
      }

      HlsSampleStreamWrapper.HlsSampleQueue var7 = new HlsSampleStreamWrapper.HlsSampleQueue(
         this.allocator, this.drmSessionManager, this.drmEventDispatcher, this.overridingDrmInitData
      );
      var7.setStartTimeUs(this.lastSeekPositionUs);
      if (var5) {
         var7.setDrmInitData(this.drmInitData);
      }

      var7.setSampleOffsetUs(this.sampleOffsetUs);
      HlsMediaChunk var8 = this.sourceChunk;
      if (var8 != null) {
         var7.setSourceChunk(var8);
      }

      var7.setUpstreamFormatChangeListener(this);
      int[] var10 = this.sampleQueueTrackIds;
      int var3 = var4 + 1;
      int[] var11 = Arrays.copyOf(var10, var3);
      this.sampleQueueTrackIds = var11;
      var11[var4] = var1;
      this.sampleQueues = (HlsSampleStreamWrapper.HlsSampleQueue[])Util.nullSafeArrayAppend(this.sampleQueues, var7);
      boolean[] var12 = Arrays.copyOf(this.sampleQueueIsAudioVideoFlags, var3);
      this.sampleQueueIsAudioVideoFlags = var12;
      var12[var4] = var5;
      var5 = this.haveAudioVideoSampleQueues;
      this.haveAudioVideoSampleQueues = var12[var4] | var5;
      this.sampleQueueMappingDoneByType.add(var2);
      this.sampleQueueIndicesByType.append(var2, var4);
      if (getTrackTypeScore(var2) > getTrackTypeScore(this.primarySampleQueueType)) {
         this.primarySampleQueueIndex = var4;
         this.primarySampleQueueType = var2;
      }

      this.sampleQueuesEnabledStates = Arrays.copyOf(this.sampleQueuesEnabledStates, var3);
      return var7;
   }

   private TrackGroupArray createTrackGroupArrayWithDrmInfo(TrackGroup[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         TrackGroup var5 = var1[var2];
         Format[] var4 = new Format[var5.length];

         for (int var3 = 0; var3 < var5.length; var3++) {
            Format var6 = var5.getFormat(var3);
            var4[var3] = var6.copyWithCryptoType(this.drmSessionManager.getCryptoType(var6));
         }

         var1[var2] = new TrackGroup(var5.id, var4);
      }

      return new TrackGroupArray(var1);
   }

   private static Format deriveFormat(Format var0, Format var1, boolean var2) {
      if (var0 == null) {
         return var1;
      } else {
         int var4 = MimeTypes.getTrackType(var1.sampleMimeType);
         String var5;
         String var6;
         if (Util.getCodecCountOfType(var0.codecs, var4) == 1) {
            var6 = Util.getCodecsOfType(var0.codecs, var4);
            var5 = MimeTypes.getMediaMimeType(var6);
         } else {
            var6 = MimeTypes.getCodecsCorrespondingToMimeType(var0.codecs, var1.sampleMimeType);
            var5 = var1.sampleMimeType;
         }

         Format.Builder var7 = var1.buildUpon()
            .setId(var0.id)
            .setLabel(var0.label)
            .setLanguage(var0.language)
            .setSelectionFlags(var0.selectionFlags)
            .setRoleFlags(var0.roleFlags);
         int var3;
         if (var2) {
            var3 = var0.averageBitrate;
         } else {
            var3 = -1;
         }

         var7 = var7.setAverageBitrate(var3);
         if (var2) {
            var3 = var0.peakBitrate;
         } else {
            var3 = -1;
         }

         Format.Builder var11 = var7.setPeakBitrate(var3).setCodecs(var6);
         if (var4 == 2) {
            var11.setWidth(var0.width).setHeight(var0.height).setFrameRate(var0.frameRate);
         }

         if (var5 != null) {
            var11.setSampleMimeType(var5);
         }

         if (var0.channelCount != -1 && var4 == 1) {
            var11.setChannelCount(var0.channelCount);
         }

         if (var0.metadata != null) {
            Metadata var10 = var0.metadata;
            Metadata var8 = var10;
            if (var1.metadata != null) {
               var8 = var1.metadata.copyWithAppendedEntriesFrom(var10);
            }

            var11.setMetadata(var8);
         }

         return var11.build();
      }
   }

   private void discardUpstream(int var1) {
      Assertions.checkState(this.loader.isLoading() ^ true);

      while (true) {
         if (var1 >= this.mediaChunks.size()) {
            var1 = -1;
            break;
         }

         if (this.canDiscardUpstreamMediaChunksFromIndex(var1)) {
            break;
         }

         var1++;
      }

      if (var1 != -1) {
         long var2 = this.getLastMediaChunk().endTimeUs;
         HlsMediaChunk var4 = this.discardUpstreamMediaChunksFromIndex(var1);
         if (this.mediaChunks.isEmpty()) {
            this.pendingResetPositionUs = this.lastSeekPositionUs;
         } else {
            ((HlsMediaChunk)Iterables.getLast(this.mediaChunks)).invalidateExtractor();
         }

         this.loadingFinished = false;
         this.mediaSourceEventDispatcher.upstreamDiscarded(this.primarySampleQueueType, var4.startTimeUs, var2);
      }
   }

   private HlsMediaChunk discardUpstreamMediaChunksFromIndex(int var1) {
      HlsMediaChunk var3 = this.mediaChunks.get(var1);
      ArrayList var4 = this.mediaChunks;
      Util.removeRange(var4, var1, var4.size());

      for (int var5 = 0; var5 < this.sampleQueues.length; var5++) {
         int var2 = var3.getFirstSampleIndex(var5);
         this.sampleQueues[var5].discardUpstreamSamples(var2);
      }

      return var3;
   }

   private boolean finishedReadingChunk(HlsMediaChunk var1) {
      int var4 = var1.uid;
      int var3 = this.sampleQueues.length;

      for (int var2 = 0; var2 < var3; var2++) {
         if (this.sampleQueuesEnabledStates[var2] && this.sampleQueues[var2].peekSourceId() == var4) {
            return false;
         }
      }

      return true;
   }

   private static boolean formatsMatch(Format var0, Format var1) {
      String var5 = var0.sampleMimeType;
      String var6 = var1.sampleMimeType;
      int var2 = MimeTypes.getTrackType(var5);
      boolean var3 = true;
      boolean var4 = true;
      if (var2 != 3) {
         if (var2 == MimeTypes.getTrackType(var6)) {
            var3 = var4;
         } else {
            var3 = false;
         }

         return var3;
      } else if (!Util.areEqual(var5, var6)) {
         return false;
      } else if (!"application/cea-608".equals(var5) && !"application/cea-708".equals(var5)) {
         return true;
      } else {
         if (var0.accessibilityChannel != var1.accessibilityChannel) {
            var3 = false;
         }

         return var3;
      }
   }

   private HlsMediaChunk getLastMediaChunk() {
      ArrayList var1 = this.mediaChunks;
      return (HlsMediaChunk)var1.get(var1.size() - 1);
   }

   private TrackOutput getMappedTrackOutput(int var1, int var2) {
      Assertions.checkArgument(MAPPABLE_TYPES.contains(var2));
      int var3 = this.sampleQueueIndicesByType.get(var2, -1);
      if (var3 == -1) {
         return null;
      } else {
         if (this.sampleQueueMappingDoneByType.add(var2)) {
            this.sampleQueueTrackIds[var3] = var1;
         }

         Object var4;
         if (this.sampleQueueTrackIds[var3] == var1) {
            var4 = this.sampleQueues[var3];
         } else {
            var4 = createFakeTrackOutput(var1, var2);
         }

         return (TrackOutput)var4;
      }
   }

   private static int getTrackTypeScore(int var0) {
      if (var0 != 1) {
         if (var0 != 2) {
            return var0 != 3 ? 0 : 1;
         } else {
            return 3;
         }
      } else {
         return 2;
      }
   }

   private void initMediaChunkLoad(HlsMediaChunk var1) {
      this.sourceChunk = var1;
      this.upstreamTrackFormat = var1.trackFormat;
      this.pendingResetPositionUs = -9223372036854775807L;
      this.mediaChunks.add(var1);
      Builder var5 = ImmutableList.builder();
      HlsSampleStreamWrapper.HlsSampleQueue[] var6 = this.sampleQueues;
      int var4 = var6.length;
      byte var3 = 0;

      for (int var2 = 0; var2 < var4; var2++) {
         var5.add(var6[var2].getWriteIndex());
      }

      var1.init(this, var5.build());
      var6 = this.sampleQueues;
      var4 = var6.length;

      for (int var7 = var3; var7 < var4; var7++) {
         HlsSampleStreamWrapper.HlsSampleQueue var9 = var6[var7];
         var9.setSourceChunk(var1);
         if (var1.shouldSpliceIn) {
            var9.splice();
         }
      }
   }

   private static boolean isMediaChunk(Chunk var0) {
      return var0 instanceof HlsMediaChunk;
   }

   private boolean isPendingReset() {
      boolean var1;
      if (this.pendingResetPositionUs != -9223372036854775807L) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   @EnsuresNonNull({"trackGroupToSampleQueueIndex"})
   @RequiresNonNull({"trackGroups"})
   private void mapSampleQueuesToMatchTrackGroups() {
      int var3 = this.trackGroups.length;
      int[] var4 = new int[var3];
      this.trackGroupToSampleQueueIndex = var4;
      Arrays.fill(var4, -1);

      for (int var1 = 0; var1 < var3; var1++) {
         int var2 = 0;

         while (true) {
            HlsSampleStreamWrapper.HlsSampleQueue[] var5 = this.sampleQueues;
            if (var2 >= var5.length) {
               break;
            }

            if (formatsMatch((Format)Assertions.checkStateNotNull(var5[var2].getUpstreamFormat()), this.trackGroups.get(var1).getFormat(0))) {
               this.trackGroupToSampleQueueIndex[var1] = var2;
               break;
            }

            var2++;
         }
      }

      Iterator var6 = this.hlsSampleStreams.iterator();

      while (var6.hasNext()) {
         ((HlsSampleStream)var6.next()).bindSampleQueue();
      }
   }

   private void maybeFinishPrepare() {
      if (!this.released && this.trackGroupToSampleQueueIndex == null && this.sampleQueuesBuilt) {
         HlsSampleStreamWrapper.HlsSampleQueue[] var3 = this.sampleQueues;
         int var2 = var3.length;

         for (int var1 = 0; var1 < var2; var1++) {
            if (var3[var1].getUpstreamFormat() == null) {
               return;
            }
         }

         if (this.trackGroups != null) {
            this.mapSampleQueuesToMatchTrackGroups();
         } else {
            this.buildTracksFromSampleStreams();
            this.setIsPrepared();
            this.callback.onPrepared();
         }
      }
   }

   private void onTracksEnded() {
      this.sampleQueuesBuilt = true;
      this.maybeFinishPrepare();
   }

   private void resetSampleQueues() {
      HlsSampleStreamWrapper.HlsSampleQueue[] var3 = this.sampleQueues;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].reset(this.pendingResetUpstreamFormats);
      }

      this.pendingResetUpstreamFormats = false;
   }

   private boolean seekInsideBufferUs(long var1) {
      int var4 = this.sampleQueues.length;

      for (int var3 = 0; var3 < var4; var3++) {
         if (!this.sampleQueues[var3].seekTo(var1, false) && (this.sampleQueueIsAudioVideoFlags[var3] || !this.haveAudioVideoSampleQueues)) {
            return false;
         }
      }

      return true;
   }

   @RequiresNonNull({"trackGroups", "optionalTrackGroups"})
   private void setIsPrepared() {
      this.prepared = true;
   }

   private void updateSampleStreams(SampleStream[] var1) {
      this.hlsSampleStreams.clear();

      for (SampleStream var4 : var1) {
         if (var4 != null) {
            this.hlsSampleStreams.add((HlsSampleStream)var4);
         }
      }
   }

   public int bindSampleQueueToSampleStream(int var1) {
      this.assertIsPrepared();
      Assertions.checkNotNull(this.trackGroupToSampleQueueIndex);
      int var3 = this.trackGroupToSampleQueueIndex[var1];
      byte var2 = -2;
      if (var3 == -1) {
         if (this.optionalTrackGroups.contains(this.trackGroups.get(var1))) {
            var2 = -3;
         }

         return var2;
      } else {
         boolean[] var4 = this.sampleQueuesEnabledStates;
         if (var4[var3]) {
            return -2;
         } else {
            var4[var3] = true;
            return var3;
         }
      }
   }

   @Override
   public boolean continueLoading(long var1) {
      if (!this.loadingFinished && !this.loader.isLoading() && !this.loader.hasFatalError()) {
         long var5;
         List var10;
         if (this.isPendingReset()) {
            List var11 = Collections.emptyList();
            long var7 = this.pendingResetPositionUs;
            HlsSampleStreamWrapper.HlsSampleQueue[] var12 = this.sampleQueues;
            int var4 = var12.length;
            int var3 = 0;

            while (true) {
               var10 = var11;
               var5 = var7;
               if (var3 >= var4) {
                  break;
               }

               var12[var3].setStartTimeUs(this.pendingResetPositionUs);
               var3++;
            }
         } else {
            var10 = this.readOnlyMediaChunks;
            HlsMediaChunk var16 = this.getLastMediaChunk();
            if (var16.isLoadCompleted()) {
               var5 = var16.endTimeUs;
            } else {
               var5 = Math.max(this.lastSeekPositionUs, var16.startTimeUs);
            }
         }

         this.nextChunkHolder.clear();
         HlsChunkSource var17 = this.chunkSource;
         boolean var9;
         if (!this.prepared && var10.isEmpty()) {
            var9 = false;
         } else {
            var9 = true;
         }

         var17.getNextChunk(var1, var5, var10, var9, this.nextChunkHolder);
         var9 = this.nextChunkHolder.endOfStream;
         Chunk var15 = this.nextChunkHolder.chunk;
         Uri var18 = this.nextChunkHolder.playlistUrl;
         if (var9) {
            this.pendingResetPositionUs = -9223372036854775807L;
            this.loadingFinished = true;
            return true;
         } else if (var15 == null) {
            if (var18 != null) {
               this.callback.onPlaylistRefreshRequired(var18);
            }

            return false;
         } else {
            if (isMediaChunk(var15)) {
               this.initMediaChunkLoad((HlsMediaChunk)var15);
            }

            this.loadingChunk = var15;
            var1 = this.loader.startLoading(var15, this, this.loadErrorHandlingPolicy.getMinimumLoadableRetryCount(var15.type));
            this.mediaSourceEventDispatcher
               .loadStarted(
                  new LoadEventInfo(var15.loadTaskId, var15.dataSpec, var1),
                  var15.type,
                  this.trackType,
                  var15.trackFormat,
                  var15.trackSelectionReason,
                  var15.trackSelectionData,
                  var15.startTimeUs,
                  var15.endTimeUs
               );
            return true;
         }
      } else {
         return false;
      }
   }

   public void continuePreparing() {
      if (!this.prepared) {
         this.continueLoading(this.lastSeekPositionUs);
      }
   }

   public void discardBuffer(long var1, boolean var3) {
      if (this.sampleQueuesBuilt && !this.isPendingReset()) {
         int var5 = this.sampleQueues.length;

         for (int var4 = 0; var4 < var5; var4++) {
            this.sampleQueues[var4].discardTo(var1, var3, this.sampleQueuesEnabledStates[var4]);
         }
      }
   }

   @Override
   public void endTracks() {
      this.tracksEnded = true;
      this.handler.post(this.onTracksEndedRunnable);
   }

   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      return this.chunkSource.getAdjustedSeekPositionUs(var1, var3);
   }

   @Override
   public long getBufferedPositionUs() {
      if (this.loadingFinished) {
         return Long.MIN_VALUE;
      } else if (this.isPendingReset()) {
         return this.pendingResetPositionUs;
      } else {
         long var5 = this.lastSeekPositionUs;
         HlsMediaChunk var7 = this.getLastMediaChunk();
         if (!var7.isLoadCompleted()) {
            if (this.mediaChunks.size() > 1) {
               ArrayList var9 = this.mediaChunks;
               var7 = (HlsMediaChunk)var9.get(var9.size() - 2);
            } else {
               var7 = null;
            }
         }

         long var3 = var5;
         if (var7 != null) {
            var3 = Math.max(var5, var7.endTimeUs);
         }

         var5 = var3;
         if (this.sampleQueuesBuilt) {
            HlsSampleStreamWrapper.HlsSampleQueue[] var10 = this.sampleQueues;
            int var2 = var10.length;
            int var1 = 0;

            while (true) {
               var5 = var3;
               if (var1 >= var2) {
                  break;
               }

               var3 = Math.max(var3, var10[var1].getLargestQueuedTimestampUs());
               var1++;
            }
         }

         return var5;
      }
   }

   @Override
   public long getNextLoadPositionUs() {
      if (this.isPendingReset()) {
         return this.pendingResetPositionUs;
      } else {
         long var1;
         if (this.loadingFinished) {
            var1 = Long.MIN_VALUE;
         } else {
            var1 = this.getLastMediaChunk().endTimeUs;
         }

         return var1;
      }
   }

   public int getPrimaryTrackGroupIndex() {
      return this.primaryTrackGroupIndex;
   }

   public TrackGroupArray getTrackGroups() {
      this.assertIsPrepared();
      return this.trackGroups;
   }

   @Override
   public boolean isLoading() {
      return this.loader.isLoading();
   }

   public boolean isReady(int var1) {
      boolean var2;
      if (!this.isPendingReset() && this.sampleQueues[var1].isReady(this.loadingFinished)) {
         var2 = true;
      } else {
         var2 = false;
      }

      return var2;
   }

   public boolean isVideoSampleStream() {
      boolean var1;
      if (this.primarySampleQueueType == 2) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   public void maybeThrowError() throws IOException {
      this.loader.maybeThrowError();
      this.chunkSource.maybeThrowError();
   }

   public void maybeThrowError(int var1) throws IOException {
      this.maybeThrowError();
      this.sampleQueues[var1].maybeThrowError();
   }

   public void maybeThrowPrepareError() throws IOException {
      this.maybeThrowError();
      if (this.loadingFinished && !this.prepared) {
         throw ParserException.createForMalformedContainer("Loading finished before preparation is complete.", null);
      }
   }

   public void onLoadCanceled(Chunk var1, long var2, long var4, boolean var6) {
      this.loadingChunk = null;
      LoadEventInfo var7 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.mediaSourceEventDispatcher
         .loadCanceled(var7, var1.type, this.trackType, var1.trackFormat, var1.trackSelectionReason, var1.trackSelectionData, var1.startTimeUs, var1.endTimeUs);
      if (!var6) {
         if (this.isPendingReset() || this.enabledTrackGroupCount == 0) {
            this.resetSampleQueues();
         }

         if (this.enabledTrackGroupCount > 0) {
            this.callback.onContinueLoadingRequested(this);
         }
      }
   }

   public void onLoadCompleted(Chunk var1, long var2, long var4) {
      this.loadingChunk = null;
      this.chunkSource.onChunkLoadCompleted(var1);
      LoadEventInfo var6 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var1.bytesLoaded());
      this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      this.mediaSourceEventDispatcher
         .loadCompleted(var6, var1.type, this.trackType, var1.trackFormat, var1.trackSelectionReason, var1.trackSelectionData, var1.startTimeUs, var1.endTimeUs);
      if (!this.prepared) {
         this.continueLoading(this.lastSeekPositionUs);
      } else {
         this.callback.onContinueLoadingRequested(this);
      }
   }

   public LoadErrorAction onLoadError(Chunk var1, long var2, long var4, IOException var6, int var7) {
      boolean var13 = isMediaChunk(var1);
      if (var13 && !((HlsMediaChunk)var1).isPublished() && var6 instanceof InvalidResponseCodeException) {
         int var8 = ((InvalidResponseCodeException)var6).responseCode;
         if (var8 == 410 || var8 == 404) {
            return Loader.RETRY;
         }
      }

      long var9 = var1.bytesLoaded();
      LoadEventInfo var15 = new LoadEventInfo(var1.loadTaskId, var1.dataSpec, var1.getUri(), var1.getResponseHeaders(), var2, var4, var9);
      LoadErrorInfo var16 = new LoadErrorInfo(
         var15,
         new MediaLoadData(
            var1.type,
            this.trackType,
            var1.trackFormat,
            var1.trackSelectionReason,
            var1.trackSelectionData,
            Util.usToMs(var1.startTimeUs),
            Util.usToMs(var1.endTimeUs)
         ),
         var6,
         var7
      );
      FallbackSelection var14 = this.loadErrorHandlingPolicy
         .getFallbackSelectionFor(TrackSelectionUtil.createFallbackOptions(this.chunkSource.getTrackSelection()), var16);
      boolean var12 = false;
      boolean var11;
      if (var14 != null && var14.type == 2) {
         var11 = this.chunkSource.maybeExcludeTrack(var1, var14.exclusionDurationMs);
      } else {
         var11 = false;
      }

      LoadErrorAction var20;
      if (var11) {
         if (var13 && var9 == 0L) {
            ArrayList var19 = this.mediaChunks;
            if ((HlsMediaChunk)var19.remove(var19.size() - 1) == var1) {
               var12 = true;
            }

            Assertions.checkState(var12);
            if (this.mediaChunks.isEmpty()) {
               this.pendingResetPositionUs = this.lastSeekPositionUs;
            } else {
               ((HlsMediaChunk)Iterables.getLast(this.mediaChunks)).invalidateExtractor();
            }
         }

         var20 = Loader.DONT_RETRY;
      } else {
         var2 = this.loadErrorHandlingPolicy.getRetryDelayMsFor(var16);
         if (var2 != -9223372036854775807L) {
            var20 = Loader.createRetryAction(false, var2);
         } else {
            var20 = Loader.DONT_RETRY_FATAL;
         }
      }

      var12 = var20.isRetry() ^ true;
      this.mediaSourceEventDispatcher
         .loadError(
            var15,
            var1.type,
            this.trackType,
            var1.trackFormat,
            var1.trackSelectionReason,
            var1.trackSelectionData,
            var1.startTimeUs,
            var1.endTimeUs,
            var6,
            var12
         );
      if (var12) {
         this.loadingChunk = null;
         this.loadErrorHandlingPolicy.onLoadTaskConcluded(var1.loadTaskId);
      }

      if (var11) {
         if (!this.prepared) {
            this.continueLoading(this.lastSeekPositionUs);
         } else {
            this.callback.onContinueLoadingRequested(this);
         }
      }

      return var20;
   }

   @Override
   public void onLoaderReleased() {
      HlsSampleStreamWrapper.HlsSampleQueue[] var3 = this.sampleQueues;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].release();
      }
   }

   public void onNewExtractor() {
      this.sampleQueueMappingDoneByType.clear();
   }

   public boolean onPlaylistError(Uri var1, LoadErrorInfo var2, boolean var3) {
      boolean var7 = this.chunkSource.obtainsChunksForPlaylist(var1);
      boolean var6 = true;
      if (!var7) {
         return true;
      } else {
         long var4;
         label26: {
            if (!var3) {
               FallbackSelection var8 = this.loadErrorHandlingPolicy
                  .getFallbackSelectionFor(TrackSelectionUtil.createFallbackOptions(this.chunkSource.getTrackSelection()), var2);
               if (var8 != null && var8.type == 2) {
                  var4 = var8.exclusionDurationMs;
                  break label26;
               }
            }

            var4 = -9223372036854775807L;
         }

         if (this.chunkSource.onPlaylistError(var1, var4) && var4 != -9223372036854775807L) {
            var3 = var6;
         } else {
            var3 = false;
         }

         return var3;
      }
   }

   public void onPlaylistUpdated() {
      if (!this.mediaChunks.isEmpty()) {
         HlsMediaChunk var2 = (HlsMediaChunk)Iterables.getLast(this.mediaChunks);
         int var1 = this.chunkSource.getChunkPublicationState(var2);
         if (var1 == 1) {
            var2.publish();
         } else if (var1 == 2 && !this.loadingFinished && this.loader.isLoading()) {
            this.loader.cancelLoading();
         }
      }
   }

   @Override
   public void onUpstreamFormatChanged(Format var1) {
      this.handler.post(this.maybeFinishPrepareRunnable);
   }

   public void prepareWithMultivariantPlaylistInfo(TrackGroup[] var1, int var2, int... var3) {
      this.trackGroups = this.createTrackGroupArrayWithDrmInfo(var1);
      this.optionalTrackGroups = new HashSet<>();

      for (int var6 : var3) {
         this.optionalTrackGroups.add(this.trackGroups.get(var6));
      }

      this.primaryTrackGroupIndex = var2;
      Handler var8 = this.handler;
      HlsSampleStreamWrapper.Callback var7 = this.callback;
      Objects.requireNonNull(var7);
      var8.post(new HlsSampleStreamWrapper$$ExternalSyntheticLambda0(var7));
      this.setIsPrepared();
   }

   public int readData(int var1, FormatHolder var2, DecoderInputBuffer var3, int var4) {
      if (this.isPendingReset()) {
         return -3;
      } else {
         boolean var7 = this.mediaChunks.isEmpty();
         byte var6 = 0;
         if (!var7) {
            int var5 = 0;

            while (var5 < this.mediaChunks.size() - 1 && this.finishedReadingChunk(this.mediaChunks.get(var5))) {
               var5++;
            }

            Util.removeRange(this.mediaChunks, 0, var5);
            HlsMediaChunk var8 = this.mediaChunks.get(0);
            Format var9 = var8.trackFormat;
            if (!var9.equals(this.downstreamTrackFormat)) {
               this.mediaSourceEventDispatcher
                  .downstreamFormatChanged(this.trackType, var9, var8.trackSelectionReason, var8.trackSelectionData, var8.startTimeUs);
            }

            this.downstreamTrackFormat = var9;
         }

         if (!this.mediaChunks.isEmpty() && !this.mediaChunks.get(0).isPublished()) {
            return -3;
         } else {
            var4 = this.sampleQueues[var1].read(var2, var3, var4, this.loadingFinished);
            if (var4 == -5) {
               Format var15 = (Format)Assertions.checkNotNull(var2.format);
               Format var11 = var15;
               if (var1 == this.primarySampleQueueIndex) {
                  int var14 = this.sampleQueues[var1].peekSourceId();
                  var1 = var6;

                  while (var1 < this.mediaChunks.size() && this.mediaChunks.get(var1).uid != var14) {
                     var1++;
                  }

                  Format var12;
                  if (var1 < this.mediaChunks.size()) {
                     var12 = this.mediaChunks.get(var1).trackFormat;
                  } else {
                     var12 = (Format)Assertions.checkNotNull(this.upstreamTrackFormat);
                  }

                  var11 = var15.withManifestFormatInfo(var12);
               }

               var2.format = var11;
            }

            return var4;
         }
      }
   }

   @Override
   public void reevaluateBuffer(long var1) {
      if (!this.loader.hasFatalError() && !this.isPendingReset()) {
         if (this.loader.isLoading()) {
            Assertions.checkNotNull(this.loadingChunk);
            if (this.chunkSource.shouldCancelLoad(var1, this.loadingChunk, this.readOnlyMediaChunks)) {
               this.loader.cancelLoading();
            }

            return;
         }

         int var3 = this.readOnlyMediaChunks.size();

         while (var3 > 0 && this.chunkSource.getChunkPublicationState(this.readOnlyMediaChunks.get(var3 - 1)) == 2) {
            var3--;
         }

         if (var3 < this.readOnlyMediaChunks.size()) {
            this.discardUpstream(var3);
         }

         var3 = this.chunkSource.getPreferredQueueSize(var1, this.readOnlyMediaChunks);
         if (var3 < this.mediaChunks.size()) {
            this.discardUpstream(var3);
         }
      }
   }

   public void release() {
      if (this.prepared) {
         HlsSampleStreamWrapper.HlsSampleQueue[] var3 = this.sampleQueues;
         int var2 = var3.length;

         for (int var1 = 0; var1 < var2; var1++) {
            var3[var1].preRelease();
         }
      }

      this.loader.release(this);
      this.handler.removeCallbacksAndMessages(null);
      this.released = true;
      this.hlsSampleStreams.clear();
   }

   @Override
   public void seekMap(SeekMap var1) {
   }

   public boolean seekToUs(long var1, boolean var3) {
      this.lastSeekPositionUs = var1;
      if (this.isPendingReset()) {
         this.pendingResetPositionUs = var1;
         return true;
      } else {
         boolean var6 = this.sampleQueuesBuilt;
         int var4 = 0;
         if (var6 && !var3 && this.seekInsideBufferUs(var1)) {
            return false;
         } else {
            this.pendingResetPositionUs = var1;
            this.loadingFinished = false;
            this.mediaChunks.clear();
            if (this.loader.isLoading()) {
               if (this.sampleQueuesBuilt) {
                  HlsSampleStreamWrapper.HlsSampleQueue[] var7 = this.sampleQueues;

                  for (int var5 = var7.length; var4 < var5; var4++) {
                     var7[var4].discardToEnd();
                  }
               }

               this.loader.cancelLoading();
            } else {
               this.loader.clearFatalError();
               this.resetSampleQueues();
            }

            return true;
         }
      }
   }

   public boolean selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5, boolean var7) {
      this.assertIsPrepared();
      int var11 = this.enabledTrackGroupCount;
      int var9 = 0;
      byte var10 = 0;

      for (int var8 = 0; var8 < var1.length; var8++) {
         HlsSampleStream var16 = (HlsSampleStream)var3[var8];
         if (var16 != null && (var1[var8] == null || !var2[var8])) {
            this.enabledTrackGroupCount--;
            var16.unbindSampleQueue();
            var3[var8] = null;
         }
      }

      boolean var12;
      if (var7 || (this.seenFirstTrackSelection ? var11 == 0 : var5 != this.lastSeekPositionUs)) {
         var12 = true;
      } else {
         var12 = false;
      }

      ExoTrackSelection var17 = this.chunkSource.getTrackSelection();
      ExoTrackSelection var20 = var17;
      int var21 = 0;

      while (var21 < var1.length) {
         ExoTrackSelection var30 = var1[var21];
         boolean var13;
         if (var30 == null) {
            var30 = var20;
            var13 = var12;
         } else {
            var11 = this.trackGroups.indexOf(var30.getTrackGroup());
            if (var11 == this.primaryTrackGroupIndex) {
               this.chunkSource.setTrackSelection(var30);
               var20 = var30;
            }

            var30 = var20;
            var13 = var12;
            if (var3[var21] == null) {
               this.enabledTrackGroupCount++;
               var3[var21] = new HlsSampleStream(this, var11);
               var4[var21] = true;
               var30 = var20;
               var13 = var12;
               if (this.trackGroupToSampleQueueIndex != null) {
                  ((HlsSampleStream)var3[var21]).bindSampleQueue();
                  var30 = var20;
                  var13 = var12;
                  if (!var12) {
                     HlsSampleStreamWrapper.HlsSampleQueue var32 = this.sampleQueues[this.trackGroupToSampleQueueIndex[var11]];
                     if (!var32.seekTo(var5, true) && var32.getReadIndex() != 0) {
                        var12 = true;
                     } else {
                        var12 = false;
                     }

                     var13 = var12;
                     var30 = var20;
                  }
               }
            }
         }

         var21++;
         var20 = var30;
         var12 = var13;
      }

      boolean var29;
      if (this.enabledTrackGroupCount == 0) {
         this.chunkSource.reset();
         this.downstreamTrackFormat = null;
         this.pendingResetUpstreamFormats = true;
         this.mediaChunks.clear();
         if (this.loader.isLoading()) {
            if (this.sampleQueuesBuilt) {
               HlsSampleStreamWrapper.HlsSampleQueue[] var18 = this.sampleQueues;
               var9 = var18.length;

               for (int var22 = var10; var22 < var9; var22++) {
                  var18[var22].discardToEnd();
               }
            }

            this.loader.cancelLoading();
            var29 = var12;
         } else {
            this.resetSampleQueues();
            var29 = var12;
         }
      } else {
         if (!this.mediaChunks.isEmpty() && !Util.areEqual(var20, var17)) {
            label79: {
               if (!this.seenFirstTrackSelection) {
                  long var14 = 0L;
                  if (var5 < 0L) {
                     var14 = -var5;
                  }

                  HlsMediaChunk var33 = this.getLastMediaChunk();
                  MediaChunkIterator[] var19 = this.chunkSource.createMediaChunkIterators(var33, var5);
                  var20.updateSelectedTrack(var5, var14, -9223372036854775807L, this.readOnlyMediaChunks, var19);
                  var21 = this.chunkSource.getTrackGroup().indexOf(var33.trackFormat);
                  if (var20.getSelectedIndexInTrackGroup() == var21) {
                     var24 = false;
                     break label79;
                  }
               }

               var24 = true;
            }

            if (var24) {
               this.pendingResetUpstreamFormats = true;
               var7 = true;
               var12 = true;
            }
         }

         var29 = var12;
         if (var12) {
            this.seekToUs(var5, var7);
            var21 = var9;

            while (true) {
               var29 = var12;
               if (var21 >= var3.length) {
                  break;
               }

               if (var3[var21] != null) {
                  var4[var21] = true;
               }

               var21++;
            }
         }
      }

      this.updateSampleStreams(var3);
      this.seenFirstTrackSelection = true;
      return var29;
   }

   public void setDrmInitData(DrmInitData var1) {
      if (!Util.areEqual(this.drmInitData, var1)) {
         this.drmInitData = var1;
         int var2 = 0;

         while (true) {
            HlsSampleStreamWrapper.HlsSampleQueue[] var3 = this.sampleQueues;
            if (var2 >= var3.length) {
               break;
            }

            if (this.sampleQueueIsAudioVideoFlags[var2]) {
               var3[var2].setDrmInitData(var1);
            }

            var2++;
         }
      }
   }

   public void setIsTimestampMaster(boolean var1) {
      this.chunkSource.setIsTimestampMaster(var1);
   }

   public void setSampleOffsetUs(long var1) {
      if (this.sampleOffsetUs != var1) {
         this.sampleOffsetUs = var1;
         HlsSampleStreamWrapper.HlsSampleQueue[] var5 = this.sampleQueues;
         int var4 = var5.length;

         for (int var3 = 0; var3 < var4; var3++) {
            var5[var3].setSampleOffsetUs(var1);
         }
      }
   }

   public int skipData(int var1, long var2) {
      if (this.isPendingReset()) {
         return 0;
      } else {
         HlsSampleStreamWrapper.HlsSampleQueue var7 = this.sampleQueues[var1];
         int var5 = var7.getSkipCount(var2, this.loadingFinished);
         HlsMediaChunk var6 = (HlsMediaChunk)Iterables.getLast(this.mediaChunks, null);
         int var4 = var5;
         if (var6 != null) {
            var4 = var5;
            if (!var6.isPublished()) {
               var4 = var7.getReadIndex();
               var4 = Math.min(var5, var6.getFirstSampleIndex(var1) - var4);
            }
         }

         var7.skip(var4);
         return var4;
      }
   }

   @Override
   public TrackOutput track(int var1, int var2) {
      Object var4;
      if (MAPPABLE_TYPES.contains(var2)) {
         var4 = this.getMappedTrackOutput(var1, var2);
      } else {
         int var3 = 0;

         while (true) {
            var4 = this.sampleQueues;
            if (var3 >= ((Object[])var4).length) {
               var4 = null;
               break;
            }

            if (this.sampleQueueTrackIds[var3] == var1) {
               var4 = ((Object[])var4)[var3];
               break;
            }

            var3++;
         }
      }

      Object var5 = var4;
      if (var4 == null) {
         if (this.tracksEnded) {
            return createFakeTrackOutput(var1, var2);
         }

         var5 = this.createSampleQueue(var1, var2);
      }

      if (var2 == 5) {
         if (this.emsgUnwrappingTrackOutput == null) {
            this.emsgUnwrappingTrackOutput = new HlsSampleStreamWrapper.EmsgUnwrappingTrackOutput((TrackOutput)var5, this.metadataType);
         }

         return this.emsgUnwrappingTrackOutput;
      } else {
         return (TrackOutput)var5;
      }
   }

   public void unbindSampleQueue(int var1) {
      this.assertIsPrepared();
      Assertions.checkNotNull(this.trackGroupToSampleQueueIndex);
      var1 = this.trackGroupToSampleQueueIndex[var1];
      Assertions.checkState(this.sampleQueuesEnabledStates[var1]);
      this.sampleQueuesEnabledStates[var1] = false;
   }

   public interface Callback extends SequenceableLoader.Callback<HlsSampleStreamWrapper> {
      void onPlaylistRefreshRequired(Uri var1);

      void onPrepared();
   }

   private static class EmsgUnwrappingTrackOutput implements TrackOutput {
      private static final Format EMSG_FORMAT = new Format.Builder().setSampleMimeType("application/x-emsg").build();
      private static final Format ID3_FORMAT = new Format.Builder().setSampleMimeType("application/id3").build();
      private byte[] buffer;
      private int bufferPosition;
      private final TrackOutput delegate;
      private final Format delegateFormat;
      private final EventMessageDecoder emsgDecoder = new EventMessageDecoder();
      private Format format;

      public EmsgUnwrappingTrackOutput(TrackOutput var1, int var2) {
         this.delegate = var1;
         if (var2 != 1) {
            if (var2 != 3) {
               StringBuilder var3 = new StringBuilder(33);
               var3.append("Unknown metadataType: ");
               var3.append(var2);
               throw new IllegalArgumentException(var3.toString());
            }

            this.delegateFormat = EMSG_FORMAT;
         } else {
            this.delegateFormat = ID3_FORMAT;
         }

         this.buffer = new byte[0];
         this.bufferPosition = 0;
      }

      private boolean emsgContainsExpectedWrappedFormat(EventMessage var1) {
         Format var3 = var1.getWrappedMetadataFormat();
         boolean var2;
         if (var3 != null && Util.areEqual(this.delegateFormat.sampleMimeType, var3.sampleMimeType)) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }

      private void ensureBufferCapacity(int var1) {
         byte[] var2 = this.buffer;
         if (var2.length < var1) {
            this.buffer = Arrays.copyOf(var2, var1 + var1 / 2);
         }
      }

      private ParsableByteArray getSampleAndTrimBuffer(int var1, int var2) {
         int var3 = this.bufferPosition - var2;
         ParsableByteArray var5 = new ParsableByteArray(Arrays.copyOfRange(this.buffer, var3 - var1, var3));
         byte[] var4 = this.buffer;
         System.arraycopy(var4, var3, var4, 0, var2);
         this.bufferPosition = var2;
         return var5;
      }

      @Override
      public void format(Format var1) {
         this.format = var1;
         this.delegate.format(this.delegateFormat);
      }

      @Override
      public int sampleData(DataReader var1, int var2, boolean var3, int var4) throws IOException {
         this.ensureBufferCapacity(this.bufferPosition + var2);
         var2 = var1.read(this.buffer, this.bufferPosition, var2);
         if (var2 == -1) {
            if (var3) {
               return -1;
            } else {
               throw new EOFException();
            }
         } else {
            this.bufferPosition += var2;
            return var2;
         }
      }

      @Override
      public void sampleData(ParsableByteArray var1, int var2, int var3) {
         this.ensureBufferCapacity(this.bufferPosition + var2);
         var1.readBytes(this.buffer, this.bufferPosition, var2);
         this.bufferPosition += var2;
      }

      @Override
      public void sampleMetadata(long var1, int var3, int var4, int var5, TrackOutput.CryptoData var6) {
         Assertions.checkNotNull(this.format);
         ParsableByteArray var7 = this.getSampleAndTrimBuffer(var4, var5);
         if (!Util.areEqual(this.format.sampleMimeType, this.delegateFormat.sampleMimeType)) {
            if (!"application/x-emsg".equals(this.format.sampleMimeType)) {
               String var9 = String.valueOf(this.format.sampleMimeType);
               String var10;
               if (var9.length() != 0) {
                  var10 = "Ignoring sample for unsupported format: ".concat(var9);
               } else {
                  var10 = new String("Ignoring sample for unsupported format: ");
               }

               Log.w("HlsSampleStreamWrapper", var10);
               return;
            }

            EventMessage var11 = this.emsgDecoder.decode(var7);
            if (!this.emsgContainsExpectedWrappedFormat(var11)) {
               Log.w(
                  "HlsSampleStreamWrapper",
                  String.format(
                     "Ignoring EMSG. Expected it to contain wrapped %s but actual wrapped format: %s",
                     this.delegateFormat.sampleMimeType,
                     var11.getWrappedMetadataFormat()
                  )
               );
               return;
            }

            var7 = new ParsableByteArray((byte[])Assertions.checkNotNull(var11.getWrappedMetadataBytes()));
         }

         var4 = var7.bytesLeft();
         this.delegate.sampleData(var7, var4);
         this.delegate.sampleMetadata(var1, var3, var4, var5, var6);
      }
   }

   private static final class HlsSampleQueue extends SampleQueue {
      private DrmInitData drmInitData;
      private final Map<String, DrmInitData> overridingDrmInitData;

      private HlsSampleQueue(Allocator var1, DrmSessionManager var2, DrmSessionEventListener.EventDispatcher var3, Map<String, DrmInitData> var4) {
         super(var1, var2, var3);
         this.overridingDrmInitData = var4;
      }

      private Metadata getAdjustedMetadata(Metadata var1) {
         if (var1 == null) {
            return null;
         } else {
            int var5 = var1.length();
            int var4 = 0;
            int var2 = 0;

            int var3;
            while (true) {
               if (var2 >= var5) {
                  var3 = -1;
                  break;
               }

               Metadata.Entry var6 = var1.get(var2);
               if (var6 instanceof PrivFrame && "com.apple.streaming.transportStreamTimestamp".equals(((PrivFrame)var6).owner)) {
                  var3 = var2;
                  break;
               }

               var2++;
            }

            if (var3 == -1) {
               return var1;
            } else if (var5 == 1) {
               return null;
            } else {
               Metadata.Entry[] var9 = new Metadata.Entry[var5 - 1];

               for (int var7 = var4; var7 < var5; var7++) {
                  if (var7 != var3) {
                     if (var7 < var3) {
                        var4 = var7;
                     } else {
                        var4 = var7 - 1;
                     }

                     var9[var4] = var1.get(var7);
                  }
               }

               return new Metadata(var9);
            }
         }
      }

      @Override
      public Format getAdjustedUpstreamFormat(Format var1) {
         DrmInitData var2 = this.drmInitData;
         if (var2 == null) {
            var2 = var1.drmInitData;
         }

         DrmInitData var3 = var2;
         if (var2 != null) {
            DrmInitData var4 = this.overridingDrmInitData.get(var2.schemeType);
            var3 = var2;
            if (var4 != null) {
               var3 = var4;
            }
         }

         Metadata var6 = this.getAdjustedMetadata(var1.metadata);
         if (var3 == var1.drmInitData && var6 == var1.metadata) {
            return super.getAdjustedUpstreamFormat(var1);
         } else {
            Format var5 = var1.buildUpon().setDrmInitData(var3).setMetadata(var6).build();
            return super.getAdjustedUpstreamFormat(var5);
         }
      }

      @Override
      public void sampleMetadata(long var1, int var3, int var4, int var5, TrackOutput.CryptoData var6) {
         super.sampleMetadata(var1, var3, var4, var5, var6);
      }

      public void setDrmInitData(DrmInitData var1) {
         this.drmInitData = var1;
         this.invalidateUpstreamFormatAdjustment();
      }

      public void setSourceChunk(HlsMediaChunk var1) {
         this.sourceId(var1.uid);
      }
   }
}
