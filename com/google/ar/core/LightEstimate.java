package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public class LightEstimate {
   long nativeHandle = 0L;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected LightEstimate() {
      this.session = null;
      this.nativeSymbolTableHandle = 0L;
   }

   LightEstimate(Session var1) {
      this.session = var1;
      this.nativeHandle = nativeCreateLightEstimate(var1.nativeWrapperHandle);
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private ArImage[] convertNativeArImageCubemapToArray(long[] var1) {
      ArImage[] var3 = new ArImage[var1.length];

      for (int var2 = 0; var2 < var1.length; var2++) {
         var3[var2] = new ArImage(this.session, var1[var2]);
      }

      return var3;
   }

   private native long[] nativeAcquireEnvironmentalHdrCubeMap(long var1, long var3);

   private static native long nativeCreateLightEstimate(long var0);

   private static native void nativeDestroyLightEstimate(long var0, long var2);

   private native void nativeGetColorCorrection(long var1, long var3, float[] var5, int var6);

   private native void nativeGetEnvironmentalHdrAmbientSphericalHarmonics(long var1, long var3, float[] var5);

   private native void nativeGetEnvironmentalHdrMainLightDirection(long var1, long var3, float[] var5);

   private native void nativeGetEnvironmentalHdrMainLightIntensity(long var1, long var3, float[] var5);

   private native float nativeGetPixelIntensity(long var1, long var3);

   private native int nativeGetState(long var1, long var3);

   private native long nativeGetTimestamp(long var1, long var3);

   public ArImage[] acquireEnvironmentalHdrCubeMap() {
      return this.convertNativeArImageCubemapToArray(this.nativeAcquireEnvironmentalHdrCubeMap(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeDestroyLightEstimate(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public void getColorCorrection(float[] var1, int var2) {
      this.nativeGetColorCorrection(this.session.nativeWrapperHandle, this.nativeHandle, var1, var2);
   }

   public float[] getEnvironmentalHdrAmbientSphericalHarmonics() {
      float[] var1 = new float[27];
      this.nativeGetEnvironmentalHdrAmbientSphericalHarmonics(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return var1;
   }

   public float[] getEnvironmentalHdrMainLightDirection() {
      float[] var1 = new float[3];
      this.nativeGetEnvironmentalHdrMainLightDirection(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return var1;
   }

   public float[] getEnvironmentalHdrMainLightIntensity() {
      float[] var1 = new float[3];
      this.nativeGetEnvironmentalHdrMainLightIntensity(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return var1;
   }

   public float getPixelIntensity() {
      return this.nativeGetPixelIntensity(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public LightEstimate.State getState() {
      return LightEstimate.State.forNumber(this.nativeGetState(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public long getTimestamp() {
      return this.nativeGetTimestamp(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public static enum State {
      NOT_VALID(0),
      VALID(1);

      private static final LightEstimate.State[] $VALUES = $values();
      final int nativeCode;

      private State(int var3) {
         this.nativeCode = var3;
      }

      static LightEstimate.State forNumber(int var0) {
         for (LightEstimate.State var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(66);
         var5.append("Unexpected value for native LightEstimate.State, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }
}
