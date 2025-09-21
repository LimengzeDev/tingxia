package com.google.android.exoplayer2;

import android.os.Bundle;
import android.os.RemoteException;
import android.os.SystemClock;
import android.text.TextUtils;
import com.google.android.exoplayer2.util.Clock;
import com.google.android.exoplayer2.util.Util;
import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public class PlaybackException extends Exception implements Bundleable {
   public static final Bundleable.Creator<PlaybackException> CREATOR = PlaybackException$$ExternalSyntheticLambda0.INSTANCE;
   public static final int CUSTOM_ERROR_CODE_BASE = 1000000;
   public static final int ERROR_CODE_AUDIO_TRACK_INIT_FAILED = 5001;
   public static final int ERROR_CODE_AUDIO_TRACK_WRITE_FAILED = 5002;
   public static final int ERROR_CODE_BEHIND_LIVE_WINDOW = 1002;
   public static final int ERROR_CODE_DECODER_INIT_FAILED = 4001;
   public static final int ERROR_CODE_DECODER_QUERY_FAILED = 4002;
   public static final int ERROR_CODE_DECODING_FAILED = 4003;
   public static final int ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES = 4004;
   public static final int ERROR_CODE_DECODING_FORMAT_UNSUPPORTED = 4005;
   public static final int ERROR_CODE_DRM_CONTENT_ERROR = 6003;
   public static final int ERROR_CODE_DRM_DEVICE_REVOKED = 6007;
   public static final int ERROR_CODE_DRM_DISALLOWED_OPERATION = 6005;
   public static final int ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED = 6004;
   public static final int ERROR_CODE_DRM_LICENSE_EXPIRED = 6008;
   public static final int ERROR_CODE_DRM_PROVISIONING_FAILED = 6002;
   public static final int ERROR_CODE_DRM_SCHEME_UNSUPPORTED = 6001;
   public static final int ERROR_CODE_DRM_SYSTEM_ERROR = 6006;
   public static final int ERROR_CODE_DRM_UNSPECIFIED = 6000;
   public static final int ERROR_CODE_FAILED_RUNTIME_CHECK = 1004;
   public static final int ERROR_CODE_IO_BAD_HTTP_STATUS = 2004;
   public static final int ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED = 2007;
   public static final int ERROR_CODE_IO_FILE_NOT_FOUND = 2005;
   public static final int ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE = 2003;
   public static final int ERROR_CODE_IO_NETWORK_CONNECTION_FAILED = 2001;
   public static final int ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT = 2002;
   public static final int ERROR_CODE_IO_NO_PERMISSION = 2006;
   public static final int ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE = 2008;
   public static final int ERROR_CODE_IO_UNSPECIFIED = 2000;
   public static final int ERROR_CODE_PARSING_CONTAINER_MALFORMED = 3001;
   public static final int ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED = 3003;
   public static final int ERROR_CODE_PARSING_MANIFEST_MALFORMED = 3002;
   public static final int ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED = 3004;
   public static final int ERROR_CODE_REMOTE_ERROR = 1001;
   public static final int ERROR_CODE_TIMEOUT = 1003;
   public static final int ERROR_CODE_UNSPECIFIED = 1000;
   protected static final int FIELD_CUSTOM_ID_BASE = 1000;
   private static final int FIELD_INT_ERROR_CODE = 0;
   private static final int FIELD_LONG_TIMESTAMP_MS = 1;
   private static final int FIELD_STRING_CAUSE_CLASS_NAME = 3;
   private static final int FIELD_STRING_CAUSE_MESSAGE = 4;
   private static final int FIELD_STRING_MESSAGE = 2;
   public final int errorCode;
   public final long timestampMs;

   protected PlaybackException(Bundle var1) {
      this(
         var1.getString(keyForField(2)),
         getCauseFromBundle(var1),
         var1.getInt(keyForField(0), 1000),
         var1.getLong(keyForField(1), SystemClock.elapsedRealtime())
      );
   }

   public PlaybackException(String var1, Throwable var2, int var3) {
      this(var1, var2, var3, Clock.DEFAULT.elapsedRealtime());
   }

   protected PlaybackException(String var1, Throwable var2, int var3, long var4) {
      super(var1, var2);
      this.errorCode = var3;
      this.timestampMs = var4;
   }

   private static RemoteException createRemoteException(String var0) {
      return new RemoteException(var0);
   }

   private static Throwable createThrowable(Class<?> var0, String var1) throws Exception {
      return (Throwable)var0.getConstructor(String.class).newInstance(var1);
   }

   private static Throwable getCauseFromBundle(Bundle var0) {
      String var4 = var0.getString(keyForField(3));
      String var3 = var0.getString(keyForField(4));
      boolean var1 = TextUtils.isEmpty(var4);
      RemoteException var7 = null;
      Throwable var2 = null;
      if (!var1) {
         label34: {
            try {
               Class var8 = Class.forName(var4, true, PlaybackException.class.getClassLoader());
               if (Throwable.class.isAssignableFrom(var8)) {
                  var2 = createThrowable(var8, var3);
               }
            } finally {
               break label34;
            }

            if (var2 != null) {
               return var2;
            }
         }

         var7 = createRemoteException(var3);
      }

      return var7;
   }

   public static String getErrorCodeName(int var0) {
      if (var0 != 5001) {
         if (var0 != 5002) {
            switch (var0) {
               case 1000:
                  return "ERROR_CODE_UNSPECIFIED";
               case 1001:
                  return "ERROR_CODE_REMOTE_ERROR";
               case 1002:
                  return "ERROR_CODE_BEHIND_LIVE_WINDOW";
               case 1003:
                  return "ERROR_CODE_TIMEOUT";
               case 1004:
                  return "ERROR_CODE_FAILED_RUNTIME_CHECK";
               default:
                  switch (var0) {
                     case 2000:
                        return "ERROR_CODE_IO_UNSPECIFIED";
                     case 2001:
                        return "ERROR_CODE_IO_NETWORK_CONNECTION_FAILED";
                     case 2002:
                        return "ERROR_CODE_IO_NETWORK_CONNECTION_TIMEOUT";
                     case 2003:
                        return "ERROR_CODE_IO_INVALID_HTTP_CONTENT_TYPE";
                     case 2004:
                        return "ERROR_CODE_IO_BAD_HTTP_STATUS";
                     case 2005:
                        return "ERROR_CODE_IO_FILE_NOT_FOUND";
                     case 2006:
                        return "ERROR_CODE_IO_NO_PERMISSION";
                     case 2007:
                        return "ERROR_CODE_IO_CLEARTEXT_NOT_PERMITTED";
                     case 2008:
                        return "ERROR_CODE_IO_READ_POSITION_OUT_OF_RANGE";
                     default:
                        switch (var0) {
                           case 3001:
                              return "ERROR_CODE_PARSING_CONTAINER_MALFORMED";
                           case 3002:
                              return "ERROR_CODE_PARSING_MANIFEST_MALFORMED";
                           case 3003:
                              return "ERROR_CODE_PARSING_CONTAINER_UNSUPPORTED";
                           case 3004:
                              return "ERROR_CODE_PARSING_MANIFEST_UNSUPPORTED";
                           default:
                              switch (var0) {
                                 case 4001:
                                    return "ERROR_CODE_DECODER_INIT_FAILED";
                                 case 4002:
                                    return "ERROR_CODE_DECODER_QUERY_FAILED";
                                 case 4003:
                                    return "ERROR_CODE_DECODING_FAILED";
                                 case 4004:
                                    return "ERROR_CODE_DECODING_FORMAT_EXCEEDS_CAPABILITIES";
                                 case 4005:
                                    return "ERROR_CODE_DECODING_FORMAT_UNSUPPORTED";
                                 default:
                                    switch (var0) {
                                       case 6000:
                                          return "ERROR_CODE_DRM_UNSPECIFIED";
                                       case 6001:
                                          return "ERROR_CODE_DRM_SCHEME_UNSUPPORTED";
                                       case 6002:
                                          return "ERROR_CODE_DRM_PROVISIONING_FAILED";
                                       case 6003:
                                          return "ERROR_CODE_DRM_CONTENT_ERROR";
                                       case 6004:
                                          return "ERROR_CODE_DRM_LICENSE_ACQUISITION_FAILED";
                                       case 6005:
                                          return "ERROR_CODE_DRM_DISALLOWED_OPERATION";
                                       case 6006:
                                          return "ERROR_CODE_DRM_SYSTEM_ERROR";
                                       case 6007:
                                          return "ERROR_CODE_DRM_DEVICE_REVOKED";
                                       case 6008:
                                          return "ERROR_CODE_DRM_LICENSE_EXPIRED";
                                       default:
                                          return var0 >= 1000000 ? "custom error code" : "invalid error code";
                                    }
                              }
                        }
                  }
            }
         } else {
            return "ERROR_CODE_AUDIO_TRACK_WRITE_FAILED";
         }
      } else {
         return "ERROR_CODE_AUDIO_TRACK_INIT_FAILED";
      }
   }

   protected static String keyForField(int var0) {
      return Integer.toString(var0, 36);
   }

   public boolean errorInfoEquals(PlaybackException var1) {
      boolean var2 = true;
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         Throwable var3 = this.getCause();
         Throwable var4 = var1.getCause();
         if (var3 != null && var4 != null) {
            if (!Util.areEqual(var3.getMessage(), var4.getMessage())) {
               return false;
            }

            if (!Util.areEqual(var3.getClass(), var4.getClass())) {
               return false;
            }
         } else if (var3 != null || var4 != null) {
            return false;
         }

         if (this.errorCode != var1.errorCode || !Util.areEqual(this.getMessage(), var1.getMessage()) || this.timestampMs != var1.timestampMs) {
            var2 = false;
         }

         return var2;
      } else {
         return false;
      }
   }

   public final String getErrorCodeName() {
      return getErrorCodeName(this.errorCode);
   }

   @Override
   public Bundle toBundle() {
      Bundle var1 = new Bundle();
      var1.putInt(keyForField(0), this.errorCode);
      var1.putLong(keyForField(1), this.timestampMs);
      var1.putString(keyForField(2), this.getMessage());
      Throwable var2 = this.getCause();
      if (var2 != null) {
         var1.putString(keyForField(3), var2.getClass().getName());
         var1.putString(keyForField(4), var2.getMessage());
      }

      return var1;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface ErrorCode {
   }
}
