package com.google.android.exoplayer2.offline;

import android.content.Context;
import android.net.Uri;
import android.os.Handler;
import android.os.HandlerThread;
import android.os.Message;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Renderer;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.RenderersFactory;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.audio.AudioRendererEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.extractor.ExtractorsFactory;
import com.google.android.exoplayer2.source.DefaultMediaSourceFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.MediaChunk;
import com.google.android.exoplayer2.source.chunk.MediaChunkIterator;
import com.google.android.exoplayer2.trackselection.BaseTrackSelection;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.trackselection.TrackSelectorResult;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector.Parameters;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector.ParametersBuilder;
import com.google.android.exoplayer2.trackselection.DefaultTrackSelector.SelectionOverride;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection.Definition;
import com.google.android.exoplayer2.trackselection.MappingTrackSelector.MappedTrackInfo;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.BandwidthMeter;
import com.google.android.exoplayer2.upstream.DefaultAllocator;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import com.google.android.exoplayer2.video.VideoRendererEventListener;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import org.checkerframework.checker.nullness.qual.EnsuresNonNull;
import org.checkerframework.checker.nullness.qual.RequiresNonNull;

public final class DownloadHelper {
   @Deprecated
   public static final Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS;
   public static final Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT;
   @Deprecated
   public static final Parameters DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT;
   private DownloadHelper.Callback callback;
   private final Handler callbackHandler;
   private List<ExoTrackSelection>[][] immutableTrackSelectionsByPeriodAndRenderer;
   private boolean isPreparedWithMedia;
   private final MediaItem.LocalConfiguration localConfiguration;
   private MappedTrackInfo[] mappedTrackInfos;
   private DownloadHelper.MediaPreparer mediaPreparer;
   private final MediaSource mediaSource;
   private final RendererCapabilities[] rendererCapabilities;
   private final SparseIntArray scratchSet;
   private TrackGroupArray[] trackGroupArrays;
   private List<ExoTrackSelection>[][] trackSelectionsByPeriodAndRenderer;
   private final DefaultTrackSelector trackSelector;
   private final Timeline.Window window;

   static {
      Parameters var0 = Parameters.DEFAULT_WITHOUT_CONTEXT.buildUpon().setForceHighestSupportedBitrate(true).build();
      DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT = var0;
      DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_VIEWPORT = var0;
      DEFAULT_TRACK_SELECTOR_PARAMETERS = var0;
   }

   public DownloadHelper(MediaItem var1, MediaSource var2, Parameters var3, RendererCapabilities[] var4) {
      this.localConfiguration = (MediaItem.LocalConfiguration)Assertions.checkNotNull(var1.localConfiguration);
      this.mediaSource = var2;
      DefaultTrackSelector var5 = new DefaultTrackSelector(var3, new DownloadHelper.DownloadTrackSelection.Factory());
      this.trackSelector = var5;
      this.rendererCapabilities = var4;
      this.scratchSet = new SparseIntArray();
      var5.init(DownloadHelper$$ExternalSyntheticLambda3.INSTANCE, new DownloadHelper.FakeBandwidthMeter());
      this.callbackHandler = Util.createHandlerForCurrentOrMainLooper();
      this.window = new Timeline.Window();
   }

   @EnsuresNonNull({"trackGroupArrays", "mappedTrackInfos", "trackSelectionsByPeriodAndRenderer", "immutableTrackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
   private void assertPreparedWithMedia() {
      Assertions.checkState(this.isPreparedWithMedia);
   }

   public static MediaSource createMediaSource(DownloadRequest var0, com.google.android.exoplayer2.upstream.DataSource.Factory var1) {
      return createMediaSource(var0, var1, null);
   }

   public static MediaSource createMediaSource(DownloadRequest var0, com.google.android.exoplayer2.upstream.DataSource.Factory var1, DrmSessionManager var2) {
      return createMediaSourceInternal(var0.toMediaItem(), var1, var2);
   }

   private static MediaSource createMediaSourceInternal(MediaItem var0, com.google.android.exoplayer2.upstream.DataSource.Factory var1, DrmSessionManager var2) {
      DefaultMediaSourceFactory var3 = new DefaultMediaSourceFactory(var1, ExtractorsFactory.EMPTY);
      DownloadHelper$$ExternalSyntheticLambda0 var4;
      if (var2 != null) {
         var4 = new DownloadHelper$$ExternalSyntheticLambda0(var2);
      } else {
         var4 = null;
      }

      return var3.setDrmSessionManagerProvider(var4).createMediaSource(var0);
   }

   @Deprecated
   public static DownloadHelper forDash(Context var0, Uri var1, com.google.android.exoplayer2.upstream.DataSource.Factory var2, RenderersFactory var3) {
      return forDash(var1, var2, var3, null, getDefaultTrackSelectorParameters(var0));
   }

   @Deprecated
   public static DownloadHelper forDash(
      Uri var0, com.google.android.exoplayer2.upstream.DataSource.Factory var1, RenderersFactory var2, DrmSessionManager var3, Parameters var4
   ) {
      return forMediaItem(new MediaItem.Builder().setUri(var0).setMimeType("application/dash+xml").build(), var4, var2, var1, var3);
   }

   @Deprecated
   public static DownloadHelper forHls(Context var0, Uri var1, com.google.android.exoplayer2.upstream.DataSource.Factory var2, RenderersFactory var3) {
      return forHls(var1, var2, var3, null, getDefaultTrackSelectorParameters(var0));
   }

   @Deprecated
   public static DownloadHelper forHls(
      Uri var0, com.google.android.exoplayer2.upstream.DataSource.Factory var1, RenderersFactory var2, DrmSessionManager var3, Parameters var4
   ) {
      return forMediaItem(new MediaItem.Builder().setUri(var0).setMimeType("application/x-mpegURL").build(), var4, var2, var1, var3);
   }

   public static DownloadHelper forMediaItem(Context var0, MediaItem var1) {
      Assertions.checkArgument(isProgressive((MediaItem.LocalConfiguration)Assertions.checkNotNull(var1.localConfiguration)));
      return forMediaItem(var1, getDefaultTrackSelectorParameters(var0), null, null, null);
   }

   public static DownloadHelper forMediaItem(
      Context var0, MediaItem var1, RenderersFactory var2, com.google.android.exoplayer2.upstream.DataSource.Factory var3
   ) {
      return forMediaItem(var1, getDefaultTrackSelectorParameters(var0), var2, var3, null);
   }

   public static DownloadHelper forMediaItem(
      MediaItem var0, Parameters var1, RenderersFactory var2, com.google.android.exoplayer2.upstream.DataSource.Factory var3
   ) {
      return forMediaItem(var0, var1, var2, var3, null);
   }

   public static DownloadHelper forMediaItem(
      MediaItem var0, Parameters var1, RenderersFactory var2, com.google.android.exoplayer2.upstream.DataSource.Factory var3, DrmSessionManager var4
   ) {
      boolean var6 = isProgressive((MediaItem.LocalConfiguration)Assertions.checkNotNull(var0.localConfiguration));
      boolean var5;
      if (!var6 && var3 == null) {
         var5 = false;
      } else {
         var5 = true;
      }

      Assertions.checkArgument(var5);
      MediaSource var8;
      if (var6) {
         var8 = null;
      } else {
         var8 = createMediaSourceInternal(var0, (com.google.android.exoplayer2.upstream.DataSource.Factory)Util.castNonNull(var3), var4);
      }

      RendererCapabilities[] var7;
      if (var2 != null) {
         var7 = getRendererCapabilities(var2);
      } else {
         var7 = new RendererCapabilities[0];
      }

      return new DownloadHelper(var0, var8, var1, var7);
   }

   @Deprecated
   public static DownloadHelper forProgressive(Context var0, Uri var1) {
      return forMediaItem(var0, new MediaItem.Builder().setUri(var1).build());
   }

   @Deprecated
   public static DownloadHelper forProgressive(Context var0, Uri var1, String var2) {
      return forMediaItem(var0, new MediaItem.Builder().setUri(var1).setCustomCacheKey(var2).build());
   }

   @Deprecated
   public static DownloadHelper forSmoothStreaming(
      Context var0, Uri var1, com.google.android.exoplayer2.upstream.DataSource.Factory var2, RenderersFactory var3
   ) {
      return forSmoothStreaming(var1, var2, var3, null, getDefaultTrackSelectorParameters(var0));
   }

   @Deprecated
   public static DownloadHelper forSmoothStreaming(Uri var0, com.google.android.exoplayer2.upstream.DataSource.Factory var1, RenderersFactory var2) {
      return forSmoothStreaming(var0, var1, var2, null, DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT);
   }

   @Deprecated
   public static DownloadHelper forSmoothStreaming(
      Uri var0, com.google.android.exoplayer2.upstream.DataSource.Factory var1, RenderersFactory var2, DrmSessionManager var3, Parameters var4
   ) {
      return forMediaItem(new MediaItem.Builder().setUri(var0).setMimeType("application/vnd.ms-sstr+xml").build(), var4, var2, var1, var3);
   }

   public static Parameters getDefaultTrackSelectorParameters(Context var0) {
      return Parameters.getDefaults(var0).buildUpon().setForceHighestSupportedBitrate(true).build();
   }

   public static RendererCapabilities[] getRendererCapabilities(RenderersFactory var0) {
      Renderer[] var3 = var0.createRenderers(Util.createHandlerForCurrentOrMainLooper(), new VideoRendererEventListener() {
      }, new AudioRendererEventListener() {
      }, DownloadHelper$$ExternalSyntheticLambda2.INSTANCE, DownloadHelper$$ExternalSyntheticLambda1.INSTANCE);
      RendererCapabilities[] var2 = new RendererCapabilities[var3.length];

      for (int var1 = 0; var1 < var3.length; var1++) {
         var2[var1] = var3[var1].getCapabilities();
      }

      return var2;
   }

   private static boolean isProgressive(MediaItem.LocalConfiguration var0) {
      boolean var1;
      if (Util.inferContentTypeForUriAndMimeType(var0.uri, var0.mimeType) == 4) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private void onMediaPreparationFailed(IOException var1) {
      ((Handler)Assertions.checkNotNull(this.callbackHandler)).post(new DownloadHelper$$ExternalSyntheticLambda6(this, var1));
   }

   private void onMediaPrepared() {
      Assertions.checkNotNull(this.mediaPreparer);
      Assertions.checkNotNull(this.mediaPreparer.mediaPeriods);
      Assertions.checkNotNull(this.mediaPreparer.timeline);
      int var4 = this.mediaPreparer.mediaPeriods.length;
      int var5 = this.rendererCapabilities.length;
      byte var3 = 0;
      this.trackSelectionsByPeriodAndRenderer = new List[var4][var5];
      this.immutableTrackSelectionsByPeriodAndRenderer = new List[var4][var5];

      for (int var1 = 0; var1 < var4; var1++) {
         for (int var2 = 0; var2 < var5; var2++) {
            this.trackSelectionsByPeriodAndRenderer[var1][var2] = new ArrayList<>();
            this.immutableTrackSelectionsByPeriodAndRenderer[var1][var2] = Collections.unmodifiableList(this.trackSelectionsByPeriodAndRenderer[var1][var2]);
         }
      }

      this.trackGroupArrays = new TrackGroupArray[var4];
      this.mappedTrackInfos = new MappedTrackInfo[var4];

      for (int var7 = var3; var7 < var4; var7++) {
         this.trackGroupArrays[var7] = this.mediaPreparer.mediaPeriods[var7].getTrackGroups();
         TrackSelectorResult var6 = this.runTrackSelection(var7);
         this.trackSelector.onSelectionActivated(var6.info);
         this.mappedTrackInfos[var7] = (MappedTrackInfo)Assertions.checkNotNull(this.trackSelector.getCurrentMappedTrackInfo());
      }

      this.setPreparedWithMedia();
      ((Handler)Assertions.checkNotNull(this.callbackHandler)).post(new DownloadHelper$$ExternalSyntheticLambda4(this));
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   @RequiresNonNull({"trackGroupArrays", "trackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline"})
   private TrackSelectorResult runTrackSelection(int var1) {
      ExoPlaybackException var10000;
      label120: {
         TrackSelectorResult var27;
         try {
            DefaultTrackSelector var6 = this.trackSelector;
            RendererCapabilities[] var5 = this.rendererCapabilities;
            TrackGroupArray var8 = this.trackGroupArrays[var1];
            MediaSource.MediaPeriodId var7 = new MediaSource.MediaPeriodId(this.mediaPreparer.timeline.getUidOfPeriod(var1));
            var27 = var6.selectTracks(var5, var8, var7, this.mediaPreparer.timeline);
         } catch (ExoPlaybackException var20) {
            var10000 = var20;
            boolean var10001 = false;
            break label120;
         }

         int var2 = 0;

         label114:
         while (true) {
            ExoTrackSelection var10;
            try {
               if (var2 >= var27.length) {
                  return var27;
               }

               var10 = var27.selections[var2];
            } catch (ExoPlaybackException var15) {
               var10000 = var15;
               boolean var29 = false;
               break;
            }

            if (var10 != null) {
               List var26;
               try {
                  var26 = this.trackSelectionsByPeriodAndRenderer[var1][var2];
               } catch (ExoPlaybackException var14) {
                  var10000 = var14;
                  boolean var30 = false;
                  break;
               }

               int var3 = 0;

               while (true) {
                  label106: {
                     label123: {
                        ExoTrackSelection var28;
                        try {
                           if (var3 >= var26.size()) {
                              break label123;
                           }

                           var28 = (ExoTrackSelection)var26.get(var3);
                           if (!var28.getTrackGroup().equals(var10.getTrackGroup())) {
                              break label106;
                           }

                           this.scratchSet.clear();
                        } catch (ExoPlaybackException var19) {
                           var10000 = var19;
                           boolean var31 = false;
                           break label114;
                        }

                        int var4 = 0;

                        while (true) {
                           try {
                              if (var4 >= var28.length()) {
                                 break;
                              }

                              this.scratchSet.put(var28.getIndexInTrackGroup(var4), 0);
                           } catch (ExoPlaybackException var18) {
                              var10000 = var18;
                              boolean var32 = false;
                              break label114;
                           }

                           var4++;
                        }

                        var4 = 0;

                        while (true) {
                           try {
                              if (var4 >= var10.length()) {
                                 break;
                              }

                              this.scratchSet.put(var10.getIndexInTrackGroup(var4), 0);
                           } catch (ExoPlaybackException var17) {
                              var10000 = var17;
                              boolean var33 = false;
                              break label114;
                           }

                           var4++;
                        }

                        int[] var9;
                        try {
                           var9 = new int[this.scratchSet.size()];
                        } catch (ExoPlaybackException var13) {
                           var10000 = var13;
                           boolean var34 = false;
                           break label114;
                        }

                        var4 = 0;

                        while (true) {
                           try {
                              if (var4 >= this.scratchSet.size()) {
                                 break;
                              }

                              var9[var4] = this.scratchSet.keyAt(var4);
                           } catch (ExoPlaybackException var16) {
                              var10000 = var16;
                              boolean var35 = false;
                              break label114;
                           }

                           var4++;
                        }

                        try {
                           DownloadHelper.DownloadTrackSelection var24 = new DownloadHelper.DownloadTrackSelection(var28.getTrackGroup(), var9);
                           var26.set(var3, var24);
                        } catch (ExoPlaybackException var12) {
                           var10000 = var12;
                           boolean var36 = false;
                           break label114;
                        }

                        var21 = true;
                        break;
                     }

                     var21 = false;
                     break;
                  }

                  var3++;
               }

               if (!var21) {
                  try {
                     var26.add(var10);
                  } catch (ExoPlaybackException var11) {
                     var10000 = var11;
                     boolean var37 = false;
                     break;
                  }
               }
            }

            var2++;
         }
      }

      ExoPlaybackException var25 = var10000;
      throw new UnsupportedOperationException(var25);
   }

   @RequiresNonNull({"trackGroupArrays", "mappedTrackInfos", "trackSelectionsByPeriodAndRenderer", "immutableTrackSelectionsByPeriodAndRenderer", "mediaPreparer", "mediaPreparer.timeline", "mediaPreparer.mediaPeriods"})
   private void setPreparedWithMedia() {
      this.isPreparedWithMedia = true;
   }

   public void addAudioLanguagesToSelection(String... var1) {
      this.assertPreparedWithMedia();

      for (int var2 = 0; var2 < this.mappedTrackInfos.length; var2++) {
         ParametersBuilder var5 = DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT.buildUpon();
         MappedTrackInfo var6 = this.mappedTrackInfos[var2];
         int var4 = var6.getRendererCount();

         for (int var3 = 0; var3 < var4; var3++) {
            if (var6.getRendererType(var3) != 1) {
               var5.setRendererDisabled(var3, true);
            }
         }

         var4 = var1.length;

         for (int var7 = 0; var7 < var4; var7++) {
            var5.setPreferredAudioLanguage(var1[var7]);
            this.addTrackSelection(var2, var5.build());
         }
      }
   }

   public void addTextLanguagesToSelection(boolean var1, String... var2) {
      this.assertPreparedWithMedia();

      for (int var3 = 0; var3 < this.mappedTrackInfos.length; var3++) {
         ParametersBuilder var6 = DEFAULT_TRACK_SELECTOR_PARAMETERS_WITHOUT_CONTEXT.buildUpon();
         MappedTrackInfo var7 = this.mappedTrackInfos[var3];
         int var5 = var7.getRendererCount();

         for (int var4 = 0; var4 < var5; var4++) {
            if (var7.getRendererType(var4) != 3) {
               var6.setRendererDisabled(var4, true);
            }
         }

         var6.setSelectUndeterminedTextLanguage(var1);
         var5 = var2.length;

         for (int var8 = 0; var8 < var5; var8++) {
            var6.setPreferredTextLanguage(var2[var8]);
            this.addTrackSelection(var3, var6.build());
         }
      }
   }

   public void addTrackSelection(int var1, Parameters var2) {
      this.assertPreparedWithMedia();
      this.trackSelector.setParameters(var2);
      this.runTrackSelection(var1);
   }

   public void addTrackSelectionForSingleRenderer(int var1, int var2, Parameters var3, List<SelectionOverride> var4) {
      this.assertPreparedWithMedia();
      ParametersBuilder var8 = var3.buildUpon();
      byte var6 = 0;

      for (int var5 = 0; var5 < this.mappedTrackInfos[var1].getRendererCount(); var5++) {
         boolean var7;
         if (var5 != var2) {
            var7 = true;
         } else {
            var7 = false;
         }

         var8.setRendererDisabled(var5, var7);
      }

      if (var4.isEmpty()) {
         this.addTrackSelection(var1, var8.build());
      } else {
         TrackGroupArray var9 = this.mappedTrackInfos[var1].getTrackGroups(var2);

         for (int var10 = var6; var10 < var4.size(); var10++) {
            var8.setSelectionOverride(var2, var9, (SelectionOverride)var4.get(var10));
            this.addTrackSelection(var1, var8.build());
         }
      }
   }

   public void clearTrackSelections(int var1) {
      this.assertPreparedWithMedia();

      for (int var2 = 0; var2 < this.rendererCapabilities.length; var2++) {
         this.trackSelectionsByPeriodAndRenderer[var1][var2].clear();
      }
   }

   public DownloadRequest getDownloadRequest(String var1, byte[] var2) {
      DownloadRequest.Builder var7 = new DownloadRequest.Builder(var1, this.localConfiguration.uri).setMimeType(this.localConfiguration.mimeType);
      byte[] var8;
      if (this.localConfiguration.drmConfiguration != null) {
         var8 = this.localConfiguration.drmConfiguration.getKeySetId();
      } else {
         var8 = null;
      }

      DownloadRequest.Builder var10 = var7.setKeySetId(var8).setCustomCacheKey(this.localConfiguration.customCacheKey).setData(var2);
      if (this.mediaSource == null) {
         return var10.build();
      } else {
         this.assertPreparedWithMedia();
         ArrayList var11 = new ArrayList();
         ArrayList var9 = new ArrayList();
         int var5 = this.trackSelectionsByPeriodAndRenderer.length;

         for (int var3 = 0; var3 < var5; var3++) {
            var9.clear();
            int var6 = this.trackSelectionsByPeriodAndRenderer[var3].length;

            for (int var4 = 0; var4 < var6; var4++) {
               var9.addAll(this.trackSelectionsByPeriodAndRenderer[var3][var4]);
            }

            var11.addAll(this.mediaPreparer.mediaPeriods[var3].getStreamKeys(var9));
         }

         return var10.setStreamKeys(var11).build();
      }
   }

   public DownloadRequest getDownloadRequest(byte[] var1) {
      return this.getDownloadRequest(this.localConfiguration.uri.toString(), var1);
   }

   public Object getManifest() {
      MediaSource var2 = this.mediaSource;
      Object var1 = null;
      if (var2 == null) {
         return null;
      } else {
         this.assertPreparedWithMedia();
         if (this.mediaPreparer.timeline.getWindowCount() > 0) {
            var1 = this.mediaPreparer.timeline.getWindow(0, this.window).manifest;
         }

         return var1;
      }
   }

   public MappedTrackInfo getMappedTrackInfo(int var1) {
      this.assertPreparedWithMedia();
      return this.mappedTrackInfos[var1];
   }

   public int getPeriodCount() {
      if (this.mediaSource == null) {
         return 0;
      } else {
         this.assertPreparedWithMedia();
         return this.trackGroupArrays.length;
      }
   }

   public TrackGroupArray getTrackGroups(int var1) {
      this.assertPreparedWithMedia();
      return this.trackGroupArrays[var1];
   }

   public List<ExoTrackSelection> getTrackSelections(int var1, int var2) {
      this.assertPreparedWithMedia();
      return this.immutableTrackSelectionsByPeriodAndRenderer[var1][var2];
   }

   public void prepare(DownloadHelper.Callback var1) {
      boolean var2;
      if (this.callback == null) {
         var2 = true;
      } else {
         var2 = false;
      }

      Assertions.checkState(var2);
      this.callback = var1;
      MediaSource var3 = this.mediaSource;
      if (var3 != null) {
         this.mediaPreparer = new DownloadHelper.MediaPreparer(var3, this);
      } else {
         this.callbackHandler.post(new DownloadHelper$$ExternalSyntheticLambda5(this, var1));
      }
   }

   public void release() {
      DownloadHelper.MediaPreparer var1 = this.mediaPreparer;
      if (var1 != null) {
         var1.release();
      }
   }

   public void replaceTrackSelections(int var1, Parameters var2) {
      this.clearTrackSelections(var1);
      this.addTrackSelection(var1, var2);
   }

   public interface Callback {
      void onPrepareError(DownloadHelper var1, IOException var2);

      void onPrepared(DownloadHelper var1);
   }

   private static final class DownloadTrackSelection extends BaseTrackSelection {
      public DownloadTrackSelection(TrackGroup var1, int[] var2) {
         super(var1, var2);
      }

      @Override
      public int getSelectedIndex() {
         return 0;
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
      }

      private static final class Factory implements ExoTrackSelection.Factory {
         private Factory() {
         }

         @Override
         public ExoTrackSelection[] createTrackSelections(Definition[] var1, BandwidthMeter var2, MediaSource.MediaPeriodId var3, Timeline var4) {
            ExoTrackSelection[] var7 = new ExoTrackSelection[var1.length];

            for (int var5 = 0; var5 < var1.length; var5++) {
               DownloadHelper.DownloadTrackSelection var6;
               if (var1[var5] == null) {
                  var6 = null;
               } else {
                  var6 = new DownloadHelper.DownloadTrackSelection(var1[var5].group, var1[var5].tracks);
               }

               var7[var5] = var6;
            }

            return var7;
         }
      }
   }

   private static final class FakeBandwidthMeter implements BandwidthMeter {
      private FakeBandwidthMeter() {
      }

      @Override
      public void addEventListener(Handler var1, BandwidthMeter.EventListener var2) {
      }

      @Override
      public long getBitrateEstimate() {
         return 0L;
      }

      @Override
      public TransferListener getTransferListener() {
         return null;
      }

      @Override
      public void removeEventListener(BandwidthMeter.EventListener var1) {
      }
   }

   public static class LiveContentUnsupportedException extends IOException {
   }

   private static final class MediaPreparer implements MediaSource.MediaSourceCaller, MediaPeriod.Callback, android.os.Handler.Callback {
      private static final int DOWNLOAD_HELPER_CALLBACK_MESSAGE_FAILED = 1;
      private static final int DOWNLOAD_HELPER_CALLBACK_MESSAGE_PREPARED = 0;
      private static final int MESSAGE_CHECK_FOR_FAILURE = 1;
      private static final int MESSAGE_CONTINUE_LOADING = 2;
      private static final int MESSAGE_PREPARE_SOURCE = 0;
      private static final int MESSAGE_RELEASE = 3;
      private final Allocator allocator;
      private final DownloadHelper downloadHelper;
      private final Handler downloadHelperHandler;
      public MediaPeriod[] mediaPeriods;
      private final MediaSource mediaSource;
      private final Handler mediaSourceHandler;
      private final HandlerThread mediaSourceThread;
      private final ArrayList<MediaPeriod> pendingMediaPeriods;
      private boolean released;
      public Timeline timeline;

      public MediaPreparer(MediaSource var1, DownloadHelper var2) {
         this.mediaSource = var1;
         this.downloadHelper = var2;
         this.allocator = new DefaultAllocator(true, 65536);
         this.pendingMediaPeriods = new ArrayList<>();
         this.downloadHelperHandler = Util.createHandlerForCurrentOrMainLooper(new DownloadHelper$MediaPreparer$$ExternalSyntheticLambda0(this));
         HandlerThread var3 = new HandlerThread("ExoPlayer:DownloadHelper");
         this.mediaSourceThread = var3;
         var3.start();
         Handler var4 = Util.createHandler(var3.getLooper(), this);
         this.mediaSourceHandler = var4;
         var4.sendEmptyMessage(0);
      }

      private boolean handleDownloadHelperCallbackMessage(Message var1) {
         if (this.released) {
            return false;
         } else {
            int var2 = var1.what;
            if (var2 != 0) {
               if (var2 != 1) {
                  return false;
               } else {
                  this.release();
                  this.downloadHelper.onMediaPreparationFailed((IOException)Util.castNonNull(var1.obj));
                  return true;
               }
            } else {
               this.downloadHelper.onMediaPrepared();
               return true;
            }
         }
      }

      // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
      public boolean handleMessage(Message var1) {
         int var4 = var1.what;
         if (var4 == 0) {
            this.mediaSource.prepareSource(this, null, PlayerId.UNSET);
            this.mediaSourceHandler.sendEmptyMessage(1);
            return true;
         } else {
            byte var3 = 0;
            int var2 = 0;
            if (var4 != 1) {
               if (var4 != 2) {
                  if (var4 != 3) {
                     return false;
                  } else {
                     MediaPeriod[] var5 = this.mediaPeriods;
                     if (var5 != null) {
                        for (int var13 = var5.length; var2 < var13; var2++) {
                           MediaPeriod var11 = var5[var2];
                           this.mediaSource.releasePeriod(var11);
                        }
                     }

                     this.mediaSource.releaseSource(this);
                     this.mediaSourceHandler.removeCallbacksAndMessages(null);
                     this.mediaSourceThread.quit();
                     return true;
                  }
               } else {
                  MediaPeriod var10 = (MediaPeriod)var1.obj;
                  if (this.pendingMediaPeriods.contains(var10)) {
                     var10.continueLoading(0L);
                  }

                  return true;
               }
            } else {
               var2 = var3;

               IOException var10000;
               label77: {
                  label65: {
                     try {
                        if (this.mediaPeriods == null) {
                           this.mediaSource.maybeThrowSourceInfoRefreshError();
                           break label65;
                        }
                     } catch (IOException var8) {
                        var10000 = var8;
                        boolean var10001 = false;
                        break label77;
                     }

                     while (true) {
                        try {
                           if (var2 >= this.pendingMediaPeriods.size()) {
                              break;
                           }

                           this.pendingMediaPeriods.get(var2).maybeThrowPrepareError();
                        } catch (IOException var7) {
                           var10000 = var7;
                           boolean var14 = false;
                           break label77;
                        }

                        var2++;
                     }
                  }

                  try {
                     this.mediaSourceHandler.sendEmptyMessageDelayed(1, 100L);
                     return true;
                  } catch (IOException var6) {
                     var10000 = var6;
                     boolean var15 = false;
                  }
               }

               IOException var9 = var10000;
               this.downloadHelperHandler.obtainMessage(1, var9).sendToTarget();
               return true;
            }
         }
      }

      public void onContinueLoadingRequested(MediaPeriod var1) {
         if (this.pendingMediaPeriods.contains(var1)) {
            this.mediaSourceHandler.obtainMessage(2, var1).sendToTarget();
         }
      }

      @Override
      public void onPrepared(MediaPeriod var1) {
         this.pendingMediaPeriods.remove(var1);
         if (this.pendingMediaPeriods.isEmpty()) {
            this.mediaSourceHandler.removeMessages(1);
            this.downloadHelperHandler.sendEmptyMessage(0);
         }
      }

      @Override
      public void onSourceInfoRefreshed(MediaSource var1, Timeline var2) {
         if (this.timeline == null) {
            Timeline.Window var6 = new Timeline.Window();
            byte var4 = 0;
            if (var2.getWindow(0, var6).isLive()) {
               this.downloadHelperHandler.obtainMessage(1, new DownloadHelper.LiveContentUnsupportedException()).sendToTarget();
            } else {
               this.timeline = var2;
               this.mediaPeriods = new MediaPeriod[var2.getPeriodCount()];
               int var3 = 0;

               while (true) {
                  MediaPeriod[] var7 = this.mediaPeriods;
                  if (var3 >= var7.length) {
                     int var5 = var7.length;

                     for (int var9 = var4; var9 < var5; var9++) {
                        var7[var9].prepare(this, 0L);
                     }

                     return;
                  }

                  MediaPeriod var8 = this.mediaSource.createPeriod(new MediaSource.MediaPeriodId(var2.getUidOfPeriod(var3)), this.allocator, 0L);
                  this.mediaPeriods[var3] = var8;
                  this.pendingMediaPeriods.add(var8);
                  var3++;
               }
            }
         }
      }

      public void release() {
         if (!this.released) {
            this.released = true;
            this.mediaSourceHandler.sendEmptyMessage(3);
         }
      }
   }
}
