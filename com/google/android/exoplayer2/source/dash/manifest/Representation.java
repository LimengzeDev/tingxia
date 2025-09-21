package com.google.android.exoplayer2.source.dash.manifest;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.source.dash.DashSegmentIndex;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.collect.ImmutableList;
import java.util.Collections;
import java.util.List;

public abstract class Representation {
   public static final long REVISION_ID_DEFAULT = -1L;
   public final ImmutableList<BaseUrl> baseUrls;
   public final List<Descriptor> essentialProperties;
   public final Format format;
   public final List<Descriptor> inbandEventStreams;
   private final RangedUri initializationUri;
   public final long presentationTimeOffsetUs;
   public final long revisionId;
   public final List<Descriptor> supplementalProperties;

   private Representation(long var1, Format var3, List<BaseUrl> var4, SegmentBase var5, List<Descriptor> var6, List<Descriptor> var7, List<Descriptor> var8) {
      Assertions.checkArgument(var4.isEmpty() ^ true);
      this.revisionId = var1;
      this.format = var3;
      this.baseUrls = ImmutableList.copyOf(var4);
      List var9;
      if (var6 == null) {
         var9 = Collections.emptyList();
      } else {
         var9 = Collections.unmodifiableList(var6);
      }

      this.inbandEventStreams = var9;
      this.essentialProperties = var7;
      this.supplementalProperties = var8;
      this.initializationUri = var5.getInitialization(this);
      this.presentationTimeOffsetUs = var5.getPresentationTimeOffsetUs();
   }

   public static Representation newInstance(long var0, Format var2, List<BaseUrl> var3, SegmentBase var4) {
      return newInstance(var0, var2, var3, var4, null, ImmutableList.of(), ImmutableList.of(), null);
   }

   public static Representation newInstance(
      long var0, Format var2, List<BaseUrl> var3, SegmentBase var4, List<Descriptor> var5, List<Descriptor> var6, List<Descriptor> var7, String var8
   ) {
      if (var4 instanceof SegmentBase.SingleSegmentBase) {
         return new Representation.SingleSegmentRepresentation(var0, var2, var3, (SegmentBase.SingleSegmentBase)var4, var5, var6, var7, var8, -1L);
      } else if (var4 instanceof SegmentBase.MultiSegmentBase) {
         return new Representation.MultiSegmentRepresentation(var0, var2, var3, (SegmentBase.MultiSegmentBase)var4, var5, var6, var7);
      } else {
         throw new IllegalArgumentException("segmentBase must be of type SingleSegmentBase or MultiSegmentBase");
      }
   }

   public abstract String getCacheKey();

   public abstract DashSegmentIndex getIndex();

   public abstract RangedUri getIndexUri();

   public RangedUri getInitializationUri() {
      return this.initializationUri;
   }

   public static class MultiSegmentRepresentation extends Representation implements DashSegmentIndex {
      final SegmentBase.MultiSegmentBase segmentBase;

      public MultiSegmentRepresentation(
         long var1, Format var3, List<BaseUrl> var4, SegmentBase.MultiSegmentBase var5, List<Descriptor> var6, List<Descriptor> var7, List<Descriptor> var8
      ) {
         super(var1, var3, var4, var5, var6, var7, var8);
         this.segmentBase = var5;
      }

      @Override
      public long getAvailableSegmentCount(long var1, long var3) {
         return this.segmentBase.getAvailableSegmentCount(var1, var3);
      }

      @Override
      public String getCacheKey() {
         return null;
      }

      @Override
      public long getDurationUs(long var1, long var3) {
         return this.segmentBase.getSegmentDurationUs(var1, var3);
      }

      @Override
      public long getFirstAvailableSegmentNum(long var1, long var3) {
         return this.segmentBase.getFirstAvailableSegmentNum(var1, var3);
      }

      @Override
      public long getFirstSegmentNum() {
         return this.segmentBase.getFirstSegmentNum();
      }

      @Override
      public DashSegmentIndex getIndex() {
         return this;
      }

      @Override
      public RangedUri getIndexUri() {
         return null;
      }

      @Override
      public long getNextSegmentAvailableTimeUs(long var1, long var3) {
         return this.segmentBase.getNextSegmentAvailableTimeUs(var1, var3);
      }

      @Override
      public long getSegmentCount(long var1) {
         return this.segmentBase.getSegmentCount(var1);
      }

      @Override
      public long getSegmentNum(long var1, long var3) {
         return this.segmentBase.getSegmentNum(var1, var3);
      }

      @Override
      public RangedUri getSegmentUrl(long var1) {
         return this.segmentBase.getSegmentUrl(this, var1);
      }

      @Override
      public long getTimeUs(long var1) {
         return this.segmentBase.getSegmentTimeUs(var1);
      }

      @Override
      public boolean isExplicit() {
         return this.segmentBase.isExplicit();
      }
   }

   public static class SingleSegmentRepresentation extends Representation {
      private final String cacheKey;
      public final long contentLength;
      private final RangedUri indexUri;
      private final SingleSegmentIndex segmentIndex;
      public final Uri uri;

      public SingleSegmentRepresentation(
         long var1,
         Format var3,
         List<BaseUrl> var4,
         SegmentBase.SingleSegmentBase var5,
         List<Descriptor> var6,
         List<Descriptor> var7,
         List<Descriptor> var8,
         String var9,
         long var10
      ) {
         super(var1, var3, var4, var5, var6, var7, var8);
         this.uri = Uri.parse(((BaseUrl)var4.get(0)).url);
         RangedUri var12 = var5.getIndex();
         this.indexUri = var12;
         this.cacheKey = var9;
         this.contentLength = var10;
         SingleSegmentIndex var13;
         if (var12 != null) {
            var13 = null;
         } else {
            var13 = new SingleSegmentIndex(new RangedUri(null, 0L, var10));
         }

         this.segmentIndex = var13;
      }

      public static Representation.SingleSegmentRepresentation newInstance(
         long var0, Format var2, String var3, long var4, long var6, long var8, long var10, List<Descriptor> var12, String var13, long var14
      ) {
         SegmentBase.SingleSegmentBase var16 = new SegmentBase.SingleSegmentBase(new RangedUri(null, var4, var6 - var4 + 1L), 1L, 0L, var8, var10 - var8 + 1L);
         return new Representation.SingleSegmentRepresentation(
            var0, var2, ImmutableList.of(new BaseUrl(var3)), var16, var12, ImmutableList.of(), ImmutableList.of(), var13, var14
         );
      }

      @Override
      public String getCacheKey() {
         return this.cacheKey;
      }

      @Override
      public DashSegmentIndex getIndex() {
         return this.segmentIndex;
      }

      @Override
      public RangedUri getIndexUri() {
         return this.indexUri;
      }
   }
}
