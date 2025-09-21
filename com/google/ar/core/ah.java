package com.google.ar.core;

import android.hardware.camera2.CameraDevice;
import android.hardware.camera2.CameraDevice.StateCallback;
import android.os.Handler;

final class ah extends StateCallback {
   public static final int d = 0;
   final Handler a;
   final StateCallback b;
   final SharedCamera c;

   ah(SharedCamera var1, Handler var2, StateCallback var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   public final void onClosed(CameraDevice var1) {
      this.a.post(new SharedCamera$1$$ExternalSyntheticLambda0(this.b, var1));
      SharedCamera.-$$Nest$monDeviceClosed(this.c, var1);
   }

   public final void onDisconnected(CameraDevice var1) {
      this.a.post(new SharedCamera$1$$ExternalSyntheticLambda1(this.b, var1));
      SharedCamera.-$$Nest$monDeviceDisconnected(this.c, var1);
   }

   public final void onError(CameraDevice var1, int var2) {
      this.a.post(new SharedCamera$1$$ExternalSyntheticLambda3(this.b, var1, var2));
      SharedCamera.-$$Nest$mclose(this.c);
   }

   public final void onOpened(CameraDevice var1) {
      SharedCamera.-$$Nest$fgetsharedCameraInfo(this.c).d(var1);
      this.a.post(new SharedCamera$1$$ExternalSyntheticLambda2(this.b, var1));
      SharedCamera.-$$Nest$monDeviceOpened(this.c, var1);
      SharedCamera.-$$Nest$fgetsharedCameraInfo(this.c).g(SharedCamera.-$$Nest$mgetGpuSurfaceTexture(this.c));
      SharedCamera.-$$Nest$fgetsharedCameraInfo(this.c).f(SharedCamera.-$$Nest$mgetGpuSurface(this.c));
   }
}
