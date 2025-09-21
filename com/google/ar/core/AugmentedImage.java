package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public class AugmentedImage extends TrackableBase {
   AugmentedImage(long var1, Session var3) {
      super(var1, var3);
   }

   private native Pose nativeGetCenterPose(long var1, long var3);

   private native float nativeGetExtentX(long var1, long var3);

   private native float nativeGetExtentZ(long var1, long var3);

   private native int nativeGetIndex(long var1, long var3);

   private native String nativeGetName(long var1, long var3);

   private native int nativeGetTrackingMethod(long var1, long var3);

   public Pose getCenterPose() {
      return this.nativeGetCenterPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public float getExtentX() {
      return this.nativeGetExtentX(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public float getExtentZ() {
      return this.nativeGetExtentZ(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public int getIndex() {
      return this.nativeGetIndex(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public String getName() {
      return this.nativeGetName(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public AugmentedImage.TrackingMethod getTrackingMethod() {
      return AugmentedImage.TrackingMethod.forNumber(this.nativeGetTrackingMethod(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public static enum TrackingMethod {
      FULL_TRACKING(1),
      LAST_KNOWN_POSE(2),
      NOT_TRACKING(0);

      private static final AugmentedImage.TrackingMethod[] $VALUES = $values();
      final int nativeCode;

      private TrackingMethod(int var3) {
         this.nativeCode = var3;
      }

      static AugmentedImage.TrackingMethod forNumber(int var0) {
         for (AugmentedImage.TrackingMethod var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(61);
         var5.append("Unexpected value for native TrackingMethod, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }
}
