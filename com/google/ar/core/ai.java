package com.google.ar.core;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession.StateCallback;
import android.os.Handler;

final class ai extends StateCallback {
   public static final int d = 0;
   final Handler a;
   final StateCallback b;
   final SharedCamera c;

   ai(SharedCamera var1, Handler var2, StateCallback var3) {
      this.c = var1;
      this.a = var2;
      this.b = var3;
   }

   public final void onActive(CameraCaptureSession var1) {
      this.a.post(new SharedCamera$2$$ExternalSyntheticLambda0(this.b, var1));
      SharedCamera.-$$Nest$monCaptureSessionActive(this.c, var1);
   }

   public final void onClosed(CameraCaptureSession var1) {
      this.a.post(new SharedCamera$2$$ExternalSyntheticLambda1(this.b, var1));
      SharedCamera.-$$Nest$monCaptureSessionClosed(this.c, var1);
   }

   public final void onConfigureFailed(CameraCaptureSession var1) {
      this.a.post(new SharedCamera$2$$ExternalSyntheticLambda2(this.b, var1));
      SharedCamera.-$$Nest$monCaptureSessionConfigureFailed(this.c, var1);
   }

   public final void onConfigured(CameraCaptureSession var1) {
      SharedCamera.-$$Nest$fgetsharedCameraInfo(this.c);
      this.a.post(new SharedCamera$2$$ExternalSyntheticLambda3(this.b, var1));
      SharedCamera.-$$Nest$monCaptureSessionConfigured(this.c, var1);
      if (SharedCamera.-$$Nest$fgetsharedCameraInfo(this.c).b() != null) {
         SharedCamera.-$$Nest$msetDummyListenerToAvoidImageBufferStarvation(this.c);
      }
   }

   public final void onReady(CameraCaptureSession var1) {
      this.a.post(new SharedCamera$2$$ExternalSyntheticLambda4(this.b, var1));
      SharedCamera.-$$Nest$monCaptureSessionReady(this.c, var1);
   }
}
