package com.google.android.exoplayer2.source;

import android.net.Uri;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.DataSpec;
import com.google.android.exoplayer2.upstream.DefaultLoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.upstream.DataSpec.Builder;
import com.google.android.exoplayer2.util.Assertions;
import com.google.common.base.MoreObjects;
import com.google.common.collect.ImmutableList;

public final class SingleSampleMediaSource extends BaseMediaSource {
   private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
   private final DataSpec dataSpec;
   private final long durationUs;
   private final Format format;
   private final LoadErrorHandlingPolicy loadErrorHandlingPolicy;
   private final MediaItem mediaItem;
   private final Timeline timeline;
   private TransferListener transferListener;
   private final boolean treatLoadErrorsAsEndOfStream;

   private SingleSampleMediaSource(
      String var1,
      MediaItem.SubtitleConfiguration var2,
      com.google.android.exoplayer2.upstream.DataSource.Factory var3,
      long var4,
      LoadErrorHandlingPolicy var6,
      boolean var7,
      Object var8
   ) {
      this.dataSourceFactory = var3;
      this.durationUs = var4;
      this.loadErrorHandlingPolicy = var6;
      this.treatLoadErrorsAsEndOfStream = var7;
      MediaItem var10 = new MediaItem.Builder()
         .setUri(Uri.EMPTY)
         .setMediaId(var2.uri.toString())
         .setSubtitleConfigurations(ImmutableList.of(var2))
         .setTag(var8)
         .build();
      this.mediaItem = var10;
      Format.Builder var9 = new Format.Builder()
         .setSampleMimeType((String)MoreObjects.firstNonNull(var2.mimeType, "text/x-unknown"))
         .setLanguage(var2.language)
         .setSelectionFlags(var2.selectionFlags)
         .setRoleFlags(var2.roleFlags)
         .setLabel(var2.label);
      if (var2.id != null) {
         var1 = var2.id;
      }

      this.format = var9.setId(var1).build();
      this.dataSpec = new Builder().setUri(var2.uri).setFlags(1).build();
      this.timeline = new SinglePeriodTimeline(var4, true, false, false, null, var10);
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      return new SingleSampleMediaPeriod(
         this.dataSpec,
         this.dataSourceFactory,
         this.transferListener,
         this.format,
         this.durationUs,
         this.loadErrorHandlingPolicy,
         this.createEventDispatcher(var1),
         this.treatLoadErrorsAsEndOfStream
      );
   }

   @Override
   public MediaItem getMediaItem() {
      return this.mediaItem;
   }

   @Override
   public void maybeThrowSourceInfoRefreshError() {
   }

   @Override
   protected void prepareSourceInternal(TransferListener var1) {
      this.transferListener = var1;
      this.refreshSourceInfo(this.timeline);
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      ((SingleSampleMediaPeriod)var1).release();
   }

   @Override
   protected void releaseSourceInternal() {
   }

   public static final class Factory {
      private final com.google.android.exoplayer2.upstream.DataSource.Factory dataSourceFactory;
      private LoadErrorHandlingPolicy loadErrorHandlingPolicy;
      private Object tag;
      private String trackId;
      private boolean treatLoadErrorsAsEndOfStream;

      public Factory(com.google.android.exoplayer2.upstream.DataSource.Factory var1) {
         this.dataSourceFactory = (com.google.android.exoplayer2.upstream.DataSource.Factory)Assertions.checkNotNull(var1);
         this.loadErrorHandlingPolicy = new DefaultLoadErrorHandlingPolicy();
         this.treatLoadErrorsAsEndOfStream = true;
      }

      public SingleSampleMediaSource createMediaSource(MediaItem.SubtitleConfiguration var1, long var2) {
         return new SingleSampleMediaSource(
            this.trackId, var1, this.dataSourceFactory, var2, this.loadErrorHandlingPolicy, this.treatLoadErrorsAsEndOfStream, this.tag
         );
      }

      public SingleSampleMediaSource.Factory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         if (var1 == null) {
            var1 = new DefaultLoadErrorHandlingPolicy();
         }

         this.loadErrorHandlingPolicy = (LoadErrorHandlingPolicy)var1;
         return this;
      }

      public SingleSampleMediaSource.Factory setTag(Object var1) {
         this.tag = var1;
         return this;
      }

      @Deprecated
      public SingleSampleMediaSource.Factory setTrackId(String var1) {
         this.trackId = var1;
         return this;
      }

      public SingleSampleMediaSource.Factory setTreatLoadErrorsAsEndOfStream(boolean var1) {
         this.treatLoadErrorsAsEndOfStream = var1;
         return this;
      }
   }
}
