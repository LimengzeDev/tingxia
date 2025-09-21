package com.google.android.exoplayer2.drm;

import android.media.DeniedByServerException;
import android.media.MediaDrmResetException;
import android.media.NotProvisionedException;
import android.media.MediaDrm.MediaDrmStateException;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class DrmUtil {
   public static final int ERROR_SOURCE_EXO_MEDIA_DRM = 1;
   public static final int ERROR_SOURCE_LICENSE_ACQUISITION = 2;
   public static final int ERROR_SOURCE_PROVISIONING = 3;

   private DrmUtil() {
   }

   public static int getErrorCodeForMediaDrmException(Exception var0, int var1) {
      if (Util.SDK_INT >= 21 && DrmUtil.Api21.isMediaDrmStateException(var0)) {
         return DrmUtil.Api21.mediaDrmStateExceptionToErrorCode(var0);
      } else if (Util.SDK_INT >= 23 && DrmUtil.Api23.isMediaDrmResetException(var0)) {
         return 6006;
      } else if (Util.SDK_INT >= 18 && DrmUtil.Api18.isNotProvisionedException(var0)) {
         return 6002;
      } else if (Util.SDK_INT >= 18 && DrmUtil.Api18.isDeniedByServerException(var0)) {
         return 6007;
      } else if (var0 instanceof UnsupportedDrmException) {
         return 6001;
      } else if (var0 instanceof DefaultDrmSessionManager.MissingSchemeDataException) {
         return 6003;
      } else if (var0 instanceof KeysExpiredException) {
         return 6008;
      } else if (var1 == 1) {
         return 6006;
      } else if (var1 == 2) {
         return 6004;
      } else if (var1 == 3) {
         return 6002;
      } else {
         throw new IllegalArgumentException();
      }
   }

   private static final class Api18 {
      public static boolean isDeniedByServerException(Throwable var0) {
         return var0 instanceof DeniedByServerException;
      }

      public static boolean isNotProvisionedException(Throwable var0) {
         return var0 instanceof NotProvisionedException;
      }
   }

   private static final class Api21 {
      public static boolean isMediaDrmStateException(Throwable var0) {
         return var0 instanceof MediaDrmStateException;
      }

      public static int mediaDrmStateExceptionToErrorCode(Throwable var0) {
         return Util.getErrorCodeForMediaDrmErrorCode(Util.getErrorCodeFromPlatformDiagnosticsInfo(((MediaDrmStateException)var0).getDiagnosticInfo()));
      }
   }

   private static final class Api23 {
      public static boolean isMediaDrmResetException(Throwable var0) {
         return var0 instanceof MediaDrmResetException;
      }
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface ErrorSource {
   }
}
