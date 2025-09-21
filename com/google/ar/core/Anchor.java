package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public class Anchor {
   long nativeHandle;
   final long nativeSymbolTableHandle;
   private final Session session;

   protected Anchor() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   Anchor(long var1, Session var3) {
      this.session = var3;
      this.nativeHandle = var1;
      this.nativeSymbolTableHandle = var3.nativeSymbolTableHandle;
   }

   private native void nativeDetach(long var1, long var3);

   private native String nativeGetCloudAnchorId(long var1, long var3);

   private native int nativeGetCloudAnchorState(long var1, long var3);

   private native Pose nativeGetPose(long var1, long var3);

   private native int nativeGetTrackingState(long var1, long var3);

   private static native void nativeReleaseAnchor(long var0, long var2);

   public void detach() {
      this.nativeDetach(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Anchor) ? false : ((Anchor)var1).nativeHandle == this.nativeHandle;
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeReleaseAnchor(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public String getCloudAnchorId() {
      return this.nativeGetCloudAnchorId(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public Anchor.CloudAnchorState getCloudAnchorState() {
      return Anchor.CloudAnchorState.forNumber(this.nativeGetCloudAnchorState(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Pose getPose() {
      return this.nativeGetPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public TrackingState getTrackingState() {
      return TrackingState.forNumber(this.nativeGetTrackingState(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   @Override
   public int hashCode() {
      return Long.valueOf(this.nativeHandle).hashCode();
   }

   public static enum CloudAnchorState {
      ERROR_CLOUD_ID_NOT_FOUND(-6),
      ERROR_HOSTING_DATASET_PROCESSING_FAILED(-5),
      ERROR_HOSTING_SERVICE_UNAVAILABLE(-10),
      ERROR_INTERNAL(-1),
      ERROR_NOT_AUTHORIZED(-2),
      @Deprecated
      ERROR_RESOLVING_LOCALIZATION_NO_MATCH(-7),
      ERROR_RESOLVING_SDK_VERSION_TOO_NEW(-9),
      ERROR_RESOLVING_SDK_VERSION_TOO_OLD(-8),
      ERROR_RESOURCE_EXHAUSTED(-4),
      @Deprecated
      ERROR_SERVICE_UNAVAILABLE(-3),
      NONE(0),
      SUCCESS(2),
      TASK_IN_PROGRESS(1);

      private static final Anchor.CloudAnchorState[] $VALUES = $values();
      final int nativeCode;

      private CloudAnchorState(int var3) {
         this.nativeCode = var3;
      }

      public static Anchor.CloudAnchorState forNumber(int var0) {
         for (Anchor.CloudAnchorState var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(63);
         var5.append("Unexpected value for native CloudAnchorState, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }

      public boolean isError() {
         return this.nativeCode < 0;
      }
   }
}
