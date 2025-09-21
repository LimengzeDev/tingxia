package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.Consumer;

// $VF: synthetic class
public final class DefaultDrmSession$$ExternalSyntheticLambda2 implements Consumer {
   public static final DefaultDrmSession$$ExternalSyntheticLambda2 INSTANCE = new DefaultDrmSession$$ExternalSyntheticLambda2();

   @Override
   public final void accept(Object var1) {
      ((DrmSessionEventListener.EventDispatcher)var1).drmKeysLoaded();
   }
}
