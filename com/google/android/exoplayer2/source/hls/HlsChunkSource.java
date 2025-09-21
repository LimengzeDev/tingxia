package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.os.SystemClock;
import android.util.Pair;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.DataChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.hls.playlist.HlsMediaPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.DataSpec.Builder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.UriUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Iterables;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;

class HlsChunkSource {
   public static final int CHUNK_PUBLICATION_STATE_PRELOAD = 0;
   public static final int CHUNK_PUBLICATION_STATE_PUBLISHED = 1;
   public static final int CHUNK_PUBLICATION_STATE_REMOVED = 2;
   private static final int KEY_CACHE_SIZE = 4;
   private final DataSource encryptionDataSource;
   private Uri expectedPlaylistUrl;
   private final HlsExtractorFactory extractorFactory;
   private IOException fatalError;
   private boolean independentSegments;
   private boolean isTimestampMaster;
   private final FullSegmentEncryptionKeyCache keyCache;
   private long liveEdgeInPeriodTimeUs;
   private final DataSource mediaDataSource;
   private final List<Format> muxedCaptionFormats;
   private final PlayerId playerId;
   private final Format[] playlistFormats;
   private final HlsPlaylistTracker playlistTracker;
   private final Uri[] playlistUrls;
   private byte[] scratchSpace;
   private boolean seenExpectedPlaylistError;
   private final TimestampAdjusterProvider timestampAdjusterProvider;
   private final TrackGroup trackGroup;
   private ExoTrackSelection trackSelection;

   public HlsChunkSource(
      HlsExtractorFactory var1,
      HlsPlaylistTracker var2,
      Uri[] var3,
      Format[] var4,
      HlsDataSourceFactory var5,
      TransferListener var6,
      TimestampAdjusterProvider var7,
      List<Format> var8,
      PlayerId var9
   ) {
      this.extractorFactory = var1;
      this.playlistTracker = var2;
      this.playlistUrls = var3;
      this.playlistFormats = var4;
      this.timestampAdjusterProvider = var7;
      this.muxedCaptionFormats = var8;
      this.playerId = var9;
      this.keyCache = new FullSegmentEncryptionKeyCache(4);
      this.scratchSpace = Util.EMPTY_BYTE_ARRAY;
      this.liveEdgeInPeriodTimeUs = -9223372036854775807L;
      DataSource var11 = var5.createDataSource(1);
      this.mediaDataSource = var11;
      if (var6 != null) {
         var11.addTransferListener(var6);
      }

      this.encryptionDataSource = var5.createDataSource(3);
      this.trackGroup = new TrackGroup(var4);
      ArrayList var12 = new ArrayList();

      for (int var10 = 0; var10 < var3.length; var10++) {
         if ((var4[var10].roleFlags & 16384) == 0) {
            var12.add(var10);
         }
      }

      this.trackSelection = new HlsChunkSource.InitializationTrackSelection(this.trackGroup, Ints.toArray(var12));
   }

   private static Uri getFullEncryptionKeyUri(HlsMediaPlaylist var0, HlsMediaPlaylist.SegmentBase var1) {
      return var1 != null && var1.fullSegmentEncryptionKeyUri != null ? UriUtil.resolveToUri(var0.baseUri, var1.fullSegmentEncryptionKeyUri) : null;
   }

   private Pair<Long, Integer> getNextMediaSequenceAndPartIndex(HlsMediaChunk var1, boolean var2, HlsMediaPlaylist var3, long var4, long var6) {
      int var9 = -1;
      if (var1 != null && !var2) {
         Pair var19;
         if (var1.isLoadCompleted()) {
            if (var1.partIndex == -1) {
               var4 = var1.getNextChunkIndex();
            } else {
               var4 = var1.chunkIndex;
            }

            if (var1.partIndex != -1) {
               var9 = var1.partIndex + 1;
            }

            var19 = new Pair(var4, var9);
         } else {
            var19 = new Pair(var1.chunkIndex, var1.partIndex);
         }

         return var19;
      } else {
         long var14 = var3.durationUs;
         long var12 = var6;
         if (var1 != null) {
            if (this.independentSegments) {
               var12 = var6;
            } else {
               var12 = var1.startTimeUs;
            }
         }

         if (!var3.hasEndTag && var12 >= var14 + var4) {
            return new Pair(var3.mediaSequence + (long)var3.segments.size(), -1);
         } else {
            var12 -= var4;
            List var16 = var3.segments;
            var2 = this.playlistTracker.isLive();
            int var8 = 0;
            if (var2 && var1 != null) {
               var2 = false;
            } else {
               var2 = true;
            }

            int var11 = Util.binarySearchFloor(var16, var12, true, var2);
            var6 = (long)var11 + var3.mediaSequence;
            int var10 = var9;
            var4 = var6;
            if (var11 >= 0) {
               HlsMediaPlaylist.Segment var17 = var3.segments.get(var11);
               List var18;
               if (var12 < var17.relativeStartTimeUs + var17.durationUs) {
                  var18 = var17.parts;
               } else {
                  var18 = var3.trailingParts;
               }

               while (true) {
                  var10 = var9;
                  var4 = var6;
                  if (var8 >= var18.size()) {
                     break;
                  }

                  HlsMediaPlaylist.Part var27 = (HlsMediaPlaylist.Part)var18.get(var8);
                  if (var12 < var27.relativeStartTimeUs + var27.durationUs) {
                     var10 = var9;
                     var4 = var6;
                     if (var27.isIndependent) {
                        if (var18 == var3.trailingParts) {
                           var4 = 1L;
                        } else {
                           var4 = 0L;
                        }

                        var4 = var6 + var4;
                        var10 = var8;
                     }
                     break;
                  }

                  var8++;
               }
            }

            return new Pair(var4, var10);
         }
      }
   }

   private static HlsChunkSource.SegmentBaseHolder getNextSegmentHolder(HlsMediaPlaylist var0, long var1, int var3) {
      int var5 = (int)(var1 - var0.mediaSequence);
      int var4 = var0.segments.size();
      HlsChunkSource.SegmentBaseHolder var6 = null;
      if (var5 == var4) {
         if (var3 == -1) {
            var3 = 0;
         }

         if (var3 < var0.trailingParts.size()) {
            var6 = new HlsChunkSource.SegmentBaseHolder(var0.trailingParts.get(var3), var1, var3);
         }

         return var6;
      } else {
         HlsMediaPlaylist.Segment var8 = var0.segments.get(var5);
         if (var3 == -1) {
            return new HlsChunkSource.SegmentBaseHolder(var8, var1, -1);
         } else if (var3 < var8.parts.size()) {
            return new HlsChunkSource.SegmentBaseHolder(var8.parts.get(var3), var1, var3);
         } else {
            var3 = var5 + 1;
            if (var3 < var0.segments.size()) {
               return new HlsChunkSource.SegmentBaseHolder(var0.segments.get(var3), var1 + 1L, -1);
            } else {
               return !var0.trailingParts.isEmpty() ? new HlsChunkSource.SegmentBaseHolder(var0.trailingParts.get(0), var1 + 1L, 0) : null;
            }
         }
      }
   }

   static List<HlsMediaPlaylist.SegmentBase> getSegmentBaseList(HlsMediaPlaylist var0, long var1, int var3) {
      int var6 = (int)(var1 - var0.mediaSequence);
      if (var6 >= 0 && var0.segments.size() >= var6) {
         ArrayList var9 = new ArrayList();
         int var7 = var0.segments.size();
         byte var5 = 0;
         int var4 = var3;
         if (var6 < var7) {
            var4 = var6;
            if (var3 != -1) {
               HlsMediaPlaylist.Segment var8 = var0.segments.get(var6);
               if (var3 == 0) {
                  var9.add(var8);
               } else if (var3 < var8.parts.size()) {
                  var9.addAll(var8.parts.subList(var3, var8.parts.size()));
               }

               var4 = var6 + 1;
            }

            var9.addAll(var0.segments.subList(var4, var0.segments.size()));
            var4 = 0;
         }

         if (var0.partTargetDurationUs != -9223372036854775807L) {
            if (var4 == -1) {
               var4 = var5;
            }

            if (var4 < var0.trailingParts.size()) {
               var9.addAll(var0.trailingParts.subList(var4, var0.trailingParts.size()));
            }
         }

         return Collections.unmodifiableList(var9);
      } else {
         return ImmutableList.of();
      }
   }

   private Chunk maybeCreateEncryptionChunkFor(Uri var1, int var2) {
      if (var1 == null) {
         return null;
      } else {
         byte[] var3 = this.keyCache.remove(var1);
         if (var3 != null) {
            this.keyCache.put(var1, var3);
            return null;
         } else {
            DataSpec var4 = new Builder().setUri(var1).setFlags(1).build();
            return new HlsChunkSource.EncryptionKeyChunk(
               this.encryptionDataSource,
               var4,
               this.playlistFormats[var2],
               this.trackSelection.getSelectionReason(),
               this.trackSelection.getSelectionData(),
               this.scratchSpace
            );
         }
      }
   }

   private long resolveTimeToLiveEdgeUs(long var1) {
      long var6 = this.liveEdgeInPeriodTimeUs;
      long var4 = -9223372036854775807L;
      boolean var3;
      if (var6 != -9223372036854775807L) {
         var3 = true;
      } else {
         var3 = false;
      }

      if (var3) {
         var4 = var6 - var1;
      }

      return var4;
   }

   private void updateLiveEdgeTimeUs(HlsMediaPlaylist var1) {
      long var2;
      if (var1.hasEndTag) {
         var2 = -9223372036854775807L;
      } else {
         var2 = var1.getEndTimeUs() - this.playlistTracker.getInitialStartTimeUs();
      }

      this.liveEdgeInPeriodTimeUs = var2;
   }

   public MediaChunkIterator[] createMediaChunkIterators(HlsMediaChunk var1, long var2) {
      int var4;
      if (var1 == null) {
         var4 = -1;
      } else {
         var4 = this.trackGroup.indexOf(var1.trackFormat);
      }

      int var6 = this.trackSelection.length();
      MediaChunkIterator[] var13 = new MediaChunkIterator[var6];

      for (int var5 = 0; var5 < var6; var5++) {
         int var7 = this.trackSelection.getIndexInTrackGroup(var5);
         Uri var14 = this.playlistUrls[var7];
         if (!this.playlistTracker.isSnapshotValid(var14)) {
            var13[var5] = MediaChunkIterator.EMPTY;
         } else {
            HlsMediaPlaylist var15 = this.playlistTracker.getPlaylistSnapshot(var14, false);
            Assertions.checkNotNull(var15);
            long var10 = var15.startTimeUs - this.playlistTracker.getInitialStartTimeUs();
            boolean var12;
            if (var7 != var4) {
               var12 = true;
            } else {
               var12 = false;
            }

            Pair var17 = this.getNextMediaSequenceAndPartIndex(var1, var12, var15, var10, var2);
            long var8 = (Long)var17.first;
            var7 = (Integer)var17.second;
            var13[var5] = new HlsChunkSource.HlsMediaPlaylistSegmentIterator(var15.baseUri, var10, getSegmentBaseList(var15, var8, var7));
         }
      }

      return var13;
   }

   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      int var4 = this.trackSelection.getSelectedIndex();
      Uri[] var11 = this.playlistUrls;
      HlsMediaPlaylist var15;
      if (var4 < var11.length && var4 != -1) {
         var15 = this.playlistTracker.getPlaylistSnapshot(var11[this.trackSelection.getSelectedIndexInTrackGroup()], true);
      } else {
         var15 = null;
      }

      long var5 = var1;
      if (var15 != null) {
         var5 = var1;
         if (!var15.segments.isEmpty()) {
            if (!var15.hasIndependentSegments) {
               var5 = var1;
            } else {
               long var7 = var15.startTimeUs - this.playlistTracker.getInitialStartTimeUs();
               long var9 = var1 - var7;
               var4 = Util.binarySearchFloor(var15.segments, var9, true, true);
               var5 = var15.segments.get(var4).relativeStartTimeUs;
               if (var4 != var15.segments.size() - 1) {
                  var1 = var15.segments.get(var4 + 1).relativeStartTimeUs;
               } else {
                  var1 = var5;
               }

               var5 = var3.resolveSeekPositionUs(var9, var5, var1) + var7;
            }
         }
      }

      return var5;
   }

   public int getChunkPublicationState(HlsMediaChunk var1) {
      int var3 = var1.partIndex;
      byte var2 = 1;
      if (var3 == -1) {
         return 1;
      } else {
         Uri var4 = this.playlistUrls[this.trackGroup.indexOf(var1.trackFormat)];
         HlsMediaPlaylist var5 = (HlsMediaPlaylist)Assertions.checkNotNull(this.playlistTracker.getPlaylistSnapshot(var4, false));
         var3 = (int)(var1.chunkIndex - var5.mediaSequence);
         if (var3 < 0) {
            return 1;
         } else {
            List var7;
            if (var3 < var5.segments.size()) {
               var7 = var5.segments.get(var3).parts;
            } else {
               var7 = var5.trailingParts;
            }

            if (var1.partIndex >= var7.size()) {
               return 2;
            } else {
               HlsMediaPlaylist.Part var8 = (HlsMediaPlaylist.Part)var7.get(var1.partIndex);
               if (var8.isPreload) {
                  return 0;
               } else {
                  if (!Util.areEqual(Uri.parse(UriUtil.resolve(var5.baseUri, var8.url)), var1.dataSpec.uri)) {
                     var2 = 2;
                  }

                  return var2;
               }
            }
         }
      }
   }

   public void getNextChunk(long var1, long var3, List<HlsMediaChunk> var5, boolean var6, HlsChunkSource.HlsChunkHolder var7) {
      HlsMediaChunk var22;
      if (var5.isEmpty()) {
         var22 = null;
      } else {
         var22 = (HlsMediaChunk)Iterables.getLast(var5);
      }

      int var8;
      if (var22 == null) {
         var8 = -1;
      } else {
         var8 = this.trackGroup.indexOf(var22.trackFormat);
      }

      long var18 = var3 - var1;
      long var16 = this.resolveTimeToLiveEdgeUs(var1);
      long var12 = var18;
      long var14 = var16;
      if (var22 != null) {
         var12 = var18;
         var14 = var16;
         if (!this.independentSegments) {
            long var20 = var22.getDurationUs();
            var18 = Math.max(0L, var18 - var20);
            var12 = var18;
            var14 = var16;
            if (var16 != -9223372036854775807L) {
               var14 = Math.max(0L, var16 - var20);
               var12 = var18;
            }
         }
      }

      MediaChunkIterator[] var23 = this.createMediaChunkIterators(var22, var3);
      this.trackSelection.updateSelectedTrack(var1, var12, var14, var5, var23);
      int var10 = this.trackSelection.getSelectedIndexInTrackGroup();
      boolean var11;
      if (var8 != var10) {
         var11 = true;
      } else {
         var11 = false;
      }

      Uri var29 = this.playlistUrls[var10];
      if (!this.playlistTracker.isSnapshotValid(var29)) {
         var7.playlistUrl = var29;
         this.seenExpectedPlaylistError = this.seenExpectedPlaylistError & var29.equals(this.expectedPlaylistUrl);
         this.expectedPlaylistUrl = var29;
      } else {
         HlsMediaPlaylist var34 = this.playlistTracker.getPlaylistSnapshot(var29, true);
         Assertions.checkNotNull(var34);
         this.independentSegments = var34.hasIndependentSegments;
         this.updateLiveEdgeTimeUs(var34);
         var12 = var34.startTimeUs - this.playlistTracker.getInitialStartTimeUs();
         Pair var24 = this.getNextMediaSequenceAndPartIndex(var22, var11, var34, var12, var3);
         var1 = (Long)var24.first;
         int var9 = (Integer)var24.second;
         if (var1 < var34.mediaSequence && var22 != null && var11) {
            var29 = this.playlistUrls[var8];
            var34 = this.playlistTracker.getPlaylistSnapshot(var29, true);
            Assertions.checkNotNull(var34);
            var12 = var34.startTimeUs - this.playlistTracker.getInitialStartTimeUs();
            var24 = this.getNextMediaSequenceAndPartIndex(var22, false, var34, var12, var3);
            var1 = (Long)var24.first;
            var9 = (Integer)var24.second;
            var3 = var12;
         } else {
            var3 = var12;
            var8 = var10;
         }

         if (var1 < var34.mediaSequence) {
            this.fatalError = new BehindLiveWindowException();
         } else {
            HlsChunkSource.SegmentBaseHolder var25 = getNextSegmentHolder(var34, var1, var9);
            HlsChunkSource.SegmentBaseHolder var36 = var25;
            if (var25 == null) {
               if (!var34.hasEndTag) {
                  var7.playlistUrl = var29;
                  this.seenExpectedPlaylistError = this.seenExpectedPlaylistError & var29.equals(this.expectedPlaylistUrl);
                  this.expectedPlaylistUrl = var29;
                  return;
               }

               if (var6 || var34.segments.isEmpty()) {
                  var7.endOfStream = true;
                  return;
               }

               var36 = new HlsChunkSource.SegmentBaseHolder(
                  (HlsMediaPlaylist.SegmentBase)Iterables.getLast(var34.segments), var34.mediaSequence + (long)var34.segments.size() - 1L, -1
               );
            }

            this.seenExpectedPlaylistError = false;
            this.expectedPlaylistUrl = null;
            Uri var37 = getFullEncryptionKeyUri(var34, var36.segmentBase.initializationSegment);
            var7.chunk = this.maybeCreateEncryptionChunkFor(var37, var8);
            if (var7.chunk == null) {
               Uri var26 = getFullEncryptionKeyUri(var34, var36.segmentBase);
               var7.chunk = this.maybeCreateEncryptionChunkFor(var26, var8);
               if (var7.chunk == null) {
                  var6 = HlsMediaChunk.shouldSpliceIn(var22, var29, var34, var36, var3);
                  if (!var6 || !var36.isPreload) {
                     var7.chunk = HlsMediaChunk.createInstance(
                        this.extractorFactory,
                        this.mediaDataSource,
                        this.playlistFormats[var8],
                        var3,
                        var34,
                        var36,
                        var29,
                        this.muxedCaptionFormats,
                        this.trackSelection.getSelectionReason(),
                        this.trackSelection.getSelectionData(),
                        this.isTimestampMaster,
                        this.timestampAdjusterProvider,
                        var22,
                        this.keyCache.get(var26),
                        this.keyCache.get(var37),
                        var6,
                        this.playerId
                     );
                  }
               }
            }
         }
      }
   }

   public int getPreferredQueueSize(long var1, List<? extends MediaChunk> var3) {
      return this.fatalError == null && this.trackSelection.length() >= 2 ? this.trackSelection.evaluateQueueSize(var1, var3) : var3.size();
   }

   public TrackGroup getTrackGroup() {
      return this.trackGroup;
   }

   public ExoTrackSelection getTrackSelection() {
      return this.trackSelection;
   }

   public boolean maybeExcludeTrack(Chunk var1, long var2) {
      ExoTrackSelection var4 = this.trackSelection;
      return var4.blacklist(var4.indexOf(this.trackGroup.indexOf(var1.trackFormat)), var2);
   }

   public void maybeThrowError() throws IOException {
      IOException var1 = this.fatalError;
      if (var1 == null) {
         Uri var2 = this.expectedPlaylistUrl;
         if (var2 != null && this.seenExpectedPlaylistError) {
            this.playlistTracker.maybeThrowPlaylistRefreshError(var2);
         }
      } else {
         throw var1;
      }
   }

   public boolean obtainsChunksForPlaylist(Uri var1) {
      return Util.contains(this.playlistUrls, var1);
   }

   public void onChunkLoadCompleted(Chunk var1) {
      if (var1 instanceof HlsChunkSource.EncryptionKeyChunk) {
         HlsChunkSource.EncryptionKeyChunk var2 = (HlsChunkSource.EncryptionKeyChunk)var1;
         this.scratchSpace = var2.getDataHolder();
         this.keyCache.put(var2.dataSpec.uri, (byte[])Assertions.checkNotNull(var2.getResult()));
      }
   }

   public boolean onPlaylistError(Uri var1, long var2) {
      boolean var6 = false;
      int var4 = 0;

      while (true) {
         Uri[] var7 = this.playlistUrls;
         if (var4 >= var7.length) {
            var4 = -1;
            break;
         }

         if (var7[var4].equals(var1)) {
            break;
         }

         var4++;
      }

      if (var4 == -1) {
         return true;
      } else {
         var4 = this.trackSelection.indexOf(var4);
         if (var4 == -1) {
            return true;
         } else {
            this.seenExpectedPlaylistError = this.seenExpectedPlaylistError | var1.equals(this.expectedPlaylistUrl);
            if (var2 != -9223372036854775807L) {
               if (!this.trackSelection.blacklist(var4, var2)) {
                  return var6;
               }

               if (!this.playlistTracker.excludeMediaPlaylist(var1, var2)) {
                  return var6;
               }
            }

            return true;
         }
      }
   }

   public void reset() {
      this.fatalError = null;
   }

   public void setIsTimestampMaster(boolean var1) {
      this.isTimestampMaster = var1;
   }

   public void setTrackSelection(ExoTrackSelection var1) {
      this.trackSelection = var1;
   }

   public boolean shouldCancelLoad(long var1, Chunk var3, List<? extends MediaChunk> var4) {
      return this.fatalError != null ? false : this.trackSelection.shouldCancelChunkLoad(var1, var3, var4);
   }

   private static final class EncryptionKeyChunk extends DataChunk {
      private byte[] result;

      public EncryptionKeyChunk(DataSource var1, DataSpec var2, Format var3, int var4, Object var5, byte[] var6) {
         super(var1, var2, 3, var3, var4, var5, var6);
      }

      @Override
      protected void consume(byte[] var1, int var2) {
         this.result = Arrays.copyOf(var1, var2);
      }

      public byte[] getResult() {
         return this.result;
      }
   }

   public static final class HlsChunkHolder {
      public Chunk chunk;
      public boolean endOfStream;
      public Uri playlistUrl;

      public HlsChunkHolder() {
         this.clear();
      }

      public void clear() {
         this.chunk = null;
         this.endOfStream = false;
         this.playlistUrl = null;
      }
   }

   static final class HlsMediaPlaylistSegmentIterator extends BaseMediaChunkIterator {
      private final String playlistBaseUri;
      private final List<HlsMediaPlaylist.SegmentBase> segmentBases;
      private final long startOfPlaylistInPeriodUs;

      public HlsMediaPlaylistSegmentIterator(String var1, long var2, List<HlsMediaPlaylist.SegmentBase> var4) {
         super(0L, (long)(var4.size() - 1));
         this.playlistBaseUri = var1;
         this.startOfPlaylistInPeriodUs = var2;
         this.segmentBases = var4;
      }

      @Override
      public long getChunkEndTimeUs() {
         this.checkInBounds();
         HlsMediaPlaylist.SegmentBase var1 = this.segmentBases.get((int)this.getCurrentIndex());
         return this.startOfPlaylistInPeriodUs + var1.relativeStartTimeUs + var1.durationUs;
      }

      @Override
      public long getChunkStartTimeUs() {
         this.checkInBounds();
         return this.startOfPlaylistInPeriodUs + this.segmentBases.get((int)this.getCurrentIndex()).relativeStartTimeUs;
      }

      @Override
      public DataSpec getDataSpec() {
         this.checkInBounds();
         HlsMediaPlaylist.SegmentBase var1 = this.segmentBases.get((int)this.getCurrentIndex());
         return new DataSpec(UriUtil.resolveToUri(this.playlistBaseUri, var1.url), var1.byteRangeOffset, var1.byteRangeLength);
      }
   }

   private static final class InitializationTrackSelection extends BaseTrackSelection {
      private int selectedIndex;

      public InitializationTrackSelection(TrackGroup var1, int[] var2) {
         super(var1, var2);
         this.selectedIndex = this.indexOf(var1.getFormat(var2[0]));
      }

      @Override
      public int getSelectedIndex() {
         return this.selectedIndex;
      }

      @Override
      public Object getSelectionData() {
         return null;
      }

      @Override
      public int getSelectionReason() {
         return 0;
      }

      @Override
      public void updateSelectedTrack(long var1, long var3, long var5, List<? extends MediaChunk> var7, MediaChunkIterator[] var8) {
         var1 = SystemClock.elapsedRealtime();
         if (this.isBlacklisted(this.selectedIndex, var1)) {
            for (int var9 = this.length - 1; var9 >= 0; var9--) {
               if (!this.isBlacklisted(var9, var1)) {
                  this.selectedIndex = var9;
                  return;
               }
            }

            throw new IllegalStateException();
         }
      }
   }

   static final class SegmentBaseHolder {
      public final boolean isPreload;
      public final long mediaSequence;
      public final int partIndex;
      public final HlsMediaPlaylist.SegmentBase segmentBase;

      public SegmentBaseHolder(HlsMediaPlaylist.SegmentBase var1, long var2, int var4) {
         this.segmentBase = var1;
         this.mediaSequence = var2;
         this.partIndex = var4;
         boolean var5;
         if (var1 instanceof HlsMediaPlaylist.Part && ((HlsMediaPlaylist.Part)var1).isPreload) {
            var5 = true;
         } else {
            var5 = false;
         }

         this.isPreload = var5;
      }
   }
}
