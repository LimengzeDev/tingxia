package com.google.android.exoplayer2.source.dash;

import android.os.SystemClock;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.extractor.ChunkIndex;
import com.google.android.exoplayer2.source.BehindLiveWindowException;
import com.google.android.exoplayer2.source.chunk.BaseMediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.BundledChunkExtractor;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.ChunkExtractor;
import com.google.android.exoplayer2.source.chunk.ChunkHolder;
import com.google.android.exoplayer2.source.chunk.ContainerMediaChunk;
import com.google.android.exoplayer2.source.chunk.InitializationChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.source.chunk.SingleSampleMediaChunk;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.BaseUrl;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.RangedUri;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.DataSource;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.HttpDataSource.InvalidResponseCodeException;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.FallbackOptions;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.FallbackSelection;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class DefaultDashChunkSource implements DashChunkSource {
   private final int[] adaptationSetIndices;
   private final BaseUrlExclusionList baseUrlExclusionList;
   private final DataSource dataSource;
   private final long elapsedRealtimeOffsetMs;
   private IOException fatalError;
   private DashManifest manifest;
   private final LoaderErrorThrower manifestLoaderErrorThrower;
   private final int maxSegmentsPerLoad;
   private boolean missingLastSegment;
   private int periodIndex;
   private final PlayerEmsgHandler.PlayerTrackEmsgHandler playerTrackEmsgHandler;
   protected final DefaultDashChunkSource.RepresentationHolder[] representationHolders;
   private ExoTrackSelection trackSelection;
   private final int trackType;

   public DefaultDashChunkSource(
      ChunkExtractor.Factory var1,
      LoaderErrorThrower var2,
      DashManifest var3,
      BaseUrlExclusionList var4,
      int var5,
      int[] var6,
      ExoTrackSelection var7,
      int var8,
      DataSource var9,
      long var10,
      int var12,
      boolean var13,
      List<Format> var14,
      PlayerEmsgHandler.PlayerTrackEmsgHandler var15,
      PlayerId var16
   ) {
      this.manifestLoaderErrorThrower = var2;
      this.manifest = var3;
      this.baseUrlExclusionList = var4;
      this.adaptationSetIndices = var6;
      this.trackSelection = var7;
      this.trackType = var8;
      this.dataSource = var9;
      this.periodIndex = var5;
      this.elapsedRealtimeOffsetMs = var10;
      this.maxSegmentsPerLoad = var12;
      this.playerTrackEmsgHandler = var15;
      var10 = var3.getPeriodDurationUs(var5);
      ArrayList var20 = this.getRepresentations();
      this.representationHolders = new DefaultDashChunkSource.RepresentationHolder[var7.length()];

      for (int var19 = 0; var19 < this.representationHolders.length; var19++) {
         Representation var18 = (Representation)var20.get(var7.getIndexInTrackGroup(var19));
         BaseUrl var17 = var4.selectBaseUrl(var18.baseUrls);
         DefaultDashChunkSource.RepresentationHolder[] var21 = this.representationHolders;
         if (var17 == null) {
            var17 = (BaseUrl)var18.baseUrls.get(0);
         }

         var21[var19] = new DefaultDashChunkSource.RepresentationHolder(
            var10, var18, var17, var1.createProgressiveMediaExtractor(var8, var18.format, var13, var14, var15, var16), 0L, var18.getIndex()
         );
      }
   }

   private FallbackOptions createFallbackOptions(ExoTrackSelection var1, List<BaseUrl> var2) {
      long var7 = SystemClock.elapsedRealtime();
      int var6 = var1.length();
      int var5 = 0;
      int var3 = 0;

      while (var5 < var6) {
         int var4 = var3;
         if (var1.isBlacklisted(var5, var7)) {
            var4 = var3 + 1;
         }

         var5++;
         var3 = var4;
      }

      int var9 = BaseUrlExclusionList.getPriorityCount(var2);
      return new FallbackOptions(var9, var9 - this.baseUrlExclusionList.getPriorityCountAfterExclusion(var2), var6, var3);
   }

   private long getAvailableLiveDurationUs(long var1, long var3) {
      if (!this.manifest.dynamic) {
         return -9223372036854775807L;
      } else {
         long var5 = this.representationHolders[0].getLastAvailableSegmentNum(var1);
         var5 = this.representationHolders[0].getSegmentEndTimeUs(var5);
         return Math.max(0L, Math.min(this.getNowPeriodTimeUs(var1), var5) - var3);
      }
   }

   private long getNowPeriodTimeUs(long var1) {
      long var5 = this.manifest.availabilityStartTimeMs;
      long var3 = -9223372036854775807L;
      if (var5 == -9223372036854775807L) {
         var1 = var3;
      } else {
         var1 -= Util.msToUs(this.manifest.availabilityStartTimeMs + this.manifest.getPeriod(this.periodIndex).startMs);
      }

      return var1;
   }

   private ArrayList<Representation> getRepresentations() {
      List var4 = this.manifest.getPeriod(this.periodIndex).adaptationSets;
      ArrayList var3 = new ArrayList();
      int[] var5 = this.adaptationSetIndices;
      int var2 = var5.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3.addAll(((AdaptationSet)var4.get(var5[var1])).representations);
      }

      return var3;
   }

   private long getSegmentNum(DefaultDashChunkSource.RepresentationHolder var1, MediaChunk var2, long var3, long var5, long var7) {
      if (var2 != null) {
         var3 = var2.getNextChunkIndex();
      } else {
         var3 = Util.constrainValue(var1.getSegmentNum(var3), var5, var7);
      }

      return var3;
   }

   private DefaultDashChunkSource.RepresentationHolder updateSelectedBaseUrl(int var1) {
      DefaultDashChunkSource.RepresentationHolder var3 = this.representationHolders[var1];
      BaseUrl var4 = this.baseUrlExclusionList.selectBaseUrl(var3.representation.baseUrls);
      DefaultDashChunkSource.RepresentationHolder var2 = var3;
      if (var4 != null) {
         var2 = var3;
         if (!var4.equals(var3.selectedBaseUrl)) {
            var2 = var3.copyWithNewSelectedBaseUrl(var4);
            this.representationHolders[var1] = var2;
         }
      }

      return var2;
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      for (DefaultDashChunkSource.RepresentationHolder var13 : this.representationHolders) {
         if (var13.segmentIndex != null) {
            long var6 = var13.getSegmentNum(var1);
            long var8 = var13.getSegmentStartTimeUs(var6);
            long var10 = var13.getSegmentCount();
            if (var8 >= var1 || var10 != -1L && var6 >= var13.getFirstSegmentNum() + var10 - 1L) {
               var6 = var8;
            } else {
               var6 = var13.getSegmentStartTimeUs(var6 + 1L);
            }

            return var3.resolveSeekPositionUs(var1, var8, var6);
         }
      }

      return var1;
   }

   @Override
   public void getNextChunk(long var1, long var3, List<? extends MediaChunk> var5, ChunkHolder var6) {
      if (this.fatalError == null) {
         long var12 = var3 - var1;
         long var14 = Util.msToUs(this.manifest.availabilityStartTimeMs);
         long var10 = Util.msToUs(this.manifest.getPeriod(this.periodIndex).startMs);
         PlayerEmsgHandler.PlayerTrackEmsgHandler var23 = this.playerTrackEmsgHandler;
         if (var23 == null || !var23.maybeRefreshManifestBeforeLoadingNextChunk(var14 + var10 + var3)) {
            var10 = Util.msToUs(Util.getNowUnixTimeMs(this.elapsedRealtimeOffsetMs));
            var14 = this.getNowPeriodTimeUs(var10);
            MediaChunk var38;
            if (var5.isEmpty()) {
               var38 = null;
            } else {
               var38 = (MediaChunk)var5.get(var5.size() - 1);
            }

            int var7 = this.trackSelection.length();
            MediaChunkIterator[] var24 = new MediaChunkIterator[var7];

            for (int var8 = 0; var8 < var7; var8++) {
               DefaultDashChunkSource.RepresentationHolder var25 = this.representationHolders[var8];
               if (var25.segmentIndex == null) {
                  var24[var8] = MediaChunkIterator.EMPTY;
               } else {
                  long var18 = var25.getFirstAvailableSegmentNum(var10);
                  long var20 = var25.getLastAvailableSegmentNum(var10);
                  long var16 = this.getSegmentNum(var25, var38, var3, var18, var20);
                  if (var16 < var18) {
                     var24[var8] = MediaChunkIterator.EMPTY;
                  } else {
                     var24[var8] = new DefaultDashChunkSource.RepresentationSegmentIterator(this.updateSelectedBaseUrl(var8), var16, var20, var14);
                  }
               }
            }

            long var35 = this.getAvailableLiveDurationUs(var10, var1);
            this.trackSelection.updateSelectedTrack(var1, var12, var35, var5, var24);
            DefaultDashChunkSource.RepresentationHolder var26 = this.updateSelectedBaseUrl(this.trackSelection.getSelectedIndex());
            if (var26.chunkExtractor != null) {
               Representation var40 = var26.representation;
               RangedUri var39;
               if (var26.chunkExtractor.getSampleFormats() == null) {
                  var39 = var40.getInitializationUri();
               } else {
                  var39 = null;
               }

               RangedUri var41;
               if (var26.segmentIndex == null) {
                  var41 = var40.getIndexUri();
               } else {
                  var41 = null;
               }

               if (var39 != null || var41 != null) {
                  var6.chunk = this.newInitializationChunk(
                     var26,
                     this.dataSource,
                     this.trackSelection.getSelectedFormat(),
                     this.trackSelection.getSelectionReason(),
                     this.trackSelection.getSelectionData(),
                     var39,
                     var41
                  );
                  return;
               }
            }

            var12 = var26.periodDurationUs;
            var1 = -9223372036854775807L;
            long var42;
            int var9 = (var42 = var12 - -9223372036854775807L) == 0L ? 0 : (var42 < 0L ? -1 : 1);
            boolean var22;
            if (var9) {
               var22 = true;
            } else {
               var22 = false;
            }

            if (var26.getSegmentCount() == 0L) {
               var6.endOfStream = var22;
            } else {
               var35 = var26.getFirstAvailableSegmentNum(var10);
               long var37 = var26.getLastAvailableSegmentNum(var10);
               var10 = this.getSegmentNum(var26, var38, var3, var35, var37);
               if (var10 < var35) {
                  this.fatalError = new BehindLiveWindowException();
               } else {
                  long var43;
                  var7 = (var43 = var10 - var37) == 0L ? 0 : (var43 < 0L ? -1 : 1);
                  if (var7 > 0 || this.missingLastSegment && var7 >= 0) {
                     var6.endOfStream = var22;
                  } else if (var22 && var26.getSegmentStartTimeUs(var10) >= var12) {
                     var6.endOfStream = true;
                  } else {
                     var7 = (int)Math.min((long)this.maxSegmentsPerLoad, var37 - var10 + 1L);
                     int var30 = var7;
                     if (var9) {
                        while (true) {
                           var30 = var7;
                           if (var7 <= 1) {
                              break;
                           }

                           var30 = var7;
                           if (var26.getSegmentStartTimeUs((long)var7 + var10 - 1L) < var12) {
                              break;
                           }

                           var7--;
                        }
                     }

                     if (var5.isEmpty()) {
                        var1 = var3;
                     }

                     var6.chunk = this.newMediaChunk(
                        var26,
                        this.dataSource,
                        this.trackType,
                        this.trackSelection.getSelectedFormat(),
                        this.trackSelection.getSelectionReason(),
                        this.trackSelection.getSelectionData(),
                        var10,
                        var30,
                        var1,
                        var14
                     );
                  }
               }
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

   protected Chunk newInitializationChunk(
      DefaultDashChunkSource.RepresentationHolder var1, DataSource var2, Format var3, int var4, Object var5, RangedUri var6, RangedUri var7
   ) {
      Representation var8 = var1.representation;
      if (var6 != null) {
         var7 = var6.attemptMerge(var7, var1.selectedBaseUrl.url);
         if (var7 != null) {
            var6 = var7;
         }
      } else {
         var6 = var7;
      }

      return new InitializationChunk(var2, DashUtil.buildDataSpec(var8, var1.selectedBaseUrl.url, var6, 0), var3, var4, var5, var1.chunkExtractor);
   }

   protected Chunk newMediaChunk(
      DefaultDashChunkSource.RepresentationHolder var1,
      DataSource var2,
      int var3,
      Format var4,
      int var5,
      Object var6,
      long var7,
      int var9,
      long var10,
      long var12
   ) {
      Representation var26 = var1.representation;
      long var18 = var1.getSegmentStartTimeUs(var7);
      RangedUri var24 = var1.getSegmentUrl(var7);
      ChunkExtractor var25 = var1.chunkExtractor;
      byte var15 = 0;
      int var14 = 0;
      if (var25 == null) {
         var10 = var1.getSegmentEndTimeUs(var7);
         byte var29;
         if (var1.isSegmentAvailableAtFullNetworkSpeed(var7, var12)) {
            var29 = (byte)var14;
         } else {
            var29 = 8;
         }

         return new SingleSampleMediaChunk(
            var2, DashUtil.buildDataSpec(var26, var1.selectedBaseUrl.url, var24, var29), var4, var5, var6, var18, var10, var7, var3, var4
         );
      } else {
         var14 = 1;
         var3 = 1;

         while (var14 < var9) {
            RangedUri var32 = var24.attemptMerge(var1.getSegmentUrl((long)var14 + var7), var1.selectedBaseUrl.url);
            if (var32 == null) {
               break;
            }

            var3++;
            var14++;
            var24 = var32;
         }

         long var22 = (long)var3 + var7 - 1L;
         long var20 = var1.getSegmentEndTimeUs(var22);
         long var16 = var1.periodDurationUs;
         if (var16 == -9223372036854775807L || var16 > var20) {
            var16 = -9223372036854775807L;
         }

         byte var28;
         if (var1.isSegmentAvailableAtFullNetworkSpeed(var22, var12)) {
            var28 = var15;
         } else {
            var28 = 8;
         }

         return new ContainerMediaChunk(
            var2,
            DashUtil.buildDataSpec(var26, var1.selectedBaseUrl.url, var24, var28),
            var4,
            var5,
            var6,
            var18,
            var20,
            var10,
            var16,
            var7,
            var3,
            -var26.presentationTimeOffsetUs,
            var1.chunkExtractor
         );
      }
   }

   @Override
   public void onChunkLoadCompleted(Chunk var1) {
      if (var1 instanceof InitializationChunk) {
         InitializationChunk var3 = (InitializationChunk)var1;
         int var2 = this.trackSelection.indexOf(var3.trackFormat);
         DefaultDashChunkSource.RepresentationHolder var4 = this.representationHolders[var2];
         if (var4.segmentIndex == null) {
            ChunkIndex var5 = var4.chunkExtractor.getChunkIndex();
            if (var5 != null) {
               this.representationHolders[var2] = var4.copyWithNewSegmentIndex(new DashWrappingSegmentIndex(var5, var4.representation.presentationTimeOffsetUs));
            }
         }
      }

      PlayerEmsgHandler.PlayerTrackEmsgHandler var6 = this.playerTrackEmsgHandler;
      if (var6 != null) {
         var6.onChunkLoadCompleted(var1);
      }
   }

   @Override
   public boolean onChunkLoadError(Chunk var1, boolean var2, LoadErrorInfo var3, LoadErrorHandlingPolicy var4) {
      boolean var6 = false;
      if (!var2) {
         return false;
      } else {
         PlayerEmsgHandler.PlayerTrackEmsgHandler var11 = this.playerTrackEmsgHandler;
         if (var11 != null && var11.onChunkLoadError(var1)) {
            return true;
         } else {
            if (!this.manifest.dynamic
               && var1 instanceof MediaChunk
               && var3.exception instanceof InvalidResponseCodeException
               && ((InvalidResponseCodeException)var3.exception).responseCode == 404) {
               DefaultDashChunkSource.RepresentationHolder var16 = this.representationHolders[this.trackSelection.indexOf(var1.trackFormat)];
               long var7 = var16.getSegmentCount();
               if (var7 != -1L && var7 != 0L) {
                  long var9 = var16.getFirstSegmentNum();
                  if (((MediaChunk)var1).getNextChunkIndex() > var9 + var7 - 1L) {
                     this.missingLastSegment = true;
                     return true;
                  }
               }
            }

            int var5 = this.trackSelection.indexOf(var1.trackFormat);
            DefaultDashChunkSource.RepresentationHolder var17 = this.representationHolders[var5];
            BaseUrl var12 = this.baseUrlExclusionList.selectBaseUrl(var17.representation.baseUrls);
            if (var12 != null && !var17.selectedBaseUrl.equals(var12)) {
               return true;
            } else {
               FallbackOptions var18 = this.createFallbackOptions(this.trackSelection, var17.representation.baseUrls);
               if (!var18.isFallbackAvailable(2) && !var18.isFallbackAvailable(1)) {
                  return false;
               } else {
                  FallbackSelection var14 = var4.getFallbackSelectionFor(var18, var3);
                  var2 = var6;
                  if (var14 != null) {
                     if (!var18.isFallbackAvailable(var14.type)) {
                        var2 = var6;
                     } else if (var14.type == 2) {
                        ExoTrackSelection var15 = this.trackSelection;
                        var2 = var15.blacklist(var15.indexOf(var1.trackFormat), var14.exclusionDurationMs);
                     } else {
                        var2 = var6;
                        if (var14.type == 1) {
                           this.baseUrlExclusionList.exclude(var17.selectedBaseUrl, var14.exclusionDurationMs);
                           var2 = true;
                        }
                     }
                  }

                  return var2;
               }
            }
         }
      }
   }

   @Override
   public void release() {
      DefaultDashChunkSource.RepresentationHolder[] var3 = this.representationHolders;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         ChunkExtractor var4 = var3[var1].chunkExtractor;
         if (var4 != null) {
            var4.release();
         }
      }
   }

   @Override
   public boolean shouldCancelLoad(long var1, Chunk var3, List<? extends MediaChunk> var4) {
      return this.fatalError != null ? false : this.trackSelection.shouldCancelChunkLoad(var1, var3, var4);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @Override
   public void updateManifest(DashManifest var1, int var2) {
      BehindLiveWindowException var10000;
      label29: {
         long var3;
         try {
            this.manifest = var1;
            this.periodIndex = var2;
            var3 = var1.getPeriodDurationUs(var2);
            var9 = this.getRepresentations();
         } catch (BehindLiveWindowException var8) {
            var10000 = var8;
            boolean var10001 = false;
            break label29;
         }

         var2 = 0;

         while (true) {
            try {
               if (var2 >= this.representationHolders.length) {
                  return;
               }

               Representation var5 = (Representation)var9.get(this.trackSelection.getIndexInTrackGroup(var2));
               DefaultDashChunkSource.RepresentationHolder[] var6 = this.representationHolders;
               var6[var2] = var6[var2].copyWithNewRepresentation(var3, var5);
            } catch (BehindLiveWindowException var7) {
               var10000 = var7;
               boolean var12 = false;
               break;
            }

            var2++;
         }
      }

      BehindLiveWindowException var10 = var10000;
      this.fatalError = var10;
   }

   @Override
   public void updateTrackSelection(ExoTrackSelection var1) {
      this.trackSelection = var1;
   }

   public static final class Factory implements DashChunkSource.Factory {
      private final ChunkExtractor.Factory chunkExtractorFactory;
      private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
      private final int maxSegmentsPerLoad;

      public Factory(ChunkExtractor.Factory var1, com.google.android.exoplayer2.upstream.DataSource.Factory var2, int var3) {
         this.chunkExtractorFactory = var1;
         this.dataSourceFactory = var2;
         this.maxSegmentsPerLoad = var3;
      }

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1) {
         this(var1, 1);
      }

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1, int var2) {
         this(BundledChunkExtractor.FACTORY, var1, var2);
      }

      @Override
      public DashChunkSource createDashChunkSource(
         LoaderErrorThrower var1,
         DashManifest var2,
         BaseUrlExclusionList var3,
         int var4,
         int[] var5,
         ExoTrackSelection var6,
         int var7,
         long var8,
         boolean var10,
         List<Format> var11,
         PlayerEmsgHandler.PlayerTrackEmsgHandler var12,
         TransferListener var13,
         PlayerId var14
      ) {
         DataSource var15 = this.dataSourceFactory.createDataSource();
         if (var13 != null) {
            var15.addTransferListener(var13);
         }

         return new DefaultDashChunkSource(
            this.chunkExtractorFactory, var1, var2, var3, var4, var5, var6, var7, var15, var8, this.maxSegmentsPerLoad, var10, var11, var12, var14
         );
      }
   }

   protected static final class RepresentationHolder {
      final ChunkExtractor chunkExtractor;
      private final long periodDurationUs;
      public final Representation representation;
      public final DashSegmentIndex segmentIndex;
      private final long segmentNumShift;
      public final BaseUrl selectedBaseUrl;

      RepresentationHolder(long var1, Representation var3, BaseUrl var4, ChunkExtractor var5, long var6, DashSegmentIndex var8) {
         this.periodDurationUs = var1;
         this.representation = var3;
         this.selectedBaseUrl = var4;
         this.segmentNumShift = var6;
         this.chunkExtractor = var5;
         this.segmentIndex = var8;
      }

      DefaultDashChunkSource.RepresentationHolder copyWithNewRepresentation(long var1, Representation var3) throws BehindLiveWindowException {
         DashSegmentIndex var22 = this.representation.getIndex();
         DashSegmentIndex var21 = var3.getIndex();
         if (var22 == null) {
            return new DefaultDashChunkSource.RepresentationHolder(var1, var3, this.selectedBaseUrl, this.chunkExtractor, this.segmentNumShift, var22);
         } else if (!var22.isExplicit()) {
            return new DefaultDashChunkSource.RepresentationHolder(var1, var3, this.selectedBaseUrl, this.chunkExtractor, this.segmentNumShift, var21);
         } else {
            long var7 = var22.getSegmentCount(var1);
            if (var7 == 0L) {
               return new DefaultDashChunkSource.RepresentationHolder(var1, var3, this.selectedBaseUrl, this.chunkExtractor, this.segmentNumShift, var21);
            } else {
               long var11 = var22.getFirstSegmentNum();
               long var5 = var22.getTimeUs(var11);
               long var13 = var7 + var11 - 1L;
               long var19 = var22.getTimeUs(var13);
               long var15 = var22.getDurationUs(var13, var1);
               long var9 = var21.getFirstSegmentNum();
               long var17 = var21.getTimeUs(var9);
               var7 = this.segmentNumShift;
               long var26;
               int var4 = (var26 = var19 + var15 - var17) == 0L ? 0 : (var26 < 0L ? -1 : 1);
               if (var4 == 0) {
                  var5 = var13 + 1L;
               } else {
                  if (var4 < 0) {
                     throw new BehindLiveWindowException();
                  }

                  if (var17 < var5) {
                     var5 = var7 - (var21.getSegmentNum(var5, var1) - var11);
                     return new DefaultDashChunkSource.RepresentationHolder(var1, var3, this.selectedBaseUrl, this.chunkExtractor, var5, var21);
                  }

                  var5 = var22.getSegmentNum(var17, var1);
               }

               var5 = var7 + (var5 - var9);
               return new DefaultDashChunkSource.RepresentationHolder(var1, var3, this.selectedBaseUrl, this.chunkExtractor, var5, var21);
            }
         }
      }

      DefaultDashChunkSource.RepresentationHolder copyWithNewSegmentIndex(DashSegmentIndex var1) {
         return new DefaultDashChunkSource.RepresentationHolder(
            this.periodDurationUs, this.representation, this.selectedBaseUrl, this.chunkExtractor, this.segmentNumShift, var1
         );
      }

      DefaultDashChunkSource.RepresentationHolder copyWithNewSelectedBaseUrl(BaseUrl var1) {
         return new DefaultDashChunkSource.RepresentationHolder(
            this.periodDurationUs, this.representation, var1, this.chunkExtractor, this.segmentNumShift, this.segmentIndex
         );
      }

      public long getFirstAvailableSegmentNum(long var1) {
         return this.segmentIndex.getFirstAvailableSegmentNum(this.periodDurationUs, var1) + this.segmentNumShift;
      }

      public long getFirstSegmentNum() {
         return this.segmentIndex.getFirstSegmentNum() + this.segmentNumShift;
      }

      public long getLastAvailableSegmentNum(long var1) {
         return this.getFirstAvailableSegmentNum(var1) + this.segmentIndex.getAvailableSegmentCount(this.periodDurationUs, var1) - 1L;
      }

      public long getSegmentCount() {
         return this.segmentIndex.getSegmentCount(this.periodDurationUs);
      }

      public long getSegmentEndTimeUs(long var1) {
         return this.getSegmentStartTimeUs(var1) + this.segmentIndex.getDurationUs(var1 - this.segmentNumShift, this.periodDurationUs);
      }

      public long getSegmentNum(long var1) {
         return this.segmentIndex.getSegmentNum(var1, this.periodDurationUs) + this.segmentNumShift;
      }

      public long getSegmentStartTimeUs(long var1) {
         return this.segmentIndex.getTimeUs(var1 - this.segmentNumShift);
      }

      public RangedUri getSegmentUrl(long var1) {
         return this.segmentIndex.getSegmentUrl(var1 - this.segmentNumShift);
      }

      public boolean isSegmentAvailableAtFullNetworkSpeed(long var1, long var3) {
         boolean var5 = this.segmentIndex.isExplicit();
         boolean var6 = true;
         if (var5) {
            return true;
         } else {
            var5 = var6;
            if (var3 != -9223372036854775807L) {
               if (this.getSegmentEndTimeUs(var1) <= var3) {
                  var5 = var6;
               } else {
                  var5 = false;
               }
            }

            return var5;
         }
      }
   }

   protected static final class RepresentationSegmentIterator extends BaseMediaChunkIterator {
      private final long nowPeriodTimeUs;
      private final DefaultDashChunkSource.RepresentationHolder representationHolder;

      public RepresentationSegmentIterator(DefaultDashChunkSource.RepresentationHolder var1, long var2, long var4, long var6) {
         super(var2, var4);
         this.representationHolder = var1;
         this.nowPeriodTimeUs = var6;
      }

      @Override
      public long getChunkEndTimeUs() {
         this.checkInBounds();
         return this.representationHolder.getSegmentEndTimeUs(this.getCurrentIndex());
      }

      @Override
      public long getChunkStartTimeUs() {
         this.checkInBounds();
         return this.representationHolder.getSegmentStartTimeUs(this.getCurrentIndex());
      }

      @Override
      public DataSpec getDataSpec() {
         this.checkInBounds();
         long var2 = this.getCurrentIndex();
         RangedUri var4 = this.representationHolder.getSegmentUrl(var2);
         byte var1;
         if (this.representationHolder.isSegmentAvailableAtFullNetworkSpeed(var2, this.nowPeriodTimeUs)) {
            var1 = 0;
         } else {
            var1 = 8;
         }

         return DashUtil.buildDataSpec(this.representationHolder.representation, this.representationHolder.selectedBaseUrl.url, var4, var1);
      }
   }
}
