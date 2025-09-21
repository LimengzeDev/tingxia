package com.google.android.exoplayer2.drm;

import com.google.android.exoplayer2.decoder.CryptoConfig;
import com.google.android.exoplayer2.util.Util;
import java.util.UUID;

public final class FrameworkCryptoConfig implements CryptoConfig {
   public static final boolean WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC;
   public final boolean forceAllowInsecureDecoderComponents;
   public final byte[] sessionId;
   public final UUID uuid;

   static {
      boolean var0;
      if (!"Amazon".equals(Util.MANUFACTURER) || !"AFTM".equals(Util.MODEL) && !"AFTB".equals(Util.MODEL)) {
         var0 = false;
      } else {
         var0 = true;
      }

      WORKAROUND_DEVICE_NEEDS_KEYS_TO_CONFIGURE_CODEC = var0;
   }

   public FrameworkCryptoConfig(UUID var1, byte[] var2, boolean var3) {
      this.uuid = var1;
      this.sessionId = var2;
      this.forceAllowInsecureDecoderComponents = var3;
   }
}
