package com.google.ar.core;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession.StateCallback;

// $VF: synthetic class
public final class SharedCamera$2$$ExternalSyntheticLambda2 implements Runnable {
   public StateCallback f$0;
   public CameraCaptureSession f$1;

   @Override
   public final void run() {
      StateCallback var2 = this.f$0;
      CameraCaptureSession var3 = this.f$1;
      int var1 = ai.d;
      var2.onConfigureFailed(var3);
   }
}
