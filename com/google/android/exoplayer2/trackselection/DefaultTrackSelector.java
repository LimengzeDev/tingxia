package com.google.android.exoplayer2.trackselection;

import android.content.Context;
import android.graphics.Point;
import android.os.Bundle;
import android.text.TextUtils;
import android.util.Pair;
import android.util.SparseArray;
import android.util.SparseBooleanArray;
import com.google.android.exoplayer2.Bundleable;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.Bundleable.Creator;
import com.google.android.exoplayer2.RendererCapabilities.-CC;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.BundleableUtil;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ComparisonChain;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Ordering;
import com.google.common.primitives.Ints;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import java.util.concurrent.atomic.AtomicReference;

public class DefaultTrackSelector extends MappingTrackSelector {
   private static final Ordering<Integer> FORMAT_VALUE_ORDERING = Ordering.from(DefaultTrackSelector$$ExternalSyntheticLambda3.INSTANCE);
   private static final float FRACTION_TO_CONSIDER_FULLSCREEN = 0.98F;
   private static final Ordering<Integer> NO_ORDER = Ordering.from(DefaultTrackSelector$$ExternalSyntheticLambda4.INSTANCE);
   protected static final int SELECTION_ELIGIBILITY_ADAPTIVE = 2;
   protected static final int SELECTION_ELIGIBILITY_FIXED = 1;
   protected static final int SELECTION_ELIGIBILITY_NO = 0;
   private final AtomicReference<DefaultTrackSelector.Parameters> parametersReference;
   private final com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory trackSelectionFactory;

   @Deprecated
   public DefaultTrackSelector() {
      this(DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_CONTEXT, new AdaptiveTrackSelection.Factory());
   }

   public DefaultTrackSelector(Context var1) {
      this(var1, new AdaptiveTrackSelection.Factory());
   }

   public DefaultTrackSelector(Context var1, com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory var2) {
      this(DefaultTrackSelector.Parameters.getDefaults(var1), var2);
   }

   public DefaultTrackSelector(DefaultTrackSelector.Parameters var1, com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory var2) {
      this.trackSelectionFactory = var2;
      this.parametersReference = new AtomicReference<>(var1);
   }

   @Deprecated
   public DefaultTrackSelector(com.google.android.exoplayer2.trackselection.ExoTrackSelection.Factory var1) {
      this(DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_CONTEXT, var1);
   }

   private void applyTrackTypeOverride(
      MappingTrackSelector.MappedTrackInfo var1, ExoTrackSelection$Definition[] var2, int var3, TrackSelectionOverrides.TrackSelectionOverride var4, int var5
   ) {
      for (int var6 = 0; var6 < var2.length; var6++) {
         if (var5 == var6) {
            var2[var6] = new ExoTrackSelection$Definition(var4.trackGroup, Ints.toArray(var4.trackIndices));
         } else if (var1.getRendererType(var6) == var3) {
            var2[var6] = null;
         }
      }
   }

   private SparseArray<Pair<TrackSelectionOverrides.TrackSelectionOverride, Integer>> getApplicableOverrides(
      MappingTrackSelector.MappedTrackInfo var1, DefaultTrackSelector.Parameters var2
   ) {
      SparseArray var7 = new SparseArray();
      int var6 = var1.getRendererCount();
      byte var5 = 0;

      for (int var3 = 0; var3 < var6; var3++) {
         TrackGroupArray var8 = var1.getTrackGroups(var3);

         for (int var4 = 0; var4 < var8.length; var4++) {
            this.maybeUpdateApplicableOverrides(var7, var2.trackSelectionOverrides.getOverride(var8.get(var4)), var3);
         }
      }

      TrackGroupArray var9 = var1.getUnmappedTrackGroups();

      for (int var10 = var5; var10 < var9.length; var10++) {
         this.maybeUpdateApplicableOverrides(var7, var2.trackSelectionOverrides.getOverride(var9.get(var10)), -1);
      }

      return var7;
   }

   protected static int getFormatLanguageScore(Format var0, String var1, boolean var2) {
      if (!TextUtils.isEmpty(var1) && var1.equals(var0.language)) {
         return 4;
      } else {
         var1 = normalizeUndeterminedLanguageToNull(var1);
         String var5 = normalizeUndeterminedLanguageToNull(var0.language);
         byte var4 = 0;
         if (var5 == null || var1 == null) {
            byte var3 = var4;
            if (var2) {
               var3 = var4;
               if (var5 == null) {
                  var3 = 1;
               }
            }

            return var3;
         } else if (!var5.startsWith(var1) && !var1.startsWith(var5)) {
            return Util.splitAtFirst(var5, "-")[0].equals(Util.splitAtFirst(var1, "-")[0]) ? 2 : 0;
         } else {
            return 3;
         }
      }
   }

   private ExoTrackSelection$Definition getLegacyRendererOverride(MappingTrackSelector.MappedTrackInfo var1, DefaultTrackSelector.Parameters var2, int var3) {
      TrackGroupArray var4 = var1.getTrackGroups(var3);
      DefaultTrackSelector.SelectionOverride var5 = var2.getSelectionOverride(var3, var4);
      return var5 == null ? null : new ExoTrackSelection$Definition(var4.get(var5.groupIndex), var5.tracks, var5.type);
   }

   private static int getMaxVideoPixelsToRetainForViewport(TrackGroup var0, int var1, int var2, boolean var3) {
      int var4 = Integer.MAX_VALUE;
      int var6 = var4;
      if (var1 != Integer.MAX_VALUE) {
         if (var2 == Integer.MAX_VALUE) {
            var6 = var4;
         } else {
            int var5 = 0;

            while (true) {
               var6 = var4;
               if (var5 >= var0.length) {
                  break;
               }

               Format var9 = var0.getFormat(var5);
               var6 = var4;
               if (var9.width > 0) {
                  var6 = var4;
                  if (var9.height > 0) {
                     Point var8 = getMaxVideoSizeInViewport(var3, var1, var2, var9.width, var9.height);
                     int var7 = var9.width * var9.height;
                     var6 = var4;
                     if (var9.width >= (int)((float)var8.x * 0.98F)) {
                        var6 = var4;
                        if (var9.height >= (int)((float)var8.y * 0.98F)) {
                           var6 = var4;
                           if (var7 < var4) {
                              var6 = var7;
                           }
                        }
                     }
                  }
               }

               var5++;
               var4 = var6;
            }
         }
      }

      return var6;
   }

   private static Point getMaxVideoSizeInViewport(boolean var0, int var1, int var2, int var3, int var4) {
      label26: {
         if (var0) {
            boolean var6 = true;
            boolean var5;
            if (var3 > var4) {
               var5 = true;
            } else {
               var5 = false;
            }

            if (var1 <= var2) {
               var6 = false;
            }

            if (var5 != var6) {
               break label26;
            }
         }

         int var7 = var1;
         var1 = var2;
         var2 = var7;
      }

      int var8 = var3 * var1;
      int var9 = var4 * var2;
      return var8 >= var9 ? new Point(var2, Util.ceilDivide(var9, var3)) : new Point(Util.ceilDivide(var8, var4), var1);
   }

   private static int getRoleFlagMatchScore(int var0, int var1) {
      return var0 != 0 && var0 == var1 ? Integer.MAX_VALUE : Integer.bitCount(var0 & var1);
   }

   private static int getVideoCodecPreferenceScore(String var0) {
      if (var0 == null) {
         return 0;
      } else {
         var0.hashCode();
         switch (var0) {
            case "video/av01":
               return 4;
            case "video/hevc":
               return 3;
            case "video/avc":
               return 1;
            case "video/x-vnd.on2.vp9":
               return 2;
            default:
               return 0;
         }
      }
   }

   private boolean hasLegacyRendererOverride(MappingTrackSelector.MappedTrackInfo var1, DefaultTrackSelector.Parameters var2, int var3) {
      return var2.hasSelectionOverride(var3, var1.getTrackGroups(var3));
   }

   private boolean isRendererDisabled(MappingTrackSelector.MappedTrackInfo var1, DefaultTrackSelector.Parameters var2, int var3) {
      int var4 = var1.getRendererType(var3);
      boolean var5;
      if (!var2.getRendererDisabled(var3) && !var2.disabledTrackTypes.contains(Integer.valueOf(var4))) {
         var5 = false;
      } else {
         var5 = true;
      }

      return var5;
   }

   protected static boolean isSupported(int var0, boolean var1) {
      var0 = -CC.getFormatSupport(var0);
      if (var0 == 4 || var1 && var0 == 3) {
         var1 = true;
      } else {
         var1 = false;
      }

      return var1;
   }

   private static void maybeConfigureRenderersForTunneling(
      MappingTrackSelector.MappedTrackInfo var0, int[][][] var1, RendererConfiguration[] var2, ExoTrackSelection[] var3
   ) {
      boolean var9 = false;
      int var4 = 0;
      int var6 = -1;
      int var5 = -1;

      while (true) {
         if (var4 >= var0.getRendererCount()) {
            var13 = true;
            break;
         }

         label45: {
            int var7;
            int var8;
            label44: {
               int var10 = var0.getRendererType(var4);
               ExoTrackSelection var11 = var3[var4];
               if (var10 != 1) {
                  var7 = var6;
                  var8 = var5;
                  if (var10 != 2) {
                     break label44;
                  }
               }

               var7 = var6;
               var8 = var5;
               if (var11 != null) {
                  var7 = var6;
                  var8 = var5;
                  if (rendererSupportsTunneling(var1[var4], var0.getTrackGroups(var4), var11)) {
                     if (var10 == 1) {
                        if (var5 != -1) {
                           break label45;
                        }

                        var8 = var4;
                        var7 = var6;
                     } else {
                        if (var6 != -1) {
                           break label45;
                        }

                        var7 = var4;
                        var8 = var5;
                     }
                  }
               }
            }

            var4++;
            var6 = var7;
            var5 = var8;
            continue;
         }

         var13 = false;
         break;
      }

      boolean var14 = var9;
      if (var5 != -1) {
         var14 = var9;
         if (var6 != -1) {
            var14 = true;
         }
      }

      if (var13 & var14) {
         RendererConfiguration var12 = new RendererConfiguration(true);
         var2[var5] = var12;
         var2[var6] = var12;
      }
   }

   private void maybeUpdateApplicableOverrides(
      SparseArray<Pair<TrackSelectionOverrides.TrackSelectionOverride, Integer>> var1, TrackSelectionOverrides.TrackSelectionOverride var2, int var3
   ) {
      if (var2 != null) {
         int var4 = var2.getTrackType();
         Pair var5 = (Pair)var1.get(var4);
         if (var5 == null || ((TrackSelectionOverrides.TrackSelectionOverride)var5.first).trackIndices.isEmpty()) {
            var1.put(var4, Pair.create(var2, var3));
         }
      }
   }

   protected static String normalizeUndeterminedLanguageToNull(String var0) {
      return !TextUtils.isEmpty(var0) && !TextUtils.equals(var0, "und") ? var0 : null;
   }

   private static boolean rendererSupportsTunneling(int[][] var0, TrackGroupArray var1, ExoTrackSelection var2) {
      if (var2 == null) {
         return false;
      } else {
         int var4 = var1.indexOf(var2.getTrackGroup());

         for (int var3 = 0; var3 < var2.length(); var3++) {
            if (-CC.getTunnelingSupport(var0[var4][var2.getIndexInTrackGroup(var3)]) != 32) {
               return false;
            }
         }

         return true;
      }
   }

   private <T extends DefaultTrackSelector.TrackInfo<T>> Pair<ExoTrackSelection$Definition, Integer> selectTracksForType(
      int var1, MappingTrackSelector.MappedTrackInfo var2, int[][][] var3, DefaultTrackSelector.TrackInfo.Factory<T> var4, Comparator<List<T>> var5
   ) {
      ArrayList var12 = new ArrayList();
      int var6 = var2.getRendererCount();
      int var8 = 0;

      while (var8 < var6) {
         int var7 = var6;
         if (var1 == var2.getRendererType(var8)) {
            TrackGroupArray var16 = var2.getTrackGroups(var8);
            int var9 = 0;

            while (true) {
               var7 = var6;
               if (var9 >= var16.length) {
                  break;
               }

               TrackGroup var13 = var16.get(var9);
               List var15 = var4.create(var8, var13, var3[var8][var9]);
               boolean[] var14 = new boolean[var13.length];

               for (int var23 = 0; var23 < var13.length; var23++) {
                  DefaultTrackSelector.TrackInfo var17 = (DefaultTrackSelector.TrackInfo)var15.get(var23);
                  int var10 = var17.getSelectionEligibility();
                  if (!var14[var23] && var10 != 0) {
                     Object var11;
                     if (var10 == 1) {
                        var11 = ImmutableList.of(var17);
                     } else {
                        var11 = new ArrayList();
                        var11.add(var17);

                        for (int var24 = var23 + 1; var24 < var13.length; var24++) {
                           DefaultTrackSelector.TrackInfo var18 = (DefaultTrackSelector.TrackInfo)var15.get(var24);
                           if (var18.getSelectionEligibility() == 2 && var17.isCompatibleForAdaptationWith((T)var18)) {
                              var11.add(var18);
                              var14[var24] = true;
                           }
                        }
                     }

                     var12.add(var11);
                  }
               }

               var9++;
            }
         }

         var8++;
         var6 = var7;
      }

      if (var12.isEmpty()) {
         return null;
      } else {
         List var21 = Collections.max(var12, var5);
         int[] var20 = new int[var21.size()];

         for (int var19 = 0; var19 < var21.size(); var19++) {
            var20[var19] = ((DefaultTrackSelector.TrackInfo)var21.get(var19)).trackIndex;
         }

         DefaultTrackSelector.TrackInfo var22 = (DefaultTrackSelector.TrackInfo)var21.get(0);
         return Pair.create(new ExoTrackSelection$Definition(var22.trackGroup, var20), var22.rendererIndex);
      }
   }

   private void setParametersInternal(DefaultTrackSelector.Parameters var1) {
      Assertions.checkNotNull(var1);
      if (!this.parametersReference.getAndSet(var1).equals(var1)) {
         this.invalidate();
      }
   }

   public DefaultTrackSelector.ParametersBuilder buildUponParameters() {
      return this.getParameters().buildUpon();
   }

   public DefaultTrackSelector.Parameters getParameters() {
      return this.parametersReference.get();
   }

   @Override
   public boolean isSetParametersSupported() {
      return true;
   }

   protected ExoTrackSelection$Definition[] selectAllTracks(
      MappingTrackSelector.MappedTrackInfo var1, int[][][] var2, int[] var3, DefaultTrackSelector.Parameters var4
   ) throws ExoPlaybackException {
      int var7 = var1.getRendererCount();
      ExoTrackSelection$Definition[] var8 = new ExoTrackSelection$Definition[var7];
      Pair var9 = this.selectVideoTrack(var1, var2, var3, var4);
      if (var9 != null) {
         var8[(Integer)var9.second] = (ExoTrackSelection$Definition)var9.first;
      }

      Pair var10 = this.selectAudioTrack(var1, var2, var3, var4);
      if (var10 != null) {
         var8[(Integer)var10.second] = (ExoTrackSelection$Definition)var10.first;
      }

      int var6 = 0;
      String var11;
      if (var10 == null) {
         var11 = null;
      } else {
         var11 = ((ExoTrackSelection$Definition)var10.first).group.getFormat(((ExoTrackSelection$Definition)var10.first).tracks[0]).language;
      }

      Pair var12 = this.selectTextTrack(var1, var2, var4, var11);
      int var5 = var6;
      if (var12 != null) {
         var8[(Integer)var12.second] = (ExoTrackSelection$Definition)var12.first;
         var5 = var6;
      }

      for (; var5 < var7; var5++) {
         var6 = var1.getRendererType(var5);
         if (var6 != 2 && var6 != 1 && var6 != 3) {
            var8[var5] = this.selectOtherTrack(var6, var1.getTrackGroups(var5), var2[var5], var4);
         }
      }

      return var8;
   }

   protected Pair<ExoTrackSelection$Definition, Integer> selectAudioTrack(
      MappingTrackSelector.MappedTrackInfo var1, int[][][] var2, int[] var3, DefaultTrackSelector.Parameters var4
   ) throws ExoPlaybackException {
      boolean var7 = false;
      int var5 = 0;

      boolean var6;
      while (true) {
         var6 = var7;
         if (var5 >= var1.getRendererCount()) {
            break;
         }

         if (2 == var1.getRendererType(var5) && var1.getTrackGroups(var5).length > 0) {
            var6 = true;
            break;
         }

         var5++;
      }

      return this.selectTracksForType(
         1, var1, var2, new DefaultTrackSelector$$ExternalSyntheticLambda1(var4, var6), DefaultTrackSelector$$ExternalSyntheticLambda5.INSTANCE
      );
   }

   protected ExoTrackSelection$Definition selectOtherTrack(int var1, TrackGroupArray var2, int[][] var3, DefaultTrackSelector.Parameters var4) throws ExoPlaybackException {
      Object var12 = null;
      TrackGroup var11 = null;
      DefaultTrackSelector.OtherTrackScore var9 = null;
      int var5 = 0;

      int var6;
      for (var6 = 0; var5 < var2.length; var5++) {
         TrackGroup var13 = var2.get(var5);
         int[] var15 = var3[var5];
         var1 = 0;

         while (var1 < var13.length) {
            int var7;
            DefaultTrackSelector.OtherTrackScore var8;
            TrackGroup var10;
            var10 = var11;
            var7 = var6;
            var8 = var9;
            label29:
            if (isSupported(var15[var1], var4.exceedRendererCapabilitiesIfNecessary)) {
               DefaultTrackSelector.OtherTrackScore var14 = new DefaultTrackSelector.OtherTrackScore(var13.getFormat(var1), var15[var1]);
               if (var9 != null) {
                  var10 = var11;
                  var7 = var6;
                  var8 = var9;
                  if (var14.compareTo(var9) <= 0) {
                     break label29;
                  }
               }

               var10 = var13;
               var7 = var1;
               var8 = var14;
            }

            var1++;
            var11 = var10;
            var6 = var7;
            var9 = var8;
         }
      }

      ExoTrackSelection$Definition var17;
      if (var11 == null) {
         var17 = (ExoTrackSelection$Definition)var12;
      } else {
         var17 = new ExoTrackSelection$Definition(var11, var6);
      }

      return var17;
   }

   protected Pair<ExoTrackSelection$Definition, Integer> selectTextTrack(
      MappingTrackSelector.MappedTrackInfo var1, int[][][] var2, DefaultTrackSelector.Parameters var3, String var4
   ) throws ExoPlaybackException {
      return this.selectTracksForType(
         3, var1, var2, new DefaultTrackSelector$$ExternalSyntheticLambda0(var3, var4), DefaultTrackSelector$$ExternalSyntheticLambda6.INSTANCE
      );
   }

   @Override
   protected final Pair<RendererConfiguration[], ExoTrackSelection[]> selectTracks(
      MappingTrackSelector.MappedTrackInfo var1, int[][][] var2, int[] var3, MediaPeriodId var4, Timeline var5
   ) throws ExoPlaybackException {
      DefaultTrackSelector.Parameters var11 = this.parametersReference.get();
      int var9 = var1.getRendererCount();
      ExoTrackSelection$Definition[] var14 = this.selectAllTracks(var1, var2, var3, var11);
      SparseArray var12 = this.getApplicableOverrides(var1, var11);

      for (int var6 = 0; var6 < var12.size(); var6++) {
         Pair var13 = (Pair)var12.valueAt(var6);
         this.applyTrackTypeOverride(var1, var14, var12.keyAt(var6), (TrackSelectionOverrides.TrackSelectionOverride)var13.first, (Integer)var13.second);
      }

      for (int var18 = 0; var18 < var9; var18++) {
         if (this.hasLegacyRendererOverride(var1, var11, var18)) {
            var14[var18] = this.getLegacyRendererOverride(var1, var11, var18);
         }
      }

      for (int var19 = 0; var19 < var9; var19++) {
         if (this.isRendererDisabled(var1, var11, var19)) {
            var14[var19] = null;
         }
      }

      ExoTrackSelection[] var17 = this.trackSelectionFactory.createTrackSelections(var14, this.getBandwidthMeter(), var4, var5);
      RendererConfiguration[] var16 = new RendererConfiguration[var9];

      for (int var20 = 0; var20 < var9; var20++) {
         int var7 = var1.getRendererType(var20);
         boolean var10 = var11.getRendererDisabled(var20);
         boolean var8 = true;
         boolean var21;
         if (!var10 && !var11.disabledTrackTypes.contains(Integer.valueOf(var7))) {
            var21 = false;
         } else {
            var21 = true;
         }

         label51: {
            if (!var21) {
               var21 = var8;
               if (var1.getRendererType(var20) == -2) {
                  break label51;
               }

               if (var17[var20] != null) {
                  var21 = var8;
                  break label51;
               }
            }

            var21 = false;
         }

         RendererConfiguration var15;
         if (var21) {
            var15 = RendererConfiguration.DEFAULT;
         } else {
            var15 = null;
         }

         var16[var20] = var15;
      }

      if (var11.tunnelingEnabled) {
         maybeConfigureRenderersForTunneling(var1, var2, var16, var17);
      }

      return Pair.create(var16, var17);
   }

   protected Pair<ExoTrackSelection$Definition, Integer> selectVideoTrack(
      MappingTrackSelector.MappedTrackInfo var1, int[][][] var2, int[] var3, DefaultTrackSelector.Parameters var4
   ) throws ExoPlaybackException {
      return this.selectTracksForType(
         2, var1, var2, new DefaultTrackSelector$$ExternalSyntheticLambda2(var4, var3), DefaultTrackSelector$$ExternalSyntheticLambda7.INSTANCE
      );
   }

   public void setParameters(DefaultTrackSelector.ParametersBuilder var1) {
      this.setParametersInternal(var1.build());
   }

   @Override
   public void setParameters(TrackSelectionParameters var1) {
      if (var1 instanceof DefaultTrackSelector.Parameters) {
         this.setParametersInternal((DefaultTrackSelector.Parameters)var1);
      }

      this.setParametersInternal(new DefaultTrackSelector.ParametersBuilder(this.parametersReference.get()).set(var1).build());
   }

   private static final class AudioTrackInfo
      extends DefaultTrackSelector.TrackInfo<DefaultTrackSelector.AudioTrackInfo>
      implements Comparable<DefaultTrackSelector.AudioTrackInfo> {
      private final int bitrate;
      private final int channelCount;
      private final boolean hasMainOrNoRoleFlag;
      private final boolean isDefaultSelectionFlag;
      private final boolean isWithinConstraints;
      private final boolean isWithinRendererCapabilities;
      private final String language;
      private final int localeLanguageMatchIndex;
      private final int localeLanguageScore;
      private final DefaultTrackSelector.Parameters parameters;
      private final int preferredLanguageIndex;
      private final int preferredLanguageScore;
      private final int preferredMimeTypeMatchIndex;
      private final int preferredRoleFlagsScore;
      private final int sampleRate;
      private final int selectionEligibility;
      private final boolean usesHardwareAcceleration;
      private final boolean usesPrimaryDecoder;

      public AudioTrackInfo(int var1, TrackGroup var2, int var3, DefaultTrackSelector.Parameters var4, int var5, boolean var6) {
         super(var1, var2, var3);
         this.parameters = var4;
         this.language = DefaultTrackSelector.normalizeUndeterminedLanguageToNull(this.format.language);
         boolean var10 = false;
         this.isWithinRendererCapabilities = DefaultTrackSelector.isSupported(var5, false);
         var1 = 0;

         int var7;
         while (true) {
            var3 = var4.preferredAudioLanguages.size();
            var7 = Integer.MAX_VALUE;
            if (var1 >= var3) {
               var3 = Integer.MAX_VALUE;
               var1 = 0;
               break;
            }

            int var8 = DefaultTrackSelector.getFormatLanguageScore(this.format, var4.preferredAudioLanguages.get(var1), false);
            if (var8 > 0) {
               var3 = var1;
               var1 = var8;
               break;
            }

            var1++;
         }

         this.preferredLanguageIndex = var3;
         this.preferredLanguageScore = var1;
         this.preferredRoleFlagsScore = DefaultTrackSelector.getRoleFlagMatchScore(this.format.roleFlags, var4.preferredAudioRoleFlags);
         boolean var9;
         if (this.format.roleFlags != 0 && (this.format.roleFlags & 1) == 0) {
            var9 = false;
         } else {
            var9 = true;
         }

         this.hasMainOrNoRoleFlag = var9;
         if ((this.format.selectionFlags & 1) != 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         this.isDefaultSelectionFlag = var9;
         this.channelCount = this.format.channelCount;
         this.sampleRate = this.format.sampleRate;
         this.bitrate = this.format.bitrate;
         if ((this.format.bitrate == -1 || this.format.bitrate <= var4.maxAudioBitrate)
            && (this.format.channelCount == -1 || this.format.channelCount <= var4.maxAudioChannelCount)) {
            var9 = true;
         } else {
            var9 = false;
         }

         this.isWithinConstraints = var9;
         String[] var16 = Util.getSystemLanguageCodes();
         var1 = 0;

         while (true) {
            if (var1 >= var16.length) {
               var3 = Integer.MAX_VALUE;
               var1 = 0;
               break;
            }

            int var21 = DefaultTrackSelector.getFormatLanguageScore(this.format, var16[var1], false);
            if (var21 > 0) {
               var3 = var1;
               var1 = var21;
               break;
            }

            var1++;
         }

         this.localeLanguageMatchIndex = var3;
         this.localeLanguageScore = var1;
         var1 = 0;

         while (true) {
            var3 = var7;
            if (var1 >= var4.preferredAudioMimeTypes.size()) {
               break;
            }

            if (this.format.sampleMimeType != null && this.format.sampleMimeType.equals(var4.preferredAudioMimeTypes.get(var1))) {
               var3 = var1;
               break;
            }

            var1++;
         }

         this.preferredMimeTypeMatchIndex = var3;
         if (-CC.getDecoderSupport(var5) == 128) {
            var9 = true;
         } else {
            var9 = false;
         }

         this.usesPrimaryDecoder = var9;
         var9 = var10;
         if (-CC.getHardwareAccelerationSupport(var5) == 64) {
            var9 = true;
         }

         this.usesHardwareAcceleration = var9;
         this.selectionEligibility = this.evaluateSelectionEligibility(var5, var6);
      }

      public static int compareSelections(List<DefaultTrackSelector.AudioTrackInfo> var0, List<DefaultTrackSelector.AudioTrackInfo> var1) {
         return Collections.max(var0).compareTo(Collections.max(var1));
      }

      public static ImmutableList<DefaultTrackSelector.AudioTrackInfo> createForTrackGroup(
         int var0, TrackGroup var1, DefaultTrackSelector.Parameters var2, int[] var3, boolean var4
      ) {
         ImmutableList.Builder var6 = ImmutableList.builder();

         for (int var5 = 0; var5 < var1.length; var5++) {
            var6.add(new DefaultTrackSelector.AudioTrackInfo(var0, var1, var5, var2, var3[var5], var4));
         }

         return var6.build();
      }

      private int evaluateSelectionEligibility(int var1, boolean var2) {
         if (!DefaultTrackSelector.isSupported(var1, this.parameters.exceedRendererCapabilitiesIfNecessary)) {
            return 0;
         } else if (!this.isWithinConstraints && !this.parameters.exceedAudioConstraintsIfNecessary) {
            return 0;
         } else {
            byte var3;
            if (!DefaultTrackSelector.isSupported(var1, false)
               || !this.isWithinConstraints
               || this.format.bitrate == -1
               || this.parameters.forceHighestSupportedBitrate
               || this.parameters.forceLowestBitrate
               || !this.parameters.allowMultipleAdaptiveSelections && var2) {
               var3 = 1;
            } else {
               var3 = 2;
            }

            return var3;
         }
      }

      public int compareTo(DefaultTrackSelector.AudioTrackInfo var1) {
         Ordering var4;
         if (this.isWithinConstraints && this.isWithinRendererCapabilities) {
            var4 = DefaultTrackSelector.FORMAT_VALUE_ORDERING;
         } else {
            var4 = DefaultTrackSelector.FORMAT_VALUE_ORDERING.reverse();
         }

         ComparisonChain var6 = ComparisonChain.start()
            .compareFalseFirst(this.isWithinRendererCapabilities, var1.isWithinRendererCapabilities)
            .compare(this.preferredLanguageIndex, var1.preferredLanguageIndex, Ordering.natural().reverse())
            .compare(this.preferredLanguageScore, var1.preferredLanguageScore)
            .compare(this.preferredRoleFlagsScore, var1.preferredRoleFlagsScore)
            .compareFalseFirst(this.isDefaultSelectionFlag, var1.isDefaultSelectionFlag)
            .compareFalseFirst(this.hasMainOrNoRoleFlag, var1.hasMainOrNoRoleFlag)
            .compare(this.localeLanguageMatchIndex, var1.localeLanguageMatchIndex, Ordering.natural().reverse())
            .compare(this.localeLanguageScore, var1.localeLanguageScore)
            .compareFalseFirst(this.isWithinConstraints, var1.isWithinConstraints)
            .compare(this.preferredMimeTypeMatchIndex, var1.preferredMimeTypeMatchIndex, Ordering.natural().reverse());
         int var2 = this.bitrate;
         int var3 = var1.bitrate;
         Ordering var5;
         if (this.parameters.forceLowestBitrate) {
            var5 = DefaultTrackSelector.FORMAT_VALUE_ORDERING.reverse();
         } else {
            var5 = DefaultTrackSelector.NO_ORDER;
         }

         ComparisonChain var9 = var6.compare(var2, var3, var5)
            .compareFalseFirst(this.usesPrimaryDecoder, var1.usesPrimaryDecoder)
            .compareFalseFirst(this.usesHardwareAcceleration, var1.usesHardwareAcceleration)
            .compare(this.channelCount, var1.channelCount, var4)
            .compare(this.sampleRate, var1.sampleRate, var4);
         var2 = this.bitrate;
         var3 = var1.bitrate;
         if (!Util.areEqual(this.language, var1.language)) {
            var4 = DefaultTrackSelector.NO_ORDER;
         }

         return var9.compare(var2, var3, var4).result();
      }

      @Override
      public int getSelectionEligibility() {
         return this.selectionEligibility;
      }

      public boolean isCompatibleForAdaptationWith(DefaultTrackSelector.AudioTrackInfo var1) {
         boolean var2;
         if ((this.parameters.allowAudioMixedChannelCountAdaptiveness || this.format.channelCount != -1 && this.format.channelCount == var1.format.channelCount)
            && (
               this.parameters.allowAudioMixedMimeTypeAdaptiveness
                  || this.format.sampleMimeType != null && TextUtils.equals(this.format.sampleMimeType, var1.format.sampleMimeType)
            )
            && (this.parameters.allowAudioMixedSampleRateAdaptiveness || this.format.sampleRate != -1 && this.format.sampleRate == var1.format.sampleRate)
            && (
               this.parameters.allowAudioMixedDecoderSupportAdaptiveness
                  || this.usesPrimaryDecoder == var1.usesPrimaryDecoder && this.usesHardwareAcceleration == var1.usesHardwareAcceleration
            )) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }

   private static final class OtherTrackScore implements Comparable<DefaultTrackSelector.OtherTrackScore> {
      private final boolean isDefault;
      private final boolean isWithinRendererCapabilities;

      public OtherTrackScore(Format var1, int var2) {
         int var3 = var1.selectionFlags;
         boolean var4 = true;
         if ((var3 & 1) == 0) {
            var4 = false;
         }

         this.isDefault = var4;
         this.isWithinRendererCapabilities = DefaultTrackSelector.isSupported(var2, false);
      }

      public int compareTo(DefaultTrackSelector.OtherTrackScore var1) {
         return ComparisonChain.start()
            .compareFalseFirst(this.isWithinRendererCapabilities, var1.isWithinRendererCapabilities)
            .compareFalseFirst(this.isDefault, var1.isDefault)
            .result();
      }
   }

   public static final class Parameters extends TrackSelectionParameters implements Bundleable {
      public static final Creator<DefaultTrackSelector.Parameters> CREATOR = DefaultTrackSelector$Parameters$$ExternalSyntheticLambda0.INSTANCE;
      @Deprecated
      public static final DefaultTrackSelector.Parameters DEFAULT;
      public static final DefaultTrackSelector.Parameters DEFAULT_WITHOUT_CONTEXT;
      private static final int FIELD_ALLOW_AUDIO_MIXED_CHANNEL_COUNT_ADAPTIVENESS = 1006;
      private static final int FIELD_ALLOW_AUDIO_MIXED_DECODER_SUPPORT_ADAPTIVENESS = 1016;
      private static final int FIELD_ALLOW_AUDIO_MIXED_MIME_TYPE_ADAPTIVENESS = 1004;
      private static final int FIELD_ALLOW_AUDIO_MIXED_SAMPLE_RATE_ADAPTIVENESS = 1005;
      private static final int FIELD_ALLOW_MULTIPLE_ADAPTIVE_SELECTIONS = 1010;
      private static final int FIELD_ALLOW_VIDEO_MIXED_DECODER_SUPPORT_ADAPTIVENESS = 1015;
      private static final int FIELD_ALLOW_VIDEO_MIXED_MIME_TYPE_ADAPTIVENESS = 1001;
      private static final int FIELD_ALLOW_VIDEO_NON_SEAMLESS_ADAPTIVENESS = 1002;
      private static final int FIELD_DISABLED_TEXT_TRACK_SELECTION_FLAGS = 1007;
      private static final int FIELD_EXCEED_AUDIO_CONSTRAINTS_IF_NCESSARY = 1003;
      private static final int FIELD_EXCEED_RENDERER_CAPABILITIES_IF_NECESSARY = 1008;
      private static final int FIELD_EXCEED_VIDEO_CONSTRAINTS_IF_NECESSARY = 1000;
      private static final int FIELD_RENDERER_DISABLED_INDICES = 1014;
      private static final int FIELD_SELECTION_OVERRIDES = 1013;
      private static final int FIELD_SELECTION_OVERRIDES_RENDERER_INDICES = 1011;
      private static final int FIELD_SELECTION_OVERRIDES_TRACK_GROUP_ARRAYS = 1012;
      private static final int FIELD_TUNNELING_ENABLED = 1009;
      public final boolean allowAudioMixedChannelCountAdaptiveness;
      public final boolean allowAudioMixedDecoderSupportAdaptiveness;
      public final boolean allowAudioMixedMimeTypeAdaptiveness;
      public final boolean allowAudioMixedSampleRateAdaptiveness;
      public final boolean allowMultipleAdaptiveSelections;
      public final boolean allowVideoMixedDecoderSupportAdaptiveness;
      public final boolean allowVideoMixedMimeTypeAdaptiveness;
      public final boolean allowVideoNonSeamlessAdaptiveness;
      public final int disabledTextTrackSelectionFlags;
      public final boolean exceedAudioConstraintsIfNecessary;
      public final boolean exceedRendererCapabilitiesIfNecessary;
      public final boolean exceedVideoConstraintsIfNecessary;
      private final SparseBooleanArray rendererDisabledFlags;
      private final SparseArray<Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>> selectionOverrides;
      public final boolean tunnelingEnabled;

      static {
         DefaultTrackSelector.Parameters var0 = new DefaultTrackSelector.ParametersBuilder().build();
         DEFAULT_WITHOUT_CONTEXT = var0;
         DEFAULT = var0;
      }

      private Parameters(DefaultTrackSelector.ParametersBuilder var1) {
         super(var1);
         this.exceedVideoConstraintsIfNecessary = var1.exceedVideoConstraintsIfNecessary;
         this.allowVideoMixedMimeTypeAdaptiveness = var1.allowVideoMixedMimeTypeAdaptiveness;
         this.allowVideoNonSeamlessAdaptiveness = var1.allowVideoNonSeamlessAdaptiveness;
         this.allowVideoMixedDecoderSupportAdaptiveness = var1.allowVideoMixedDecoderSupportAdaptiveness;
         this.exceedAudioConstraintsIfNecessary = var1.exceedAudioConstraintsIfNecessary;
         this.allowAudioMixedMimeTypeAdaptiveness = var1.allowAudioMixedMimeTypeAdaptiveness;
         this.allowAudioMixedSampleRateAdaptiveness = var1.allowAudioMixedSampleRateAdaptiveness;
         this.allowAudioMixedChannelCountAdaptiveness = var1.allowAudioMixedChannelCountAdaptiveness;
         this.allowAudioMixedDecoderSupportAdaptiveness = var1.allowAudioMixedDecoderSupportAdaptiveness;
         this.disabledTextTrackSelectionFlags = var1.disabledTextTrackSelectionFlags;
         this.exceedRendererCapabilitiesIfNecessary = var1.exceedRendererCapabilitiesIfNecessary;
         this.tunnelingEnabled = var1.tunnelingEnabled;
         this.allowMultipleAdaptiveSelections = var1.allowMultipleAdaptiveSelections;
         this.selectionOverrides = var1.selectionOverrides;
         this.rendererDisabledFlags = var1.rendererDisabledFlags;
      }

      private static boolean areRendererDisabledFlagsEqual(SparseBooleanArray var0, SparseBooleanArray var1) {
         int var3 = var0.size();
         if (var1.size() != var3) {
            return false;
         } else {
            for (int var2 = 0; var2 < var3; var2++) {
               if (var1.indexOfKey(var0.keyAt(var2)) < 0) {
                  return false;
               }
            }

            return true;
         }
      }

      private static boolean areSelectionOverridesEqual(
         SparseArray<Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>> var0,
         SparseArray<Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>> var1
      ) {
         int var3 = var0.size();
         if (var1.size() != var3) {
            return false;
         } else {
            for (int var2 = 0; var2 < var3; var2++) {
               int var4 = var1.indexOfKey(var0.keyAt(var2));
               if (var4 < 0
                  || !areSelectionOverridesEqual(
                     (Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>)var0.valueAt(var2),
                     (Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>)var1.valueAt(var4)
                  )) {
                  return false;
               }
            }

            return true;
         }
      }

      private static boolean areSelectionOverridesEqual(
         Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride> var0, Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride> var1
      ) {
         int var2 = var0.size();
         if (var1.size() != var2) {
            return false;
         } else {
            for (Entry var5 : var0.entrySet()) {
               TrackGroupArray var4 = (TrackGroupArray)var5.getKey();
               if (!var1.containsKey(var4) || !Util.areEqual(var5.getValue(), var1.get(var4))) {
                  return false;
               }
            }

            return true;
         }
      }

      public static DefaultTrackSelector.Parameters getDefaults(Context var0) {
         return new DefaultTrackSelector.ParametersBuilder(var0).build();
      }

      private static int[] getKeysFromSparseBooleanArray(SparseBooleanArray var0) {
         int[] var2 = new int[var0.size()];

         for (int var1 = 0; var1 < var0.size(); var1++) {
            var2[var1] = var0.keyAt(var1);
         }

         return var2;
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      private static void putSelectionOverridesToBundle(Bundle var0, SparseArray<Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>> var1) {
         ArrayList var4 = new ArrayList();
         ArrayList var5 = new ArrayList();
         SparseArray var9 = new SparseArray();

         for (int var2 = 0; var2 < var1.size(); var2++) {
            int var3 = var1.keyAt(var2);

            for (Entry var6 : ((Map)var1.valueAt(var2)).entrySet()) {
               DefaultTrackSelector.SelectionOverride var8 = (DefaultTrackSelector.SelectionOverride)var6.getValue();
               if (var8 != null) {
                  var9.put(var5.size(), var8);
               }

               var5.add((TrackGroupArray)var6.getKey());
               var4.add(var3);
            }

            var0.putIntArray(keyForField(1011), Ints.toArray(var4));
            var0.putParcelableArrayList(keyForField(1012), BundleableUtil.toBundleArrayList(var5));
            var0.putSparseParcelableArray(keyForField(1013), BundleableUtil.toBundleSparseArray(var9));
         }
      }

      public DefaultTrackSelector.ParametersBuilder buildUpon() {
         return new DefaultTrackSelector.ParametersBuilder(this);
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (!super.equals(var1)
               || this.exceedVideoConstraintsIfNecessary != var1.exceedVideoConstraintsIfNecessary
               || this.allowVideoMixedMimeTypeAdaptiveness != var1.allowVideoMixedMimeTypeAdaptiveness
               || this.allowVideoNonSeamlessAdaptiveness != var1.allowVideoNonSeamlessAdaptiveness
               || this.allowVideoMixedDecoderSupportAdaptiveness != var1.allowVideoMixedDecoderSupportAdaptiveness
               || this.exceedAudioConstraintsIfNecessary != var1.exceedAudioConstraintsIfNecessary
               || this.allowAudioMixedMimeTypeAdaptiveness != var1.allowAudioMixedMimeTypeAdaptiveness
               || this.allowAudioMixedSampleRateAdaptiveness != var1.allowAudioMixedSampleRateAdaptiveness
               || this.allowAudioMixedChannelCountAdaptiveness != var1.allowAudioMixedChannelCountAdaptiveness
               || this.allowAudioMixedDecoderSupportAdaptiveness != var1.allowAudioMixedDecoderSupportAdaptiveness
               || this.disabledTextTrackSelectionFlags != var1.disabledTextTrackSelectionFlags
               || this.exceedRendererCapabilitiesIfNecessary != var1.exceedRendererCapabilitiesIfNecessary
               || this.tunnelingEnabled != var1.tunnelingEnabled
               || this.allowMultipleAdaptiveSelections != var1.allowMultipleAdaptiveSelections
               || !areRendererDisabledFlagsEqual(this.rendererDisabledFlags, var1.rendererDisabledFlags)
               || !areSelectionOverridesEqual(this.selectionOverrides, var1.selectionOverrides)) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      public final boolean getRendererDisabled(int var1) {
         return this.rendererDisabledFlags.get(var1);
      }

      @Deprecated
      public final DefaultTrackSelector.SelectionOverride getSelectionOverride(int var1, TrackGroupArray var2) {
         Map var3 = (Map)this.selectionOverrides.get(var1);
         DefaultTrackSelector.SelectionOverride var4;
         if (var3 != null) {
            var4 = (DefaultTrackSelector.SelectionOverride)var3.get(var2);
         } else {
            var4 = null;
         }

         return var4;
      }

      @Deprecated
      public final boolean hasSelectionOverride(int var1, TrackGroupArray var2) {
         Map var4 = (Map)this.selectionOverrides.get(var1);
         boolean var3;
         if (var4 != null && var4.containsKey(var2)) {
            var3 = true;
         } else {
            var3 = false;
         }

         return var3;
      }

      @Override
      public int hashCode() {
         return (
                  (
                           (
                                    (
                                             (
                                                      (
                                                               (
                                                                        (
                                                                                 (
                                                                                          (
                                                                                                   (
                                                                                                            (
                                                                                                                     (super.hashCode() + 31) * 31
                                                                                                                        + this.exceedVideoConstraintsIfNecessary
                                                                                                                  )
                                                                                                                  * 31
                                                                                                               + this.allowVideoMixedMimeTypeAdaptiveness
                                                                                                         )
                                                                                                         * 31
                                                                                                      + this.allowVideoNonSeamlessAdaptiveness
                                                                                                )
                                                                                                * 31
                                                                                             + this.allowVideoMixedDecoderSupportAdaptiveness
                                                                                       )
                                                                                       * 31
                                                                                    + this.exceedAudioConstraintsIfNecessary
                                                                              )
                                                                              * 31
                                                                           + this.allowAudioMixedMimeTypeAdaptiveness
                                                                     )
                                                                     * 31
                                                                  + this.allowAudioMixedSampleRateAdaptiveness
                                                            )
                                                            * 31
                                                         + this.allowAudioMixedChannelCountAdaptiveness
                                                   )
                                                   * 31
                                                + this.allowAudioMixedDecoderSupportAdaptiveness
                                          )
                                          * 31
                                       + this.disabledTextTrackSelectionFlags
                                 )
                                 * 31
                              + this.exceedRendererCapabilitiesIfNecessary
                        )
                        * 31
                     + this.tunnelingEnabled
               )
               * 31
            + this.allowMultipleAdaptiveSelections;
      }

      @Override
      public Bundle toBundle() {
         Bundle var1 = super.toBundle();
         var1.putBoolean(keyForField(1000), this.exceedVideoConstraintsIfNecessary);
         var1.putBoolean(keyForField(1001), this.allowVideoMixedMimeTypeAdaptiveness);
         var1.putBoolean(keyForField(1002), this.allowVideoNonSeamlessAdaptiveness);
         var1.putBoolean(keyForField(1015), this.allowVideoMixedDecoderSupportAdaptiveness);
         var1.putBoolean(keyForField(1003), this.exceedAudioConstraintsIfNecessary);
         var1.putBoolean(keyForField(1004), this.allowAudioMixedMimeTypeAdaptiveness);
         var1.putBoolean(keyForField(1005), this.allowAudioMixedSampleRateAdaptiveness);
         var1.putBoolean(keyForField(1006), this.allowAudioMixedChannelCountAdaptiveness);
         var1.putBoolean(keyForField(1016), this.allowAudioMixedDecoderSupportAdaptiveness);
         var1.putInt(keyForField(1007), this.disabledTextTrackSelectionFlags);
         var1.putBoolean(keyForField(1008), this.exceedRendererCapabilitiesIfNecessary);
         var1.putBoolean(keyForField(1009), this.tunnelingEnabled);
         var1.putBoolean(keyForField(1010), this.allowMultipleAdaptiveSelections);
         putSelectionOverridesToBundle(var1, this.selectionOverrides);
         var1.putIntArray(keyForField(1014), getKeysFromSparseBooleanArray(this.rendererDisabledFlags));
         return var1;
      }
   }

   public static final class ParametersBuilder extends TrackSelectionParameters.Builder {
      private boolean allowAudioMixedChannelCountAdaptiveness;
      private boolean allowAudioMixedDecoderSupportAdaptiveness;
      private boolean allowAudioMixedMimeTypeAdaptiveness;
      private boolean allowAudioMixedSampleRateAdaptiveness;
      private boolean allowMultipleAdaptiveSelections;
      private boolean allowVideoMixedDecoderSupportAdaptiveness;
      private boolean allowVideoMixedMimeTypeAdaptiveness;
      private boolean allowVideoNonSeamlessAdaptiveness;
      private int disabledTextTrackSelectionFlags;
      private boolean exceedAudioConstraintsIfNecessary;
      private boolean exceedRendererCapabilitiesIfNecessary;
      private boolean exceedVideoConstraintsIfNecessary;
      private final SparseBooleanArray rendererDisabledFlags;
      private final SparseArray<Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>> selectionOverrides;
      private boolean tunnelingEnabled;

      @Deprecated
      public ParametersBuilder() {
         this.selectionOverrides = new SparseArray();
         this.rendererDisabledFlags = new SparseBooleanArray();
         this.init();
      }

      public ParametersBuilder(Context var1) {
         super(var1);
         this.selectionOverrides = new SparseArray();
         this.rendererDisabledFlags = new SparseBooleanArray();
         this.init();
      }

      private ParametersBuilder(Bundle var1) {
         super(var1);
         DefaultTrackSelector.Parameters var2 = DefaultTrackSelector.Parameters.DEFAULT_WITHOUT_CONTEXT;
         this.setExceedVideoConstraintsIfNecessary(var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1000), var2.exceedVideoConstraintsIfNecessary));
         this.setAllowVideoMixedMimeTypeAdaptiveness(
            var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1001), var2.allowVideoMixedMimeTypeAdaptiveness)
         );
         this.setAllowVideoNonSeamlessAdaptiveness(var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1002), var2.allowVideoNonSeamlessAdaptiveness));
         this.setAllowVideoMixedDecoderSupportAdaptiveness(
            var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1015), var2.allowVideoMixedDecoderSupportAdaptiveness)
         );
         this.setExceedAudioConstraintsIfNecessary(var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1003), var2.exceedAudioConstraintsIfNecessary));
         this.setAllowAudioMixedMimeTypeAdaptiveness(
            var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1004), var2.allowAudioMixedMimeTypeAdaptiveness)
         );
         this.setAllowAudioMixedSampleRateAdaptiveness(
            var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1005), var2.allowAudioMixedSampleRateAdaptiveness)
         );
         this.setAllowAudioMixedChannelCountAdaptiveness(
            var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1006), var2.allowAudioMixedChannelCountAdaptiveness)
         );
         this.setAllowAudioMixedDecoderSupportAdaptiveness(
            var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1016), var2.allowAudioMixedDecoderSupportAdaptiveness)
         );
         this.setDisabledTextTrackSelectionFlags(var1.getInt(DefaultTrackSelector.Parameters.keyForField(1007), var2.disabledTextTrackSelectionFlags));
         this.setExceedRendererCapabilitiesIfNecessary(
            var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1008), var2.exceedRendererCapabilitiesIfNecessary)
         );
         this.setTunnelingEnabled(var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1009), var2.tunnelingEnabled));
         this.setAllowMultipleAdaptiveSelections(var1.getBoolean(DefaultTrackSelector.Parameters.keyForField(1010), var2.allowMultipleAdaptiveSelections));
         this.selectionOverrides = new SparseArray();
         this.setSelectionOverridesFromBundle(var1);
         this.rendererDisabledFlags = this.makeSparseBooleanArrayFromTrueKeys(var1.getIntArray(DefaultTrackSelector.Parameters.keyForField(1014)));
      }

      private ParametersBuilder(DefaultTrackSelector.Parameters var1) {
         super(var1);
         this.disabledTextTrackSelectionFlags = var1.disabledTextTrackSelectionFlags;
         this.exceedVideoConstraintsIfNecessary = var1.exceedVideoConstraintsIfNecessary;
         this.allowVideoMixedMimeTypeAdaptiveness = var1.allowVideoMixedMimeTypeAdaptiveness;
         this.allowVideoNonSeamlessAdaptiveness = var1.allowVideoNonSeamlessAdaptiveness;
         this.allowVideoMixedDecoderSupportAdaptiveness = var1.allowVideoMixedDecoderSupportAdaptiveness;
         this.exceedAudioConstraintsIfNecessary = var1.exceedAudioConstraintsIfNecessary;
         this.allowAudioMixedMimeTypeAdaptiveness = var1.allowAudioMixedMimeTypeAdaptiveness;
         this.allowAudioMixedSampleRateAdaptiveness = var1.allowAudioMixedSampleRateAdaptiveness;
         this.allowAudioMixedChannelCountAdaptiveness = var1.allowAudioMixedChannelCountAdaptiveness;
         this.allowAudioMixedDecoderSupportAdaptiveness = var1.allowAudioMixedDecoderSupportAdaptiveness;
         this.exceedRendererCapabilitiesIfNecessary = var1.exceedRendererCapabilitiesIfNecessary;
         this.tunnelingEnabled = var1.tunnelingEnabled;
         this.allowMultipleAdaptiveSelections = var1.allowMultipleAdaptiveSelections;
         this.selectionOverrides = cloneSelectionOverrides(var1.selectionOverrides);
         this.rendererDisabledFlags = var1.rendererDisabledFlags.clone();
      }

      private static SparseArray<Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>> cloneSelectionOverrides(
         SparseArray<Map<TrackGroupArray, DefaultTrackSelector.SelectionOverride>> var0
      ) {
         SparseArray var2 = new SparseArray();

         for (int var1 = 0; var1 < var0.size(); var1++) {
            var2.put(var0.keyAt(var1), new HashMap((Map)var0.valueAt(var1)));
         }

         return var2;
      }

      private void init() {
         this.exceedVideoConstraintsIfNecessary = true;
         this.allowVideoMixedMimeTypeAdaptiveness = false;
         this.allowVideoNonSeamlessAdaptiveness = true;
         this.allowVideoMixedDecoderSupportAdaptiveness = false;
         this.exceedAudioConstraintsIfNecessary = true;
         this.allowAudioMixedMimeTypeAdaptiveness = false;
         this.allowAudioMixedSampleRateAdaptiveness = false;
         this.allowAudioMixedChannelCountAdaptiveness = false;
         this.allowAudioMixedDecoderSupportAdaptiveness = false;
         this.disabledTextTrackSelectionFlags = 0;
         this.exceedRendererCapabilitiesIfNecessary = true;
         this.tunnelingEnabled = false;
         this.allowMultipleAdaptiveSelections = true;
      }

      private SparseBooleanArray makeSparseBooleanArrayFromTrueKeys(int[] var1) {
         if (var1 == null) {
            return new SparseBooleanArray();
         } else {
            SparseBooleanArray var4 = new SparseBooleanArray(var1.length);
            int var3 = var1.length;

            for (int var2 = 0; var2 < var3; var2++) {
               var4.append(var1[var2], true);
            }

            return var4;
         }
      }

      private void setSelectionOverridesFromBundle(Bundle var1) {
         int[] var4 = var1.getIntArray(DefaultTrackSelector.Parameters.keyForField(1011));
         List var3 = BundleableUtil.fromBundleNullableList(
            TrackGroupArray.CREATOR, var1.getParcelableArrayList(DefaultTrackSelector.Parameters.keyForField(1012)), ImmutableList.of()
         );
         SparseArray var5 = BundleableUtil.fromBundleNullableSparseArray(
            DefaultTrackSelector.SelectionOverride.CREATOR, var1.getSparseParcelableArray(DefaultTrackSelector.Parameters.keyForField(1013)), new SparseArray()
         );
         if (var4 != null && var4.length == var3.size()) {
            for (int var2 = 0; var2 < var4.length; var2++) {
               this.setSelectionOverride(var4[var2], (TrackGroupArray)var3.get(var2), (DefaultTrackSelector.SelectionOverride)var5.get(var2));
            }
         }
      }

      public DefaultTrackSelector.Parameters build() {
         return new DefaultTrackSelector.Parameters(this);
      }

      @Deprecated
      public final DefaultTrackSelector.ParametersBuilder clearSelectionOverride(int var1, TrackGroupArray var2) {
         Map var3 = (Map)this.selectionOverrides.get(var1);
         if (var3 != null && var3.containsKey(var2)) {
            var3.remove(var2);
            if (var3.isEmpty()) {
               this.selectionOverrides.remove(var1);
            }
         }

         return this;
      }

      @Deprecated
      public final DefaultTrackSelector.ParametersBuilder clearSelectionOverrides() {
         if (this.selectionOverrides.size() == 0) {
            return this;
         } else {
            this.selectionOverrides.clear();
            return this;
         }
      }

      @Deprecated
      public final DefaultTrackSelector.ParametersBuilder clearSelectionOverrides(int var1) {
         Map var2 = (Map)this.selectionOverrides.get(var1);
         if (var2 != null && !var2.isEmpty()) {
            this.selectionOverrides.remove(var1);
         }

         return this;
      }

      public DefaultTrackSelector.ParametersBuilder clearVideoSizeConstraints() {
         super.clearVideoSizeConstraints();
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder clearViewportSizeConstraints() {
         super.clearViewportSizeConstraints();
         return this;
      }

      protected DefaultTrackSelector.ParametersBuilder set(TrackSelectionParameters var1) {
         super.set(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setAllowAudioMixedChannelCountAdaptiveness(boolean var1) {
         this.allowAudioMixedChannelCountAdaptiveness = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setAllowAudioMixedDecoderSupportAdaptiveness(boolean var1) {
         this.allowAudioMixedDecoderSupportAdaptiveness = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setAllowAudioMixedMimeTypeAdaptiveness(boolean var1) {
         this.allowAudioMixedMimeTypeAdaptiveness = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setAllowAudioMixedSampleRateAdaptiveness(boolean var1) {
         this.allowAudioMixedSampleRateAdaptiveness = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setAllowMultipleAdaptiveSelections(boolean var1) {
         this.allowMultipleAdaptiveSelections = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setAllowVideoMixedDecoderSupportAdaptiveness(boolean var1) {
         this.allowVideoMixedDecoderSupportAdaptiveness = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setAllowVideoMixedMimeTypeAdaptiveness(boolean var1) {
         this.allowVideoMixedMimeTypeAdaptiveness = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setAllowVideoNonSeamlessAdaptiveness(boolean var1) {
         this.allowVideoNonSeamlessAdaptiveness = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setDisabledTextTrackSelectionFlags(int var1) {
         this.disabledTextTrackSelectionFlags = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setDisabledTrackTypes(Set<Integer> var1) {
         super.setDisabledTrackTypes(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setExceedAudioConstraintsIfNecessary(boolean var1) {
         this.exceedAudioConstraintsIfNecessary = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setExceedRendererCapabilitiesIfNecessary(boolean var1) {
         this.exceedRendererCapabilitiesIfNecessary = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setExceedVideoConstraintsIfNecessary(boolean var1) {
         this.exceedVideoConstraintsIfNecessary = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setForceHighestSupportedBitrate(boolean var1) {
         super.setForceHighestSupportedBitrate(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setForceLowestBitrate(boolean var1) {
         super.setForceLowestBitrate(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMaxAudioBitrate(int var1) {
         super.setMaxAudioBitrate(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMaxAudioChannelCount(int var1) {
         super.setMaxAudioChannelCount(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMaxVideoBitrate(int var1) {
         super.setMaxVideoBitrate(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMaxVideoFrameRate(int var1) {
         super.setMaxVideoFrameRate(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMaxVideoSize(int var1, int var2) {
         super.setMaxVideoSize(var1, var2);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMaxVideoSizeSd() {
         super.setMaxVideoSizeSd();
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMinVideoBitrate(int var1) {
         super.setMinVideoBitrate(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMinVideoFrameRate(int var1) {
         super.setMinVideoFrameRate(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setMinVideoSize(int var1, int var2) {
         super.setMinVideoSize(var1, var2);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredAudioLanguage(String var1) {
         super.setPreferredAudioLanguage(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredAudioLanguages(String... var1) {
         super.setPreferredAudioLanguages(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredAudioMimeType(String var1) {
         super.setPreferredAudioMimeType(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredAudioMimeTypes(String... var1) {
         super.setPreferredAudioMimeTypes(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredAudioRoleFlags(int var1) {
         super.setPreferredAudioRoleFlags(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredTextLanguage(String var1) {
         super.setPreferredTextLanguage(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(Context var1) {
         super.setPreferredTextLanguageAndRoleFlagsToCaptioningManagerSettings(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredTextLanguages(String... var1) {
         super.setPreferredTextLanguages(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredTextRoleFlags(int var1) {
         super.setPreferredTextRoleFlags(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredVideoMimeType(String var1) {
         super.setPreferredVideoMimeType(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredVideoMimeTypes(String... var1) {
         super.setPreferredVideoMimeTypes(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setPreferredVideoRoleFlags(int var1) {
         super.setPreferredVideoRoleFlags(var1);
         return this;
      }

      public final DefaultTrackSelector.ParametersBuilder setRendererDisabled(int var1, boolean var2) {
         if (this.rendererDisabledFlags.get(var1) == var2) {
            return this;
         } else {
            if (var2) {
               this.rendererDisabledFlags.put(var1, true);
            } else {
               this.rendererDisabledFlags.delete(var1);
            }

            return this;
         }
      }

      public DefaultTrackSelector.ParametersBuilder setSelectUndeterminedTextLanguage(boolean var1) {
         super.setSelectUndeterminedTextLanguage(var1);
         return this;
      }

      @Deprecated
      public final DefaultTrackSelector.ParametersBuilder setSelectionOverride(int var1, TrackGroupArray var2, DefaultTrackSelector.SelectionOverride var3) {
         Map var5 = (Map)this.selectionOverrides.get(var1);
         Object var4 = var5;
         if (var5 == null) {
            var4 = new HashMap();
            this.selectionOverrides.put(var1, var4);
         }

         if (var4.containsKey(var2) && Util.areEqual(var4.get(var2), var3)) {
            return this;
         } else {
            var4.put(var2, var3);
            return this;
         }
      }

      public DefaultTrackSelector.ParametersBuilder setTrackSelectionOverrides(TrackSelectionOverrides var1) {
         super.setTrackSelectionOverrides(var1);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setTunnelingEnabled(boolean var1) {
         this.tunnelingEnabled = var1;
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setViewportSize(int var1, int var2, boolean var3) {
         super.setViewportSize(var1, var2, var3);
         return this;
      }

      public DefaultTrackSelector.ParametersBuilder setViewportSizeToPhysicalDisplaySize(Context var1, boolean var2) {
         super.setViewportSizeToPhysicalDisplaySize(var1, var2);
         return this;
      }
   }

   public static final class SelectionOverride implements Bundleable {
      public static final Creator<DefaultTrackSelector.SelectionOverride> CREATOR = DefaultTrackSelector$SelectionOverride$$ExternalSyntheticLambda0.INSTANCE;
      private static final int FIELD_GROUP_INDEX = 0;
      private static final int FIELD_TRACKS = 1;
      private static final int FIELD_TRACK_TYPE = 2;
      public final int groupIndex;
      public final int length;
      public final int[] tracks;
      public final int type;

      public SelectionOverride(int var1, int... var2) {
         this(var1, var2, 0);
      }

      public SelectionOverride(int var1, int[] var2, int var3) {
         this.groupIndex = var1;
         int[] var4 = Arrays.copyOf(var2, var2.length);
         this.tracks = var4;
         this.length = var2.length;
         this.type = var3;
         Arrays.sort(var4);
      }

      private static String keyForField(int var0) {
         return Integer.toString(var0, 36);
      }

      public boolean containsTrack(int var1) {
         int[] var4 = this.tracks;
         int var3 = var4.length;

         for (int var2 = 0; var2 < var3; var2++) {
            if (var4[var2] == var1) {
               return true;
            }
         }

         return false;
      }

      @Override
      public boolean equals(Object var1) {
         boolean var2 = true;
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            var1 = var1;
            if (this.groupIndex != var1.groupIndex || !Arrays.equals(this.tracks, var1.tracks) || this.type != var1.type) {
               var2 = false;
            }

            return var2;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return (this.groupIndex * 31 + Arrays.hashCode(this.tracks)) * 31 + this.type;
      }

      public Bundle toBundle() {
         Bundle var1 = new Bundle();
         var1.putInt(keyForField(0), this.groupIndex);
         var1.putIntArray(keyForField(1), this.tracks);
         var1.putInt(keyForField(2), this.type);
         return var1;
      }
   }

   private static final class TextTrackInfo
      extends DefaultTrackSelector.TrackInfo<DefaultTrackSelector.TextTrackInfo>
      implements Comparable<DefaultTrackSelector.TextTrackInfo> {
      private final boolean hasCaptionRoleFlags;
      private final boolean isDefault;
      private final boolean isForced;
      private final boolean isWithinRendererCapabilities;
      private final int preferredLanguageIndex;
      private final int preferredLanguageScore;
      private final int preferredRoleFlagsScore;
      private final int selectedAudioLanguageScore;
      private final int selectionEligibility;

      public TextTrackInfo(int var1, TrackGroup var2, int var3, DefaultTrackSelector.Parameters var4, int var5, String var6) {
         super(var1, var2, var3);
         byte var7 = 0;
         this.isWithinRendererCapabilities = DefaultTrackSelector.isSupported(var5, false);
         var1 = this.format.selectionFlags & ~var4.disabledTextTrackSelectionFlags;
         boolean var9;
         if ((var1 & 1) != 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         this.isDefault = var9;
         if ((var1 & 2) != 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         this.isForced = var9;
         var3 = Integer.MAX_VALUE;
         ImmutableList var14;
         if (var4.preferredTextLanguages.isEmpty()) {
            var14 = ImmutableList.of("");
         } else {
            var14 = var4.preferredTextLanguages;
         }

         var1 = 0;

         while (true) {
            if (var1 >= var14.size()) {
               var1 = 0;
               break;
            }

            int var8 = DefaultTrackSelector.getFormatLanguageScore(this.format, (String)var14.get(var1), var4.selectUndeterminedTextLanguage);
            if (var8 > 0) {
               var3 = var1;
               var1 = var8;
               break;
            }

            var1++;
         }

         this.preferredLanguageIndex = var3;
         this.preferredLanguageScore = var1;
         int var18 = DefaultTrackSelector.getRoleFlagMatchScore(this.format.roleFlags, var4.preferredTextRoleFlags);
         this.preferredRoleFlagsScore = var18;
         if ((this.format.roleFlags & 1088) != 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         this.hasCaptionRoleFlags = var9;
         if (DefaultTrackSelector.normalizeUndeterminedLanguageToNull(var6) == null) {
            var9 = true;
         } else {
            var9 = false;
         }

         var3 = DefaultTrackSelector.getFormatLanguageScore(this.format, var6, var9);
         this.selectedAudioLanguageScore = var3;
         boolean var17;
         if (var1 > 0 || var4.preferredTextLanguages.isEmpty() && var18 > 0 || this.isDefault || this.isForced && var3 > 0) {
            var17 = true;
         } else {
            var17 = false;
         }

         byte var13 = var7;
         if (DefaultTrackSelector.isSupported(var5, var4.exceedRendererCapabilitiesIfNecessary)) {
            var13 = var7;
            if (var17) {
               var13 = 1;
            }
         }

         this.selectionEligibility = var13;
      }

      public static int compareSelections(List<DefaultTrackSelector.TextTrackInfo> var0, List<DefaultTrackSelector.TextTrackInfo> var1) {
         return ((DefaultTrackSelector.TextTrackInfo)var0.get(0)).compareTo((DefaultTrackSelector.TextTrackInfo)var1.get(0));
      }

      public static ImmutableList<DefaultTrackSelector.TextTrackInfo> createForTrackGroup(
         int var0, TrackGroup var1, DefaultTrackSelector.Parameters var2, int[] var3, String var4
      ) {
         ImmutableList.Builder var6 = ImmutableList.builder();

         for (int var5 = 0; var5 < var1.length; var5++) {
            var6.add(new DefaultTrackSelector.TextTrackInfo(var0, var1, var5, var2, var3[var5], var4));
         }

         return var6.build();
      }

      public int compareTo(DefaultTrackSelector.TextTrackInfo var1) {
         ComparisonChain var5 = ComparisonChain.start()
            .compareFalseFirst(this.isWithinRendererCapabilities, var1.isWithinRendererCapabilities)
            .compare(this.preferredLanguageIndex, var1.preferredLanguageIndex, Ordering.natural().reverse())
            .compare(this.preferredLanguageScore, var1.preferredLanguageScore)
            .compare(this.preferredRoleFlagsScore, var1.preferredRoleFlagsScore)
            .compareFalseFirst(this.isDefault, var1.isDefault);
         boolean var2 = this.isForced;
         boolean var3 = var1.isForced;
         Ordering var4;
         if (this.preferredLanguageScore == 0) {
            var4 = Ordering.natural();
         } else {
            var4 = Ordering.natural().reverse();
         }

         var5 = var5.compare(var2, var3, var4).compare(this.selectedAudioLanguageScore, var1.selectedAudioLanguageScore);
         ComparisonChain var6 = var5;
         if (this.preferredRoleFlagsScore == 0) {
            var6 = var5.compareTrueFirst(this.hasCaptionRoleFlags, var1.hasCaptionRoleFlags);
         }

         return var6.result();
      }

      @Override
      public int getSelectionEligibility() {
         return this.selectionEligibility;
      }

      public boolean isCompatibleForAdaptationWith(DefaultTrackSelector.TextTrackInfo var1) {
         return false;
      }
   }

   private abstract static class TrackInfo<T extends DefaultTrackSelector.TrackInfo<T>> {
      public final Format format;
      public final int rendererIndex;
      public final TrackGroup trackGroup;
      public final int trackIndex;

      public TrackInfo(int var1, TrackGroup var2, int var3) {
         this.rendererIndex = var1;
         this.trackGroup = var2;
         this.trackIndex = var3;
         this.format = var2.getFormat(var3);
      }

      public abstract int getSelectionEligibility();

      public abstract boolean isCompatibleForAdaptationWith(T var1);

      public interface Factory<T extends DefaultTrackSelector.TrackInfo<T>> {
         List<T> create(int var1, TrackGroup var2, int[] var3);
      }
   }

   private static final class VideoTrackInfo extends DefaultTrackSelector.TrackInfo<DefaultTrackSelector.VideoTrackInfo> {
      private final boolean allowMixedMimeTypes;
      private final int bitrate;
      private final int codecPreferenceScore;
      private final boolean hasMainOrNoRoleFlag;
      private final boolean isWithinMaxConstraints;
      private final boolean isWithinMinConstraints;
      private final boolean isWithinRendererCapabilities;
      private final DefaultTrackSelector.Parameters parameters;
      private final int pixelCount;
      private final int preferredMimeTypeMatchIndex;
      private final int preferredRoleFlagsScore;
      private final int selectionEligibility;
      private final boolean usesHardwareAcceleration;
      private final boolean usesPrimaryDecoder;

      public VideoTrackInfo(int var1, TrackGroup var2, int var3, DefaultTrackSelector.Parameters var4, int var5, int var6, boolean var7) {
         super(var1, var2, var3);
         this.parameters = var4;
         byte var12;
         if (var4.allowVideoNonSeamlessAdaptiveness) {
            var12 = 24;
         } else {
            var12 = 16;
         }

         boolean var9 = var4.allowVideoMixedMimeTypeAdaptiveness;
         boolean var10 = true;
         if (var9 && (var6 & var12) != 0) {
            var9 = true;
         } else {
            var9 = false;
         }

         this.allowMixedMimeTypes = var9;
         if (!var7
            || this.format.width != -1 && this.format.width > var4.maxVideoWidth
            || this.format.height != -1 && this.format.height > var4.maxVideoHeight
            || this.format.frameRate != -1.0F && !(this.format.frameRate <= (float)var4.maxVideoFrameRate)
            || this.format.bitrate != -1 && this.format.bitrate > var4.maxVideoBitrate) {
            var9 = false;
         } else {
            var9 = true;
         }

         this.isWithinMaxConstraints = var9;
         if (!var7
            || this.format.width != -1 && this.format.width < var4.minVideoWidth
            || this.format.height != -1 && this.format.height < var4.minVideoHeight
            || this.format.frameRate != -1.0F && !(this.format.frameRate >= (float)var4.minVideoFrameRate)
            || this.format.bitrate != -1 && this.format.bitrate < var4.minVideoBitrate) {
            var7 = false;
         } else {
            var7 = true;
         }

         this.isWithinMinConstraints = var7;
         this.isWithinRendererCapabilities = DefaultTrackSelector.isSupported(var5, false);
         this.bitrate = this.format.bitrate;
         this.pixelCount = this.format.getPixelCount();
         this.preferredRoleFlagsScore = DefaultTrackSelector.getRoleFlagMatchScore(this.format.roleFlags, var4.preferredVideoRoleFlags);
         if (this.format.roleFlags != 0 && (this.format.roleFlags & 1) == 0) {
            var7 = false;
         } else {
            var7 = true;
         }

         this.hasMainOrNoRoleFlag = var7;
         int var8 = Integer.MAX_VALUE;
         var1 = 0;

         while (true) {
            var6 = var8;
            if (var1 >= var4.preferredVideoMimeTypes.size()) {
               break;
            }

            if (this.format.sampleMimeType != null && this.format.sampleMimeType.equals(var4.preferredVideoMimeTypes.get(var1))) {
               var6 = var1;
               break;
            }

            var1++;
         }

         this.preferredMimeTypeMatchIndex = var6;
         if (-CC.getDecoderSupport(var5) == 128) {
            var7 = true;
         } else {
            var7 = false;
         }

         this.usesPrimaryDecoder = var7;
         if (-CC.getHardwareAccelerationSupport(var5) == 64) {
            var7 = var10;
         } else {
            var7 = false;
         }

         this.usesHardwareAcceleration = var7;
         this.codecPreferenceScore = DefaultTrackSelector.getVideoCodecPreferenceScore(this.format.sampleMimeType);
         this.selectionEligibility = this.evaluateSelectionEligibility(var5, var12);
      }

      private static int compareNonQualityPreferences(DefaultTrackSelector.VideoTrackInfo var0, DefaultTrackSelector.VideoTrackInfo var1) {
         ComparisonChain var3 = ComparisonChain.start()
            .compareFalseFirst(var0.isWithinRendererCapabilities, var1.isWithinRendererCapabilities)
            .compare(var0.preferredRoleFlagsScore, var1.preferredRoleFlagsScore)
            .compareFalseFirst(var0.hasMainOrNoRoleFlag, var1.hasMainOrNoRoleFlag)
            .compareFalseFirst(var0.isWithinMaxConstraints, var1.isWithinMaxConstraints)
            .compareFalseFirst(var0.isWithinMinConstraints, var1.isWithinMinConstraints)
            .compare(var0.preferredMimeTypeMatchIndex, var1.preferredMimeTypeMatchIndex, Ordering.natural().reverse())
            .compareFalseFirst(var0.usesPrimaryDecoder, var1.usesPrimaryDecoder)
            .compareFalseFirst(var0.usesHardwareAcceleration, var1.usesHardwareAcceleration);
         ComparisonChain var2 = var3;
         if (var0.usesPrimaryDecoder) {
            var2 = var3;
            if (var0.usesHardwareAcceleration) {
               var2 = var3.compare(var0.codecPreferenceScore, var1.codecPreferenceScore);
            }
         }

         return var2.result();
      }

      private static int compareQualityPreferences(DefaultTrackSelector.VideoTrackInfo var0, DefaultTrackSelector.VideoTrackInfo var1) {
         Ordering var4;
         if (var0.isWithinMaxConstraints && var0.isWithinRendererCapabilities) {
            var4 = DefaultTrackSelector.FORMAT_VALUE_ORDERING;
         } else {
            var4 = DefaultTrackSelector.FORMAT_VALUE_ORDERING.reverse();
         }

         ComparisonChain var6 = ComparisonChain.start();
         int var2 = var0.bitrate;
         int var3 = var1.bitrate;
         Ordering var5;
         if (var0.parameters.forceLowestBitrate) {
            var5 = DefaultTrackSelector.FORMAT_VALUE_ORDERING.reverse();
         } else {
            var5 = DefaultTrackSelector.NO_ORDER;
         }

         return var6.compare(var2, var3, var5).compare(var0.pixelCount, var1.pixelCount, var4).compare(var0.bitrate, var1.bitrate, var4).result();
      }

      public static int compareSelections(List<DefaultTrackSelector.VideoTrackInfo> var0, List<DefaultTrackSelector.VideoTrackInfo> var1) {
         return ComparisonChain.start()
            .compare(
               (DefaultTrackSelector.VideoTrackInfo)Collections.max(var0, DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda0.INSTANCE),
               (DefaultTrackSelector.VideoTrackInfo)Collections.max(var1, DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda0.INSTANCE),
               DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda0.INSTANCE
            )
            .compare(var0.size(), var1.size())
            .compare(
               (DefaultTrackSelector.VideoTrackInfo)Collections.max(var0, DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda1.INSTANCE),
               (DefaultTrackSelector.VideoTrackInfo)Collections.max(var1, DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda1.INSTANCE),
               DefaultTrackSelector$VideoTrackInfo$$ExternalSyntheticLambda1.INSTANCE
            )
            .result();
      }

      public static ImmutableList<DefaultTrackSelector.VideoTrackInfo> createForTrackGroup(
         int var0, TrackGroup var1, DefaultTrackSelector.Parameters var2, int[] var3, int var4
      ) {
         int var6 = DefaultTrackSelector.getMaxVideoPixelsToRetainForViewport(var1, var2.viewportWidth, var2.viewportHeight, var2.viewportOrientationMayChange);
         ImmutableList.Builder var9 = ImmutableList.builder();

         for (int var5 = 0; var5 < var1.length; var5++) {
            int var7 = var1.getFormat(var5).getPixelCount();
            boolean var8;
            if (var6 == Integer.MAX_VALUE || var7 != -1 && var7 <= var6) {
               var8 = true;
            } else {
               var8 = false;
            }

            var9.add(new DefaultTrackSelector.VideoTrackInfo(var0, var1, var5, var2, var3[var5], var4, var8));
         }

         return var9.build();
      }

      private int evaluateSelectionEligibility(int var1, int var2) {
         if ((this.format.roleFlags & 16384) != 0) {
            return 0;
         } else if (!DefaultTrackSelector.isSupported(var1, this.parameters.exceedRendererCapabilitiesIfNecessary)) {
            return 0;
         } else if (!this.isWithinMaxConstraints && !this.parameters.exceedVideoConstraintsIfNecessary) {
            return 0;
         } else {
            byte var3;
            if (DefaultTrackSelector.isSupported(var1, false)
               && this.isWithinMinConstraints
               && this.isWithinMaxConstraints
               && this.format.bitrate != -1
               && !this.parameters.forceHighestSupportedBitrate
               && !this.parameters.forceLowestBitrate
               && (var1 & var2) != 0) {
               var3 = 2;
            } else {
               var3 = 1;
            }

            return var3;
         }
      }

      @Override
      public int getSelectionEligibility() {
         return this.selectionEligibility;
      }

      public boolean isCompatibleForAdaptationWith(DefaultTrackSelector.VideoTrackInfo var1) {
         boolean var2;
         if ((this.allowMixedMimeTypes || Util.areEqual(this.format.sampleMimeType, var1.format.sampleMimeType))
            && (
               this.parameters.allowVideoMixedDecoderSupportAdaptiveness
                  || this.usesPrimaryDecoder == var1.usesPrimaryDecoder && this.usesHardwareAcceleration == var1.usesHardwareAcceleration
            )) {
            var2 = true;
         } else {
            var2 = false;
         }

         return var2;
      }
   }
}
