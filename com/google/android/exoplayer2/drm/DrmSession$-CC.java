package com.google.android.exoplayer2.drm;

// $VF: synthetic class
public final class DrmSession$-CC {
   public static boolean $default$playClearSamplesWithoutKeys(DrmSession var0) {
      return false;
   }

   public static void replaceSession(DrmSession var0, DrmSession var1) {
      if (var0 != var1) {
         if (var1 != null) {
            var1.acquire(null);
         }

         if (var0 != null) {
            var0.release(null);
         }
      }
   }
}
