package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.FormatHolder;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.decoder.DecoderInputBuffer;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.chunk.Chunk;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.util.Assertions;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.IdentityHashMap;
import java.util.List;

final class MergingMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
   private MediaPeriod.Callback callback;
   private final HashMap<TrackGroup, TrackGroup> childTrackGroupByMergedTrackGroup;
   private final ArrayList<MediaPeriod> childrenPendingPreparation;
   private SequenceableLoader compositeSequenceableLoader;
   private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
   private MediaPeriod[] enabledPeriods;
   private final MediaPeriod[] periods;
   private final IdentityHashMap<SampleStream, Integer> streamPeriodIndices;
   private TrackGroupArray trackGroups;

   public MergingMediaPeriod(CompositeSequenceableLoaderFactory var1, long[] var2, MediaPeriod... var3) {
      this.compositeSequenceableLoaderFactory = var1;
      this.periods = var3;
      this.childrenPendingPreparation = new ArrayList<>();
      this.childTrackGroupByMergedTrackGroup = new HashMap<>();
      int var4 = 0;
      this.compositeSequenceableLoader = var1.createCompositeSequenceableLoader();
      this.streamPeriodIndices = new IdentityHashMap<>();

      for (this.enabledPeriods = new MediaPeriod[0]; var4 < var3.length; var4++) {
         if (var2[var4] != 0L) {
            this.periods[var4] = new MergingMediaPeriod.TimeOffsetMediaPeriod(var3[var4], var2[var4]);
         }
      }
   }

   @Override
   public boolean continueLoading(long var1) {
      if (this.childrenPendingPreparation.isEmpty()) {
         return this.compositeSequenceableLoader.continueLoading(var1);
      } else {
         int var4 = this.childrenPendingPreparation.size();

         for (int var3 = 0; var3 < var4; var3++) {
            this.childrenPendingPreparation.get(var3).continueLoading(var1);
         }

         return false;
      }
   }

   @Override
   public void discardBuffer(long var1, boolean var3) {
      MediaPeriod[] var6 = this.enabledPeriods;
      int var5 = var6.length;

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4].discardBuffer(var1, var3);
      }
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      MediaPeriod[] var4 = this.enabledPeriods;
      MediaPeriod var5;
      if (var4.length > 0) {
         var5 = var4[0];
      } else {
         var5 = this.periods[0];
      }

      return var5.getAdjustedSeekPositionUs(var1, var3);
   }

   @Override
   public long getBufferedPositionUs() {
      return this.compositeSequenceableLoader.getBufferedPositionUs();
   }

   public MediaPeriod getChildPeriod(int var1) {
      MediaPeriod[] var2 = this.periods;
      MediaPeriod var3;
      if (var2[var1] instanceof MergingMediaPeriod.TimeOffsetMediaPeriod) {
         var3 = ((MergingMediaPeriod.TimeOffsetMediaPeriod)var2[var1]).mediaPeriod;
      } else {
         var3 = var2[var1];
      }

      return var3;
   }

   @Override
   public long getNextLoadPositionUs() {
      return this.compositeSequenceableLoader.getNextLoadPositionUs();
   }

   @Override
   public TrackGroupArray getTrackGroups() {
      return (TrackGroupArray)Assertions.checkNotNull(this.trackGroups);
   }

   @Override
   public boolean isLoading() {
      return this.compositeSequenceableLoader.isLoading();
   }

   @Override
   public void maybeThrowPrepareError() throws IOException {
      MediaPeriod[] var3 = this.periods;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].maybeThrowPrepareError();
      }
   }

   public void onContinueLoadingRequested(MediaPeriod var1) {
      ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onContinueLoadingRequested(this);
   }

   @Override
   public void onPrepared(MediaPeriod var1) {
      this.childrenPendingPreparation.remove(var1);
      if (this.childrenPendingPreparation.isEmpty()) {
         MediaPeriod[] var10 = this.periods;
         int var4 = var10.length;
         int var2 = 0;

         int var3;
         for (var3 = 0; var2 < var4; var2++) {
            var3 += var10[var2].getTrackGroups().length;
         }

         TrackGroup[] var11 = new TrackGroup[var3];
         var2 = 0;
         var3 = 0;

         while (true) {
            MediaPeriod[] var6 = this.periods;
            if (var2 >= var6.length) {
               this.trackGroups = new TrackGroupArray(var11);
               ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onPrepared(this);
               return;
            }

            TrackGroupArray var7 = var6[var2].getTrackGroups();
            int var5 = var7.length;

            for (int var14 = 0; var14 < var5; var3++) {
               TrackGroup var15 = var7.get(var14);
               String var8 = var15.id;
               StringBuilder var9 = new StringBuilder(String.valueOf(var8).length() + 12);
               var9.append(var2);
               var9.append(":");
               var9.append(var8);
               TrackGroup var16 = var15.copyWithId(var9.toString());
               this.childTrackGroupByMergedTrackGroup.put(var16, var15);
               var11[var3] = var16;
               var14++;
            }

            var2++;
         }
      }
   }

   @Override
   public void prepare(MediaPeriod.Callback var1, long var2) {
      this.callback = var1;
      Collections.addAll(this.childrenPendingPreparation, this.periods);
      MediaPeriod[] var6 = this.periods;
      int var5 = var6.length;

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4].prepare(this, var2);
      }
   }

   @Override
   public long readDiscontinuity() {
      MediaPeriod[] var10 = this.enabledPeriods;
      int var3 = var10.length;
      long var5 = -9223372036854775807L;
      int var1 = 0;

      while (var1 < var3) {
         MediaPeriod var12 = var10[var1];
         long var7 = var12.readDiscontinuity();
         if (var7 != -9223372036854775807L) {
            if (var5 == -9223372036854775807L) {
               for (MediaPeriod var11 : this.enabledPeriods) {
                  if (var11 == var12) {
                     break;
                  }

                  if (var11.seekToUs(var7) != var7) {
                     throw new IllegalStateException("Unexpected child seekToUs result.");
                  }
               }
            } else {
               if (var7 != var5) {
                  throw new IllegalStateException("Conflicting discontinuities.");
               }

               var7 = var5;
            }
         } else {
            var7 = var5;
            if (var5 != -9223372036854775807L) {
               if (var12.seekToUs(var5) != var5) {
                  throw new IllegalStateException("Unexpected child seekToUs result.");
               }

               var7 = var5;
            }
         }

         var1++;
         var5 = var7;
      }

      return var5;
   }

   @Override
   public void reevaluateBuffer(long var1) {
      this.compositeSequenceableLoader.reevaluateBuffer(var1);
   }

   @Override
   public long seekToUs(long var1) {
      var1 = this.enabledPeriods[0].seekToUs(var1);
      int var3 = 1;

      while (true) {
         MediaPeriod[] var4 = this.enabledPeriods;
         if (var3 >= var4.length) {
            return var1;
         }

         if (var4[var3].seekToUs(var1) != var1) {
            throw new IllegalStateException("Unexpected child seekToUs result.");
         }

         var3++;
      }
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      int[] var18 = new int[var1.length];
      int[] var19 = new int[var1.length];
      int var7 = 0;

      while (true) {
         int var8 = var1.length;
         Integer var15 = null;
         if (var7 >= var8) {
            this.streamPeriodIndices.clear();
            int var11 = var1.length;
            SampleStream[] var20 = new SampleStream[var11];
            SampleStream[] var21 = new SampleStream[var1.length];
            ExoTrackSelection[] var32 = new ExoTrackSelection[var1.length];
            ArrayList var33 = new ArrayList(this.periods.length);

            for (int var24 = 0; var24 < this.periods.length; var24++) {
               for (int var27 = 0; var27 < var1.length; var27++) {
                  SampleStream var17;
                  if (var18[var27] == var24) {
                     var17 = var3[var27];
                  } else {
                     var17 = null;
                  }

                  var21[var27] = var17;
                  if (var19[var27] == var24) {
                     ExoTrackSelection var22 = (ExoTrackSelection)Assertions.checkNotNull(var1[var27]);
                     TrackGroup var34 = var22.getTrackGroup();
                     var32[var27] = new MergingMediaPeriod.ForwardingTrackSelection(
                        var22, (TrackGroup)Assertions.checkNotNull(this.childTrackGroupByMergedTrackGroup.get(var34))
                     );
                  } else {
                     var32[var27] = null;
                  }
               }

               long var12 = this.periods[var24].selectTracks(var32, var2, var21, var4, var5);
               if (var24 == 0) {
                  var5 = var12;
               } else if (var12 != var5) {
                  throw new IllegalStateException("Children enabled at different positions.");
               }

               int var9 = 0;
               boolean var28 = false;

               while (var9 < var1.length) {
                  int var10 = var19[var9];
                  boolean var14 = true;
                  boolean var29;
                  if (var10 == var24) {
                     SampleStream var35 = (SampleStream)Assertions.checkNotNull(var21[var9]);
                     var20[var9] = var21[var9];
                     this.streamPeriodIndices.put(var35, var24);
                     var29 = true;
                  } else {
                     var29 = var28;
                     if (var18[var9] == var24) {
                        if (var21[var9] != null) {
                           var14 = false;
                        }

                        Assertions.checkState(var14);
                        var29 = var28;
                     }
                  }

                  var9++;
                  var28 = var29;
               }

               if (var28) {
                  var33.add(this.periods[var24]);
               }
            }

            System.arraycopy(var20, 0, var3, 0, var11);
            MediaPeriod[] var23 = var33.toArray(new MediaPeriod[0]);
            this.enabledPeriods = var23;
            this.compositeSequenceableLoader = this.compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(var23);
            return var5;
         }

         if (var3[var7] != null) {
            var15 = this.streamPeriodIndices.get(var3[var7]);
         }

         if (var15 == null) {
            var8 = -1;
         } else {
            var8 = var15;
         }

         var18[var7] = var8;
         var19[var7] = -1;
         if (var1[var7] != null) {
            TrackGroup var30 = var1[var7].getTrackGroup();
            TrackGroup var16 = (TrackGroup)Assertions.checkNotNull(this.childTrackGroupByMergedTrackGroup.get(var30));
            var8 = 0;

            while (true) {
               MediaPeriod[] var31 = this.periods;
               if (var8 >= var31.length) {
                  break;
               }

               if (var31[var8].getTrackGroups().indexOf(var16) != -1) {
                  var19[var7] = var8;
                  break;
               }

               var8++;
            }
         }

         var7++;
      }
   }

   private static final class ForwardingTrackSelection implements ExoTrackSelection {
      private final TrackGroup trackGroup;
      private final ExoTrackSelection trackSelection;

      public ForwardingTrackSelection(ExoTrackSelection var1, TrackGroup var2) {
         this.trackSelection = var1;
         this.trackGroup = var2;
      }

      @Override
      public boolean blacklist(int var1, long var2) {
         return this.trackSelection.blacklist(var1, var2);
      }

      @Override
      public void disable() {
         this.trackSelection.disable();
      }

      @Override
      public void enable() {
         this.trackSelection.enable();
      }

      @Override
      public int evaluateQueueSize(long var1, List<? extends MediaChunk> var3) {
         return this.trackSelection.evaluateQueueSize(var1, var3);
      }

      @Override
      public Format getFormat(int var1) {
         return this.trackSelection.getFormat(var1);
      }

      @Override
      public int getIndexInTrackGroup(int var1) {
         return this.trackSelection.getIndexInTrackGroup(var1);
      }

      @Override
      public Format getSelectedFormat() {
         return this.trackSelection.getSelectedFormat();
      }

      @Override
      public int getSelectedIndex() {
         return this.trackSelection.getSelectedIndex();
      }

      @Override
      public int getSelectedIndexInTrackGroup() {
         return this.trackSelection.getSelectedIndexInTrackGroup();
      }

      @Override
      public Object getSelectionData() {
         return this.trackSelection.getSelectionData();
      }

      @Override
      public int getSelectionReason() {
         return this.trackSelection.getSelectionReason();
      }

      @Override
      public TrackGroup getTrackGroup() {
         return this.trackGroup;
      }

      @Override
      public int getType() {
         return this.trackSelection.getType();
      }

      @Override
      public int indexOf(int var1) {
         return this.trackSelection.indexOf(var1);
      }

      @Override
      public int indexOf(Format var1) {
         return this.trackSelection.indexOf(var1);
      }

      @Override
      public boolean isBlacklisted(int var1, long var2) {
         return this.trackSelection.isBlacklisted(var1, var2);
      }

      @Override
      public int length() {
         return this.trackSelection.length();
      }

      @Override
      public void onDiscontinuity() {
         this.trackSelection.onDiscontinuity();
      }

      @Override
      public void onPlayWhenReadyChanged(boolean var1) {
         this.trackSelection.onPlayWhenReadyChanged(var1);
      }

      @Override
      public void onPlaybackSpeed(float var1) {
         this.trackSelection.onPlaybackSpeed(var1);
      }

      @Override
      public void onRebuffer() {
         this.trackSelection.onRebuffer();
      }

      @Override
      public boolean shouldCancelChunkLoad(long var1, Chunk var3, List<? extends MediaChunk> var4) {
         return this.trackSelection.shouldCancelChunkLoad(var1, var3, var4);
      }

      @Override
      public void updateSelectedTrack(long var1, long var3, long var5, List<? extends MediaChunk> var7, MediaChunkIterator[] var8) {
         this.trackSelection.updateSelectedTrack(var1, var3, var5, var7, var8);
      }
   }

   private static final class TimeOffsetMediaPeriod implements MediaPeriod, MediaPeriod.Callback {
      private MediaPeriod.Callback callback;
      private final MediaPeriod mediaPeriod;
      private final long timeOffsetUs;

      public TimeOffsetMediaPeriod(MediaPeriod var1, long var2) {
         this.mediaPeriod = var1;
         this.timeOffsetUs = var2;
      }

      @Override
      public boolean continueLoading(long var1) {
         return this.mediaPeriod.continueLoading(var1 - this.timeOffsetUs);
      }

      @Override
      public void discardBuffer(long var1, boolean var3) {
         this.mediaPeriod.discardBuffer(var1 - this.timeOffsetUs, var3);
      }

      @Override
      public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
         return this.mediaPeriod.getAdjustedSeekPositionUs(var1 - this.timeOffsetUs, var3) + this.timeOffsetUs;
      }

      @Override
      public long getBufferedPositionUs() {
         long var3 = this.mediaPeriod.getBufferedPositionUs();
         long var1 = Long.MIN_VALUE;
         if (var3 != Long.MIN_VALUE) {
            var1 = this.timeOffsetUs + var3;
         }

         return var1;
      }

      @Override
      public long getNextLoadPositionUs() {
         long var3 = this.mediaPeriod.getNextLoadPositionUs();
         long var1 = Long.MIN_VALUE;
         if (var3 != Long.MIN_VALUE) {
            var1 = this.timeOffsetUs + var3;
         }

         return var1;
      }

      @Override
      public List<StreamKey> getStreamKeys(List<ExoTrackSelection> var1) {
         return this.mediaPeriod.getStreamKeys(var1);
      }

      @Override
      public TrackGroupArray getTrackGroups() {
         return this.mediaPeriod.getTrackGroups();
      }

      @Override
      public boolean isLoading() {
         return this.mediaPeriod.isLoading();
      }

      @Override
      public void maybeThrowPrepareError() throws IOException {
         this.mediaPeriod.maybeThrowPrepareError();
      }

      public void onContinueLoadingRequested(MediaPeriod var1) {
         ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onContinueLoadingRequested(this);
      }

      @Override
      public void onPrepared(MediaPeriod var1) {
         ((MediaPeriod.Callback)Assertions.checkNotNull(this.callback)).onPrepared(this);
      }

      @Override
      public void prepare(MediaPeriod.Callback var1, long var2) {
         this.callback = var1;
         this.mediaPeriod.prepare(this, var2 - this.timeOffsetUs);
      }

      @Override
      public long readDiscontinuity() {
         long var3 = this.mediaPeriod.readDiscontinuity();
         long var1 = -9223372036854775807L;
         if (var3 != -9223372036854775807L) {
            var1 = this.timeOffsetUs + var3;
         }

         return var1;
      }

      @Override
      public void reevaluateBuffer(long var1) {
         this.mediaPeriod.reevaluateBuffer(var1 - this.timeOffsetUs);
      }

      @Override
      public long seekToUs(long var1) {
         return this.mediaPeriod.seekToUs(var1 - this.timeOffsetUs) + this.timeOffsetUs;
      }

      @Override
      public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
         SampleStream[] var11 = new SampleStream[var3.length];
         byte var8 = 0;
         int var7 = 0;

         while (true) {
            int var9 = var3.length;
            SampleStream var10 = null;
            if (var7 >= var9) {
               var5 = this.mediaPeriod.selectTracks(var1, var2, var11, var4, var5 - this.timeOffsetUs);

               for (int var15 = var8; var15 < var3.length; var15++) {
                  SampleStream var13 = var11[var15];
                  if (var13 == null) {
                     var3[var15] = null;
                  } else if (var3[var15] == null || ((MergingMediaPeriod.TimeOffsetSampleStream)var3[var15]).getChildStream() != var13) {
                     var3[var15] = new MergingMediaPeriod.TimeOffsetSampleStream(var13, this.timeOffsetUs);
                  }
               }

               return var5 + this.timeOffsetUs;
            }

            MergingMediaPeriod.TimeOffsetSampleStream var12 = (MergingMediaPeriod.TimeOffsetSampleStream)var3[var7];
            if (var12 != null) {
               var10 = var12.getChildStream();
            }

            var11[var7] = var10;
            var7++;
         }
      }
   }

   private static final class TimeOffsetSampleStream implements SampleStream {
      private final SampleStream sampleStream;
      private final long timeOffsetUs;

      public TimeOffsetSampleStream(SampleStream var1, long var2) {
         this.sampleStream = var1;
         this.timeOffsetUs = var2;
      }

      public SampleStream getChildStream() {
         return this.sampleStream;
      }

      @Override
      public boolean isReady() {
         return this.sampleStream.isReady();
      }

      @Override
      public void maybeThrowError() throws IOException {
         this.sampleStream.maybeThrowError();
      }

      @Override
      public int readData(FormatHolder var1, DecoderInputBuffer var2, int var3) {
         var3 = this.sampleStream.readData(var1, var2, var3);
         if (var3 == -4) {
            var2.timeUs = Math.max(0L, var2.timeUs + this.timeOffsetUs);
         }

         return var3;
      }

      @Override
      public int skipData(long var1) {
         return this.sampleStream.skipData(var1 - this.timeOffsetUs);
      }
   }
}
