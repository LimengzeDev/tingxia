package com.google.ar.core;

public class HitResult {
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected HitResult() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   HitResult(long var1, Session var3) {
      this.session = var3;
      this.nativeHandle = var1;
      this.nativeSymbolTableHandle = var3.nativeSymbolTableHandle;
   }

   private native long nativeCreateAnchor(long var1, long var3);

   private static native void nativeDestroyHitResult(long var0, long var2);

   private native float nativeGetDistance(long var1, long var3);

   private native Pose nativeGetPose(long var1, long var3);

   public Anchor createAnchor() {
      return new Anchor(this.nativeCreateAnchor(this.session.nativeWrapperHandle, this.nativeHandle), this.session);
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof HitResult) ? false : ((HitResult)var1).nativeHandle == this.nativeHandle;
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeDestroyHitResult(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public float getDistance() {
      return this.nativeGetDistance(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public Pose getHitPose() {
      return this.nativeGetPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public Trackable getTrackable() {
      long var1 = this.nativeAcquireTrackable(this.session.nativeWrapperHandle, this.nativeHandle);
      return this.session.createTrackable(var1);
   }

   @Override
   public int hashCode() {
      return Long.valueOf(this.nativeHandle).hashCode();
   }

   native long nativeAcquireTrackable(long var1, long var3);
}
