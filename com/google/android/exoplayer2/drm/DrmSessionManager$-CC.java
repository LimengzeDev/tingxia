package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.Format;

// $VF: synthetic class
public final class DrmSessionManager$-CC {
   public static DrmSessionManager.DrmSessionReference $default$preacquireSession(
      DrmSessionManager var0, DrmSessionEventListener.EventDispatcher var1, Format var2
   ) {
      return DrmSessionManager.DrmSessionReference.EMPTY;
   }

   public static void $default$prepare(DrmSessionManager var0) {
   }

   public static void $default$release(DrmSessionManager var0) {
   }

   static {
      DrmSessionManager var0 = DrmSessionManager.DRM_UNSUPPORTED;
   }

   @Deprecated
   public static DrmSessionManager getDummyDrmSessionManager() {
      return DrmSessionManager.DRM_UNSUPPORTED;
   }
}
