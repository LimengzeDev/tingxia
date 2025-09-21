package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.Consumer;

// $VF: synthetic class
public final class DefaultDrmSession$$ExternalSyntheticLambda3 implements Consumer {
   public static final DefaultDrmSession$$ExternalSyntheticLambda3 INSTANCE = new DefaultDrmSession$$ExternalSyntheticLambda3();

   @Override
   public final void accept(Object var1) {
      ((DrmSessionEventListener.EventDispatcher)var1).drmKeysRemoved();
   }
}
