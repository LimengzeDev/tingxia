package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public enum TrackingState {
   PAUSED(1),
   STOPPED(2),
   TRACKING(0);

   private static final TrackingState[] $VALUES = $values();
   final int nativeCode;

   private TrackingState(int var3) {
      this.nativeCode = var3;
   }

   static TrackingState forNumber(int var0) {
      for (TrackingState var3 : values()) {
         if (var3.nativeCode == var0) {
            return var3;
         }
      }

      StringBuilder var5 = new StringBuilder(60);
      var5.append("Unexpected value for native TrackingState, value=");
      var5.append(var0);
      throw new FatalException(var5.toString());
   }
}
