package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.Consumer;

// $VF: synthetic class
public final class DefaultDrmSession$$ExternalSyntheticLambda4 implements Consumer {
   public static final DefaultDrmSession$$ExternalSyntheticLambda4 INSTANCE = new DefaultDrmSession$$ExternalSyntheticLambda4();

   @Override
   public final void accept(Object var1) {
      ((DrmSessionEventListener.EventDispatcher)var1).drmKeysRestored();
   }
}
