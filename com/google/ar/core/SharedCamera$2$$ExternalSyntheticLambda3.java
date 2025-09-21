package com.google.ar.core;

import android.hardware.camera2.CameraCaptureSession;
import android.hardware.camera2.CameraCaptureSession.StateCallback;

// $VF: synthetic class
public final class SharedCamera$2$$ExternalSyntheticLambda3 implements Runnable {
   public StateCallback f$0;
   public CameraCaptureSession f$1;

   @Override
   public final void run() {
      StateCallback var3 = this.f$0;
      CameraCaptureSession var2 = this.f$1;
      int var1 = ai.d;
      var3.onConfigured(var2);
   }
}
