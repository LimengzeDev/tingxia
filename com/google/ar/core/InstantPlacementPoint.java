package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public class InstantPlacementPoint extends TrackableBase {
   InstantPlacementPoint(long var1, Session var3) {
      super(var1, var3);
   }

   private native Pose nativeGetPose(long var1, long var3);

   private native int nativeGetTrackingMethod(long var1, long var3);

   public Pose getPose() {
      return this.nativeGetPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public InstantPlacementPoint.TrackingMethod getTrackingMethod() {
      return InstantPlacementPoint.TrackingMethod.fromNumber(this.nativeGetTrackingMethod(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public static enum TrackingMethod {
      FULL_TRACKING(2),
      NOT_TRACKING(0),
      SCREENSPACE_WITH_APPROXIMATE_DISTANCE(1);

      private static final InstantPlacementPoint.TrackingMethod[] $VALUES = $values();
      final int nativeCode;

      private TrackingMethod(int var3) {
         this.nativeCode = var3;
      }

      static InstantPlacementPoint.TrackingMethod fromNumber(int var0) {
         for (InstantPlacementPoint.TrackingMethod var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(88);
         var5.append("Unexpected value for native InstantPlacementPoint TrackingMethod Mode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }
}
