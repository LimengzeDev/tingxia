package com.google.android.exoplayer2.source.hls.playlist;

import android.net.Uri;
import com.google.android.exoplayer2.drm.DrmInitData;
import com.google.android.exoplayer2.offline.StreamKey;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.ImmutableMap;
import com.google.common.collect.Iterables;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public final class HlsMediaPlaylist extends HlsPlaylist {
   public static final int PLAYLIST_TYPE_EVENT = 2;
   public static final int PLAYLIST_TYPE_UNKNOWN = 0;
   public static final int PLAYLIST_TYPE_VOD = 1;
   public final int discontinuitySequence;
   public final long durationUs;
   public final boolean hasDiscontinuitySequence;
   public final boolean hasEndTag;
   public final boolean hasPositiveStartOffset;
   public final boolean hasProgramDateTime;
   public final long mediaSequence;
   public final long partTargetDurationUs;
   public final int playlistType;
   public final boolean preciseStart;
   public final DrmInitData protectionSchemes;
   public final Map<Uri, HlsMediaPlaylist.RenditionReport> renditionReports;
   public final List<HlsMediaPlaylist.Segment> segments;
   public final HlsMediaPlaylist.ServerControl serverControl;
   public final long startOffsetUs;
   public final long startTimeUs;
   public final long targetDurationUs;
   public final List<HlsMediaPlaylist.Part> trailingParts;
   public final int version;

   public HlsMediaPlaylist(
      int var1,
      String var2,
      List<String> var3,
      long var4,
      boolean var6,
      long var7,
      boolean var9,
      int var10,
      long var11,
      int var13,
      long var14,
      long var16,
      boolean var18,
      boolean var19,
      boolean var20,
      DrmInitData var21,
      List<HlsMediaPlaylist.Segment> var22,
      List<HlsMediaPlaylist.Part> var23,
      HlsMediaPlaylist.ServerControl var24,
      Map<Uri, HlsMediaPlaylist.RenditionReport> var25
   ) {
      super(var2, var3, var18);
      this.playlistType = var1;
      this.startTimeUs = var7;
      this.preciseStart = var6;
      this.hasDiscontinuitySequence = var9;
      this.discontinuitySequence = var10;
      this.mediaSequence = var11;
      this.version = var13;
      this.targetDurationUs = var14;
      this.partTargetDurationUs = var16;
      this.hasEndTag = var19;
      this.hasProgramDateTime = var20;
      this.protectionSchemes = var21;
      this.segments = ImmutableList.copyOf(var22);
      this.trailingParts = ImmutableList.copyOf(var23);
      this.renditionReports = ImmutableMap.copyOf(var25);
      if (!var23.isEmpty()) {
         HlsMediaPlaylist.Part var26 = (HlsMediaPlaylist.Part)Iterables.getLast(var23);
         this.durationUs = var26.relativeStartTimeUs + var26.durationUs;
      } else if (!var22.isEmpty()) {
         HlsMediaPlaylist.Segment var27 = (HlsMediaPlaylist.Segment)Iterables.getLast(var22);
         this.durationUs = var27.relativeStartTimeUs + var27.durationUs;
      } else {
         this.durationUs = 0L;
      }

      var7 = -9223372036854775807L;
      if (var4 != -9223372036854775807L) {
         if (var4 >= 0L) {
            var7 = Math.min(this.durationUs, var4);
         } else {
            var7 = Math.max(0L, this.durationUs + var4);
         }
      }

      this.startOffsetUs = var7;
      if (var4 >= 0L) {
         var6 = true;
      } else {
         var6 = false;
      }

      this.hasPositiveStartOffset = var6;
      this.serverControl = var24;
   }

   public HlsMediaPlaylist copy(List<StreamKey> var1) {
      return this;
   }

   public HlsMediaPlaylist copyWith(long var1, int var3) {
      return new HlsMediaPlaylist(
         this.playlistType,
         this.baseUri,
         this.tags,
         this.startOffsetUs,
         this.preciseStart,
         var1,
         true,
         var3,
         this.mediaSequence,
         this.version,
         this.targetDurationUs,
         this.partTargetDurationUs,
         this.hasIndependentSegments,
         this.hasEndTag,
         this.hasProgramDateTime,
         this.protectionSchemes,
         this.segments,
         this.trailingParts,
         this.serverControl,
         this.renditionReports
      );
   }

   public HlsMediaPlaylist copyWithEndTag() {
      return this.hasEndTag
         ? this
         : new HlsMediaPlaylist(
            this.playlistType,
            this.baseUri,
            this.tags,
            this.startOffsetUs,
            this.preciseStart,
            this.startTimeUs,
            this.hasDiscontinuitySequence,
            this.discontinuitySequence,
            this.mediaSequence,
            this.version,
            this.targetDurationUs,
            this.partTargetDurationUs,
            this.hasIndependentSegments,
            true,
            this.hasProgramDateTime,
            this.protectionSchemes,
            this.segments,
            this.trailingParts,
            this.serverControl,
            this.renditionReports
         );
   }

   public long getEndTimeUs() {
      return this.startTimeUs + this.durationUs;
   }

   public boolean isNewerThan(HlsMediaPlaylist var1) {
      boolean var10 = true;
      boolean var9 = true;
      boolean var8 = var10;
      if (var1 != null) {
         long var6 = this.mediaSequence;
         long var4 = var1.mediaSequence;
         if (var6 > var4) {
            var8 = var10;
         } else {
            if (var6 < var4) {
               return false;
            }

            int var2 = this.segments.size() - var1.segments.size();
            if (var2 != 0) {
               if (var2 > 0) {
                  var8 = var9;
               } else {
                  var8 = false;
               }

               return var8;
            }

            var2 = this.trailingParts.size();
            int var3 = var1.trailingParts.size();
            var8 = var10;
            if (var2 <= var3) {
               if (var2 == var3 && this.hasEndTag && !var1.hasEndTag) {
                  var8 = var10;
               } else {
                  var8 = false;
               }
            }
         }
      }

      return var8;
   }

   public static final class Part extends HlsMediaPlaylist.SegmentBase {
      public final boolean isIndependent;
      public final boolean isPreload;

      public Part(
         String var1,
         HlsMediaPlaylist.Segment var2,
         long var3,
         int var5,
         long var6,
         DrmInitData var8,
         String var9,
         String var10,
         long var11,
         long var13,
         boolean var15,
         boolean var16,
         boolean var17
      ) {
         super(var1, var2, var3, var5, var6, var8, var9, var10, var11, var13, var15);
         this.isIndependent = var16;
         this.isPreload = var17;
      }

      public HlsMediaPlaylist.Part copyWith(long var1, int var3) {
         return new HlsMediaPlaylist.Part(
            this.url,
            this.initializationSegment,
            this.durationUs,
            var3,
            var1,
            this.drmInitData,
            this.fullSegmentEncryptionKeyUri,
            this.encryptionIV,
            this.byteRangeOffset,
            this.byteRangeLength,
            this.hasGapTag,
            this.isIndependent,
            this.isPreload
         );
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface PlaylistType {
   }

   public static final class RenditionReport {
      public final long lastMediaSequence;
      public final int lastPartIndex;
      public final Uri playlistUri;

      public RenditionReport(Uri var1, long var2, int var4) {
         this.playlistUri = var1;
         this.lastMediaSequence = var2;
         this.lastPartIndex = var4;
      }
   }

   public static final class Segment extends HlsMediaPlaylist.SegmentBase {
      public final List<HlsMediaPlaylist.Part> parts;
      public final String title;

      public Segment(String var1, long var2, long var4, String var6, String var7) {
         this(var1, null, "", 0L, -1, -9223372036854775807L, null, var6, var7, var2, var4, false, ImmutableList.of());
      }

      public Segment(
         String var1,
         HlsMediaPlaylist.Segment var2,
         String var3,
         long var4,
         int var6,
         long var7,
         DrmInitData var9,
         String var10,
         String var11,
         long var12,
         long var14,
         boolean var16,
         List<HlsMediaPlaylist.Part> var17
      ) {
         super(var1, var2, var4, var6, var7, var9, var10, var11, var12, var14, var16);
         this.title = var3;
         this.parts = ImmutableList.copyOf(var17);
      }

      public HlsMediaPlaylist.Segment copyWith(long var1, int var3) {
         ArrayList var7 = new ArrayList();
         int var4 = 0;

         for (long var5 = var1; var4 < this.parts.size(); var4++) {
            HlsMediaPlaylist.Part var8 = this.parts.get(var4);
            var7.add(var8.copyWith(var5, var3));
            var5 += var8.durationUs;
         }

         return new HlsMediaPlaylist.Segment(
            this.url,
            this.initializationSegment,
            this.title,
            this.durationUs,
            var3,
            var1,
            this.drmInitData,
            this.fullSegmentEncryptionKeyUri,
            this.encryptionIV,
            this.byteRangeOffset,
            this.byteRangeLength,
            this.hasGapTag,
            var7
         );
      }
   }

   public static class SegmentBase implements Comparable<Long> {
      public final long byteRangeLength;
      public final long byteRangeOffset;
      public final DrmInitData drmInitData;
      public final long durationUs;
      public final String encryptionIV;
      public final String fullSegmentEncryptionKeyUri;
      public final boolean hasGapTag;
      public final HlsMediaPlaylist.Segment initializationSegment;
      public final int relativeDiscontinuitySequence;
      public final long relativeStartTimeUs;
      public final String url;

      private SegmentBase(
         String var1,
         HlsMediaPlaylist.Segment var2,
         long var3,
         int var5,
         long var6,
         DrmInitData var8,
         String var9,
         String var10,
         long var11,
         long var13,
         boolean var15
      ) {
         this.url = var1;
         this.initializationSegment = var2;
         this.durationUs = var3;
         this.relativeDiscontinuitySequence = var5;
         this.relativeStartTimeUs = var6;
         this.drmInitData = var8;
         this.fullSegmentEncryptionKeyUri = var9;
         this.encryptionIV = var10;
         this.byteRangeOffset = var11;
         this.byteRangeLength = var13;
         this.hasGapTag = var15;
      }

      public int compareTo(Long var1) {
         byte var2;
         if (this.relativeStartTimeUs > var1) {
            var2 = 1;
         } else if (this.relativeStartTimeUs < var1) {
            var2 = -1;
         } else {
            var2 = 0;
         }

         return var2;
      }
   }

   public static final class ServerControl {
      public final boolean canBlockReload;
      public final boolean canSkipDateRanges;
      public final long holdBackUs;
      public final long partHoldBackUs;
      public final long skipUntilUs;

      public ServerControl(long var1, boolean var3, long var4, long var6, boolean var8) {
         this.skipUntilUs = var1;
         this.canSkipDateRanges = var3;
         this.holdBackUs = var4;
         this.partHoldBackUs = var6;
         this.canBlockReload = var8;
      }
   }
}
