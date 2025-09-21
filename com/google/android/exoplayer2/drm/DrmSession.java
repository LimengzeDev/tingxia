package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.decoder.CryptoConfig;
import java.io.IOException;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;
import java.util.Map;
import java.util.UUID;

public interface DrmSession {
   int STATE_ERROR = 1;
   int STATE_OPENED = 3;
   int STATE_OPENED_WITH_KEYS = 4;
   int STATE_OPENING = 2;
   int STATE_RELEASED = 0;

   void acquire(DrmSessionEventListener.EventDispatcher var1);

   CryptoConfig getCryptoConfig();

   DrmSession.DrmSessionException getError();

   byte[] getOfflineLicenseKeySetId();

   UUID getSchemeUuid();

   int getState();

   boolean playClearSamplesWithoutKeys();

   Map<String, String> queryKeyStatus();

   void release(DrmSessionEventListener.EventDispatcher var1);

   boolean requiresSecureDecoder(String var1);

   public static class DrmSessionException extends IOException {
      public final int errorCode;

      public DrmSessionException(Throwable var1, int var2) {
         super(var1);
         this.errorCode = var2;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface State {
   }
}
