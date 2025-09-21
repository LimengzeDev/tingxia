package com.google.android.exoplayer2.source;

import android.os.Handler;
import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.Timeline;
import com.google.android.exoplayer2.analytics.PlayerId;
import com.google.android.exoplayer2.drm.DrmSessionEventListener;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.upstream.Allocator;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;
import com.google.android.exoplayer2.upstream.TransferListener;
import java.io.IOException;

public interface MediaSource {
   void addDrmEventListener(Handler var1, DrmSessionEventListener var2);

   void addEventListener(Handler var1, MediaSourceEventListener var2);

   MediaPeriod createPeriod(MediaSource.MediaPeriodId var1, Allocator var2, long var3);

   void disable(MediaSource.MediaSourceCaller var1);

   void enable(MediaSource.MediaSourceCaller var1);

   Timeline getInitialTimeline();

   MediaItem getMediaItem();

   boolean isSingleWindow();

   void maybeThrowSourceInfoRefreshError() throws IOException;

   @Deprecated
   void prepareSource(MediaSource.MediaSourceCaller var1, TransferListener var2);

   void prepareSource(MediaSource.MediaSourceCaller var1, TransferListener var2, PlayerId var3);

   void releasePeriod(MediaPeriod var1);

   void releaseSource(MediaSource.MediaSourceCaller var1);

   void removeDrmEventListener(DrmSessionEventListener var1);

   void removeEventListener(MediaSourceEventListener var1);

   public interface Factory {
      MediaSource.Factory UNSUPPORTED = MediaSourceFactory.UNSUPPORTED;

      MediaSource createMediaSource(MediaItem var1);

      int[] getSupportedTypes();

      MediaSource.Factory setDrmSessionManagerProvider(DrmSessionManagerProvider var1);

      MediaSource.Factory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1);
   }

   public static final class MediaPeriodId extends com.google.android.exoplayer2.source.MediaPeriodId {
      public MediaPeriodId(com.google.android.exoplayer2.source.MediaPeriodId var1) {
         super(var1);
      }

      public MediaPeriodId(Object var1) {
         super(var1);
      }

      public MediaPeriodId(Object var1, int var2, int var3, long var4) {
         super(var1, var2, var3, var4);
      }

      public MediaPeriodId(Object var1, long var2) {
         super(var1, var2);
      }

      public MediaPeriodId(Object var1, long var2, int var4) {
         super(var1, var2, var4);
      }

      public MediaSource.MediaPeriodId copyWithPeriodUid(Object var1) {
         return new MediaSource.MediaPeriodId(super.copyWithPeriodUid(var1));
      }

      public MediaSource.MediaPeriodId copyWithWindowSequenceNumber(long var1) {
         return new MediaSource.MediaPeriodId(super.copyWithWindowSequenceNumber(var1));
      }
   }

   public interface MediaSourceCaller {
      void onSourceInfoRefreshed(MediaSource var1, Timeline var2);
   }
}
