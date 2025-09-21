package com.google.android.exoplayer2.trackselection;

import android.util.Pair;
import com.google.android.exoplayer2.ExoPlaybackException;
import com.google.android.exoplayer2.RendererCapabilities;
import com.google.android.exoplayer2.RendererConfiguration;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.TracksInfo;
import com.google.android.exoplayer2.RendererCapabilities.-CC;
import com.google.android.exoplayer2.TracksInfo.TrackGroupInfo;
import com.google.android.exoplayer2.source.TrackGroup;
import com.google.android.exoplayer2.source.TrackGroupArray;
import com.google.android.exoplayer2.source.MediaSource.MediaPeriodId;
import com.google.android.exoplayer2.util.MimeTypes;
import com.google.android.exoplayer2.util.Util;
import com.google.common.collect.ImmutableList;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Arrays;

public abstract class MappingTrackSelector extends TrackSelector {
   private MappingTrackSelector.MappedTrackInfo currentMappedTrackInfo;

   static TracksInfo buildTracksInfo(TrackSelection[] var0, MappingTrackSelector.MappedTrackInfo var1) {
      ImmutableList.Builder var6 = new ImmutableList.Builder();

      for (int var2 = 0; var2 < var1.getRendererCount(); var2++) {
         TrackGroupArray var8 = var1.getTrackGroups(var2);
         TrackSelection var7 = var0[var2];

         for (int var3 = 0; var3 < var8.length; var3++) {
            TrackGroup var11 = var8.get(var3);
            int[] var10 = new int[var11.length];
            boolean[] var9 = new boolean[var11.length];

            for (int var4 = 0; var4 < var11.length; var4++) {
               var10[var4] = var1.getTrackSupport(var2, var3, var4);
               boolean var5;
               if (var7 != null && var7.getTrackGroup().equals(var11) && var7.indexOf(var4) != -1) {
                  var5 = true;
               } else {
                  var5 = false;
               }

               var9[var4] = var5;
            }

            var6.add(new TrackGroupInfo(var11, var10, var1.getRendererType(var2), var9));
         }
      }

      TrackGroupArray var15 = var1.getUnmappedTrackGroups();

      for (int var14 = 0; var14 < var15.length; var14++) {
         TrackGroup var12 = var15.get(var14);
         int[] var13 = new int[var12.length];
         Arrays.fill(var13, 0);
         var6.add(new TrackGroupInfo(var12, var13, MimeTypes.getTrackType(var12.getFormat(0).sampleMimeType), new boolean[var12.length]));
      }

      return new TracksInfo(var6.build());
   }

   private static int findRenderer(RendererCapabilities[] var0, TrackGroup var1, int[] var2, boolean var3) throws ExoPlaybackException {
      int var9 = var0.length;
      int var4 = 0;
      int var8 = 0;
      boolean var7 = true;

      while (var4 < var0.length) {
         RendererCapabilities var13 = var0[var4];
         int var6 = 0;

         int var5;
         for (var5 = 0; var6 < var1.length; var6++) {
            var5 = Math.max(var5, -CC.getFormatSupport(var13.supportsFormat(var1.getFormat(var6))));
         }

         boolean var14;
         if (var2[var4] == 0) {
            var14 = true;
         } else {
            var14 = false;
         }

         boolean var10;
         int var11;
         int var12;
         label39: {
            if (var5 <= var8) {
               var12 = var9;
               var11 = var8;
               var10 = var7;
               if (var5 != var8) {
                  break label39;
               }

               var12 = var9;
               var11 = var8;
               var10 = var7;
               if (!var3) {
                  break label39;
               }

               var12 = var9;
               var11 = var8;
               var10 = var7;
               if (var7) {
                  break label39;
               }

               var12 = var9;
               var11 = var8;
               var10 = var7;
               if (!var14) {
                  break label39;
               }
            }

            var12 = var4;
            var10 = var14;
            var11 = var5;
         }

         var4++;
         var9 = var12;
         var8 = var11;
         var7 = var10;
      }

      return var9;
   }

   private static int[] getFormatSupport(RendererCapabilities var0, TrackGroup var1) throws ExoPlaybackException {
      int[] var3 = new int[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var3[var2] = var0.supportsFormat(var1.getFormat(var2));
      }

      return var3;
   }

   private static int[] getMixedMimeTypeAdaptationSupports(RendererCapabilities[] var0) throws ExoPlaybackException {
      int var2 = var0.length;
      int[] var3 = new int[var2];

      for (int var1 = 0; var1 < var2; var1++) {
         var3[var1] = var0[var1].supportsMixedMimeTypeAdaptation();
      }

      return var3;
   }

   public final MappingTrackSelector.MappedTrackInfo getCurrentMappedTrackInfo() {
      return this.currentMappedTrackInfo;
   }

   @Override
   public final void onSelectionActivated(Object var1) {
      this.currentMappedTrackInfo = (MappingTrackSelector.MappedTrackInfo)var1;
   }

   protected abstract Pair<RendererConfiguration[], ExoTrackSelection[]> selectTracks(
      MappingTrackSelector.MappedTrackInfo var1, int[][][] var2, int[] var3, MediaPeriodId var4, Timeline var5
   ) throws ExoPlaybackException;

   @Override
   public final TrackSelectorResult selectTracks(RendererCapabilities[] var1, TrackGroupArray var2, MediaPeriodId var3, Timeline var4) throws ExoPlaybackException {
      int[] var14 = new int[var1.length + 1];
      int var7 = var1.length + 1;
      TrackGroup[][] var13 = new TrackGroup[var7][];
      int[][][] var11 = new int[var1.length + 1][][];
      int var6 = 0;

      for (int var5 = 0; var5 < var7; var5++) {
         var13[var5] = new TrackGroup[var2.length];
         var11[var5] = new int[var2.length][];
      }

      int[] var12 = getMixedMimeTypeAdaptationSupports(var1);

      for (int var20 = 0; var20 < var2.length; var20++) {
         TrackGroup var15 = var2.get(var20);
         boolean var9;
         if (MimeTypes.getTrackType(var15.getFormat(0).sampleMimeType) == 5) {
            var9 = true;
         } else {
            var9 = false;
         }

         var7 = findRenderer(var1, var15, var14, var9);
         int[] var10;
         if (var7 == var1.length) {
            var10 = new int[var15.length];
         } else {
            var10 = getFormatSupport(var1[var7], var15);
         }

         int var8 = var14[var7];
         var13[var7][var8] = var15;
         var11[var7][var8] = var10;
         var14[var7]++;
      }

      TrackGroupArray[] var17 = new TrackGroupArray[var1.length];
      String[] var26 = new String[var1.length];
      int[] var25 = new int[var1.length];

      for (int var21 = var6; var21 < var1.length; var21++) {
         var6 = var14[var21];
         var17[var21] = new TrackGroupArray(Util.nullSafeArrayCopy(var13[var21], var6));
         var11[var21] = Util.nullSafeArrayCopy(var11[var21], var6);
         var26[var21] = var1[var21].getName();
         var25[var21] = var1[var21].getTrackType();
      }

      int var22 = var14[var1.length];
      MappingTrackSelector.MappedTrackInfo var16 = new MappingTrackSelector.MappedTrackInfo(
         var26, var25, var17, var12, var11, new TrackGroupArray(Util.nullSafeArrayCopy(var13[var1.length], var22))
      );
      Pair var19 = this.selectTracks(var16, var11, var12, var3, var4);
      TracksInfo var18 = buildTracksInfo((TrackSelection[])var19.second, var16);
      return new TrackSelectorResult((RendererConfiguration[])var19.first, (ExoTrackSelection[])var19.second, var18, var16);
   }

   public static final class MappedTrackInfo {
      public static final int RENDERER_SUPPORT_EXCEEDS_CAPABILITIES_TRACKS = 2;
      public static final int RENDERER_SUPPORT_NO_TRACKS = 0;
      public static final int RENDERER_SUPPORT_PLAYABLE_TRACKS = 3;
      public static final int RENDERER_SUPPORT_UNSUPPORTED_TRACKS = 1;
      private final int rendererCount;
      private final int[][][] rendererFormatSupports;
      private final int[] rendererMixedMimeTypeAdaptiveSupports;
      private final String[] rendererNames;
      private final TrackGroupArray[] rendererTrackGroups;
      private final int[] rendererTrackTypes;
      private final TrackGroupArray unmappedTrackGroups;

      MappedTrackInfo(String[] var1, int[] var2, TrackGroupArray[] var3, int[] var4, int[][][] var5, TrackGroupArray var6) {
         this.rendererNames = var1;
         this.rendererTrackTypes = var2;
         this.rendererTrackGroups = var3;
         this.rendererFormatSupports = var5;
         this.rendererMixedMimeTypeAdaptiveSupports = var4;
         this.unmappedTrackGroups = var6;
         this.rendererCount = var2.length;
      }

      public int getAdaptiveSupport(int var1, int var2, boolean var3) {
         int var7 = this.rendererTrackGroups[var1].get(var2).length;
         int[] var9 = new int[var7];
         int var5 = 0;
         int var4 = 0;

         while (var5 < var7) {
            int var6;
            label19: {
               int var8 = this.getTrackSupport(var1, var2, var5);
               if (var8 != 4) {
                  var6 = var4;
                  if (!var3) {
                     break label19;
                  }

                  var6 = var4;
                  if (var8 != 3) {
                     break label19;
                  }
               }

               var9[var4] = var5;
               var6 = var4 + 1;
            }

            var5++;
            var4 = var6;
         }

         return this.getAdaptiveSupport(var1, var2, Arrays.copyOf(var9, var4));
      }

      public int getAdaptiveSupport(int var1, int var2, int[] var3) {
         int var7 = 0;
         String var9 = null;
         boolean var6 = false;
         int var5 = 0;

         int var4;
         for (var4 = 16; var7 < var3.length; var5++) {
            int var8 = var3[var7];
            String var10 = this.rendererTrackGroups[var1].get(var2).getFormat(var8).sampleMimeType;
            if (var5 == 0) {
               var9 = var10;
            } else {
               var6 |= Util.areEqual(var9, var10) ^ true;
            }

            var4 = Math.min(var4, -CC.getAdaptiveSupport(this.rendererFormatSupports[var1][var2][var7]));
            var7++;
         }

         var2 = var4;
         if (var6) {
            var2 = Math.min(var4, this.rendererMixedMimeTypeAdaptiveSupports[var1]);
         }

         return var2;
      }

      public int getCapabilities(int var1, int var2, int var3) {
         return this.rendererFormatSupports[var1][var2][var3];
      }

      public int getRendererCount() {
         return this.rendererCount;
      }

      public String getRendererName(int var1) {
         return this.rendererNames[var1];
      }

      public int getRendererSupport(int var1) {
         int[][] var8 = this.rendererFormatSupports[var1];
         int var5 = var8.length;
         var1 = 0;

         int var2;
         for (var2 = 0; var1 < var5; var1++) {
            int[] var9 = var8[var1];
            int var6 = var9.length;

            for (int var3 = 0; var3 < var6; var3++) {
               int var7 = -CC.getFormatSupport(var9[var3]);
               byte var4 = 2;
               if (var7 != 0 && var7 != 1 && var7 != 2) {
                  if (var7 != 3) {
                     if (var7 == 4) {
                        return 3;
                     }

                     throw new IllegalStateException();
                  }
               } else {
                  var4 = 1;
               }

               var2 = Math.max(var2, var4);
            }
         }

         return var2;
      }

      public int getRendererType(int var1) {
         return this.rendererTrackTypes[var1];
      }

      public TrackGroupArray getTrackGroups(int var1) {
         return this.rendererTrackGroups[var1];
      }

      public int getTrackSupport(int var1, int var2, int var3) {
         return -CC.getFormatSupport(this.getCapabilities(var1, var2, var3));
      }

      public int getTypeSupport(int var1) {
         int var4 = 0;
         int var2 = 0;

         while (var4 < this.rendererCount) {
            int var3 = var2;
            if (this.rendererTrackTypes[var4] == var1) {
               var3 = Math.max(var2, this.getRendererSupport(var4));
            }

            var4++;
            var2 = var3;
         }

         return var2;
      }

      public TrackGroupArray getUnmappedTrackGroups() {
         return this.unmappedTrackGroups;
      }

      @Documented
      @Retention(RetentionPolicy.SOURCE)
      @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
      public @interface RendererSupport {
      }
   }
}
