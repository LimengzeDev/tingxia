package com.google.android.exoplayer2.offline;

import com.google.android.exoplayer2.MediaItem;
import com.google.android.exoplayer2.drm.DrmSessionManager;
import com.google.android.exoplayer2.drm.DrmSessionManagerProvider;

// $VF: synthetic class
public final class DownloadHelper$$ExternalSyntheticLambda0 implements DrmSessionManagerProvider {
   public final DrmSessionManager f$0;

   @Override
   public final DrmSessionManager get(MediaItem var1) {
      return DownloadHelper.lambda$createMediaSourceInternal$6(this.f$0, var1);
   }
}
