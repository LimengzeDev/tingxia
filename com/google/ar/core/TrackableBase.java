package com.google.ar.core;

import java.util.Collection;

class TrackableBase implements Trackable {
   long nativeHandle;
   protected final long nativeSymbolTableHandle;
   protected final Session session;

   TrackableBase(long var1, Session var3) {
      this.session = var3;
      this.nativeHandle = var1;
      if (var3 == null) {
         var1 = 0L;
      } else {
         var1 = var3.nativeSymbolTableHandle;
      }

      this.nativeSymbolTableHandle = var1;
   }

   static int internalGetType(long var0, long var2) {
      return nativeGetType(var0, var2);
   }

   static void internalReleaseNativeHandle(long var0, long var2) {
      nativeReleaseTrackable(var0, var2);
   }

   private native long nativeCreateAnchor(long var1, long var3, Pose var5);

   private native long[] nativeGetAnchors(long var1, long var3);

   private native int nativeGetTrackingState(long var1, long var3);

   private static native int nativeGetType(long var0, long var2);

   private static native void nativeReleaseTrackable(long var0, long var2);

   @Override
   public Anchor createAnchor(Pose var1) {
      return new Anchor(this.nativeCreateAnchor(this.session.nativeWrapperHandle, this.nativeHandle, var1), this.session);
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof TrackableBase) ? false : ((TrackableBase)var1).nativeHandle == this.nativeHandle;
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeReleaseTrackable(this.nativeSymbolTableHandle, var1);
         this.nativeHandle = 0L;
      }

      super.finalize();
   }

   @Override
   public Collection<Anchor> getAnchors() {
      Session var1 = this.session;
      return var1.convertNativeAnchorsToCollection(this.nativeGetAnchors(var1.nativeWrapperHandle, this.nativeHandle));
   }

   @Override
   public TrackingState getTrackingState() {
      return TrackingState.forNumber(this.nativeGetTrackingState(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   @Override
   public int hashCode() {
      return Long.valueOf(this.nativeHandle).hashCode();
   }
}
