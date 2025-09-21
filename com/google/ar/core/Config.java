package com.google.ar.core;

import com.google.ar.core.exceptions.FatalException;

public class Config {
   private static final String TAG = "ARCore-Config";
   long nativeHandle;
   final long nativeSymbolTableHandle;
   final Session session;

   protected Config() {
      this.session = null;
      this.nativeHandle = 0L;
      this.nativeSymbolTableHandle = 0L;
   }

   public Config(Session var1) {
      this.session = var1;
      this.nativeHandle = nativeCreate(var1.nativeWrapperHandle);
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   Config(Session var1, long var2) {
      this.session = var1;
      this.nativeHandle = var2;
      this.nativeSymbolTableHandle = var1.nativeSymbolTableHandle;
   }

   private static native long nativeCreate(long var0);

   private static native void nativeDestroy(long var0, long var2);

   private native int nativeGetAugmentedFaceMode(long var1, long var3);

   private native long nativeGetAugmentedImageDatabase(long var1, long var3);

   private native int nativeGetCloudAnchorMode(long var1, long var3);

   private native int nativeGetDepthMode(long var1, long var3);

   private native int nativeGetFocusMode(long var1, long var3);

   private native int nativeGetInstantPlacementMode(long var1, long var3);

   private native int nativeGetLightEstimationMode(long var1, long var3);

   private native int nativeGetPlaneFindingMode(long var1, long var3);

   private native int nativeGetUpdateMode(long var1, long var3);

   private native void nativeSetAugmentedFaceMode(long var1, long var3, int var5);

   private native void nativeSetAugmentedImageDatabase(long var1, long var3, long var5);

   private native void nativeSetCloudAnchorMode(long var1, long var3, int var5);

   private native void nativeSetDepthMode(long var1, long var3, int var5);

   private native void nativeSetFocusMode(long var1, long var3, int var5);

   private native void nativeSetInstantPlacementMode(long var1, long var3, int var5);

   private native void nativeSetLightEstimationMode(long var1, long var3, int var5);

   private native void nativeSetPlaneFindingMode(long var1, long var3, int var5);

   private native void nativeSetUpdateMode(long var1, long var3, int var5);

   @Override
   protected void finalize() throws Throwable {
      long var1 = this.nativeHandle;
      if (var1 != 0L) {
         nativeDestroy(this.nativeSymbolTableHandle, var1);
      }

      super.finalize();
   }

   public Config.AugmentedFaceMode getAugmentedFaceMode() {
      return Config.AugmentedFaceMode.forNumber(this.nativeGetAugmentedFaceMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public AugmentedImageDatabase getAugmentedImageDatabase() {
      long var1 = this.nativeGetAugmentedImageDatabase(this.session.nativeWrapperHandle, this.nativeHandle);
      return new AugmentedImageDatabase(this.session, var1);
   }

   public Config.CloudAnchorMode getCloudAnchorMode() {
      return Config.CloudAnchorMode.forNumber(this.nativeGetCloudAnchorMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Config.DepthMode getDepthMode() {
      return Config.DepthMode.forNumber(this.nativeGetDepthMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Config.FocusMode getFocusMode() {
      return Config.FocusMode.forNumber(this.nativeGetFocusMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Config.InstantPlacementMode getInstantPlacementMode() {
      return Config.InstantPlacementMode.forNumber(this.nativeGetInstantPlacementMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Config.LightEstimationMode getLightEstimationMode() {
      return Config.LightEstimationMode.forNumber(this.nativeGetLightEstimationMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Config.PlaneFindingMode getPlaneFindingMode() {
      return Config.PlaneFindingMode.forNumber(this.nativeGetPlaneFindingMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Config.UpdateMode getUpdateMode() {
      return Config.UpdateMode.forNumber(this.nativeGetUpdateMode(this.session.nativeWrapperHandle, this.nativeHandle));
   }

   public Config setAugmentedFaceMode(Config.AugmentedFaceMode var1) {
      this.nativeSetAugmentedFaceMode(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public Config setAugmentedImageDatabase(AugmentedImageDatabase var1) {
      long var4 = this.session.nativeWrapperHandle;
      long var6 = this.nativeHandle;
      long var2;
      if (var1 == null) {
         var2 = 0L;
      } else {
         var2 = var1.nativeHandle;
      }

      this.nativeSetAugmentedImageDatabase(var4, var6, var2);
      return this;
   }

   public Config setCloudAnchorMode(Config.CloudAnchorMode var1) {
      this.nativeSetCloudAnchorMode(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public Config setDepthMode(Config.DepthMode var1) {
      this.nativeSetDepthMode(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public Config setFocusMode(Config.FocusMode var1) {
      this.nativeSetFocusMode(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public Config setInstantPlacementMode(Config.InstantPlacementMode var1) {
      this.nativeSetInstantPlacementMode(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public Config setLightEstimationMode(Config.LightEstimationMode var1) {
      this.nativeSetLightEstimationMode(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public Config setPlaneFindingMode(Config.PlaneFindingMode var1) {
      this.nativeSetPlaneFindingMode(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public Config setUpdateMode(Config.UpdateMode var1) {
      this.nativeSetUpdateMode(this.session.nativeWrapperHandle, this.nativeHandle, var1.nativeCode);
      return this;
   }

   public static enum AugmentedFaceMode {
      DISABLED(0),
      MESH3D(2);

      private static final Config.AugmentedFaceMode[] $VALUES = $values();
      final int nativeCode;

      private AugmentedFaceMode(int var3) {
         this.nativeCode = var3;
      }

      static Config.AugmentedFaceMode forNumber(int var0) {
         for (Config.AugmentedFaceMode var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(64);
         var5.append("Unexpected value for native AugmentedFaceMode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum CloudAnchorMode {
      DISABLED(0),
      ENABLED(1);

      private static final Config.CloudAnchorMode[] $VALUES = $values();
      final int nativeCode;

      private CloudAnchorMode(int var3) {
         this.nativeCode = var3;
      }

      static Config.CloudAnchorMode forNumber(int var0) {
         for (Config.CloudAnchorMode var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(64);
         var5.append("Unexpected value for native AnchorHostingMode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum DepthMode {
      AUTOMATIC(1),
      DISABLED(0),
      RAW_DEPTH_ONLY(3);

      private static final Config.DepthMode[] $VALUES = $values();
      final int nativeCode;

      private DepthMode(int var3) {
         this.nativeCode = var3;
      }

      static Config.DepthMode forNumber(int var0) {
         for (Config.DepthMode var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(56);
         var5.append("Unexpected value for native DepthMode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum FocusMode {
      AUTO(1),
      FIXED(0);

      private static final Config.FocusMode[] $VALUES = $values();
      final int nativeCode;

      private FocusMode(int var3) {
         this.nativeCode = var3;
      }

      static Config.FocusMode forNumber(int var0) {
         for (Config.FocusMode var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(56);
         var5.append("Unexpected value for native FocusMode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum InstantPlacementMode {
      DISABLED(0),
      LOCAL_Y_UP(2);

      private static final Config.InstantPlacementMode[] $VALUES = $values();
      final int nativeCode;

      private InstantPlacementMode(int var3) {
         this.nativeCode = var3;
      }

      static Config.InstantPlacementMode forNumber(int var0) {
         for (Config.InstantPlacementMode var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(67);
         var5.append("Unexpected value for native InstantPlacementMode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum LightEstimationMode {
      AMBIENT_INTENSITY(1),
      DISABLED(0),
      ENVIRONMENTAL_HDR(2);

      private static final Config.LightEstimationMode[] $VALUES = $values();
      final int nativeCode;

      private LightEstimationMode(int var3) {
         this.nativeCode = var3;
      }

      static Config.LightEstimationMode forNumber(int var0) {
         for (Config.LightEstimationMode var3 : values()) {
            if (var3.nativeCode == var0) {
               return var3;
            }
         }

         StringBuilder var5 = new StringBuilder(66);
         var5.append("Unexpected value for native LightEstimationMode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum PlaneFindingMode {
      DISABLED(0),
      HORIZONTAL(1),
      HORIZONTAL_AND_VERTICAL(3),
      VERTICAL(2);

      private static final Config.PlaneFindingMode[] $VALUES = $values();
      final int nativeCode;

      private PlaneFindingMode(int var3) {
         this.nativeCode = var3;
      }

      static Config.PlaneFindingMode forNumber(int var0) {
         for (Config.PlaneFindingMode var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(63);
         var5.append("Unexpected value for native PlaneFindingMode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }

   public static enum UpdateMode {
      BLOCKING(0),
      LATEST_CAMERA_IMAGE(1);

      private static final Config.UpdateMode[] $VALUES = $values();
      final int nativeCode;

      private UpdateMode(int var3) {
         this.nativeCode = var3;
      }

      static Config.UpdateMode forNumber(int var0) {
         for (Config.UpdateMode var4 : values()) {
            if (var4.nativeCode == var0) {
               return var4;
            }
         }

         StringBuilder var5 = new StringBuilder(57);
         var5.append("Unexpected value for native UpdateMode, value=");
         var5.append(var0);
         throw new FatalException(var5.toString());
      }
   }
}
