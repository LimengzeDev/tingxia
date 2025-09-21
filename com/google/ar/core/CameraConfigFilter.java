package com.google.ar.core;

import java.util.EnumSet;
import java.util.Iterator;

public class CameraConfigFilter {
   private static final String TAG = "CameraConfigFilter";
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected CameraConfigFilter() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   public CameraConfigFilter(Session var1) {
      this.session = var1;
      this.nativeHandle = nativeCreateCameraConfigFilter(var1.nativeWrapperHandle);
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private static native long nativeCreateCameraConfigFilter(long var0);

   private static native void nativeDestroyCameraConfigFilter(long var0, long var2);

   private native int nativeGetDepthSensorUsage(long var1, long var3);

   private native int nativeGetFacingDirection(long var1, long var3);

   private native int nativeGetStereoCameraUsage(long var1, long var3);

   private native int nativeGetTargetFps(long var1, long var3);

   private native void nativeSetDepthSensorUsage(long var1, long var3, int var5);

   private native void nativeSetFacingDirection(long var1, long var3, int var5);

   private native void nativeSetStereoCameraUsage(long var1, long var3, int var5);

   private native void nativeSetTargetFps(long var1, long var3, int var5);

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeDestroyCameraConfigFilter(this.nativeSymbolTableHandle, var1);
         this.nativeHandle = 0L;
      }

      super.finalize();
   }

   public EnumSet<CameraConfig.DepthSensorUsage> getDepthSensorUsage() {
      return CameraConfig.DepthSensorUsage.forBitFlags(this.nativeGetDepthSensorUsage(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public CameraConfig.FacingDirection getFacingDirection() {
      return CameraConfig.FacingDirection.forNumber(this.nativeGetFacingDirection(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public EnumSet<CameraConfig.StereoCameraUsage> getStereoCameraUsage() {
      return CameraConfig.StereoCameraUsage.forBitFlags(this.nativeGetStereoCameraUsage(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public EnumSet<CameraConfig.TargetFps> getTargetFps() {
      return CameraConfig.TargetFps.forBitFlags(this.nativeGetTargetFps(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public CameraConfigFilter setDepthSensorUsage(EnumSet<CameraConfig.DepthSensorUsage> var1) {
      Iterator var3 = var1.iterator();
      int var2 = 0;

      while (var3.hasNext()) {
         var2 |= ((CameraConfig.DepthSensorUsage)var3.next()).nativeCode;
      }

      this.nativeSetDepthSensorUsage(this.session.nativeWrapperHandle, this.nativeHandle, var2);
      return this;
   }

   public CameraConfigFilter setFacingDirection(CameraConfig.FacingDirection var1) {
      this.nativeSetFacingDirection(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public CameraConfigFilter setStereoCameraUsage(EnumSet<CameraConfig.StereoCameraUsage> var1) {
      Iterator var3 = var1.iterator();
      int var2 = 0;

      while (var3.hasNext()) {
         var2 |= ((CameraConfig.StereoCameraUsage)var3.next()).nativeCode;
      }

      this.nativeSetStereoCameraUsage(this.session.nativeWrapperHandle, this.nativeHandle, var2);
      return this;
   }

   public CameraConfigFilter setTargetFps(EnumSet<CameraConfig.TargetFps> var1) {
      Iterator var3 = var1.iterator();
      int var2 = 0;

      while (var3.hasNext()) {
         var2 |= ((CameraConfig.TargetFps)var3.next()).nativeCode;
      }

      this.nativeSetTargetFps(this.session.nativeWrapperHandle, this.nativeHandle, var2);
      return this;
   }
}
