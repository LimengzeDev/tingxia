package com.google.android.exoplayer2.drm;

import android.media.MediaDrm;
import android.media.MediaDrm.OnExpirationUpdateListener;

// $VF: synthetic class
public final class FrameworkMediaDrm$$ExternalSyntheticLambda1 implements OnExpirationUpdateListener {
   public final FrameworkMediaDrm f$0;
   public final ExoMediaDrm.OnExpirationUpdateListener f$1;

   public final void onExpirationUpdate(MediaDrm var1, byte[] var2, long var3) {
      this.f$0.lambda$setOnExpirationUpdateListener$3$FrameworkMediaDrm(this.f$1, var1, var2, var3);
   }
}
