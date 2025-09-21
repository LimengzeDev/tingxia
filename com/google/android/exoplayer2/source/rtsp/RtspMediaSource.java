package com.google.android.exoplayer2.source.rtsp;

import android.net.Uri;
import com.google.android.exoplayer2.ExoPlayerLibraryInfo;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.source.BaseMediaSource;
import com.google.android.exoplayer2.source.ForwardingTimeline;
import com.google.android.exoplayer2.source.MediaPeriod;
import com.google.android.exoplayer2.source.MediaSource;
import com.google.android.exoplayer2.source.MediaSourceFactory;
import com.google.android.exoplayer2.source.SinglePeriodTimeline;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import com.google.android.exoplayer2.util.Assertions;
import com.google.android.exoplayer2.util.Util;
import java.io.IOException;
import javax.net.SocketFactory;

public final class RtspMediaSource extends BaseMediaSource {
   public static final long DEFAULT_TIMEOUT_MS = 8000L;
   private final boolean debugLoggingEnabled;
   private final MediaItem mediaItem;
   private final RtpDataChannel.Factory rtpDataChannelFactory;
   private final SocketFactory socketFactory;
   private long timelineDurationUs;
   private boolean timelineIsLive;
   private boolean timelineIsPlaceholder;
   private boolean timelineIsSeekable;
   private final Uri uri;
   private final String userAgent;

   static {
      ExoPlayerLibraryInfo.registerModule("goog.exo.rtsp");
   }

   RtspMediaSource(MediaItem var1, RtpDataChannel.Factory var2, String var3, SocketFactory var4, boolean var5) {
      this.mediaItem = var1;
      this.rtpDataChannelFactory = var2;
      this.userAgent = var3;
      this.uri = ((MediaItem.LocalConfiguration)Assertions.checkNotNull(var1.localConfiguration)).uri;
      this.socketFactory = var4;
      this.debugLoggingEnabled = var5;
      this.timelineDurationUs = -9223372036854775807L;
      this.timelineIsPlaceholder = true;
   }

   private void notifySourceInfoRefreshed() {
      SinglePeriodTimeline var2 = new SinglePeriodTimeline(this.timelineDurationUs, this.timelineIsSeekable, false, this.timelineIsLive, null, this.mediaItem);
      Object var1 = var2;
      if (this.timelineIsPlaceholder) {
         var1 = new ForwardingTimeline(this, var2) {
            @Override
            public Timeline.Period getPeriod(int var1, Timeline.Period var2, boolean var3) {
               super.getPeriod(var1, var2, var3);
               var2.isPlaceholder = true;
               return var2;
            }

            @Override
            public Timeline.Window getWindow(int var1, Timeline.Window var2, long var3) {
               super.getWindow(var1, var2, var3);
               var2.isPlaceholder = true;
               return var2;
            }
         };
      }

      this.refreshSourceInfo((Timeline)var1);
   }

   @Override
   public MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3) {
      return new RtspMediaPeriod(var2, this.rtpDataChannelFactory, this.uri, new RtspMediaPeriod.Listener(this) {
         final RtspMediaSource this$0;

         {
            this.this$0 = var1;
         }

         @Override
         public void onSeekingUnsupported() {
            this.this$0.timelineIsSeekable = false;
            this.this$0.notifySourceInfoRefreshed();
         }

         @Override
         public void onSourceInfoRefreshed(RtspSessionTiming var1) {
            this.this$0.timelineDurationUs = Util.msToUs(var1.getDurationMs());
            this.this$0.timelineIsSeekable = var1.isLive() ^ true;
            this.this$0.timelineIsLive = var1.isLive();
            this.this$0.timelineIsPlaceholder = false;
            this.this$0.notifySourceInfoRefreshed();
         }
      }, this.userAgent, this.socketFactory, this.debugLoggingEnabled);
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
      this.notifySourceInfoRefreshed();
   }

   @Override
   public void releasePeriod(MediaPeriod var1) {
      ((RtspMediaPeriod)var1).release();
   }

   @Override
   protected void releaseSourceInternal() {
   }

   public static final class Factory implements MediaSourceFactory {
      private boolean debugLoggingEnabled;
      private boolean forceUseRtpTcp;
      private SocketFactory socketFactory;
      private long timeoutMs = 8000L;
      private String userAgent = "ExoPlayerLib/2.17.1";

      public Factory() {
         this.socketFactory = SocketFactory.getDefault();
      }

      public RtspMediaSource createMediaSource(MediaItem var1) {
         Assertions.checkNotNull(var1.localConfiguration);
         Object var2;
         if (this.forceUseRtpTcp) {
            var2 = new TransferRtpDataChannelFactory(this.timeoutMs);
         } else {
            var2 = new UdpDataSourceRtpDataChannelFactory(this.timeoutMs);
         }

         return new RtspMediaSource(var1, (RtpDataChannel.Factory)var2, this.userAgent, this.socketFactory, this.debugLoggingEnabled);
      }

      @Override
      public int[] getSupportedTypes() {
         return new int[]{3};
      }

      public RtspMediaSource.Factory setDebugLoggingEnabled(boolean var1) {
         this.debugLoggingEnabled = var1;
         return this;
      }

      public RtspMediaSource.Factory setDrmSessionManagerProvider(DrmSessionManagerProvider var1) {
         return this;
      }

      public RtspMediaSource.Factory setForceUseRtpTcp(boolean var1) {
         this.forceUseRtpTcp = var1;
         return this;
      }

      public RtspMediaSource.Factory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         return this;
      }

      public RtspMediaSource.Factory setSocketFactory(SocketFactory var1) {
         this.socketFactory = var1;
         return this;
      }

      public RtspMediaSource.Factory setTimeoutMs(long var1) {
         boolean var3;
         if (var1 > 0L) {
            var3 = true;
         } else {
            var3 = false;
         }

         Assertions.checkArgument(var3);
         this.timeoutMs = var1;
         return this;
      }

      public RtspMediaSource.Factory setUserAgent(String var1) {
         this.userAgent = var1;
         return this;
      }
   }

   public static final class RtspPlaybackException extends IOException {
      public RtspPlaybackException(String var1) {
         super(var1);
      }

      public RtspPlaybackException(String var1, Throwable var2) {
         super(var1, var2);
      }

      public RtspPlaybackException(Throwable var1) {
         super(var1);
      }
   }
}
