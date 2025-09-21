package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.util.Assertions;
import java.util.UUID;

public final class LocalMediaDrmCallback implements MediaDrmCallback {
   private final byte[] keyResponse;

   public LocalMediaDrmCallback(byte[] var1) {
      this.keyResponse = (byte[])Assertions.checkNotNull(var1);
   }

   @Override
   public byte[] executeKeyRequest(UUID var1, ExoMediaDrm.KeyRequest var2) {
      return this.keyResponse;
   }

   @Override
   public byte[] executeProvisionRequest(UUID var1, ExoMediaDrm.ProvisionRequest var2) {
      throw new UnsupportedOperationException();
   }
}
