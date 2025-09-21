package com.google.android.exoplayer2.source;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;
import com.google.android.exoplayer2.upstream.LoadErrorHandlingPolicy;

@Deprecated
public interface MediaSourceFactory extends MediaSource.Factory {
   MediaSourceFactory UNSUPPORTED = new MediaSourceFactory() {
      @Override
      public MediaSource createMediaSource(MediaItem var1) {
         throw new UnsupportedOperationException();
      }

      @Override
      public int[] getSupportedTypes() {
         throw new UnsupportedOperationException();
      }

      public MediaSourceFactory setDrmSessionManagerProvider(DrmSessionManagerProvider var1) {
         return this;
      }

      public MediaSourceFactory setLoadErrorHandlingPolicy(LoadErrorHandlingPolicy var1) {
         return this;
      }
   };
}
