package com.google.ar.core;

public class CameraIntrinsics {
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected CameraIntrinsics() {
      this.nativeHandle = 0L;
      this.session = null;
      this.nativeSymbolTableHandle = 0L;
   }

   CameraIntrinsics(long var1, Session var3) {
      this.nativeHandle = var1;
      this.session = var3;
      this.nativeSymbolTableHandle = var3.nativeSymbolTableHandle;
   }

   private native void nativeDestroyCameraIntrinsics(long var1, long var3);

   private native void nativeGetFocalLength(long var1, long var3, float[] var5, int var6);

   private native void nativeGetImageDimensions(long var1, long var3, int[] var5, int var6);

   private native void nativeGetPrincipalPoint(long var1, long var3, float[] var5, int var6);

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         this.nativeDestroyCameraIntrinsics(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public void getFocalLength(float[] var1, int var2) {
      this.nativeGetFocalLength(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2);
   }

   public float[] getFocalLength() {
      float[] var1 = new float[2];
      this.getFocalLength(var1, 0);
      return var1;
   }

   public void getImageDimensions(int[] var1, int var2) {
      this.nativeGetImageDimensions(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2);
   }

   public int[] getImageDimensions() {
      int[] var1 = new int[2];
      this.getImageDimensions(var1, 0);
      return var1;
   }

   public void getPrincipalPoint(float[] var1, int var2) {
      this.nativeGetPrincipalPoint(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2);
   }

   public float[] getPrincipalPoint() {
      float[] var1 = new float[2];
      this.getPrincipalPoint(var1, 0);
      return var1;
   }
}
