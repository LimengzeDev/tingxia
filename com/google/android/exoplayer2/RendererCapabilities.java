package com.google.android.exoplayer2;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public interface RendererCapabilities {
   int ADAPTIVE_NOT_SEAMLESS = 8;
   int ADAPTIVE_NOT_SUPPORTED = 0;
   int ADAPTIVE_SEAMLESS = 16;
   int ADAPTIVE_SUPPORT_MASK = 24;
   int DECODER_SUPPORT_FALLBACK = 0;
   int DECODER_SUPPORT_PRIMARY = 128;
   @Deprecated
   int FORMAT_EXCEEDS_CAPABILITIES = 3;
   @Deprecated
   int FORMAT_HANDLED = 4;
   int FORMAT_SUPPORT_MASK = 7;
   @Deprecated
   int FORMAT_UNSUPPORTED_DRM = 2;
   @Deprecated
   int FORMAT_UNSUPPORTED_SUBTYPE = 1;
   @Deprecated
   int FORMAT_UNSUPPORTED_TYPE = 0;
   int HARDWARE_ACCELERATION_NOT_SUPPORTED = 0;
   int HARDWARE_ACCELERATION_SUPPORTED = 64;
   int HARDWARE_ACCELERATION_SUPPORT_MASK = 64;
   int MODE_SUPPORT_MASK = 128;
   int TUNNELING_NOT_SUPPORTED = 0;
   int TUNNELING_SUPPORTED = 32;
   int TUNNELING_SUPPORT_MASK = 32;

   String getName();

   int getTrackType();

   int supportsFormat(Format var1) throws ExoPlaybackException;

   int supportsMixedMimeTypeAdaptation() throws ExoPlaybackException;

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface AdaptiveSupport {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface Capabilities {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface DecoderSupport {
   }

   @Deprecated
   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface FormatSupport {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface HardwareAccelerationSupport {
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.TYPE_USE})
   public @interface TunnelingSupport {
   }
}
