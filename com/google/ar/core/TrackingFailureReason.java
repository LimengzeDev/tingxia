package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public enum TrackingFailureReason {
   BAD_STATE(1),
   CAMERA_UNAVAILABLE(5),
   EXCESSIVE_MOTION(3),
   INSUFFICIENT_FEATURES(4),
   INSUFFICIENT_LIGHT(2),
   NONE(0);

   private static final TrackingFailureReason[] $VALUES = $values();
   final int nativeCode;

   private TrackingFailureReason(int var3) {
      this.nativeCode = var3;
   }

   static TrackingFailureReason forNumber(int var0) {
      for (TrackingFailureReason var3 : values()) {
         if (var3.nativeCode == var0) {
            return var3;
         }
      }

      StringBuilder var5 = new StringBuilder(68);
      var5.append("Unexpected value for native TrackingFailureReason, value=");
      var5.append(var0);
      throw new FatalException(var5.toString());
   }
}
