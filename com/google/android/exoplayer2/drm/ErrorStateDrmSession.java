package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.C;
import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.util.Assertions;
import java.util.Map;
import java.util.UUID;

public final class ErrorStateDrmSession implements DrmSession {
   private final DrmSession.DrmSessionException error;

   public ErrorStateDrmSession(DrmSession.DrmSessionException var1) {
      this.error = (DrmSession.DrmSessionException)Assertions.checkNotNull(var1);
   }

   @Override
   public void acquire(DrmSessionEventListener.EventDispatcher var1) {
   }

   @Override
   public CryptoConfig getCryptoConfig() {
      return null;
   }

   @Override
   public DrmSession.DrmSessionException getError() {
      return this.error;
   }

   @Override
   public byte[] getOfflineLicenseKeySetId() {
      return null;
   }

   @Override
   public final UUID getSchemeUuid() {
      return C.UUID_NIL;
   }

   @Override
   public int getState() {
      return 1;
   }

   @Override
   public boolean playClearSamplesWithoutKeys() {
      return false;
   }

   @Override
   public Map<String, String> queryKeyStatus() {
      return null;
   }

   @Override
   public void release(DrmSessionEventListener.EventDispatcher var1) {
   }

   @Override
   public boolean requiresSecureDecoder(String var1) {
      return false;
   }
}
