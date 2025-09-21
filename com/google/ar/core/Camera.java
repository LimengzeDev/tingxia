package com.google.ar.core;

public class Camera {
   private static final String TAG = "ARCore-Camera";
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected Camera() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   Camera(Session var1, Frame var2) {
      this.session = var1;
      this.nativeHandle = nativeAcquireCamera(var1.nativeWrapperHandle, var2.nativeHandle);
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private static native long nativeAcquireCamera(long var0, long var2);

   private native long nativeCreateCameraIntrinsics(long var1);

   private native Pose nativeDisplayOrientedPose(long var1, long var3);

   private native void nativeGetImageIntrinsics(long var1, long var3, long var5);

   private native Pose nativeGetPose(long var1, long var3);

   private native void nativeGetProjectionMatrix(long var1, long var3, float[] var5, int var6, float var7, float var8);

   private native void nativeGetTextureIntrinsics(long var1, long var3, long var5);

   private native int nativeGetTrackingFailureReason(long var1, long var3);

   private native int nativeGetTrackingState(long var1, long var3);

   private native void nativeGetViewMatrix(long var1, long var3, float[] var5, int var6);

   private static native void nativeReleaseCamera(long var0, long var2);

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Camera) ? false : ((Camera)var1).nativeHandle == this.nativeHandle;
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeReleaseCamera(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public Pose getDisplayOrientedPose() {
      return this.nativeDisplayOrientedPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public CameraIntrinsics getImageIntrinsics() {
      CameraIntrinsics var1 = new CameraIntrinsics(this.nativeCreateCameraIntrinsics(this.session.nativeWrapperHandle), this.session);
      this.nativeGetImageIntrinsics(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeHandle);
      return var1;
   }

   public Pose getPose() {
      return this.nativeGetPose(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public void getProjectionMatrix(float[] var1, int var2, float var3, float var4) {
      this.nativeGetProjectionMatrix(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2, var3, var4);
   }

   public CameraIntrinsics getTextureIntrinsics() {
      CameraIntrinsics var1 = new CameraIntrinsics(this.nativeCreateCameraIntrinsics(this.session.nativeWrapperHandle), this.session);
      this.nativeGetTextureIntrinsics(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeHandle);
      return var1;
   }

   public TrackingFailureReason getTrackingFailureReason() {
      return TrackingFailureReason.forNumber(this.nativeGetTrackingFailureReason(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public TrackingState getTrackingState() {
      return TrackingState.forNumber(this.nativeGetTrackingState(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public void getViewMatrix(float[] var1, int var2) {
      this.nativeGetViewMatrix(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2);
   }

   @Override
   public int hashCode() {
      return Long.valueOf(this.nativeHandle).hashCode();
   }
}
