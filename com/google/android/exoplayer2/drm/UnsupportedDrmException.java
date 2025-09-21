package com.google.android.exoplayer2.drm;

import java.lang.annotation.Documented;
import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

public final class UnsupportedDrmException extends Exception {
   public static final int REASON_INSTANTIATION_ERROR = 2;
   public static final int REASON_UNSUPPORTED_SCHEME = 1;
   public final int reason;

   public UnsupportedDrmException(int var1) {
      this.reason = var1;
   }

   public UnsupportedDrmException(int var1, Exception var2) {
      super(var2);
      this.reason = var1;
   }

   @Documented
   @Retention(RetentionPolicy.SOURCE)
   @Target({ElementType.FIELD, ElementType.METHOD, ElementType.PARAMETER, ElementType.LOCAL_VARIABLE, ElementType.TYPE_USE})
   public @interface Reason {
   }
}
