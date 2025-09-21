package com.google.android.exoplayer2.drm;

import android.os.Looper;
import com.google.android.exoplayer2.Format;
import com.google.android.exoplayer2.analytics.PlayerId;

public interface DrmSessionManager {
   DrmSessionManager DRM_UNSUPPORTED;
   @Deprecated
   DrmSessionManager DUMMY;

   static {
      DrmSessionManager var0 = new DrmSessionManager() {
         @Override
         public DrmSession acquireSession(DrmSessionEventListener.EventDispatcher var1, Format var2) {
            return var2.drmInitData == null ? null : new ErrorStateDrmSession(new DrmSession.DrmSessionException(new UnsupportedDrmException(1), 6001));
         }

         @Override
         public int getCryptoType(Format var1) {
            byte var2;
            if (var1.drmInitData != null) {
               var2 = 1;
            } else {
               var2 = 0;
            }

            return var2;
         }

         @Override
         public void setPlayer(Looper var1, PlayerId var2) {
         }
      };
      DRM_UNSUPPORTED = var0;
      DUMMY = var0;
   }

   DrmSession acquireSession(DrmSessionEventListener.EventDispatcher var1, Format var2);

   int getCryptoType(Format var1);

   DrmSessionManager.DrmSessionReference preacquireSession(DrmSessionEventListener.EventDispatcher var1, Format var2);

   void prepare();

   void release();

   void setPlayer(Looper var1, PlayerId var2);

   public interface DrmSessionReference {
      DrmSessionManager.DrmSessionReference EMPTY = DrmSessionManager$DrmSessionReference$$ExternalSyntheticLambda0.INSTANCE;

      void release();
   }
}
