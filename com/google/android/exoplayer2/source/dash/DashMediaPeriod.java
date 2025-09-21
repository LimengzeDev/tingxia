package com.google.android.exoplayer2.source.dash;

import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseIntArray;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.SeekParameters;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.android.exoplayer2.source.CompositeSequenceableLoaderFactory;
import com.google.android.exoplayer2.source.EmptySampleStream;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSourceEventListener;
import com.google.android.exoplayer2.source.SampleStream;
import com.google.android.exoplayer2.source.SequenceableLoader;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.chunk.ChunkSampleStream;
import com.google.android.exoplayer2.source.dash.manifest.AdaptationSet;
import com.google.android.exoplayer2.source.dash.manifest.DashManifest;
import com.google.android.exoplayer2.source.dash.manifest.Descriptor;
import com.google.android.exoplayer2.source.dash.manifest.EventStream;
import com.google.android.exoplayer2.source.dash.manifest.Period;
import com.google.android.exoplayer2.source.dash.manifest.Representation;
import com.google.android.exoplayer2.trackselection.ExoTrackSelection;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoaderErrorThrower;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Util;
import com.google.common.primitives.Ints;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

final class DashMediaPeriod
   implements MediaPeriod,
   SequenceableLoader.Callback<ChunkSampleStream<DashChunkSource>>,
   ChunkSampleStream.ReleaseCallback<DashChunkSource> {
   private static final Pattern CEA608_SERVICE_DESCRIPTOR_REGEX = Pattern.compile("CC([1-4])=(.+)");
   private static final Pattern CEA708_SERVICE_DESCRIPTOR_REGEX = Pattern.compile("([1-4])=lang:(\\w+)(,.+)?");
   private final Allocator allocator;
   private final BaseUrlExclusionList baseUrlExclusionList;
   private MediaPeriod.Callback callback;
   private final DashChunkSource.Factory chunkSourceFactory;
   private SequenceableLoader compositeSequenceableLoader;
   private final CompositeSequenceableLoaderFactory compositeSequenceableLoaderFactory;
   private final DrmSessionEventListener.EventDispatcher drmEventDispatcher;
   private final DrmSessionManager drmSessionManager;
   private final long elapsedRealtimeOffsetMs;
   private EventSampleStream[] eventSampleStreams;
   private List<EventStream> eventStreams;
   final int id;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private DashManifest manifest;
   private final LoaderErrorThrower manifestLoaderErrorThrower;
   private final MediaSourceEventListener.EventDispatcher mediaSourceEventDispatcher;
   private int periodIndex;
   private final PlayerEmsgHandler playerEmsgHandler;
   private final PlayerId playerId;
   private ChunkSampleStream<DashChunkSource>[] sampleStreams;
   private final IdentityHashMap<ChunkSampleStream<DashChunkSource>, PlayerEmsgHandler.PlayerTrackEmsgHandler> trackEmsgHandlerBySampleStream;
   private final DashMediaPeriod.TrackGroupInfo[] trackGroupInfos;
   private final TrackGroupArray trackGroups;
   private final TransferListener transferListener;

   public DashMediaPeriod(
      int var1,
      DashManifest var2,
      BaseUrlExclusionList var3,
      int var4,
      DashChunkSource.Factory var5,
      TransferListener var6,
      DrmSessionManager var7,
      DrmSessionEventListener.EventDispatcher var8,
      LoadErrorHandlingPolicy var9,
      MediaSourceEventListener.EventDispatcher var10,
      long var11,
      LoaderErrorThrower var13,
      Allocator var14,
      CompositeSequenceableLoaderFactory var15,
      PlayerEmsgHandler.PlayerEmsgCallback var16,
      PlayerId var17
   ) {
      this.id = var1;
      this.manifest = var2;
      this.baseUrlExclusionList = var3;
      this.periodIndex = var4;
      this.chunkSourceFactory = var5;
      this.transferListener = var6;
      this.drmSessionManager = var7;
      this.drmEventDispatcher = var8;
      this.loadErrorHandlingPolicy = var9;
      this.mediaSourceEventDispatcher = var10;
      this.elapsedRealtimeOffsetMs = var11;
      this.manifestLoaderErrorThrower = var13;
      this.allocator = var14;
      this.compositeSequenceableLoaderFactory = var15;
      this.playerId = var17;
      this.playerEmsgHandler = new PlayerEmsgHandler(var2, var16, var14);
      this.sampleStreams = newSampleStreamArray(0);
      this.eventSampleStreams = new EventSampleStream[0];
      this.trackEmsgHandlerBySampleStream = new IdentityHashMap<>();
      this.compositeSequenceableLoader = var15.createCompositeSequenceableLoader(this.sampleStreams);
      Period var18 = var2.getPeriod(var4);
      this.eventStreams = var18.eventStreams;
      Pair var19 = buildTrackGroups(var7, var18.adaptationSets, this.eventStreams);
      this.trackGroups = (TrackGroupArray)var19.first;
      this.trackGroupInfos = (DashMediaPeriod.TrackGroupInfo[])var19.second;
   }

   private static void buildManifestEventTrackGroupInfos(List<EventStream> var0, TrackGroup[] var1, DashMediaPeriod.TrackGroupInfo[] var2, int var3) {
      int var4 = 0;

      while (var4 < var0.size()) {
         EventStream var6 = (EventStream)var0.get(var4);
         Format var5 = new Format.Builder().setId(var6.id()).setSampleMimeType("application/x-emsg").build();
         String var8 = var6.id();
         StringBuilder var7 = new StringBuilder(String.valueOf(var8).length() + 12);
         var7.append(var8);
         var7.append(":");
         var7.append(var4);
         var1[var3] = new TrackGroup(var7.toString(), var5);
         var2[var3] = DashMediaPeriod.TrackGroupInfo.mpdEventTrack(var4);
         var4++;
         var3++;
      }
   }

   private static int buildPrimaryAndEmbeddedTrackGroupInfos(
      DrmSessionManager var0,
      List<AdaptationSet> var1,
      int[][] var2,
      int var3,
      boolean[] var4,
      Format[][] var5,
      TrackGroup[] var6,
      DashMediaPeriod.TrackGroupInfo[] var7
   ) {
      int var10 = 0;
      int var9 = 0;

      while (var10 < var3) {
         int[] var15 = var2[var10];
         ArrayList var14 = new ArrayList();
         int var11 = var15.length;

         for (int var8 = 0; var8 < var11; var8++) {
            var14.addAll(((AdaptationSet)var1.get(var15[var8])).representations);
         }

         var11 = var14.size();
         Format[] var16 = new Format[var11];

         for (int var18 = 0; var18 < var11; var18++) {
            Format var17 = ((Representation)var14.get(var18)).format;
            var16[var18] = var17.copyWithCryptoType(var0.getCryptoType(var17));
         }

         AdaptationSet var26 = (AdaptationSet)var1.get(var15[0]);
         String var23;
         if (var26.id != -1) {
            var23 = Integer.toString(var26.id);
         } else {
            StringBuilder var24 = new StringBuilder(17);
            var24.append("unset:");
            var24.append(var10);
            var23 = var24.toString();
         }

         int var19 = var9 + 1;
         if (var4[var10]) {
            int var12 = var19 + 1;
            var11 = var19;
            var19 = var12;
         } else {
            var11 = -1;
         }

         int var22;
         if (var5[var10].length != 0) {
            int var13 = var19 + 1;
            var22 = var19;
            var19 = var13;
         } else {
            var22 = -1;
         }

         var6[var9] = new TrackGroup(var23, var16);
         var7[var9] = DashMediaPeriod.TrackGroupInfo.primaryTrack(var26.type, var15, var9, var11, var22);
         if (var11 != -1) {
            String var25 = String.valueOf(var23).concat(":emsg");
            var6[var11] = new TrackGroup(var25, new Format.Builder().setId(var25).setSampleMimeType("application/x-emsg").build());
            var7[var11] = DashMediaPeriod.TrackGroupInfo.embeddedEmsgTrack(var15, var9);
         }

         if (var22 != -1) {
            var6[var22] = new TrackGroup(String.valueOf(var23).concat(":cc"), var5[var10]);
            var7[var22] = DashMediaPeriod.TrackGroupInfo.embeddedClosedCaptionTrack(var15, var9);
         }

         var10++;
         var9 = var19;
      }

      return var9;
   }

   private ChunkSampleStream<DashChunkSource> buildSampleStream(DashMediaPeriod.TrackGroupInfo param1, ExoTrackSelection param2, long param3) {
      // $VF: Couldn't be decompiled
      // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
      //
      // Bytecode:
      // 000: aload 1
      // 001: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod$TrackGroupInfo.embeddedEventMessageTrackGroupIndex I
      // 004: istore 5
      // 006: bipush 0
      // 007: istore 7
      // 009: iload 5
      // 00b: bipush -1
      // 00c: if_icmpeq 015
      // 00f: bipush 1
      // 010: istore 8
      // 012: goto 018
      // 015: bipush 0
      // 016: istore 8
      // 018: aconst_null
      // 019: astore 11
      // 01b: iload 8
      // 01d: ifeq 033
      // 020: aload 0
      // 021: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.trackGroups Lcom/google/android/exoplayer2/source/TrackGroupArray;
      // 024: aload 1
      // 025: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod$TrackGroupInfo.embeddedEventMessageTrackGroupIndex I
      // 028: invokevirtual com/google/android/exoplayer2/source/TrackGroupArray.get (I)Lcom/google/android/exoplayer2/source/TrackGroup;
      // 02b: astore 9
      // 02d: bipush 1
      // 02e: istore 5
      // 030: goto 039
      // 033: aconst_null
      // 034: astore 9
      // 036: bipush 0
      // 037: istore 5
      // 039: aload 1
      // 03a: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod$TrackGroupInfo.embeddedClosedCaptionTrackGroupIndex I
      // 03d: bipush -1
      // 03e: if_icmpeq 047
      // 041: bipush 1
      // 042: istore 6
      // 044: goto 04a
      // 047: bipush 0
      // 048: istore 6
      // 04a: iload 6
      // 04c: ifeq 069
      // 04f: aload 0
      // 050: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.trackGroups Lcom/google/android/exoplayer2/source/TrackGroupArray;
      // 053: aload 1
      // 054: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod$TrackGroupInfo.embeddedClosedCaptionTrackGroupIndex I
      // 057: invokevirtual com/google/android/exoplayer2/source/TrackGroupArray.get (I)Lcom/google/android/exoplayer2/source/TrackGroup;
      // 05a: astore 10
      // 05c: iload 5
      // 05e: aload 10
      // 060: getfield com/google/android/exoplayer2/source/TrackGroup.length I
      // 063: iadd
      // 064: istore 5
      // 066: goto 06c
      // 069: aconst_null
      // 06a: astore 10
      // 06c: iload 5
      // 06e: anewarray 249
      // 071: astore 12
      // 073: iload 5
      // 075: newarray 10
      // 077: astore 13
      // 079: iload 8
      // 07b: ifeq 093
      // 07e: aload 12
      // 080: bipush 0
      // 081: aload 9
      // 083: bipush 0
      // 084: invokevirtual com/google/android/exoplayer2/source/TrackGroup.getFormat (I)Lcom/google/android/exoplayer2/Format;
      // 087: aastore
      // 088: aload 13
      // 08a: bipush 0
      // 08b: bipush 5
      // 08c: iastore
      // 08d: bipush 1
      // 08e: istore 5
      // 090: goto 096
      // 093: bipush 0
      // 094: istore 5
      // 096: new java/util/ArrayList
      // 099: dup
      // 09a: invokespecial java/util/ArrayList.<init> ()V
      // 09d: astore 14
      // 09f: iload 6
      // 0a1: ifeq 0de
      // 0a4: iload 5
      // 0a6: istore 6
      // 0a8: iload 7
      // 0aa: istore 5
      // 0ac: iload 5
      // 0ae: aload 10
      // 0b0: getfield com/google/android/exoplayer2/source/TrackGroup.length I
      // 0b3: if_icmpge 0de
      // 0b6: aload 12
      // 0b8: iload 6
      // 0ba: aload 10
      // 0bc: iload 5
      // 0be: invokevirtual com/google/android/exoplayer2/source/TrackGroup.getFormat (I)Lcom/google/android/exoplayer2/Format;
      // 0c1: aastore
      // 0c2: aload 13
      // 0c4: iload 6
      // 0c6: bipush 3
      // 0c7: iastore
      // 0c8: aload 14
      // 0ca: aload 12
      // 0cc: iload 6
      // 0ce: aaload
      // 0cf: invokeinterface java/util/List.add (Ljava/lang/Object;)Z 2
      // 0d4: pop
      // 0d5: iinc 6 1
      // 0d8: iinc 5 1
      // 0db: goto 0ac
      // 0de: aload 11
      // 0e0: astore 9
      // 0e2: aload 0
      // 0e3: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.manifest Lcom/google/android/exoplayer2/source/dash/manifest/DashManifest;
      // 0e6: getfield com/google/android/exoplayer2/source/dash/manifest/DashManifest.dynamic Z
      // 0e9: ifeq 0fe
      // 0ec: aload 11
      // 0ee: astore 9
      // 0f0: iload 8
      // 0f2: ifeq 0fe
      // 0f5: aload 0
      // 0f6: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.playerEmsgHandler Lcom/google/android/exoplayer2/source/dash/PlayerEmsgHandler;
      // 0f9: invokevirtual com/google/android/exoplayer2/source/dash/PlayerEmsgHandler.newPlayerTrackEmsgHandler ()Lcom/google/android/exoplayer2/source/dash/PlayerEmsgHandler$PlayerTrackEmsgHandler;
      // 0fc: astore 9
      // 0fe: aload 0
      // 0ff: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.chunkSourceFactory Lcom/google/android/exoplayer2/source/dash/DashChunkSource$Factory;
      // 102: aload 0
      // 103: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.manifestLoaderErrorThrower Lcom/google/android/exoplayer2/upstream/LoaderErrorThrower;
      // 106: aload 0
      // 107: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.manifest Lcom/google/android/exoplayer2/source/dash/manifest/DashManifest;
      // 10a: aload 0
      // 10b: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.baseUrlExclusionList Lcom/google/android/exoplayer2/source/dash/BaseUrlExclusionList;
      // 10e: aload 0
      // 10f: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.periodIndex I
      // 112: aload 1
      // 113: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod$TrackGroupInfo.adaptationSetIndices [I
      // 116: aload 2
      // 117: aload 1
      // 118: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod$TrackGroupInfo.trackType I
      // 11b: aload 0
      // 11c: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.elapsedRealtimeOffsetMs J
      // 11f: iload 8
      // 121: aload 14
      // 123: aload 9
      // 125: aload 0
      // 126: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.transferListener Lcom/google/android/exoplayer2/upstream/TransferListener;
      // 129: aload 0
      // 12a: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.playerId Lcom/google/android/exoplayer2/analytics/PlayerId;
      // 12d: invokeinterface com/google/android/exoplayer2/source/dash/DashChunkSource$Factory.createDashChunkSource (Lcom/google/android/exoplayer2/upstream/LoaderErrorThrower;Lcom/google/android/exoplayer2/source/dash/manifest/DashManifest;Lcom/google/android/exoplayer2/source/dash/BaseUrlExclusionList;I[ILcom/google/android/exoplayer2/trackselection/ExoTrackSelection;IJZLjava/util/List;Lcom/google/android/exoplayer2/source/dash/PlayerEmsgHandler$PlayerTrackEmsgHandler;Lcom/google/android/exoplayer2/upstream/TransferListener;Lcom/google/android/exoplayer2/analytics/PlayerId;)Lcom/google/android/exoplayer2/source/dash/DashChunkSource; 15
      // 132: astore 2
      // 133: new com/google/android/exoplayer2/source/chunk/ChunkSampleStream
      // 136: dup
      // 137: aload 1
      // 138: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod$TrackGroupInfo.trackType I
      // 13b: aload 13
      // 13d: aload 12
      // 13f: aload 2
      // 140: aload 0
      // 141: aload 0
      // 142: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.allocator Lcom/google/android/exoplayer2/upstream/Allocator;
      // 145: lload 3
      // 146: aload 0
      // 147: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.drmSessionManager Lcom/google/android/exoplayer2/drm/DrmSessionManager;
      // 14a: aload 0
      // 14b: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.drmEventDispatcher Lcom/google/android/exoplayer2/drm/DrmSessionEventListener$EventDispatcher;
      // 14e: aload 0
      // 14f: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.loadErrorHandlingPolicy Lcom/google/android/exoplayer2/upstream/LoadErrorHandlingPolicy;
      // 152: aload 0
      // 153: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.mediaSourceEventDispatcher Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;
      // 156: invokespecial com/google/android/exoplayer2/source/chunk/ChunkSampleStream.<init> (I[I[Lcom/google/android/exoplayer2/Format;Lcom/google/android/exoplayer2/source/chunk/ChunkSource;Lcom/google/android/exoplayer2/source/SequenceableLoader$Callback;Lcom/google/android/exoplayer2/upstream/Allocator;JLcom/google/android/exoplayer2/drm/DrmSessionManager;Lcom/google/android/exoplayer2/drm/DrmSessionEventListener$EventDispatcher;Lcom/google/android/exoplayer2/upstream/LoadErrorHandlingPolicy;Lcom/google/android/exoplayer2/source/MediaSourceEventListener$EventDispatcher;)V
      // 159: astore 1
      // 15a: aload 0
      // 15b: monitorenter
      // 15c: aload 0
      // 15d: getfield com/google/android/exoplayer2/source/dash/DashMediaPeriod.trackEmsgHandlerBySampleStream Ljava/util/IdentityHashMap;
      // 160: aload 1
      // 161: aload 9
      // 163: invokevirtual java/util/IdentityHashMap.put (Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
      // 166: pop
      // 167: aload 0
      // 168: monitorexit
      // 169: aload 1
      // 16a: areturn
      // 16b: astore 1
      // 16c: aload 0
      // 16d: monitorexit
      // 16e: aload 1
      // 16f: athrow
   }

   private static Pair<TrackGroupArray, DashMediaPeriod.TrackGroupInfo[]> buildTrackGroups(
      DrmSessionManager var0, List<AdaptationSet> var1, List<EventStream> var2
   ) {
      int[][] var5 = getGroupedAdaptationSetIndices(var1);
      int var4 = var5.length;
      boolean[] var7 = new boolean[var4];
      Format[][] var6 = new Format[var4][];
      int var3 = identifyEmbeddedTracks(var4, var1, var5, var7, var6) + var4 + var2.size();
      TrackGroup[] var8 = new TrackGroup[var3];
      DashMediaPeriod.TrackGroupInfo[] var9 = new DashMediaPeriod.TrackGroupInfo[var3];
      buildManifestEventTrackGroupInfos(var2, var8, var9, buildPrimaryAndEmbeddedTrackGroupInfos(var0, var1, var5, var4, var7, var6, var8, var9));
      return Pair.create(new TrackGroupArray(var8), var9);
   }

   private static Descriptor findAdaptationSetSwitchingProperty(List<Descriptor> var0) {
      return findDescriptor(var0, "urn:mpeg:dash:adaptation-set-switching:2016");
   }

   private static Descriptor findDescriptor(List<Descriptor> var0, String var1) {
      for (int var2 = 0; var2 < var0.size(); var2++) {
         Descriptor var3 = (Descriptor)var0.get(var2);
         if (var1.equals(var3.schemeIdUri)) {
            return var3;
         }
      }

      return null;
   }

   private static Descriptor findTrickPlayProperty(List<Descriptor> var0) {
      return findDescriptor(var0, "http://dashif.org/guidelines/trickmode");
   }

   private static Format[] getClosedCaptionTrackFormats(List<AdaptationSet> var0, int[] var1) {
      for (int var3 : var1) {
         AdaptationSet var6 = (AdaptationSet)var0.get(var3);
         List var7 = ((AdaptationSet)var0.get(var3)).accessibilityDescriptors;

         for (int var16 = 0; var16 < var7.size(); var16++) {
            Descriptor var5 = (Descriptor)var7.get(var16);
            if ("urn:scte:dash:cc:cea-608:2015".equals(var5.schemeIdUri)) {
               Format.Builder var10 = new Format.Builder().setSampleMimeType("application/cea-608");
               int var15 = var6.id;
               StringBuilder var13 = new StringBuilder(18);
               var13.append(var15);
               var13.append(":cea608");
               Format var11 = var10.setId(var13.toString()).build();
               return parseClosedCaptionDescriptor(var5, CEA608_SERVICE_DESCRIPTOR_REGEX, var11);
            }

            if ("urn:scte:dash:cc:cea-708:2015".equals(var5.schemeIdUri)) {
               Format.Builder var8 = new Format.Builder().setSampleMimeType("application/cea-708");
               int var14 = var6.id;
               StringBuilder var12 = new StringBuilder(18);
               var12.append(var14);
               var12.append(":cea708");
               Format var9 = var8.setId(var12.toString()).build();
               return parseClosedCaptionDescriptor(var5, CEA708_SERVICE_DESCRIPTOR_REGEX, var9);
            }
         }
      }

      return new Format[0];
   }

   private static int[][] getGroupedAdaptationSetIndices(List<AdaptationSet> var0) {
      int var6 = var0.size();
      SparseIntArray var12 = new SparseIntArray(var6);
      ArrayList var11 = new ArrayList(var6);
      SparseArray var13 = new SparseArray(var6);
      byte var5 = 0;

      for (int var1 = 0; var1 < var6; var1++) {
         var12.put(((AdaptationSet)var0.get(var1)).id, var1);
         ArrayList var9 = new ArrayList();
         var9.add(var1);
         var11.add(var9);
         var13.put(var1, var9);
      }

      for (int var2 = 0; var2 < var6; var2++) {
         AdaptationSet var14 = (AdaptationSet)var0.get(var2);
         Descriptor var10 = findTrickPlayProperty(var14.essentialProperties);
         Descriptor var20 = var10;
         if (var10 == null) {
            var20 = findTrickPlayProperty(var14.supplementalProperties);
         }

         int var16;
         label54: {
            if (var20 != null) {
               var16 = var12.get(Integer.parseInt(var20.value), -1);
               if (var16 != -1) {
                  break label54;
               }
            }

            var16 = var2;
         }

         int var4 = var16;
         if (var16 == var2) {
            var20 = findAdaptationSetSwitchingProperty(var14.supplementalProperties);
            var4 = var16;
            if (var20 != null) {
               String[] var22 = Util.split(var20.value, ",");
               int var7 = var22.length;
               int var3 = 0;

               while (true) {
                  var4 = var16;
                  if (var3 >= var7) {
                     break;
                  }

                  int var8 = var12.get(Integer.parseInt(var22[var3]), -1);
                  var4 = var16;
                  if (var8 != -1) {
                     var4 = Math.min(var16, var8);
                  }

                  var3++;
                  var16 = var4;
               }
            }
         }

         if (var4 != var2) {
            List var23 = (List)var13.get(var2);
            List var24 = (List)var13.get(var4);
            var24.addAll(var23);
            var13.put(var2, var24);
            var11.remove(var23);
         }
      }

      int var18 = var11.size();
      int[][] var15 = new int[var18][];

      for (int var17 = var5; var17 < var18; var17++) {
         var15[var17] = Ints.toArray((Collection)var11.get(var17));
         Arrays.sort(var15[var17]);
      }

      return var15;
   }

   private int getPrimaryStreamIndex(int var1, int[] var2) {
      var1 = var2[var1];
      if (var1 == -1) {
         return -1;
      } else {
         int var3 = this.trackGroupInfos[var1].primaryTrackGroupIndex;

         for (int var6 = 0; var6 < var2.length; var6++) {
            int var4 = var2[var6];
            if (var4 == var3 && this.trackGroupInfos[var4].trackGroupCategory == 0) {
               return var6;
            }
         }

         return -1;
      }
   }

   private int[] getStreamIndexToTrackGroupIndex(ExoTrackSelection[] var1) {
      int[] var3 = new int[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         if (var1[var2] != null) {
            var3[var2] = this.trackGroups.indexOf(var1[var2].getTrackGroup());
         } else {
            var3[var2] = -1;
         }
      }

      return var3;
   }

   private static boolean hasEventMessageTrack(List<AdaptationSet> var0, int[] var1) {
      int var4 = var1.length;

      for (int var2 = 0; var2 < var4; var2++) {
         List var5 = ((AdaptationSet)var0.get(var1[var2])).representations;

         for (int var3 = 0; var3 < var5.size(); var3++) {
            if (!((Representation)var5.get(var3)).inbandEventStreams.isEmpty()) {
               return true;
            }
         }
      }

      return false;
   }

   private static int identifyEmbeddedTracks(int var0, List<AdaptationSet> var1, int[][] var2, boolean[] var3, Format[][] var4) {
      int var7 = 0;

      int var5;
      for (var5 = 0; var7 < var0; var7++) {
         int var6 = var5;
         if (hasEventMessageTrack(var1, var2[var7])) {
            var3[var7] = true;
            var6 = var5 + 1;
         }

         var4[var7] = getClosedCaptionTrackFormats(var1, var2[var7]);
         var5 = var6;
         if (var4[var7].length != 0) {
            var5 = var6 + 1;
         }
      }

      return var5;
   }

   private static ChunkSampleStream<DashChunkSource>[] newSampleStreamArray(int var0) {
      return new ChunkSampleStream[var0];
   }

   private static Format[] parseClosedCaptionDescriptor(Descriptor var0, Pattern var1, Format var2) {
      String var10 = var0.value;
      if (var10 == null) {
         return new Format[]{var2};
      } else {
         String[] var9 = Util.split(var10, ";");
         Format[] var7 = new Format[var9.length];

         for (int var3 = 0; var3 < var9.length; var3++) {
            Matcher var11 = var1.matcher(var9[var3]);
            if (!var11.matches()) {
               return new Format[]{var2};
            }

            int var4 = Integer.parseInt(var11.group(1));
            Format.Builder var5 = var2.buildUpon();
            String var8 = var2.id;
            StringBuilder var6 = new StringBuilder(String.valueOf(var8).length() + 12);
            var6.append(var8);
            var6.append(":");
            var6.append(var4);
            var7[var3] = var5.setId(var6.toString()).setAccessibilityChannel(var4).setLanguage(var11.group(2)).build();
         }

         return var7;
      }
   }

   private void releaseDisabledStreams(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3) {
      for (int var4 = 0; var4 < var1.length; var4++) {
         if (var1[var4] == null || !var2[var4]) {
            if (var3[var4] instanceof ChunkSampleStream) {
               ((ChunkSampleStream)var3[var4]).release(this);
            } else if (var3[var4] instanceof ChunkSampleStream.EmbeddedSampleStream) {
               ((ChunkSampleStream.EmbeddedSampleStream)var3[var4]).release();
            }

            var3[var4] = null;
         }
      }
   }

   private void releaseOrphanEmbeddedStreams(ExoTrackSelection[] var1, SampleStream[] var2, int[] var3) {
      for (int var4 = 0; var4 < var1.length; var4++) {
         if (var2[var4] instanceof EmptySampleStream || var2[var4] instanceof ChunkSampleStream.EmbeddedSampleStream) {
            int var5 = this.getPrimaryStreamIndex(var4, var3);
            boolean var6;
            if (var5 == -1) {
               var6 = var2[var4] instanceof EmptySampleStream;
            } else if (var2[var4] instanceof ChunkSampleStream.EmbeddedSampleStream
               && ((ChunkSampleStream.EmbeddedSampleStream)var2[var4]).parent == var2[var5]) {
               var6 = true;
            } else {
               var6 = false;
            }

            if (!var6) {
               if (var2[var4] instanceof ChunkSampleStream.EmbeddedSampleStream) {
                  ((ChunkSampleStream.EmbeddedSampleStream)var2[var4]).release();
               }

               var2[var4] = null;
            }
         }
      }
   }

   private void selectNewStreams(ExoTrackSelection[] var1, SampleStream[] var2, boolean[] var3, long var4, int[] var6) {
      byte var9 = 0;
      int var8 = 0;

      while (true) {
         int var7 = var9;
         if (var8 >= var1.length) {
            for (; var7 < var1.length; var7++) {
               if (var2[var7] == null && var1[var7] != null) {
                  var8 = var6[var7];
                  DashMediaPeriod.TrackGroupInfo var12 = this.trackGroupInfos[var8];
                  if (var12.trackGroupCategory == 1) {
                     var8 = this.getPrimaryStreamIndex(var7, var6);
                     if (var8 == -1) {
                        var2[var7] = new EmptySampleStream();
                     } else {
                        var2[var7] = ((ChunkSampleStream)var2[var8]).selectEmbeddedTrack(var4, var12.trackType);
                     }
                  }
               }
            }

            return;
         }

         ExoTrackSelection var10 = var1[var8];
         if (var10 != null) {
            if (var2[var8] == null) {
               var3[var8] = true;
               var7 = var6[var8];
               DashMediaPeriod.TrackGroupInfo var11 = this.trackGroupInfos[var7];
               if (var11.trackGroupCategory == 0) {
                  var2[var8] = this.buildSampleStream(var11, var10, var4);
               } else if (var11.trackGroupCategory == 2) {
                  var2[var8] = new EventSampleStream(
                     this.eventStreams.get(var11.eventStreamGroupIndex), var10.getTrackGroup().getFormat(0), this.manifest.dynamic
                  );
               }
            } else if (var2[var8] instanceof ChunkSampleStream) {
               ((DashChunkSource)((ChunkSampleStream)var2[var8]).getChunkSource()).updateTrackSelection(var10);
            }
         }

         var8++;
      }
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
      List var9 = this.manifest.getPeriod(this.periodIndex).adaptationSets;
      ArrayList var10 = new ArrayList();

      for (ExoTrackSelection var14 : var1) {
         int var2 = this.trackGroups.indexOf(var14.getTrackGroup());
         DashMediaPeriod.TrackGroupInfo var12 = this.trackGroupInfos[var2];
         if (var12.trackGroupCategory == 0) {
            int[] var19 = var12.adaptationSetIndices;
            int var7 = var14.length();
            int[] var13 = new int[var7];
            byte var5 = 0;

            for (int var15 = 0; var15 < var14.length(); var15++) {
               var13[var15] = var14.getIndexInTrackGroup(var15);
            }

            Arrays.sort(var13);
            int var6 = ((AdaptationSet)var9.get(var19[0])).representations.size();
            int var4 = 0;
            int var3 = 0;
            var2 = var5;

            for (int var17 = var6; var2 < var7; var2++) {
               int var8 = var13[var2];

               while (true) {
                  var6 = var3 + var17;
                  if (var8 < var6) {
                     var10.add(new StreamKey(this.periodIndex, var19[var4], var8 - var3));
                     break;
                  }

                  var17 = ((AdaptationSet)var9.get(var19[++var4])).representations.size();
                  var3 = var6;
               }
            }
         }
      }

      return var10;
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

   public void onContinueLoadingRequested(ChunkSampleStream<DashChunkSource> var1) {
      this.callback.onContinueLoadingRequested(this);
   }

   // $VF: Inserted dummy exception handlers to handle obfuscated exceptions
   // $VF: Could not inline inconsistent finally blocks
   // $VF: Could not create synchronized statement, marking monitor enters and exits
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onSampleStreamReleased(ChunkSampleStream<DashChunkSource> var1) {
      synchronized (this){} // $VF: monitorenter 

      label55: {
         Throwable var10000;
         label59: {
            try {
               var8 = this.trackEmsgHandlerBySampleStream.remove(var1);
            } catch (Throwable var7) {
               var10000 = var7;
               boolean var10001 = false;
               break label59;
            }

            if (var8 == null) {
               break label55;
            }

            label50:
            try {
               var8.release();
               break label55;
            } catch (Throwable var6) {
               var10000 = var6;
               boolean var10 = false;
               break label50;
            }
         }

         Throwable var9 = var10000;
         // $VF: monitorexit
         throw var9;
      }

      // $VF: monitorexit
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
      this.playerEmsgHandler.release();
      ChunkSampleStream[] var3 = this.sampleStreams;
      int var2 = var3.length;

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1].release(this);
      }

      this.callback = null;
   }

   @Override
   public long seekToUs(long var1) {
      ChunkSampleStream[] var6 = this.sampleStreams;
      int var5 = var6.length;
      byte var4 = 0;

      for (int var3 = 0; var3 < var5; var3++) {
         var6[var3].seekToUs(var1);
      }

      EventSampleStream[] var9 = this.eventSampleStreams;
      var5 = var9.length;

      for (int var7 = var4; var7 < var5; var7++) {
         var9[var7].seekToUs(var1);
      }

      return var1;
   }

   @Override
   public long selectTracks(ExoTrackSelection[] var1, boolean[] var2, SampleStream[] var3, boolean[] var4, long var5) {
      int[] var9 = this.getStreamIndexToTrackGroupIndex(var1);
      this.releaseDisabledStreams(var1, var2, var3);
      this.releaseOrphanEmbeddedStreams(var1, var3, var9);
      this.selectNewStreams(var1, var3, var4, var5, var9);
      ArrayList var11 = new ArrayList();
      ArrayList var10 = new ArrayList();

      for (SampleStream var14 : var3) {
         if (var14 instanceof ChunkSampleStream) {
            var11.add((ChunkSampleStream)var14);
         } else if (var14 instanceof EventSampleStream) {
            var10.add((EventSampleStream)var14);
         }
      }

      ChunkSampleStream[] var13 = newSampleStreamArray(var11.size());
      this.sampleStreams = var13;
      var11.toArray(var13);
      EventSampleStream[] var12 = new EventSampleStream[var10.size()];
      this.eventSampleStreams = var12;
      var10.toArray(var12);
      this.compositeSequenceableLoader = this.compositeSequenceableLoaderFactory.createCompositeSequenceableLoader(this.sampleStreams);
      return var5;
   }

   public void updateManifest(DashManifest var1, int var2) {
      this.manifest = var1;
      this.periodIndex = var2;
      this.playerEmsgHandler.updateManifest(var1);
      ChunkSampleStream[] var7 = this.sampleStreams;
      if (var7 != null) {
         int var4 = var7.length;

         for (int var3 = 0; var3 < var4; var3++) {
            ((DashChunkSource)var7[var3].getChunkSource()).updateManifest(var1, var2);
         }

         this.callback.onContinueLoadingRequested(this);
      }

      this.eventStreams = var1.getPeriod(var2).eventStreams;

      for (EventSampleStream var8 : this.eventSampleStreams) {
         for (EventStream var13 : this.eventStreams) {
            if (var13.id().equals(var8.eventStreamId())) {
               int var5 = var1.getPeriodCount();
               boolean var6 = true;
               if (!var1.dynamic || var2 != var5 - 1) {
                  var6 = false;
               }

               var8.updateEventStream(var13, var6);
               break;
            }
         }
      }
   }

   private static final class TrackGroupInfo {
      private static final int CATEGORY_EMBEDDED = 1;
      private static final int CATEGORY_MANIFEST_EVENTS = 2;
      private static final int CATEGORY_PRIMARY = 0;
      public final int[] adaptationSetIndices;
      public final int embeddedClosedCaptionTrackGroupIndex;
      public final int embeddedEventMessageTrackGroupIndex;
      public final int eventStreamGroupIndex;
      public final int primaryTrackGroupIndex;
      public final int trackGroupCategory;
      public final int trackType;

      private TrackGroupInfo(int var1, int var2, int[] var3, int var4, int var5, int var6, int var7) {
         this.trackType = var1;
         this.adaptationSetIndices = var3;
         this.trackGroupCategory = var2;
         this.primaryTrackGroupIndex = var4;
         this.embeddedEventMessageTrackGroupIndex = var5;
         this.embeddedClosedCaptionTrackGroupIndex = var6;
         this.eventStreamGroupIndex = var7;
      }

      public static DashMediaPeriod.TrackGroupInfo embeddedClosedCaptionTrack(int[] var0, int var1) {
         return new DashMediaPeriod.TrackGroupInfo(3, 1, var0, var1, -1, -1, -1);
      }

      public static DashMediaPeriod.TrackGroupInfo embeddedEmsgTrack(int[] var0, int var1) {
         return new DashMediaPeriod.TrackGroupInfo(5, 1, var0, var1, -1, -1, -1);
      }

      public static DashMediaPeriod.TrackGroupInfo mpdEventTrack(int var0) {
         return new DashMediaPeriod.TrackGroupInfo(5, 2, new int[0], -1, -1, -1, var0);
      }

      public static DashMediaPeriod.TrackGroupInfo primaryTrack(int var0, int[] var1, int var2, int var3, int var4) {
         return new DashMediaPeriod.TrackGroupInfo(var0, 0, var1, var2, var3, var4, -1);
      }

      @Documented
      @Retention(RetentionPolicy.SOURCE)
      @Target({ElementType.TYPE_USE})
      public @interface TrackGroupCategory {
      }
   }
}
