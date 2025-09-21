package com.google.ar.core;

import android.util.Range;
import android.util.Size;
import com.google.ar.core.exceptions.FatalException;
import java.util.EnumSet;

public class CameraConfig {
   long nativeHandle;
   private final long nativeSymbolTableHandle;
   private final Session session;

   protected CameraConfig() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   CameraConfig(Session var1, long var2) {
      this.session = var1;
      this.nativeHandle = var2;
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private static native void nativeDestroyCameraConfig(long var0, long var2);

   private native String nativeGetCameraId(long var1, long var3);

   private native int nativeGetDepthSensorUsage(long var1, long var3);

   private native int nativeGetFacingDirection(long var1, long var3);

   private native void nativeGetFpsRange(long var1, long var3, int[] var5);

   private native void nativeGetImageDimensions(long var1, long var3, int[] var5);

   private native int nativeGetStereoCameraUsage(long var1, long var3);

   private native void nativeGetTextureDimensions(long var1, long var3, int[] var5);

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeDestroyCameraConfig(this.nativeSymbolTableHandle, var1);
         this.nativeHandle = 0L;
      }

      super.finalize();
   }

   public String getCameraId() {
      return this.nativeGetCameraId(this.session.nativeWrapperHandle, this.nativeHandle);
   }

   public CameraConfig.DepthSensorUsage getDepthSensorUsage() {
      return CameraConfig.DepthSensorUsage.forNumber(this.nativeGetDepthSensorUsage(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public CameraConfig.FacingDirection getFacingDirection() {
      return CameraConfig.FacingDirection.forNumber(this.nativeGetFacingDirection(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Range<Integer> getFpsRange() {
      int[] var1 = new int[2];
      this.nativeGetFpsRange(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return new Range(var1[0], var1[1]);
   }

   public Size getImageSize() {
      int[] var1 = new int[2];
      this.nativeGetImageDimensions(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return new Size(var1[0], var1[1]);
   }

   public CameraConfig.StereoCameraUsage getStereoCameraUsage() {
      return CameraConfig.StereoCameraUsage.forNumber(this.nativeGetStereoCameraUsage(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Size getTextureSize() {
      int[] var1 = new int[2];
      this.nativeGetTextureDimensions(this.session.nativeWrapperHandle, this.nativeHandle, var1);
      return new Size(var1[0], var1[1]);
   }

   public static enum DepthSensorUsage {
      DO_NOT_USE(2),
      REQUIRE_AND_USE(1);

      private static final CameraConfig.DepthSensorUsage[] $VALUES = $values();
      final int nativeCode;

      private DepthSensorUsage(int var3) {
         this.nativeCode = var3;
      }

      static EnumSet<CameraConfig.DepthSensorUsage> forBitFlags(int var0) {
         EnumSet var3 = EnumSet.noneOf(CameraConfig.DepthSensorUsage.class);

         for (CameraConfig.DepthSensorUsage var4 : values()) {
            if ((var4.nativeCode & var0) != 0) {
               var3.add(var4);
            }
         }

         return var3;
      }

      static CameraConfig.DepthSensorUsage forNumber(int var0) {
         for (CameraConfig.DepthSensorUsage var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(63);
         var5.append("Unexpected value for native DepthSensorUsage, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum FacingDirection {
      BACK(0),
      FRONT(1);

      private static final CameraConfig.FacingDirection[] $VALUES = $values();
      final int nativeCode;

      private FacingDirection(int var3) {
         this.nativeCode = var3;
      }

      static CameraConfig.FacingDirection forNumber(int var0) {
         for (CameraConfig.FacingDirection var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(62);
         var5.append("Unexpected value for native FacingDirection, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum StereoCameraUsage {
      DO_NOT_USE(2),
      REQUIRE_AND_USE(1);

      private static final CameraConfig.StereoCameraUsage[] $VALUES = $values();
      final int nativeCode;

      private StereoCameraUsage(int var3) {
         this.nativeCode = var3;
      }

      static EnumSet<CameraConfig.StereoCameraUsage> forBitFlags(int var0) {
         EnumSet var5 = EnumSet.noneOf(CameraConfig.StereoCameraUsage.class);

         for (CameraConfig.StereoCameraUsage var3 : values()) {
            if ((var3.nativeCode & var0) != 0) {
               var5.add(var3);
            }
         }

         return var5;
      }

      static CameraConfig.StereoCameraUsage forNumber(int var0) {
         for (CameraConfig.StereoCameraUsage var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(64);
         var5.append("Unexpected value for native StereoCameraUsage, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum TargetFps {
      TARGET_FPS_30(1),
      TARGET_FPS_60(2);

      private static final CameraConfig.TargetFps[] $VALUES = $values();
      final int nativeCode;

      private TargetFps(int var3) {
         this.nativeCode = var3;
      }

      static EnumSet<CameraConfig.TargetFps> forBitFlags(int var0) {
         EnumSet var4 = EnumSet.noneOf(CameraConfig.TargetFps.class);

         for (CameraConfig.TargetFps var5 : values()) {
            if ((var5.nativeCode & var0) != 0) {
               var4.add(var5);
            }
         }

         return var4;
      }
   }
}
