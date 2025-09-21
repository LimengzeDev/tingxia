package com.google.android.exoplayer2.source.hls;

import android.net.Uri;
import android.text.TextUtils;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.metadata.Metadata;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.hls.playlist.HlsMultivariantPlaylist;
import com.google.android.exoplayer2.source.hls.playlist.HlsPlaylistTracker;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy.LoadErrorInfo;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

public final class HlsMediaPeriod implements MediaPeriod, HlsSampleStreamWrapper.Callback, HlsPlaylistTracker.PlaylistEventListener {
   private final Allocator allocator;
   private final boolean allowChunklessPreparation;
   private int audioVideoSampleStreamWrapperCount;
   private MediaPeriod.Callback callback;
   private SequenceableLoader compositeSequenceableLoader;
   private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
   private final HlsDataSourceFactory dataSourceFactory;
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
   private final DrmSessionManager drmSessionManager;
   private HlsSampleStreamWrapper[] enabledSampleStreamWrappers;
   private final MediaSourceEventListener.EventDispatcher eventDispatcher;
   private final HlsExtractorFactory extractorFactory;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private int[][] manifestUrlIndicesPerWrapper;
   private final TransferListener mediaTransferListener;
   private final int metadataType;
   private int pendingPrepareCount;
   private final PlayerId playerId;
   private final HlsPlaylistTracker playlistTracker;
   private HlsSampleStreamWrapper[] sampleStreamWrappers;
   private final IdentityHashMap<SampleStream, Integer> streamWrapperIndices;
   private final TimestampAdjusterProvider timestampAdjusterProvider;
   private TrackGroupArray trackGroups;
   private final boolean useSessionKeys;

   public HlsMediaPeriod(
      HlsExtractorFactory var1,
      HlsPlaylistTracker var2,
      HlsDataSourceFactory var3,
      TransferListener var4,
      DrmSessionManager var5,
      DrmSessionEventListener.EventDispatcher var6,
      LoadErrorHandlingPolicy var7,
      MediaSourceEventListener.EventDispatcher var8,
      Allocator var9,
      CompositeSequenceableLoaderFactory var10,
      boolean var11,
      int var12,
      boolean var13,
      PlayerId var14
   ) {
      this.extractorFactory = var1;
      this.playlistTracker = var2;
      this.dataSourceFactory = var3;
      this.mediaTransferListener = var4;
      this.drmSessionManager = var5;
      this.drmEventDispatcher = var6;
      this.loadErrorHandlingPolicy = var7;
      this.eventDispatcher = var8;
      this.allocator = var9;
      this.compositeSequenceableLoaderFactory = var10;
      this.allowChunklessPreparation = var11;
      this.metadataType = var12;
      this.useSessionKeys = var13;
      this.playerId = var14;
      this.compositeSequenceableLoader = var10.createCompositeSequenceableLoader();
      this.streamWrapperIndices = new IdentityHashMap<>();
      this.timestampAdjusterProvider = new TimestampAdjusterProvider();
      this.sampleStreamWrappers = new HlsSampleStreamWrapper[0];
      this.enabledSampleStreamWrappers = new HlsSampleStreamWrapper[0];
      this.manifestUrlIndicesPerWrapper = new int[0][];
   }

   private void buildAndPrepareAudioSampleStreamWrappers(
      long var1, List<HlsMultivariantPlaylist.Rendition> var3, List<HlsSampleStreamWrapper> var4, List<int[]> var5, Map<String, DrmInitData> var6
   ) {
      ArrayList var15 = new ArrayList(var3.size());
      ArrayList var14 = new ArrayList(var3.size());
      ArrayList var13 = new ArrayList(var3.size());
      HashSet var12 = new HashSet();

      for (int var7 = 0; var7 < var3.size(); var7++) {
         String var11 = ((HlsMultivariantPlaylist.Rendition)var3.get(var7)).name;
         if (var12.add(var11)) {
            var15.clear();
            var14.clear();
            var13.clear();
            int var8 = 0;
            boolean var9 = true;

            while (var8 < var3.size()) {
               boolean var10 = var9;
               if (Util.areEqual(var11, ((HlsMultivariantPlaylist.Rendition)var3.get(var8)).name)) {
                  HlsMultivariantPlaylist.Rendition var16 = (HlsMultivariantPlaylist.Rendition)var3.get(var8);
                  var13.add(var8);
                  var15.add(var16.url);
                  var14.add(var16.format);
                  if (Util.getCodecCountOfType(var16.format.codecs, 1) == 1) {
                     var10 = true;
                  } else {
                     var10 = false;
                  }

                  var10 = var9 & var10;
               }

               var8++;
               var9 = var10;
            }

            var11 = String.valueOf(var11);
            if (var11.length() != 0) {
               var11 = "audio:".concat(var11);
            } else {
               var11 = new String("audio:");
            }

            HlsSampleStreamWrapper var20 = this.buildSampleStreamWrapper(
               var11, 1, var15.toArray((Uri[])Util.castNonNullTypeArray(new Uri[0])), var14.toArray(new Format[0]), null, Collections.emptyList(), var6, var1
            );
            var5.add(Ints.toArray(var13));
            var4.add(var20);
            if (this.allowChunklessPreparation && var9) {
               var20.prepareWithMultivariantPlaylistInfo(new TrackGroup[]{new TrackGroup(var11, var14.toArray(new Format[0]))}, 0);
            }
         }
      }
   }

   private void buildAndPrepareMainSampleStreamWrapper(
      HlsMultivariantPlaylist var1, long var2, List<HlsSampleStreamWrapper> var4, List<int[]> var5, Map<String, DrmInitData> var6
   ) {
      int var10 = var1.variants.size();
      int[] var16 = new int[var10];
      int var8 = 0;
      int var7 = 0;

      int var9;
      for (var9 = 0; var8 < var1.variants.size(); var8++) {
         Format var13 = var1.variants.get(var8).format;
         if (var13.height > 0 || Util.getCodecsOfType(var13.codecs, 2) != null) {
            var16[var8] = 2;
            var7++;
         } else if (Util.getCodecsOfType(var13.codecs, 1) != null) {
            var16[var8] = 1;
            var9++;
         } else {
            var16[var8] = -1;
         }
      }

      label118: {
         if (var7 > 0) {
            var26 = true;
         } else {
            if (var9 < var10) {
               var7 = var10 - var9;
               var26 = false;
               var30 = true;
               break label118;
            }

            var26 = false;
            var7 = var10;
         }

         var30 = false;
      }

      Uri[] var15 = new Uri[var7];
      Format[] var35 = new Format[var7];
      int[] var14 = new int[var7];
      int var12 = 0;
      var10 = 0;

      while (var12 < var1.variants.size()) {
         int var11;
         label136: {
            if (var26) {
               var11 = var10;
               if (var16[var12] != 2) {
                  break label136;
               }
            }

            if (var30) {
               var11 = var10;
               if (var16[var12] == 1) {
                  break label136;
               }
            }

            HlsMultivariantPlaylist.Variant var17 = var1.variants.get(var12);
            var15[var10] = var17.url;
            var35[var10] = var17.format;
            var14[var10] = var12;
            var11 = var10 + 1;
         }

         var12++;
         var10 = var11;
      }

      String var36 = var35[0].codecs;
      int var34 = Util.getCodecCountOfType(var36, 2);
      var10 = Util.getCodecCountOfType(var36, 1);
      boolean var31;
      if (var10 <= 1 && var34 <= 1 && var10 + var34 > 0) {
         var31 = true;
      } else {
         var31 = false;
      }

      byte var27;
      if (!var26 && var10 > 0) {
         var27 = 1;
      } else {
         var27 = 0;
      }

      HlsSampleStreamWrapper var24 = this.buildSampleStreamWrapper("main", var27, var15, var35, var1.muxedAudioFormat, var1.muxedCaptionFormats, var6, var2);
      var4.add(var24);
      var5.add(var14);
      if (this.allowChunklessPreparation && var31) {
         ArrayList var20 = new ArrayList();
         if (var34 > 0) {
            Format[] var22 = new Format[var7];

            for (int var29 = 0; var29 < var7; var29++) {
               var22[var29] = deriveVideoFormat(var35[var29]);
            }

            var20.add(new TrackGroup("main", var22));
            if (var10 > 0 && (var1.muxedAudioFormat != null || var1.audios.isEmpty())) {
               var20.add(new TrackGroup("main".concat(":audio"), deriveAudioFormat(var35[0], var1.muxedAudioFormat, false)));
            }

            List var18 = var1.muxedCaptionFormats;
            if (var18 != null) {
               for (int var25 = 0; var25 < var18.size(); var25++) {
                  StringBuilder var23 = new StringBuilder("main".length() + 15);
                  var23.append("main");
                  var23.append(":cc:");
                  var23.append(var25);
                  var20.add(new TrackGroup(var23.toString(), (Format)var18.get(var25)));
               }
            }
         } else {
            Format[] var21 = new Format[var7];

            for (int var28 = 0; var28 < var7; var28++) {
               var21[var28] = deriveAudioFormat(var35[var28], var1.muxedAudioFormat, true);
            }

            var20.add(new TrackGroup("main", var21));
         }

         TrackGroup var19 = new TrackGroup("main".concat(":id3"), new Format.Builder().setId("ID3").setSampleMimeType("application/id3").build());
         var20.add(var19);
         var24.prepareWithMultivariantPlaylistInfo(var20.toArray(new TrackGroup[0]), 0, var20.indexOf(var19));
      }
   }

   private void buildAndPrepareSampleStreamWrappers(long var1) {
      HlsMultivariantPlaylist var11 = (HlsMultivariantPlaylist)Assertions.checkNotNull(this.playlistTracker.getMultivariantPlaylist());
      Map var7;
      if (this.useSessionKeys) {
         var7 = deriveOverridingDrmInitData(var11.sessionKeyDrmInitData);
      } else {
         var7 = Collections.emptyMap();
      }

      boolean var6 = var11.variants.isEmpty();
      List var12 = var11.audios;
      List var9 = var11.subtitles;
      byte var4 = 0;
      this.pendingPrepareCount = 0;
      ArrayList var10 = new ArrayList();
      ArrayList var8 = new ArrayList();
      if (var6 ^ true) {
         this.buildAndPrepareMainSampleStreamWrapper(var11, var1, var10, var8, var7);
      }

      this.buildAndPrepareAudioSampleStreamWrappers(var1, var12, var10, var8, var7);
      this.audioVideoSampleStreamWrapperCount = var10.size();

      for (int var3 = 0; var3 < var9.size(); var3++) {
         HlsMultivariantPlaylist.Rendition var19 = (HlsMultivariantPlaylist.Rendition)var9.get(var3);
         String var20 = var19.name;
         StringBuilder var13 = new StringBuilder(String.valueOf(var20).length() + 21);
         var13.append("subtitle:");
         var13.append(var3);
         var13.append(":");
         var13.append(var20);
         String var21 = var13.toString();
         Uri var22 = var19.url;
         Format var14 = var19.format;
         List var15 = Collections.emptyList();
         HlsSampleStreamWrapper var23 = this.buildSampleStreamWrapper(var21, 3, new Uri[]{var22}, new Format[]{var14}, null, var15, var7, var1);
         var8.add(new int[]{var3});
         var10.add(var23);
         var23.prepareWithMultivariantPlaylistInfo(new TrackGroup[]{new TrackGroup(var21, var19.format)}, 0);
      }

      this.sampleStreamWrappers = var10.toArray(new HlsSampleStreamWrapper[0]);
      this.manifestUrlIndicesPerWrapper = var8.toArray(new int[0][]);
      HlsSampleStreamWrapper[] var17 = this.sampleStreamWrappers;
      this.pendingPrepareCount = var17.length;
      var17[0].setIsTimestampMaster(true);
      HlsSampleStreamWrapper[] var18 = this.sampleStreamWrappers;
      int var5 = var18.length;

      for (int var16 = var4; var16 < var5; var16++) {
         var18[var16].continuePreparing();
      }

      this.enabledSampleStreamWrappers = this.sampleStreamWrappers;
   }

   private HlsSampleStreamWrapper buildSampleStreamWrapper(
      String var1, int var2, Uri[] var3, Format[] var4, Format var5, List<Format> var6, Map<String, DrmInitData> var7, long var8
   ) {
      return new HlsSampleStreamWrapper(
         var1,
         var2,
         this,
         new HlsChunkSource(
            this.extractorFactory,
            this.playlistTracker,
            var3,
            var4,
            this.dataSourceFactory,
            this.mediaTransferListener,
            this.timestampAdjusterProvider,
            var6,
            this.playerId
         ),
         var7,
         this.allocator,
         var8,
         var5,
         this.drmSessionManager,
         this.drmEventDispatcher,
         this.loadErrorHandlingPolicy,
         this.eventDispatcher,
         this.metadataType
      );
   }

   private static Format deriveAudioFormat(Format var0, Format var1, boolean var2) {
      int var7 = -1;
      int var3;
      int var4;
      int var5;
      Metadata var8;
      String var9;
      String var10;
      String var12;
      if (var1 != null) {
         String var11 = var1.codecs;
         var8 = var1.metadata;
         var5 = var1.channelCount;
         var4 = var1.selectionFlags;
         var3 = var1.roleFlags;
         var9 = var1.language;
         var10 = var1.label;
         var12 = var11;
      } else {
         var12 = Util.getCodecsOfType(var0.codecs, 1);
         var8 = var0.metadata;
         if (var2) {
            var5 = var0.channelCount;
            var4 = var0.selectionFlags;
            var3 = var0.roleFlags;
            var9 = var0.language;
            var10 = var0.label;
         } else {
            var9 = null;
            var3 = 0;
            var4 = 0;
            var5 = -1;
            var10 = null;
         }
      }

      String var13 = MimeTypes.getMediaMimeType(var12);
      int var6;
      if (var2) {
         var6 = var0.averageBitrate;
      } else {
         var6 = -1;
      }

      if (var2) {
         var7 = var0.peakBitrate;
      }

      return new Format.Builder()
         .setId(var0.id)
         .setLabel(var10)
         .setContainerMimeType(var0.containerMimeType)
         .setSampleMimeType(var13)
         .setCodecs(var12)
         .setMetadata(var8)
         .setAverageBitrate(var6)
         .setPeakBitrate(var7)
         .setChannelCount(var5)
         .setSelectionFlags(var4)
         .setRoleFlags(var3)
         .setLanguage(var9)
         .build();
   }

   private static Map<String, DrmInitData> deriveOverridingDrmInitData(List<DrmInitData> var0) {
      ArrayList var4 = new ArrayList(var0);
      HashMap var5 = new HashMap();
      int var1 = 0;

      while (var1 < var4.size()) {
         DrmInitData var3 = (DrmInitData)var0.get(var1);
         String var6 = var3.schemeType;
         int var2 = ++var1;

         while (var2 < var4.size()) {
            DrmInitData var7 = (DrmInitData)var4.get(var2);
            if (TextUtils.equals(var7.schemeType, var6)) {
               var3 = var3.merge(var7);
               var4.remove(var2);
            } else {
               var2++;
            }
         }

         var5.put(var6, var3);
      }

      return var5;
   }

   private static Format deriveVideoFormat(Format var0) {
      String var1 = Util.getCodecsOfType(var0.codecs, 2);
      String var2 = MimeTypes.getMediaMimeType(var1);
      return new Format.Builder()
         .setId(var0.id)
         .setLabel(var0.label)
         .setContainerMimeType(var0.containerMimeType)
         .setSampleMimeType(var2)
         .setCodecs(var1)
         .setMetadata(var0.metadata)
         .setAverageBitrate(var0.averageBitrate)
         .setPeakBitrate(var0.peakBitrate)
         .setWidth(var0.width)
         .setHeight(var0.height)
         .setFrameRate(var0.frameRate)
         .setSelectionFlags(var0.selectionFlags)
         .setRoleFlags(var0.roleFlags)
         .build();
   }

   @Override
   public boolean continueLoading(long var1) {
      if (this.trackGroups != null) {
         return this.compositeSequenceableLoader.continueLoading(var1);
      } else {
         HlsSampleStreamWrapper[] var5 = this.sampleStreamWrappers;
         int var4 = var5.length;

         for (int var3 = 0; var3 < var4; var3++) {
            var5[var3].continuePreparing();
         }

         return false;
      }
   }

   @Override
   public void discardBuffer(long var1, boolean var3) {
      HlsSampleStreamWrapper[] var6 = this.enabledSampleStreamWrappers;
      int var5 = var6.length;

      for (int var4 = 0; var4 < var5; var4++) {
         var6[var4].discardBuffer(var1, var3);
      }
   }

   @Override
   public long getAdjustedSeekPositionUs(long var1, SeekParameters var3) {
      HlsSampleStreamWrapper[] var8 = this.enabledSampleStreamWrappers;
      int var5 = var8.length;
      int var4 = 0;

      long var6;
      while (true) {
         var6 = var1;
         if (var4 >= var5) {
            break;
         }

         HlsSampleStreamWrapper var9 = var8[var4];
         if (var9.isVideoSampleStream()) {
            var6 = var9.getAdjustedSeekPositionUs(var1, var3);
            break;
         }

         var4++;
      }

      return var6;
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
      HlsMultivariantPlaylist var14 = (HlsMultivariantPlaylist)Assertions.checkNotNull(this.playlistTracker.getMultivariantPlaylist());
      int var9 = var14.variants.isEmpty() ^ 1;
      int var11 = this.sampleStreamWrappers.length;
      int var10 = var14.subtitles.size();
      int var2;
      TrackGroupArray var12;
      int[] var13;
      if (var9 != 0) {
         HlsSampleStreamWrapper var15 = this.sampleStreamWrappers[0];
         var13 = this.manifestUrlIndicesPerWrapper[0];
         var12 = var15.getTrackGroups();
         var2 = var15.getPrimaryTrackGroupIndex();
      } else {
         var13 = new int[0];
         var12 = TrackGroupArray.EMPTY;
         var2 = 0;
      }

      ArrayList var28 = new ArrayList();
      Iterator var16 = var1.iterator();
      int var3 = 0;
      int var4 = 0;

      while (var16.hasNext()) {
         ExoTrackSelection var19 = (ExoTrackSelection)var16.next();
         TrackGroup var18 = var19.getTrackGroup();
         int var5 = var12.indexOf(var18);
         boolean var7;
         boolean var8;
         if (var5 == -1) {
            int var6 = var9;

            label63:
            while (true) {
               HlsSampleStreamWrapper[] var17 = this.sampleStreamWrappers;
               var7 = (boolean)var3;
               var8 = (boolean)var4;
               if (var6 >= var17.length) {
                  break;
               }

               if (var17[var6].getTrackGroups().indexOf(var18) != -1) {
                  byte var24;
                  if (var6 < var11 - var10) {
                     var24 = 1;
                  } else {
                     var24 = 2;
                  }

                  int[] var29 = this.manifestUrlIndicesPerWrapper[var6];
                  var6 = 0;

                  while (true) {
                     var7 = (boolean)var3;
                     var8 = (boolean)var4;
                     if (var6 >= var19.length()) {
                        break label63;
                     }

                     var28.add(new StreamKey(var24, var29[var19.getIndexInTrackGroup(var6)]));
                     var6++;
                  }
               }

               var6++;
            }
         } else if (var5 != var2) {
            var7 = true;
            var8 = (boolean)var4;
         } else {
            for (int var22 = 0; var22 < var19.length(); var22++) {
               var28.add(new StreamKey(0, var13[var19.getIndexInTrackGroup(var22)]));
            }

            var8 = true;
            var7 = (boolean)var3;
         }

         var3 = var7;
         var4 = var8;
      }

      if (var3 && !var4) {
         int var25 = var13[0];
         var3 = var14.variants.get(var13[0]).format.bitrate;
         var2 = 1;

         while (var2 < var13.length) {
            int var27 = var14.variants.get(var13[var2]).format.bitrate;
            var4 = var3;
            if (var27 < var3) {
               var25 = var13[var2];
               var4 = var27;
            }

            var2++;
            var3 = var4;
         }

         var28.add(new StreamKey(0, var25));
      }

      return var28;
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
      HlsSampleStreamWrapper[] var3 = this.sampleStreamWrappers;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].maybeThrowPrepareError();
      }
   }

   public void onContinueLoadingRequested(HlsSampleStreamWrapper var1) {
      this.callback.onContinueLoadingRequested(this);
   }

   @Override
   public void onPlaylistChanged() {
      HlsSampleStreamWrapper[] var3 = this.sampleStreamWrappers;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].onPlaylistUpdated();
      }

      this.callback.onContinueLoadingRequested(this);
   }

   @Override
   public boolean onPlaylistError(Uri var1, LoadErrorInfo var2, boolean var3) {
      HlsSampleStreamWrapper[] var7 = this.sampleStreamWrappers;
      int var5 = var7.length;
      boolean var6 = true;

      for (int var4 = 0; var4 < var5; var4++) {
         var6 &= var7[var4].onPlaylistError(var1, var2, var3);
      }

      this.callback.onContinueLoadingRequested(this);
      return var6;
   }

   @Override
   public void onPlaylistRefreshRequired(Uri var1) {
      this.playlistTracker.refreshPlaylist(var1);
   }

   @Override
   public void onPrepared() {
      int var1 = this.pendingPrepareCount - 1;
      this.pendingPrepareCount = var1;
      if (var1 <= 0) {
         HlsSampleStreamWrapper[] var6 = this.sampleStreamWrappers;
         int var3 = var6.length;
         int var2 = 0;

         for (var1 = 0; var2 < var3; var2++) {
            var1 += var6[var2].getTrackGroups().length;
         }

         TrackGroup[] var13 = new TrackGroup[var1];
         HlsSampleStreamWrapper[] var8 = this.sampleStreamWrappers;
         int var4 = var8.length;
         var1 = 0;

         for (int var11 = 0; var1 < var4; var1++) {
            HlsSampleStreamWrapper var7 = var8[var1];
            int var5 = var7.getTrackGroups().length;

            for (int var12 = 0; var12 < var5; var11++) {
               var13[var11] = var7.getTrackGroups().get(var12);
               var12++;
            }
         }

         this.trackGroups = new TrackGroupArray(var13);
         this.callback.onPrepared(this);
      }
   }

   @Override
   public void prepare(MediaPeriod.Callback var1, long var2) {
      this.callback = var1;
      this.playlistTracker.addListener(this);
      this.buildAndPrepareSampleStreamWrappers(var2);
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
      this.playlistTracker.removeListener(this);
      HlsSampleStreamWrapper[] var3 = this.sampleStreamWrappers;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].release();
      }

      this.callback = null;
   }

   @Override
   public long seekToUs(long var1) {
      HlsSampleStreamWrapper[] var5 = this.enabledSampleStreamWrappers;
      if (var5.length > 0) {
         boolean var4 = var5[0].seekToUs(var1, false);
         int var3 = 1;

         while (true) {
            var5 = this.enabledSampleStreamWrappers;
            if (var3 >= var5.length) {
               if (var4) {
                  this.timestampAdjusterProvider.reset();
               }
               break;
            }

            var5[var3].seekToUs(var1, var4);
            var3++;
         }
      }

      return var1;
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      int[] var21 = new int[var1.length];
      int[] var22 = new int[var1.length];

      for (int var7 = 0; var7 < var1.length; var7++) {
         int var8;
         if (var3[var7] == null) {
            var8 = -1;
         } else {
            var8 = this.streamWrapperIndices.get(var3[var7]);
         }

         var21[var7] = var8;
         var22[var7] = -1;
         if (var1[var7] != null) {
            TrackGroup var17 = var1[var7].getTrackGroup();
            var8 = 0;

            while (true) {
               HlsSampleStreamWrapper[] var18 = this.sampleStreamWrappers;
               if (var8 >= var18.length) {
                  break;
               }

               if (var18[var8].getTrackGroups().indexOf(var17) != -1) {
                  var22[var7] = var8;
                  break;
               }

               var8++;
            }
         }
      }

      this.streamWrapperIndices.clear();
      int var9 = var1.length;
      SampleStream[] var23 = new SampleStream[var9];
      SampleStream[] var24 = new SampleStream[var1.length];
      ExoTrackSelection[] var35 = new ExoTrackSelection[var1.length];
      HlsSampleStreamWrapper[] var34 = new HlsSampleStreamWrapper[this.sampleStreamWrappers.length];
      int var26 = 0;
      int var28 = 0;

      for (boolean var13 = false; var28 < this.sampleStreamWrappers.length; var28++) {
         for (int var10 = 0; var10 < var1.length; var10++) {
            int var11 = var21[var10];
            Object var20 = null;
            SampleStream var19;
            if (var11 == var28) {
               var19 = var3[var10];
            } else {
               var19 = null;
            }

            var24[var10] = var19;
            ExoTrackSelection var36 = (ExoTrackSelection)var20;
            if (var22[var10] == var28) {
               var36 = var1[var10];
            }

            var35[var10] = var36;
         }

         HlsSampleStreamWrapper var37 = this.sampleStreamWrappers[var28];
         boolean var16 = var37.selectTracks(var35, var2, var24, var4, var5, var13);
         int var31 = 0;
         int var29 = 0;

         while (true) {
            int var12 = var1.length;
            boolean var15 = true;
            boolean var14 = true;
            if (var31 >= var12) {
               if (var29) {
                  var34[var26] = var37;
                  var29 = var26 + 1;
                  if (var26 == 0) {
                     var37.setIsTimestampMaster(true);
                     if (!var16) {
                        HlsSampleStreamWrapper[] var39 = this.enabledSampleStreamWrappers;
                        if (var39.length != 0) {
                           var26 = var29;
                           if (var37 == var39[0]) {
                              break;
                           }
                        }
                     }

                     this.timestampAdjusterProvider.reset();
                     var13 = true;
                     var26 = var29;
                  } else {
                     if (var28 < this.audioVideoSampleStreamWrapperCount) {
                        var14 = var15;
                     } else {
                        var14 = false;
                     }

                     var37.setIsTimestampMaster(var14);
                     var26 = var29;
                  }
               }
               break;
            }

            SampleStream var38 = var24[var31];
            boolean var32;
            if (var22[var31] == var28) {
               Assertions.checkNotNull(var38);
               var23[var31] = var38;
               this.streamWrapperIndices.put(var38, var28);
               var32 = true;
            } else {
               var32 = (boolean)var29;
               if (var21[var31] == var28) {
                  if (var38 != null) {
                     var14 = false;
                  }

                  Assertions.checkState(var14);
                  var32 = (boolean)var29;
               }
            }

            var31++;
            var29 = var32;
         }
      }

      System.arraycopy(var23, 0, var3, 0, var9);
      HlsSampleStreamWrapper[] var25 = (HlsSampleStreamWrapper[])Util.nullSafeArrayCopy(var34, var26);
      this.enabledSampleStreamWrappers = var25;
      this.compositeSequenceableLoader = this.compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(var25);
      return var5;
   }
}
